package io.intercom.android.sdk.conversation.composer;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import io.intercom.android.sdk.R;
import o.hw1;
/* loaded from: classes5.dex */
public class InputDrawableManager {
    private static final int[][] STATES = {new int[]{16842919}, new int[]{16842913}, new int[0]};
    private final ColorStateList colorStateList;

    public InputDrawableManager(Context context, @ColorInt int i) {
        this.colorStateList = new ColorStateList(STATES, new int[]{i, i, ContextCompat.getColor(context, R.color.intercom_input_default_color)});
    }

    public Drawable createDrawable(Context context, @DrawableRes int i) {
        Drawable r = hw1.r(ContextCompat.getDrawable(context, i));
        hw1.o(r, this.colorStateList);
        return r;
    }
}
