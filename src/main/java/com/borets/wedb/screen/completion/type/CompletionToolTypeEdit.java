package com.borets.wedb.screen.completion.type;

import com.borets.wedb.entity.CompletionToolType;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$CompletionToolType.edit")
@UiDescriptor("completion-tool-type-edit.xml")
@EditedEntityContainer("completionToolTypeDc")
public class CompletionToolTypeEdit extends StandardEditor<CompletionToolType> {
}