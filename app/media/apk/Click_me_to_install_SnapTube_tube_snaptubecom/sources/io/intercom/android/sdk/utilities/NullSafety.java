package io.intercom.android.sdk.utilities;

import androidx.annotation.Nullable;
/* loaded from: classes5.dex */
public class NullSafety {
    public static boolean valueOrDefault(@Nullable Boolean bool, boolean z) {
        if (bool != null) {
            return bool.booleanValue();
        }
        return z;
    }

    public static String valueOrEmpty(@Nullable String str) {
        if (str == null) {
            return "";
        }
        return str;
    }
}
