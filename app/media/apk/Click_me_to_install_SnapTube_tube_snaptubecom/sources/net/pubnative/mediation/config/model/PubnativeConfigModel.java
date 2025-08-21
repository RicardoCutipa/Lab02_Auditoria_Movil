package net.pubnative.mediation.config.model;

import android.text.TextUtils;
import com.snaptube.util.ProductionEnv;
import java.util.Map;
import net.pubnative.mediation.utils.WaterfallPlugin;
/* loaded from: classes5.dex */
public class PubnativeConfigModel {
    private static final String TAG = "PubnativeConfigModel";
    public Map<String, Object> globals;
    public Map<String, PubnativeNetworkModel> networks;
    public Map<String, PubnativePlacementModel> placements;
    public Map<String, Integer> segment;
    public String version;

    /* loaded from: classes5.dex */
    public interface ConfigContract {
        public static final String CLICK_BEACON = "click_beacon";
        public static final String CONFIG_URL = "config_url";
        public static final String IMPRESSION_BEACON = "impression_beacon";
        public static final String REFRESH = "refresh";
        public static final String REQUEST_BEACON = "request_beacon";
    }

    private PubnativePlacementModel getPreAdPosPlacement(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String replaceAll = str.replaceAll("[0-9]+$", "");
            int parseInt = Integer.parseInt(str.replaceAll(replaceAll, ""));
            while (parseInt > 0) {
                Map<String, PubnativePlacementModel> map = this.placements;
                StringBuilder sb = new StringBuilder();
                sb.append(replaceAll);
                parseInt--;
                sb.append(parseInt);
                PubnativePlacementModel pubnativePlacementModel = map.get(sb.toString());
                if (pubnativePlacementModel != null) {
                    return pubnativePlacementModel;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public Object getGlobal(String str) {
        String str2 = TAG;
        ProductionEnv.v(str2, "getGlobal: " + str);
        Map<String, Object> map = this.globals;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    public PubnativeNetworkModel getNetwork(String str) {
        PubnativeNetworkModel pubnativeNetworkModel;
        String str2 = TAG;
        ProductionEnv.v(str2, "getNetwork: " + str);
        Map<String, PubnativeNetworkModel> map = this.networks;
        if (map != null) {
            pubnativeNetworkModel = map.get(str);
        } else {
            pubnativeNetworkModel = null;
        }
        return WaterfallPlugin.getInstance().handleNetwork(pubnativeNetworkModel, str);
    }

    public PubnativePlacementModel getPlacement(String str) {
        PubnativePlacementModel pubnativePlacementModel;
        String str2 = TAG;
        ProductionEnv.v(str2, "getPlacement: " + str);
        Map<String, PubnativePlacementModel> map = this.placements;
        if (map != null) {
            pubnativePlacementModel = map.get(str);
            if (pubnativePlacementModel == null) {
                pubnativePlacementModel = getPreAdPosPlacement(str);
            }
        } else {
            pubnativePlacementModel = null;
        }
        return WaterfallPlugin.getInstance().handlePlacement(pubnativePlacementModel, str);
    }

    public boolean isNullOrEmpty() {
        ProductionEnv.v(TAG, "isNullOrEmpty");
        Map<String, PubnativeNetworkModel> map = this.networks;
        if (map != null && this.placements != null && map.size() != 0 && this.placements.size() != 0) {
            return false;
        }
        return true;
    }
}
