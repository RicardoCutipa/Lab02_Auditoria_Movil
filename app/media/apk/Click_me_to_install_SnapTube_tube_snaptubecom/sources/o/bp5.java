package o;

import android.os.Build;
import android.text.TextUtils;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.premium.ads.DownloadedPackageNameCache;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.wandoujia.rpc.http.request.AbstractHttpRequestBuilder;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Locale;
import java.util.Map;
/* loaded from: classes3.dex */
public abstract class bp5 extends l40 {
    @Override // com.wandoujia.rpc.http.request.AbstractHttpRequestBuilder
    public void h(AbstractHttpRequestBuilder.Params params) {
        super.h(params);
        AbstractHttpRequestBuilder.Params params2 = new AbstractHttpRequestBuilder.Params();
        params2.putAll(params);
        params.clear();
        for (Map.Entry<String, AbstractHttpRequestBuilder.Value> entry : params2.entrySet()) {
            try {
                params.put(URLEncoder.encode(entry.getKey(), "UTF-8"), URLEncoder.encode(entry.getValue().value, "UTF-8"), entry.getValue().isCacheableParam);
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        params.put(com.snaptube.player_guide.f.c, "phoenix2", false);
        params.put("v", vv7.Q(PhoenixApplication.y()), false);
        params.put("vc", String.valueOf(vv7.P(PhoenixApplication.y())), false);
        params.put("u", eb8.g(PhoenixApplication.y()), false);
        params.put("ch", Config.T(), false);
        params.put("net", z35.v(PhoenixApplication.y()), false);
        params.put("pn", PhoenixApplication.y().getPackageName());
        params.put(GuardianManager.LANG, Locale.getDefault().getLanguage());
        params.put("region", i56.c(PhoenixApplication.y()));
        params.put("networkCountryIso", vv7.C(PhoenixApplication.y()));
        params.put("locale", Locale.getDefault().toString());
        params.put("random_id", String.valueOf(Config.x1()));
        params.put("os", String.valueOf(Build.VERSION.SDK_INT));
        params.put("installDays", bw2.d());
        params.put("lastInstallDays", bw2.f());
        String e2 = DownloadedPackageNameCache.a.e();
        if (!TextUtils.isEmpty(e2)) {
            params.put("installed_app_list", e2);
        }
        int h0 = Config.h0();
        if (h0 > 0) {
            params.put("install_vc", String.valueOf(h0));
        }
        try {
            String C = Config.C();
            if (!TextUtils.isEmpty(C)) {
                params.put("region", C, false);
            }
        } catch (Exception unused) {
        }
    }
}
