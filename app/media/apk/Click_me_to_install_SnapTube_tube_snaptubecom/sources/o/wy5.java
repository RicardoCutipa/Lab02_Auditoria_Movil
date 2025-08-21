package o;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.snaptube.ads.mraid.SnapAdConstants;
import net.pubnative.mediation.config.model.RequestTimeModel;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class wy5 {
    public static final String[] a = {"51217476", "51217102"};

    public static boolean a(JSONObject jSONObject) {
        JSONArray optJSONArray;
        String[] strArr;
        JSONObject optJSONObject = jSONObject.optJSONObject("responseContext");
        if (optJSONObject == null || (optJSONArray = optJSONObject.optJSONArray("serviceTrackingParams")) == null) {
            return false;
        }
        for (int i = 0; i < optJSONArray.length(); i++) {
            JSONObject optJSONObject2 = optJSONArray.optJSONObject(i);
            if (TextUtils.equals(optJSONObject2.optString(NotificationCompat.CATEGORY_SERVICE), "GFEEDBACK")) {
                JSONArray optJSONArray2 = optJSONObject2.optJSONArray(SnapAdConstants.KEY_PARAMS);
                if (optJSONArray2 == null) {
                    return false;
                }
                for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                    JSONObject optJSONObject3 = optJSONArray2.optJSONObject(i2);
                    if (TextUtils.equals(optJSONObject3.optString("key"), "e")) {
                        String[] split = optJSONObject3.optString("value").split(RequestTimeModel.DELIMITER);
                        for (String str : a) {
                            for (String str2 : split) {
                                if (TextUtils.equals(str2, str)) {
                                    return true;
                                }
                            }
                        }
                        continue;
                    }
                }
                continue;
            }
        }
        return false;
    }
}
