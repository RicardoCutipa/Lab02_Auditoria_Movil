package com.snaptube.premium.search;

import com.snaptube.premium.app.d;
import com.snaptube.premium.configs.Config;
import com.wandoujia.base.config.GlobalConfig;
import o.cr3;
import o.fb1;
import o.i14;
import o.l66;
import o.tu2;
import o.vu2;
/* loaded from: classes4.dex */
public final class SearchPresetWordHelper {
    public static vu2 b;
    public static final SearchPresetWordHelper a = new SearchPresetWordHelper();
    public static final i14 c = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.search.SearchPresetWordHelper$mProtoBufDataSource$2
        @Override // o.tu2
        public final l66 invoke() {
            return ((d) fb1.c(GlobalConfig.getAppContext())).m();
        }
    });

    public final l66 d() {
        Object value = c.getValue();
        cr3.e(value, "<get-mProtoBufDataSource>(...)");
        return (l66) value;
    }

    public final String e() {
        if (GlobalConfig.isHotSearchPresetWordEnable()) {
            return Config.o1();
        }
        return null;
    }

    public final String f() {
        if (GlobalConfig.isHotSearchPresetWordEnable()) {
            return Config.p1();
        }
        return null;
    }

    public final void g() {
        Config.m6("");
        Config.n6("");
        vu2 vu2Var = b;
        if (vu2Var != null) {
            vu2Var.invoke("");
        }
        b = null;
    }

    public final void h(String str, String str2) {
        if (str != null && str.length() != 0) {
            Config.m6(str);
            Config.n6(str2);
            vu2 vu2Var = b;
            if (vu2Var != null) {
                vu2Var.invoke(str);
            }
            b = null;
        }
    }
}
