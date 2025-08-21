package o;

import android.os.Bundle;
import android.os.Parcelable;
import io.intercom.android.sdk.views.holder.AttributeType;
import java.io.Serializable;
import net.pubnative.library.request.PubnativeRequest;
/* loaded from: classes.dex */
public abstract class a25 {
    public static final l c = new l(null);
    public static final a25 d = new f();
    public static final a25 e = new i();
    public static final a25 f = new e();
    public static final a25 g = new h();
    public static final a25 h = new g();
    public static final a25 i = new d();
    public static final a25 j = new c();
    public static final a25 k = new b();
    public static final a25 l = new a();
    public static final a25 m = new k();
    public static final a25 n = new j();
    public final boolean a;
    public final String b = "nav_type";

    /* loaded from: classes.dex */
    public static final class a extends a25 {
        public a() {
            super(true);
        }

        @Override // o.a25
        public String b() {
            return "boolean[]";
        }

        @Override // o.a25
        /* renamed from: g */
        public boolean[] a(Bundle bundle, String str) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            return (boolean[]) bundle.get(str);
        }

        @Override // o.a25
        /* renamed from: h */
        public boolean[] e(String str) {
            cr3.f(str, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // o.a25
        /* renamed from: i */
        public void f(Bundle bundle, String str, boolean[] zArr) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            bundle.putBooleanArray(str, zArr);
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends a25 {
        public b() {
            super(false);
        }

        @Override // o.a25
        public String b() {
            return AttributeType.BOOLEAN;
        }

        @Override // o.a25
        public /* bridge */ /* synthetic */ void f(Bundle bundle, String str, Object obj) {
            i(bundle, str, ((Boolean) obj).booleanValue());
        }

        @Override // o.a25
        /* renamed from: g */
        public Boolean a(Bundle bundle, String str) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            return (Boolean) bundle.get(str);
        }

        @Override // o.a25
        /* renamed from: h */
        public Boolean e(String str) {
            boolean z;
            cr3.f(str, "value");
            if (cr3.a(str, "true")) {
                z = true;
            } else if (cr3.a(str, "false")) {
                z = false;
            } else {
                throw new IllegalArgumentException("A boolean NavType only accepts \"true\" or \"false\" values.");
            }
            return Boolean.valueOf(z);
        }

        public void i(Bundle bundle, String str, boolean z) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            bundle.putBoolean(str, z);
        }
    }

    /* loaded from: classes.dex */
    public static final class c extends a25 {
        public c() {
            super(true);
        }

        @Override // o.a25
        public String b() {
            return "float[]";
        }

        @Override // o.a25
        /* renamed from: g */
        public float[] a(Bundle bundle, String str) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            return (float[]) bundle.get(str);
        }

        @Override // o.a25
        /* renamed from: h */
        public float[] e(String str) {
            cr3.f(str, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // o.a25
        /* renamed from: i */
        public void f(Bundle bundle, String str, float[] fArr) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            bundle.putFloatArray(str, fArr);
        }
    }

    /* loaded from: classes.dex */
    public static final class d extends a25 {
        public d() {
            super(false);
        }

        @Override // o.a25
        public String b() {
            return AttributeType.FLOAT;
        }

        @Override // o.a25
        public /* bridge */ /* synthetic */ void f(Bundle bundle, String str, Object obj) {
            i(bundle, str, ((Number) obj).floatValue());
        }

        @Override // o.a25
        /* renamed from: g */
        public Float a(Bundle bundle, String str) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            Object obj = bundle.get(str);
            if (obj != null) {
                return (Float) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        }

        @Override // o.a25
        /* renamed from: h */
        public Float e(String str) {
            cr3.f(str, "value");
            return Float.valueOf(Float.parseFloat(str));
        }

        public void i(Bundle bundle, String str, float f) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            bundle.putFloat(str, f);
        }
    }

    /* loaded from: classes.dex */
    public static final class e extends a25 {
        public e() {
            super(true);
        }

        @Override // o.a25
        public String b() {
            return "integer[]";
        }

        @Override // o.a25
        /* renamed from: g */
        public int[] a(Bundle bundle, String str) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            return (int[]) bundle.get(str);
        }

        @Override // o.a25
        /* renamed from: h */
        public int[] e(String str) {
            cr3.f(str, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // o.a25
        /* renamed from: i */
        public void f(Bundle bundle, String str, int[] iArr) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            bundle.putIntArray(str, iArr);
        }
    }

    /* loaded from: classes.dex */
    public static final class f extends a25 {
        public f() {
            super(false);
        }

        @Override // o.a25
        public String b() {
            return "integer";
        }

        @Override // o.a25
        public /* bridge */ /* synthetic */ void f(Bundle bundle, String str, Object obj) {
            i(bundle, str, ((Number) obj).intValue());
        }

        @Override // o.a25
        /* renamed from: g */
        public Integer a(Bundle bundle, String str) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            Object obj = bundle.get(str);
            if (obj != null) {
                return (Integer) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }

        @Override // o.a25
        /* renamed from: h */
        public Integer e(String str) {
            int parseInt;
            cr3.f(str, "value");
            if (wq7.M(str, "0x", false, 2, null)) {
                String substring = str.substring(2);
                cr3.e(substring, "this as java.lang.String).substring(startIndex)");
                parseInt = Integer.parseInt(substring, el0.a(16));
            } else {
                parseInt = Integer.parseInt(str);
            }
            return Integer.valueOf(parseInt);
        }

        public void i(Bundle bundle, String str, int i) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            bundle.putInt(str, i);
        }
    }

    /* loaded from: classes.dex */
    public static final class g extends a25 {
        public g() {
            super(true);
        }

        @Override // o.a25
        public String b() {
            return "long[]";
        }

        @Override // o.a25
        /* renamed from: g */
        public long[] a(Bundle bundle, String str) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            return (long[]) bundle.get(str);
        }

        @Override // o.a25
        /* renamed from: h */
        public long[] e(String str) {
            cr3.f(str, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // o.a25
        /* renamed from: i */
        public void f(Bundle bundle, String str, long[] jArr) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            bundle.putLongArray(str, jArr);
        }
    }

    /* loaded from: classes.dex */
    public static final class h extends a25 {
        public h() {
            super(false);
        }

        @Override // o.a25
        public String b() {
            return PubnativeRequest.Parameters.LONG;
        }

        @Override // o.a25
        public /* bridge */ /* synthetic */ void f(Bundle bundle, String str, Object obj) {
            i(bundle, str, ((Number) obj).longValue());
        }

        @Override // o.a25
        /* renamed from: g */
        public Long a(Bundle bundle, String str) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            Object obj = bundle.get(str);
            if (obj != null) {
                return (Long) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
        }

        @Override // o.a25
        /* renamed from: h */
        public Long e(String str) {
            String str2;
            long parseLong;
            cr3.f(str, "value");
            if (wq7.w(str, "L", false, 2, null)) {
                str2 = str.substring(0, str.length() - 1);
                cr3.e(str2, "this as java.lang.String…ing(startIndex, endIndex)");
            } else {
                str2 = str;
            }
            if (wq7.M(str, "0x", false, 2, null)) {
                String substring = str2.substring(2);
                cr3.e(substring, "this as java.lang.String).substring(startIndex)");
                parseLong = Long.parseLong(substring, el0.a(16));
            } else {
                parseLong = Long.parseLong(str2);
            }
            return Long.valueOf(parseLong);
        }

        public void i(Bundle bundle, String str, long j) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            bundle.putLong(str, j);
        }
    }

    /* loaded from: classes.dex */
    public static final class i extends a25 {
        public i() {
            super(false);
        }

        @Override // o.a25
        public String b() {
            return "reference";
        }

        @Override // o.a25
        public /* bridge */ /* synthetic */ void f(Bundle bundle, String str, Object obj) {
            i(bundle, str, ((Number) obj).intValue());
        }

        @Override // o.a25
        /* renamed from: g */
        public Integer a(Bundle bundle, String str) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            Object obj = bundle.get(str);
            if (obj != null) {
                return (Integer) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }

        @Override // o.a25
        /* renamed from: h */
        public Integer e(String str) {
            int parseInt;
            cr3.f(str, "value");
            if (wq7.M(str, "0x", false, 2, null)) {
                String substring = str.substring(2);
                cr3.e(substring, "this as java.lang.String).substring(startIndex)");
                parseInt = Integer.parseInt(substring, el0.a(16));
            } else {
                parseInt = Integer.parseInt(str);
            }
            return Integer.valueOf(parseInt);
        }

        public void i(Bundle bundle, String str, int i) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            bundle.putInt(str, i);
        }
    }

    /* loaded from: classes.dex */
    public static final class j extends a25 {
        public j() {
            super(true);
        }

        @Override // o.a25
        public String b() {
            return "string[]";
        }

        @Override // o.a25
        /* renamed from: g */
        public String[] a(Bundle bundle, String str) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            return (String[]) bundle.get(str);
        }

        @Override // o.a25
        /* renamed from: h */
        public String[] e(String str) {
            cr3.f(str, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // o.a25
        /* renamed from: i */
        public void f(Bundle bundle, String str, String[] strArr) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            bundle.putStringArray(str, strArr);
        }
    }

    /* loaded from: classes.dex */
    public static final class k extends a25 {
        public k() {
            super(true);
        }

        @Override // o.a25
        public String b() {
            return "string";
        }

        @Override // o.a25
        /* renamed from: g */
        public String a(Bundle bundle, String str) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            return (String) bundle.get(str);
        }

        @Override // o.a25
        /* renamed from: h */
        public String e(String str) {
            cr3.f(str, "value");
            return str;
        }

        @Override // o.a25
        /* renamed from: i */
        public void f(Bundle bundle, String str, String str2) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            bundle.putString(str, str2);
        }
    }

    /* loaded from: classes.dex */
    public static final class l {
        public l() {
        }

        public a25 a(String str, String str2) {
            String str3;
            a25 a25Var = a25.d;
            if (cr3.a(a25Var.b(), str)) {
                return a25Var;
            }
            a25 a25Var2 = a25.f;
            if (cr3.a(a25Var2.b(), str)) {
                return a25Var2;
            }
            a25 a25Var3 = a25.g;
            if (cr3.a(a25Var3.b(), str)) {
                return a25Var3;
            }
            a25 a25Var4 = a25.h;
            if (cr3.a(a25Var4.b(), str)) {
                return a25Var4;
            }
            a25 a25Var5 = a25.k;
            if (cr3.a(a25Var5.b(), str)) {
                return a25Var5;
            }
            a25 a25Var6 = a25.l;
            if (cr3.a(a25Var6.b(), str)) {
                return a25Var6;
            }
            a25 a25Var7 = a25.m;
            if (cr3.a(a25Var7.b(), str)) {
                return a25Var7;
            }
            a25 a25Var8 = a25.n;
            if (cr3.a(a25Var8.b(), str)) {
                return a25Var8;
            }
            a25 a25Var9 = a25.i;
            if (cr3.a(a25Var9.b(), str)) {
                return a25Var9;
            }
            a25 a25Var10 = a25.j;
            if (cr3.a(a25Var10.b(), str)) {
                return a25Var10;
            }
            a25 a25Var11 = a25.e;
            if (cr3.a(a25Var11.b(), str)) {
                return a25Var11;
            }
            if (str != null && str.length() != 0) {
                try {
                    if (wq7.M(str, ".", false, 2, null) && str2 != null) {
                        str3 = cr3.o(str2, str);
                    } else {
                        str3 = str;
                    }
                    if (wq7.w(str, "[]", false, 2, null)) {
                        str3 = str3.substring(0, str3.length() - 2);
                        cr3.e(str3, "this as java.lang.String…ing(startIndex, endIndex)");
                        Class<?> cls = Class.forName(str3);
                        if (Parcelable.class.isAssignableFrom(cls)) {
                            return new n(cls);
                        }
                        if (Serializable.class.isAssignableFrom(cls)) {
                            return new p(cls);
                        }
                    } else {
                        Class<?> cls2 = Class.forName(str3);
                        if (Parcelable.class.isAssignableFrom(cls2)) {
                            return new o(cls2);
                        }
                        if (Enum.class.isAssignableFrom(cls2)) {
                            return new m(cls2);
                        }
                        if (Serializable.class.isAssignableFrom(cls2)) {
                            return new q(cls2);
                        }
                    }
                    throw new IllegalArgumentException(cr3.o(str3, " is not Serializable or Parcelable."));
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException(e);
                }
            }
            return a25Var7;
        }

        public final a25 b(String str) {
            cr3.f(str, "value");
            try {
                try {
                    try {
                        try {
                            a25 a25Var = a25.d;
                            a25Var.e(str);
                            return a25Var;
                        } catch (IllegalArgumentException unused) {
                            a25 a25Var2 = a25.i;
                            a25Var2.e(str);
                            return a25Var2;
                        }
                    } catch (IllegalArgumentException unused2) {
                        a25 a25Var3 = a25.g;
                        a25Var3.e(str);
                        return a25Var3;
                    }
                } catch (IllegalArgumentException unused3) {
                    return a25.m;
                }
            } catch (IllegalArgumentException unused4) {
                a25 a25Var4 = a25.k;
                a25Var4.e(str);
                return a25Var4;
            }
        }

        public final a25 c(Object obj) {
            a25 qVar;
            if (obj instanceof Integer) {
                return a25.d;
            }
            if (obj instanceof int[]) {
                return a25.f;
            }
            if (obj instanceof Long) {
                return a25.g;
            }
            if (obj instanceof long[]) {
                return a25.h;
            }
            if (obj instanceof Float) {
                return a25.i;
            }
            if (obj instanceof float[]) {
                return a25.j;
            }
            if (obj instanceof Boolean) {
                return a25.k;
            }
            if (obj instanceof boolean[]) {
                return a25.l;
            }
            if (!(obj instanceof String) && obj != null) {
                if ((obj instanceof Object[]) && (((Object[]) obj) instanceof String[])) {
                    return a25.n;
                }
                if (obj.getClass().isArray()) {
                    Class<?> componentType = obj.getClass().getComponentType();
                    cr3.c(componentType);
                    if (Parcelable.class.isAssignableFrom(componentType)) {
                        Class<?> componentType2 = obj.getClass().getComponentType();
                        if (componentType2 != null) {
                            qVar = new n(componentType2);
                            return qVar;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<android.os.Parcelable>");
                    }
                }
                if (obj.getClass().isArray()) {
                    Class<?> componentType3 = obj.getClass().getComponentType();
                    cr3.c(componentType3);
                    if (Serializable.class.isAssignableFrom(componentType3)) {
                        Class<?> componentType4 = obj.getClass().getComponentType();
                        if (componentType4 != null) {
                            qVar = new p(componentType4);
                            return qVar;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<java.io.Serializable>");
                    }
                }
                if (obj instanceof Parcelable) {
                    qVar = new o(obj.getClass());
                } else if (obj instanceof Enum) {
                    qVar = new m(obj.getClass());
                } else if (obj instanceof Serializable) {
                    qVar = new q(obj.getClass());
                } else {
                    throw new IllegalArgumentException("Object of type " + ((Object) obj.getClass().getName()) + " is not supported for navigation arguments.");
                }
                return qVar;
            }
            return a25.m;
        }

        public /* synthetic */ l(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public static final class m extends q {
        public final Class p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Class cls) {
            super(false, cls);
            cr3.f(cls, "type");
            if (cls.isEnum()) {
                this.p = cls;
                return;
            }
            throw new IllegalArgumentException((cls + " is not an Enum type.").toString());
        }

        @Override // o.a25.q, o.a25
        public String b() {
            String name = this.p.getName();
            cr3.e(name, "type.name");
            return name;
        }

        @Override // o.a25.q
        /* renamed from: j */
        public Enum h(String str) {
            Enum r3;
            cr3.f(str, "value");
            Object[] enumConstants = this.p.getEnumConstants();
            cr3.e(enumConstants, "type.enumConstants");
            int length = enumConstants.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    r3 = enumConstants[i];
                    i++;
                    if (wq7.x(((Enum) r3).name(), str, true)) {
                        break;
                    }
                } else {
                    r3 = null;
                    break;
                }
            }
            Enum r32 = r3;
            if (r32 != null) {
                return r32;
            }
            throw new IllegalArgumentException("Enum value " + str + " not found for type " + ((Object) this.p.getName()) + '.');
        }
    }

    /* loaded from: classes.dex */
    public static final class n extends a25 {

        /* renamed from: o  reason: collision with root package name */
        public final Class f521o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Class cls) {
            super(true);
            cr3.f(cls, "type");
            if (Parcelable.class.isAssignableFrom(cls)) {
                try {
                    this.f521o = Class.forName("[L" + ((Object) cls.getName()) + ';');
                    return;
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException(e);
                }
            }
            throw new IllegalArgumentException((cls + " does not implement Parcelable.").toString());
        }

        @Override // o.a25
        public String b() {
            String name = this.f521o.getName();
            cr3.e(name, "arrayType.name");
            return name;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && cr3.a(n.class, obj.getClass())) {
                return cr3.a(this.f521o, ((n) obj).f521o);
            }
            return false;
        }

        @Override // o.a25
        /* renamed from: g */
        public Parcelable[] a(Bundle bundle, String str) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            return (Parcelable[]) bundle.get(str);
        }

        @Override // o.a25
        /* renamed from: h */
        public Parcelable[] e(String str) {
            cr3.f(str, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        public int hashCode() {
            return this.f521o.hashCode();
        }

        @Override // o.a25
        /* renamed from: i */
        public void f(Bundle bundle, String str, Parcelable[] parcelableArr) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            this.f521o.cast(parcelableArr);
            bundle.putParcelableArray(str, parcelableArr);
        }
    }

    /* loaded from: classes.dex */
    public static final class o extends a25 {

        /* renamed from: o  reason: collision with root package name */
        public final Class f522o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Class cls) {
            super(true);
            cr3.f(cls, "type");
            if (!Parcelable.class.isAssignableFrom(cls) && !Serializable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException((cls + " does not implement Parcelable or Serializable.").toString());
            }
            this.f522o = cls;
        }

        @Override // o.a25
        public Object a(Bundle bundle, String str) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            return bundle.get(str);
        }

        @Override // o.a25
        public String b() {
            String name = this.f522o.getName();
            cr3.e(name, "type.name");
            return name;
        }

        @Override // o.a25
        public Object e(String str) {
            cr3.f(str, "value");
            throw new UnsupportedOperationException("Parcelables don't support default values.");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && cr3.a(o.class, obj.getClass())) {
                return cr3.a(this.f522o, ((o) obj).f522o);
            }
            return false;
        }

        @Override // o.a25
        public void f(Bundle bundle, String str, Object obj) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            this.f522o.cast(obj);
            if (obj != null && !(obj instanceof Parcelable)) {
                if (obj instanceof Serializable) {
                    bundle.putSerializable(str, (Serializable) obj);
                    return;
                }
                return;
            }
            bundle.putParcelable(str, (Parcelable) obj);
        }

        public int hashCode() {
            return this.f522o.hashCode();
        }
    }

    /* loaded from: classes.dex */
    public static final class p extends a25 {

        /* renamed from: o  reason: collision with root package name */
        public final Class f523o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Class cls) {
            super(true);
            cr3.f(cls, "type");
            if (Serializable.class.isAssignableFrom(cls)) {
                try {
                    this.f523o = Class.forName("[L" + ((Object) cls.getName()) + ';');
                    return;
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException(e);
                }
            }
            throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
        }

        @Override // o.a25
        public String b() {
            String name = this.f523o.getName();
            cr3.e(name, "arrayType.name");
            return name;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && cr3.a(p.class, obj.getClass())) {
                return cr3.a(this.f523o, ((p) obj).f523o);
            }
            return false;
        }

        @Override // o.a25
        /* renamed from: g */
        public Serializable[] a(Bundle bundle, String str) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            return (Serializable[]) bundle.get(str);
        }

        @Override // o.a25
        /* renamed from: h */
        public Serializable[] e(String str) {
            cr3.f(str, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        public int hashCode() {
            return this.f523o.hashCode();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // o.a25
        /* renamed from: i */
        public void f(Bundle bundle, String str, Serializable[] serializableArr) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            this.f523o.cast(serializableArr);
            bundle.putSerializable(str, serializableArr);
        }
    }

    public a25(boolean z) {
        this.a = z;
    }

    public abstract Object a(Bundle bundle, String str);

    public abstract String b();

    public boolean c() {
        return this.a;
    }

    public final Object d(Bundle bundle, String str, String str2) {
        cr3.f(bundle, "bundle");
        cr3.f(str, "key");
        cr3.f(str2, "value");
        Object e2 = e(str2);
        f(bundle, str, e2);
        return e2;
    }

    public abstract Object e(String str);

    public abstract void f(Bundle bundle, String str, Object obj);

    public String toString() {
        return b();
    }

    /* loaded from: classes.dex */
    public static class q extends a25 {

        /* renamed from: o  reason: collision with root package name */
        public final Class f524o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(Class cls) {
            super(true);
            cr3.f(cls, "type");
            if (Serializable.class.isAssignableFrom(cls)) {
                if (true ^ cls.isEnum()) {
                    this.f524o = cls;
                    return;
                }
                throw new IllegalArgumentException((cls + " is an Enum. You should use EnumType instead.").toString());
            }
            throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
        }

        @Override // o.a25
        public String b() {
            String name = this.f524o.getName();
            cr3.e(name, "type.name");
            return name;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof q)) {
                return false;
            }
            return cr3.a(this.f524o, ((q) obj).f524o);
        }

        @Override // o.a25
        /* renamed from: g */
        public Serializable a(Bundle bundle, String str) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            return (Serializable) bundle.get(str);
        }

        @Override // o.a25
        /* renamed from: h */
        public Serializable e(String str) {
            cr3.f(str, "value");
            throw new UnsupportedOperationException("Serializables don't support default values.");
        }

        public int hashCode() {
            return this.f524o.hashCode();
        }

        @Override // o.a25
        /* renamed from: i */
        public void f(Bundle bundle, String str, Serializable serializable) {
            cr3.f(bundle, "bundle");
            cr3.f(str, "key");
            cr3.f(serializable, "value");
            this.f524o.cast(serializable);
            bundle.putSerializable(str, serializable);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(boolean z, Class cls) {
            super(z);
            cr3.f(cls, "type");
            if (Serializable.class.isAssignableFrom(cls)) {
                this.f524o = cls;
                return;
            }
            throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
        }
    }
}
