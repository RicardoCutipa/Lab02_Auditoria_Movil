package com.snaptube.premium.search.plugin;
/* loaded from: classes4.dex */
public class b {
    public static long a(String str) {
        try {
            return Long.parseLong(str.replaceAll("[^0-9]", ""));
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static long b(String str) {
        try {
            return a(str);
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }
}
