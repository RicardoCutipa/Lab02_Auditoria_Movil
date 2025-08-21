package o;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.snaptube.downloader.data.DLGuideData;
import com.snaptube.downloader.data.WindowConfig;
import com.snaptube.downloader.logic.AbstractDLGuide;
import com.snaptube.premium.activity.VideoWebViewActivity;
import com.snaptube.premium.activity.YoutubeVideoWebViewActivity;
import com.snaptube.premium.configs.Config;
/* loaded from: classes3.dex */
public final class wc0 extends AbstractDLGuide {
    public static final a a = new a(null);
    public static int b;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Override // com.snaptube.downloader.logic.AbstractDLGuide
    public void a() {
        b++;
    }

    @Override // com.snaptube.downloader.logic.AbstractDLGuide
    public Intent c(Context context, Uri uri, String str, String str2) {
        cr3.f(context, "context");
        cr3.f(str, "packageName");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.putExtra("key_start_from", str2);
        intent.setData(uri);
        intent.setPackage(str);
        return intent;
    }

    @Override // com.snaptube.downloader.logic.AbstractDLGuide
    public int d() {
        return b;
    }

    @Override // com.snaptube.downloader.logic.AbstractDLGuide
    public String e() {
        return "browser";
    }

    public final WindowConfig l(Context context, DLGuideData dLGuideData) {
        WindowConfig browser;
        if (ka1.a.d(context, dLGuideData.getPackageName())) {
            la1.a("check_uninstalled", e(), 0, 0L);
            WindowConfig browser2 = dLGuideData.getBrowser();
            if (browser2 != null && browser2.getType() == 2 && (browser = dLGuideData.getBrowser()) != null) {
                browser.setType(1);
            }
        }
        return dLGuideData.getBrowser();
    }

    public final Uri m(Context context, Intent intent) {
        String str;
        Uri data;
        String str2;
        String scheme;
        if (intent == null) {
            return null;
        }
        ComponentName component = intent.getComponent();
        if (component != null) {
            str = component.getClassName();
        } else {
            str = null;
        }
        String b2 = wj5.b(intent);
        if ((!cr3.a(str, YoutubeVideoWebViewActivity.class.getName()) && !cr3.a(str, VideoWebViewActivity.class.getName()) && (str != null || !cr3.a(intent.getAction(), "android.intent.action.VIEW"))) || (b2 != null && !cr3.a(b2, context.getPackageName()))) {
            data = null;
        } else {
            data = intent.getData();
        }
        if (data != null && (scheme = data.getScheme()) != null) {
            str2 = scheme.toLowerCase();
            cr3.e(str2, "toLowerCase(...)");
        } else {
            str2 = null;
        }
        if (!cr3.a(str2, "http") && !cr3.a(str2, "https")) {
            return null;
        }
        return data;
    }

    public final Object n(Context context, Intent intent, q45 q45Var) {
        Activity activity;
        cr3.f(context, "ctx");
        Activity d = g6.d();
        if (d != null) {
            activity = d;
        } else {
            activity = context;
        }
        Uri m = m(activity, intent);
        if (m == null) {
            if (q45Var == null) {
                return null;
            }
            return q45Var.run();
        }
        DLGuideData M = Config.M();
        if (M == null) {
            if (q45Var == null) {
                return null;
            }
            return q45Var.run();
        }
        WindowConfig l = l(activity, M);
        if (l == null) {
            if (q45Var == null) {
                return null;
            }
            return q45Var.run();
        }
        return h(activity, m, M, l, q45Var);
    }
}
