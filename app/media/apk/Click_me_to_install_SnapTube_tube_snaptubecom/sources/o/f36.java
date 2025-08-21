package o;

import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.util.NetworkUtils;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.extractor.a;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.em.common.protomodel.Card;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes4.dex */
public class f36 {
    public static Map a = new ConcurrentHashMap();

    public static List d(w93 w93Var, int i) {
        if (w93Var == null) {
            return Collections.emptyList();
        }
        Card r = w93Var.r();
        if (w93Var.a() && (i > 1 || i == tf6.i)) {
            List o2 = w93Var.b().o();
            if (o2 != null && o2.size() != 0) {
                int indexOf = o2.indexOf(r);
                if (indexOf != -1 && o2.size() >= indexOf) {
                    int min = Math.min(3, o2.size() - indexOf);
                    if (i > 1) {
                        min = Math.min(min, i);
                    }
                    List<Card> subList = o2.subList(indexOf, min + indexOf);
                    ArrayList arrayList = new ArrayList(subList.size());
                    for (Card card : subList) {
                        if (h(card)) {
                            arrayList.add(ri0.E(card));
                        }
                    }
                    return arrayList;
                }
                return Collections.emptyList();
            }
            return Collections.emptyList();
        } else if (Config.H() && h(r)) {
            return Collections.singletonList(ri0.E(r));
        } else {
            return Collections.emptyList();
        }
    }

    public static rx.c e(String str, String str2) {
        if (!Config.e4()) {
            return f(str2);
        }
        final String str3 = str + "|" + str2;
        rx.c cVar = (rx.c) a.get(str3);
        if (cVar != null) {
            ProductionEnv.debugLog("preExtract", "复用解析任务结果:" + str3);
            return cVar;
        }
        rx.c d = f(str2).w(new w3() { // from class: o.c36
            @Override // o.w3
            public final void call(Object obj) {
                f36.p(str3, (VideoInfo) obj);
            }
        }).v(new w3() { // from class: o.d36
            @Override // o.w3
            public final void call(Object obj) {
                f36.q(str3, (Throwable) obj);
            }
        }).z(new v3() { // from class: o.e36
            @Override // o.v3
            public final void call() {
                f36.r(str3);
            }
        }).d();
        a.put(str3, d);
        return d;
    }

    public static rx.c f(String str) {
        return PhoenixApplication.N().s(new a.C0405a(uv5.M0(str, PhoenixApplication.y()), "preload").a(), 1).x0(q18.c);
    }

    public static boolean g(ve3 ve3Var, Card card) {
        if (card == null || TextUtils.isEmpty(card.action) || ve3Var == null) {
            return false;
        }
        return ve3Var.b(uv5.M0(ri0.E(card), PhoenixApplication.y()));
    }

    public static boolean h(Card card) {
        if (card != null && !TextUtils.isEmpty(card.action)) {
            return true;
        }
        return false;
    }

    public static boolean i() {
        return GlobalConfig.getAppContext().getSharedPreferences("pref.switches", 0).getBoolean("key.is_exact_media_cache_loader_enabled", true);
    }

    public static boolean j() {
        return GlobalConfig.getAppContext().getSharedPreferences("pref.switches", 0).getBoolean("key.feed_preload_enabled", true);
    }

    public static boolean k() {
        String networkType = NetworkUtils.networkType(GlobalConfig.getAppContext());
        if (j() && uu5.s() && "WIFI".equals(networkType)) {
            return true;
        }
        return false;
    }

    public static boolean l() {
        return GlobalConfig.getAppContext().getSharedPreferences("pref.switches", 0).getBoolean("key.mobile_network_preload_enabled", false);
    }

    public static boolean m() {
        return GlobalConfig.getAppContext().getSharedPreferences("pref.switches", 0).getBoolean("key.preload_first_frame_enabled", false);
    }

    public static boolean n() {
        return GlobalConfig.getAppContext().getSharedPreferences("pref.switches", 0).getBoolean("key.push_preload_enabled", true);
    }

    public static boolean o() {
        if (!n() || !uu5.s()) {
            return false;
        }
        String networkType = NetworkUtils.networkType(GlobalConfig.getAppContext());
        if (l()) {
            if (!"WIFI".equals(networkType) && !"4G".equals(networkType) && !"5G".equals(networkType)) {
                return false;
            }
            return true;
        }
        return "WIFI".equals(networkType);
    }

    public static /* synthetic */ void p(String str, VideoInfo videoInfo) {
        a.remove(str);
    }

    public static /* synthetic */ void q(String str, Throwable th) {
        a.remove(str);
    }

    public static /* synthetic */ void r(String str) {
        a.remove(str);
    }

    public static boolean s() {
        return GlobalConfig.getAppContext().getSharedPreferences("pref.switches", 0).getBoolean("key.use_first_second_offset_on_format", true);
    }
}
