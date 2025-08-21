package com.bytedance.sdk.component.adexpress.Zd;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
/* loaded from: classes.dex */
public class lc {
    public static Drawable EW(Context context, com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF oif) {
        if (context == null || oif == null) {
            return null;
        }
        return EW(context, (int) dZO.EW(context, oif.PS()), oif.Mw(), oif.MsH());
    }

    public static Drawable EW(Context context, int i, int i2, int i3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        if (context != null) {
            gradientDrawable.setStroke(i, i2);
        }
        gradientDrawable.setColor(i3);
        return gradientDrawable;
    }
}
