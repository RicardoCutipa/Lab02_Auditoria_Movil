package o;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Triple;
import kotlinx.serialization.SerializersCacheKt;
/* loaded from: classes5.dex */
public abstract /* synthetic */ class d47 {
    public static final ux3 a(ex3 ex3Var, List list, List list2) {
        boolean a;
        boolean a2;
        boolean a3;
        boolean a4;
        boolean a5;
        boolean a6;
        boolean a7;
        if (cr3.a(ex3Var, ve6.b(Collection.class))) {
            a = true;
        } else {
            a = cr3.a(ex3Var, ve6.b(List.class));
        }
        if (a) {
            a2 = true;
        } else {
            a2 = cr3.a(ex3Var, ve6.b(List.class));
        }
        if (a2) {
            a3 = true;
        } else {
            a3 = cr3.a(ex3Var, ve6.b(ArrayList.class));
        }
        if (a3) {
            return new lt((ux3) list2.get(0));
        }
        if (cr3.a(ex3Var, ve6.b(HashSet.class))) {
            return new s13((ux3) list2.get(0));
        }
        if (cr3.a(ex3Var, ve6.b(Set.class))) {
            a4 = true;
        } else {
            a4 = cr3.a(ex3Var, ve6.b(Set.class));
        }
        if (a4) {
            a5 = true;
        } else {
            a5 = cr3.a(ex3Var, ve6.b(LinkedHashSet.class));
        }
        if (a5) {
            return new j34((ux3) list2.get(0));
        }
        if (cr3.a(ex3Var, ve6.b(HashMap.class))) {
            return new q13((ux3) list2.get(0), (ux3) list2.get(1));
        }
        if (cr3.a(ex3Var, ve6.b(Map.class))) {
            a6 = true;
        } else {
            a6 = cr3.a(ex3Var, ve6.b(Map.class));
        }
        if (a6) {
            a7 = true;
        } else {
            a7 = cr3.a(ex3Var, ve6.b(LinkedHashMap.class));
        }
        if (a7) {
            return new h34((ux3) list2.get(0), (ux3) list2.get(1));
        }
        if (cr3.a(ex3Var, ve6.b(Map.Entry.class))) {
            return ae0.j((ux3) list2.get(0), (ux3) list2.get(1));
        }
        if (cr3.a(ex3Var, ve6.b(Pair.class))) {
            return ae0.l((ux3) list2.get(0), (ux3) list2.get(1));
        }
        if (cr3.a(ex3Var, ve6.b(Triple.class))) {
            return ae0.o((ux3) list2.get(0), (ux3) list2.get(1), (ux3) list2.get(2));
        }
        if (hr5.l(ex3Var)) {
            fx3 b = ((vx3) list.get(0)).b();
            cr3.d(b, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            return ae0.a((ex3) b, (ux3) list2.get(0));
        }
        return null;
    }

    public static final ux3 b(ex3 ex3Var, List list) {
        Object[] array = list.toArray(new ux3[0]);
        cr3.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        ux3[] ux3VarArr = (ux3[]) array;
        return hr5.d(ex3Var, (ux3[]) Arrays.copyOf(ux3VarArr, ux3VarArr.length));
    }

    public static final ux3 c(ux3 ux3Var, boolean z) {
        if (z) {
            return ae0.t(ux3Var);
        }
        cr3.d(ux3Var, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.SerializersKt__SerializersKt.nullable?>");
        return ux3Var;
    }

    public static final ux3 d(ex3 ex3Var, List list, List list2) {
        cr3.f(ex3Var, "<this>");
        cr3.f(list, "types");
        cr3.f(list2, "serializers");
        ux3 a = a(ex3Var, list, list2);
        if (a == null) {
            return b(ex3Var, list2);
        }
        return a;
    }

    public static final ux3 e(e47 e47Var, vx3 vx3Var) {
        cr3.f(e47Var, "<this>");
        cr3.f(vx3Var, "type");
        ux3 f = f(e47Var, vx3Var, true);
        if (f != null) {
            return f;
        }
        hr5.m(kr5.c(vx3Var));
        throw new KotlinNothingValueException();
    }

    public static final ux3 f(e47 e47Var, vx3 vx3Var, boolean z) {
        ux3 ux3Var;
        ux3 ux3Var2;
        ex3 c = kr5.c(vx3Var);
        boolean a = vx3Var.a();
        List<wx3> e = vx3Var.e();
        ArrayList arrayList = new ArrayList(wu0.t(e, 10));
        for (wx3 wx3Var : e) {
            vx3 a2 = wx3Var.a();
            if (a2 != null) {
                arrayList.add(a2);
            } else {
                throw new IllegalArgumentException(("Star projections in type arguments are not allowed, but had " + vx3Var).toString());
            }
        }
        if (arrayList.isEmpty()) {
            ux3Var = SerializersCacheKt.a(c, a);
        } else {
            Object b = SerializersCacheKt.b(c, arrayList, a);
            if (z) {
                if (Result.m513isFailureimpl(b)) {
                    b = null;
                }
                ux3Var = (ux3) b;
            } else if (Result.m511exceptionOrNullimpl(b) != null) {
                return null;
            } else {
                ux3Var = (ux3) b;
            }
        }
        if (ux3Var != null) {
            return ux3Var;
        }
        if (arrayList.isEmpty()) {
            ux3Var2 = e47.c(e47Var, c, null, 2, null);
        } else {
            List g = b47.g(e47Var, arrayList, z);
            if (g == null) {
                return null;
            }
            ux3 a3 = b47.a(c, arrayList, g);
            if (a3 == null) {
                ux3Var2 = e47Var.b(c, g);
            } else {
                ux3Var2 = a3;
            }
        }
        if (ux3Var2 == null) {
            return null;
        }
        return c(ux3Var2, a);
    }

    public static final ux3 g(ex3 ex3Var) {
        cr3.f(ex3Var, "<this>");
        ux3 b = hr5.b(ex3Var);
        if (b == null) {
            return v36.b(ex3Var);
        }
        return b;
    }

    public static final ux3 h(e47 e47Var, vx3 vx3Var) {
        cr3.f(e47Var, "<this>");
        cr3.f(vx3Var, "type");
        return f(e47Var, vx3Var, false);
    }

    public static final List i(e47 e47Var, List list, boolean z) {
        ArrayList arrayList;
        cr3.f(e47Var, "<this>");
        cr3.f(list, "typeArguments");
        if (z) {
            arrayList = new ArrayList(wu0.t(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(b47.c(e47Var, (vx3) it2.next()));
            }
        } else {
            arrayList = new ArrayList(wu0.t(list, 10));
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                ux3 f = b47.f(e47Var, (vx3) it3.next());
                if (f == null) {
                    return null;
                }
                arrayList.add(f);
            }
        }
        return arrayList;
    }
}
