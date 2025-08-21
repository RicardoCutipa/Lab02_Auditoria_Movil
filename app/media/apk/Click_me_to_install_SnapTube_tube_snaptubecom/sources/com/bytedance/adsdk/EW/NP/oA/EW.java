package com.bytedance.adsdk.EW.NP.oA;
/* loaded from: classes.dex */
public class EW {
    public static boolean EW(char c) {
        return c == ' ';
    }

    public static boolean NP(char c) {
        if (c < 'A' || c > 'Z') {
            return c >= 'a' && c <= 'z';
        }
        return true;
    }

    public static boolean Zd(char c) {
        return '+' == c || '-' == c || '*' == c || '/' == c || '%' == c || '=' == c || '>' == c || '<' == c || '!' == c || '&' == c || '|' == c || '?' == c || ':' == c;
    }

    public static boolean lc(char c) {
        return c >= '0' && c <= '9';
    }
}
