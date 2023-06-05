package com.borets.wedb.screen.completion.tool;

import com.borets.wedb.entity.CompletionTool;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$CompletionTool.browse")
@UiDescriptor("completion-tool-browse.xml")
@LookupComponent("completionToolsTable")
public class CompletionToolBrowse extends StandardLookup<CompletionTool> {
}