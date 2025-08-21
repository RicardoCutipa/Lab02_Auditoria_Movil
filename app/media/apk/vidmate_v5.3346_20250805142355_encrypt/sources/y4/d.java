package y4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import x4.p;
import x4.q;
import x4.r;
import x4.s;
import x4.t;
import x4.u;
import x4.v;
import x4.w;
/* compiled from: ClassReference.kt */
/* loaded from: classes.dex */
public final class d implements c5.c<Object>, c {

    /* renamed from: b  reason: collision with root package name */
    public static final Map<Class<Object>, Integer> f4798b;

    /* renamed from: a  reason: collision with root package name */
    public final Class<?> f4799a;

    static {
        Map map;
        List asList = Arrays.asList(x4.a.class, x4.l.class, p.class, q.class, r.class, s.class, t.class, u.class, v.class, w.class, x4.b.class, x4.c.class, x4.d.class, x4.e.class, x4.f.class, x4.g.class, x4.h.class, x4.i.class, x4.j.class, x4.k.class, x4.m.class, x4.n.class, x4.o.class);
        f.e(asList, "asList(...)");
        ArrayList arrayList = new ArrayList(asList.size());
        int i6 = 0;
        for (Object obj : asList) {
            int i7 = i6 + 1;
            if (i6 >= 0) {
                arrayList.add(new q4.d((Class) obj, Integer.valueOf(i6)));
                i6 = i7;
            } else {
                throw new ArithmeticException("Index overflow has happened.");
            }
        }
        int size = arrayList.size();
        int i8 = Integer.MAX_VALUE;
        if (size != 0) {
            if (size != 1) {
                int size2 = arrayList.size();
                if (size2 >= 0) {
                    if (size2 < 3) {
                        size2++;
                    } else if (size2 < 1073741824) {
                        size2 = (int) ((size2 / 0.75f) + 1.0f);
                    } else {
                        size2 = Integer.MAX_VALUE;
                    }
                }
                map = new LinkedHashMap(size2);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    q4.d dVar = (q4.d) it.next();
                    map.put(dVar.f4122a, dVar.f4123b);
                }
            } else {
                map = r4.k.T((q4.d) arrayList.get(0));
            }
        } else {
            map = r4.h.f4316a;
        }
        f4798b = map;
        HashMap hashMap = new HashMap();
        hashMap.put("boolean", "kotlin.Boolean");
        hashMap.put("char", "kotlin.Char");
        hashMap.put("byte", "kotlin.Byte");
        hashMap.put("short", "kotlin.Short");
        hashMap.put("int", "kotlin.Int");
        hashMap.put("float", "kotlin.Float");
        hashMap.put("long", "kotlin.Long");
        hashMap.put("double", "kotlin.Double");
        HashMap hashMap2 = new HashMap();
        hashMap2.put("java.lang.Boolean", "kotlin.Boolean");
        hashMap2.put("java.lang.Character", "kotlin.Char");
        hashMap2.put("java.lang.Byte", "kotlin.Byte");
        hashMap2.put("java.lang.Short", "kotlin.Short");
        hashMap2.put("java.lang.Integer", "kotlin.Int");
        hashMap2.put("java.lang.Float", "kotlin.Float");
        hashMap2.put("java.lang.Long", "kotlin.Long");
        hashMap2.put("java.lang.Double", "kotlin.Double");
        HashMap hashMap3 = new HashMap();
        hashMap3.put("java.lang.Object", "kotlin.Any");
        hashMap3.put("java.lang.String", "kotlin.String");
        hashMap3.put("java.lang.CharSequence", "kotlin.CharSequence");
        hashMap3.put("java.lang.Throwable", "kotlin.Throwable");
        hashMap3.put("java.lang.Cloneable", "kotlin.Cloneable");
        hashMap3.put("java.lang.Number", "kotlin.Number");
        hashMap3.put("java.lang.Comparable", "kotlin.Comparable");
        hashMap3.put("java.lang.Enum", "kotlin.Enum");
        hashMap3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        hashMap3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        hashMap3.put("java.util.Iterator", "kotlin.collections.Iterator");
        hashMap3.put("java.util.Collection", "kotlin.collections.Collection");
        hashMap3.put("java.util.List", "kotlin.collections.List");
        hashMap3.put("java.util.Set", "kotlin.collections.Set");
        hashMap3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        hashMap3.put("java.util.Map", "kotlin.collections.Map");
        hashMap3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        hashMap3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        hashMap3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        hashMap3.putAll(hashMap);
        hashMap3.putAll(hashMap2);
        Collection<String> values = hashMap.values();
        f.e(values, "<get-values>(...)");
        for (String str : values) {
            StringBuilder sb = new StringBuilder();
            sb.append("kotlin.jvm.internal.");
            f.c(str);
            sb.append(e5.i.G(str));
            sb.append("CompanionObject");
            String sb2 = sb.toString();
            hashMap3.put(sb2, str + ".Companion");
        }
        for (Map.Entry<Class<Object>, Integer> entry : f4798b.entrySet()) {
            int intValue = entry.getValue().intValue();
            String name = entry.getKey().getName();
            hashMap3.put(name, "kotlin.Function" + intValue);
        }
        int size3 = hashMap3.size();
        if (size3 < 0) {
            i8 = size3;
        } else if (size3 < 3) {
            i8 = size3 + 1;
        } else if (size3 < 1073741824) {
            i8 = (int) ((size3 / 0.75f) + 1.0f);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(i8);
        for (Map.Entry entry2 : hashMap3.entrySet()) {
            linkedHashMap.put(entry2.getKey(), e5.i.G((String) entry2.getValue()));
        }
    }

    public d(Class<?> cls) {
        f.f(cls, "jClass");
        this.f4799a = cls;
    }

    @Override // y4.c
    public final Class<?> a() {
        return this.f4799a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof d) && f.a(u1.a.r(this), u1.a.r((c5.c) obj))) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return u1.a.r(this).hashCode();
    }

    public final String toString() {
        return this.f4799a.toString() + " (Kotlin reflection is not available)";
    }
}
