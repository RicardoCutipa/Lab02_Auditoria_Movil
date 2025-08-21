package o;

import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes3.dex */
public abstract class av4 {
    public static Map a(Uri uri) {
        c26.a(uri);
        HashMap hashMap = new HashMap();
        for (String str : uri.getQueryParameterNames()) {
            hashMap.put(str, TextUtils.join(RequestTimeModel.DELIMITER, uri.getQueryParameters(str)));
        }
        return hashMap;
    }
}
