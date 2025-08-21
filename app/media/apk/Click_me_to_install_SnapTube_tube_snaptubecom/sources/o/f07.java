package o;

import android.content.Context;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.em.common.protomodel.Tab;
import com.wandoujia.em.common.protomodel.TabResponse;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.ArraysKt___ArraysKt;
import o.q66;
/* loaded from: classes4.dex */
public final class f07 {
    public static final f07 a = new f07();
    public static final String[] b = {"BR", "ID", "JO"};
    public static final String[] c = {"BD", "PK"};
    public static final String d = "IN";

    public final TabResponse a(Context context, String str, TabResponse tabResponse) {
        if (tabResponse == null) {
            return null;
        }
        return h(context, tabResponse, og8.i(str, "q"), og8.i(str, IntentUtil.POS));
    }

    public final TabResponse b(Context context, String str) {
        if (context == null || str == null) {
            return null;
        }
        try {
            InputStream open = context.getResources().getAssets().open(d(context));
            cr3.e(open, "try {\n      context.reso…)\n      return null\n    }");
            return a(context, str, TabResponse.ADAPTER.decode(open));
        } catch (Throwable th) {
            ProductionEnv.errorLog("TabsReceivedException", th);
            return null;
        }
    }

    public final String c() {
        String a2 = rz3.a();
        return "search_tab_response_cache_" + a2;
    }

    public final String d(Context context) {
        String c2 = i56.c(context);
        String T = Config.T();
        ProductionEnv.d("getLocalAssetName-region=" + c2 + ", channel=" + T);
        if (T != null) {
            int hashCode = T.hashCode();
            if (hashCode != -1495242705) {
                if (hashCode != -644071130) {
                    if (hashCode == 1198704574 && T.equals("tube_ssstik")) {
                        return "ssstik_tab_response_search";
                    }
                } else if (T.equals("tube_fbvideodown")) {
                    return "fbvideodown_tab_response_search";
                }
            } else if (T.equals("tube_sssgram")) {
                return "sssgram_tab_response_search";
            }
        }
        if (cr3.a(d, c2)) {
            return "in_tab_response_search";
        }
        if (ArraysKt___ArraysKt.s(b, c2)) {
            return "group1_tab_response_search";
        }
        if (!ArraysKt___ArraysKt.s(c, c2)) {
            return "ssstik_tab_response_search";
        }
        return "group2_tab_response_search";
    }

    public final TabResponse e(Context context, String str) {
        if (context == null || str == null || !i()) {
            return null;
        }
        File a2 = q66.a.a(context, c());
        try {
            if (!a2.exists()) {
                return null;
            }
            return a(context, str, TabResponse.ADAPTER.decode(se5.d(se5.k(a2))));
        } catch (Throwable th) {
            ProductionEnv.errorLog("TabsReceivedException", th);
            return null;
        }
    }

    public final TabResponse f(TabResponse tabResponse) {
        cr3.f(tabResponse, "it");
        ArrayList arrayList = new ArrayList();
        for (Tab tab : tabResponse.tab) {
            Tab.Builder newBuilder = tab.newBuilder();
            Context appContext = GlobalConfig.getAppContext();
            cr3.e(appContext, "getAppContext()");
            String str = tab.name;
            cr3.e(str, "tab.name");
            arrayList.add(newBuilder.name(g(appContext, str)).build());
        }
        TabResponse build = tabResponse.newBuilder().tab(arrayList).build();
        cr3.e(build, "it.newBuilder().tab(tabs).build()");
        return build;
    }

    public final String g(Context context, String str) {
        if (wq7.x("All", str, true)) {
            String string = context.getString(R.string.all);
            cr3.e(string, "context.getString(com.wandoujia.base.R.string.all)");
            return string;
        } else if (wq7.x("Playlist", str, true)) {
            String string2 = context.getString(R.string.playlist);
            cr3.e(string2, "context.getString(com.wa…a.base.R.string.playlist)");
            return string2;
        } else if (wq7.x("Channels", str, true)) {
            String string3 = context.getString(R.string.channels);
            cr3.e(string3, "context.getString(com.wa…a.base.R.string.channels)");
            return string3;
        } else {
            return str;
        }
    }

    public final TabResponse h(Context context, TabResponse tabResponse, String str, String str2) {
        List<Tab> list;
        if (tabResponse != null) {
            list = tabResponse.tab;
        } else {
            list = null;
        }
        if (list == null || str == null || str.length() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Tab tab : tabResponse.tab) {
            String p = og8.p(tab.action, "q", str);
            if (str2 != null && str2.length() != 0) {
                p = dq3.d(p, IntentUtil.POS, str2);
            }
            Tab.Builder newBuilder = tab.newBuilder();
            String str3 = tab.name;
            cr3.e(str3, "tab.name");
            arrayList.add(newBuilder.name(g(context, str3)).action(p).build());
        }
        return tabResponse.newBuilder().tab(arrayList).build();
    }

    public final boolean i() {
        long j = Config.c0().getLong("search_tab_cache_time", -1L);
        long G1 = Config.G1();
        if (G1 <= 0 || System.currentTimeMillis() - j >= TimeUnit.MINUTES.toMillis(G1)) {
            return false;
        }
        return true;
    }

    public final void j(Context context, TabResponse tabResponse) {
        cr3.f(tabResponse, "tabResponse");
        if (context == null) {
            return;
        }
        q66.a aVar = q66.a;
        aVar.b(aVar.a(context, c()), tabResponse);
        Config.c0().edit().putLong("search_tab_cache_time", System.currentTimeMillis()).apply();
    }
}
