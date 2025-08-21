package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.remoteconfig.RemoteConfigConstants$RequestFieldKey;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.extractor.pluginlib.models.Format;
import o.h21;
import o.i32;
import o.qc5;
import o.rc5;
import o.zg2;
import org.mozilla.javascript.NativeSymbol;
/* loaded from: classes2.dex */
public final class a implements h21 {
    public static final h21 a = new a();

    /* renamed from: com.google.firebase.crashlytics.internal.model.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0261a implements qc5 {
        public static final C0261a a = new C0261a();
        public static final zg2 b = zg2.d("pid");
        public static final zg2 c = zg2.d("processName");
        public static final zg2 d = zg2.d("reasonCode");
        public static final zg2 e = zg2.d("importance");
        public static final zg2 f = zg2.d("pss");
        public static final zg2 g = zg2.d("rss");
        public static final zg2 h = zg2.d(CampaignEx.JSON_KEY_TIMESTAMP);
        public static final zg2 i = zg2.d("traceFile");

        @Override // o.f32
        /* renamed from: b */
        public void a(CrashlyticsReport.a aVar, rc5 rc5Var) {
            rc5Var.c(b, aVar.c());
            rc5Var.e(c, aVar.d());
            rc5Var.c(d, aVar.f());
            rc5Var.c(e, aVar.b());
            rc5Var.d(f, aVar.e());
            rc5Var.d(g, aVar.g());
            rc5Var.d(h, aVar.h());
            rc5Var.e(i, aVar.i());
        }
    }

    /* loaded from: classes2.dex */
    public static final class b implements qc5 {
        public static final b a = new b();
        public static final zg2 b = zg2.d("key");
        public static final zg2 c = zg2.d("value");

        @Override // o.f32
        /* renamed from: b */
        public void a(CrashlyticsReport.c cVar, rc5 rc5Var) {
            rc5Var.e(b, cVar.b());
            rc5Var.e(c, cVar.c());
        }
    }

    /* loaded from: classes2.dex */
    public static final class c implements qc5 {
        public static final c a = new c();
        public static final zg2 b = zg2.d(RemoteConfigConstants$RequestFieldKey.SDK_VERSION);
        public static final zg2 c = zg2.d("gmpAppId");
        public static final zg2 d = zg2.d("platform");
        public static final zg2 e = zg2.d("installationUuid");
        public static final zg2 f = zg2.d("buildVersion");
        public static final zg2 g = zg2.d("displayVersion");
        public static final zg2 h = zg2.d("session");
        public static final zg2 i = zg2.d("ndkPayload");

        @Override // o.f32
        /* renamed from: b */
        public void a(CrashlyticsReport crashlyticsReport, rc5 rc5Var) {
            rc5Var.e(b, crashlyticsReport.i());
            rc5Var.e(c, crashlyticsReport.e());
            rc5Var.c(d, crashlyticsReport.h());
            rc5Var.e(e, crashlyticsReport.f());
            rc5Var.e(f, crashlyticsReport.c());
            rc5Var.e(g, crashlyticsReport.d());
            rc5Var.e(h, crashlyticsReport.j());
            rc5Var.e(i, crashlyticsReport.g());
        }
    }

    /* loaded from: classes2.dex */
    public static final class d implements qc5 {
        public static final d a = new d();
        public static final zg2 b = zg2.d("files");
        public static final zg2 c = zg2.d("orgId");

        @Override // o.f32
        /* renamed from: b */
        public void a(CrashlyticsReport.d dVar, rc5 rc5Var) {
            rc5Var.e(b, dVar.b());
            rc5Var.e(c, dVar.c());
        }
    }

    /* loaded from: classes2.dex */
    public static final class e implements qc5 {
        public static final e a = new e();
        public static final zg2 b = zg2.d("filename");
        public static final zg2 c = zg2.d("contents");

        @Override // o.f32
        /* renamed from: b */
        public void a(CrashlyticsReport.d.b bVar, rc5 rc5Var) {
            rc5Var.e(b, bVar.c());
            rc5Var.e(c, bVar.b());
        }
    }

    /* loaded from: classes2.dex */
    public static final class f implements qc5 {
        public static final f a = new f();
        public static final zg2 b = zg2.d("identifier");
        public static final zg2 c = zg2.d("version");
        public static final zg2 d = zg2.d("displayVersion");
        public static final zg2 e = zg2.d("organization");
        public static final zg2 f = zg2.d("installationUuid");
        public static final zg2 g = zg2.d("developmentPlatform");
        public static final zg2 h = zg2.d("developmentPlatformVersion");

        @Override // o.f32
        /* renamed from: b */
        public void a(CrashlyticsReport.e.a aVar, rc5 rc5Var) {
            rc5Var.e(b, aVar.e());
            rc5Var.e(c, aVar.h());
            rc5Var.e(d, aVar.d());
            rc5Var.e(e, aVar.g());
            rc5Var.e(f, aVar.f());
            rc5Var.e(g, aVar.b());
            rc5Var.e(h, aVar.c());
        }
    }

    /* loaded from: classes2.dex */
    public static final class g implements qc5 {
        public static final g a = new g();
        public static final zg2 b = zg2.d("clsId");

        @Override // o.f32
        /* renamed from: b */
        public void a(CrashlyticsReport.e.a.b bVar, rc5 rc5Var) {
            rc5Var.e(b, bVar.a());
        }
    }

    /* loaded from: classes2.dex */
    public static final class h implements qc5 {
        public static final h a = new h();
        public static final zg2 b = zg2.d("arch");
        public static final zg2 c = zg2.d(GuardianManager.MODEL);
        public static final zg2 d = zg2.d("cores");
        public static final zg2 e = zg2.d("ram");
        public static final zg2 f = zg2.d("diskSpace");
        public static final zg2 g = zg2.d("simulator");
        public static final zg2 h = zg2.d(RemoteConfigConstants$ResponseFieldKey.STATE);
        public static final zg2 i = zg2.d("manufacturer");
        public static final zg2 j = zg2.d("modelClass");

        @Override // o.f32
        /* renamed from: b */
        public void a(CrashlyticsReport.e.c cVar, rc5 rc5Var) {
            rc5Var.c(b, cVar.b());
            rc5Var.e(c, cVar.f());
            rc5Var.c(d, cVar.c());
            rc5Var.d(e, cVar.h());
            rc5Var.d(f, cVar.d());
            rc5Var.b(g, cVar.j());
            rc5Var.c(h, cVar.i());
            rc5Var.e(i, cVar.e());
            rc5Var.e(j, cVar.g());
        }
    }

    /* loaded from: classes2.dex */
    public static final class i implements qc5 {
        public static final i a = new i();
        public static final zg2 b = zg2.d("generator");
        public static final zg2 c = zg2.d("identifier");
        public static final zg2 d = zg2.d("startedAt");
        public static final zg2 e = zg2.d("endedAt");
        public static final zg2 f = zg2.d("crashed");
        public static final zg2 g = zg2.d(MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        public static final zg2 h = zg2.d("user");
        public static final zg2 i = zg2.d("os");
        public static final zg2 j = zg2.d("device");
        public static final zg2 k = zg2.d(DbParams.TABLE_EVENTS);
        public static final zg2 l = zg2.d("generatorType");

        @Override // o.f32
        /* renamed from: b */
        public void a(CrashlyticsReport.e eVar, rc5 rc5Var) {
            rc5Var.e(b, eVar.f());
            rc5Var.e(c, eVar.i());
            rc5Var.d(d, eVar.k());
            rc5Var.e(e, eVar.d());
            rc5Var.b(f, eVar.m());
            rc5Var.e(g, eVar.b());
            rc5Var.e(h, eVar.l());
            rc5Var.e(i, eVar.j());
            rc5Var.e(j, eVar.c());
            rc5Var.e(k, eVar.e());
            rc5Var.c(l, eVar.g());
        }
    }

    /* loaded from: classes2.dex */
    public static final class j implements qc5 {
        public static final j a = new j();
        public static final zg2 b = zg2.d("execution");
        public static final zg2 c = zg2.d("customAttributes");
        public static final zg2 d = zg2.d("internalKeys");
        public static final zg2 e = zg2.d("background");
        public static final zg2 f = zg2.d("uiOrientation");

        @Override // o.f32
        /* renamed from: b */
        public void a(CrashlyticsReport.e.d.a aVar, rc5 rc5Var) {
            rc5Var.e(b, aVar.d());
            rc5Var.e(c, aVar.c());
            rc5Var.e(d, aVar.e());
            rc5Var.e(e, aVar.b());
            rc5Var.c(f, aVar.f());
        }
    }

    /* loaded from: classes2.dex */
    public static final class k implements qc5 {
        public static final k a = new k();
        public static final zg2 b = zg2.d("baseAddress");
        public static final zg2 c = zg2.d(Format.Fields.SIZE);
        public static final zg2 d = zg2.d("name");
        public static final zg2 e = zg2.d("uuid");

        @Override // o.f32
        /* renamed from: b */
        public void a(CrashlyticsReport.e.d.a.b.AbstractC0249a abstractC0249a, rc5 rc5Var) {
            rc5Var.d(b, abstractC0249a.b());
            rc5Var.d(c, abstractC0249a.d());
            rc5Var.e(d, abstractC0249a.c());
            rc5Var.e(e, abstractC0249a.f());
        }
    }

    /* loaded from: classes2.dex */
    public static final class l implements qc5 {
        public static final l a = new l();
        public static final zg2 b = zg2.d("threads");
        public static final zg2 c = zg2.d("exception");
        public static final zg2 d = zg2.d("appExitInfo");
        public static final zg2 e = zg2.d("signal");
        public static final zg2 f = zg2.d("binaries");

        @Override // o.f32
        /* renamed from: b */
        public void a(CrashlyticsReport.e.d.a.b bVar, rc5 rc5Var) {
            rc5Var.e(b, bVar.f());
            rc5Var.e(c, bVar.d());
            rc5Var.e(d, bVar.b());
            rc5Var.e(e, bVar.e());
            rc5Var.e(f, bVar.c());
        }
    }

    /* loaded from: classes2.dex */
    public static final class m implements qc5 {
        public static final m a = new m();
        public static final zg2 b = zg2.d("type");
        public static final zg2 c = zg2.d("reason");
        public static final zg2 d = zg2.d(com.mbridge.msdk.foundation.entity.b.JSON_KEY_FRAME_ADS);
        public static final zg2 e = zg2.d("causedBy");
        public static final zg2 f = zg2.d("overflowCount");

        @Override // o.f32
        /* renamed from: b */
        public void a(CrashlyticsReport.e.d.a.b.c cVar, rc5 rc5Var) {
            rc5Var.e(b, cVar.f());
            rc5Var.e(c, cVar.e());
            rc5Var.e(d, cVar.c());
            rc5Var.e(e, cVar.b());
            rc5Var.c(f, cVar.d());
        }
    }

    /* loaded from: classes2.dex */
    public static final class n implements qc5 {
        public static final n a = new n();
        public static final zg2 b = zg2.d("name");
        public static final zg2 c = zg2.d("code");
        public static final zg2 d = zg2.d("address");

        @Override // o.f32
        /* renamed from: b */
        public void a(CrashlyticsReport.e.d.a.b.AbstractC0253d abstractC0253d, rc5 rc5Var) {
            rc5Var.e(b, abstractC0253d.d());
            rc5Var.e(c, abstractC0253d.c());
            rc5Var.d(d, abstractC0253d.b());
        }
    }

    /* loaded from: classes2.dex */
    public static final class o implements qc5 {
        public static final o a = new o();
        public static final zg2 b = zg2.d("name");
        public static final zg2 c = zg2.d("importance");
        public static final zg2 d = zg2.d(com.mbridge.msdk.foundation.entity.b.JSON_KEY_FRAME_ADS);

        @Override // o.f32
        /* renamed from: b */
        public void a(CrashlyticsReport.e.d.a.b.AbstractC0255e abstractC0255e, rc5 rc5Var) {
            rc5Var.e(b, abstractC0255e.d());
            rc5Var.c(c, abstractC0255e.c());
            rc5Var.e(d, abstractC0255e.b());
        }
    }

    /* loaded from: classes2.dex */
    public static final class p implements qc5 {
        public static final p a = new p();
        public static final zg2 b = zg2.d("pc");
        public static final zg2 c = zg2.d(NativeSymbol.TYPE_NAME);
        public static final zg2 d = zg2.d("file");
        public static final zg2 e = zg2.d("offset");
        public static final zg2 f = zg2.d("importance");

        @Override // o.f32
        /* renamed from: b */
        public void a(CrashlyticsReport.e.d.a.b.AbstractC0255e.AbstractC0257b abstractC0257b, rc5 rc5Var) {
            rc5Var.d(b, abstractC0257b.e());
            rc5Var.e(c, abstractC0257b.f());
            rc5Var.e(d, abstractC0257b.b());
            rc5Var.d(e, abstractC0257b.d());
            rc5Var.c(f, abstractC0257b.c());
        }
    }

    /* loaded from: classes2.dex */
    public static final class q implements qc5 {
        public static final q a = new q();
        public static final zg2 b = zg2.d("batteryLevel");
        public static final zg2 c = zg2.d("batteryVelocity");
        public static final zg2 d = zg2.d("proximityOn");
        public static final zg2 e = zg2.d("orientation");
        public static final zg2 f = zg2.d("ramUsed");
        public static final zg2 g = zg2.d("diskUsed");

        @Override // o.f32
        /* renamed from: b */
        public void a(CrashlyticsReport.e.d.c cVar, rc5 rc5Var) {
            rc5Var.e(b, cVar.b());
            rc5Var.c(c, cVar.c());
            rc5Var.b(d, cVar.g());
            rc5Var.c(e, cVar.e());
            rc5Var.d(f, cVar.f());
            rc5Var.d(g, cVar.d());
        }
    }

    /* loaded from: classes2.dex */
    public static final class r implements qc5 {
        public static final r a = new r();
        public static final zg2 b = zg2.d(CampaignEx.JSON_KEY_TIMESTAMP);
        public static final zg2 c = zg2.d("type");
        public static final zg2 d = zg2.d(MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        public static final zg2 e = zg2.d("device");
        public static final zg2 f = zg2.d("log");

        @Override // o.f32
        /* renamed from: b */
        public void a(CrashlyticsReport.e.d dVar, rc5 rc5Var) {
            rc5Var.d(b, dVar.e());
            rc5Var.e(c, dVar.f());
            rc5Var.e(d, dVar.b());
            rc5Var.e(e, dVar.c());
            rc5Var.e(f, dVar.d());
        }
    }

    /* loaded from: classes2.dex */
    public static final class s implements qc5 {
        public static final s a = new s();
        public static final zg2 b = zg2.d("content");

        @Override // o.f32
        /* renamed from: b */
        public void a(CrashlyticsReport.e.d.AbstractC0259d abstractC0259d, rc5 rc5Var) {
            rc5Var.e(b, abstractC0259d.b());
        }
    }

    /* loaded from: classes2.dex */
    public static final class t implements qc5 {
        public static final t a = new t();
        public static final zg2 b = zg2.d("platform");
        public static final zg2 c = zg2.d("version");
        public static final zg2 d = zg2.d("buildVersion");
        public static final zg2 e = zg2.d("jailbroken");

        @Override // o.f32
        /* renamed from: b */
        public void a(CrashlyticsReport.e.AbstractC0260e abstractC0260e, rc5 rc5Var) {
            rc5Var.c(b, abstractC0260e.c());
            rc5Var.e(c, abstractC0260e.d());
            rc5Var.e(d, abstractC0260e.b());
            rc5Var.b(e, abstractC0260e.e());
        }
    }

    /* loaded from: classes2.dex */
    public static final class u implements qc5 {
        public static final u a = new u();
        public static final zg2 b = zg2.d("identifier");

        @Override // o.f32
        /* renamed from: b */
        public void a(CrashlyticsReport.e.f fVar, rc5 rc5Var) {
            rc5Var.e(b, fVar.b());
        }
    }

    @Override // o.h21
    public void a(i32 i32Var) {
        c cVar = c.a;
        i32Var.a(CrashlyticsReport.class, cVar);
        i32Var.a(com.google.firebase.crashlytics.internal.model.b.class, cVar);
        i iVar = i.a;
        i32Var.a(CrashlyticsReport.e.class, iVar);
        i32Var.a(com.google.firebase.crashlytics.internal.model.g.class, iVar);
        f fVar = f.a;
        i32Var.a(CrashlyticsReport.e.a.class, fVar);
        i32Var.a(com.google.firebase.crashlytics.internal.model.h.class, fVar);
        g gVar = g.a;
        i32Var.a(CrashlyticsReport.e.a.b.class, gVar);
        i32Var.a(com.google.firebase.crashlytics.internal.model.i.class, gVar);
        u uVar = u.a;
        i32Var.a(CrashlyticsReport.e.f.class, uVar);
        i32Var.a(v.class, uVar);
        t tVar = t.a;
        i32Var.a(CrashlyticsReport.e.AbstractC0260e.class, tVar);
        i32Var.a(com.google.firebase.crashlytics.internal.model.u.class, tVar);
        h hVar = h.a;
        i32Var.a(CrashlyticsReport.e.c.class, hVar);
        i32Var.a(com.google.firebase.crashlytics.internal.model.j.class, hVar);
        r rVar = r.a;
        i32Var.a(CrashlyticsReport.e.d.class, rVar);
        i32Var.a(com.google.firebase.crashlytics.internal.model.k.class, rVar);
        j jVar = j.a;
        i32Var.a(CrashlyticsReport.e.d.a.class, jVar);
        i32Var.a(com.google.firebase.crashlytics.internal.model.l.class, jVar);
        l lVar = l.a;
        i32Var.a(CrashlyticsReport.e.d.a.b.class, lVar);
        i32Var.a(com.google.firebase.crashlytics.internal.model.m.class, lVar);
        o oVar = o.a;
        i32Var.a(CrashlyticsReport.e.d.a.b.AbstractC0255e.class, oVar);
        i32Var.a(com.google.firebase.crashlytics.internal.model.q.class, oVar);
        p pVar = p.a;
        i32Var.a(CrashlyticsReport.e.d.a.b.AbstractC0255e.AbstractC0257b.class, pVar);
        i32Var.a(com.google.firebase.crashlytics.internal.model.r.class, pVar);
        m mVar = m.a;
        i32Var.a(CrashlyticsReport.e.d.a.b.c.class, mVar);
        i32Var.a(com.google.firebase.crashlytics.internal.model.o.class, mVar);
        C0261a c0261a = C0261a.a;
        i32Var.a(CrashlyticsReport.a.class, c0261a);
        i32Var.a(com.google.firebase.crashlytics.internal.model.c.class, c0261a);
        n nVar = n.a;
        i32Var.a(CrashlyticsReport.e.d.a.b.AbstractC0253d.class, nVar);
        i32Var.a(com.google.firebase.crashlytics.internal.model.p.class, nVar);
        k kVar = k.a;
        i32Var.a(CrashlyticsReport.e.d.a.b.AbstractC0249a.class, kVar);
        i32Var.a(com.google.firebase.crashlytics.internal.model.n.class, kVar);
        b bVar = b.a;
        i32Var.a(CrashlyticsReport.c.class, bVar);
        i32Var.a(com.google.firebase.crashlytics.internal.model.d.class, bVar);
        q qVar = q.a;
        i32Var.a(CrashlyticsReport.e.d.c.class, qVar);
        i32Var.a(com.google.firebase.crashlytics.internal.model.s.class, qVar);
        s sVar = s.a;
        i32Var.a(CrashlyticsReport.e.d.AbstractC0259d.class, sVar);
        i32Var.a(com.google.firebase.crashlytics.internal.model.t.class, sVar);
        d dVar = d.a;
        i32Var.a(CrashlyticsReport.d.class, dVar);
        i32Var.a(com.google.firebase.crashlytics.internal.model.e.class, dVar);
        e eVar = e.a;
        i32Var.a(CrashlyticsReport.d.b.class, eVar);
        i32Var.a(com.google.firebase.crashlytics.internal.model.f.class, eVar);
    }
}
