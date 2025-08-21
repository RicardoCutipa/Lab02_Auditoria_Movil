package o;

import kotlin.NoWhenBranchMatchedException;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.internal.JsonTreeDecoder;
/* loaded from: classes5.dex */
public abstract class k98 {
    public static final Object a(nu3 nu3Var, kotlinx.serialization.json.b bVar, vk1 vk1Var) {
        boolean a;
        le1 tv3Var;
        cr3.f(nu3Var, "<this>");
        cr3.f(bVar, "element");
        cr3.f(vk1Var, "deserializer");
        if (bVar instanceof JsonObject) {
            tv3Var = new JsonTreeDecoder(nu3Var, (JsonObject) bVar, null, null, 12, null);
        } else if (bVar instanceof kotlinx.serialization.json.a) {
            tv3Var = new hw3(nu3Var, (kotlinx.serialization.json.a) bVar);
        } else {
            if (bVar instanceof jv3) {
                a = true;
            } else {
                a = cr3.a(bVar, JsonNull.c);
            }
            if (a) {
                tv3Var = new tv3(nu3Var, (kotlinx.serialization.json.c) bVar);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        return tv3Var.C(vk1Var);
    }

    public static final Object b(nu3 nu3Var, String str, JsonObject jsonObject, vk1 vk1Var) {
        cr3.f(nu3Var, "<this>");
        cr3.f(str, "discriminator");
        cr3.f(jsonObject, "element");
        cr3.f(vk1Var, "deserializer");
        return new JsonTreeDecoder(nu3Var, jsonObject, str, vk1Var.getDescriptor()).C(vk1Var);
    }
}
