package o;

import android.content.Context;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.search.SearchConst$SearchType;
/* loaded from: classes4.dex */
public final class fz8 {
    public static final fz8 a = new fz8();

    public final String a(String str, String str2) {
        if (str != null && str.length() != 0) {
            return str + "/" + str2;
        }
        return str2;
    }

    public final boolean b(Context context, String str, String str2) {
        cr3.f(context, "context");
        String d = com.snaptube.premium.webview.e.d(str);
        if (d != null && !wq7.A(d) && Config.L3()) {
            jy8.a.a("youtube-webview-intercept-search", str);
            NavigationManager.H0(context, d, "search_all", SearchConst$SearchType.VIDEO.getTypeKey(), a(str2, "youtube-webview-intercept-search"));
            return true;
        } else if (gb9.i(str)) {
            NavigationManager.J0(context, str, a(str2, "youtube-webview-intercept-video"));
            return true;
        } else if (gb9.k(str) && Config.M3()) {
            jy8.a.a("youtube-webview-intercept-video", str);
            NavigationManager.T0(context, str, a(str2, "youtube-webview-intercept-video"));
            return true;
        } else if (gb9.l(str) && Config.K3()) {
            jy8.a.a("youtube-webview-intercept-playlist", str);
            NavigationManager.x0(context, str, a(str2, "youtube-webview-intercept-playlist"));
            return true;
        } else {
            return false;
        }
    }
}
