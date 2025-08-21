package com.snaptube.dataadapter.utils;

import com.google.gson.JsonParseException;
import o.av3;
import o.nv3;
import o.ou3;
/* loaded from: classes3.dex */
public class Preconditions {
    public static ou3 checkArray(av3 av3Var, String str) {
        boolean z;
        if (av3Var != null && av3Var.l()) {
            z = true;
        } else {
            z = false;
        }
        checkJson(z, str);
        return av3Var.f();
    }

    public static void checkJson(boolean z, String str) throws JsonParseException {
        if (z) {
            return;
        }
        throw new JsonParseException(str);
    }

    public static void checkNonNullJson(Object obj, String str) throws JsonParseException {
        if (obj != null) {
            return;
        }
        throw new JsonParseException(str);
    }

    public static nv3 checkObject(av3 av3Var, String str) {
        boolean z;
        if (av3Var != null && av3Var.n()) {
            z = true;
        } else {
            z = false;
        }
        checkJson(z, str);
        return av3Var.g();
    }
}
