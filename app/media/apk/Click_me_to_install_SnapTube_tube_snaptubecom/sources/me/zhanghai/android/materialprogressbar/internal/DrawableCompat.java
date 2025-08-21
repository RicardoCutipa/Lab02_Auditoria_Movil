package me.zhanghai.android.materialprogressbar.internal;

import android.graphics.PorterDuff;
import androidx.annotation.Nullable;
/* loaded from: classes5.dex */
public class DrawableCompat {
    @Nullable
    public static PorterDuff.Mode parseTintMode(int i, @Nullable PorterDuff.Mode mode) {
        if (i != 3) {
            if (i != 5) {
                if (i != 9) {
                    switch (i) {
                        case 14:
                            return PorterDuff.Mode.MULTIPLY;
                        case 15:
                            return PorterDuff.Mode.SCREEN;
                        case 16:
                            return PorterDuff.Mode.ADD;
                        default:
                            return mode;
                    }
                }
                return PorterDuff.Mode.SRC_ATOP;
            }
            return PorterDuff.Mode.SRC_IN;
        }
        return PorterDuff.Mode.SRC_OVER;
    }
}
