package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
/* loaded from: classes.dex */
public enum DataTransportState {
    NONE,
    JAVA_ONLY,
    ALL;

    public static DataTransportState f(AppSettingsData appSettingsData) {
        boolean z5;
        boolean z6 = true;
        if (appSettingsData.reportUploadVariant == 2) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (appSettingsData.nativeReportUploadVariant != 2) {
            z6 = false;
        }
        if (!z5) {
            return NONE;
        }
        if (!z6) {
            return JAVA_ONLY;
        }
        return ALL;
    }
}
