package com.mbridge.msdk.newreward.a.b;

import android.text.TextUtils;
import com.mbridge.msdk.e.a.p;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.newreward.function.common.MBridgeTaskManager;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import org.jsoup.helper.HttpConnection;
/* loaded from: classes3.dex */
public final class k implements com.mbridge.msdk.newreward.a.b.a {

    /* loaded from: classes3.dex */
    public static class a implements Runnable {
        private final com.mbridge.msdk.foundation.c.b a;
        private final com.mbridge.msdk.newreward.a.b.b b;

        public a(com.mbridge.msdk.foundation.c.b bVar, com.mbridge.msdk.newreward.a.b.b bVar2) {
            this.a = bVar;
            this.b = bVar2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.mbridge.msdk.foundation.c.b bVar;
            com.mbridge.msdk.newreward.a.b.b bVar2 = this.b;
            if (bVar2 != null && (bVar = this.a) != null) {
                bVar2.a(bVar);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class b implements Runnable {
        private JSONObject a;
        private final com.mbridge.msdk.newreward.a.b.b b;

        public b(JSONObject jSONObject, com.mbridge.msdk.newreward.a.b.b bVar) {
            this.a = jSONObject;
            this.b = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.mbridge.msdk.videocommon.d.a aVar;
            if (this.b != null && this.a != null) {
                try {
                    String k = com.mbridge.msdk.foundation.controller.c.m().k();
                    if (ai.a(this.a)) {
                        JSONObject optJSONObject = this.a.optJSONObject("data");
                        this.a = optJSONObject;
                        if (optJSONObject != null) {
                            if (optJSONObject.optInt("vtag_status", 0) == 1) {
                                String g = com.mbridge.msdk.videocommon.d.b.a().g(k);
                                if (!TextUtils.isEmpty(g)) {
                                    this.a = com.mbridge.msdk.c.h.a().a(new JSONObject(g), this.a);
                                }
                            }
                            this.a.put("current_time", System.currentTimeMillis());
                            com.mbridge.msdk.videocommon.d.b.a().b(k, this.a.toString());
                            aVar = com.mbridge.msdk.videocommon.d.a.a(this.a.toString());
                            this.b.a(aVar);
                        }
                    } else {
                        com.mbridge.msdk.videocommon.d.b.a().f(k);
                    }
                    aVar = null;
                    this.b.a(aVar);
                } catch (Throwable th) {
                    ad.b("ReqRewardSettingService", th.getMessage());
                }
            }
        }
    }

    @Override // com.mbridge.msdk.newreward.a.b.a
    public final void a(Object obj, com.mbridge.msdk.newreward.a.b.b bVar) throws IOException {
        String str;
        int i;
        int d;
        String a2;
        if (obj != null) {
            com.mbridge.msdk.newreward.function.g.c cVar = (com.mbridge.msdk.newreward.function.g.c) obj;
            cVar.b(com.mbridge.msdk.newreward.function.d.b.g.a);
            if (com.mbridge.msdk.videocommon.d.b.a().d()) {
                return;
            }
            com.mbridge.msdk.videocommon.d.b.a().a(true);
            try {
                com.mbridge.msdk.videocommon.d.a e = com.mbridge.msdk.videocommon.d.b.a().e();
                if (e == null) {
                    a2 = "";
                } else {
                    a2 = e.a();
                }
                cVar.b(a2);
            } catch (Throwable th) {
                ad.b("ReqRewardSettingService", th.getMessage());
            }
            try {
                if (com.mbridge.msdk.foundation.same.net.g.d.f().r) {
                    str = com.mbridge.msdk.foundation.same.net.g.d.f().J;
                } else {
                    str = com.mbridge.msdk.foundation.same.net.g.d.f().I;
                }
                if (com.mbridge.msdk.foundation.same.net.g.d.f().r) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("uri", str);
                    jSONObject.put("data", cVar.d());
                    com.mbridge.msdk.foundation.same.net.m.a().a(com.mbridge.msdk.foundation.same.net.g.d.f().l, com.mbridge.msdk.foundation.same.net.g.d.f().p, jSONObject.toString(), true, new c(bVar));
                    return;
                }
                com.mbridge.msdk.newreward.function.d.b.g gVar = new com.mbridge.msdk.newreward.function.d.b.g(str);
                gVar.a(cVar.c());
                gVar.a((com.mbridge.msdk.newreward.function.d.b.e) new c(bVar));
                byte[] o2 = gVar.o();
                if (o2 != null) {
                    i = o2.length;
                } else {
                    i = 0;
                }
                HashMap hashMap = new HashMap();
                hashMap.put(com.mbridge.msdk.foundation.same.net.h.e.h, String.valueOf(i));
                gVar.a((Map<String, String>) hashMap);
                if (o2 != null && (d = com.mbridge.msdk.foundation.same.net.g.d.f().d()) > 0 && i > d) {
                    gVar.a(1);
                    gVar.a("Content-Type", HttpConnection.FORM_URL_ENCODED);
                }
                com.mbridge.msdk.newreward.function.d.b.f.a().a(gVar);
                return;
            } catch (Exception e2) {
                throw new IOException(e2);
            }
        }
        throw new IOException("ReqRewardSettingService doReq: params is null");
    }

    /* loaded from: classes3.dex */
    public static final class c implements com.mbridge.msdk.foundation.same.net.e<JSONObject>, com.mbridge.msdk.newreward.function.d.b.e {
        private final com.mbridge.msdk.newreward.a.b.b a;

        public c(com.mbridge.msdk.newreward.a.b.b bVar) {
            this.a = bVar;
        }

        @Override // com.mbridge.msdk.newreward.function.d.b.e
        public final void a(JSONObject jSONObject, p<JSONObject> pVar) {
            com.mbridge.msdk.videocommon.d.b.a().a(false);
            MBridgeTaskManager.commonExecute(new b(jSONObject, this.a));
        }

        @Override // com.mbridge.msdk.foundation.same.net.e
        public final void onCancel() {
        }

        @Override // com.mbridge.msdk.foundation.same.net.e
        public final void onError(com.mbridge.msdk.foundation.same.net.b.a aVar) {
            com.mbridge.msdk.videocommon.d.b.a().a(false);
            MBridgeTaskManager.commonExecute(new a(new com.mbridge.msdk.foundation.c.b(880002, aVar.getMessage()), this.a));
        }

        @Override // com.mbridge.msdk.foundation.same.net.e
        public final void onFinish() {
        }

        @Override // com.mbridge.msdk.foundation.same.net.e
        public final void onNetworking() {
        }

        @Override // com.mbridge.msdk.foundation.same.net.e
        public final void onPreExecute() {
        }

        @Override // com.mbridge.msdk.foundation.same.net.e
        public final void onProgressChange(long j, long j2) {
        }

        @Override // com.mbridge.msdk.foundation.same.net.e
        public final void onRetry() {
        }

        @Override // com.mbridge.msdk.foundation.same.net.e
        public final void onSuccess(com.mbridge.msdk.foundation.same.net.k<JSONObject> kVar) {
            com.mbridge.msdk.videocommon.d.b.a().a(false);
            MBridgeTaskManager.commonExecute(new b(kVar.c, this.a));
        }

        @Override // com.mbridge.msdk.newreward.function.d.b.e
        public final void a(p<JSONObject> pVar, com.mbridge.msdk.newreward.function.d.b.d dVar) {
            com.mbridge.msdk.videocommon.d.b.a().a(false);
            MBridgeTaskManager.commonExecute(new a(new com.mbridge.msdk.foundation.c.b(880002, dVar.a()), this.a));
        }
    }
}
