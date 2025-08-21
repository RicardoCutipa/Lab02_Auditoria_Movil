package o;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.firebase.dynamiclinks.internal.DynamicLinkData;
/* loaded from: classes2.dex */
public class cz1 {
    public final DynamicLinkData a;
    public final Bundle b;

    public cz1(DynamicLinkData dynamicLinkData) {
        this.a = dynamicLinkData;
        this.b = b(dynamicLinkData);
    }

    public static void a(String str, String str2, Bundle bundle, Bundle bundle2) {
        String string = bundle.getString(str);
        if (!TextUtils.isEmpty(string)) {
            bundle2.putString(str2, string);
        }
    }

    public static Bundle b(DynamicLinkData dynamicLinkData) {
        Bundle bundle = new Bundle();
        if (dynamicLinkData != null && dynamicLinkData.d() != null) {
            Bundle bundle2 = dynamicLinkData.d().getBundle("scionData");
            if (bundle2 == null) {
                return bundle;
            }
            Bundle bundle3 = bundle2.getBundle("_cmp");
            if (bundle3 == null) {
                return bundle;
            }
            a("medium", "utm_medium", bundle3, bundle);
            a("source", "utm_source", bundle3, bundle);
            a("campaign", "utm_campaign", bundle3, bundle);
        }
        return bundle;
    }
}
