package com.snaptube.premium.search.plugin;

import android.text.TextUtils;
import net.pubnative.library.request.PubnativeRequest;
import o.g08;
/* loaded from: classes4.dex */
public class a {
    public static boolean a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        long b = g08.b(str2);
        if (b == -1) {
            return false;
        }
        if (TextUtils.equals(str, "short")) {
            if (b > 0 && b <= 240) {
                return true;
            }
            return false;
        } else if (TextUtils.equals(str, "medium")) {
            if (b > 240 && b <= 1200) {
                return true;
            }
            return false;
        } else if (!TextUtils.equals(str, PubnativeRequest.Parameters.LONG) || b > 1200) {
            return true;
        } else {
            return false;
        }
    }
}
