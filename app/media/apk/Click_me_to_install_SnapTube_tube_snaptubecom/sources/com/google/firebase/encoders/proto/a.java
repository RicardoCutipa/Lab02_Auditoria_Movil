package com.google.firebase.encoders.proto;

import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.proto.Protobuf;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Map;
import o.p66;
import o.qc5;
import o.rc5;
import o.t14;
import o.w66;
import o.yj8;
import o.zg2;
/* loaded from: classes2.dex */
public final class a implements rc5 {
    public static final Charset f = Charset.forName("UTF-8");
    public static final zg2 g = zg2.a("key").b(AtProtobuf.b().c(1).a()).a();
    public static final zg2 h = zg2.a("value").b(AtProtobuf.b().c(2).a()).a();
    public static final qc5 i = new qc5() { // from class: o.r66
        @Override // o.f32
        public final void a(Object obj, Object obj2) {
            com.google.firebase.encoders.proto.a.v((Map.Entry) obj, (rc5) obj2);
        }
    };
    public OutputStream a;
    public final Map b;
    public final Map c;
    public final qc5 d;
    public final w66 e = new w66(this);

    /* renamed from: com.google.firebase.encoders.proto.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C0265a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Protobuf.IntEncoding.values().length];
            a = iArr;
            try {
                iArr[Protobuf.IntEncoding.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Protobuf.IntEncoding.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Protobuf.IntEncoding.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public a(OutputStream outputStream, Map map, Map map2, qc5 qc5Var) {
        this.a = outputStream;
        this.b = map;
        this.c = map2;
        this.d = qc5Var;
    }

    public static ByteBuffer o(int i2) {
        return ByteBuffer.allocate(i2).order(ByteOrder.LITTLE_ENDIAN);
    }

    public static Protobuf t(zg2 zg2Var) {
        Protobuf protobuf = (Protobuf) zg2Var.c(Protobuf.class);
        if (protobuf != null) {
            return protobuf;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    public static int u(zg2 zg2Var) {
        Protobuf protobuf = (Protobuf) zg2Var.c(Protobuf.class);
        if (protobuf != null) {
            return protobuf.tag();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    public static /* synthetic */ void v(Map.Entry entry, rc5 rc5Var) {
        rc5Var.e(g, entry.getKey());
        rc5Var.e(h, entry.getValue());
    }

    @Override // o.rc5
    public rc5 e(zg2 zg2Var, Object obj) {
        return n(zg2Var, obj, true);
    }

    @Override // o.rc5
    /* renamed from: f */
    public a c(zg2 zg2Var, int i2) {
        return g(zg2Var, i2, true);
    }

    public a g(zg2 zg2Var, int i2, boolean z) {
        if (z && i2 == 0) {
            return this;
        }
        Protobuf t = t(zg2Var);
        int i3 = C0265a.a[t.intEncoding().ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3) {
                    w((t.tag() << 3) | 5);
                    this.a.write(o(4).putInt(i2).array());
                }
            } else {
                w(t.tag() << 3);
                w((i2 << 1) ^ (i2 >> 31));
            }
        } else {
            w(t.tag() << 3);
            w(i2);
        }
        return this;
    }

    @Override // o.rc5
    /* renamed from: h */
    public a d(zg2 zg2Var, long j) {
        return i(zg2Var, j, true);
    }

    public a i(zg2 zg2Var, long j, boolean z) {
        if (z && j == 0) {
            return this;
        }
        Protobuf t = t(zg2Var);
        int i2 = C0265a.a[t.intEncoding().ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    w((t.tag() << 3) | 1);
                    this.a.write(o(8).putLong(j).array());
                }
            } else {
                w(t.tag() << 3);
                x((j >> 63) ^ (j << 1));
            }
        } else {
            w(t.tag() << 3);
            x(j);
        }
        return this;
    }

    @Override // o.rc5
    /* renamed from: j */
    public a b(zg2 zg2Var, boolean z) {
        return k(zg2Var, z, true);
    }

    public a k(zg2 zg2Var, boolean z, boolean z2) {
        return g(zg2Var, z ? 1 : 0, z2);
    }

    public rc5 l(zg2 zg2Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return this;
        }
        w((u(zg2Var) << 3) | 1);
        this.a.write(o(8).putDouble(d).array());
        return this;
    }

    public rc5 m(zg2 zg2Var, float f2, boolean z) {
        if (z && f2 == 0.0f) {
            return this;
        }
        w((u(zg2Var) << 3) | 5);
        this.a.write(o(4).putFloat(f2).array());
        return this;
    }

    public rc5 n(zg2 zg2Var, Object obj, boolean z) {
        if (obj == null) {
            return this;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z && charSequence.length() == 0) {
                return this;
            }
            w((u(zg2Var) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f);
            w(bytes.length);
            this.a.write(bytes);
            return this;
        } else if (obj instanceof Collection) {
            for (Object obj2 : (Collection) obj) {
                n(zg2Var, obj2, false);
            }
            return this;
        } else if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                q(i, zg2Var, entry, false);
            }
            return this;
        } else if (obj instanceof Double) {
            return l(zg2Var, ((Double) obj).doubleValue(), z);
        } else {
            if (obj instanceof Float) {
                return m(zg2Var, ((Float) obj).floatValue(), z);
            }
            if (obj instanceof Number) {
                return i(zg2Var, ((Number) obj).longValue(), z);
            }
            if (obj instanceof Boolean) {
                return k(zg2Var, ((Boolean) obj).booleanValue(), z);
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return this;
                }
                w((u(zg2Var) << 3) | 2);
                w(bArr.length);
                this.a.write(bArr);
                return this;
            }
            qc5 qc5Var = (qc5) this.b.get(obj.getClass());
            if (qc5Var != null) {
                return q(qc5Var, zg2Var, obj, z);
            }
            yj8 yj8Var = (yj8) this.c.get(obj.getClass());
            if (yj8Var != null) {
                return r(yj8Var, zg2Var, obj, z);
            }
            if (obj instanceof p66) {
                return c(zg2Var, ((p66) obj).getNumber());
            }
            if (obj instanceof Enum) {
                return c(zg2Var, ((Enum) obj).ordinal());
            }
            return q(this.d, zg2Var, obj, z);
        }
    }

    public final long p(qc5 qc5Var, Object obj) {
        t14 t14Var = new t14();
        try {
            OutputStream outputStream = this.a;
            this.a = t14Var;
            qc5Var.a(obj, this);
            this.a = outputStream;
            long a = t14Var.a();
            t14Var.close();
            return a;
        } catch (Throwable th) {
            try {
                t14Var.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final a q(qc5 qc5Var, zg2 zg2Var, Object obj, boolean z) {
        long p = p(qc5Var, obj);
        if (z && p == 0) {
            return this;
        }
        w((u(zg2Var) << 3) | 2);
        x(p);
        qc5Var.a(obj, this);
        return this;
    }

    public final a r(yj8 yj8Var, zg2 zg2Var, Object obj, boolean z) {
        this.e.c(zg2Var, z);
        yj8Var.a(obj, this.e);
        return this;
    }

    public a s(Object obj) {
        if (obj == null) {
            return this;
        }
        qc5 qc5Var = (qc5) this.b.get(obj.getClass());
        if (qc5Var != null) {
            qc5Var.a(obj, this);
            return this;
        }
        throw new EncodingException("No encoder for " + obj.getClass());
    }

    public final void w(int i2) {
        while ((i2 & (-128)) != 0) {
            this.a.write((i2 & 127) | 128);
            i2 >>>= 7;
        }
        this.a.write(i2 & 127);
    }

    public final void x(long j) {
        while (((-128) & j) != 0) {
            this.a.write((((int) j) & 127) | 128);
            j >>>= 7;
        }
        this.a.write(((int) j) & 127);
    }
}
