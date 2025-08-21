package com.snaptube.premium.views;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.snaptube.premium.R;
import o.ik3;
import o.r26;
/* loaded from: classes4.dex */
public class SettingCompatSvgPreference extends CompatSvgPreference {
    public SettingCompatSvgPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // com.snaptube.premium.views.CompatSvgPreference, androidx.preference.Preference
    public void P(r26 r26Var) {
        super.P(r26Var);
        if (Build.VERSION.SDK_INT < 24) {
            ImageView imageView = (ImageView) r26Var.O(16908294);
            if (imageView instanceof AppCompatImageView) {
                ik3.b(imageView, this.M, R.color.content_soft);
            }
        }
    }

    public SettingCompatSvgPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public SettingCompatSvgPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SettingCompatSvgPreference(Context context) {
        this(context, null);
    }
}
