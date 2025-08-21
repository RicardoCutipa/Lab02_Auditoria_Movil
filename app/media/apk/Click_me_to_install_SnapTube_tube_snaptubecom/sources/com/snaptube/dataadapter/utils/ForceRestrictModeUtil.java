package com.snaptube.dataadapter.utils;

import com.snaptube.dataadapter.youtube.Constants;
import java.net.URI;
import java.net.URISyntaxException;
/* loaded from: classes3.dex */
public class ForceRestrictModeUtil {
    private static String addForceRestrictModeToFullUrl(String str) throws URISyntaxException {
        String str2;
        URI uri = new URI(str);
        if (uri.getQuery() == null) {
            str2 = "force_restrict_mode=1";
        } else {
            str2 = uri.getQuery() + "&force_restrict_mode=1";
        }
        return new URI(uri.getScheme(), uri.getAuthority(), uri.getPath(), str2, uri.getFragment()).toString();
    }

    private static String addForceRestrictModeToRelativeUrl(String str) {
        if (str.indexOf(63) == -1) {
            return str + Constants.QUERY_FORCE_RESTRICT_MODE;
        }
        return str + "&force_restrict_mode=1";
    }

    public static String buildLoadMoreUrl(String str, boolean z) {
        if (z) {
            try {
                if (str.startsWith("/")) {
                    return addForceRestrictModeToRelativeUrl(str);
                }
                return addForceRestrictModeToFullUrl(str);
            } catch (Exception unused) {
                return str;
            }
        }
        return str;
    }
}
