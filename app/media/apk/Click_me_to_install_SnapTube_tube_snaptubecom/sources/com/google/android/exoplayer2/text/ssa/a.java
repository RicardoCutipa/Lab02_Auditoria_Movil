package com.google.android.exoplayer2.text.ssa;

import android.graphics.PointF;
import android.text.Layout;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.ssa.SsaStyle;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.em5;
import o.es7;
import o.ga4;
import o.im7;
import o.jm7;
import o.ju;
import o.ni8;
import o.sb7;
/* loaded from: classes2.dex */
public final class a extends sb7 {
    public static final Pattern t = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* renamed from: o  reason: collision with root package name */
    public final boolean f218o;
    public final im7 p;
    public Map q;
    public float r;
    public float s;

    public a() {
        this(null);
    }

    public static Map E(em5 em5Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        SsaStyle.a aVar = null;
        while (true) {
            String m = em5Var.m();
            if (m == null || (em5Var.a() != 0 && em5Var.f() == 91)) {
                break;
            } else if (m.startsWith("Format:")) {
                aVar = SsaStyle.a.a(m);
            } else if (m.startsWith("Style:")) {
                if (aVar == null) {
                    ga4.i("SsaDecoder", "Skipping 'Style:' line before 'Format:' line: " + m);
                } else {
                    SsaStyle b = SsaStyle.b(m, aVar);
                    if (b != null) {
                        linkedHashMap.put(b.a, b);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static long F(String str) {
        Matcher matcher = t.matcher(str.trim());
        if (!matcher.matches()) {
            return C.TIME_UNSET;
        }
        return (Long.parseLong((String) ni8.j(matcher.group(1))) * 3600000000L) + (Long.parseLong((String) ni8.j(matcher.group(2))) * 60000000) + (Long.parseLong((String) ni8.j(matcher.group(3))) * 1000000) + (Long.parseLong((String) ni8.j(matcher.group(4))) * 10000);
    }

    public static int G(int i) {
        switch (i) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                ga4.i("SsaDecoder", "Unknown alignment: " + i);
                return Integer.MIN_VALUE;
            case 1:
            case 2:
            case 3:
                return 2;
            case 4:
            case 5:
            case 6:
                return 1;
            case 7:
            case 8:
            case 9:
                return 0;
        }
    }

    public static int H(int i) {
        switch (i) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                ga4.i("SsaDecoder", "Unknown alignment: " + i);
                return Integer.MIN_VALUE;
            case 1:
            case 4:
            case 7:
                return 0;
            case 2:
            case 5:
            case 8:
                return 1;
            case 3:
            case 6:
            case 9:
                return 2;
        }
    }

    public static Layout.Alignment I(int i) {
        switch (i) {
            case -1:
                return null;
            case 0:
            default:
                ga4.i("SsaDecoder", "Unknown alignment: " + i);
                return null;
            case 1:
            case 4:
            case 7:
                return Layout.Alignment.ALIGN_NORMAL;
            case 2:
            case 5:
            case 8:
                return Layout.Alignment.ALIGN_CENTER;
            case 3:
            case 6:
            case 9:
                return Layout.Alignment.ALIGN_OPPOSITE;
        }
    }

    public static int x(long j, List list, List list2) {
        int i;
        ArrayList arrayList;
        int size = list.size() - 1;
        while (true) {
            if (size >= 0) {
                if (((Long) list.get(size)).longValue() == j) {
                    return size;
                }
                if (((Long) list.get(size)).longValue() < j) {
                    i = size + 1;
                    break;
                }
                size--;
            } else {
                i = 0;
                break;
            }
        }
        list.add(i, Long.valueOf(j));
        if (i == 0) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList((Collection) list2.get(i - 1));
        }
        list2.add(i, arrayList);
        return i;
    }

    public static float y(int i) {
        if (i != 0) {
            if (i != 1) {
                return i != 2 ? -3.4028235E38f : 0.95f;
            }
            return 0.5f;
        }
        return 0.05f;
    }

    public static Cue z(String str, SsaStyle ssaStyle, SsaStyle.b bVar, float f, float f2) {
        float y;
        float y2;
        int i = bVar.a;
        if (i == -1) {
            if (ssaStyle != null) {
                i = ssaStyle.b;
            } else {
                i = -1;
            }
        }
        int H = H(i);
        int G = G(i);
        PointF pointF = bVar.b;
        if (pointF != null && f2 != -3.4028235E38f && f != -3.4028235E38f) {
            y2 = pointF.y / f2;
            y = pointF.x / f;
        } else {
            y = y(H);
            y2 = y(G);
        }
        return new Cue(str, I(i), y2, 0, G, y, H, -3.4028235E38f);
    }

    public final void A(String str, im7 im7Var, List list, List list2) {
        SsaStyle ssaStyle;
        int i;
        ju.a(str.startsWith("Dialogue:"));
        String[] split = str.substring(9).split(RequestTimeModel.DELIMITER, im7Var.e);
        if (split.length != im7Var.e) {
            ga4.i("SsaDecoder", "Skipping dialogue line with fewer columns than format: " + str);
            return;
        }
        long F = F(split[im7Var.a]);
        if (F == C.TIME_UNSET) {
            ga4.i("SsaDecoder", "Skipping invalid timing: " + str);
            return;
        }
        long F2 = F(split[im7Var.b]);
        if (F2 == C.TIME_UNSET) {
            ga4.i("SsaDecoder", "Skipping invalid timing: " + str);
            return;
        }
        Map map = this.q;
        if (map != null && (i = im7Var.c) != -1) {
            ssaStyle = (SsaStyle) map.get(split[i].trim());
        } else {
            ssaStyle = null;
        }
        String str2 = split[im7Var.d];
        Cue z = z(SsaStyle.b.d(str2).replaceAll("\\\\N", "\n").replaceAll("\\\\n", "\n"), ssaStyle, SsaStyle.b.b(str2), this.r, this.s);
        int x = x(F2, list2, list);
        for (int x2 = x(F, list2, list); x2 < x; x2++) {
            ((List) list.get(x2)).add(z);
        }
    }

    public final void B(em5 em5Var, List list, List list2) {
        im7 im7Var;
        if (this.f218o) {
            im7Var = this.p;
        } else {
            im7Var = null;
        }
        while (true) {
            String m = em5Var.m();
            if (m != null) {
                if (m.startsWith("Format:")) {
                    im7Var = im7.a(m);
                } else if (m.startsWith("Dialogue:")) {
                    if (im7Var == null) {
                        ga4.i("SsaDecoder", "Skipping dialogue line before complete format: " + m);
                    } else {
                        A(m, im7Var, list, list2);
                    }
                }
            } else {
                return;
            }
        }
    }

    public final void C(em5 em5Var) {
        while (true) {
            String m = em5Var.m();
            if (m != null) {
                if ("[Script Info]".equalsIgnoreCase(m)) {
                    D(em5Var);
                } else if ("[V4+ Styles]".equalsIgnoreCase(m)) {
                    this.q = E(em5Var);
                } else if ("[V4 Styles]".equalsIgnoreCase(m)) {
                    ga4.f("SsaDecoder", "[V4 Styles] are not supported");
                } else if ("[Events]".equalsIgnoreCase(m)) {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public final void D(em5 em5Var) {
        while (true) {
            String m = em5Var.m();
            if (m != null) {
                if (em5Var.a() == 0 || em5Var.f() != 91) {
                    String[] split = m.split(":");
                    if (split.length == 2) {
                        String Q0 = ni8.Q0(split[0].trim());
                        Q0.hashCode();
                        if (!Q0.equals("playresx")) {
                            if (Q0.equals("playresy")) {
                                try {
                                    this.s = Float.parseFloat(split[1].trim());
                                } catch (NumberFormatException unused) {
                                }
                            }
                        } else {
                            this.r = Float.parseFloat(split[1].trim());
                        }
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    @Override // o.sb7
    public es7 v(byte[] bArr, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        em5 em5Var = new em5(bArr, i);
        if (!this.f218o) {
            C(em5Var);
        }
        B(em5Var, arrayList, arrayList2);
        return new jm7(arrayList, arrayList2);
    }

    public a(List list) {
        super("SsaDecoder");
        this.r = -3.4028235E38f;
        this.s = -3.4028235E38f;
        if (list != null && !list.isEmpty()) {
            this.f218o = true;
            String B = ni8.B((byte[]) list.get(0));
            ju.a(B.startsWith("Format:"));
            this.p = (im7) ju.e(im7.a(B));
            C(new em5((byte[]) list.get(1)));
            return;
        }
        this.f218o = false;
        this.p = null;
    }
}
