package com.snaptube.ad.frequency.core.placement;

import android.os.Bundle;
import java.util.HashMap;
import o.cr3;
import o.oh6;
import o.vl5;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
/* loaded from: classes3.dex */
public final class UserPropertyCondition implements oh6 {
    public static final UserPropertyCondition a = new UserPropertyCondition();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("new_not_guide_user", new vu2() { // from class: com.snaptube.ad.frequency.core.placement.UserPropertyCondition$hashMap$1$1
            @Override // o.vu2
            @NotNull
            public final Boolean invoke(@NotNull Bundle bundle) {
                cr3.f(bundle, "bundle");
                return Boolean.valueOf(vl5.h(bundle));
            }
        });
        hashMap.put("old_not_guide_user", new vu2() { // from class: com.snaptube.ad.frequency.core.placement.UserPropertyCondition$hashMap$1$2
            @Override // o.vu2
            @NotNull
            public final Boolean invoke(@NotNull Bundle bundle) {
                cr3.f(bundle, "bundle");
                return Boolean.valueOf(vl5.i(bundle));
            }
        });
        hashMap.put("new_guide_user", new vu2() { // from class: com.snaptube.ad.frequency.core.placement.UserPropertyCondition$hashMap$1$3
            @Override // o.vu2
            @NotNull
            public final Boolean invoke(@NotNull Bundle bundle) {
                cr3.f(bundle, "bundle");
                return Boolean.valueOf(vl5.k(bundle));
            }
        });
        hashMap.put("old_guide_user", new vu2() { // from class: com.snaptube.ad.frequency.core.placement.UserPropertyCondition$hashMap$1$4
            @Override // o.vu2
            @NotNull
            public final Boolean invoke(@NotNull Bundle bundle) {
                cr3.f(bundle, "bundle");
                return Boolean.valueOf(vl5.l(bundle));
            }
        });
        b = hashMap;
    }

    @Override // o.oh6
    public boolean a(JSONArray jSONArray, Bundle bundle) {
        cr3.f(jSONArray, "condition");
        cr3.f(bundle, "bundle");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            vu2 vu2Var = (vu2) b.get(jSONArray.optString(i));
            if (vu2Var != null && ((Boolean) vu2Var.invoke(bundle)).booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
