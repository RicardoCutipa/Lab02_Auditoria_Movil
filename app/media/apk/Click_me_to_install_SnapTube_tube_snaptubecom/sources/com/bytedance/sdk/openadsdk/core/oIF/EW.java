package com.bytedance.sdk.openadsdk.core.oIF;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.settings.bTk;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;
/* loaded from: classes.dex */
public class EW {
    private static volatile EW EW;
    private static volatile boolean NP;
    private static volatile long lc;
    private final Queue<C0162EW> Zd = new LinkedList();
    private final bTk bTk = PS.Zd();
    private Handler oA;

    /* renamed from: com.bytedance.sdk.openadsdk.core.oIF.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0162EW {
        private final long EW;
        private final String NP;

        private C0162EW(long j, String str) {
            this.EW = j;
            this.NP = str;
        }
    }

    private EW() {
    }

    private synchronized boolean NP(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        int rHn = this.bTk.rHn();
        long Ps = this.bTk.Ps();
        if (this.Zd.size() > 0 && this.Zd.size() >= rHn) {
            long abs = Math.abs(currentTimeMillis - this.Zd.peek().EW);
            if (abs <= Ps) {
                NP(Ps - abs);
                return true;
            }
            this.Zd.poll();
            this.Zd.offer(new C0162EW(currentTimeMillis, str));
        } else {
            this.Zd.offer(new C0162EW(currentTimeMillis, str));
        }
        return false;
    }

    public synchronized String lc() {
        String str;
        try {
            HashMap hashMap = new HashMap();
            for (C0162EW c0162ew : this.Zd) {
                if (hashMap.containsKey(c0162ew.NP)) {
                    hashMap.put(c0162ew.NP, Integer.valueOf(((Integer) hashMap.get(c0162ew.NP)).intValue() + 1));
                } else {
                    hashMap.put(c0162ew.NP, 1);
                }
            }
            str = "";
            int i = Integer.MIN_VALUE;
            for (String str2 : hashMap.keySet()) {
                int intValue = ((Integer) hashMap.get(str2)).intValue();
                if (i < intValue) {
                    str = str2;
                    i = intValue;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return str;
    }

    public static EW EW() {
        if (EW == null) {
            synchronized (EW.class) {
                try {
                    if (EW == null) {
                        EW = new EW();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    public synchronized boolean EW(String str) {
        try {
            if (NP(str)) {
                EW(true);
                EW(lc);
            } else {
                EW(false);
            }
        } catch (Throwable th) {
            throw th;
        }
        return NP;
    }

    private synchronized void EW(long j) {
        try {
            if (this.oA == null) {
                this.oA = new Handler(Looper.getMainLooper());
            }
            this.oA.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.oIF.EW.1
                @Override // java.lang.Runnable
                public void run() {
                    EW.this.EW(false);
                }
            }, j);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean NP() {
        return NP;
    }

    private synchronized void NP(long j) {
        lc = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void EW(boolean z) {
        NP = z;
    }
}
