package kotlinx.serialization.json.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.d;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.JsonNames;
import o.cr3;
import o.j37;
import o.nu3;
import o.r71;
import o.uk1;
import o.yv3;
/* loaded from: classes5.dex */
public abstract class JsonNamesMapKt {
    public static final uk1.a a = new uk1.a();

    public static final Map a(j37 j37Var) {
        String[] names;
        cr3.f(j37Var, "<this>");
        int e = j37Var.e();
        Map map = null;
        for (int i = 0; i < e; i++) {
            List g = j37Var.g(i);
            ArrayList arrayList = new ArrayList();
            for (Object obj : g) {
                if (obj instanceof JsonNames) {
                    arrayList.add(obj);
                }
            }
            JsonNames jsonNames = (JsonNames) CollectionsKt___CollectionsKt.x0(arrayList);
            if (jsonNames != null && (names = jsonNames.names()) != null) {
                for (String str : names) {
                    if (map == null) {
                        map = r71.a(j37Var.e());
                    }
                    cr3.c(map);
                    b(map, j37Var, str, i);
                }
            }
        }
        if (map == null) {
            return d.g();
        }
        return map;
    }

    public static final void b(Map map, j37 j37Var, String str, int i) {
        if (!map.containsKey(str)) {
            map.put(str, Integer.valueOf(i));
            return;
        }
        throw new JsonException("The suggested name '" + str + "' for property " + j37Var.f(i) + " is already one of the names for property " + j37Var.f(((Number) d.h(map, str)).intValue()) + " in " + j37Var);
    }

    public static final uk1.a c() {
        return a;
    }

    public static final int d(j37 j37Var, nu3 nu3Var, String str) {
        cr3.f(j37Var, "<this>");
        cr3.f(nu3Var, "json");
        cr3.f(str, "name");
        int c = j37Var.c(str);
        if (c != -3) {
            return c;
        }
        if (!nu3Var.e().j()) {
            return c;
        }
        Integer num = (Integer) ((Map) yv3.a(nu3Var).b(j37Var, a, new JsonNamesMapKt$getJsonNameIndex$alternativeNamesMap$1(j37Var))).get(str);
        if (num == null) {
            return -3;
        }
        return num.intValue();
    }

    public static final int e(j37 j37Var, nu3 nu3Var, String str, String str2) {
        cr3.f(j37Var, "<this>");
        cr3.f(nu3Var, "json");
        cr3.f(str, "name");
        cr3.f(str2, "suffix");
        int d = d(j37Var, nu3Var, str);
        if (d != -3) {
            return d;
        }
        throw new SerializationException(j37Var.i() + " does not contain element with name '" + str + '\'' + str2);
    }

    public static /* synthetic */ int f(j37 j37Var, nu3 nu3Var, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "";
        }
        return e(j37Var, nu3Var, str, str2);
    }
}
