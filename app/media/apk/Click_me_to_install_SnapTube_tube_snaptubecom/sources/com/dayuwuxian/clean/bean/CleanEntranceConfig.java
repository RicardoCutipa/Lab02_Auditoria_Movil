package com.dayuwuxian.clean.bean;

import androidx.annotation.Keep;
@Keep
/* loaded from: classes2.dex */
public class CleanEntranceConfig {
    private long scanIntervalTime = 21600000;
    private long scanJunkInfoSize = 524288000;

    public long getScanIntervalTime() {
        return this.scanIntervalTime;
    }

    public long getScanJunkInfoSize() {
        return this.scanJunkInfoSize;
    }
}
