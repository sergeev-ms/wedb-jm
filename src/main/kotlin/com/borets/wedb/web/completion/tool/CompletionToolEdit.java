package com.borets.wedb.web.completion.tool;

import com.borets.wedb.entity.CompletionTool;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$CompletionTool.edit")
@UiDescriptor("completion-tool-edit.xml")
@EditedEntityContainer("completionToolDc")
@LoadDataBeforeShow
public class CompletionToolEdit extends StandardEditor<CompletionTool> {
}