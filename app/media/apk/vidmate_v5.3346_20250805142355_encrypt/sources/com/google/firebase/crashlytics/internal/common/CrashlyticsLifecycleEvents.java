package com.google.firebase.crashlytics.internal.common;
/* loaded from: classes.dex */
interface CrashlyticsLifecycleEvents {
    void onBeginSession(String str, long j6);

    void onCustomKey(String str, String str2);

    void onLog(long j6, String str);

    void onUserId(String str);
}
