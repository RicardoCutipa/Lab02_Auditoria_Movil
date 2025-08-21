package com.pgl.ssdk;
/* loaded from: classes3.dex */
public class l0 {
    public static int a = -1;

    public static void a(int i) {
        a = i;
    }

    public static String b() {
        int i = a;
        if (i != 0) {
            if (i != 1) {
                return "";
            }
            return "https://ssdk-va.pangle.io/ssdk/sd/token";
        }
        return "https://ssdk-sg.pangle.io/ssdk/sd/token";
    }

    public static String a() {
        int i = a;
        return i != 0 ? i != 1 ? "" : "https://ssdk-va.pangle.io/ssdk/v2/r" : "https://ssdk-sg.pangle.io/ssdk/v2/r";
    }
}
