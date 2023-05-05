package com.borets.wedb.web.screens.newtech.nttresponsible;

import com.borets.wedb.entity.newtech.NTTResponsible;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb_NTTResponsible.edit")
@UiDescriptor("ntt-responsible-edit.xml")
@EditedEntityContainer("nTTResponsibleDc")
@LoadDataBeforeShow
public class NTTResponsibleEdit extends StandardEditor<NTTResponsible> {
}