package net.pubnative.mediation.utils;

import android.graphics.Rect;
import android.view.View;
/* loaded from: classes5.dex */
public class ResourceUtils {
    public static float getExposurePercentage(View view) {
        if (view != null && view.getVisibility() == 0) {
            try {
                Rect rect = new Rect();
                if (view.getParent() != null && view.getGlobalVisibleRect(rect)) {
                    int i = (rect.right - rect.left) * (rect.bottom - rect.top);
                    return (i / (view.getWidth() * view.getHeight())) * 100.0f;
                }
                return 0.0f;
            } catch (Exception e) {
                e.printStackTrace();
                return 0.0f;
            }
        }
        return 0.0f;
    }
}
