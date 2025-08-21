package com.google.android.datatransport.cct.internal;

import com.google.firebase.remoteconfig.RemoteConfigConstants$RequestFieldKey;
import com.mopub.mraid.ImpressionData;
import com.snaptube.ad.guardian.GuardianManager;
import o.dh;
import o.h21;
import o.i32;
import o.ka4;
import o.my;
import o.oy;
import o.q80;
import o.qc5;
import o.rc5;
import o.ua4;
import o.xy;
import o.yy;
import o.zg2;
/* loaded from: classes2.dex */
public final class a implements h21 {
    public static final h21 a = new a();

    /* renamed from: com.google.android.datatransport.cct.internal.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0204a implements qc5 {
        public static final C0204a a = new C0204a();
        public static final zg2 b = zg2.d(RemoteConfigConstants$RequestFieldKey.SDK_VERSION);
        public static final zg2 c = zg2.d(GuardianManager.MODEL);
        public static final zg2 d = zg2.d("hardware");
        public static final zg2 e = zg2.d("device");
        public static final zg2 f = zg2.d("product");
        public static final zg2 g = zg2.d("osBuild");
        public static final zg2 h = zg2.d("manufacturer");
        public static final zg2 i = zg2.d("fingerprint");
        public static final zg2 j = zg2.d("locale");
        public static final zg2 k = zg2.d(ImpressionData.COUNTRY);
        public static final zg2 l = zg2.d("mccMnc");
        public static final zg2 m = zg2.d("applicationBuild");

        @Override // o.f32
        /* renamed from: b */
        public void a(dh dhVar, rc5 rc5Var) {
            rc5Var.e(b, dhVar.m());
            rc5Var.e(c, dhVar.j());
            rc5Var.e(d, dhVar.f());
            rc5Var.e(e, dhVar.d());
            rc5Var.e(f, dhVar.l());
            rc5Var.e(g, dhVar.k());
            rc5Var.e(h, dhVar.h());
            rc5Var.e(i, dhVar.e());
            rc5Var.e(j, dhVar.g());
            rc5Var.e(k, dhVar.c());
            rc5Var.e(l, dhVar.i());
            rc5Var.e(m, dhVar.b());
        }
    }

    /* loaded from: classes2.dex */
    public static final class b implements qc5 {
        public static final b a = new b();
        public static final zg2 b = zg2.d("logRequest");

        @Override // o.f32
        /* renamed from: b */
        public void a(q80 q80Var, rc5 rc5Var) {
            rc5Var.e(b, q80Var.c());
        }
    }

    /* loaded from: classes2.dex */
    public static final class c implements qc5 {
        public static final c a = new c();
        public static final zg2 b = zg2.d("clientType");
        public static final zg2 c = zg2.d("androidClientInfo");

        @Override // o.f32
        /* renamed from: b */
        public void a(ClientInfo clientInfo, rc5 rc5Var) {
            rc5Var.e(b, clientInfo.c());
            rc5Var.e(c, clientInfo.b());
        }
    }

    /* loaded from: classes2.dex */
    public static final class d implements qc5 {
        public static final d a = new d();
        public static final zg2 b = zg2.d("eventTimeMs");
        public static final zg2 c = zg2.d("eventCode");
        public static final zg2 d = zg2.d("eventUptimeMs");
        public static final zg2 e = zg2.d("sourceExtension");
        public static final zg2 f = zg2.d("sourceExtensionJsonProto3");
        public static final zg2 g = zg2.d("timezoneOffsetSeconds");
        public static final zg2 h = zg2.d("networkConnectionInfo");

        @Override // o.f32
        /* renamed from: b */
        public void a(ka4 ka4Var, rc5 rc5Var) {
            rc5Var.d(b, ka4Var.c());
            rc5Var.e(c, ka4Var.b());
            rc5Var.d(d, ka4Var.d());
            rc5Var.e(e, ka4Var.f());
            rc5Var.e(f, ka4Var.g());
            rc5Var.d(g, ka4Var.h());
            rc5Var.e(h, ka4Var.e());
        }
    }

    /* loaded from: classes2.dex */
    public static final class e implements qc5 {
        public static final e a = new e();
        public static final zg2 b = zg2.d("requestTimeMs");
        public static final zg2 c = zg2.d("requestUptimeMs");
        public static final zg2 d = zg2.d("clientInfo");
        public static final zg2 e = zg2.d("logSource");
        public static final zg2 f = zg2.d("logSourceName");
        public static final zg2 g = zg2.d("logEvent");
        public static final zg2 h = zg2.d("qosTier");

        @Override // o.f32
        /* renamed from: b */
        public void a(ua4 ua4Var, rc5 rc5Var) {
            rc5Var.d(b, ua4Var.g());
            rc5Var.d(c, ua4Var.h());
            rc5Var.e(d, ua4Var.b());
            rc5Var.e(e, ua4Var.d());
            rc5Var.e(f, ua4Var.e());
            rc5Var.e(g, ua4Var.c());
            rc5Var.e(h, ua4Var.f());
        }
    }

    /* loaded from: classes2.dex */
    public static final class f implements qc5 {
        public static final f a = new f();
        public static final zg2 b = zg2.d(GuardianManager.NETWORK_TYPE);
        public static final zg2 c = zg2.d("mobileSubtype");

        @Override // o.f32
        /* renamed from: b */
        public void a(NetworkConnectionInfo networkConnectionInfo, rc5 rc5Var) {
            rc5Var.e(b, networkConnectionInfo.c());
            rc5Var.e(c, networkConnectionInfo.b());
        }
    }

    @Override // o.h21
    public void a(i32 i32Var) {
        b bVar = b.a;
        i32Var.a(q80.class, bVar);
        i32Var.a(oy.class, bVar);
        e eVar = e.a;
        i32Var.a(ua4.class, eVar);
        i32Var.a(yy.class, eVar);
        c cVar = c.a;
        i32Var.a(ClientInfo.class, cVar);
        i32Var.a(com.google.android.datatransport.cct.internal.b.class, cVar);
        C0204a c0204a = C0204a.a;
        i32Var.a(dh.class, c0204a);
        i32Var.a(my.class, c0204a);
        d dVar = d.a;
        i32Var.a(ka4.class, dVar);
        i32Var.a(xy.class, dVar);
        f fVar = f.a;
        i32Var.a(NetworkConnectionInfo.class, fVar);
        i32Var.a(com.google.android.datatransport.cct.internal.c.class, fVar);
    }
}
