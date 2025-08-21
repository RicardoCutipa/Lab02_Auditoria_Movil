package com.intercom.composer;

import android.annotation.TargetApi;
import android.view.Window;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
/* loaded from: classes2.dex */
public class WindowUtil {
    @TargetApi(19)
    public static void setFullscreenWindow(Window window, @ColorRes int i) {
        window.getDecorView().setSystemUiVisibility(1280);
        setStatusBarColorRes(window, i);
    }

    @TargetApi(21)
    private static void setStatusBarColor(@NonNull Window window, @ColorInt int i) {
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(i);
    }

    @TargetApi(21)
    private static void setStatusBarColorRes(@NonNull Window window, @ColorRes int i) {
        setStatusBarColor(window, ContextCompat.getColor(window.getContext(), i));
    }
}
