package com.mbridge.msdk.newreward.a.b;

import android.os.SystemClock;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.newreward.function.common.MBridgeTaskManager;
import java.io.IOException;
import java.util.Map;
import org.jsoup.helper.HttpConnection;
/* loaded from: classes3.dex */
public final class c implements com.mbridge.msdk.newreward.a.b.a {
    private final com.mbridge.msdk.newreward.a.e a;

    /* loaded from: classes3.dex */
    public static class a implements Runnable {
        private final com.mbridge.msdk.newreward.function.d.a.b a;
        private final com.mbridge.msdk.newreward.function.d.b.b b;
        private final boolean c;
        private final int d;
        private final com.mbridge.msdk.newreward.a.b.b e;
        private final String f;

        public a(com.mbridge.msdk.newreward.function.d.a.b bVar, com.mbridge.msdk.newreward.function.d.b.b bVar2, boolean z, int i, com.mbridge.msdk.newreward.a.b.b bVar3, String str) {
            this.a = bVar;
            this.b = bVar2;
            this.c = z;
            this.d = i;
            this.e = bVar3;
            this.f = str;
        }

        /* JADX WARN: Removed duplicated region for block: B:47:0x00de  */
        /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private com.mbridge.msdk.foundation.c.b a(int r11) {
            /*
                r10 = this;
                java.lang.String r0 = "load exception with no mCampaignRequestError"
                r1 = 0
                r2 = 0
                r3 = 880002(0xd6d82, float:1.233145E-39)
                com.mbridge.msdk.newreward.function.d.b.b r4 = r10.b     // Catch: java.lang.Exception -> L3f
                if (r4 == 0) goto Ldc
                int r4 = r4.c()     // Catch: java.lang.Exception -> L3f
                r5 = 9
                r6 = 880003(0xd6d83, float:1.233147E-39)
                java.lang.String r7 = ""
                if (r4 != r5) goto L42
                com.mbridge.msdk.newreward.function.d.b.b r4 = r10.b     // Catch: java.lang.Exception -> L3f
                int r2 = r4.a()     // Catch: java.lang.Exception -> L3f
                com.mbridge.msdk.newreward.function.d.b.b r4 = r10.b     // Catch: java.lang.Exception -> L3f
                java.lang.String r0 = r4.b()     // Catch: java.lang.Exception -> L3f
                com.mbridge.msdk.newreward.function.d.b.b r4 = r10.b     // Catch: java.lang.Exception -> L3f
                int r3 = r4.c()     // Catch: java.lang.Exception -> L3f
                r4 = -1
                if (r3 != r4) goto L31
                r3 = 880017(0xd6d91, float:1.233166E-39)
                goto L34
            L31:
                r3 = 880003(0xd6d83, float:1.233147E-39)
            L34:
                com.mbridge.msdk.newreward.function.d.b.b r4 = r10.b     // Catch: java.lang.Exception -> L3f
                java.lang.String r4 = r4.f()     // Catch: java.lang.Exception -> L3f
                r5 = 1
                r9 = r7
                r7 = r4
                r4 = r9
                goto L9f
            L3f:
                r11 = move-exception
                goto Ld9
            L42:
                com.mbridge.msdk.newreward.function.d.b.b r4 = r10.b     // Catch: java.lang.Exception -> L3f
                int r4 = r4.c()     // Catch: java.lang.Exception -> L3f
                r5 = 10
                if (r4 != r5) goto L64
                r4 = 880023(0xd6d97, float:1.233175E-39)
                com.mbridge.msdk.newreward.function.d.b.b r5 = r10.b     // Catch: java.lang.Exception -> L5e
                java.lang.String r0 = r5.d()     // Catch: java.lang.Exception -> L5e
                r4 = r7
                r2 = 880023(0xd6d97, float:1.233175E-39)
                r3 = 880023(0xd6d97, float:1.233175E-39)
            L5c:
                r5 = 0
                goto L9f
            L5e:
                r11 = move-exception
                r2 = 880023(0xd6d97, float:1.233175E-39)
                goto Ld9
            L64:
                com.mbridge.msdk.newreward.function.d.b.b r4 = r10.b     // Catch: java.lang.Exception -> L3f
                int r4 = r4.c()     // Catch: java.lang.Exception -> L3f
                switch(r4) {
                    case 0: goto L72;
                    case 1: goto L75;
                    case 2: goto L75;
                    case 3: goto L75;
                    case 4: goto L75;
                    case 5: goto L72;
                    case 6: goto L6e;
                    case 7: goto L6e;
                    default: goto L6d;
                }     // Catch: java.lang.Exception -> L3f
            L6d:
                goto L75
            L6e:
                r3 = 880003(0xd6d83, float:1.233147E-39)
                goto L75
            L72:
                r3 = 880020(0xd6d94, float:1.23317E-39)
            L75:
                com.mbridge.msdk.newreward.function.d.b.b r4 = r10.b     // Catch: java.lang.Exception -> L3f
                com.mbridge.msdk.e.a.z r4 = r4.e()     // Catch: java.lang.Exception -> L3f
                if (r4 == 0) goto L9d
                com.mbridge.msdk.newreward.function.d.b.b r4 = r10.b     // Catch: java.lang.Exception -> L3f
                com.mbridge.msdk.e.a.z r4 = r4.e()     // Catch: java.lang.Exception -> L3f
                int r4 = r4.b()     // Catch: java.lang.Exception -> L3f
                com.mbridge.msdk.newreward.function.d.b.b r5 = r10.b     // Catch: java.lang.Exception -> L9a
                com.mbridge.msdk.e.a.z r5 = r5.e()     // Catch: java.lang.Exception -> L9a
                java.lang.String r0 = r5.c()     // Catch: java.lang.Exception -> L9a
                com.mbridge.msdk.newreward.function.d.b.b r5 = r10.b     // Catch: java.lang.Exception -> L9a
                java.lang.String r5 = r5.d()     // Catch: java.lang.Exception -> L9a
                r2 = r4
                r4 = r5
                goto L5c
            L9a:
                r11 = move-exception
                r2 = r4
                goto Ld9
            L9d:
                r4 = r7
                goto L5c
            L9f:
                com.mbridge.msdk.foundation.c.b r1 = com.mbridge.msdk.foundation.c.a.a(r2, r3, r0)     // Catch: java.lang.Exception -> L3f
                java.lang.String r6 = "can_retry"
                boolean r8 = r10.c     // Catch: java.lang.Exception -> L3f
                java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)     // Catch: java.lang.Exception -> L3f
                r1.a(r6, r8)     // Catch: java.lang.Exception -> L3f
                java.lang.String r6 = "campaign_request_error_type"
                java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch: java.lang.Exception -> L3f
                r1.a(r6, r11)     // Catch: java.lang.Exception -> L3f
                java.lang.String r11 = "campaign_request_error"
                com.mbridge.msdk.newreward.function.d.b.b r6 = r10.b     // Catch: java.lang.Exception -> L3f
                r1.a(r11, r6)     // Catch: java.lang.Exception -> L3f
                r1.b(r5)     // Catch: java.lang.Exception -> L3f
                boolean r11 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Exception -> L3f
                if (r11 != 0) goto Lca
                r1.d(r7)     // Catch: java.lang.Exception -> L3f
            Lca:
                boolean r11 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Exception -> L3f
                if (r11 != 0) goto Ld3
                r1.e(r4)     // Catch: java.lang.Exception -> L3f
            Ld3:
                java.lang.String r11 = r10.f     // Catch: java.lang.Exception -> L3f
                r1.c(r11)     // Catch: java.lang.Exception -> L3f
                goto Ldc
            Ld9:
                r11.printStackTrace()
            Ldc:
                if (r1 != 0) goto Le2
                com.mbridge.msdk.foundation.c.b r1 = com.mbridge.msdk.foundation.c.a.a(r2, r3, r0)
            Le2:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.newreward.a.b.c.a.a(int):com.mbridge.msdk.foundation.c.b");
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.mbridge.msdk.newreward.a.b.b bVar = this.e;
            if (bVar != null && this.b != null) {
                try {
                    bVar.a(a(this.d));
                } catch (Exception e) {
                    ad.a("ReqCampaignService", "run: ", e);
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class b implements Runnable {
        private final com.mbridge.msdk.newreward.function.d.a.b a;
        private final com.mbridge.msdk.newreward.a.b.b b;

        public b(com.mbridge.msdk.newreward.function.d.a.b bVar, com.mbridge.msdk.newreward.a.b.b bVar2) {
            this.a = bVar;
            this.b = bVar2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.mbridge.msdk.newreward.function.d.a.b bVar;
            com.mbridge.msdk.newreward.a.b.b bVar2 = this.b;
            if (bVar2 != null && (bVar = this.a) != null) {
                try {
                    bVar2.a(bVar);
                } catch (Exception e) {
                    ad.a("ReqCampaignService", "run: ", e);
                }
            }
        }
    }

    /* renamed from: com.mbridge.msdk.newreward.a.b.c$c  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0309c implements com.mbridge.msdk.newreward.function.d.b.c {
        private final com.mbridge.msdk.newreward.a.b.b a;

        public C0309c(com.mbridge.msdk.newreward.a.b.b bVar) {
            this.a = bVar;
        }

        @Override // com.mbridge.msdk.newreward.function.d.b.c
        public final void a(com.mbridge.msdk.newreward.function.d.a.b bVar, com.mbridge.msdk.newreward.function.d.b.a aVar) {
            MBridgeTaskManager.commonExecute(new b(bVar, this.a));
        }

        @Override // com.mbridge.msdk.newreward.function.d.b.c
        public final void b(com.mbridge.msdk.newreward.function.d.a.b bVar, com.mbridge.msdk.newreward.function.d.b.a aVar, com.mbridge.msdk.newreward.function.d.b.b bVar2) {
            MBridgeTaskManager.commonExecute(new a(bVar, bVar2, true, 401, this.a, aVar.i()));
        }

        @Override // com.mbridge.msdk.newreward.function.d.b.c
        public final void a(com.mbridge.msdk.newreward.function.d.a.b bVar, com.mbridge.msdk.newreward.function.d.b.a aVar, com.mbridge.msdk.newreward.function.d.b.b bVar2) {
            MBridgeTaskManager.commonExecute(new a(bVar, bVar2, false, 402, this.a, aVar.i()));
        }

        @Override // com.mbridge.msdk.newreward.function.d.b.c
        public final void a(com.mbridge.msdk.newreward.function.d.a.b bVar, com.mbridge.msdk.newreward.function.d.b.a aVar, long j, com.mbridge.msdk.newreward.function.d.b.b bVar2) {
            MBridgeTaskManager.commonExecute(new a(bVar, bVar2, false, 405, this.a, aVar.i()));
        }
    }

    public c(com.mbridge.msdk.newreward.a.e eVar) {
        this.a = eVar;
    }

    @Override // com.mbridge.msdk.newreward.a.b.a
    public final void a(Object obj, com.mbridge.msdk.newreward.a.b.b bVar) throws IOException {
        int i;
        int d;
        if (obj != null) {
            try {
                long e = this.a.e();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (e <= 0) {
                    this.a.b(elapsedRealtime);
                    e = elapsedRealtime;
                }
                com.mbridge.msdk.newreward.function.g.d dVar = (com.mbridge.msdk.newreward.function.g.d) obj;
                int b2 = dVar.b();
                String c = dVar.c();
                String d2 = dVar.d();
                String e2 = dVar.e();
                Map<String, String> f = dVar.f();
                com.mbridge.msdk.newreward.function.d.b.h hVar = new com.mbridge.msdk.newreward.function.d.b.h(b2, c, d2, Math.max(this.a.G() - (elapsedRealtime - e), 0L), e2);
                hVar.a(f);
                hVar.b(this.a.x());
                hVar.a((com.mbridge.msdk.newreward.function.d.b.c) new C0309c(bVar));
                byte[] o2 = hVar.o();
                if (o2 != null) {
                    i = o2.length;
                } else {
                    i = 0;
                }
                hVar.a(com.mbridge.msdk.foundation.same.net.h.e.h, String.valueOf(i));
                if (o2 != null && (d = com.mbridge.msdk.foundation.same.net.g.d.f().d()) > 0 && i > d) {
                    hVar.a(1);
                    hVar.b("Content-Type", HttpConnection.FORM_URL_ENCODED);
                }
                com.mbridge.msdk.newreward.function.d.b.f.a().b().a(hVar);
                return;
            } catch (Exception e3) {
                throw new IOException(e3);
            }
        }
        throw new IOException("ReqCampaignService doReq: params is null");
    }
}
