package o;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.plugin.PluginId;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.download.storage.DownloadRootDirStore;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
/* loaded from: classes4.dex */
public final class nf2 implements ua3 {
    public final Context a;
    public final SimpleDateFormat b;

    public nf2(Context context) {
        cr3.f(context, "context");
        this.a = context;
        this.b = new SimpleDateFormat("yyyy_MM_dd", Locale.US);
    }

    @Override // o.ua3
    public Bundle a() {
        Bundle bundle = new Bundle();
        String language = Locale.getDefault().getLanguage();
        String C = vv7.C(this.a);
        bundle.putString(GuardianManager.LANG, language + "-" + C);
        bundle.putString("region", Config.C());
        bundle.putString("download_dir", DownloadRootDirStore.a.e());
        bundle.putString("plugin_video_search_engine", PluginId.VIDEO_SEARCH_ENGINE.getCurrentVersionWithBackup());
        bundle.putString("plugin_site_extractor", PluginId.SITE_EXTRACTOR.getCurrentVersionWithBackup());
        bundle.putString("plugin_ytb_data_adapter", PluginId.YOUTUBE_DATA_ADAPTER.getCurrentVersionWithBackup());
        bundle.putString("s3_log_download_url", d());
        bundle.putString("storage_permission", String.valueOf(no5.c()));
        bundle.putString("vip_check", tj8.a(this.a));
        bundle.putString("spf_enabled", String.valueOf(Config.s4()));
        bundle.putString("plus_enabled", "false");
        bundle.putString("storage_info", uf2.b());
        bundle.putString("has_ext_sd_storage", String.valueOf(!TextUtils.isEmpty(ap7.n().h())));
        bundle.putBoolean("is_use_vpn", z35.F(this.a));
        bundle.putBoolean("is_download_enabled", hb9.p(PhoenixApplication.y()));
        return bundle;
    }

    @Override // o.ua3
    public Bundle b() {
        Bundle bundle = new Bundle();
        c(bundle);
        bundle.putAll(a());
        return bundle;
    }

    public final void c(Bundle bundle) {
        bundle.putString(GuardianManager.MODEL, Build.MODEL);
        bundle.putString("sdk", Build.VERSION.RELEASE);
        bundle.putString("version_name", vv7.Q(this.a));
        bundle.putString("version_code", String.valueOf(vv7.P(this.a)));
        bundle.putString("udid", eb8.g(this.a));
        bundle.putString("arch", System.getProperty("os.arch"));
        bundle.putString(CampaignEx.JSON_KEY_PACKAGE_NAME, this.a.getPackageName());
        bundle.putString("channel", Config.u0());
        bundle.putString("random_id", String.valueOf(nb6.a()));
        bundle.putString(GuardianManager.BRAND, Build.BRAND);
        bundle.putString("first_use_dt", this.b.format(new Date(Config.V())));
        bundle.putString("gaid", GlobalConfig.getGAID());
        bundle.putString("total_memory", String.valueOf(pl1.a.a(this.a)));
    }

    public final String d() {
        gg3 gg3Var;
        StringBuilder sb = new StringBuilder();
        j10 j10Var = (j10) fb1.a(GlobalConfig.getAppContext());
        List<String> list = null;
        if (j10Var != null) {
            gg3Var = j10Var.G0();
        } else {
            gg3Var = null;
        }
        if (gg3Var != null) {
            list = gg3Var.getLogDownloadUrl();
        }
        if (list != null) {
            for (String str : list) {
                if (str != null) {
                    cr3.e(str, "it");
                    if (str.length() > 0) {
                        sb.append(str);
                        sb.append("\n");
                    }
                }
            }
        }
        String sb2 = sb.toString();
        cr3.e(sb2, "info.toString()");
        return sb2;
    }
}
