package com.google.ads.interactivemedia.v3.internal;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes2.dex */
public final class rd {
    private static final Pattern a = Pattern.compile("^NOTE(( |\t).*)?$");

    public static void a(ut utVar) throws ca {
        int d = utVar.d();
        if (b(utVar)) {
            return;
        }
        utVar.c(d);
        String valueOf = String.valueOf(utVar.s());
        throw new ca(valueOf.length() != 0 ? "Expected WEBVTT. Got ".concat(valueOf) : new String("Expected WEBVTT. Got "));
    }

    public static boolean b(ut utVar) {
        String s = utVar.s();
        if (s != null && s.startsWith("WEBVTT")) {
            return true;
        }
        return false;
    }

    public static Matcher c(ut utVar) {
        String s;
        while (true) {
            String s2 = utVar.s();
            if (s2 != null) {
                if (a.matcher(s2).matches()) {
                    do {
                        s = utVar.s();
                        if (s != null) {
                        }
                    } while (!s.isEmpty());
                } else {
                    Matcher matcher = rc.a.matcher(s2);
                    if (matcher.matches()) {
                        return matcher;
                    }
                }
            } else {
                return null;
            }
        }
    }

    public static long a(String str) throws NumberFormatException {
        String[] b = vf.b(str, "\\.");
        long j = 0;
        for (String str2 : vf.a(b[0], ":")) {
            j = (j * 60) + Long.parseLong(str2);
        }
        long j2 = j * 1000;
        if (b.length == 2) {
            j2 += Long.parseLong(b[1]);
        }
        return j2 * 1000;
    }
}
