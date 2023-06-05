package com.borets.wedb.screen.completion.tool;

import com.borets.wedb.entity.CompletionTool;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$CompletionTool.edit")
@UiDescriptor("completion-tool-edit.xml")
@EditedEntityContainer("completionToolDc")
public class CompletionToolEdit extends StandardEditor<CompletionTool> {
}