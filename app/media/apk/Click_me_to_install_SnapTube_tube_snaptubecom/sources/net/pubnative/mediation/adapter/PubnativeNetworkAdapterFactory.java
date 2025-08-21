package net.pubnative.mediation.adapter;

import com.snaptube.util.ProductionEnv;
import java.util.Map;
import net.pubnative.mediation.config.model.PubnativeNetworkModel;
import net.pubnative.mediation.utils.SecurityUtil;
/* loaded from: classes5.dex */
public class PubnativeNetworkAdapterFactory {
    private static final String BTMB_NETWORK_ADAPTER_CLASS = "BtmbNetworkAdapter";
    private static final String BTMB_NETWORK_ADAPTER_NAME = SecurityUtil.decode("QmF0bW9iaU5ldHdvcmtBZGFwdGVy");
    protected static final String NETWORK_PACKAGE = "net.pubnative.mediation.adapter.network";
    private static String TAG = "PubnativeNetworkAdapterFactory";

    public static PubnativeNetworkAdapter createAdapter(PubnativeNetworkModel pubnativeNetworkModel) {
        return createAdapter(pubnativeNetworkModel.adapter, pubnativeNetworkModel.params);
    }

    public static String getPackageName(String str) {
        ProductionEnv.v(TAG, "getPackageNameUrl");
        if (str != null) {
            return "net.pubnative.mediation.adapter.network." + str;
        }
        return null;
    }

    public static PubnativeNetworkAdapter createAdapter(String str, Map<String, String> map) {
        ProductionEnv.v(TAG, "createAdapter");
        try {
            return (PubnativeNetworkAdapter) Class.forName(getPackageName(str)).getConstructor(Map.class).newInstance(map);
        } catch (Exception e) {
            String str2 = TAG;
            ProductionEnv.errorLog(str2, "Pubnative - Error creating adapter: " + e);
            return null;
        }
    }
}
