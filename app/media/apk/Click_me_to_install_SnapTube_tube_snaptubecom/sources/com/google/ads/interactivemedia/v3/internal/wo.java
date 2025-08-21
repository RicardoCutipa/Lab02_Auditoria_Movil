package com.google.ads.interactivemedia.v3.internal;

import java.io.EOFException;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
/* loaded from: classes2.dex */
public final class wo {
    private static final abt<?> a = abt.a(Object.class);
    private final ThreadLocal<Map<abt<?>, wu<?>>> b;
    private final Map<abt<?>, xj<?>> c;
    private final xu d;
    private final zi e;
    private final List<xl> f;
    private final boolean g;
    private final boolean h;
    private final boolean i;
    private final boolean j;
    private final boolean k;

    public wo() {
        this(yj.a, wg.IDENTITY, Collections.emptyMap(), false, false, false, true, false, false, false, xi.DEFAULT, null, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
    }

    public static void a(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    public final String toString() {
        return "{serializeNulls:" + this.g + ",factories:" + this.f + ",instanceCreators:" + this.d + "}";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> xj<T> a(abt<T> abtVar) {
        boolean z;
        xj<T> xjVar = (xj<T>) this.c.get(abtVar == null ? a : abtVar);
        if (xjVar != null) {
            return xjVar;
        }
        Map<abt<?>, wu<?>> map = this.b.get();
        if (map == null) {
            map = new HashMap<>();
            this.b.set(map);
            z = true;
        } else {
            z = false;
        }
        wu<?> wuVar = map.get(abtVar);
        if (wuVar != null) {
            return wuVar;
        }
        try {
            wu<?> wuVar2 = new wu<>();
            map.put(abtVar, wuVar2);
            for (xl xlVar : this.f) {
                xj xjVar2 = (xj<T>) xlVar.a(this, abtVar);
                if (xjVar2 != null) {
                    wuVar2.a(xjVar2);
                    this.c.put(abtVar, xjVar2);
                    return xjVar2;
                }
            }
            throw new IllegalArgumentException("GSON (2.8.5) cannot handle " + abtVar);
        } finally {
            map.remove(abtVar);
            if (z) {
                this.b.remove();
            }
        }
    }

    public wo(yj yjVar, wn wnVar, Map<Type, ww<?>> map, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, xi xiVar, String str, int i, int i2, List<xl> list, List<xl> list2, List<xl> list3) {
        xj wrVar;
        xj wpVar;
        xj wqVar;
        this.b = new ThreadLocal<>();
        this.c = new ConcurrentHashMap();
        xu xuVar = new xu(map);
        this.d = xuVar;
        this.g = z;
        this.h = z3;
        this.i = z4;
        this.j = z5;
        this.k = z6;
        ArrayList arrayList = new ArrayList();
        arrayList.add(aac.D);
        arrayList.add(zp.a);
        arrayList.add(yjVar);
        arrayList.addAll(list3);
        arrayList.add(aac.r);
        arrayList.add(aac.g);
        arrayList.add(aac.d);
        arrayList.add(aac.e);
        arrayList.add(aac.f);
        if (xiVar == xi.DEFAULT) {
            wrVar = aac.k;
        } else {
            wrVar = new wr();
        }
        arrayList.add(aac.a(Long.TYPE, Long.class, wrVar));
        Class cls = Double.TYPE;
        if (z7) {
            wpVar = aac.m;
        } else {
            wpVar = new wp(this);
        }
        arrayList.add(aac.a(cls, Double.class, wpVar));
        Class cls2 = Float.TYPE;
        if (z7) {
            wqVar = aac.l;
        } else {
            wqVar = new wq(this);
        }
        arrayList.add(aac.a(cls2, Float.class, wqVar));
        arrayList.add(aac.n);
        arrayList.add(aac.h);
        arrayList.add(aac.i);
        arrayList.add(aac.a(AtomicLong.class, new ws(wrVar).nullSafe()));
        arrayList.add(aac.a(AtomicLongArray.class, new wt(wrVar).nullSafe()));
        arrayList.add(aac.j);
        arrayList.add(aac.f125o);
        arrayList.add(aac.s);
        arrayList.add(aac.t);
        arrayList.add(aac.a(BigDecimal.class, aac.p));
        arrayList.add(aac.a(BigInteger.class, aac.q));
        arrayList.add(aac.u);
        arrayList.add(aac.v);
        arrayList.add(aac.x);
        arrayList.add(aac.y);
        arrayList.add(aac.B);
        arrayList.add(aac.w);
        arrayList.add(aac.b);
        arrayList.add(zg.a);
        arrayList.add(aac.A);
        arrayList.add(zw.a);
        arrayList.add(zu.a);
        arrayList.add(aac.z);
        arrayList.add(zc.a);
        arrayList.add(aac.a);
        arrayList.add(new ze(xuVar));
        arrayList.add(new zn(xuVar, z2));
        zi ziVar = new zi(xuVar);
        this.e = ziVar;
        arrayList.add(ziVar);
        arrayList.add(aac.E);
        arrayList.add(new zr(xuVar, wnVar, yjVar, ziVar));
        this.f = Collections.unmodifiableList(arrayList);
    }

    public final <T> xj<T> a(xl xlVar, abt<T> abtVar) {
        if (!this.f.contains(xlVar)) {
            xlVar = this.e;
        }
        boolean z = false;
        for (xl xlVar2 : this.f) {
            if (z) {
                xj<T> a2 = xlVar2.a(this, abtVar);
                if (a2 != null) {
                    return a2;
                }
            } else if (xlVar2 == xlVar) {
                z = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + abtVar);
    }

    public final <T> xj<T> a(Class<T> cls) {
        return a((abt) abt.a((Class) cls));
    }

    public final String a(Object obj) {
        if (obj == null) {
            wz wzVar = xb.a;
            StringWriter stringWriter = new StringWriter();
            a(wzVar, stringWriter);
            return stringWriter.toString();
        }
        Type type = obj.getClass();
        StringWriter stringWriter2 = new StringWriter();
        a(obj, type, stringWriter2);
        return stringWriter2.toString();
    }

    private final void a(Object obj, Type type, Appendable appendable) throws xa {
        try {
            abx a2 = a(yu.a(appendable));
            xj a3 = a((abt) abt.a(type));
            boolean g = a2.g();
            a2.b(true);
            boolean h = a2.h();
            a2.c(this.i);
            boolean i = a2.i();
            a2.d(this.g);
            try {
                a3.write(a2, obj);
                a2.b(g);
                a2.c(h);
                a2.d(i);
            } catch (IOException e) {
                throw new xa(e);
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.8.5): " + e2.getMessage(), e2);
            }
        } catch (IOException e3) {
            throw new xa(e3);
        }
    }

    private final void a(wz wzVar, Appendable appendable) throws xa {
        try {
            abx a2 = a(yu.a(appendable));
            boolean g = a2.g();
            a2.b(true);
            boolean h = a2.h();
            a2.c(this.i);
            boolean i = a2.i();
            a2.d(this.g);
            try {
                try {
                    yu.a(wzVar, a2);
                    a2.b(g);
                    a2.c(h);
                    a2.d(i);
                } catch (AssertionError e) {
                    throw new AssertionError("AssertionError (GSON 2.8.5): " + e.getMessage(), e);
                }
            } catch (IOException e2) {
                throw new xa(e2);
            }
        } catch (IOException e3) {
            throw new xa(e3);
        }
    }

    private final abx a(Writer writer) throws IOException {
        if (this.h) {
            writer.write(")]}'\n");
        }
        abx abxVar = new abx(writer);
        if (this.j) {
            abxVar.c("  ");
        }
        abxVar.d(this.g);
        return abxVar;
    }

    public final <T> T a(String str, Class<T> cls) throws xh {
        Object obj;
        if (str == null) {
            obj = null;
        } else {
            abu abuVar = new abu(new StringReader(str));
            abuVar.a(this.k);
            Object a2 = a(abuVar, cls);
            a(a2, abuVar);
            obj = a2;
        }
        return (T) yt.a((Class) cls).cast(obj);
    }

    private static void a(Object obj, abu abuVar) {
        if (obj != null) {
            try {
                if (abuVar.f() == abw.END_DOCUMENT) {
                    return;
                }
                throw new xa("JSON document was not fully consumed.");
            } catch (aby e) {
                throw new xh(e);
            } catch (IOException e2) {
                throw new xa(e2);
            }
        }
    }

    private final <T> T a(abu abuVar, Type type) throws xa, xh {
        boolean q = abuVar.q();
        boolean z = true;
        abuVar.a(true);
        try {
            try {
                try {
                    abuVar.f();
                    z = false;
                    return a((abt) abt.a(type)).read(abuVar);
                } catch (EOFException e) {
                    if (z) {
                        abuVar.a(q);
                        return null;
                    }
                    throw new xh(e);
                } catch (IllegalStateException e2) {
                    throw new xh(e2);
                }
            } catch (IOException e3) {
                throw new xh(e3);
            } catch (AssertionError e4) {
                throw new AssertionError("AssertionError (GSON 2.8.5): " + e4.getMessage(), e4);
            }
        } finally {
            abuVar.a(q);
        }
    }
}
