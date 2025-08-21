package com.bytedance.sdk.openadsdk.core;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class MP {
    private static boolean EW(View view, int i) {
        float EW = EW(view);
        return EW > 0.0f && EW >= ((float) i) / 100.0f;
    }

    private static boolean NP(View view) {
        return view != null && view.isShown();
    }

    private static int Zd(View view, int i) {
        if (i == 3) {
            return jio.Zd(view.getContext().getApplicationContext()) / 2;
        }
        return 20;
    }

    private static int lc(View view, int i) {
        if (i == 3) {
            return (int) (jio.lc(view.getContext().getApplicationContext()) * 0.7d);
        }
        return 20;
    }

    public static float EW(View view) {
        if (view != null) {
            try {
                if (view.getVisibility() == 0 && view.getParent() != null) {
                    Rect rect = new Rect();
                    if (view.getGlobalVisibleRect(rect)) {
                        long height = rect.height() * rect.width();
                        long height2 = view.getHeight() * view.getWidth();
                        if (height2 <= 0) {
                            return -1.0f;
                        }
                        return ((float) height) / ((float) height2);
                    }
                    return -1.0f;
                }
            } catch (Throwable unused) {
            }
        }
        return -1.0f;
    }

    private static boolean NP(View view, int i) {
        return view.getWidth() >= lc(view, i) && view.getHeight() >= Zd(view, i);
    }

    private static int NP(View view, int i, int i2) throws Throwable {
        if (view.getWindowVisibility() != 0) {
            return 4;
        }
        if (NP(view)) {
            if (NP(view, i2)) {
                return !EW(view, i) ? 3 : 0;
            }
            return 6;
        }
        return 1;
    }

    public static boolean EW(View view, int i, int i2) {
        if (i2 == 1) {
            while (view != null) {
                try {
                    if (view.getVisibility() == 0) {
                        if ((view instanceof com.bytedance.sdk.openadsdk.core.seu.du) || (view instanceof com.bytedance.sdk.openadsdk.core.lc.lc)) {
                            break;
                        }
                        view = (View) view.getParent();
                    } else {
                        return false;
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return NP(view, i, i2) == 0;
    }
}
