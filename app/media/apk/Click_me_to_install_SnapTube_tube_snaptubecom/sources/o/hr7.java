package o;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.Cue;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes2.dex */
public final class hr7 extends sb7 {
    public static final Pattern q = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");
    public static final Pattern r = Pattern.compile("\\{\\\\.*?\\}");

    /* renamed from: o  reason: collision with root package name */
    public final StringBuilder f575o;
    public final ArrayList p;

    public hr7() {
        super("SubripDecoder");
        this.f575o = new StringBuilder();
        this.p = new ArrayList();
    }

    public static float y(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return 0.92f;
                }
                throw new IllegalArgumentException();
            }
            return 0.5f;
        }
        return 0.08f;
    }

    public static long z(Matcher matcher, int i) {
        long j;
        String group = matcher.group(i + 1);
        if (group != null) {
            j = Long.parseLong(group) * 3600000;
        } else {
            j = 0;
        }
        long parseLong = j + (Long.parseLong(matcher.group(i + 2)) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) + (Long.parseLong(matcher.group(i + 3)) * 1000);
        String group2 = matcher.group(i + 4);
        if (group2 != null) {
            parseLong += Long.parseLong(group2);
        }
        return parseLong * 1000;
    }

    public final String A(String str, ArrayList arrayList) {
        String trim = str.trim();
        StringBuilder sb = new StringBuilder(trim);
        Matcher matcher = r.matcher(trim);
        int i = 0;
        while (matcher.find()) {
            String group = matcher.group();
            arrayList.add(group);
            int start = matcher.start() - i;
            int length = group.length();
            sb.replace(start, start + length, "");
            i += length;
        }
        return sb.toString();
    }

    @Override // o.sb7
    public es7 v(byte[] bArr, int i, boolean z) {
        String str;
        ArrayList arrayList = new ArrayList();
        vb4 vb4Var = new vb4();
        em5 em5Var = new em5(bArr, i);
        while (true) {
            String m = em5Var.m();
            if (m == null) {
                break;
            } else if (m.length() != 0) {
                try {
                    Integer.parseInt(m);
                    String m2 = em5Var.m();
                    if (m2 == null) {
                        ga4.i("SubripDecoder", "Unexpected end");
                        break;
                    }
                    Matcher matcher = q.matcher(m2);
                    if (matcher.matches()) {
                        vb4Var.a(z(matcher, 1));
                        vb4Var.a(z(matcher, 6));
                        int i2 = 0;
                        this.f575o.setLength(0);
                        this.p.clear();
                        for (String m3 = em5Var.m(); !TextUtils.isEmpty(m3); m3 = em5Var.m()) {
                            if (this.f575o.length() > 0) {
                                this.f575o.append("<br>");
                            }
                            this.f575o.append(A(m3, this.p));
                        }
                        Spanned fromHtml = Html.fromHtml(this.f575o.toString());
                        while (true) {
                            if (i2 < this.p.size()) {
                                str = (String) this.p.get(i2);
                                if (str.matches("\\{\\\\an[1-9]\\}")) {
                                    break;
                                }
                                i2++;
                            } else {
                                str = null;
                                break;
                            }
                        }
                        arrayList.add(x(fromHtml, str));
                        arrayList.add(Cue.f217o);
                    } else {
                        ga4.i("SubripDecoder", "Skipping invalid timing: " + m2);
                    }
                } catch (NumberFormatException unused) {
                    ga4.i("SubripDecoder", "Skipping invalid index: " + m);
                }
            }
        }
        Cue[] cueArr = new Cue[arrayList.size()];
        arrayList.toArray(cueArr);
        return new ir7(cueArr, vb4Var.d());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final Cue x(Spanned spanned, String str) {
        char c;
        int i;
        char c2;
        int i2;
        if (str == null) {
            return new Cue(spanned);
        }
        switch (str.hashCode()) {
            case -685620710:
                if (str.equals("{\\an1}")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -685620679:
                if (str.equals("{\\an2}")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -685620648:
                if (str.equals("{\\an3}")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -685620617:
                if (str.equals("{\\an4}")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -685620586:
                if (str.equals("{\\an5}")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case -685620555:
                if (str.equals("{\\an6}")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -685620524:
                if (str.equals("{\\an7}")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -685620493:
                if (str.equals("{\\an8}")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case -685620462:
                if (str.equals("{\\an9}")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c != 0 && c != 1 && c != 2) {
            if (c != 3 && c != 4 && c != 5) {
                i = 1;
            } else {
                i = 2;
            }
        } else {
            i = 0;
        }
        switch (str.hashCode()) {
            case -685620710:
                if (str.equals("{\\an1}")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case -685620679:
                if (str.equals("{\\an2}")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case -685620648:
                if (str.equals("{\\an3}")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case -685620617:
                if (str.equals("{\\an4}")) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            case -685620586:
                if (str.equals("{\\an5}")) {
                    c2 = 7;
                    break;
                }
                c2 = 65535;
                break;
            case -685620555:
                if (str.equals("{\\an6}")) {
                    c2 = '\b';
                    break;
                }
                c2 = 65535;
                break;
            case -685620524:
                if (str.equals("{\\an7}")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case -685620493:
                if (str.equals("{\\an8}")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case -685620462:
                if (str.equals("{\\an9}")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (c2 != 0 && c2 != 1 && c2 != 2) {
            if (c2 != 3 && c2 != 4 && c2 != 5) {
                i2 = 1;
            } else {
                i2 = 0;
            }
        } else {
            i2 = 2;
        }
        return new Cue(spanned, null, y(i2), 0, i2, y(i), i, -3.4028235E38f);
    }
}
