package com.snaptube.player_guide.resAction;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.fragment.app.FragmentActivity;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.player_guide.strategy.model.AppRes;
import com.snaptube.player_guide.view.LandingPagePopup;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.webview.common.CommonWebActivity;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.net.URLEncoder;
import java.util.Map;
import kotlin.text.Regex;
import net.pubnative.library.utils.SystemUtils;
import net.pubnative.mediation.adapter.model.GuideNativeAdModel;
import o.bq3;
import o.ci6;
import o.cr3;
import o.g6;
import o.h27;
import o.nf1;
import o.o18;
import o.q48;
import o.vv7;
import o.wq7;
/* loaded from: classes3.dex */
public abstract class d {
    public static final a g = new a(null);
    public static final String h = d.class.getSimpleName();
    public final AppRes a;
    public final Map b;
    public final boolean c;
    public Intent d;
    public String e;
    public Map f;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public d(AppRes appRes, Map map, boolean z) {
        cr3.f(appRes, "appRes");
        this.a = appRes;
        this.b = map;
        this.c = z;
        o18.k(new Runnable() { // from class: o.r60
            @Override // java.lang.Runnable
            public final void run() {
                com.snaptube.player_guide.resAction.d.b(com.snaptube.player_guide.resAction.d.this);
            }
        });
    }

    public static final void b(d dVar) {
        cr3.f(dVar, "this$0");
        dVar.e = SystemUtils.getWebViewUserAgent(GlobalConfig.getAppContext());
    }

    public final void c(Map map) {
        this.f = map;
    }

    public final boolean d(Context context) {
        cr3.f(context, "context");
        if (n(context) && l(context)) {
            m(context);
            return true;
        }
        return false;
    }

    public final String e(String str, Context context) {
        cr3.f(context, "context");
        if (str == null) {
            return "";
        }
        String G = wq7.G(wq7.G(str, "{version}", String.valueOf(vv7.P(context)), false, 4, null), "{random_id}", String.valueOf(Config.x1()), false, 4, null);
        String k = vv7.k(context);
        cr3.e(k, "getAndroidId(context)");
        String G2 = wq7.G(wq7.G(G, "{android_id}", k, false, 4, null), "{click_id}", String.valueOf(System.currentTimeMillis()), false, 4, null);
        String gaid = GlobalConfig.getGAID();
        if (gaid != null && gaid.length() != 0) {
            G2 = wq7.G(wq7.G(G2, "{gaid}", gaid, false, 4, null), "{advertising_id}", gaid, false, 4, null);
        }
        String str2 = this.e;
        if (str2 != null) {
            try {
                String encode = URLEncoder.encode(str2, "UTF-8");
                cr3.e(encode, "encode(it, \"UTF-8\")");
                return wq7.G(G2, "{user_agent}", encode, false, 4, null);
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging("EncodeUrlFailedException", e);
                return G2;
            }
        }
        return G2;
    }

    public String f(Context context, AppRes appRes) {
        cr3.f(context, "context");
        cr3.f(appRes, "appRes");
        return "";
    }

    public final Intent g() {
        return this.d;
    }

    public final Map h() {
        return this.b;
    }

    public Intent i(Context context) {
        cr3.f(context, "context");
        return null;
    }

    public final boolean j(String str) {
        Activity d;
        if (!URLUtil.isValidUrl(str) || !cr3.a(Uri.parse(str).getQueryParameter("type"), "dialog") || (d = g6.d()) == null) {
            return false;
        }
        if (d instanceof FragmentActivity) {
            LandingPagePopup.z.a((FragmentActivity) d, e(str, d));
            return true;
        }
        return true;
    }

    public boolean k() {
        if (this.a.getBaseInfo() != null && !TextUtils.isEmpty(this.a.getBaseInfo().a)) {
            return true;
        }
        return false;
    }

    public boolean l(Context context) {
        String str;
        cr3.f(context, "context");
        if (!this.c && this.a.getLandingPage().b && (str = this.a.getLandingPage().a) != null && str.length() != 0) {
            return true;
        }
        return false;
    }

    public void m(Context context) {
        cr3.f(context, "context");
    }

    public boolean n(Context context) {
        String str;
        String str2;
        cr3.f(context, "context");
        try {
            if (this.c) {
                String str3 = this.a.getLaunch().c;
                if (str3 != null && str3.length() != 0) {
                    this.d = Intent.parseUri(this.a.getLaunch().c, 1);
                    return true;
                }
            } else if (q() && (str = this.a.getLandingPage().a) != null) {
                o(context, e(str, context));
            }
            AppRes.d launch = this.a.getLaunch();
            if (launch != null) {
                str2 = launch.b;
            } else {
                str2 = null;
            }
            if (str2 == null || str2.length() == 0) {
                return true;
            }
            Map map = this.b;
            if (map != null) {
                String str4 = str2;
                for (Map.Entry entry : map.entrySet()) {
                    String encode = Uri.encode((String) entry.getValue());
                    cr3.e(encode, "encode(it.value)");
                    str4 = wq7.G(str4, "${" + entry.getKey() + "}", encode, false, 4, null);
                }
                str2 = str4;
            }
            String replace = new Regex("\\$\\{\\S+?\\}").replace(str2, "");
            String str5 = h;
            ProductionEnv.debugLog(str5, "map : " + this.b + " ");
            ProductionEnv.debugLog(str5, "Intent : " + ((Object) replace) + " ");
            this.d = Intent.parseUri(replace, 1);
            this.a.getLaunch().c = replace;
            return true;
        } catch (Throwable th) {
            ProductionEnv.logException("ParseUriException", th);
            return false;
        }
    }

    public final boolean o(Context context, String str) {
        if (j(str)) {
            return true;
        }
        Intent j = h27.j(context, str);
        Intent i = i(context);
        if (i != null) {
            bq3.g(i);
            bq3.b(j, i);
        }
        if (URLUtil.isValidUrl(str)) {
            j.setClass(context, CommonWebActivity.class);
            j.putExtra("url", ci6.c(str));
            j.putExtra(IntentUtil.POS, GuideNativeAdModel.NETWORK_NAME);
        }
        return NavigationManager.q1(context, j);
    }

    public final void p(Intent intent) {
        this.d = intent;
    }

    public boolean q() {
        return true;
    }

    public void r(Context context) {
        cr3.f(context, "context");
        if (this.a.getGuideTask().l || !this.a.getGuideTask().j || this.a.getGuideTask() == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.a.getGuideTask().i)) {
            q48.h(context, this.a.getGuideTask().i);
            return;
        }
        String f = f(context, this.a);
        if (!TextUtils.isEmpty(f)) {
            q48.h(context, f);
        }
    }
}
