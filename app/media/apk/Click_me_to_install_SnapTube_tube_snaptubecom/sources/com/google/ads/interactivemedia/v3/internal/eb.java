package com.google.ads.interactivemedia.v3.internal;

import android.os.SystemClock;
import android.util.Log;
import org.mozilla.javascript.Context;
/* loaded from: classes2.dex */
public class eb {
    final /* synthetic */ ef a;

    private eb(ef efVar) {
        this.a = efVar;
    }

    public void a(long j, long j2, long j3, long j4) {
        long b = ef.b(this.a);
        long c = ef.c(this.a);
        StringBuilder sb = new StringBuilder(182);
        sb.append("Spurious audio timestamp (frame position mismatch): ");
        sb.append(j);
        sb.append(", ");
        sb.append(j2);
        sb.append(", ");
        sb.append(j3);
        sb.append(", ");
        sb.append(j4);
        sb.append(", ");
        sb.append(b);
        sb.append(", ");
        sb.append(c);
        Log.w("AudioTrack", sb.toString());
    }

    public void b(long j, long j2, long j3, long j4) {
        long b = ef.b(this.a);
        long c = ef.c(this.a);
        StringBuilder sb = new StringBuilder((int) Context.VERSION_1_8);
        sb.append("Spurious audio timestamp (system clock mismatch): ");
        sb.append(j);
        sb.append(", ");
        sb.append(j2);
        sb.append(", ");
        sb.append(j3);
        sb.append(", ");
        sb.append(j4);
        sb.append(", ");
        sb.append(b);
        sb.append(", ");
        sb.append(c);
        Log.w("AudioTrack", sb.toString());
    }

    public /* synthetic */ eb(ef efVar, byte b) {
        this(efVar);
    }

    public void a(long j) {
        StringBuilder sb = new StringBuilder(61);
        sb.append("Ignoring impossibly large audio latency: ");
        sb.append(j);
        Log.w("AudioTrack", sb.toString());
    }

    public void a(int i, long j) {
        if (ef.d(this.a) != null) {
            ef.d(this.a).a(i, j, SystemClock.elapsedRealtime() - ef.e(this.a));
        }
    }
}
