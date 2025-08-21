package o;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.LongSerializationPolicy;
import com.google.gson.ToNumberPolicy;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.internal.bind.ArrayTypeAdapter;
import com.google.gson.internal.bind.CollectionTypeAdapterFactory;
import com.google.gson.internal.bind.DateTypeAdapter;
import com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory;
import com.google.gson.internal.bind.MapTypeAdapterFactory;
import com.google.gson.internal.bind.NumberTypeAdapter;
import com.google.gson.internal.bind.ObjectTypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
/* loaded from: classes2.dex */
public final class b03 {
    public static final ah2 A = FieldNamingPolicy.IDENTITY;
    public static final m48 B = ToNumberPolicy.DOUBLE;
    public static final m48 C = ToNumberPolicy.LAZILY_PARSED_NUMBER;
    public static final String z = null;
    public final ThreadLocal a;
    public final ConcurrentMap b;
    public final j31 c;
    public final JsonAdapterAnnotationTypeAdapterFactory d;
    public final List e;
    public final Excluder f;
    public final ah2 g;
    public final Map h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final boolean n;

    /* renamed from: o  reason: collision with root package name */
    public final boolean f528o;
    public final boolean p;
    public final String q;
    public final int r;
    public final int s;
    public final LongSerializationPolicy t;
    public final List u;
    public final List v;
    public final m48 w;
    public final m48 x;
    public final List y;

    /* loaded from: classes2.dex */
    public class a extends ja8 {
        public a() {
        }

        @Override // o.ja8
        /* renamed from: e */
        public Double b(wv3 wv3Var) {
            if (wv3Var.n0() == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            }
            return Double.valueOf(wv3Var.x());
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, Number number) {
            if (number == null) {
                sw3Var.v();
                return;
            }
            double doubleValue = number.doubleValue();
            b03.d(doubleValue);
            sw3Var.l0(doubleValue);
        }
    }

    /* loaded from: classes2.dex */
    public class b extends ja8 {
        public b() {
        }

        @Override // o.ja8
        /* renamed from: e */
        public Float b(wv3 wv3Var) {
            if (wv3Var.n0() == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            }
            return Float.valueOf((float) wv3Var.x());
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, Number number) {
            if (number == null) {
                sw3Var.v();
                return;
            }
            float floatValue = number.floatValue();
            b03.d(floatValue);
            if (!(number instanceof Float)) {
                number = Float.valueOf(floatValue);
            }
            sw3Var.q0(number);
        }
    }

    /* loaded from: classes2.dex */
    public class c extends ja8 {
        @Override // o.ja8
        /* renamed from: e */
        public Number b(wv3 wv3Var) {
            if (wv3Var.n0() == JsonToken.NULL) {
                wv3Var.d0();
                return null;
            }
            return Long.valueOf(wv3Var.U());
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, Number number) {
            if (number == null) {
                sw3Var.v();
            } else {
                sw3Var.r0(number.toString());
            }
        }
    }

    /* loaded from: classes2.dex */
    public class d extends ja8 {
        public final /* synthetic */ ja8 a;

        public d(ja8 ja8Var) {
            this.a = ja8Var;
        }

        @Override // o.ja8
        /* renamed from: e */
        public AtomicLong b(wv3 wv3Var) {
            return new AtomicLong(((Number) this.a.b(wv3Var)).longValue());
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, AtomicLong atomicLong) {
            this.a.d(sw3Var, Long.valueOf(atomicLong.get()));
        }
    }

    /* loaded from: classes2.dex */
    public class e extends ja8 {
        public final /* synthetic */ ja8 a;

        public e(ja8 ja8Var) {
            this.a = ja8Var;
        }

        @Override // o.ja8
        /* renamed from: e */
        public AtomicLongArray b(wv3 wv3Var) {
            ArrayList arrayList = new ArrayList();
            wv3Var.a();
            while (wv3Var.r()) {
                arrayList.add(Long.valueOf(((Number) this.a.b(wv3Var)).longValue()));
            }
            wv3Var.g();
            int size = arrayList.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i = 0; i < size; i++) {
                atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
            }
            return atomicLongArray;
        }

        @Override // o.ja8
        /* renamed from: f */
        public void d(sw3 sw3Var, AtomicLongArray atomicLongArray) {
            sw3Var.c();
            int length = atomicLongArray.length();
            for (int i = 0; i < length; i++) {
                this.a.d(sw3Var, Long.valueOf(atomicLongArray.get(i)));
            }
            sw3Var.g();
        }
    }

    /* loaded from: classes2.dex */
    public static class f extends s37 {
        public ja8 a = null;

        private ja8 f() {
            ja8 ja8Var = this.a;
            if (ja8Var != null) {
                return ja8Var;
            }
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }

        @Override // o.ja8
        public Object b(wv3 wv3Var) {
            return f().b(wv3Var);
        }

        @Override // o.ja8
        public void d(sw3 sw3Var, Object obj) {
            f().d(sw3Var, obj);
        }

        @Override // o.s37
        public ja8 e() {
            return f();
        }

        public void g(ja8 ja8Var) {
            if (this.a == null) {
                this.a = ja8Var;
                return;
            }
            throw new AssertionError("Delegate is already set");
        }
    }

    public b03() {
        this(Excluder.g, A, Collections.emptyMap(), false, false, false, true, false, false, false, true, LongSerializationPolicy.DEFAULT, z, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), B, C, Collections.emptyList());
    }

    public static void a(Object obj, wv3 wv3Var) {
        if (obj != null) {
            try {
                if (wv3Var.n0() != JsonToken.END_DOCUMENT) {
                    throw new JsonSyntaxException("JSON document was not fully consumed.");
                }
            } catch (MalformedJsonException e2) {
                throw new JsonSyntaxException(e2);
            } catch (IOException e3) {
                throw new JsonIOException(e3);
            }
        }
    }

    public static ja8 b(ja8 ja8Var) {
        return new d(ja8Var).a();
    }

    public static ja8 c(ja8 ja8Var) {
        return new e(ja8Var).a();
    }

    public static void d(double d2) {
        if (!Double.isNaN(d2) && !Double.isInfinite(d2)) {
            return;
        }
        throw new IllegalArgumentException(d2 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
    }

    public static ja8 u(LongSerializationPolicy longSerializationPolicy) {
        if (longSerializationPolicy == LongSerializationPolicy.DEFAULT) {
            return TypeAdapters.t;
        }
        return new c();
    }

    public void A(Object obj, Appendable appendable) {
        if (obj != null) {
            B(obj, obj.getClass(), appendable);
        } else {
            D(lv3.a, appendable);
        }
    }

    public void B(Object obj, Type type, Appendable appendable) {
        try {
            C(obj, type, w(wp7.c(appendable)));
        } catch (IOException e2) {
            throw new JsonIOException(e2);
        }
    }

    public void C(Object obj, Type type, sw3 sw3Var) {
        ja8 r = r(TypeToken.get(type));
        boolean o2 = sw3Var.o();
        sw3Var.d0(true);
        boolean m = sw3Var.m();
        sw3Var.Y(this.l);
        boolean l = sw3Var.l();
        sw3Var.e0(this.i);
        try {
            try {
                r.d(sw3Var, obj);
            } catch (IOException e2) {
                throw new JsonIOException(e2);
            } catch (AssertionError e3) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e3.getMessage(), e3);
            }
        } finally {
            sw3Var.d0(o2);
            sw3Var.Y(m);
            sw3Var.e0(l);
        }
    }

    public void D(av3 av3Var, Appendable appendable) {
        try {
            E(av3Var, w(wp7.c(appendable)));
        } catch (IOException e2) {
            throw new JsonIOException(e2);
        }
    }

    public void E(av3 av3Var, sw3 sw3Var) {
        boolean o2 = sw3Var.o();
        sw3Var.d0(true);
        boolean m = sw3Var.m();
        sw3Var.Y(this.l);
        boolean l = sw3Var.l();
        sw3Var.e0(this.i);
        try {
            try {
                wp7.b(av3Var, sw3Var);
            } catch (IOException e2) {
                throw new JsonIOException(e2);
            } catch (AssertionError e3) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e3.getMessage(), e3);
            }
        } finally {
            sw3Var.d0(o2);
            sw3Var.Y(m);
            sw3Var.e0(l);
        }
    }

    public av3 F(Object obj) {
        if (obj == null) {
            return lv3.a;
        }
        return G(obj, obj.getClass());
    }

    public av3 G(Object obj, Type type) {
        mw3 mw3Var = new mw3();
        C(obj, type, mw3Var);
        return mw3Var.y0();
    }

    public final ja8 e(boolean z2) {
        if (z2) {
            return TypeAdapters.v;
        }
        return new a();
    }

    public final ja8 f(boolean z2) {
        if (z2) {
            return TypeAdapters.u;
        }
        return new b();
    }

    public Object g(Reader reader, TypeToken typeToken) {
        wv3 v = v(reader);
        Object p = p(v, typeToken);
        a(p, v);
        return p;
    }

    public Object h(Reader reader, Class cls) {
        return u36.b(cls).cast(g(reader, TypeToken.get(cls)));
    }

    public Object i(Reader reader, Type type) {
        return g(reader, TypeToken.get(type));
    }

    public Object j(String str, TypeToken typeToken) {
        if (str == null) {
            return null;
        }
        return g(new StringReader(str), typeToken);
    }

    public Object k(String str, Class cls) {
        return u36.b(cls).cast(j(str, TypeToken.get(cls)));
    }

    public Object l(String str, Type type) {
        return j(str, TypeToken.get(type));
    }

    public Object m(av3 av3Var, TypeToken typeToken) {
        if (av3Var == null) {
            return null;
        }
        return p(new lw3(av3Var), typeToken);
    }

    public Object n(av3 av3Var, Class cls) {
        return u36.b(cls).cast(m(av3Var, TypeToken.get(cls)));
    }

    public Object o(av3 av3Var, Type type) {
        return m(av3Var, TypeToken.get(type));
    }

    public Object p(wv3 wv3Var, TypeToken typeToken) {
        boolean t = wv3Var.t();
        boolean z2 = true;
        wv3Var.x0(true);
        try {
            try {
                try {
                    wv3Var.n0();
                    z2 = false;
                    return r(typeToken).b(wv3Var);
                } catch (AssertionError e2) {
                    throw new AssertionError("AssertionError (GSON 2.10.1): " + e2.getMessage(), e2);
                } catch (IllegalStateException e3) {
                    throw new JsonSyntaxException(e3);
                }
            } catch (EOFException e4) {
                if (z2) {
                    wv3Var.x0(t);
                    return null;
                }
                throw new JsonSyntaxException(e4);
            } catch (IOException e5) {
                throw new JsonSyntaxException(e5);
            }
        } finally {
            wv3Var.x0(t);
        }
    }

    public Object q(wv3 wv3Var, Type type) {
        return p(wv3Var, TypeToken.get(type));
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
        r2.g(r4);
        r0.put(r7, r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public o.ja8 r(com.google.gson.reflect.TypeToken r7) {
        /*
            r6 = this;
            java.lang.String r0 = "type must not be null"
            java.util.Objects.requireNonNull(r7, r0)
            java.util.concurrent.ConcurrentMap r0 = r6.b
            java.lang.Object r0 = r0.get(r7)
            o.ja8 r0 = (o.ja8) r0
            if (r0 == 0) goto L10
            return r0
        L10:
            java.lang.ThreadLocal r0 = r6.a
            java.lang.Object r0 = r0.get()
            java.util.Map r0 = (java.util.Map) r0
            if (r0 != 0) goto L26
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.ThreadLocal r1 = r6.a
            r1.set(r0)
            r1 = 1
            goto L30
        L26:
            java.lang.Object r1 = r0.get(r7)
            o.ja8 r1 = (o.ja8) r1
            if (r1 == 0) goto L2f
            return r1
        L2f:
            r1 = 0
        L30:
            o.b03$f r2 = new o.b03$f     // Catch: java.lang.Throwable -> L58
            r2.<init>()     // Catch: java.lang.Throwable -> L58
            r0.put(r7, r2)     // Catch: java.lang.Throwable -> L58
            java.util.List r3 = r6.e     // Catch: java.lang.Throwable -> L58
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L58
            r4 = 0
        L3f:
            boolean r5 = r3.hasNext()     // Catch: java.lang.Throwable -> L58
            if (r5 == 0) goto L5a
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L58
            o.ka8 r4 = (o.ka8) r4     // Catch: java.lang.Throwable -> L58
            o.ja8 r4 = r4.a(r6, r7)     // Catch: java.lang.Throwable -> L58
            if (r4 == 0) goto L3f
            r2.g(r4)     // Catch: java.lang.Throwable -> L58
            r0.put(r7, r4)     // Catch: java.lang.Throwable -> L58
            goto L5a
        L58:
            r7 = move-exception
            goto L82
        L5a:
            if (r1 == 0) goto L61
            java.lang.ThreadLocal r2 = r6.a
            r2.remove()
        L61:
            if (r4 == 0) goto L6b
            if (r1 == 0) goto L6a
            java.util.concurrent.ConcurrentMap r7 = r6.b
            r7.putAll(r0)
        L6a:
            return r4
        L6b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "GSON (2.10.1) cannot handle "
            r1.append(r2)
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            r0.<init>(r7)
            throw r0
        L82:
            if (r1 == 0) goto L89
            java.lang.ThreadLocal r0 = r6.a
            r0.remove()
        L89:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: o.b03.r(com.google.gson.reflect.TypeToken):o.ja8");
    }

    public ja8 s(Class cls) {
        return r(TypeToken.get(cls));
    }

    public ja8 t(ka8 ka8Var, TypeToken typeToken) {
        if (!this.e.contains(ka8Var)) {
            ka8Var = this.d;
        }
        boolean z2 = false;
        for (ka8 ka8Var2 : this.e) {
            if (!z2) {
                if (ka8Var2 == ka8Var) {
                    z2 = true;
                }
            } else {
                ja8 a2 = ka8Var2.a(this, typeToken);
                if (a2 != null) {
                    return a2;
                }
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + typeToken);
    }

    public String toString() {
        return "{serializeNulls:" + this.i + ",factories:" + this.e + ",instanceCreators:" + this.c + "}";
    }

    public wv3 v(Reader reader) {
        wv3 wv3Var = new wv3(reader);
        wv3Var.x0(this.n);
        return wv3Var;
    }

    public sw3 w(Writer writer) {
        if (this.k) {
            writer.write(")]}'\n");
        }
        sw3 sw3Var = new sw3(writer);
        if (this.m) {
            sw3Var.Z("  ");
        }
        sw3Var.Y(this.l);
        sw3Var.d0(this.n);
        sw3Var.e0(this.i);
        return sw3Var;
    }

    public String x(Object obj) {
        if (obj == null) {
            return z(lv3.a);
        }
        return y(obj, obj.getClass());
    }

    public String y(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        B(obj, type, stringWriter);
        return stringWriter.toString();
    }

    public String z(av3 av3Var) {
        StringWriter stringWriter = new StringWriter();
        D(av3Var, stringWriter);
        return stringWriter.toString();
    }

    public b03(Excluder excluder, ah2 ah2Var, Map map, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, LongSerializationPolicy longSerializationPolicy, String str, int i, int i2, List list, List list2, List list3, m48 m48Var, m48 m48Var2, List list4) {
        this.a = new ThreadLocal();
        this.b = new ConcurrentHashMap();
        this.f = excluder;
        this.g = ah2Var;
        this.h = map;
        j31 j31Var = new j31(map, z9, list4);
        this.c = j31Var;
        this.i = z2;
        this.j = z3;
        this.k = z4;
        this.l = z5;
        this.m = z6;
        this.n = z7;
        this.f528o = z8;
        this.p = z9;
        this.t = longSerializationPolicy;
        this.q = str;
        this.r = i;
        this.s = i2;
        this.u = list;
        this.v = list2;
        this.w = m48Var;
        this.x = m48Var2;
        this.y = list4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(TypeAdapters.W);
        arrayList.add(ObjectTypeAdapter.e(m48Var));
        arrayList.add(excluder);
        arrayList.addAll(list3);
        arrayList.add(TypeAdapters.C);
        arrayList.add(TypeAdapters.m);
        arrayList.add(TypeAdapters.g);
        arrayList.add(TypeAdapters.i);
        arrayList.add(TypeAdapters.k);
        ja8 u = u(longSerializationPolicy);
        arrayList.add(TypeAdapters.b(Long.TYPE, Long.class, u));
        arrayList.add(TypeAdapters.b(Double.TYPE, Double.class, e(z8)));
        arrayList.add(TypeAdapters.b(Float.TYPE, Float.class, f(z8)));
        arrayList.add(NumberTypeAdapter.e(m48Var2));
        arrayList.add(TypeAdapters.f267o);
        arrayList.add(TypeAdapters.q);
        arrayList.add(TypeAdapters.c(AtomicLong.class, b(u)));
        arrayList.add(TypeAdapters.c(AtomicLongArray.class, c(u)));
        arrayList.add(TypeAdapters.s);
        arrayList.add(TypeAdapters.x);
        arrayList.add(TypeAdapters.E);
        arrayList.add(TypeAdapters.G);
        arrayList.add(TypeAdapters.c(BigDecimal.class, TypeAdapters.z));
        arrayList.add(TypeAdapters.c(BigInteger.class, TypeAdapters.A));
        arrayList.add(TypeAdapters.c(LazilyParsedNumber.class, TypeAdapters.B));
        arrayList.add(TypeAdapters.I);
        arrayList.add(TypeAdapters.K);
        arrayList.add(TypeAdapters.O);
        arrayList.add(TypeAdapters.Q);
        arrayList.add(TypeAdapters.U);
        arrayList.add(TypeAdapters.M);
        arrayList.add(TypeAdapters.d);
        arrayList.add(DateTypeAdapter.b);
        arrayList.add(TypeAdapters.S);
        if (dm7.a) {
            arrayList.add(dm7.e);
            arrayList.add(dm7.d);
            arrayList.add(dm7.f);
        }
        arrayList.add(ArrayTypeAdapter.c);
        arrayList.add(TypeAdapters.b);
        arrayList.add(new CollectionTypeAdapterFactory(j31Var));
        arrayList.add(new MapTypeAdapterFactory(j31Var, z3));
        JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory = new JsonAdapterAnnotationTypeAdapterFactory(j31Var);
        this.d = jsonAdapterAnnotationTypeAdapterFactory;
        arrayList.add(jsonAdapterAnnotationTypeAdapterFactory);
        arrayList.add(TypeAdapters.X);
        arrayList.add(new ReflectiveTypeAdapterFactory(j31Var, ah2Var, excluder, jsonAdapterAnnotationTypeAdapterFactory, list4));
        this.e = Collections.unmodifiableList(arrayList);
    }
}
