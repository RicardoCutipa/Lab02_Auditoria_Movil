package com.bytedance.sdk.openadsdk.core.dms.lc;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.utils.jio;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes.dex */
public class EW {
    public static final Set<String> EW = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.dms.lc.EW.1
        {
            add("image/jpeg");
            add("image/png");
            add("image/bmp");
            add("image/gif");
            add("image/jpg");
        }
    };
    public static Set<String> NP = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.dms.lc.EW.2
        {
            add("application/x-javascript");
        }
    };

    /* renamed from: com.bytedance.sdk.openadsdk.core.dms.lc.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public enum EnumC0159EW {
        NONE,
        IMAGE,
        JAVASCRIPT
    }

    /* loaded from: classes.dex */
    public enum NP {
        HTML_RESOURCE,
        STATIC_RESOURCE,
        IFRAME_RESOURCE
    }

    @NonNull
    public static Point EW(Context context, int i, int i2, NP np) {
        if (context == null) {
            context = PS.EW();
        }
        Point point = new Point(i, i2);
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        int width = defaultDisplay.getWidth();
        int height = defaultDisplay.getHeight();
        int lc = jio.lc(context, i);
        int lc2 = jio.lc(context, i2);
        if (lc <= width && lc2 <= height) {
            return point;
        }
        Point point2 = new Point();
        if (NP.HTML_RESOURCE == np) {
            point2.x = Math.min(width, lc);
            point2.y = Math.min(height, lc2);
        } else {
            float f = lc;
            float f2 = f / width;
            float f3 = lc2;
            float f4 = f3 / height;
            if (f2 >= f4) {
                point2.x = width;
                point2.y = (int) (f3 / f2);
            } else {
                point2.x = (int) (f / f4);
                point2.y = height;
            }
        }
        int i3 = point2.x;
        if (i3 >= 0 && point2.y >= 0) {
            point2.x = jio.Zd(context, i3);
            point2.y = jio.Zd(context, point2.y);
            return point2;
        }
        return point;
    }
}
