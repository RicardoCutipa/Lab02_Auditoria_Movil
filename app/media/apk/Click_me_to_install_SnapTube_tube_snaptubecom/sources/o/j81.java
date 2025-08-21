package o;

import android.text.TextUtils;
import com.google.android.exoplayer2.text.webvtt.WebvttCssStyle;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes2.dex */
public final class j81 {
    public static final Pattern c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    public final em5 a = new em5();
    public final StringBuilder b = new StringBuilder();

    public static boolean b(em5 em5Var) {
        int c2 = em5Var.c();
        int d = em5Var.d();
        byte[] bArr = em5Var.a;
        if (c2 + 2 <= d) {
            int i = c2 + 1;
            if (bArr[c2] == 47) {
                int i2 = c2 + 2;
                if (bArr[i] != 42) {
                    return false;
                }
                while (true) {
                    int i3 = i2 + 1;
                    if (i3 < d) {
                        if (((char) bArr[i2]) == '*' && ((char) bArr[i3]) == '/') {
                            i2 += 2;
                            d = i2;
                        } else {
                            i2 = i3;
                        }
                    } else {
                        em5Var.N(d - em5Var.c());
                        return true;
                    }
                }
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    public static boolean c(em5 em5Var) {
        char j = j(em5Var, em5Var.c());
        if (j != '\t' && j != '\n' && j != '\f' && j != '\r' && j != ' ') {
            return false;
        }
        em5Var.N(1);
        return true;
    }

    public static String e(em5 em5Var, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int c2 = em5Var.c();
        int d = em5Var.d();
        while (c2 < d && !z) {
            char c3 = (char) em5Var.a[c2];
            if ((c3 < 'A' || c3 > 'Z') && ((c3 < 'a' || c3 > 'z') && ((c3 < '0' || c3 > '9') && c3 != '#' && c3 != '-' && c3 != '.' && c3 != '_'))) {
                z = true;
            } else {
                c2++;
                sb.append(c3);
            }
        }
        em5Var.N(c2 - em5Var.c());
        return sb.toString();
    }

    public static String f(em5 em5Var, StringBuilder sb) {
        m(em5Var);
        if (em5Var.a() == 0) {
            return null;
        }
        String e = e(em5Var, sb);
        if (!"".equals(e)) {
            return e;
        }
        return "" + ((char) em5Var.z());
    }

    public static String g(em5 em5Var, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z = false;
        while (!z) {
            int c2 = em5Var.c();
            String f = f(em5Var, sb);
            if (f == null) {
                return null;
            }
            if (!"}".equals(f) && !";".equals(f)) {
                sb2.append(f);
            } else {
                em5Var.M(c2);
                z = true;
            }
        }
        return sb2.toString();
    }

    public static String h(em5 em5Var, StringBuilder sb) {
        String str;
        m(em5Var);
        if (em5Var.a() < 5 || !"::cue".equals(em5Var.w(5))) {
            return null;
        }
        int c2 = em5Var.c();
        String f = f(em5Var, sb);
        if (f == null) {
            return null;
        }
        if ("{".equals(f)) {
            em5Var.M(c2);
            return "";
        }
        if ("(".equals(f)) {
            str = k(em5Var);
        } else {
            str = null;
        }
        if (!")".equals(f(em5Var, sb))) {
            return null;
        }
        return str;
    }

    public static void i(em5 em5Var, WebvttCssStyle webvttCssStyle, StringBuilder sb) {
        m(em5Var);
        String e = e(em5Var, sb);
        if ("".equals(e) || !":".equals(f(em5Var, sb))) {
            return;
        }
        m(em5Var);
        String g = g(em5Var, sb);
        if (g != null && !"".equals(g)) {
            int c2 = em5Var.c();
            String f = f(em5Var, sb);
            if (!";".equals(f)) {
                if ("}".equals(f)) {
                    em5Var.M(c2);
                } else {
                    return;
                }
            }
            if (TtmlNode.ATTR_TTS_COLOR.equals(e)) {
                webvttCssStyle.p(fv0.c(g));
            } else if ("background-color".equals(e)) {
                webvttCssStyle.n(fv0.c(g));
            } else if ("text-decoration".equals(e)) {
                if (TtmlNode.UNDERLINE.equals(g)) {
                    webvttCssStyle.w(true);
                }
            } else if ("font-family".equals(e)) {
                webvttCssStyle.q(g);
            } else if ("font-weight".equals(e)) {
                if (TtmlNode.BOLD.equals(g)) {
                    webvttCssStyle.o(true);
                }
            } else if ("font-style".equals(e) && TtmlNode.ITALIC.equals(g)) {
                webvttCssStyle.r(true);
            }
        }
    }

    public static char j(em5 em5Var, int i) {
        return (char) em5Var.a[i];
    }

    public static String k(em5 em5Var) {
        int c2 = em5Var.c();
        int d = em5Var.d();
        boolean z = false;
        while (c2 < d && !z) {
            int i = c2 + 1;
            if (((char) em5Var.a[c2]) == ')') {
                z = true;
            } else {
                z = false;
            }
            c2 = i;
        }
        return em5Var.w((c2 - 1) - em5Var.c()).trim();
    }

    public static void l(em5 em5Var) {
        do {
        } while (!TextUtils.isEmpty(em5Var.m()));
    }

    public static void m(em5 em5Var) {
        while (true) {
            for (boolean z = true; em5Var.a() > 0 && z; z = false) {
                if (!c(em5Var) && !b(em5Var)) {
                }
            }
            return;
        }
    }

    public final void a(WebvttCssStyle webvttCssStyle, String str) {
        if ("".equals(str)) {
            return;
        }
        int indexOf = str.indexOf(91);
        if (indexOf != -1) {
            Matcher matcher = c.matcher(str.substring(indexOf));
            if (matcher.matches()) {
                webvttCssStyle.v(matcher.group(1));
            }
            str = str.substring(0, indexOf);
        }
        String[] J0 = ni8.J0(str, "\\.");
        String str2 = J0[0];
        int indexOf2 = str2.indexOf(35);
        if (indexOf2 != -1) {
            webvttCssStyle.u(str2.substring(0, indexOf2));
            webvttCssStyle.t(str2.substring(indexOf2 + 1));
        } else {
            webvttCssStyle.u(str2);
        }
        if (J0.length > 1) {
            webvttCssStyle.s((String[]) ni8.y0(J0, 1, J0.length));
        }
    }

    public List d(em5 em5Var) {
        boolean z;
        this.b.setLength(0);
        int c2 = em5Var.c();
        l(em5Var);
        this.a.K(em5Var.a, em5Var.c());
        this.a.M(c2);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String h = h(this.a, this.b);
            if (h != null) {
                if (!"{".equals(f(this.a, this.b))) {
                    return arrayList;
                }
                WebvttCssStyle webvttCssStyle = new WebvttCssStyle();
                a(webvttCssStyle, h);
                String str = null;
                boolean z2 = false;
                while (!z2) {
                    int c3 = this.a.c();
                    String f = f(this.a, this.b);
                    if (f != null && !"}".equals(f)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        this.a.M(c3);
                        i(this.a, webvttCssStyle, this.b);
                    }
                    str = f;
                    z2 = z;
                }
                if ("}".equals(str)) {
                    arrayList.add(webvttCssStyle);
                }
            } else {
                return arrayList;
            }
        }
    }
}
