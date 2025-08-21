package com.google.android.exoplayer2.text.webvtt;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.text.webvtt.WebvttCue;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o.em5;
import o.ga4;
import o.i09;
import o.ju;
import o.ni8;
/* loaded from: classes2.dex */
public final class b {
    public static final Pattern b = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");
    public static final Pattern c = Pattern.compile("(\\S+?):(\\S+)");
    public final StringBuilder a = new StringBuilder();

    /* loaded from: classes2.dex */
    public static final class a {
        public static final String[] e = new String[0];
        public final String a;
        public final int b;
        public final String c;
        public final String[] d;

        public a(String str, int i, String str2, String[] strArr) {
            this.b = i;
            this.a = str;
            this.c = str2;
            this.d = strArr;
        }

        public static a a(String str, int i) {
            String str2;
            String[] strArr;
            String trim = str.trim();
            ju.a(!trim.isEmpty());
            int indexOf = trim.indexOf(" ");
            if (indexOf == -1) {
                str2 = "";
            } else {
                String trim2 = trim.substring(indexOf).trim();
                trim = trim.substring(0, indexOf);
                str2 = trim2;
            }
            String[] J0 = ni8.J0(trim, "\\.");
            String str3 = J0[0];
            if (J0.length > 1) {
                strArr = (String[]) ni8.y0(J0, 1, J0.length);
            } else {
                strArr = e;
            }
            return new a(str3, i, str2, strArr);
        }

        public static a b() {
            return new a("", 0, "", new String[0]);
        }
    }

    /* renamed from: com.google.android.exoplayer2.text.webvtt.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0223b implements Comparable {
        public final int a;
        public final WebvttCssStyle b;

        public C0223b(int i, WebvttCssStyle webvttCssStyle) {
            this.a = i;
            this.b = webvttCssStyle;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(C0223b c0223b) {
            return this.a - c0223b.a;
        }
    }

    public static void a(String str, SpannableStringBuilder spannableStringBuilder) {
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case 3309:
                if (str.equals("gt")) {
                    c2 = 0;
                    break;
                }
                break;
            case 3464:
                if (str.equals("lt")) {
                    c2 = 1;
                    break;
                }
                break;
            case 96708:
                if (str.equals("amp")) {
                    c2 = 2;
                    break;
                }
                break;
            case 3374865:
                if (str.equals("nbsp")) {
                    c2 = 3;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                spannableStringBuilder.append('>');
                return;
            case 1:
                spannableStringBuilder.append('<');
                return;
            case 2:
                spannableStringBuilder.append('&');
                return;
            case 3:
                spannableStringBuilder.append(' ');
                return;
            default:
                ga4.i("WebvttCueParser", "ignoring unsupported entity: '&" + str + ";'");
                return;
        }
    }

    public static void b(String str, a aVar, SpannableStringBuilder spannableStringBuilder, List list, List list2) {
        int i = aVar.b;
        int length = spannableStringBuilder.length();
        String str2 = aVar.a;
        str2.hashCode();
        char c2 = 65535;
        switch (str2.hashCode()) {
            case 0:
                if (str2.equals("")) {
                    c2 = 0;
                    break;
                }
                break;
            case 98:
                if (str2.equals("b")) {
                    c2 = 1;
                    break;
                }
                break;
            case 99:
                if (str2.equals(com.snaptube.player_guide.c.a)) {
                    c2 = 2;
                    break;
                }
                break;
            case 105:
                if (str2.equals("i")) {
                    c2 = 3;
                    break;
                }
                break;
            case 117:
                if (str2.equals("u")) {
                    c2 = 4;
                    break;
                }
                break;
            case 118:
                if (str2.equals("v")) {
                    c2 = 5;
                    break;
                }
                break;
            case 3314158:
                if (str2.equals(GuardianManager.LANG)) {
                    c2 = 6;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
            case 2:
            case 5:
            case 6:
                break;
            case 1:
                spannableStringBuilder.setSpan(new StyleSpan(1), i, length, 33);
                break;
            case 3:
                spannableStringBuilder.setSpan(new StyleSpan(2), i, length, 33);
                break;
            case 4:
                spannableStringBuilder.setSpan(new UnderlineSpan(), i, length, 33);
                break;
            default:
                return;
        }
        list2.clear();
        e(list, str, aVar, list2);
        int size = list2.size();
        for (int i2 = 0; i2 < size; i2++) {
            c(spannableStringBuilder, ((C0223b) list2.get(i2)).b, i, length);
        }
    }

    public static void c(SpannableStringBuilder spannableStringBuilder, WebvttCssStyle webvttCssStyle, int i, int i2) {
        if (webvttCssStyle == null) {
            return;
        }
        if (webvttCssStyle.g() != -1) {
            spannableStringBuilder.setSpan(new StyleSpan(webvttCssStyle.g()), i, i2, 33);
        }
        if (webvttCssStyle.k()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (webvttCssStyle.l()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (webvttCssStyle.j()) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(webvttCssStyle.b()), i, i2, 33);
        }
        if (webvttCssStyle.i()) {
            spannableStringBuilder.setSpan(new BackgroundColorSpan(webvttCssStyle.a()), i, i2, 33);
        }
        if (webvttCssStyle.c() != null) {
            spannableStringBuilder.setSpan(new TypefaceSpan(webvttCssStyle.c()), i, i2, 33);
        }
        Layout.Alignment h = webvttCssStyle.h();
        if (h != null) {
            spannableStringBuilder.setSpan(new AlignmentSpan.Standard(h), i, i2, 33);
        }
        int e = webvttCssStyle.e();
        if (e != 1) {
            if (e != 2) {
                if (e == 3) {
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(webvttCssStyle.d() / 100.0f), i, i2, 33);
                    return;
                }
                return;
            }
            spannableStringBuilder.setSpan(new RelativeSizeSpan(webvttCssStyle.d()), i, i2, 33);
            return;
        }
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) webvttCssStyle.d(), true), i, i2, 33);
    }

    public static int d(String str, int i) {
        int indexOf = str.indexOf(62, i);
        if (indexOf == -1) {
            return str.length();
        }
        return indexOf + 1;
    }

    public static void e(List list, String str, a aVar, List list2) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            WebvttCssStyle webvttCssStyle = (WebvttCssStyle) list.get(i);
            int f = webvttCssStyle.f(str, aVar.a, aVar.d, aVar.c);
            if (f > 0) {
                list2.add(new C0223b(f, webvttCssStyle));
            }
        }
        Collections.sort(list2);
    }

    public static String f(String str) {
        String trim = str.trim();
        ju.a(!trim.isEmpty());
        return ni8.K0(trim, "[ \\.]")[0];
    }

    public static boolean g(String str) {
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case 98:
                if (str.equals("b")) {
                    c2 = 0;
                    break;
                }
                break;
            case 99:
                if (str.equals(com.snaptube.player_guide.c.a)) {
                    c2 = 1;
                    break;
                }
                break;
            case 105:
                if (str.equals("i")) {
                    c2 = 2;
                    break;
                }
                break;
            case 117:
                if (str.equals("u")) {
                    c2 = 3;
                    break;
                }
                break;
            case 118:
                if (str.equals("v")) {
                    c2 = 4;
                    break;
                }
                break;
            case 3314158:
                if (str.equals(GuardianManager.LANG)) {
                    c2 = 5;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return true;
            default:
                return false;
        }
    }

    public static boolean h(String str, Matcher matcher, em5 em5Var, WebvttCue.Builder builder, StringBuilder sb, List list) {
        try {
            builder.n(i09.d(matcher.group(1))).h(i09.d(matcher.group(2)));
            j(matcher.group(3), builder);
            sb.setLength(0);
            String m = em5Var.m();
            while (!TextUtils.isEmpty(m)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(m.trim());
                m = em5Var.m();
            }
            k(str, sb.toString(), builder, list);
            return true;
        } catch (NumberFormatException unused) {
            ga4.i("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return false;
        }
    }

    public static void j(String str, WebvttCue.Builder builder) {
        Matcher matcher = c.matcher(str);
        while (matcher.find()) {
            String group = matcher.group(1);
            String group2 = matcher.group(2);
            try {
                if ("line".equals(group)) {
                    l(group2, builder);
                } else if ("align".equals(group)) {
                    builder.p(o(group2));
                } else if ("position".equals(group)) {
                    n(group2, builder);
                } else if (Format.Fields.SIZE.equals(group)) {
                    builder.q(i09.c(group2));
                } else {
                    ga4.i("WebvttCueParser", "Unknown cue setting " + group + ":" + group2);
                }
            } catch (NumberFormatException unused) {
                ga4.i("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    public static void k(String str, String str2, WebvttCue.Builder builder, List list) {
        boolean z;
        boolean z2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < str2.length()) {
            char charAt = str2.charAt(i);
            if (charAt != '&') {
                if (charAt != '<') {
                    spannableStringBuilder.append(charAt);
                    i++;
                } else {
                    int i2 = i + 1;
                    if (i2 < str2.length()) {
                        int i3 = 1;
                        if (str2.charAt(i2) == '/') {
                            z = true;
                        } else {
                            z = false;
                        }
                        i2 = d(str2, i2);
                        int i4 = i2 - 2;
                        if (str2.charAt(i4) == '/') {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z) {
                            i3 = 2;
                        }
                        int i5 = i + i3;
                        if (!z2) {
                            i4 = i2 - 1;
                        }
                        String substring = str2.substring(i5, i4);
                        if (!substring.trim().isEmpty()) {
                            String f = f(substring);
                            if (g(f)) {
                                if (z) {
                                    while (!arrayDeque.isEmpty()) {
                                        a aVar = (a) arrayDeque.pop();
                                        b(str, aVar, spannableStringBuilder, list, arrayList);
                                        if (aVar.a.equals(f)) {
                                            break;
                                        }
                                    }
                                } else if (!z2) {
                                    arrayDeque.push(a.a(substring, spannableStringBuilder.length()));
                                }
                            }
                        }
                    }
                    i = i2;
                }
            } else {
                i++;
                int indexOf = str2.indexOf(59, i);
                int indexOf2 = str2.indexOf(32, i);
                if (indexOf == -1) {
                    indexOf = indexOf2;
                } else if (indexOf2 != -1) {
                    indexOf = Math.min(indexOf, indexOf2);
                }
                if (indexOf != -1) {
                    a(str2.substring(i, indexOf), spannableStringBuilder);
                    if (indexOf == indexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i = indexOf + 1;
                } else {
                    spannableStringBuilder.append(charAt);
                }
            }
        }
        while (!arrayDeque.isEmpty()) {
            b(str, (a) arrayDeque.pop(), spannableStringBuilder, list, arrayList);
        }
        b(str, a.b(), spannableStringBuilder, list, arrayList);
        builder.o(spannableStringBuilder);
    }

    public static void l(String str, WebvttCue.Builder builder) {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            builder.j(m(str.substring(indexOf + 1)));
            str = str.substring(0, indexOf);
        }
        if (str.endsWith("%")) {
            builder.i(i09.c(str)).k(0);
            return;
        }
        int parseInt = Integer.parseInt(str);
        if (parseInt < 0) {
            parseInt--;
        }
        builder.i(parseInt).k(1);
    }

    public static int m(String str) {
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1074341483:
                if (str.equals("middle")) {
                    c2 = 1;
                    break;
                }
                break;
            case 100571:
                if (str.equals(TtmlNode.END)) {
                    c2 = 2;
                    break;
                }
                break;
            case 109757538:
                if (str.equals("start")) {
                    c2 = 3;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 0;
            default:
                ga4.i("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    public static void n(String str, WebvttCue.Builder builder) {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            builder.m(m(str.substring(indexOf + 1)));
            str = str.substring(0, indexOf);
        }
        builder.l(i09.c(str));
    }

    public static int o(String str) {
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1074341483:
                if (str.equals("middle")) {
                    c2 = 1;
                    break;
                }
                break;
            case 100571:
                if (str.equals(TtmlNode.END)) {
                    c2 = 2;
                    break;
                }
                break;
            case 3317767:
                if (str.equals("left")) {
                    c2 = 3;
                    break;
                }
                break;
            case 108511772:
                if (str.equals("right")) {
                    c2 = 4;
                    break;
                }
                break;
            case 109757538:
                if (str.equals("start")) {
                    c2 = 5;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 1;
            default:
                ga4.i("WebvttCueParser", "Invalid alignment value: " + str);
                return 2;
        }
    }

    public boolean i(em5 em5Var, WebvttCue.Builder builder, List list) {
        String m = em5Var.m();
        if (m == null) {
            return false;
        }
        Pattern pattern = b;
        Matcher matcher = pattern.matcher(m);
        if (matcher.matches()) {
            return h(null, matcher, em5Var, builder, this.a, list);
        }
        String m2 = em5Var.m();
        if (m2 == null) {
            return false;
        }
        Matcher matcher2 = pattern.matcher(m2);
        if (!matcher2.matches()) {
            return false;
        }
        return h(m.trim(), matcher2, em5Var, builder, this.a, list);
    }
}
