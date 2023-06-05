package com.borets.wedb.listeners

import com.borets.wedb.entity.ft.FieldTrial
import io.jmix.core.DataManager
import io.jmix.core.event.EntityChangedEvent
import io.jmix.data.Sequence
import io.jmix.data.Sequences
import org.springframework.stereotype.Component
import org.springframework.transaction.event.TransactionPhase
import org.springframework.transaction.event.TransactionalEventListener
import java.time.ZoneId
import java.util.*
import javax.inject.Inject


@Component("wedb_FieldTrialChangedListener")
open class FieldTrialChangedListener {
    @Inject
    private lateinit var sequences: Sequences

    @Inject
    private lateinit var dataManager: DataManager

    @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT)
    open fun beforeCommit(event: EntityChangedEvent<FieldTrial>) {
        if (event.type == EntityChangedEvent.Type.CREATED) {
            dataManager.load(event.entityId)
                    .fetchPlan {it.addAll("createTs", "number")
                            .add("country") { countryFp -> countryFp.add("code") }
                    }
                    .one()
                    .let {
                        val zonedDateTime = it.createTs.toInstant().atZone(ZoneId.systemDefault())
                        val domain = "${it.javaClass.simpleName}_${it.country!!.code.uppercase()}_${zonedDateTime.year}"
                        val nextNumber = sequences.createNextValue(Sequence.withName(domain))
                        it.number =
                                "FT.${it.country!!.code.uppercase()}.${
                                    zonedDateTime.year.toString().takeLast(2)
                                }.${nextNumber.toString().padStart(3, '0')}"
                        dataManager.save(it)
                    }
        }
    }
}
