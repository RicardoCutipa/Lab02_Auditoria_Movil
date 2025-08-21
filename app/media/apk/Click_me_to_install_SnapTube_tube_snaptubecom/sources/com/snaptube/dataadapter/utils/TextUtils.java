package com.snaptube.dataadapter.utils;

import javax.annotation.Nullable;
@Deprecated
/* loaded from: classes3.dex */
public class TextUtils {
    private static final String NULL = "null";

    public static boolean isBlank(@Nullable String str) {
        if (str != null && !isEmpty(str.replaceAll(" ", ""))) {
            return false;
        }
        return true;
    }

    public static boolean isEmpty(@Nullable CharSequence charSequence) {
        if (charSequence != null && charSequence.length() != 0 && !NULL.contentEquals(charSequence)) {
            return false;
        }
        return true;
    }
}
