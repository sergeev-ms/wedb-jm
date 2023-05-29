package com.borets.wedb.core;

import java.util.UUID;

public interface ApprovalProcessor {
    public String Name = "wedb_ApprovalHelper";

    void updateActivityState(UUID entityId, String stateName);

    void updateWellRequestState(UUID entityId, String stateName);
}

