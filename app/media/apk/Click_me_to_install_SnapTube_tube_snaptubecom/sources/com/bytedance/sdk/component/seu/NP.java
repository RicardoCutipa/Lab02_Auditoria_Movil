package com.bytedance.sdk.component.seu;

import com.bytedance.sdk.component.utils.ypP;
import java.util.List;
import java.util.regex.Pattern;
/* loaded from: classes.dex */
public class NP {
    public static boolean EW(List<String> list, String str) {
        if (list != null && !list.isEmpty()) {
            for (String str2 : list) {
                try {
                } catch (Throwable th) {
                    ypP.NP(th.toString());
                }
                if (Pattern.matches(str2, str)) {
                    return true;
                }
            }
        }
        return false;
    }
}
