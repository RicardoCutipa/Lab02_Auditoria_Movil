package com.bytedance.sdk.component.utils;

import java.util.List;
/* loaded from: classes.dex */
public class AJB {
    public static boolean EW(List<?> list) {
        if (list != null && list.size() != 0) {
            return false;
        }
        return true;
    }

    public static boolean NP(List<?> list) {
        if (!EW(list)) {
            return true;
        }
        return false;
    }
}
