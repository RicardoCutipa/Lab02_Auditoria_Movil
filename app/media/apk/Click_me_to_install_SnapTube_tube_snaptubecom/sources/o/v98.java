package o;

import android.text.Layout;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.ttml.TtmlStyle;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
/* loaded from: classes2.dex */
public final class v98 extends sb7 {
    public static final Pattern p = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    public static final Pattern q = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    public static final Pattern r = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    public static final Pattern s = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");
    public static final Pattern t = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");
    public static final Pattern u = Pattern.compile("^(\\d+) (\\d+)$");
    public static final b v = new b(30.0f, 1, 1);
    public static final a w = new a(32, 15);

    /* renamed from: o  reason: collision with root package name */
    public final XmlPullParserFactory f670o;

    /* loaded from: classes2.dex */
    public static final class a {
        public final int a;
        public final int b;

        public a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    /* loaded from: classes2.dex */
    public static final class b {
        public final float a;
        public final int b;
        public final int c;

        public b(float f, int i, int i2) {
            this.a = f;
            this.b = i;
            this.c = i2;
        }
    }

    /* loaded from: classes2.dex */
    public static final class c {
        public final int a;
        public final int b;

        public c(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    public v98() {
        super("TtmlDecoder");
        try {
            XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
            this.f670o = newInstance;
            newInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    public static void A(String str, TtmlStyle ttmlStyle) {
        Matcher matcher;
        String[] J0 = ni8.J0(str, "\\s+");
        if (J0.length == 1) {
            matcher = r.matcher(str);
        } else if (J0.length == 2) {
            matcher = r.matcher(J0[1]);
            ga4.i("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        } else {
            throw new SubtitleDecoderException("Invalid number of entries for fontSize: " + J0.length + ".");
        }
        if (matcher.matches()) {
            String group = matcher.group(3);
            group.hashCode();
            char c2 = 65535;
            switch (group.hashCode()) {
                case 37:
                    if (group.equals("%")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case 3240:
                    if (group.equals("em")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 3592:
                    if (group.equals("px")) {
                        c2 = 2;
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    ttmlStyle.t(3);
                    break;
                case 1:
                    ttmlStyle.t(2);
                    break;
                case 2:
                    ttmlStyle.t(1);
                    break;
                default:
                    throw new SubtitleDecoderException("Invalid unit for fontSize: '" + group + "'.");
            }
            ttmlStyle.s(Float.valueOf(matcher.group(1)).floatValue());
            return;
        }
        throw new SubtitleDecoderException("Invalid expression for fontSize: '" + str + "'.");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a0, code lost:
        if (r13.equals("ms") == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long I(java.lang.String r13, o.v98.b r14) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.v98.I(java.lang.String, o.v98$b):long");
    }

    public static boolean y(String str) {
        if (!str.equals(TtmlNode.TAG_TT) && !str.equals("head") && !str.equals("body") && !str.equals(TtmlNode.TAG_DIV) && !str.equals(TtmlNode.TAG_P) && !str.equals(TtmlNode.TAG_SPAN) && !str.equals(TtmlNode.TAG_BR) && !str.equals(TtmlNode.TAG_STYLE) && !str.equals(TtmlNode.TAG_STYLING) && !str.equals(TtmlNode.TAG_LAYOUT) && !str.equals("region") && !str.equals(TtmlNode.TAG_METADATA) && !str.equals(AppearanceType.IMAGE) && !str.equals("data") && !str.equals("information")) {
            return false;
        }
        return true;
    }

    public final b B(XmlPullParser xmlPullParser) {
        int i;
        float f;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        if (attributeValue != null) {
            i = Integer.parseInt(attributeValue);
        } else {
            i = 30;
        }
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] J0 = ni8.J0(attributeValue2, " ");
            if (J0.length == 2) {
                f = Integer.parseInt(J0[0]) / Integer.parseInt(J0[1]);
            } else {
                throw new SubtitleDecoderException("frameRateMultiplier doesn't have 2 parts");
            }
        } else {
            f = 1.0f;
        }
        b bVar = v;
        int i2 = bVar.b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i2 = Integer.parseInt(attributeValue3);
        }
        int i3 = bVar.c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i3 = Integer.parseInt(attributeValue4);
        }
        return new b(i * f, i2, i3);
    }

    public final Map C(XmlPullParser xmlPullParser, Map map, a aVar, c cVar, Map map2, Map map3) {
        do {
            xmlPullParser.next();
            if (l69.f(xmlPullParser, TtmlNode.TAG_STYLE)) {
                String a2 = l69.a(xmlPullParser, TtmlNode.TAG_STYLE);
                TtmlStyle G = G(xmlPullParser, new TtmlStyle());
                if (a2 != null) {
                    for (String str : H(a2)) {
                        G.a((TtmlStyle) map.get(str));
                    }
                }
                if (G.g() != null) {
                    map.put(G.g(), G);
                }
            } else if (l69.f(xmlPullParser, "region")) {
                x98 F = F(xmlPullParser, aVar, cVar);
                if (F != null) {
                    map2.put(F.a, F);
                }
            } else if (l69.f(xmlPullParser, TtmlNode.TAG_METADATA)) {
                D(xmlPullParser, map3);
            }
        } while (!l69.d(xmlPullParser, "head"));
        return map;
    }

    public final void D(XmlPullParser xmlPullParser, Map map) {
        String a2;
        do {
            xmlPullParser.next();
            if (l69.f(xmlPullParser, AppearanceType.IMAGE) && (a2 = l69.a(xmlPullParser, "id")) != null) {
                map.put(a2, xmlPullParser.nextText());
            }
        } while (!l69.d(xmlPullParser, TtmlNode.TAG_METADATA));
    }

    public final w98 E(XmlPullParser xmlPullParser, w98 w98Var, Map map, b bVar) {
        long j;
        int attributeCount = xmlPullParser.getAttributeCount();
        TtmlStyle G = G(xmlPullParser, null);
        String[] strArr = null;
        String str = null;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        long j4 = -9223372036854775807L;
        String str2 = "";
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            String attributeValue = xmlPullParser.getAttributeValue(i);
            attributeName.hashCode();
            char c2 = 65535;
            switch (attributeName.hashCode()) {
                case -934795532:
                    if (attributeName.equals("region")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case 99841:
                    if (attributeName.equals("dur")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 100571:
                    if (attributeName.equals(TtmlNode.END)) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 93616297:
                    if (attributeName.equals("begin")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 109780401:
                    if (attributeName.equals(TtmlNode.TAG_STYLE)) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 1292595405:
                    if (attributeName.equals("backgroundImage")) {
                        c2 = 5;
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    if (map.containsKey(attributeValue)) {
                        str2 = attributeValue;
                        continue;
                    }
                case 1:
                    j4 = I(attributeValue, bVar);
                    break;
                case 2:
                    j3 = I(attributeValue, bVar);
                    break;
                case 3:
                    j2 = I(attributeValue, bVar);
                    break;
                case 4:
                    String[] H = H(attributeValue);
                    if (H.length > 0) {
                        strArr = H;
                        break;
                    }
                    break;
                case 5:
                    if (attributeValue.startsWith("#")) {
                        str = attributeValue.substring(1);
                        break;
                    }
                    break;
            }
        }
        if (w98Var != null) {
            long j5 = w98Var.d;
            if (j5 != C.TIME_UNSET) {
                if (j2 != C.TIME_UNSET) {
                    j2 += j5;
                }
                if (j3 != C.TIME_UNSET) {
                    j3 += j5;
                }
            }
        }
        if (j3 == C.TIME_UNSET) {
            if (j4 != C.TIME_UNSET) {
                j = j2 + j4;
            } else if (w98Var != null) {
                long j6 = w98Var.e;
                if (j6 != C.TIME_UNSET) {
                    j = j6;
                }
            }
            return w98.c(xmlPullParser.getName(), j2, j, G, strArr, str2, str);
        }
        j = j3;
        return w98.c(xmlPullParser.getName(), j2, j, G, strArr, str2, str);
    }

    public final x98 F(XmlPullParser xmlPullParser, a aVar, c cVar) {
        float parseFloat;
        float f;
        float parseFloat2;
        float parseFloat3;
        a aVar2;
        float f2;
        int i;
        String a2 = l69.a(xmlPullParser, "id");
        if (a2 == null) {
            return null;
        }
        String a3 = l69.a(xmlPullParser, "origin");
        if (a3 != null) {
            Pattern pattern = s;
            Matcher matcher = pattern.matcher(a3);
            Pattern pattern2 = t;
            Matcher matcher2 = pattern2.matcher(a3);
            if (matcher.matches()) {
                try {
                    float parseFloat4 = Float.parseFloat(matcher.group(1)) / 100.0f;
                    parseFloat = Float.parseFloat(matcher.group(2)) / 100.0f;
                    f = parseFloat4;
                } catch (NumberFormatException unused) {
                    ga4.i("TtmlDecoder", "Ignoring region with malformed origin: " + a3);
                    return null;
                }
            } else if (matcher2.matches()) {
                if (cVar == null) {
                    ga4.i("TtmlDecoder", "Ignoring region with missing tts:extent: " + a3);
                    return null;
                }
                try {
                    int parseInt = Integer.parseInt(matcher2.group(1));
                    int parseInt2 = Integer.parseInt(matcher2.group(2));
                    f = parseInt / cVar.a;
                    parseFloat = parseInt2 / cVar.b;
                } catch (NumberFormatException unused2) {
                    ga4.i("TtmlDecoder", "Ignoring region with malformed origin: " + a3);
                    return null;
                }
            } else {
                ga4.i("TtmlDecoder", "Ignoring region with unsupported origin: " + a3);
                return null;
            }
            String a4 = l69.a(xmlPullParser, TtmlNode.ATTR_TTS_EXTENT);
            if (a4 != null) {
                Matcher matcher3 = pattern.matcher(a4);
                Matcher matcher4 = pattern2.matcher(a4);
                if (matcher3.matches()) {
                    try {
                        parseFloat2 = Float.parseFloat(matcher3.group(1)) / 100.0f;
                        parseFloat3 = Float.parseFloat(matcher3.group(2)) / 100.0f;
                    } catch (NumberFormatException unused3) {
                        ga4.i("TtmlDecoder", "Ignoring region with malformed extent: " + a3);
                        return null;
                    }
                } else if (matcher4.matches()) {
                    if (cVar == null) {
                        ga4.i("TtmlDecoder", "Ignoring region with missing tts:extent: " + a3);
                        return null;
                    }
                    try {
                        int parseInt3 = Integer.parseInt(matcher4.group(1));
                        int parseInt4 = Integer.parseInt(matcher4.group(2));
                        float f3 = parseInt3 / cVar.a;
                        parseFloat2 = f3;
                        parseFloat3 = parseInt4 / cVar.b;
                    } catch (NumberFormatException unused4) {
                        ga4.i("TtmlDecoder", "Ignoring region with malformed extent: " + a3);
                        return null;
                    }
                } else {
                    ga4.i("TtmlDecoder", "Ignoring region with unsupported extent: " + a3);
                    return null;
                }
                String a5 = l69.a(xmlPullParser, TtmlNode.ATTR_TTS_DISPLAY_ALIGN);
                if (a5 != null) {
                    String Q0 = ni8.Q0(a5);
                    Q0.hashCode();
                    if (!Q0.equals("center")) {
                        if (Q0.equals("after")) {
                            aVar2 = aVar;
                            f2 = parseFloat + parseFloat3;
                            i = 2;
                        }
                    } else {
                        aVar2 = aVar;
                        f2 = parseFloat + (parseFloat3 / 2.0f);
                        i = 1;
                    }
                    return new x98(a2, f, f2, 0, i, parseFloat2, parseFloat3, 1, 1.0f / aVar2.b);
                }
                aVar2 = aVar;
                f2 = parseFloat;
                i = 0;
                return new x98(a2, f, f2, 0, i, parseFloat2, parseFloat3, 1, 1.0f / aVar2.b);
            }
            ga4.i("TtmlDecoder", "Ignoring region without an extent");
            return null;
        }
        ga4.i("TtmlDecoder", "Ignoring region without an origin");
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final TtmlStyle G(XmlPullParser xmlPullParser, TtmlStyle ttmlStyle) {
        char c2;
        char c3;
        char c4;
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeValue = xmlPullParser.getAttributeValue(i);
            String attributeName = xmlPullParser.getAttributeName(i);
            attributeName.hashCode();
            switch (attributeName.hashCode()) {
                case -1550943582:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_FONT_STYLE)) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1224696685:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_FONT_FAMILY)) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1065511464:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_TEXT_ALIGN)) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -879295043:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_TEXT_DECORATION)) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -734428249:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_FONT_WEIGHT)) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 3355:
                    if (attributeName.equals("id")) {
                        c2 = 5;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 94842723:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_COLOR)) {
                        c2 = 6;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 365601008:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_FONT_SIZE)) {
                        c2 = 7;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1287124693:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
                        c2 = '\b';
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            switch (c2) {
                case 0:
                    ttmlStyle = x(ttmlStyle).v(TtmlNode.ITALIC.equalsIgnoreCase(attributeValue));
                    break;
                case 1:
                    ttmlStyle = x(ttmlStyle).r(attributeValue);
                    break;
                case 2:
                    String Q0 = ni8.Q0(attributeValue);
                    Q0.hashCode();
                    switch (Q0.hashCode()) {
                        case -1364013995:
                            if (Q0.equals("center")) {
                                c3 = 0;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 100571:
                            if (Q0.equals(TtmlNode.END)) {
                                c3 = 1;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 3317767:
                            if (Q0.equals("left")) {
                                c3 = 2;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 108511772:
                            if (Q0.equals("right")) {
                                c3 = 3;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 109757538:
                            if (Q0.equals("start")) {
                                c3 = 4;
                                break;
                            }
                            c3 = 65535;
                            break;
                        default:
                            c3 = 65535;
                            break;
                    }
                    switch (c3) {
                        case 0:
                            ttmlStyle = x(ttmlStyle).x(Layout.Alignment.ALIGN_CENTER);
                            continue;
                        case 1:
                            ttmlStyle = x(ttmlStyle).x(Layout.Alignment.ALIGN_OPPOSITE);
                            continue;
                        case 2:
                            ttmlStyle = x(ttmlStyle).x(Layout.Alignment.ALIGN_NORMAL);
                            continue;
                        case 3:
                            ttmlStyle = x(ttmlStyle).x(Layout.Alignment.ALIGN_OPPOSITE);
                            continue;
                        case 4:
                            ttmlStyle = x(ttmlStyle).x(Layout.Alignment.ALIGN_NORMAL);
                            continue;
                    }
                case 3:
                    String Q02 = ni8.Q0(attributeValue);
                    Q02.hashCode();
                    switch (Q02.hashCode()) {
                        case -1461280213:
                            if (Q02.equals(TtmlNode.NO_UNDERLINE)) {
                                c4 = 0;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case -1026963764:
                            if (Q02.equals(TtmlNode.UNDERLINE)) {
                                c4 = 1;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 913457136:
                            if (Q02.equals(TtmlNode.NO_LINETHROUGH)) {
                                c4 = 2;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 1679736913:
                            if (Q02.equals(TtmlNode.LINETHROUGH)) {
                                c4 = 3;
                                break;
                            }
                            c4 = 65535;
                            break;
                        default:
                            c4 = 65535;
                            break;
                    }
                    switch (c4) {
                        case 0:
                            ttmlStyle = x(ttmlStyle).y(false);
                            continue;
                        case 1:
                            ttmlStyle = x(ttmlStyle).y(true);
                            continue;
                        case 2:
                            ttmlStyle = x(ttmlStyle).w(false);
                            continue;
                        case 3:
                            ttmlStyle = x(ttmlStyle).w(true);
                            continue;
                    }
                case 4:
                    ttmlStyle = x(ttmlStyle).p(TtmlNode.BOLD.equalsIgnoreCase(attributeValue));
                    break;
                case 5:
                    if (TtmlNode.TAG_STYLE.equals(xmlPullParser.getName())) {
                        ttmlStyle = x(ttmlStyle).u(attributeValue);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    ttmlStyle = x(ttmlStyle);
                    try {
                        ttmlStyle.q(fv0.d(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused) {
                        ga4.i("TtmlDecoder", "Failed parsing color value: " + attributeValue);
                        break;
                    }
                case 7:
                    try {
                        ttmlStyle = x(ttmlStyle);
                        A(attributeValue, ttmlStyle);
                        break;
                    } catch (SubtitleDecoderException unused2) {
                        ga4.i("TtmlDecoder", "Failed parsing fontSize value: " + attributeValue);
                        break;
                    }
                case '\b':
                    ttmlStyle = x(ttmlStyle);
                    try {
                        ttmlStyle.o(fv0.d(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused3) {
                        ga4.i("TtmlDecoder", "Failed parsing background value: " + attributeValue);
                        break;
                    }
            }
        }
        return ttmlStyle;
    }

    public final String[] H(String str) {
        String trim = str.trim();
        if (trim.isEmpty()) {
            return new String[0];
        }
        return ni8.J0(trim, "\\s+");
    }

    public final c J(XmlPullParser xmlPullParser) {
        String a2 = l69.a(xmlPullParser, TtmlNode.ATTR_TTS_EXTENT);
        if (a2 == null) {
            return null;
        }
        Matcher matcher = t.matcher(a2);
        if (!matcher.matches()) {
            ga4.i("TtmlDecoder", "Ignoring non-pixel tts extent: " + a2);
            return null;
        }
        try {
            return new c(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)));
        } catch (NumberFormatException unused) {
            ga4.i("TtmlDecoder", "Ignoring malformed tts extent: " + a2);
            return null;
        }
    }

    @Override // o.sb7
    public es7 v(byte[] bArr, int i, boolean z) {
        z98 z98Var;
        b bVar;
        try {
            XmlPullParser newPullParser = this.f670o.newPullParser();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            c cVar = null;
            hashMap2.put("", new x98(null));
            newPullParser.setInput(new ByteArrayInputStream(bArr, 0, i), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            b bVar2 = v;
            a aVar = w;
            z98 z98Var2 = null;
            int i2 = 0;
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.getEventType()) {
                w98 w98Var = (w98) arrayDeque.peek();
                if (i2 == 0) {
                    String name = newPullParser.getName();
                    if (eventType == 2) {
                        if (TtmlNode.TAG_TT.equals(name)) {
                            bVar2 = B(newPullParser);
                            aVar = z(newPullParser, w);
                            cVar = J(newPullParser);
                        }
                        c cVar2 = cVar;
                        b bVar3 = bVar2;
                        a aVar2 = aVar;
                        if (!y(name)) {
                            ga4.f("TtmlDecoder", "Ignoring unsupported tag: " + newPullParser.getName());
                            i2++;
                            bVar2 = bVar3;
                            cVar = cVar2;
                            aVar = aVar2;
                        } else {
                            if ("head".equals(name)) {
                                z98Var = z98Var2;
                                bVar = bVar3;
                                C(newPullParser, hashMap, aVar2, cVar2, hashMap2, hashMap3);
                            } else {
                                z98Var = z98Var2;
                                bVar = bVar3;
                                try {
                                    w98 E = E(newPullParser, w98Var, hashMap2, bVar);
                                    arrayDeque.push(E);
                                    if (w98Var != null) {
                                        w98Var.a(E);
                                    }
                                } catch (SubtitleDecoderException e) {
                                    ga4.j("TtmlDecoder", "Suppressing parser error", e);
                                    i2++;
                                }
                            }
                            bVar2 = bVar;
                            cVar = cVar2;
                            aVar = aVar2;
                        }
                    } else {
                        z98Var = z98Var2;
                        if (eventType == 4) {
                            w98Var.a(w98.d(newPullParser.getText()));
                        } else if (eventType == 3) {
                            if (newPullParser.getName().equals(TtmlNode.TAG_TT)) {
                                z98Var2 = new z98((w98) arrayDeque.peek(), hashMap, hashMap2, hashMap3);
                            } else {
                                z98Var2 = z98Var;
                            }
                            arrayDeque.pop();
                        }
                    }
                    newPullParser.next();
                } else {
                    z98Var = z98Var2;
                    if (eventType == 2) {
                        i2++;
                    } else if (eventType == 3) {
                        i2--;
                    }
                }
                z98Var2 = z98Var;
                newPullParser.next();
            }
            return z98Var2;
        } catch (IOException e2) {
            throw new IllegalStateException("Unexpected error when reading input.", e2);
        } catch (XmlPullParserException e3) {
            throw new SubtitleDecoderException("Unable to decode source", e3);
        }
    }

    public final TtmlStyle x(TtmlStyle ttmlStyle) {
        if (ttmlStyle == null) {
            return new TtmlStyle();
        }
        return ttmlStyle;
    }

    public final a z(XmlPullParser xmlPullParser, a aVar) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return aVar;
        }
        Matcher matcher = u.matcher(attributeValue);
        if (!matcher.matches()) {
            ga4.i("TtmlDecoder", "Ignoring malformed cell resolution: " + attributeValue);
            return aVar;
        }
        try {
            int parseInt = Integer.parseInt(matcher.group(1));
            int parseInt2 = Integer.parseInt(matcher.group(2));
            if (parseInt != 0 && parseInt2 != 0) {
                return new a(parseInt, parseInt2);
            }
            throw new SubtitleDecoderException("Invalid cell resolution " + parseInt + " " + parseInt2);
        } catch (NumberFormatException unused) {
            ga4.i("TtmlDecoder", "Ignoring malformed cell resolution: " + attributeValue);
            return aVar;
        }
    }
}
