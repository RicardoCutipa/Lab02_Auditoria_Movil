package o;

import android.app.UiModeManager;
import android.content.Context;
import com.iab.omid.library.mmadbridge.adsession.DeviceCategory;
/* loaded from: classes2.dex */
public abstract class gf9 {
    public static UiModeManager a;

    public static DeviceCategory a() {
        int currentModeType = a.getCurrentModeType();
        if (currentModeType != 1) {
            if (currentModeType != 4) {
                return DeviceCategory.OTHER;
            }
            return DeviceCategory.CTV;
        }
        return DeviceCategory.MOBILE;
    }

    public static void b(Context context) {
        if (context != null) {
            a = (UiModeManager) context.getSystemService("uimode");
        }
    }
}
