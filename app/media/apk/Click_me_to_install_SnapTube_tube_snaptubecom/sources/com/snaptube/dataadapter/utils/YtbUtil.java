package com.snaptube.dataadapter.utils;

import com.snaptube.dataadapter.youtube.Constants;
import java.util.List;
import o.m73;
/* loaded from: classes3.dex */
public class YtbUtil {
    public static final String YOUTUBE_COM = "youtube.com";
    public static final String YOUTU_BE = "youtu.be";

    private static boolean hostHasSuffix(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            if (!str.equals(str2)) {
                if (str.endsWith("." + str2)) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean isMusicUrl(String str) {
        return Constants.MUSIC_HOST.equals(m73.m(str).i());
    }

    public static String parseYoutubeVideoId(String str) {
        m73 m = m73.m(str);
        if (m == null) {
            return null;
        }
        if (hostHasSuffix(m.i(), YOUTUBE_COM)) {
            String q = m.q("v");
            if (!TextUtils.isEmpty(q)) {
                return q;
            }
            List n = m.n();
            String str2 = (String) n.get(0);
            if ("watch".equals(str2)) {
                return m.q("v");
            }
            if ("embed".equals(str2) || "shorts".equals(str2) || "live".equals(str2)) {
                if (n.size() < 2) {
                    return null;
                }
                return (String) n.get(1);
            }
        }
        if (!hostHasSuffix(m.i(), YOUTU_BE)) {
            return null;
        }
        List n2 = m.n();
        if (n2.size() != 1) {
            return null;
        }
        return (String) n2.get(0);
    }
}
