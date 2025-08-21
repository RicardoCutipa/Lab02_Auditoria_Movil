package o;

import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Result;
/* loaded from: classes4.dex */
public abstract class d03 {
    public static final b03 a;

    static {
        b03 b = new c03().d().b();
        cr3.e(b, "GsonBuilder().setLenient().create()");
        a = b;
    }

    public static final List a(Set set, Class cls) {
        Object m508constructorimpl;
        cr3.f(cls, "classOfT");
        if (set != null && !set.isEmpty() && !cls.isInterface() && !cls.isArray() && !cr3.a(cls, Void.class)) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                try {
                    Result.a aVar = Result.Companion;
                    m508constructorimpl = Result.m508constructorimpl(a.k(str, cls));
                } catch (Throwable th) {
                    Result.a aVar2 = Result.Companion;
                    m508constructorimpl = Result.m508constructorimpl(kotlin.c.a(th));
                }
                if (Result.m513isFailureimpl(m508constructorimpl)) {
                    m508constructorimpl = null;
                }
                if (m508constructorimpl != null) {
                    arrayList.add(m508constructorimpl);
                }
            }
            return arrayList;
        }
        return vu0.j();
    }

    public static final Object b(String str, Class cls) {
        return a.k(str, cls);
    }

    public static final Object c(String str, Type type) {
        return a.l(str, type);
    }

    public static final Object d(av3 av3Var, Class cls) {
        return a.n(av3Var, cls);
    }

    public static final Object e(av3 av3Var, Type type) {
        return a.o(av3Var, type);
    }

    public static final List f(String str, Class cls) {
        return (List) a.l(str, TypeToken.getParameterized(List.class, cls).getType());
    }

    public static final b03 g() {
        return a;
    }

    public static final String h(Object obj) {
        String x = a.x(obj);
        cr3.e(x, "gson.toJson(any)");
        return x;
    }

    public static final String i(Object obj, Type type) {
        cr3.f(type, "typeOfSrc");
        String y = a.y(obj, type);
        cr3.e(y, "gson.toJson(any, typeOfSrc)");
        return y;
    }

    public static final av3 j(Object obj) {
        av3 F = a.F(obj);
        cr3.e(F, "gson.toJsonTree(any)");
        return F;
    }
}
