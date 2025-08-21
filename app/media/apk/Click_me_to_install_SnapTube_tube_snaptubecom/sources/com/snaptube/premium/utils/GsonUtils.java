package com.snaptube.premium.utils;

import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import o.av3;
import o.c03;
import o.yu3;
import o.zu3;
/* loaded from: classes4.dex */
public class GsonUtils {
    public static HashMap a(String str) {
        return (HashMap) new c03().c(new TypeToken<HashMap<String, Object>>() { // from class: com.snaptube.premium.utils.GsonUtils.2
        }.getType(), new zu3() { // from class: com.snaptube.premium.utils.GsonUtils.1
            @Override // o.zu3
            /* renamed from: a */
            public HashMap deserialize(av3 av3Var, Type type, yu3 yu3Var) {
                HashMap hashMap = new HashMap();
                for (Map.Entry entry : av3Var.g().u()) {
                    hashMap.put((String) entry.getKey(), entry.getValue());
                }
                return hashMap;
            }
        }).b().l(str, new TypeToken<HashMap<String, Object>>() { // from class: com.snaptube.premium.utils.GsonUtils.3
        }.getType());
    }
}
