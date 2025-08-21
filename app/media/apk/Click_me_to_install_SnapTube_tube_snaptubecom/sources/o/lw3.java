package o;

import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes2.dex */
public final class lw3 extends wv3 {
    public static final Reader t = new a();
    public static final Object u = new Object();
    public Object[] p;
    public int q;
    public String[] r;
    public int[] s;

    /* loaded from: classes2.dex */
    public class a extends Reader {
        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    }

    /* loaded from: classes2.dex */
    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            a = iArr;
            try {
                iArr[JsonToken.NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[JsonToken.END_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[JsonToken.END_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[JsonToken.END_DOCUMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public lw3(av3 av3Var) {
        super(t);
        this.p = new Object[32];
        this.q = 0;
        this.r = new String[32];
        this.s = new int[32];
        K0(av3Var);
    }

    private String v() {
        return " at path " + z();
    }

    @Override // o.wv3
    public void C0() {
        int i = b.a[n0().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        I0();
                        int i2 = this.q;
                        if (i2 > 0) {
                            int[] iArr = this.s;
                            int i3 = i2 - 1;
                            iArr[i3] = iArr[i3] + 1;
                            return;
                        }
                        return;
                    }
                    return;
                }
                k();
                return;
            }
            g();
            return;
        }
        G0(true);
    }

    public final void E0(JsonToken jsonToken) {
        if (n0() == jsonToken) {
            return;
        }
        throw new IllegalStateException("Expected " + jsonToken + " but was " + n0() + v());
    }

    public av3 F0() {
        JsonToken n0 = n0();
        if (n0 != JsonToken.NAME && n0 != JsonToken.END_ARRAY && n0 != JsonToken.END_OBJECT && n0 != JsonToken.END_DOCUMENT) {
            av3 av3Var = (av3) H0();
            C0();
            return av3Var;
        }
        throw new IllegalStateException("Unexpected " + n0 + " when reading a JsonElement.");
    }

    public final String G0(boolean z) {
        String str;
        E0(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) H0()).next();
        String str2 = (String) entry.getKey();
        String[] strArr = this.r;
        int i = this.q - 1;
        if (z) {
            str = "<skipped>";
        } else {
            str = str2;
        }
        strArr[i] = str;
        K0(entry.getValue());
        return str2;
    }

    public final Object H0() {
        return this.p[this.q - 1];
    }

    public final Object I0() {
        Object[] objArr = this.p;
        int i = this.q - 1;
        this.q = i;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    public void J0() {
        E0(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) H0()).next();
        K0(entry.getValue());
        K0(new sv3((String) entry.getKey()));
    }

    public final void K0(Object obj) {
        int i = this.q;
        Object[] objArr = this.p;
        if (i == objArr.length) {
            int i2 = i * 2;
            this.p = Arrays.copyOf(objArr, i2);
            this.s = Arrays.copyOf(this.s, i2);
            this.r = (String[]) Arrays.copyOf(this.r, i2);
        }
        Object[] objArr2 = this.p;
        int i3 = this.q;
        this.q = i3 + 1;
        objArr2[i3] = obj;
    }

    @Override // o.wv3
    public long U() {
        JsonToken n0 = n0();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (n0 != jsonToken && n0 != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + n0 + v());
        }
        long i = ((sv3) H0()).i();
        I0();
        int i2 = this.q;
        if (i2 > 0) {
            int[] iArr = this.s;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
        return i;
    }

    @Override // o.wv3
    public String Y() {
        return G0(false);
    }

    @Override // o.wv3
    public void a() {
        E0(JsonToken.BEGIN_ARRAY);
        K0(((ou3) H0()).iterator());
        this.s[this.q - 1] = 0;
    }

    @Override // o.wv3
    public void b() {
        E0(JsonToken.BEGIN_OBJECT);
        K0(((nv3) H0()).u().iterator());
    }

    @Override // o.wv3, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.p = new Object[]{u};
        this.q = 1;
    }

    @Override // o.wv3
    public void d0() {
        E0(JsonToken.NULL);
        I0();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // o.wv3
    public void g() {
        E0(JsonToken.END_ARRAY);
        I0();
        I0();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // o.wv3
    public String g0() {
        JsonToken n0 = n0();
        JsonToken jsonToken = JsonToken.STRING;
        if (n0 != jsonToken && n0 != JsonToken.NUMBER) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + n0 + v());
        }
        String k = ((sv3) I0()).k();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return k;
    }

    @Override // o.wv3
    public void k() {
        E0(JsonToken.END_OBJECT);
        this.r[this.q - 1] = null;
        I0();
        I0();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    public final String m(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i = 0;
        while (true) {
            int i2 = this.q;
            if (i < i2) {
                Object[] objArr = this.p;
                Object obj = objArr[i];
                if (obj instanceof ou3) {
                    i++;
                    if (i < i2 && (objArr[i] instanceof Iterator)) {
                        int i3 = this.s[i];
                        if (z && i3 > 0 && (i == i2 - 1 || i == i2 - 2)) {
                            i3--;
                        }
                        sb.append('[');
                        sb.append(i3);
                        sb.append(']');
                    }
                } else if ((obj instanceof nv3) && (i = i + 1) < i2 && (objArr[i] instanceof Iterator)) {
                    sb.append('.');
                    String str = this.r[i];
                    if (str != null) {
                        sb.append(str);
                    }
                }
                i++;
            } else {
                return sb.toString();
            }
        }
    }

    @Override // o.wv3
    public JsonToken n0() {
        if (this.q == 0) {
            return JsonToken.END_DOCUMENT;
        }
        Object H0 = H0();
        if (H0 instanceof Iterator) {
            boolean z = this.p[this.q - 2] instanceof nv3;
            Iterator it2 = (Iterator) H0;
            if (it2.hasNext()) {
                if (z) {
                    return JsonToken.NAME;
                }
                K0(it2.next());
                return n0();
            } else if (z) {
                return JsonToken.END_OBJECT;
            } else {
                return JsonToken.END_ARRAY;
            }
        } else if (H0 instanceof nv3) {
            return JsonToken.BEGIN_OBJECT;
        } else {
            if (H0 instanceof ou3) {
                return JsonToken.BEGIN_ARRAY;
            }
            if (H0 instanceof sv3) {
                sv3 sv3Var = (sv3) H0;
                if (sv3Var.t()) {
                    return JsonToken.STRING;
                }
                if (sv3Var.q()) {
                    return JsonToken.BOOLEAN;
                }
                if (sv3Var.s()) {
                    return JsonToken.NUMBER;
                }
                throw new AssertionError();
            } else if (H0 instanceof lv3) {
                return JsonToken.NULL;
            } else {
                if (H0 == u) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                throw new MalformedJsonException("Custom JsonElement subclass " + H0.getClass().getName() + " is not supported");
            }
        }
    }

    @Override // o.wv3
    public String o() {
        return m(true);
    }

    @Override // o.wv3
    public boolean r() {
        JsonToken n0 = n0();
        if (n0 != JsonToken.END_OBJECT && n0 != JsonToken.END_ARRAY && n0 != JsonToken.END_DOCUMENT) {
            return true;
        }
        return false;
    }

    @Override // o.wv3
    public String toString() {
        return lw3.class.getSimpleName() + v();
    }

    @Override // o.wv3
    public boolean w() {
        E0(JsonToken.BOOLEAN);
        boolean a2 = ((sv3) I0()).a();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return a2;
    }

    @Override // o.wv3
    public double x() {
        JsonToken n0 = n0();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (n0 != jsonToken && n0 != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + n0 + v());
        }
        double c = ((sv3) H0()).c();
        if (!t() && (Double.isNaN(c) || Double.isInfinite(c))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + c);
        }
        I0();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return c;
    }

    @Override // o.wv3
    public int y() {
        JsonToken n0 = n0();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (n0 != jsonToken && n0 != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + n0 + v());
        }
        int e = ((sv3) H0()).e();
        I0();
        int i = this.q;
        if (i > 0) {
            int[] iArr = this.s;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return e;
    }

    @Override // o.wv3
    public String z() {
        return m(false);
    }
}
