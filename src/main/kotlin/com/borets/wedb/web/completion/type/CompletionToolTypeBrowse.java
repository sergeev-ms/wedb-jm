package com.borets.wedb.web.completion.type;

import com.borets.wedb.entity.CompletionToolType;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$CompletionToolType.browse")
@UiDescriptor("completion-tool-type-browse.xml")
@LookupComponent("completionToolTypesTable")
@LoadDataBeforeShow
public class CompletionToolTypeBrowse extends StandardLookup<CompletionToolType> {
}