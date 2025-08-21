package o;

import com.snaptube.premium.configs.Config;
import com.snaptube.util.ProductionEnv;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class xd1 implements zg3 {
    @Override // o.zg3
    public void onTrackEvent(String str, JSONObject jSONObject) {
        try {
            boolean h3 = Config.h3();
            boolean a = v27.a("gandalf_tracker_debug", false);
            if (h3 || a) {
                jSONObject.put("log_type", "debug");
            }
        } catch (Throwable th) {
            ProductionEnv.logException("SaTrackerException", th);
        }
    }
}
