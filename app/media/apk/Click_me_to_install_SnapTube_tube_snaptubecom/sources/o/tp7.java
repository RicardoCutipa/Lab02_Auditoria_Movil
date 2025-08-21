package o;

import io.intercom.android.sdk.views.holder.AttributeType;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.json.internal.JsonElementMarker;
import kotlinx.serialization.json.internal.JsonNamesMapKt;
import kotlinx.serialization.json.internal.JsonTreeReader;
import kotlinx.serialization.json.internal.WriteMode;
import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
import o.o37;
/* loaded from: classes5.dex */
public class tp7 extends h0 implements wu3 {
    public final nu3 a;
    public final WriteMode b;
    public final m0 c;
    public final e47 d;
    public int e;
    public a f;
    public final ru3 g;
    public final JsonElementMarker h;

    /* loaded from: classes5.dex */
    public static final class a {
        public String a;

        public a(String str) {
            this.a = str;
        }
    }

    /* loaded from: classes5.dex */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WriteMode.values().length];
            try {
                iArr[WriteMode.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WriteMode.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WriteMode.POLY_OBJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WriteMode.OBJ.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    public tp7(nu3 nu3Var, WriteMode writeMode, m0 m0Var, j37 j37Var, a aVar) {
        JsonElementMarker jsonElementMarker;
        cr3.f(nu3Var, "json");
        cr3.f(writeMode, SnaptubeNetworkAdapter.MODE);
        cr3.f(m0Var, "lexer");
        cr3.f(j37Var, "descriptor");
        this.a = nu3Var;
        this.b = writeMode;
        this.c = m0Var;
        this.d = nu3Var.a();
        this.e = -1;
        this.f = aVar;
        ru3 e = nu3Var.e();
        this.g = e;
        if (e.f()) {
            jsonElementMarker = null;
        } else {
            jsonElementMarker = new JsonElementMarker(j37Var);
        }
        this.h = jsonElementMarker;
    }

    @Override // o.h0, o.le1
    public String B() {
        if (this.g.l()) {
            return this.c.t();
        }
        return this.c.q();
    }

    @Override // o.h0, o.le1
    public Object C(vk1 vk1Var) {
        vk1 vk1Var2;
        cr3.f(vk1Var, "deserializer");
        try {
            if ((vk1Var instanceof f1) && !this.a.e().k()) {
                String c = yz5.c(vk1Var.getDescriptor(), this.a);
                String l = this.c.l(c, this.g.l());
                if (l != null) {
                    vk1Var2 = ((f1) vk1Var).c(this, l);
                } else {
                    vk1Var2 = null;
                }
                if (vk1Var2 == null) {
                    return yz5.d(this, vk1Var);
                }
                this.f = new a(c);
                return vk1Var2.deserialize(this);
            }
            return vk1Var.deserialize(this);
        } catch (MissingFieldException e) {
            List<String> missingFields = e.getMissingFields();
            throw new MissingFieldException(missingFields, e.getMessage() + " at path: " + this.c.b.a(), e);
        }
    }

    @Override // o.h0, o.le1
    public boolean D() {
        boolean z;
        JsonElementMarker jsonElementMarker = this.h;
        if (jsonElementMarker != null) {
            z = jsonElementMarker.b();
        } else {
            z = false;
        }
        if (z || !this.c.M()) {
            return false;
        }
        return true;
    }

    @Override // o.h0, o.le1
    public byte G() {
        long p = this.c.p();
        byte b2 = (byte) p;
        if (p == b2) {
            return b2;
        }
        m0 m0Var = this.c;
        m0.y(m0Var, "Failed to parse byte for input '" + p + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final void K() {
        if (this.c.E() != 4) {
            return;
        }
        m0.y(this.c, "Unexpected leading comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final boolean L(j37 j37Var, int i) {
        String F;
        nu3 nu3Var = this.a;
        j37 h = j37Var.h(i);
        if (!h.b() && (!this.c.M())) {
            return true;
        }
        if (!cr3.a(h.d(), o37.b.a) || (F = this.c.F(this.g.l())) == null || JsonNamesMapKt.d(h, nu3Var, F) != -3) {
            return false;
        }
        this.c.q();
        return true;
    }

    public final int M() {
        boolean L = this.c.L();
        if (this.c.f()) {
            int i = this.e;
            if (i != -1 && !L) {
                m0.y(this.c, "Expected end of the array or comma", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            int i2 = i + 1;
            this.e = i2;
            return i2;
        } else if (!L) {
            return -1;
        } else {
            m0.y(this.c, "Unexpected trailing comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    public final int N() {
        boolean z;
        int i;
        int i2;
        int i3 = this.e;
        boolean z2 = false;
        if (i3 % 2 != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (i3 != -1) {
                z2 = this.c.L();
            }
        } else {
            this.c.o(':');
        }
        if (this.c.f()) {
            if (z) {
                if (this.e == -1) {
                    m0 m0Var = this.c;
                    boolean z3 = !z2;
                    i2 = m0Var.a;
                    if (!z3) {
                        m0.y(m0Var, "Unexpected trailing comma", i2, null, 4, null);
                        throw new KotlinNothingValueException();
                    }
                } else {
                    m0 m0Var2 = this.c;
                    i = m0Var2.a;
                    if (!z2) {
                        m0.y(m0Var2, "Expected comma after the key-value pair", i, null, 4, null);
                        throw new KotlinNothingValueException();
                    }
                }
            }
            int i4 = this.e + 1;
            this.e = i4;
            return i4;
        } else if (!z2) {
            return -1;
        } else {
            m0.y(this.c, "Expected '}', but had ',' instead", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    public final int O(j37 j37Var) {
        boolean z;
        boolean L = this.c.L();
        while (this.c.f()) {
            String P = P();
            this.c.o(':');
            int d = JsonNamesMapKt.d(j37Var, this.a, P);
            boolean z2 = false;
            if (d != -3) {
                if (this.g.d() && L(j37Var, d)) {
                    z = this.c.L();
                } else {
                    JsonElementMarker jsonElementMarker = this.h;
                    if (jsonElementMarker != null) {
                        jsonElementMarker.c(d);
                    }
                    return d;
                }
            } else {
                z = false;
                z2 = true;
            }
            if (z2) {
                L = Q(P);
            } else {
                L = z;
            }
        }
        if (!L) {
            JsonElementMarker jsonElementMarker2 = this.h;
            if (jsonElementMarker2 != null) {
                return jsonElementMarker2.d();
            }
            return -1;
        }
        m0.y(this.c, "Unexpected trailing comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final String P() {
        if (this.g.l()) {
            return this.c.t();
        }
        return this.c.k();
    }

    public final boolean Q(String str) {
        if (!this.g.g() && !S(this.f, str)) {
            this.c.A(str);
        } else {
            this.c.H(this.g.l());
        }
        return this.c.L();
    }

    public final void R(j37 j37Var) {
        do {
        } while (k(j37Var) != -1);
    }

    public final boolean S(a aVar, String str) {
        if (aVar == null || !cr3.a(aVar.a, str)) {
            return false;
        }
        aVar.a = null;
        return true;
    }

    @Override // o.le1, o.qz0
    public e47 a() {
        return this.d;
    }

    @Override // o.h0, o.le1
    public qz0 b(j37 j37Var) {
        cr3.f(j37Var, "descriptor");
        WriteMode b2 = g69.b(this.a, j37Var);
        this.c.b.c(j37Var);
        this.c.o(b2.begin);
        K();
        int i = b.a[b2.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            if (this.b == b2 && this.a.e().f()) {
                return this;
            }
            return new tp7(this.a, b2, this.c, j37Var, this.f);
        }
        return new tp7(this.a, b2, this.c, j37Var, this.f);
    }

    @Override // o.h0, o.qz0
    public void c(j37 j37Var) {
        cr3.f(j37Var, "descriptor");
        if (this.a.e().g() && j37Var.e() == 0) {
            R(j37Var);
        }
        this.c.o(this.b.end);
        this.c.b.b();
    }

    @Override // o.wu3
    public final nu3 d() {
        return this.a;
    }

    @Override // o.h0, o.le1
    public int e(j37 j37Var) {
        cr3.f(j37Var, "enumDescriptor");
        nu3 nu3Var = this.a;
        String B = B();
        return JsonNamesMapKt.e(j37Var, nu3Var, B, " at path " + this.c.b.a());
    }

    @Override // o.wu3
    public kotlinx.serialization.json.b f() {
        return new JsonTreeReader(this.a.e(), this.c).e();
    }

    @Override // o.h0, o.le1
    public int h() {
        long p = this.c.p();
        int i = (int) p;
        if (p == i) {
            return i;
        }
        m0 m0Var = this.c;
        m0.y(m0Var, "Failed to parse int for input '" + p + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // o.h0, o.le1
    public Void i() {
        return null;
    }

    @Override // o.qz0
    public int k(j37 j37Var) {
        int N;
        cr3.f(j37Var, "descriptor");
        int i = b.a[this.b.ordinal()];
        if (i != 2) {
            if (i != 4) {
                N = M();
            } else {
                N = O(j37Var);
            }
        } else {
            N = N();
        }
        if (this.b != WriteMode.MAP) {
            this.c.b.g(N);
        }
        return N;
    }

    @Override // o.h0, o.le1
    public long l() {
        return this.c.p();
    }

    @Override // o.h0, o.le1
    public short s() {
        long p = this.c.p();
        short s = (short) p;
        if (p == s) {
            return s;
        }
        m0 m0Var = this.c;
        m0.y(m0Var, "Failed to parse short for input '" + p + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // o.h0, o.le1
    public float t() {
        m0 m0Var = this.c;
        String s = m0Var.s();
        try {
            float parseFloat = Float.parseFloat(s);
            if (!this.a.e().a() && (Float.isInfinite(parseFloat) || Float.isNaN(parseFloat))) {
                fv3.j(this.c, Float.valueOf(parseFloat));
                throw new KotlinNothingValueException();
            }
            return parseFloat;
        } catch (IllegalArgumentException unused) {
            m0.y(m0Var, "Failed to parse type '" + AttributeType.FLOAT + "' for input '" + s + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // o.h0, o.qz0
    public Object u(j37 j37Var, int i, vk1 vk1Var, Object obj) {
        boolean z;
        cr3.f(j37Var, "descriptor");
        cr3.f(vk1Var, "deserializer");
        if (this.b == WriteMode.MAP && (i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.c.b.d();
        }
        Object u = super.u(j37Var, i, vk1Var, obj);
        if (z) {
            this.c.b.f(u);
        }
        return u;
    }

    @Override // o.h0, o.le1
    public double w() {
        m0 m0Var = this.c;
        String s = m0Var.s();
        try {
            double parseDouble = Double.parseDouble(s);
            if (!this.a.e().a() && (Double.isInfinite(parseDouble) || Double.isNaN(parseDouble))) {
                fv3.j(this.c, Double.valueOf(parseDouble));
                throw new KotlinNothingValueException();
            }
            return parseDouble;
        } catch (IllegalArgumentException unused) {
            m0.y(m0Var, "Failed to parse type 'double' for input '" + s + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // o.h0, o.le1
    public boolean x() {
        if (this.g.l()) {
            return this.c.i();
        }
        return this.c.g();
    }

    @Override // o.h0, o.le1
    public char y() {
        String s = this.c.s();
        if (s.length() == 1) {
            return s.charAt(0);
        }
        m0 m0Var = this.c;
        m0.y(m0Var, "Expected single char, but got '" + s + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // o.h0, o.le1
    public le1 z(j37 j37Var) {
        cr3.f(j37Var, "descriptor");
        if (vp7.a(j37Var)) {
            return new xu3(this.c, this.a);
        }
        return super.z(j37Var);
    }
}
