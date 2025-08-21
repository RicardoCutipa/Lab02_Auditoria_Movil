package com.google.firebase.crashlytics.internal.settings.model;
/* loaded from: classes.dex */
public class SessionSettingsData {
    public final int maxCompleteSessionsCount;
    public final int maxCustomExceptionEvents;

    public SessionSettingsData(int i6, int i7) {
        this.maxCustomExceptionEvents = i6;
        this.maxCompleteSessionsCount = i7;
    }
}
