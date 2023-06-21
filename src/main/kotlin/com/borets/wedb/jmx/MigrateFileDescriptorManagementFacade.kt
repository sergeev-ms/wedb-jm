package com.borets.wedb.jmx

import com.borets.addon.att.app.EntityAttachmentsBean
import com.borets.addon.att.entity.Attachment
import com.borets.wedb.AppBeans
import com.borets.wedb.entity.activities.Activity
import io.jmix.core.FetchPlan
import io.jmix.core.FileRef
import io.jmix.core.UnconstrainedDataManager
import io.jmix.core.security.Authenticated
import org.apache.commons.lang3.StringUtils
import org.slf4j.LoggerFactory
import org.springframework.jmx.export.annotation.ManagedOperation
import org.springframework.jmx.export.annotation.ManagedResource
import org.springframework.stereotype.Component
import java.util.*

@Component("wedb_MigrateFileDescriptorManagementFacade")
@ManagedResource(objectName = "com.borets.wedb.jmx:type=FDMigrationHelper",
        description = "Migrate FD to Attachments with soft references")
open class MigrateFileDescriptorManagementFacade {
    @ManagedOperation(description = "Migrate")
    @Authenticated
    fun migrate(): String {
        val dataManager = AppBeans.getBean(UnconstrainedDataManager::class.java)
        val entityAttachmentsBean = AppBeans.getBean(EntityAttachmentsBean::class.java)

        val activities = dataManager.load(Activity::class.java)
                .all()
                .fetchPlan { it.add("files", FetchPlan.LOCAL) }
                .list()
        log.info("Activities Count is ${activities.size}")

        for (activity in activities) {
            val softReference = entityAttachmentsBean.getSoftReference(activity)
            for (file in activity.files) {
                dataManager.create(Attachment::class.java)
                        .apply {
                            entityReference = softReference
                            val fileRef = buildFileRef("fs",
                                    file.createDate,
                                    file.id.toString(),
                                    file.extension,
                                    file.name,
                                    file.size.toString())
                            this.file = fileRef
                        }.let {
                            log.info("Saving attachment with FileRef ${it.file} for ${activity.id}")
                            dataManager.save(it)
                        }
            }
        }
        return "OK: Activities Count is ${activities.size}"
    }

    private fun buildFileRef(storageName: String, createdDate: Date, uuid: String,
                             extension: String, fileName: String, fileSize: String): FileRef {
        val cal = Calendar.getInstance()
        cal.time = createdDate
        val year = cal[Calendar.YEAR]
        val month = cal[Calendar.MONTH] + 1
        val day = cal[Calendar.DAY_OF_MONTH]
        val datePath = (year.toString() + "/"
                + StringUtils.leftPad(month.toString(), 2, '0') + "/"
                + StringUtils.leftPad(day.toString(), 2, '0'))
        val fileExtension = if (StringUtils.isNoneBlank(extension)) ".$extension" else StringUtils.EMPTY
        val path = "$datePath/$uuid$fileExtension"
        val fileRef = FileRef(storageName, path, fileName)
        fileRef.addParameter("size", fileSize)
        return fileRef
    }

    companion object {
        private val log = LoggerFactory.getLogger(MigrateFileDescriptorManagementFacade::class.java)
    }
}