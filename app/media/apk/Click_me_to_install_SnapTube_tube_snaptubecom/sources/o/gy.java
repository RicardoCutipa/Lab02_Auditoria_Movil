package o;

import androidx.core.app.NotificationCompat;
import com.google.firebase.encoders.proto.AtProtobuf;
import com.google.firebase.messaging.reporting.MessagingClientEvent;
/* loaded from: classes2.dex */
public final class gy implements h21 {
    public static final h21 a = new gy();

    /* loaded from: classes2.dex */
    public static final class a implements qc5 {
        public static final a a = new a();
        public static final zg2 b = zg2.a("projectNumber").b(AtProtobuf.b().c(1).a()).a();
        public static final zg2 c = zg2.a("messageId").b(AtProtobuf.b().c(2).a()).a();
        public static final zg2 d = zg2.a("instanceId").b(AtProtobuf.b().c(3).a()).a();
        public static final zg2 e = zg2.a("messageType").b(AtProtobuf.b().c(4).a()).a();
        public static final zg2 f = zg2.a("sdkPlatform").b(AtProtobuf.b().c(5).a()).a();
        public static final zg2 g = zg2.a("packageName").b(AtProtobuf.b().c(6).a()).a();
        public static final zg2 h = zg2.a("collapseKey").b(AtProtobuf.b().c(7).a()).a();
        public static final zg2 i = zg2.a("priority").b(AtProtobuf.b().c(8).a()).a();
        public static final zg2 j = zg2.a("ttl").b(AtProtobuf.b().c(9).a()).a();
        public static final zg2 k = zg2.a("topic").b(AtProtobuf.b().c(10).a()).a();
        public static final zg2 l = zg2.a("bulkId").b(AtProtobuf.b().c(11).a()).a();
        public static final zg2 m = zg2.a(NotificationCompat.CATEGORY_EVENT).b(AtProtobuf.b().c(12).a()).a();
        public static final zg2 n = zg2.a("analyticsLabel").b(AtProtobuf.b().c(13).a()).a();

        /* renamed from: o  reason: collision with root package name */
        public static final zg2 f569o = zg2.a("campaignId").b(AtProtobuf.b().c(14).a()).a();
        public static final zg2 p = zg2.a("composerLabel").b(AtProtobuf.b().c(15).a()).a();

        @Override // o.f32
        /* renamed from: b */
        public void a(MessagingClientEvent messagingClientEvent, rc5 rc5Var) {
            rc5Var.d(b, messagingClientEvent.l());
            rc5Var.e(c, messagingClientEvent.h());
            rc5Var.e(d, messagingClientEvent.g());
            rc5Var.e(e, messagingClientEvent.i());
            rc5Var.e(f, messagingClientEvent.m());
            rc5Var.e(g, messagingClientEvent.j());
            rc5Var.e(h, messagingClientEvent.d());
            rc5Var.c(i, messagingClientEvent.k());
            rc5Var.c(j, messagingClientEvent.o());
            rc5Var.e(k, messagingClientEvent.n());
            rc5Var.d(l, messagingClientEvent.b());
            rc5Var.e(m, messagingClientEvent.f());
            rc5Var.e(n, messagingClientEvent.a());
            rc5Var.d(f569o, messagingClientEvent.c());
            rc5Var.e(p, messagingClientEvent.e());
        }
    }

    /* loaded from: classes2.dex */
    public static final class b implements qc5 {
        public static final b a = new b();
        public static final zg2 b = zg2.a("messagingClientEvent").b(AtProtobuf.b().c(1).a()).a();

        @Override // o.f32
        /* renamed from: b */
        public void a(or4 or4Var, rc5 rc5Var) {
            rc5Var.e(b, or4Var.a());
        }
    }

    /* loaded from: classes2.dex */
    public static final class c implements qc5 {
        public static final c a = new c();
        public static final zg2 b = zg2.d("messagingClientEventExtension");

        @Override // o.f32
        public /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
            j58.a(obj);
            b(null, (rc5) obj2);
        }

        public void b(n66 n66Var, rc5 rc5Var) {
            throw null;
        }
    }

    @Override // o.h21
    public void a(i32 i32Var) {
        i32Var.a(n66.class, c.a);
        i32Var.a(or4.class, b.a);
        i32Var.a(MessagingClientEvent.class, a.a);
    }
}
