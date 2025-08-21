package o;

import android.content.Context;
import android.database.Cursor;
import com.snaptube.media.MediaDBException;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.media.model.IPlaylist;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.util.ProductionEnv;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import rx.Emitter;
/* loaded from: classes3.dex */
public class ul4 implements lc3 {
    public final tl4 a;

    /* loaded from: classes3.dex */
    public class a extends e0 {
        public final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super();
            this.a = str;
        }

        @Override // o.ul4.e0
        /* renamed from: b */
        public Long a() {
            return ul4.this.a.I(this.a);
        }
    }

    /* loaded from: classes3.dex */
    public class a0 extends e0 {
        public final /* synthetic */ List a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a0(List list) {
            super();
            this.a = list;
        }

        @Override // o.ul4.e0
        /* renamed from: b */
        public List a() {
            return ul4.this.a.m0(this.a);
        }
    }

    /* loaded from: classes3.dex */
    public class b extends e0 {
        public final /* synthetic */ List a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List list) {
            super();
            this.a = list;
        }

        @Override // o.ul4.e0
        /* renamed from: b */
        public List a() {
            return ul4.this.a.G(this.a);
        }
    }

    /* loaded from: classes3.dex */
    public class b0 extends e0 {
        public final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b0(String str) {
            super();
            this.a = str;
        }

        @Override // o.ul4.e0
        /* renamed from: b */
        public String a() {
            return ul4.this.a.i0(this.a);
        }
    }

    /* loaded from: classes3.dex */
    public class c extends e0 {
        public final /* synthetic */ long a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j) {
            super();
            this.a = j;
        }

        @Override // o.ul4.e0
        /* renamed from: b */
        public IMediaFile a() {
            return ul4.this.a.E(this.a);
        }
    }

    /* loaded from: classes3.dex */
    public class c0 extends e0 {
        public final /* synthetic */ long a;
        public final /* synthetic */ long b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c0(long j, long j2) {
            super();
            this.a = j;
            this.b = j2;
        }

        @Override // o.ul4.e0
        /* renamed from: b */
        public Long a() {
            return ul4.this.a.k0(this.a, this.b);
        }
    }

    /* loaded from: classes3.dex */
    public class d extends e0 {
        public final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super();
            this.a = str;
        }

        @Override // o.ul4.e0
        /* renamed from: b */
        public IMediaFile a() {
            return ul4.this.a.F(this.a);
        }
    }

    /* loaded from: classes3.dex */
    public class d0 extends e0 {
        public final /* synthetic */ String a;
        public final /* synthetic */ String[] b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d0(String str, String[] strArr) {
            super();
            this.a = str;
            this.b = strArr;
        }

        @Override // o.ul4.e0
        /* renamed from: b */
        public Cursor a() {
            return ul4.this.a.u0(this.a, this.b);
        }
    }

    /* loaded from: classes3.dex */
    public class e extends e0 {
        public final /* synthetic */ long a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j) {
            super();
            this.a = j;
        }

        @Override // o.ul4.e0
        /* renamed from: b */
        public IPlaylist a() {
            return ul4.this.a.X(this.a);
        }
    }

    /* loaded from: classes3.dex */
    public static abstract class e0 implements Callable {
        public e0() {
        }

        public abstract Object a();

        @Override // java.util.concurrent.Callable
        public Object call() {
            if (o18.c()) {
                ProductionEnv.throwExceptForDebugging("MediaDBException", new MediaDBException("Operate database in main thread!"));
            }
            return a();
        }
    }

    /* loaded from: classes3.dex */
    public class f extends e0 {
        public final /* synthetic */ Collection a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Collection collection) {
            super();
            this.a = collection;
        }

        @Override // o.ul4.e0
        /* renamed from: b */
        public Integer a() {
            return ul4.this.a.l(this.a);
        }
    }

    /* loaded from: classes3.dex */
    public class g extends e0 {
        public final /* synthetic */ long a;
        public final /* synthetic */ boolean b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(long j, boolean z) {
            super();
            this.a = j;
            this.b = z;
        }

        @Override // o.ul4.e0
        /* renamed from: b */
        public List a() {
            return ul4.this.a.M(this.a, this.b);
        }
    }

    /* loaded from: classes3.dex */
    public class h implements Callable {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;

        public h(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public IPlaylist call() {
            return ul4.this.a.W(this.a, this.b);
        }
    }

    /* loaded from: classes3.dex */
    public class i implements w3 {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;

        public i(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Emitter emitter) {
            try {
                Long Q = ul4.this.a.Q(this.a, this.b);
                Q.longValue();
                emitter.onNext(Q);
                emitter.onCompleted();
            } catch (Exception e) {
                emitter.onError(e);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class j extends e0 {
        public final /* synthetic */ long a;
        public final /* synthetic */ long b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(long j, long j2, String str, String str2) {
            super();
            this.a = j;
            this.b = j2;
            this.c = str;
            this.d = str2;
        }

        @Override // o.ul4.e0
        /* renamed from: b */
        public Long a() {
            return ul4.this.a.z(this.a, this.b, this.c, this.d);
        }
    }

    /* loaded from: classes3.dex */
    public class k extends e0 {
        public final /* synthetic */ long a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(long j) {
            super();
            this.a = j;
        }

        @Override // o.ul4.e0
        /* renamed from: b */
        public IPlaylist a() {
            return ul4.this.a.Y(this.a);
        }
    }

    /* loaded from: classes3.dex */
    public class l extends e0 {
        public final /* synthetic */ long a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(long j) {
            super();
            this.a = j;
        }

        @Override // o.ul4.e0
        /* renamed from: b */
        public Integer a() {
            return ul4.this.a.R(this.a);
        }
    }

    /* loaded from: classes3.dex */
    public class m extends e0 {
        public final /* synthetic */ long a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(long j) {
            super();
            this.a = j;
        }

        @Override // o.ul4.e0
        /* renamed from: b */
        public Integer a() {
            return ul4.this.a.d0(this.a);
        }
    }

    /* loaded from: classes3.dex */
    public class n extends e0 {
        public final /* synthetic */ long a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(long j) {
            super();
            this.a = j;
        }

        @Override // o.ul4.e0
        /* renamed from: b */
        public Integer a() {
            return ul4.this.a.Z(this.a);
        }
    }

    /* loaded from: classes3.dex */
    public class o extends e0 {
        public final /* synthetic */ Collection a;
        public final /* synthetic */ boolean b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Collection collection, boolean z) {
            super();
            this.a = collection;
            this.b = z;
        }

        @Override // o.ul4.e0
        /* renamed from: b */
        public Integer a() {
            return ul4.this.a.m(this.a, this.b);
        }
    }

    /* loaded from: classes3.dex */
    public class p extends e0 {
        public final /* synthetic */ long a;
        public final /* synthetic */ IMediaFile b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(long j, IMediaFile iMediaFile) {
            super();
            this.a = j;
            this.b = iMediaFile;
        }

        @Override // o.ul4.e0
        /* renamed from: b */
        public qe3 a() {
            return ul4.this.a.b0(this.a, this.b);
        }
    }

    /* loaded from: classes3.dex */
    public class q extends e0 {
        public final /* synthetic */ long a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(long j) {
            super();
            this.a = j;
        }

        @Override // o.ul4.e0
        /* renamed from: b */
        public qe3 a() {
            return ul4.this.a.a0(this.a);
        }
    }

    /* loaded from: classes3.dex */
    public class r extends e0 {
        public final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(String str) {
            super();
            this.a = str;
        }

        @Override // o.ul4.e0
        /* renamed from: b */
        public String a() {
            return ul4.this.a.c0(this.a);
        }
    }

    /* loaded from: classes3.dex */
    public class s extends e0 {
        public final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(String str) {
            super();
            this.a = str;
        }

        @Override // o.ul4.e0
        /* renamed from: b */
        public String a() {
            return ul4.this.a.K(this.a);
        }
    }

    /* loaded from: classes3.dex */
    public class t extends e0 {
        public final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(String str) {
            super();
            this.a = str;
        }

        @Override // o.ul4.e0
        /* renamed from: b */
        public Boolean a() {
            return ul4.this.a.H0(this.a);
        }
    }

    /* loaded from: classes3.dex */
    public class u extends e0 {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(String str, String str2) {
            super();
            this.a = str;
            this.b = str2;
        }

        @Override // o.ul4.e0
        /* renamed from: b */
        public Integer a() {
            return ul4.this.a.I0(this.a, this.b);
        }
    }

    /* loaded from: classes3.dex */
    public class v extends e0 {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(String str, String str2) {
            super();
            this.a = str;
            this.b = str2;
        }

        @Override // o.ul4.e0
        /* renamed from: b */
        public Integer a() {
            return ul4.this.a.L0(this.a, this.b);
        }
    }

    /* loaded from: classes3.dex */
    public class w extends e0 {
        public final /* synthetic */ long a;
        public final /* synthetic */ long b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(long j, long j2) {
            super();
            this.a = j;
            this.b = j2;
        }

        @Override // o.ul4.e0
        /* renamed from: b */
        public Integer a() {
            return ul4.this.a.F0(this.a, this.b);
        }
    }

    /* loaded from: classes3.dex */
    public class x extends e0 {
        public final /* synthetic */ TaskInfo a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(TaskInfo taskInfo) {
            super();
            this.a = taskInfo;
        }

        @Override // o.ul4.e0
        /* renamed from: b */
        public Long a() {
            return ul4.this.a.l0(this.a);
        }
    }

    /* loaded from: classes3.dex */
    public class y extends e0 {
        public final /* synthetic */ List a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(List list) {
            super();
            this.a = list;
        }

        @Override // o.ul4.e0
        /* renamed from: b */
        public Integer a() {
            return ul4.this.a.k(this.a);
        }
    }

    /* loaded from: classes3.dex */
    public class z extends e0 {
        public final /* synthetic */ long a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(long j) {
            super();
            this.a = j;
        }

        @Override // o.ul4.e0
        /* renamed from: b */
        public Integer a() {
            return ul4.this.a.z0(this.a);
        }
    }

    public ul4(Context context) {
        this.a = new tl4(context);
    }

    @Override // o.lc3
    public rx.c A(long j2, long j3, String str, String str2) {
        return gn6.b(new j(j2, j3, str, str2));
    }

    @Override // o.lc3
    public rx.c B(List list) {
        return gn6.b(new y(list));
    }

    @Override // o.lc3
    public boolean C(sh5 sh5Var) {
        if (this.a.n0(sh5Var, null) != -1) {
            return true;
        }
        return false;
    }

    @Override // o.lc3
    public void D(String str, long j2) {
        this.a.D0(str, j2);
    }

    @Override // o.lc3
    public IMediaFile E(String str) {
        return this.a.F(str);
    }

    @Override // o.lc3
    public void F(String str) {
        this.a.u(str);
    }

    @Override // o.lc3
    public rx.c G(String str) {
        return gn6.b(new a(str));
    }

    @Override // o.lc3
    public rx.c H(List list) {
        return gn6.b(new b(list));
    }

    @Override // o.lc3
    public rx.c I(String str) {
        return gn6.b(new b0(str));
    }

    @Override // o.lc3
    public rx.c J(long j2, boolean z2) {
        return gn6.b(new g(j2, z2));
    }

    @Override // o.lc3
    public rx.c K(TaskInfo taskInfo) {
        return gn6.b(new x(taskInfo));
    }

    @Override // o.lc3
    public rx.c L(long j2, IMediaFile iMediaFile) {
        return gn6.b(new p(j2, iMediaFile));
    }

    @Override // o.lc3
    public rx.c M(int i2, int i3) {
        return gn6.b(new h(i2, i3));
    }

    @Override // o.lc3
    public void N() {
        this.a.o();
    }

    @Override // o.lc3
    public List O(long j2, int i2) {
        return this.a.S(j2, i2);
    }

    @Override // o.lc3
    public List P(List list) {
        return this.a.G(list);
    }

    @Override // o.lc3
    public rx.c Q(long j2) {
        return gn6.b(new e(j2));
    }

    @Override // o.lc3
    public rx.c R(long j2) {
        return gn6.b(new k(j2));
    }

    @Override // o.lc3
    public long S() {
        return this.a.T();
    }

    @Override // o.lc3
    public int T(List list) {
        return this.a.n(list);
    }

    @Override // o.lc3
    public rx.c U(long j2) {
        return gn6.b(new m(j2));
    }

    @Override // o.lc3
    public List V(List list) {
        return this.a.t(list);
    }

    @Override // o.lc3
    public rx.c W(long j2, long j3) {
        return gn6.b(new w(j2, j3));
    }

    @Override // o.lc3
    public rx.c X(long j2) {
        return gn6.b(new l(j2));
    }

    @Override // o.lc3
    public rx.c Y(String str) {
        return gn6.b(new r(str));
    }

    @Override // o.lc3
    public void Z() {
        this.a.B0();
    }

    @Override // o.lc3
    public rx.c a(String str) {
        return gn6.b(new s(str));
    }

    @Override // o.lc3
    public sh5 a0() {
        return this.a.A();
    }

    @Override // o.lc3
    public rx.c b(String str) {
        return gn6.b(new t(str));
    }

    @Override // o.lc3
    public rx.c c(String str, String str2) {
        return gn6.b(new v(str, str2));
    }

    @Override // o.lc3
    public rx.c d(String str, String str2) {
        return gn6.b(new u(str, str2));
    }

    @Override // o.lc3
    public long e(String str) {
        return this.a.V(str);
    }

    @Override // o.lc3
    public rx.c f(long j2) {
        return gn6.b(new n(j2));
    }

    @Override // o.lc3
    public rx.c g(long j2) {
        return gn6.b(new c(j2));
    }

    @Override // o.lc3
    public rx.c h(List list) {
        return gn6.b(new a0(list));
    }

    @Override // o.lc3
    public rx.c i(long j2, long j3) {
        return gn6.b(new c0(j2, j3));
    }

    @Override // o.lc3
    public void j(String str, boolean z2) {
        this.a.J0(str, z2);
    }

    @Override // o.lc3
    public List k() {
        return this.a.x();
    }

    @Override // o.lc3
    public rx.c l(int i2, int i3) {
        return rx.c.l(new i(i2, i3), Emitter.BackpressureMode.DROP);
    }

    @Override // o.lc3
    public rx.c m(Collection collection, boolean z2) {
        return gn6.b(new o(collection, z2));
    }

    @Override // o.lc3
    public sh5 n(String str) {
        return this.a.U(str);
    }

    @Override // o.lc3
    public rx.c o(Collection collection) {
        return gn6.b(new f(collection));
    }

    @Override // o.lc3
    public List p() {
        return this.a.w();
    }

    @Override // o.lc3
    public rx.c q(String str) {
        return gn6.b(new d(str));
    }

    @Override // o.lc3
    public List r(long j2, int i2) {
        return this.a.y(j2, i2);
    }

    @Override // o.lc3
    public List s(int i2) {
        return this.a.H(i2);
    }

    @Override // o.lc3
    public List t(long j2, int i2) {
        return this.a.e0(j2, i2);
    }

    @Override // o.lc3
    public void u(String str, String str2, boolean z2) {
        this.a.C0(str, str2, z2);
    }

    @Override // o.lc3
    public rx.c v(String str, String... strArr) {
        return gn6.b(new d0(str, strArr));
    }

    @Override // o.lc3
    public rx.c w(long j2) {
        return gn6.b(new q(j2));
    }

    @Override // o.lc3
    public rx.c x(long j2) {
        return gn6.b(new z(j2));
    }

    @Override // o.lc3
    public void y(List list) {
        this.a.A0(list);
    }

    @Override // o.lc3
    public void z(TaskInfo taskInfo) {
        this.a.l0(taskInfo);
    }
}
