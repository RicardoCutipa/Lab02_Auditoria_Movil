package com.mbridge.msdk.foundation.same.net;

import android.net.TrafficStats;
import android.os.SystemClock;
/* loaded from: classes3.dex */
public final class a {
    private static long a;
    private static long b;
    private static long c;

    /* renamed from: com.mbridge.msdk.foundation.same.net.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0296a {
        private static a a = new a();
    }

    public static a a() {
        return C0296a.a;
    }

    public final synchronized void b() {
        try {
            if (c != 0 && b != 0) {
                long elapsedRealtime = SystemClock.elapsedRealtime() - c;
                if (elapsedRealtime != 0) {
                    try {
                        if (TrafficStats.getTotalRxBytes() != -1) {
                            long totalRxBytes = ((TrafficStats.getTotalRxBytes() - b) * 1000) / elapsedRealtime;
                            if (totalRxBytes == 0) {
                                a = 1L;
                            } else {
                                a = totalRxBytes;
                            }
                        } else {
                            a = 0L;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                c();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c() {
        b = 0L;
        c = 0L;
    }

    public final long d() {
        return a;
    }

    public final synchronized void e() {
        if (c == 0) {
            c = SystemClock.elapsedRealtime();
            b = TrafficStats.getTotalRxBytes();
        }
    }

    private a() {
    }
}
