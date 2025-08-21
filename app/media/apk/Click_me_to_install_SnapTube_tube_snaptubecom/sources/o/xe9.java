package o;

import android.app.UiModeManager;
import android.content.Context;
import com.iab.omid.library.vungle.adsession.DeviceCategory;
/* loaded from: classes2.dex */
public abstract class xe9 {
    public static UiModeManager a;

    public static DeviceCategory a() {
        UiModeManager uiModeManager = a;
        if (uiModeManager != null) {
            int currentModeType = uiModeManager.getCurrentModeType();
            if (currentModeType != 1) {
                if (currentModeType != 4) {
                    return DeviceCategory.OTHER;
                }
                return DeviceCategory.CTV;
            }
            return DeviceCategory.MOBILE;
        }
        return DeviceCategory.OTHER;
    }

    public static void b(Context context) {
        if (context != null) {
            a = (UiModeManager) context.getSystemService("uimode");
        }
    }
}
