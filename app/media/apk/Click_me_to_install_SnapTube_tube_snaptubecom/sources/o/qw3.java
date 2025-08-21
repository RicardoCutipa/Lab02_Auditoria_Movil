package o;

import android.util.Base64;
import android.util.JsonWriter;
import com.google.firebase.encoders.EncodingException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Map;
/* loaded from: classes2.dex */
public final class qw3 implements rc5, zj8 {
    public qw3 a = null;
    public boolean b = true;
    public final JsonWriter c;
    public final Map d;
    public final Map e;
    public final qc5 f;
    public final boolean g;

    public qw3(Writer writer, Map map, Map map2, qc5 qc5Var, boolean z) {
        this.c = new JsonWriter(writer);
        this.d = map;
        this.e = map2;
        this.f = qc5Var;
        this.g = z;
    }

    @Override // o.rc5
    public rc5 b(zg2 zg2Var, boolean z) {
        return n(zg2Var.b(), z);
    }

    @Override // o.rc5
    public rc5 c(zg2 zg2Var, int i) {
        return k(zg2Var.b(), i);
    }

    @Override // o.rc5
    public rc5 d(zg2 zg2Var, long j) {
        return l(zg2Var.b(), j);
    }

    @Override // o.rc5
    public rc5 e(zg2 zg2Var, Object obj) {
        return m(zg2Var.b(), obj);
    }

    public qw3 g(int i) {
        v();
        this.c.value(i);
        return this;
    }

    public qw3 h(long j) {
        v();
        this.c.value(j);
        return this;
    }

    public qw3 i(Object obj, boolean z) {
        int[] iArr;
        Class<?> cls;
        int i = 0;
        if (z && q(obj)) {
            if (obj == null) {
                cls = null;
            } else {
                cls = obj.getClass();
            }
            throw new EncodingException(String.format("%s cannot be encoded inline", cls));
        } else if (obj == null) {
            this.c.nullValue();
            return this;
        } else if (obj instanceof Number) {
            this.c.value((Number) obj);
            return this;
        } else if (obj.getClass().isArray()) {
            if (obj instanceof byte[]) {
                return p((byte[]) obj);
            }
            this.c.beginArray();
            if (obj instanceof int[]) {
                int length = ((int[]) obj).length;
                while (i < length) {
                    this.c.value(iArr[i]);
                    i++;
                }
            } else if (obj instanceof long[]) {
                long[] jArr = (long[]) obj;
                int length2 = jArr.length;
                while (i < length2) {
                    h(jArr[i]);
                    i++;
                }
            } else if (obj instanceof double[]) {
                double[] dArr = (double[]) obj;
                int length3 = dArr.length;
                while (i < length3) {
                    this.c.value(dArr[i]);
                    i++;
                }
            } else if (obj instanceof boolean[]) {
                boolean[] zArr = (boolean[]) obj;
                int length4 = zArr.length;
                while (i < length4) {
                    this.c.value(zArr[i]);
                    i++;
                }
            } else if (obj instanceof Number[]) {
                for (Number number : (Number[]) obj) {
                    i(number, false);
                }
            } else {
                for (Object obj2 : (Object[]) obj) {
                    i(obj2, false);
                }
            }
            this.c.endArray();
            return this;
        } else if (obj instanceof Collection) {
            this.c.beginArray();
            for (Object obj3 : (Collection) obj) {
                i(obj3, false);
            }
            this.c.endArray();
            return this;
        } else if (obj instanceof Map) {
            this.c.beginObject();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                try {
                    m((String) key, entry.getValue());
                } catch (ClassCastException e) {
                    throw new EncodingException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e);
                }
            }
            this.c.endObject();
            return this;
        } else {
            qc5 qc5Var = (qc5) this.d.get(obj.getClass());
            if (qc5Var != null) {
                return s(qc5Var, obj, z);
            }
            yj8 yj8Var = (yj8) this.e.get(obj.getClass());
            if (yj8Var != null) {
                yj8Var.a(obj, this);
                return this;
            } else if (obj instanceof Enum) {
                a(((Enum) obj).name());
                return this;
            } else {
                return s(this.f, obj, z);
            }
        }
    }

    @Override // o.zj8
    /* renamed from: j */
    public qw3 a(String str) {
        v();
        this.c.value(str);
        return this;
    }

    public qw3 k(String str, int i) {
        v();
        this.c.name(str);
        return g(i);
    }

    public qw3 l(String str, long j) {
        v();
        this.c.name(str);
        return h(j);
    }

    public qw3 m(String str, Object obj) {
        if (this.g) {
            return u(str, obj);
        }
        return t(str, obj);
    }

    public qw3 n(String str, boolean z) {
        v();
        this.c.name(str);
        return f(z);
    }

    @Override // o.zj8
    /* renamed from: o */
    public qw3 f(boolean z) {
        v();
        this.c.value(z);
        return this;
    }

    public qw3 p(byte[] bArr) {
        v();
        if (bArr == null) {
            this.c.nullValue();
        } else {
            this.c.value(Base64.encodeToString(bArr, 2));
        }
        return this;
    }

    public final boolean q(Object obj) {
        if (obj != null && !obj.getClass().isArray() && !(obj instanceof Collection) && !(obj instanceof Date) && !(obj instanceof Enum) && !(obj instanceof Number)) {
            return false;
        }
        return true;
    }

    public void r() {
        v();
        this.c.flush();
    }

    public qw3 s(qc5 qc5Var, Object obj, boolean z) {
        if (!z) {
            this.c.beginObject();
        }
        qc5Var.a(obj, this);
        if (!z) {
            this.c.endObject();
        }
        return this;
    }

    public final qw3 t(String str, Object obj) {
        v();
        this.c.name(str);
        if (obj == null) {
            this.c.nullValue();
            return this;
        }
        return i(obj, false);
    }

    public final qw3 u(String str, Object obj) {
        if (obj == null) {
            return this;
        }
        v();
        this.c.name(str);
        return i(obj, false);
    }

    public final void v() {
        if (this.b) {
            qw3 qw3Var = this.a;
            if (qw3Var != null) {
                qw3Var.v();
                this.a.b = false;
                this.a = null;
                this.c.endObject();
                return;
            }
            return;
        }
        throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
    }
}
