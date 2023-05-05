package com.borets.wedb.core.beans;

public interface NttReminderService {
    String NAME = "wedb_NttReminderService";

    void sendEmails(String templateCode);
}