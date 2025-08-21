package com.intercom.composer.input;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
/* loaded from: classes2.dex */
public class ResourceIconProvider implements IconProvider {
    @DrawableRes
    private final int resId;

    public ResourceIconProvider(@DrawableRes int i) {
        this.resId = i;
    }

    @Override // com.intercom.composer.input.IconProvider
    public Drawable getIconDrawable(String str, Context context) {
        return ContextCompat.getDrawable(context, this.resId);
    }
}
