package o;

import java.lang.annotation.Annotation;
import kotlin.KotlinNothingValueException;
import kotlinx.serialization.json.JsonClassDiscriminator;
import kotlinx.serialization.json.JsonObject;
import o.o37;
/* loaded from: classes5.dex */
public abstract class yz5 {
    public static final void b(o37 o37Var) {
        cr3.f(o37Var, "kind");
        if (!(o37Var instanceof o37.b)) {
            if (!(o37Var instanceof r36)) {
                if (!(o37Var instanceof xz5)) {
                    return;
                }
                throw new IllegalStateException("Actual serializer for polymorphic cannot be polymorphic itself".toString());
            }
            throw new IllegalStateException("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead".toString());
        }
        throw new IllegalStateException("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead".toString());
    }

    public static final String c(j37 j37Var, nu3 nu3Var) {
        cr3.f(j37Var, "<this>");
        cr3.f(nu3Var, "json");
        for (Annotation annotation : j37Var.getAnnotations()) {
            if (annotation instanceof JsonClassDiscriminator) {
                return ((JsonClassDiscriminator) annotation).discriminator();
            }
        }
        return nu3Var.e().c();
    }

    public static final Object d(wu3 wu3Var, vk1 vk1Var) {
        String str;
        kotlinx.serialization.json.c l;
        cr3.f(wu3Var, "<this>");
        cr3.f(vk1Var, "deserializer");
        if ((vk1Var instanceof f1) && !wu3Var.d().e().k()) {
            String c = c(vk1Var.getDescriptor(), wu3Var.d());
            kotlinx.serialization.json.b f = wu3Var.f();
            j37 descriptor = vk1Var.getDescriptor();
            if (f instanceof JsonObject) {
                JsonObject jsonObject = (JsonObject) f;
                kotlinx.serialization.json.b bVar = (kotlinx.serialization.json.b) jsonObject.get(c);
                if (bVar != null && (l = cv3.l(bVar)) != null) {
                    str = l.a();
                } else {
                    str = null;
                }
                vk1 c2 = ((f1) vk1Var).c(wu3Var, str);
                if (c2 != null) {
                    return k98.b(wu3Var.d(), c, jsonObject, c2);
                }
                e(str, jsonObject);
                throw new KotlinNothingValueException();
            }
            throw fv3.e(-1, "Expected " + ve6.b(JsonObject.class) + " as the serialized body of " + descriptor.i() + ", but had " + ve6.b(f.getClass()));
        }
        return vk1Var.deserialize(wu3Var);
    }

    public static final Void e(String str, JsonObject jsonObject) {
        String str2;
        cr3.f(jsonObject, "jsonTree");
        if (str == null) {
            str2 = "missing class discriminator ('null')";
        } else {
            str2 = "class discriminator '" + str + '\'';
        }
        throw fv3.f(-1, "Polymorphic serializer was not found for " + str2, jsonObject.toString());
    }

    public static final void f(t37 t37Var, t37 t37Var2, String str) {
    }
}
