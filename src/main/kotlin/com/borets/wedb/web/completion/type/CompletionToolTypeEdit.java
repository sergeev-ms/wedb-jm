package com.borets.wedb.web.completion.type;

import com.borets.wedb.entity.CompletionToolType;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$CompletionToolType.edit")
@UiDescriptor("completion-tool-type-edit.xml")
@EditedEntityContainer("completionToolTypeDc")
@LoadDataBeforeShow
public class CompletionToolTypeEdit extends StandardEditor<CompletionToolType> {
}