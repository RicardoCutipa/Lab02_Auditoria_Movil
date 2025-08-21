package com.google.ads.interactivemedia.v3.internal;

import android.media.AudioTrack;
import android.os.ConditionVariable;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class eg extends Thread {
    private final /* synthetic */ AudioTrack a;
    private final /* synthetic */ ef b;

    public eg(ef efVar, AudioTrack audioTrack) {
        this.b = efVar;
        this.a = audioTrack;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ConditionVariable conditionVariable;
        try {
            this.a.flush();
            this.a.release();
        } finally {
            conditionVariable = this.b.j;
            conditionVariable.open();
        }
    }
}
