package com.borets.wedb.screenoptions;

import com.borets.wedb.entity.Well;
import com.borets.wedb.entity.activities.Activity;
import io.jmix.core.LoadContext;
import io.jmix.ui.screen.ScreenOptions;

import java.util.List;
import java.util.Set;
import java.util.function.Function;

public class ActivityBrowseOptions implements ScreenOptions {

    private Function<LoadContext<Activity>, List<Activity>> loadDelegate;
    private Well well;
    private Set lookupTypes;

    public Function<LoadContext<Activity>, List<Activity>> getLoadDelegate() {
        return loadDelegate;
    }

    public void setLoadDelegate(Function<LoadContext<Activity>, List<Activity>> loadDelegate) {
        this.loadDelegate = loadDelegate;
    }

    public Well getWell() {
        return well;
    }

    public void setWell(Well well) {
        this.well = well;
    }

    public Set getLookupTypes() {
        return lookupTypes;
    }

    public void setLookupTypes(Set lookupTypes) {
        this.lookupTypes = lookupTypes;
    }

    public ActivityBrowseOptions withLoadDelegate(final Function<LoadContext<Activity>, List<Activity>> loadDelegate) {
        setLoadDelegate(loadDelegate);
        return this;
    }

    public ActivityBrowseOptions withWell(final Well well) {
        setWell(well);
        return this;
    }

    public ActivityBrowseOptions withLookupTypes(final Set lookupTypes) {
        setLookupTypes(lookupTypes);
        return this;
    }


}
