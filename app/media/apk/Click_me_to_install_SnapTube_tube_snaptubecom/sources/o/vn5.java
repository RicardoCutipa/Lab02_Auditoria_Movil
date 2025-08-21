package o;

import android.net.Uri;
import com.google.android.gms.common.util.DefaultClock;
import com.google.firebase.dynamiclinks.internal.DynamicLinkData;
/* loaded from: classes2.dex */
public class vn5 {
    public final cz1 a;
    public final DynamicLinkData b;

    public vn5(DynamicLinkData dynamicLinkData) {
        if (dynamicLinkData == null) {
            this.b = null;
            this.a = null;
            return;
        }
        if (dynamicLinkData.a() == 0) {
            dynamicLinkData.A0(DefaultClock.getInstance().currentTimeMillis());
        }
        this.b = dynamicLinkData;
        this.a = new cz1(dynamicLinkData);
    }

    public Uri a() {
        String b;
        DynamicLinkData dynamicLinkData = this.b;
        if (dynamicLinkData == null || (b = dynamicLinkData.b()) == null) {
            return null;
        }
        return Uri.parse(b);
    }
}
