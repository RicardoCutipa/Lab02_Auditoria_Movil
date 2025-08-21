package com.bytedance.sdk.openadsdk.mediation.seu;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.YB.Mw;
import com.bytedance.sdk.openadsdk.mediation.YB.fg;
/* loaded from: classes.dex */
public class lc {
    private static Context EW;
    private static EW NP;
    private static EW lc;

    /* loaded from: classes.dex */
    public static class EW {
        public long EW;
        public long NP;
        private final String bTk;
        private final int dZO;
        public long lc;
        private final long oIF;
        private final int seu;
        private volatile boolean oA = false;
        private int YB = 0;
        private final long AJB = System.currentTimeMillis();
        private final Handler Zd = new Handler(Looper.getMainLooper());

        public EW(String str, long j, int i, int i2) {
            this.bTk = str;
            this.oIF = j;
            this.dZO = i;
            this.seu = i2;
        }

        public static /* synthetic */ int NP(EW ew) {
            int i = ew.YB;
            ew.YB = i + 1;
            return i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void EW() {
            this.Zd.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.seu.lc.EW.1
                @Override // java.lang.Runnable
                public void run() {
                    lc.NP(Mw.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW()));
                    EW.NP(EW.this);
                    if (EW.this.YB >= 5 || lc.NP()) {
                        EW.this.EW(1);
                        return;
                    }
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "-==-Repeat eventype:" + EW.this.bTk + ", the number of retries:" + EW.this.YB);
                    EW.this.EW();
                }
            }, 500L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:29:0x008c  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00a2 A[Catch: all -> 0x003e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x003e, blocks: (B:3:0x0001, B:8:0x000e, B:10:0x0012, B:16:0x0064, B:31:0x008f, B:34:0x00a2, B:21:0x0075, B:24:0x007f, B:15:0x0043), top: B:39:0x0001 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public synchronized void EW(int r14) {
            /*
                r13 = this;
                monitor-enter(r13)
                android.os.Handler r0 = r13.Zd     // Catch: java.lang.Throwable -> L3e
                r1 = 0
                r0.removeCallbacksAndMessages(r1)     // Catch: java.lang.Throwable -> L3e
                boolean r0 = r13.oA     // Catch: java.lang.Throwable -> L3e
                if (r0 == 0) goto Ld
                monitor-exit(r13)
                return
            Ld:
                r0 = 1
                r13.oA = r0     // Catch: java.lang.Throwable -> L3e
                if (r14 != r0) goto L40
                java.lang.String r14 = "PAGMediationSDK"
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3e
                java.lang.String r2 = "--==-- final report: eventType:"
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L3e
                java.lang.String r2 = r13.bTk     // Catch: java.lang.Throwable -> L3e
                r1.append(r2)     // Catch: java.lang.Throwable -> L3e
                java.lang.String r2 = ", number of retries: "
                r1.append(r2)     // Catch: java.lang.Throwable -> L3e
                int r2 = r13.YB     // Catch: java.lang.Throwable -> L3e
                r1.append(r2)     // Catch: java.lang.Throwable -> L3e
                java.lang.String r2 = ", did: "
                r1.append(r2)     // Catch: java.lang.Throwable -> L3e
                java.lang.String r2 = com.bytedance.sdk.openadsdk.mediation.seu.lc.lc()     // Catch: java.lang.Throwable -> L3e
                r1.append(r2)     // Catch: java.lang.Throwable -> L3e
                java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L3e
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(r14, r1)     // Catch: java.lang.Throwable -> L3e
                goto L64
            L3e:
                r14 = move-exception
                goto La9
            L40:
                r1 = 2
                if (r14 != r1) goto L64
                java.lang.String r14 = "PAGMediationSDK"
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3e
                java.lang.String r2 = "--==-- final report: eventType:"
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L3e
                java.lang.String r2 = r13.bTk     // Catch: java.lang.Throwable -> L3e
                r1.append(r2)     // Catch: java.lang.Throwable -> L3e
                java.lang.String r2 = ", report from applog callback , did: "
                r1.append(r2)     // Catch: java.lang.Throwable -> L3e
                java.lang.String r2 = com.bytedance.sdk.openadsdk.mediation.seu.lc.lc()     // Catch: java.lang.Throwable -> L3e
                r1.append(r2)     // Catch: java.lang.Throwable -> L3e
                java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L3e
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(r14, r1)     // Catch: java.lang.Throwable -> L3e
            L64:
                java.lang.String r14 = r13.bTk     // Catch: java.lang.Throwable -> L3e
                int r1 = r14.hashCode()     // Catch: java.lang.Throwable -> L3e
                r2 = -834688111(0xffffffffce3fab91, float:-8.0392301E8)
                if (r1 == r2) goto L7f
                r2 = 270071285(0x1018f5f5, float:3.0166193E-29)
                if (r1 == r2) goto L75
                goto L89
            L75:
                java.lang.String r1 = "sdk_init"
                boolean r14 = r14.equals(r1)     // Catch: java.lang.Throwable -> L3e
                if (r14 == 0) goto L89
                r14 = 0
                goto L8a
            L7f:
                java.lang.String r1 = "sdk_init_end"
                boolean r14 = r14.equals(r1)     // Catch: java.lang.Throwable -> L3e
                if (r14 == 0) goto L89
                r14 = 1
                goto L8a
            L89:
                r14 = -1
            L8a:
                if (r14 == 0) goto La2
                if (r14 == r0) goto L8f
                goto La0
            L8f:
                long r1 = r13.oIF     // Catch: java.lang.Throwable -> L3e
                int r3 = r13.dZO     // Catch: java.lang.Throwable -> L3e
                int r4 = r13.seu     // Catch: java.lang.Throwable -> L3e
                long r5 = r13.AJB     // Catch: java.lang.Throwable -> L3e
                long r7 = r13.EW     // Catch: java.lang.Throwable -> L3e
                long r9 = r13.NP     // Catch: java.lang.Throwable -> L3e
                long r11 = r13.lc     // Catch: java.lang.Throwable -> L3e
                com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(r1, r3, r4, r5, r7, r9, r11)     // Catch: java.lang.Throwable -> L3e
            La0:
                monitor-exit(r13)
                return
            La2:
                long r0 = r13.AJB     // Catch: java.lang.Throwable -> L3e
                com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(r0)     // Catch: java.lang.Throwable -> L3e
                monitor-exit(r13)
                return
            La9:
                monitor-exit(r13)     // Catch: java.lang.Throwable -> L3e
                throw r14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.seu.lc.EW.EW(int):void");
        }
    }

    public static boolean NP() {
        return !TextUtils.isEmpty(fg.EW("tt_device_info", Zd()).NP("did", (String) null));
    }

    private static Context Zd() {
        Context context = EW;
        if (context != null) {
            return context;
        }
        return com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW();
    }

    public static /* synthetic */ String lc() {
        return oA();
    }

    private static String oA() {
        return fg.EW("tt_device_info", Zd()).NP("did", (String) null);
    }

    public static void EW(Context context) {
        EW = context;
    }

    public static void EW() {
        EW ew = new EW("sdk_init", 0L, 0, 0);
        NP = ew;
        ew.EW();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void NP(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        fg.EW("tt_device_info", Zd()).EW("did", str);
    }

    public static void EW(long j, int i, int i2, long j2, long j3, long j4) {
        EW ew = new EW("sdk_init_end", j, i, i2);
        lc = ew;
        ew.EW = j2;
        ew.NP = j3;
        ew.lc = j4;
        ew.EW();
    }
}
