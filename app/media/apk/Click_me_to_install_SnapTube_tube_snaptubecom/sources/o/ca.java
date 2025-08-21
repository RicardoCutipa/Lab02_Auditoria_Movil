package o;

import android.content.Context;
import android.content.SharedPreferences;
import net.pubnative.mediation.request.model.PubnativeAdModel;
/* loaded from: classes3.dex */
public class ca {
    public static String a(Context context) {
        return b(context).getString("_version", null);
    }

    public static SharedPreferences b(Context context) {
        return context.getSharedPreferences(PubnativeAdModel.PREF_NAME, 0);
    }
}
