package com.borets.wedb.web.contract;

import com.borets.wedb.entity.Contract;
import com.borets.wedb.entity.Customer;
import com.haulmont.cuba.gui.components.Action;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.component.GroupTable;
import io.jmix.ui.model.CollectionLoader;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;

@UiController("wedb$Contract.browse")
@UiDescriptor("contract-browse.xml")
@LookupComponent("contractsTable")
public class ContractBrowse extends StandardLookup<Contract> {
    @Inject
    private CollectionLoader<Contract> contractsDl;

    private Customer customer;

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    @Subscribe
    private void onBeforeShow(BeforeShowEvent event) {
        if (this.customer != null)
            contractsDl.setParameter("customer", this.customer);
        contractsDl.load();
    }

    @Inject
    private ScreenBuilders screenBuilders;

    @Inject
    private GroupTable<Contract> contractsTable;

    @Subscribe("contractsTable.create")
    private void onAreaTableCreate(Action.ActionPerformedEvent event) {
        screenBuilders.editor(contractsTable)
                .newEntity()
                .withInitializer(contract -> {
                    if (customer != null)
                        contract.setCustomer(customer);
                })
                .build().show();
    }
}