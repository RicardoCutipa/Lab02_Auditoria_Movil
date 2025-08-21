package o;

import android.app.Application;
import com.mbridge.msdk.MBridgeConstans;
import io.intercom.android.sdk.Intercom;
/* loaded from: classes4.dex */
public final class sq3 {
    public static final sq3 a = new sq3();
    public static boolean b;

    public final void a(Application application) {
        cr3.f(application, MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        if (b) {
            return;
        }
        Intercom.initialize(application, ag2.f(), ag2.g());
        b = true;
    }
}
