package com.borets.wedb.screen.screens.newtech.nttresponsible;

import com.borets.wedb.entity.newtech.NTTResponsible;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb_NTTResponsible.edit")
@UiDescriptor("ntt-responsible-edit.xml")
@EditedEntityContainer("nTTResponsibleDc")
public class NTTResponsibleEdit extends StandardEditor<NTTResponsible> {
}