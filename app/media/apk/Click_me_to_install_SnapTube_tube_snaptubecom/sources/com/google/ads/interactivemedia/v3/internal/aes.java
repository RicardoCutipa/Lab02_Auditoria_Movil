package com.google.ads.interactivemedia.v3.internal;

import android.annotation.TargetApi;
import android.app.UiModeManager;
import android.content.Context;
import com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration;
/* loaded from: classes2.dex */
public final class aes {
    public static boolean a = false;

    @TargetApi(13)
    public static boolean a(Context context, TestingConfiguration testingConfiguration) {
        if (testingConfiguration != null && testingConfiguration.forceTvMode()) {
            return true;
        }
        UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
        if (uiModeManager != null && uiModeManager.getCurrentModeType() == 4) {
            return true;
        }
        return false;
    }
}
