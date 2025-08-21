package o;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.phoenix.slog.SnapTubeLogger;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.util.ProductionEnv;
import java.io.IOException;
import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
import net.pubnative.mediation.config.PubnativeConfigManager;
import net.pubnative.mediation.dragger.BasicPubnativeMediationDelegate;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.di6;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class da6 extends BasicPubnativeMediationDelegate {
    public static final String a = "da6";

    /* loaded from: classes4.dex */
    public class a implements kg0 {
        public final /* synthetic */ PubnativeConfigManager.ConfigFetchListener a;
        public final /* synthetic */ String b;

        public a(PubnativeConfigManager.ConfigFetchListener configFetchListener, String str) {
            this.a = configFetchListener;
            this.b = str;
        }

        @Override // o.kg0
        public void onFailure(ig0 ig0Var, IOException iOException) {
            this.a.onMediationConfigFetchError(iOException.toString());
        }

        @Override // o.kg0
        public void onResponse(ig0 ig0Var, gk6 gk6Var) {
            try {
                da6.this.b(new JSONObject(gk6Var.a().string()), this.a, this.b);
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging(new RuntimeException(e));
                this.a.onMediationConfigFetchError(e.toString());
            }
        }
    }

    public final void b(JSONObject jSONObject, PubnativeConfigManager.ConfigFetchListener configFetchListener, String str) {
        PhoenixApplication.B().F().w(PubnativeAdModel.PREF_NAME, jSONObject, true);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("_version", jSONObject.getString("_version"));
            jSONObject2.put("config", jSONObject.getJSONObject("config").getJSONArray("mediation_config"));
            jSONObject2.put(SnaptubeNetworkAdapter.SEGMENT, jSONObject.getJSONObject(SnaptubeNetworkAdapter.SEGMENT));
            configFetchListener.onMediationConfigFetchSuccess(jSONObject2.toString());
        } catch (JSONException e) {
            String str2 = a;
            SnapTubeLogger.e(str2, "config_error parse fail" + str, e);
            configFetchListener.onMediationConfigFetchError(e.getMessage());
        }
    }

    @Override // net.pubnative.mediation.dragger.BasicPubnativeMediationDelegate, net.pubnative.mediation.dragger.PubnativeMediationDelegate
    public void fetchMediationConfig(String str, PubnativeConfigManager.ConfigFetchListener configFetchListener) {
        FirebasePerfOkHttpClient.enqueue(PhoenixApplication.B().E().a(new di6.a().s(str).b()), new a(configFetchListener, str));
    }
}
