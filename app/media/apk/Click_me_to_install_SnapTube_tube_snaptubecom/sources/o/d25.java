package o;

import android.content.Context;
import android.net.Uri;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.app_guide_tnb.AppGuideInfo;
import com.snaptube.premium.configs.Config;
/* loaded from: classes4.dex */
public final class d25 implements u83 {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Override // o.u83
    public boolean a(AppGuideInfo appGuideInfo, Context context) {
        cr3.f(appGuideInfo, "info");
        cr3.f(context, "context");
        String decode = Uri.decode(appGuideInfo.getGpReferrer());
        cr3.e(decode, "decode(referrer)");
        String encode = Uri.encode("{version}");
        cr3.e(encode, "encode(AppGuideConfigManager.PLACEHOLDER_VERSION)");
        String encode2 = Uri.encode(String.valueOf(vv7.P(context)));
        cr3.e(encode2, "encode(SystemUtil.getVer…Code(context).toString())");
        String G = wq7.G(decode, encode, encode2, false, 4, null);
        String encode3 = Uri.encode("{install_days}");
        cr3.e(encode3, "encode(AppGuideConfigMan…PLACEHOLDER_INSTALL_DAYS)");
        String l = Long.toString(Config.U());
        String encode4 = Uri.encode("sp_installed_days_" + l);
        cr3.e(encode4, "encode(INSTALL_DAYS_PREF….getFirstLaunchAppDay()))");
        String encode5 = Uri.encode(wq7.G(G, encode3, encode4, false, 4, null));
        if (ho3.k(context, "com.android.vending") && je2.c()) {
            return NavigationManager.c0(context, appGuideInfo.getPackageName(), encode5);
        }
        String packageName = appGuideInfo.getPackageName();
        return NavigationManager.Z0(context, "https://play.google.com/store/apps/details?id=" + packageName + "&referrer=" + encode5, 1);
    }
}
