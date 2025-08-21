package com.intercom.composer.input;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.annotation.ColorRes;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import com.intercom.composer.R;
import com.intercom.composer.input.InputFragment;
/* loaded from: classes2.dex */
public abstract class Input<T extends InputFragment> {
    private String fragmentTag;
    private final IconProvider iconProvider;
    private final String uniqueIdentifier;

    public Input(String str, IconProvider iconProvider) {
        this.uniqueIdentifier = str;
        this.iconProvider = iconProvider;
        if (!TextUtils.isEmpty(str)) {
            return;
        }
        throw new IllegalArgumentException("Inputs must have a non-empty unique identifier.");
    }

    public abstract T createFragment();

    @Nullable
    public T findFragment(FragmentManager fragmentManager) {
        return (T) fragmentManager.findFragmentByTag(this.fragmentTag);
    }

    @ColorRes
    public int getBackgroundColor() {
        return R.color.intercom_composer_white;
    }

    @ColorRes
    public int getBorderColor() {
        return R.color.intercom_composer_border;
    }

    public Drawable getIconDrawable(Context context) {
        return this.iconProvider.getIconDrawable(this.uniqueIdentifier, context);
    }

    public String getUniqueIdentifier() {
        return this.uniqueIdentifier;
    }

    public void setFragmentTag(String str) {
        this.fragmentTag = str;
    }
}
