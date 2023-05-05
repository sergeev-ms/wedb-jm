package com.borets.wedb.web.completion.tool;

import com.borets.wedb.entity.CompletionTool;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$CompletionTool.browse")
@UiDescriptor("completion-tool-browse.xml")
@LookupComponent("completionToolsTable")
@LoadDataBeforeShow
public class CompletionToolBrowse extends StandardLookup<CompletionTool> {
}