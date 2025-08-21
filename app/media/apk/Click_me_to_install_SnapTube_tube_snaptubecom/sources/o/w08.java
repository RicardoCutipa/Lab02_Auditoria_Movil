package o;

import android.text.TextUtils;
import android.view.View;
import com.snaptube.ads.selfbuild.request.model.api.SnaptubeAPIV1AdModel;
import com.snaptube.ads.selfbuild.request.model.api.Strategy;
/* loaded from: classes3.dex */
public class w08 {
    public static void a(SnaptubeAPIV1AdModel snaptubeAPIV1AdModel, View view) {
        Strategy strategy = snaptubeAPIV1AdModel.getStrategy();
        if (strategy == null) {
            return;
        }
        String packageName = snaptubeAPIV1AdModel.getPackageName();
        if (strategy.launchAfterInstall && !TextUtils.isEmpty(packageName)) {
            com.snaptube.ads.selfbuild.b.c().b(packageName);
        }
        try {
            if (!TextUtils.isEmpty(packageName) && h27.s(view.getContext(), packageName)) {
                l04.b(view.getContext(), packageName, "ad_click");
                return;
            }
        } catch (Exception unused) {
        }
        String str = strategy.referrerType;
        str.hashCode();
        if (!str.equals("GP_REFERRER")) {
            if (view != null) {
                try {
                    h27.m(view.getContext(), snaptubeAPIV1AdModel.link);
                    return;
                } catch (Exception unused2) {
                    return;
                }
            }
            return;
        }
        new fw2(snaptubeAPIV1AdModel, view).c();
    }
}
