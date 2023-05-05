package com.borets.wedb.web.employee;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.Employee;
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

@UiController("wedb$Employee.browse")
@UiDescriptor("employee-browse.xml")
@LookupComponent("employeesTable")
public class EmployeeBrowse extends StandardLookup<Employee> {
    @Inject
    private CollectionLoader<Employee> employeesDl;

    private CountryExt country;

    public void setCountry(CountryExt country) {
        this.country = country;
    }

    @Subscribe
    private void onBeforeShow(BeforeShowEvent event) {
        if (this.country != null) employeesDl.setParameter("country", this.country);
        employeesDl.load();
    }

    @Inject
    private ScreenBuilders screenBuilders;

    @Inject
    private GroupTable<Employee> employeesTable;

    @Subscribe("employeesTable.create")
    private void onAreaTableCreate(Action.ActionPerformedEvent event) {
        screenBuilders.editor(employeesTable)
                .newEntity()
                .withInitializer(employee -> {
                    if (country != null)
                        employee.setCountry(country);
                })
                .build().show();
    }
}