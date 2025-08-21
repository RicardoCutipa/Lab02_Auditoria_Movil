package o;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
@SuppressLint({"RestrictedAPI"})
/* loaded from: classes.dex */
public abstract class ln {
    public static ColorStateList a(@NonNull Context context, @ColorRes int i) {
        return ContextCompat.getColorStateList(context, i);
    }

    @Nullable
    public static Drawable b(@NonNull Context context, @DrawableRes int i) {
        return wj6.h().j(context, i);
    }
}
