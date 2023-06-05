package com.borets.wedb.screen.employee;

import com.borets.wedb.entity.Employee;
import io.jmix.ui.model.InstanceContainer;
import io.jmix.ui.screen.*;

@UiController("wedb$Employee.edit")
@UiDescriptor("employee-edit.xml")
@EditedEntityContainer("employeeDc")
public class EmployeeEdit extends StandardEditor<Employee> {
    @Subscribe(id = "employeeDc", target = Target.DATA_CONTAINER)
    private void onEmployeeDcItemPropertyChange(InstanceContainer.ItemPropertyChangeEvent<Employee> event) {
        if ("firstName".equals(event.getProperty()) || "lastName".equals(event.getProperty()))
            getEditedEntity().setName(getEditedEntity().getLastName() + " " + getEditedEntity().getFirstName());
    }
}