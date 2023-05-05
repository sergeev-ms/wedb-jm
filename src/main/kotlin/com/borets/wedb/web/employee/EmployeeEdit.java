package com.borets.wedb.web.employee;

import com.borets.wedb.entity.Employee;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.model.InstanceContainer;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.Target;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$Employee.edit")
@UiDescriptor("employee-edit.xml")
@EditedEntityContainer("employeeDc")
@LoadDataBeforeShow
public class EmployeeEdit extends StandardEditor<Employee> {
    @Subscribe(id = "employeeDc", target = Target.DATA_CONTAINER)
    private void onEmployeeDcItemPropertyChange(InstanceContainer.ItemPropertyChangeEvent<Employee> event) {
        if ("firstName".equals(event.getProperty()) || "lastName".equals(event.getProperty()))
            getEditedEntity().setName(getEditedEntity().getLastName() + " " + getEditedEntity().getFirstName());
    }
}