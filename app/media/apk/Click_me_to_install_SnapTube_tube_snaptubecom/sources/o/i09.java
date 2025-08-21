package o;

import com.google.android.exoplayer2.ParserException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes2.dex */
public abstract class i09 {
    public static final Pattern a = Pattern.compile("^NOTE([ \t].*)?$");

    public static Matcher a(em5 em5Var) {
        String m;
        while (true) {
            String m2 = em5Var.m();
            if (m2 != null) {
                if (a.matcher(m2).matches()) {
                    do {
                        m = em5Var.m();
                        if (m != null) {
                        }
                    } while (!m.isEmpty());
                } else {
                    Matcher matcher = com.google.android.exoplayer2.text.webvtt.b.b.matcher(m2);
                    if (matcher.matches()) {
                        return matcher;
                    }
                }
            } else {
                return null;
            }
        }
    }

    public static boolean b(em5 em5Var) {
        String m = em5Var.m();
        if (m != null && m.startsWith("WEBVTT")) {
            return true;
        }
        return false;
    }

    public static float c(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long d(String str) {
        String[] K0 = ni8.K0(str, "\\.");
        long j = 0;
        for (String str2 : ni8.J0(K0[0], ":")) {
            j = (j * 60) + Long.parseLong(str2);
        }
        long j2 = j * 1000;
        if (K0.length == 2) {
            j2 += Long.parseLong(K0[1]);
        }
        return j2 * 1000;
    }

    public static void e(em5 em5Var) {
        int c = em5Var.c();
        if (b(em5Var)) {
            return;
        }
        em5Var.M(c);
        throw new ParserException("Expected WEBVTT. Got " + em5Var.m());
    }
}
