package o;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.snaptube.downloader.data.DLGuideData;
import com.snaptube.downloader.data.WindowConfig;
import com.snaptube.downloader.logic.AbstractDLGuide;
import com.snaptube.premium.activity.VideoWebViewActivity;
import com.snaptube.premium.configs.Config;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
/* loaded from: classes3.dex */
public final class xp1 extends AbstractDLGuide {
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
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("key_start_from", str2);
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", String.valueOf(uri));
        intent.setPackage(str);
        return intent;
    }

    @Override // com.snaptube.downloader.logic.AbstractDLGuide
    public int d() {
        return b;
    }

    @Override // com.snaptube.downloader.logic.AbstractDLGuide
    public String e() {
        return NativeAdPresenter.DOWNLOAD;
    }

    public final WindowConfig l(Context context, DLGuideData dLGuideData) {
        WindowConfig download;
        WindowConfig browser;
        WindowConfig download2;
        WindowConfig download3;
        if ((g6.d() instanceof VideoWebViewActivity) && (browser = dLGuideData.getBrowser()) != null && browser.getType() == 2 && (download2 = dLGuideData.getDownload()) != null && download2.getType() == 2 && (download3 = dLGuideData.getDownload()) != null) {
            download3.setType(1);
        }
        if (ka1.a.d(context, dLGuideData.getPackageName())) {
            la1.a("check_uninstalled", e(), 0, 0L);
            WindowConfig download4 = dLGuideData.getDownload();
            if (download4 != null && download4.getType() == 2 && (download = dLGuideData.getDownload()) != null) {
                download.setType(1);
            }
        }
        return dLGuideData.getDownload();
    }

    public final Uri m(String str) {
        String str2;
        String scheme;
        if (str == null) {
            return null;
        }
        try {
            Uri parse = Uri.parse(str);
            if (parse != null && (scheme = parse.getScheme()) != null) {
                str2 = scheme.toLowerCase();
                cr3.e(str2, "toLowerCase(...)");
            } else {
                str2 = null;
            }
            if (!cr3.a(str2, "http")) {
                if (!cr3.a(str2, "https")) {
                    return null;
                }
            }
            return parse;
        } catch (Exception e) {
            ProductionEnv.logException("DownloaderGuide", e);
            return null;
        }
    }

    public final Object n(Context context, String str, q45 q45Var) {
        Activity activity;
        cr3.f(context, "ctx");
        Activity d = g6.d();
        if (d != null) {
            activity = d;
        } else {
            activity = context;
        }
        Uri m = m(str);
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
