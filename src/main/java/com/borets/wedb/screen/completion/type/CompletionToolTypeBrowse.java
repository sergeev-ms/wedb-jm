package com.borets.wedb.screen.completion.type;

import com.borets.wedb.entity.CompletionToolType;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$CompletionToolType.browse")
@UiDescriptor("completion-tool-type-browse.xml")
@LookupComponent("completionToolTypesTable")
public class CompletionToolTypeBrowse extends StandardLookup<CompletionToolType> {
}