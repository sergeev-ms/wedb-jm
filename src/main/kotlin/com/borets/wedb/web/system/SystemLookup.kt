package com.borets.wedb.web.system

import com.borets.wedb.entity.CountryExt
import com.borets.wedb.entity.Well
import com.borets.wedb.entity.system.System
import com.haulmont.cuba.gui.screen.*
import javax.inject.Inject
import io.jmix.ui.model.CollectionLoader
import io.jmix.ui.screen.UiController
import io.jmix.ui.screen.UiDescriptor
import io.jmix.ui.screen.LookupComponent
import io.jmix.ui.screen.StandardLookup
import io.jmix.ui.screen.Subscribe
import io.jmix.ui.screen.MapScreenOptions

@UiController("wedb_System.lookup")
@UiDescriptor("system-lookup.xml")
@LookupComponent("systemsTable")
@LoadDataBeforeShow
class SystemLookup : StandardLookup<System>() {
    var country: CountryExt? = null
    var well: Well? = null

    @Inject
    private lateinit var systemsDl: CollectionLoader<System>

    @Subscribe
    private fun onAfterInit(event: AfterInitEvent) {
        (event.options as? MapScreenOptions)?.let {
            country = it.params["country"] as CountryExt?
            well = it.params["well"] as Well?
        }
    }

    @Subscribe
    private fun onBeforeShow(@Suppress("UNUSED_PARAMETER") event: BeforeShowEvent) {
        country?.let { systemsDl.setParameter("country", it) }
        well?.let { systemsDl.setParameter("well", it) }
    }

}