package kotlinx.serialization.json.internal;

import com.snaptube.extractor.pluginlib.models.Format;
import kotlinx.serialization.json.JsonElementSerializer;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.b;
import o.bc8;
import o.cr3;
import o.cr7;
import o.cv3;
import o.dd8;
import o.e47;
import o.ev3;
import o.f1;
import o.fv3;
import o.g32;
import o.g69;
import o.gw3;
import o.i0;
import o.iw3;
import o.j37;
import o.jv3;
import o.kw3;
import o.lb8;
import o.n05;
import o.nf1;
import o.nu3;
import o.o37;
import o.q0;
import o.qb8;
import o.r36;
import o.ru3;
import o.s0;
import o.sz0;
import o.t37;
import o.uv3;
import o.vp7;
import o.vu2;
import o.xa8;
import o.xz5;
import o.yz5;
import o.zz5;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public abstract class AbstractJsonTreeEncoder extends n05 implements ev3 {
    public final nu3 b;
    public final vu2 c;
    public final ru3 d;
    public String e;

    /* loaded from: classes5.dex */
    public static final class a extends i0 {
        public final e47 a;
        public final /* synthetic */ String c;

        public a(String str) {
            this.c = str;
            this.a = AbstractJsonTreeEncoder.this.d().a();
        }

        @Override // o.i0, o.g32
        public void C(int i) {
            K(q0.a(lb8.b(i)));
        }

        public final void K(String str) {
            cr3.f(str, "s");
            AbstractJsonTreeEncoder.this.w0(this.c, new jv3(str, false));
        }

        @Override // o.g32
        public e47 a() {
            return this.a;
        }

        @Override // o.i0, o.g32
        public void h(byte b) {
            K(xa8.f(xa8.b(b)));
        }

        @Override // o.i0, o.g32
        public void q(long j) {
            String a;
            a = s0.a(qb8.b(j), 10);
            K(a);
        }

        @Override // o.i0, o.g32
        public void u(short s) {
            K(bc8.f(bc8.b(s)));
        }
    }

    public /* synthetic */ AbstractJsonTreeEncoder(nu3 nu3Var, vu2 vu2Var, nf1 nf1Var) {
        this(nu3Var, vu2Var);
    }

    public static final /* synthetic */ String h0(AbstractJsonTreeEncoder abstractJsonTreeEncoder) {
        return (String) abstractJsonTreeEncoder.Y();
    }

    @Override // o.ww7, o.g32
    public void A() {
    }

    @Override // o.ev3
    public void B(b bVar) {
        cr3.f(bVar, "element");
        n(JsonElementSerializer.a, bVar);
    }

    @Override // o.ww7
    public void X(j37 j37Var) {
        cr3.f(j37Var, "descriptor");
        this.c.invoke(v0());
    }

    @Override // o.ww7, o.g32
    public final e47 a() {
        return this.b.a();
    }

    @Override // o.ww7, o.g32
    public sz0 b(j37 j37Var) {
        vu2 vu2Var;
        boolean z;
        AbstractJsonTreeEncoder gw3Var;
        cr3.f(j37Var, "descriptor");
        if (Z() == null) {
            vu2Var = this.c;
        } else {
            vu2Var = new vu2() { // from class: kotlinx.serialization.json.internal.AbstractJsonTreeEncoder$beginStructure$consumer$1
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((b) obj);
                    return dd8.a;
                }

                public final void invoke(@NotNull b bVar) {
                    cr3.f(bVar, "node");
                    AbstractJsonTreeEncoder abstractJsonTreeEncoder = AbstractJsonTreeEncoder.this;
                    abstractJsonTreeEncoder.w0(AbstractJsonTreeEncoder.h0(abstractJsonTreeEncoder), bVar);
                }
            };
        }
        o37 d = j37Var.d();
        if (cr3.a(d, cr7.b.a)) {
            z = true;
        } else {
            z = d instanceof xz5;
        }
        if (z) {
            gw3Var = new iw3(this.b, vu2Var);
        } else if (cr3.a(d, cr7.c.a)) {
            nu3 nu3Var = this.b;
            j37 a2 = g69.a(j37Var.h(0), nu3Var.a());
            o37 d2 = a2.d();
            if (!(d2 instanceof r36) && !cr3.a(d2, o37.b.a)) {
                if (nu3Var.e().b()) {
                    gw3Var = new iw3(this.b, vu2Var);
                } else {
                    throw fv3.d(a2);
                }
            } else {
                gw3Var = new kw3(this.b, vu2Var);
            }
        } else {
            gw3Var = new gw3(this.b, vu2Var);
        }
        String str = this.e;
        if (str != null) {
            cr3.c(str);
            gw3Var.w0(str, cv3.c(j37Var.i()));
            this.e = null;
        }
        return gw3Var;
    }

    @Override // o.ev3
    public final nu3 d() {
        return this.b;
    }

    @Override // o.n05
    public String d0(String str, String str2) {
        cr3.f(str, "parentName");
        cr3.f(str2, "childName");
        return str2;
    }

    @Override // o.ww7
    /* renamed from: i0 */
    public void J(String str, boolean z) {
        cr3.f(str, Format.Fields.TAG);
        w0(str, cv3.a(Boolean.valueOf(z)));
    }

    @Override // o.ww7
    /* renamed from: j0 */
    public void K(String str, byte b) {
        cr3.f(str, Format.Fields.TAG);
        w0(str, cv3.b(Byte.valueOf(b)));
    }

    @Override // o.ww7
    /* renamed from: k0 */
    public void L(String str, char c) {
        cr3.f(str, Format.Fields.TAG);
        w0(str, cv3.c(String.valueOf(c)));
    }

    @Override // o.ww7
    /* renamed from: l0 */
    public void M(String str, double d) {
        cr3.f(str, Format.Fields.TAG);
        w0(str, cv3.b(Double.valueOf(d)));
        if (!this.d.a()) {
            if (Double.isInfinite(d) || Double.isNaN(d)) {
                throw fv3.c(Double.valueOf(d), str, v0().toString());
            }
        }
    }

    @Override // o.ww7
    /* renamed from: m0 */
    public void N(String str, j37 j37Var, int i) {
        cr3.f(str, Format.Fields.TAG);
        cr3.f(j37Var, "enumDescriptor");
        w0(str, cv3.c(j37Var.f(i)));
    }

    @Override // o.ww7, o.g32
    public void n(t37 t37Var, Object obj) {
        cr3.f(t37Var, "serializer");
        if (Z() == null && TreeJsonEncoderKt.a(g69.a(t37Var.getDescriptor(), a()))) {
            uv3 uv3Var = new uv3(this.b, this.c);
            uv3Var.n(t37Var, obj);
            uv3Var.X(t37Var.getDescriptor());
        } else if ((t37Var instanceof f1) && !d().e().k()) {
            f1 f1Var = (f1) t37Var;
            String c = yz5.c(t37Var.getDescriptor(), d());
            cr3.d(obj, "null cannot be cast to non-null type kotlin.Any");
            t37 b = zz5.b(f1Var, this, obj);
            yz5.a(f1Var, b, c);
            yz5.b(b.getDescriptor().d());
            this.e = c;
            b.serialize(this, obj);
        } else {
            t37Var.serialize(this, obj);
        }
    }

    @Override // o.ww7
    /* renamed from: n0 */
    public void O(String str, float f) {
        cr3.f(str, Format.Fields.TAG);
        w0(str, cv3.b(Float.valueOf(f)));
        if (!this.d.a()) {
            if (Float.isInfinite(f) || Float.isNaN(f)) {
                throw fv3.c(Float.valueOf(f), str, v0().toString());
            }
        }
    }

    @Override // o.ww7
    /* renamed from: o0 */
    public g32 P(String str, j37 j37Var) {
        cr3.f(str, Format.Fields.TAG);
        cr3.f(j37Var, "inlineDescriptor");
        if (vp7.a(j37Var)) {
            return new a(str);
        }
        return super.P(str, j37Var);
    }

    @Override // o.ww7
    /* renamed from: p0 */
    public void Q(String str, int i) {
        cr3.f(str, Format.Fields.TAG);
        w0(str, cv3.b(Integer.valueOf(i)));
    }

    @Override // o.ww7
    /* renamed from: q0 */
    public void R(String str, long j) {
        cr3.f(str, Format.Fields.TAG);
        w0(str, cv3.b(Long.valueOf(j)));
    }

    @Override // o.ww7, o.sz0
    public boolean r(j37 j37Var, int i) {
        cr3.f(j37Var, "descriptor");
        return this.d.e();
    }

    @Override // o.ww7
    /* renamed from: r0 */
    public void T(String str) {
        cr3.f(str, Format.Fields.TAG);
        w0(str, JsonNull.c);
    }

    @Override // o.ww7, o.g32
    public void s() {
        String str = (String) Z();
        if (str == null) {
            this.c.invoke(JsonNull.c);
        } else {
            T(str);
        }
    }

    @Override // o.ww7
    /* renamed from: s0 */
    public void U(String str, short s) {
        cr3.f(str, Format.Fields.TAG);
        w0(str, cv3.b(Short.valueOf(s)));
    }

    @Override // o.ww7
    /* renamed from: t0 */
    public void V(String str, String str2) {
        cr3.f(str, Format.Fields.TAG);
        cr3.f(str2, "value");
        w0(str, cv3.c(str2));
    }

    @Override // o.ww7
    /* renamed from: u0 */
    public void W(String str, Object obj) {
        cr3.f(str, Format.Fields.TAG);
        cr3.f(obj, "value");
        w0(str, cv3.c(obj.toString()));
    }

    public abstract b v0();

    public abstract void w0(String str, b bVar);

    public AbstractJsonTreeEncoder(nu3 nu3Var, vu2 vu2Var) {
        this.b = nu3Var;
        this.c = vu2Var;
        this.d = nu3Var.e();
    }
}
