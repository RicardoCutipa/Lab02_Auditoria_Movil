package o;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.ads_log_v2.ResourcesType;
import com.snaptube.ads_log_v2.TriggerAction;
import com.snaptube.player_guide.strategy.model.AppRes;
import com.wandoujia.base.config.GlobalConfig;
import java.util.regex.Pattern;
import net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel;
/* loaded from: classes3.dex */
public abstract class w52 {
    public static final String a(String str) {
        cr3.f(str, "<this>");
        return "Ads_" + str;
    }

    public static final boolean b(AdLogV2Event adLogV2Event) {
        cr3.f(adLogV2Event, NotificationCompat.CATEGORY_EVENT);
        if (!cr3.a(adLogV2Event.getAdProvider(), SnaptubeNativeAdModel.NETWORK_NAME)) {
            return false;
        }
        try {
            String directPlacementIdRegex = GlobalConfig.getDirectPlacementIdRegex(".*_dt$");
            if (directPlacementIdRegex == null) {
                return false;
            }
            return Pattern.matches(directPlacementIdRegex, adLogV2Event.getAdPlacementId());
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static final boolean c(AdLogV2Event adLogV2Event) {
        cr3.f(adLogV2Event, NotificationCompat.CATEGORY_EVENT);
        if (adLogV2Event.getResourcesType() == ResourcesType.GUIDE) {
            return true;
        }
        return false;
    }

    public static final void d(AdLogV2Event adLogV2Event) {
        String str;
        Long l;
        cr3.f(adLogV2Event, NotificationCompat.CATEGORY_EVENT);
        if (!e(adLogV2Event)) {
            return;
        }
        Context appContext = GlobalConfig.getAppContext();
        String action = TriggerAction.ACTIVE.getAction();
        if (!com.snaptube.ads_log_v2.a.b(appContext, adLogV2Event.getPackageName())) {
            action = TriggerAction.NEW.getAction();
            AppRes appRes = adLogV2Event.getAppRes();
            if (appRes != null) {
                r83 o2 = ((j10) fb1.a(appContext)).M0().o();
                String packageName = adLogV2Event.getPackageName();
                cr3.e(packageName, "event.packageName");
                AppRes.b guideTask = appRes.getGuideTask();
                if (guideTask != null && (l = guideTask.f) != null) {
                    str = String.valueOf(l);
                } else {
                    str = null;
                }
                if (di2.v(o2.e(packageName, str))) {
                    action = TriggerAction.INSTALL.getAction();
                }
            }
        }
        adLogV2Event.setClickAdTriggerAction(action);
    }

    public static final boolean e(AdLogV2Event adLogV2Event) {
        cr3.f(adLogV2Event, NotificationCompat.CATEGORY_EVENT);
        if (TextUtils.isEmpty(adLogV2Event.getPackageName())) {
            return false;
        }
        if (!b(adLogV2Event) && !c(adLogV2Event)) {
            return false;
        }
        return true;
    }
}
