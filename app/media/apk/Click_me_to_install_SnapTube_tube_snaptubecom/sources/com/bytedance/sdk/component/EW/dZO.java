package com.bytedance.sdk.component.EW;

import java.lang.reflect.Type;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class dZO {
    private ypP EW;

    private dZO(ypP ypp) {
        this.EW = ypp;
    }

    public static dZO EW(ypP ypp) {
        return new dZO(ypp);
    }

    public <T> T EW(String str, Type type) throws JSONException {
        EW(str);
        if (!type.equals(JSONObject.class) && (!(type instanceof Class) || !JSONObject.class.isAssignableFrom((Class) type))) {
            return (T) this.EW.EW(str, type);
        }
        return (T) new JSONObject(str);
    }

    public <T> String EW(T t) {
        String obj;
        if (t == null) {
            return "{}";
        }
        if (!(t instanceof JSONObject) && !(t instanceof JSONArray)) {
            obj = this.EW.EW(t);
        } else {
            obj = t.toString();
        }
        EW(obj);
        return obj;
    }

    private static void EW(String str) {
        if (str.startsWith("{") && str.endsWith("}")) {
            return;
        }
        seu.EW(new IllegalArgumentException("Param is not allowed to be List or JSONArray, rawString:\n ".concat(str)));
    }
}
