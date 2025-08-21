package o;

import com.snaptube.extractor.pluginlib.models.Format;
import io.intercom.android.sdk.views.holder.AttributeType;
import kotlin.KotlinNothingValueException;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.internal.JsonNamesMapKt;
import kotlinx.serialization.json.internal.JsonTreeDecoder;
import net.pubnative.library.request.PubnativeRequest;
import o.cr7;
import o.o37;
/* loaded from: classes5.dex */
public abstract class o0 extends m05 implements wu3 {
    public final nu3 c;
    public final kotlinx.serialization.json.b d;
    public final ru3 e;

    public /* synthetic */ o0(nu3 nu3Var, kotlinx.serialization.json.b bVar, nf1 nf1Var) {
        this(nu3Var, bVar);
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder, o.le1
    public Object C(vk1 vk1Var) {
        cr3.f(vk1Var, "deserializer");
        return yz5.d(this, vk1Var);
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder, o.le1
    public boolean D() {
        return !(h0() instanceof JsonNull);
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder, o.le1, o.qz0
    public e47 a() {
        return d().a();
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder, o.le1
    public qz0 b(j37 j37Var) {
        boolean z;
        cr3.f(j37Var, "descriptor");
        kotlinx.serialization.json.b h0 = h0();
        o37 d = j37Var.d();
        if (cr3.a(d, cr7.b.a)) {
            z = true;
        } else {
            z = d instanceof xz5;
        }
        if (z) {
            nu3 d2 = d();
            if (h0 instanceof kotlinx.serialization.json.a) {
                return new hw3(d2, (kotlinx.serialization.json.a) h0);
            }
            throw fv3.e(-1, "Expected " + ve6.b(kotlinx.serialization.json.a.class) + " as the serialized body of " + j37Var.i() + ", but had " + ve6.b(h0.getClass()));
        } else if (cr3.a(d, cr7.c.a)) {
            nu3 d3 = d();
            j37 a = g69.a(j37Var.h(0), d3.a());
            o37 d4 = a.d();
            if (!(d4 instanceof r36) && !cr3.a(d4, o37.b.a)) {
                if (d3.e().b()) {
                    nu3 d5 = d();
                    if (h0 instanceof kotlinx.serialization.json.a) {
                        return new hw3(d5, (kotlinx.serialization.json.a) h0);
                    }
                    throw fv3.e(-1, "Expected " + ve6.b(kotlinx.serialization.json.a.class) + " as the serialized body of " + j37Var.i() + ", but had " + ve6.b(h0.getClass()));
                }
                throw fv3.d(a);
            }
            nu3 d6 = d();
            if (h0 instanceof JsonObject) {
                return new jw3(d6, (JsonObject) h0);
            }
            throw fv3.e(-1, "Expected " + ve6.b(JsonObject.class) + " as the serialized body of " + j37Var.i() + ", but had " + ve6.b(h0.getClass()));
        } else {
            nu3 d7 = d();
            if (h0 instanceof JsonObject) {
                return new JsonTreeDecoder(d7, (JsonObject) h0, null, null, 12, null);
            }
            throw fv3.e(-1, "Expected " + ve6.b(JsonObject.class) + " as the serialized body of " + j37Var.i() + ", but had " + ve6.b(h0.getClass()));
        }
    }

    @Override // o.m05
    public String b0(String str, String str2) {
        cr3.f(str, "parentName");
        cr3.f(str2, "childName");
        return str2;
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder, o.qz0
    public void c(j37 j37Var) {
        cr3.f(j37Var, "descriptor");
    }

    @Override // o.wu3
    public nu3 d() {
        return this.c;
    }

    @Override // o.wu3
    public kotlinx.serialization.json.b f() {
        return h0();
    }

    public final jv3 f0(kotlinx.serialization.json.c cVar, String str) {
        jv3 jv3Var;
        if (cVar instanceof jv3) {
            jv3Var = (jv3) cVar;
        } else {
            jv3Var = null;
        }
        if (jv3Var != null) {
            return jv3Var;
        }
        throw fv3.e(-1, "Unexpected 'null' when " + str + " was expected");
    }

    public abstract kotlinx.serialization.json.b g0(String str);

    public final kotlinx.serialization.json.b h0() {
        kotlinx.serialization.json.b g0;
        String str = (String) W();
        if (str == null || (g0 = g0(str)) == null) {
            return v0();
        }
        return g0;
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* renamed from: i0 */
    public boolean J(String str) {
        cr3.f(str, Format.Fields.TAG);
        kotlinx.serialization.json.c u0 = u0(str);
        if (!d().e().l() && f0(u0, AttributeType.BOOLEAN).b()) {
            throw fv3.f(-1, "Boolean literal for key '" + str + "' should be unquoted.\nUse 'isLenient = true' in 'Json {}` builder to accept non-compliant JSON.", h0().toString());
        }
        try {
            Boolean e = cv3.e(u0);
            if (e != null) {
                return e.booleanValue();
            }
            throw new IllegalArgumentException();
        } catch (IllegalArgumentException unused) {
            w0(AttributeType.BOOLEAN);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* renamed from: j0 */
    public byte K(String str) {
        Byte b;
        cr3.f(str, Format.Fields.TAG);
        try {
            int j = cv3.j(u0(str));
            if (-128 <= j && j <= 127) {
                b = Byte.valueOf((byte) j);
            } else {
                b = null;
            }
            if (b != null) {
                return b.byteValue();
            }
            w0("byte");
            throw new KotlinNothingValueException();
        } catch (IllegalArgumentException unused) {
            w0("byte");
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* renamed from: k0 */
    public char L(String str) {
        cr3.f(str, Format.Fields.TAG);
        try {
            return yq7.e1(u0(str).a());
        } catch (IllegalArgumentException unused) {
            w0("char");
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* renamed from: l0 */
    public double M(String str) {
        cr3.f(str, Format.Fields.TAG);
        try {
            double g = cv3.g(u0(str));
            if (!d().e().a() && (Double.isInfinite(g) || Double.isNaN(g))) {
                throw fv3.a(Double.valueOf(g), str, h0().toString());
            }
            return g;
        } catch (IllegalArgumentException unused) {
            w0("double");
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* renamed from: m0 */
    public int N(String str, j37 j37Var) {
        cr3.f(str, Format.Fields.TAG);
        cr3.f(j37Var, "enumDescriptor");
        return JsonNamesMapKt.f(j37Var, d(), u0(str).a(), null, 4, null);
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* renamed from: n0 */
    public float O(String str) {
        cr3.f(str, Format.Fields.TAG);
        try {
            float i = cv3.i(u0(str));
            if (!d().e().a() && (Float.isInfinite(i) || Float.isNaN(i))) {
                throw fv3.a(Float.valueOf(i), str, h0().toString());
            }
            return i;
        } catch (IllegalArgumentException unused) {
            w0(AttributeType.FLOAT);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* renamed from: o0 */
    public le1 P(String str, j37 j37Var) {
        cr3.f(str, Format.Fields.TAG);
        cr3.f(j37Var, "inlineDescriptor");
        if (vp7.a(j37Var)) {
            return new xu3(new bq7(u0(str).a()), d());
        }
        return super.P(str, j37Var);
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* renamed from: p0 */
    public int Q(String str) {
        cr3.f(str, Format.Fields.TAG);
        try {
            return cv3.j(u0(str));
        } catch (IllegalArgumentException unused) {
            w0("int");
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* renamed from: q0 */
    public long R(String str) {
        cr3.f(str, Format.Fields.TAG);
        try {
            return cv3.m(u0(str));
        } catch (IllegalArgumentException unused) {
            w0(PubnativeRequest.Parameters.LONG);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* renamed from: r0 */
    public boolean S(String str) {
        cr3.f(str, Format.Fields.TAG);
        if (g0(str) != JsonNull.c) {
            return true;
        }
        return false;
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* renamed from: s0 */
    public short T(String str) {
        Short sh;
        cr3.f(str, Format.Fields.TAG);
        try {
            int j = cv3.j(u0(str));
            if (-32768 <= j && j <= 32767) {
                sh = Short.valueOf((short) j);
            } else {
                sh = null;
            }
            if (sh != null) {
                return sh.shortValue();
            }
            w0("short");
            throw new KotlinNothingValueException();
        } catch (IllegalArgumentException unused) {
            w0("short");
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* renamed from: t0 */
    public String U(String str) {
        cr3.f(str, Format.Fields.TAG);
        kotlinx.serialization.json.c u0 = u0(str);
        if (!d().e().l() && !f0(u0, "string").b()) {
            throw fv3.f(-1, "String literal for key '" + str + "' should be quoted.\nUse 'isLenient = true' in 'Json {}` builder to accept non-compliant JSON.", h0().toString());
        } else if (!(u0 instanceof JsonNull)) {
            return u0.a();
        } else {
            throw fv3.f(-1, "Unexpected 'null' value instead of string literal", h0().toString());
        }
    }

    public final kotlinx.serialization.json.c u0(String str) {
        kotlinx.serialization.json.c cVar;
        cr3.f(str, Format.Fields.TAG);
        kotlinx.serialization.json.b g0 = g0(str);
        if (g0 instanceof kotlinx.serialization.json.c) {
            cVar = (kotlinx.serialization.json.c) g0;
        } else {
            cVar = null;
        }
        if (cVar != null) {
            return cVar;
        }
        throw fv3.f(-1, "Expected JsonPrimitive at " + str + ", found " + g0, h0().toString());
    }

    public abstract kotlinx.serialization.json.b v0();

    public final Void w0(String str) {
        throw fv3.f(-1, "Failed to parse '" + str + '\'', h0().toString());
    }

    public o0(nu3 nu3Var, kotlinx.serialization.json.b bVar) {
        this.c = nu3Var;
        this.d = bVar;
        this.e = d().e();
    }
}
