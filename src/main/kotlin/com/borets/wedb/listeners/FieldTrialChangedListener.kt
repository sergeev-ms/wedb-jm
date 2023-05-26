package com.borets.wedb.listeners

import com.borets.wedb.entity.ft.FieldTrial
import com.haulmont.cuba.core.TransactionalDataManager
import com.haulmont.cuba.core.app.UniqueNumbersAPI
import com.haulmont.cuba.core.app.events.EntityChangedEvent
import org.springframework.stereotype.Component
import org.springframework.transaction.event.TransactionPhase
import org.springframework.transaction.event.TransactionalEventListener
import java.time.ZoneId
import java.util.*
import javax.inject.Inject


@Component("wedb_FieldTrialChangedListener")
open class FieldTrialChangedListener {
    @Inject
    private lateinit var uniqueNumbersAPI: UniqueNumbersAPI

    @Inject
    private lateinit var transactionalDataManager: TransactionalDataManager

    @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT)
    open fun beforeCommit(event: EntityChangedEvent<FieldTrial, UUID>) {
        if (event.type == EntityChangedEvent.Type.CREATED) {
            transactionalDataManager.load(event.entityId)
                .view {
                    it.addAll("createTs", "number")
                        .add("country") { it.add("code") }
                }
                .one()
                .let {
                    val zonedDateTime = it.createTs.toInstant().atZone(ZoneId.systemDefault())
                    val domain = "${it.javaClass.simpleName}_${it.country!!.code.uppercase()}_${zonedDateTime.year}"
                    val nextNumber = uniqueNumbersAPI.getNextNumber(domain)
                    it.number =
                        "FT.${it.country!!.code.uppercase()}.${
                            zonedDateTime.year.toString().takeLast(2)
                        }.${nextNumber.toString().padStart(3, '0')}"
                    transactionalDataManager.save(it)
                }
        }
    }
}
