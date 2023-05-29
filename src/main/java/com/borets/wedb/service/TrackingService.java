package com.borets.wedb.service;

import com.borets.wedb.entity.Tracking;

public interface TrackingService {
    String NAME = "wedb_TrackingService";

    /**
     * Sending notification for list of {@link Tracking} which endDate lt today
     * Designed for using in Scheduled Task
     */
    void sendNotificationOnEndDate();
}