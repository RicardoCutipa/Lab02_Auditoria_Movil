package com.mbridge.msdk.foundation.same.report.c;
/* loaded from: classes3.dex */
public class a {
    public static final String a = "a";
    private static a b;

    private a() {
    }

    public static a a() {
        if (b == null) {
            synchronized (a.class) {
                try {
                    if (b == null) {
                        b = new a();
                    }
                } finally {
                }
            }
        }
        return b;
    }
}
