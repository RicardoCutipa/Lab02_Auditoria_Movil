package com.snaptube.dataadapter.utils;

import com.snaptube.dataadapter.youtube.Constants;
import java.util.List;
import javax.annotation.Nullable;
import o.p51;
/* loaded from: classes3.dex */
public class CookieUtil {
    @Nullable
    public static String buildPrefValue(p51 p51Var, boolean z) {
        if (p51Var == null) {
            return null;
        }
        String o2 = p51Var.o();
        if (o2 != null && !o2.trim().isEmpty()) {
            String replaceAll = o2.replaceAll("(^|&)(f2=\\w+)&?", "").replaceAll("&+$", "");
            if (z) {
                if (replaceAll.isEmpty()) {
                    return Constants.YOUTUBE_PREF_COOKIE_SAFETY_MODE;
                }
                return replaceAll + "&f2=8000000";
            }
            return replaceAll;
        } else if (z) {
            return Constants.YOUTUBE_PREF_COOKIE_SAFETY_MODE;
        } else {
            return "";
        }
    }

    @Nullable
    public static p51 findCookieByName(List<p51> list, String str) {
        for (p51 p51Var : list) {
            if (p51Var.i().equals(str)) {
                return p51Var;
            }
        }
        return null;
    }

    @Nullable
    public static p51 getPrefCookie(List<p51> list) {
        p51 p51Var = null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        p51 findCookieByName = findCookieByName(list, Constants.YOUTUBE_PREF_COOKIE_KEY);
        if (findCookieByName != null) {
            return findCookieByName;
        }
        for (p51 p51Var2 : list) {
            if (p51Var == null || p51Var2.f() > p51Var.f()) {
                p51Var = p51Var2;
            }
        }
        return new p51.a().b(p51Var.e()).d(p51Var.f()).g(Constants.YOUTUBE_PREF_COOKIE_KEY).h("/").j("").a();
    }
}
