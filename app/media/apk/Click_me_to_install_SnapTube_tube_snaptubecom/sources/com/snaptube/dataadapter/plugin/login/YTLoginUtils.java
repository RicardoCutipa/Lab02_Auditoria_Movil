package com.snaptube.dataadapter.plugin.login;

import android.text.TextUtils;
import android.webkit.CookieManager;
import com.snaptube.dataadapter.youtube.Constants;
/* loaded from: classes3.dex */
public class YTLoginUtils {
    private static final String[] YT_COOKIE_KEYS = {"YTC", "GPS", "VISITOR_INFO1_LIVE", Constants.YOUTUBE_PREF_COOKIE_KEY, "LOGIN_INFO"};
    private static final String YT_HOST = "https://youtube.com";
    private static final int YT_LOGIN_INFO_MIN_LENGTH = 10;
    private static final String YT_URL_SCHEME = "(https?://)?(www\\.|m.)?youtube.com.*";

    public static void clearYTSignInCookies() {
        String[] strArr;
        CookieManager cookieManager = CookieManager.getInstance();
        for (String str : YT_COOKIE_KEYS) {
            cookieManager.setCookie(YT_HOST, str + "=");
            flushCookie();
        }
    }

    public static void flushCookie() {
        CookieManager.getInstance().flush();
    }

    public static String getYTLoginInfo() {
        return getYTLoginInfo(CookieManager.getInstance().getCookie(YT_HOST));
    }

    public static boolean isYTLogin() {
        try {
            return isYTLogin(CookieManager.getInstance().getCookie(YT_HOST));
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean isYoutubeUrl(String str) {
        if (!TextUtils.isEmpty(str) && str.matches(YT_URL_SCHEME)) {
            return true;
        }
        return false;
    }

    private static String getYTLoginInfo(String str) {
        String str2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (String str3 : str.split(";")) {
            String[] split = str3.trim().split("=", 2);
            if (split.length >= 2 && "LOGIN_INFO".equals(split[0])) {
                str2 = split[1];
            }
        }
        return str2;
    }

    private static boolean isYTLogin(String str) {
        String yTLoginInfo = getYTLoginInfo(str);
        return !TextUtils.isEmpty(yTLoginInfo) && yTLoginInfo.length() > 10;
    }
}
