package com.snaptube.video.videoextractor;

import com.google.firebase.perf.FirebasePerformance;
/* loaded from: classes4.dex */
public enum LogLevel {
    ERROR(40, "ERROR"),
    WARN(30, "WARN"),
    INFO(20, "INFO"),
    DEBUG(10, "DEBUG"),
    TRACE(0, FirebasePerformance.HttpMethod.TRACE);
    
    private int levelInt;
    private String levelStr;

    LogLevel(int i, String str) {
        this.levelInt = i;
        this.levelStr = str;
    }

    public int toInt() {
        return this.levelInt;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.levelStr;
    }
}
