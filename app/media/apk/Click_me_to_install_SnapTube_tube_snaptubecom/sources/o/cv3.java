package o;

import kotlin.KotlinNothingValueException;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
/* loaded from: classes5.dex */
public abstract class cv3 {
    public static final kotlinx.serialization.json.c a(Boolean bool) {
        if (bool == null) {
            return JsonNull.c;
        }
        return new jv3(bool, false);
    }

    public static final kotlinx.serialization.json.c b(Number number) {
        if (number == null) {
            return JsonNull.c;
        }
        return new jv3(number, false);
    }

    public static final kotlinx.serialization.json.c c(String str) {
        if (str == null) {
            return JsonNull.c;
        }
        return new jv3(str, true);
    }

    public static final Void d(kotlinx.serialization.json.b bVar, String str) {
        throw new IllegalArgumentException("Element " + ve6.b(bVar.getClass()) + " is not a " + str);
    }

    public static final Boolean e(kotlinx.serialization.json.c cVar) {
        cr3.f(cVar, "<this>");
        return iq7.d(cVar.a());
    }

    public static final String f(kotlinx.serialization.json.c cVar) {
        cr3.f(cVar, "<this>");
        if (cVar instanceof JsonNull) {
            return null;
        }
        return cVar.a();
    }

    public static final double g(kotlinx.serialization.json.c cVar) {
        cr3.f(cVar, "<this>");
        return Double.parseDouble(cVar.a());
    }

    public static final Double h(kotlinx.serialization.json.c cVar) {
        cr3.f(cVar, "<this>");
        return uq7.j(cVar.a());
    }

    public static final float i(kotlinx.serialization.json.c cVar) {
        cr3.f(cVar, "<this>");
        return Float.parseFloat(cVar.a());
    }

    public static final int j(kotlinx.serialization.json.c cVar) {
        cr3.f(cVar, "<this>");
        return Integer.parseInt(cVar.a());
    }

    public static final JsonObject k(kotlinx.serialization.json.b bVar) {
        JsonObject jsonObject;
        cr3.f(bVar, "<this>");
        if (bVar instanceof JsonObject) {
            jsonObject = (JsonObject) bVar;
        } else {
            jsonObject = null;
        }
        if (jsonObject != null) {
            return jsonObject;
        }
        d(bVar, "JsonObject");
        throw new KotlinNothingValueException();
    }

    public static final kotlinx.serialization.json.c l(kotlinx.serialization.json.b bVar) {
        kotlinx.serialization.json.c cVar;
        cr3.f(bVar, "<this>");
        if (bVar instanceof kotlinx.serialization.json.c) {
            cVar = (kotlinx.serialization.json.c) bVar;
        } else {
            cVar = null;
        }
        if (cVar != null) {
            return cVar;
        }
        d(bVar, "JsonPrimitive");
        throw new KotlinNothingValueException();
    }

    public static final long m(kotlinx.serialization.json.c cVar) {
        cr3.f(cVar, "<this>");
        return Long.parseLong(cVar.a());
    }

    public static final Long n(kotlinx.serialization.json.c cVar) {
        cr3.f(cVar, "<this>");
        return vq7.o(cVar.a());
    }
}
