package com.mbridge.msdk.newreward.function.c.b.b;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.newreward.function.common.MBridgeTaskManager;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes3.dex */
public final class a {
    private com.mbridge.msdk.newreward.function.c.a.a a;
    private long c;
    private volatile boolean b = false;
    private int d = 0;
    private long e = 0;

    /* renamed from: com.mbridge.msdk.newreward.function.c.b.b.a$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.mbridge.msdk.newreward.function.c.e.values().length];
            a = iArr;
            try {
                iArr[com.mbridge.msdk.newreward.function.c.e.REPORT_V3_RETRY_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[com.mbridge.msdk.newreward.function.c.e.REPORT_V3_RETRY_END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public a(com.mbridge.msdk.newreward.function.c.a.a aVar) {
        this.a = aVar;
    }

    public final void b(final e eVar, final com.mbridge.msdk.newreward.a.b.b bVar) {
        if (eVar == null) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.newreward.function.c.b.b.a.1
            @Override // java.lang.Runnable
            public final void run() {
                com.mbridge.msdk.newreward.function.c.b bVar2 = new com.mbridge.msdk.newreward.function.c.b();
                bVar2.a(com.mbridge.msdk.newreward.function.c.e.REQ_CAMPAIGN);
                HashMap hashMap = new HashMap();
                final com.mbridge.msdk.newreward.a.e b = eVar.b();
                hashMap.put("adapter_model", b);
                hashMap.put("command_manager", eVar.d());
                bVar2.a(hashMap);
                b.a();
                a.this.a.a(bVar2, new com.mbridge.msdk.newreward.a.b.b() { // from class: com.mbridge.msdk.newreward.function.c.b.b.a.1.1
                    @Override // com.mbridge.msdk.newreward.a.b.b
                    public final void a(Object obj) {
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        a.this.a(com.mbridge.msdk.newreward.function.c.e.REPORT_V3_RETRY_END, eVar, "", true);
                        bVar.a(obj);
                    }

                    @Override // com.mbridge.msdk.newreward.a.b.b
                    public final void a(com.mbridge.msdk.foundation.c.b bVar3) {
                        ad.a("CampaignRetryStrategy", "reqFailed，try retry");
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        if (!a.this.a(bVar3, eVar, b)) {
                            a.this.b = true;
                            AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                            a.this.a(com.mbridge.msdk.newreward.function.c.e.REPORT_V3_RETRY_END, eVar, bVar3 != null ? bVar3.b() : "", false);
                            bVar.a(bVar3);
                            return;
                        }
                        eVar.a(bVar3);
                        AnonymousClass1 anonymousClass13 = AnonymousClass1.this;
                        a.this.b(eVar, bVar);
                    }
                });
            }
        };
        ad.a("CampaignRetryStrategy", "retryReqCampaign，retryReqCampaign: " + this.c);
        MBridgeTaskManager.directorExecute(runnable, this.c);
    }

    public final boolean a() {
        return this.b;
    }

    public final void a(e eVar, com.mbridge.msdk.newreward.a.b.b bVar) {
        a(com.mbridge.msdk.newreward.function.c.e.REPORT_V3_RETRY_START, eVar, "", false);
        b(eVar, bVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005c, code lost:
        if (((java.lang.Boolean) r9).booleanValue() == false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(com.mbridge.msdk.foundation.c.b r9, com.mbridge.msdk.newreward.function.c.b.b.e r10, com.mbridge.msdk.newreward.a.e r11) {
        /*
            r8 = this;
            r0 = 0
            if (r11 == 0) goto L89
            if (r9 == 0) goto L89
            if (r10 == 0) goto L89
            int r10 = r9.a()
            r1 = 2
            if (r10 != r1) goto L10
            goto L89
        L10:
            com.mbridge.msdk.foundation.tools.af r10 = com.mbridge.msdk.foundation.tools.af.a()
            java.lang.String r1 = "campaign_request_interval"
            r2 = 3000(0xbb8, float:4.204E-42)
            java.lang.String r3 = "retry_strategy"
            int r10 = r10.a(r3, r1, r2)
            long r1 = (long) r10
            r8.c = r1
            com.mbridge.msdk.foundation.tools.af r10 = com.mbridge.msdk.foundation.tools.af.a()
            java.lang.String r1 = "campaign_request_max"
            int r10 = r10.a(r3, r1, r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "campaignRequestRetryInvalidTime = "
            r1.append(r2)
            long r2 = r8.c
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "CampaignRetryStrategy"
            com.mbridge.msdk.foundation.tools.ad.a(r2, r1)
            long r1 = r8.c
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 <= 0) goto L89
            if (r10 > 0) goto L4e
            goto L89
        L4e:
            java.lang.String r1 = "can_retry"
            java.lang.Object r9 = r9.a(r1)
            if (r9 == 0) goto L5f
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Exception -> L5e
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Exception -> L5e
            if (r9 != 0) goto L5f
        L5e:
            return r0
        L5f:
            int r9 = r8.d
            if (r9 != 0) goto L69
            long r1 = java.lang.System.currentTimeMillis()
            r8.e = r1
        L69:
            int r9 = r8.d
            r1 = 1
            int r9 = r9 + r1
            r8.d = r9
            long r2 = r11.e()
            int r9 = r11.G()
            long r4 = (long) r9
            long r6 = android.os.SystemClock.elapsedRealtime()
            long r6 = r6 - r2
            long r2 = r8.c
            long r4 = r4 - r2
            int r9 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r9 >= 0) goto L89
            int r9 = r8.d
            if (r9 > r10) goto L89
            r0 = 1
        L89:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.newreward.function.c.b.b.a.a(com.mbridge.msdk.foundation.c.b, com.mbridge.msdk.newreward.function.c.b.b.e, com.mbridge.msdk.newreward.a.e):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.mbridge.msdk.newreward.function.c.e eVar, e eVar2, String str, boolean z) {
        if (eVar2 == null) {
            return;
        }
        com.mbridge.msdk.newreward.function.c.c d = eVar2.d();
        com.mbridge.msdk.newreward.a.e b = eVar2.b();
        if (d == null || b == null) {
            return;
        }
        try {
            Map a = d.a("retry_count", Integer.valueOf(this.d), "type", 1);
            int i = AnonymousClass2.a[eVar.ordinal()];
            if (i == 1) {
                d.a(b, com.mbridge.msdk.newreward.function.c.e.REPORT_V3_RETRY_START, a);
            } else if (i != 2) {
            } else {
                a.put(IntentUtil.DURATION, Long.valueOf(System.currentTimeMillis() - this.e));
                if (z) {
                    a.put("reason", str);
                }
                a.put(DbParams.KEY_CHANNEL_RESULT, Integer.valueOf(z ? 1 : 2));
                d.a(b, com.mbridge.msdk.newreward.function.c.e.REPORT_V3_RETRY_END, a);
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }
}
