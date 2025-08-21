package o;

import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.firebase.encoders.proto.AtProtobuf;
/* loaded from: classes2.dex */
public final class fy implements h21 {
    public static final h21 a = new fy();

    /* loaded from: classes2.dex */
    public static final class a implements qc5 {
        public static final a a = new a();
        public static final zg2 b = zg2.a("window").b(AtProtobuf.b().c(1).a()).a();
        public static final zg2 c = zg2.a("logSourceMetrics").b(AtProtobuf.b().c(2).a()).a();
        public static final zg2 d = zg2.a("globalMetrics").b(AtProtobuf.b().c(3).a()).a();
        public static final zg2 e = zg2.a("appNamespace").b(AtProtobuf.b().c(4).a()).a();

        @Override // o.f32
        /* renamed from: b */
        public void a(ht0 ht0Var, rc5 rc5Var) {
            rc5Var.e(b, ht0Var.d());
            rc5Var.e(c, ht0Var.c());
            rc5Var.e(d, ht0Var.b());
            rc5Var.e(e, ht0Var.a());
        }
    }

    /* loaded from: classes2.dex */
    public static final class b implements qc5 {
        public static final b a = new b();
        public static final zg2 b = zg2.a("storageMetrics").b(AtProtobuf.b().c(1).a()).a();

        @Override // o.f32
        /* renamed from: b */
        public void a(my2 my2Var, rc5 rc5Var) {
            rc5Var.e(b, my2Var.a());
        }
    }

    /* loaded from: classes2.dex */
    public static final class c implements qc5 {
        public static final c a = new c();
        public static final zg2 b = zg2.a("eventsDroppedCount").b(AtProtobuf.b().c(1).a()).a();
        public static final zg2 c = zg2.a("reason").b(AtProtobuf.b().c(3).a()).a();

        @Override // o.f32
        /* renamed from: b */
        public void a(LogEventDropped logEventDropped, rc5 rc5Var) {
            rc5Var.d(b, logEventDropped.a());
            rc5Var.e(c, logEventDropped.b());
        }
    }

    /* loaded from: classes2.dex */
    public static final class d implements qc5 {
        public static final d a = new d();
        public static final zg2 b = zg2.a("logSource").b(AtProtobuf.b().c(1).a()).a();
        public static final zg2 c = zg2.a("logEventDropped").b(AtProtobuf.b().c(2).a()).a();

        @Override // o.f32
        /* renamed from: b */
        public void a(wa4 wa4Var, rc5 rc5Var) {
            rc5Var.e(b, wa4Var.b());
            rc5Var.e(c, wa4Var.a());
        }
    }

    /* loaded from: classes2.dex */
    public static final class e implements qc5 {
        public static final e a = new e();
        public static final zg2 b = zg2.d("clientMetrics");

        @Override // o.f32
        public /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
            j58.a(obj);
            b(null, (rc5) obj2);
        }

        public void b(o66 o66Var, rc5 rc5Var) {
            throw null;
        }
    }

    /* loaded from: classes2.dex */
    public static final class f implements qc5 {
        public static final f a = new f();
        public static final zg2 b = zg2.a("currentCacheSizeBytes").b(AtProtobuf.b().c(1).a()).a();
        public static final zg2 c = zg2.a("maxCacheSizeBytes").b(AtProtobuf.b().c(2).a()).a();

        @Override // o.f32
        /* renamed from: b */
        public void a(cp7 cp7Var, rc5 rc5Var) {
            rc5Var.d(b, cp7Var.a());
            rc5Var.d(c, cp7Var.b());
        }
    }

    /* loaded from: classes2.dex */
    public static final class g implements qc5 {
        public static final g a = new g();
        public static final zg2 b = zg2.a("startMs").b(AtProtobuf.b().c(1).a()).a();
        public static final zg2 c = zg2.a("endMs").b(AtProtobuf.b().c(2).a()).a();

        @Override // o.f32
        /* renamed from: b */
        public void a(j38 j38Var, rc5 rc5Var) {
            rc5Var.d(b, j38Var.b());
            rc5Var.d(c, j38Var.a());
        }
    }

    @Override // o.h21
    public void a(i32 i32Var) {
        i32Var.a(o66.class, e.a);
        i32Var.a(ht0.class, a.a);
        i32Var.a(j38.class, g.a);
        i32Var.a(wa4.class, d.a);
        i32Var.a(LogEventDropped.class, c.a);
        i32Var.a(my2.class, b.a);
        i32Var.a(cp7.class, f.a);
    }
}
