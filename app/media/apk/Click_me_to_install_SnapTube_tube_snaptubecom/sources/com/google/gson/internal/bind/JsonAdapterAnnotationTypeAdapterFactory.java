package com.google.gson.internal.bind;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.reflect.TypeToken;
import o.b03;
import o.j31;
import o.ja8;
import o.ka8;
import o.zu3;
/* loaded from: classes2.dex */
public final class JsonAdapterAnnotationTypeAdapterFactory implements ka8 {
    public final j31 a;

    public JsonAdapterAnnotationTypeAdapterFactory(j31 j31Var) {
        this.a = j31Var;
    }

    @Override // o.ka8
    public ja8 a(b03 b03Var, TypeToken typeToken) {
        JsonAdapter jsonAdapter = (JsonAdapter) typeToken.getRawType().getAnnotation(JsonAdapter.class);
        if (jsonAdapter == null) {
            return null;
        }
        return b(this.a, b03Var, typeToken, jsonAdapter);
    }

    public ja8 b(j31 j31Var, b03 b03Var, TypeToken typeToken, JsonAdapter jsonAdapter) {
        zu3 zu3Var;
        ja8 treeTypeAdapter;
        Object a = j31Var.b(TypeToken.get((Class) jsonAdapter.value())).a();
        boolean nullSafe = jsonAdapter.nullSafe();
        if (a instanceof ja8) {
            treeTypeAdapter = (ja8) a;
        } else if (a instanceof ka8) {
            treeTypeAdapter = ((ka8) a).a(b03Var, typeToken);
        } else if (a instanceof zu3) {
            if (a instanceof zu3) {
                zu3Var = (zu3) a;
            } else {
                zu3Var = null;
            }
            treeTypeAdapter = new TreeTypeAdapter(null, zu3Var, b03Var, typeToken, null, nullSafe);
            nullSafe = false;
        } else {
            throw new IllegalArgumentException("Invalid attempt to bind an instance of " + a.getClass().getName() + " as a @JsonAdapter for " + typeToken.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
        }
        if (treeTypeAdapter != null && nullSafe) {
            return treeTypeAdapter.a();
        }
        return treeTypeAdapter;
    }
}
