package com.bytedance.sdk.openadsdk.core.seu.EW;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class EW {
    @NonNull
    public static Pair<Float, Float> EW(Window window, int i) {
        View decorView = window.getDecorView();
        float[] fArr = {decorView.getWidth() - (decorView.getPaddingLeft() * 2), decorView.getHeight() - (decorView.getPaddingTop() * 2)};
        fArr[0] = jio.Zd(window.getContext(), fArr[0]);
        float Zd = jio.Zd(window.getContext(), fArr[1]);
        fArr[1] = Zd;
        if (fArr[0] < 10.0f || Zd < 10.0f) {
            fArr = EW(window.getContext(), jio.Zd(window.getContext(), jio.EW()), i);
        }
        float max = Math.max(fArr[0], fArr[1]);
        float min = Math.min(fArr[0], fArr[1]);
        if (i == 1) {
            fArr[0] = min;
            fArr[1] = max;
        } else {
            fArr[0] = max;
            fArr[1] = min;
        }
        return new Pair<>(Float.valueOf(fArr[0]), Float.valueOf(fArr[1]));
    }

    public static float NP(Context context) {
        return jio.Zd(context, jio.AJB(context));
    }

    private static float[] EW(Context context, int i, int i2) {
        float EW = EW(context);
        float NP = NP(context);
        if ((i2 == 1) != (EW > NP)) {
            float f = EW + NP;
            NP = f - NP;
            EW = f - NP;
        }
        if (i2 == 1) {
            EW -= i;
        } else {
            NP -= i;
        }
        return new float[]{NP, EW};
    }

    public static float EW(Context context) {
        return jio.Zd(context, jio.seu(context));
    }
}
