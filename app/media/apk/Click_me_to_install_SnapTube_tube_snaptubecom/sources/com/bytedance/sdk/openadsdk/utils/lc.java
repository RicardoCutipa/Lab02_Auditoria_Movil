package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
/* loaded from: classes2.dex */
public class lc {

    /* loaded from: classes2.dex */
    public static class EW implements View.OnLayoutChangeListener {
        private final Drawable EW;
        private int NP;
        private int lc;

        public EW(Drawable drawable) {
            this.EW = drawable;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            int i9 = i3 - i;
            int i10 = i4 - i2;
            if (i9 == this.NP && i10 == this.lc) {
                return;
            }
            this.NP = i9;
            this.lc = i10;
            this.EW.setBounds(0, 0, i9, i10);
        }
    }

    public static void EW(ViewGroup viewGroup, com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        if (viewGroup == null || utC == null || TextUtils.isEmpty(utC.oPi())) {
            return;
        }
        try {
            int i = dms.nt;
            if (viewGroup.getTag(i) != null) {
                return;
            }
            viewGroup.setTag(i, Integer.valueOf(i));
            Drawable EW2 = EW(viewGroup.getResources(), utC);
            if (EW2 == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                viewGroup.setForeground(EW2);
                return;
            }
            viewGroup.getOverlay().add(EW2);
            viewGroup.addOnLayoutChangeListener(new EW(EW2));
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("add overlay fail", th.getMessage());
        }
    }

    public static void EW(Activity activity, com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        if (activity == null || utC == null || TextUtils.isEmpty(utC.oPi())) {
            return;
        }
        try {
            View decorView = activity.getWindow().getDecorView();
            int i = dms.nt;
            if (decorView.getTag(i) != null) {
                return;
            }
            activity.getWindow().getDecorView().setTag(i, Integer.valueOf(i));
            Drawable EW2 = EW(activity.getResources(), utC);
            if (EW2 == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                activity.getWindow().getDecorView().setForeground(EW2);
                return;
            }
            activity.getWindow().getDecorView().getOverlay().add(EW2);
            activity.getWindow().getDecorView().addOnLayoutChangeListener(new EW(EW2));
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("add overlay fail", th.getMessage());
        }
    }

    @Nullable
    private static Drawable EW(Resources resources, com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        try {
            String oPi = utC.oPi();
            if (TextUtils.isEmpty(oPi)) {
                return null;
            }
            byte[] decode = Base64.decode(oPi, 0);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, BitmapFactory.decodeByteArray(decode, 0, decode.length));
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            bitmapDrawable.setTileModeXY(tileMode, tileMode);
            bitmapDrawable.setTargetDensity(resources.getDisplayMetrics());
            return bitmapDrawable;
        } catch (Throwable unused) {
            return null;
        }
    }
}
