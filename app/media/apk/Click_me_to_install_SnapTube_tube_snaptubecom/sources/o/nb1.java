package o;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Xml;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.upstream.h;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.pubnative.library.request.PubnativeAsset;
import o.m17;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;
/* loaded from: classes2.dex */
public class nb1 extends DefaultHandler implements h.a {
    public static final Pattern b = Pattern.compile("(\\d+)(?:/(\\d+))?");
    public static final Pattern c = Pattern.compile("CC([1-4])=.*");
    public static final Pattern d = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");
    public final XmlPullParserFactory a;

    /* loaded from: classes2.dex */
    public static final class a {
        public final Format a;
        public final String b;
        public final m17 c;
        public final String d;
        public final ArrayList e;
        public final ArrayList f;
        public final long g;

        public a(Format format, String str, m17 m17Var, String str2, ArrayList arrayList, ArrayList arrayList2, long j) {
            this.a = format;
            this.b = str;
            this.c = m17Var;
            this.d = str2;
            this.e = arrayList;
            this.f = arrayList2;
            this.g = j;
        }
    }

    public nb1() {
        try {
            this.a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    public static int A(List list) {
        String str;
        for (int i = 0; i < list.size(); i++) {
            tk1 tk1Var = (tk1) list.get(i);
            if ("urn:scte:dash:cc:cea-608:2015".equals(tk1Var.a) && (str = tk1Var.b) != null) {
                Matcher matcher = c.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                ga4.i("MpdParser", "Unable to parse CEA-608 channel number from: " + tk1Var.b);
            }
        }
        return -1;
    }

    public static int B(List list) {
        String str;
        for (int i = 0; i < list.size(); i++) {
            tk1 tk1Var = (tk1) list.get(i);
            if ("urn:scte:dash:cc:cea-708:2015".equals(tk1Var.a) && (str = tk1Var.b) != null) {
                Matcher matcher = d.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                ga4.i("MpdParser", "Unable to parse CEA-708 service block number from: " + tk1Var.b);
            }
        }
        return -1;
    }

    public static long F(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return j;
        }
        return ni8.z0(attributeValue);
    }

    public static tk1 G(XmlPullParser xmlPullParser, String str) {
        String h0 = h0(xmlPullParser, "schemeIdUri", "");
        String h02 = h0(xmlPullParser, "value", null);
        String h03 = h0(xmlPullParser, "id", null);
        do {
            xmlPullParser.next();
        } while (!l69.d(xmlPullParser, str));
        return new tk1(h0, h02, h03);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int H(XmlPullParser xmlPullParser) {
        char c2;
        String Q0 = ni8.Q0(xmlPullParser.getAttributeValue(null, "value"));
        if (Q0 == null) {
            return -1;
        }
        switch (Q0.hashCode()) {
            case 1596796:
                if (Q0.equals("4000")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 2937391:
                if (Q0.equals("a000")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 3094035:
                if (Q0.equals("f801")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 3133436:
                if (Q0.equals("fa01")) {
                    c2 = 3;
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
                return 1;
            case 1:
                return 2;
            case 2:
                return 6;
            case 3:
                return 8;
            default:
                return -1;
        }
    }

    public static long I(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return j;
        }
        return ni8.A0(attributeValue);
    }

    public static String J(List list) {
        for (int i = 0; i < list.size(); i++) {
            tk1 tk1Var = (tk1) list.get(i);
            String str = tk1Var.a;
            if (!"tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str) || !"JOC".equals(tk1Var.b)) {
                if ("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(str) && "ec+3".equals(tk1Var.b)) {
                    return MimeTypes.AUDIO_E_AC3_JOC;
                }
            } else {
                return MimeTypes.AUDIO_E_AC3_JOC;
            }
        }
        return MimeTypes.AUDIO_E_AC3;
    }

    public static float N(XmlPullParser xmlPullParser, float f) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue != null) {
            Matcher matcher = b.matcher(attributeValue);
            if (matcher.matches()) {
                int parseInt = Integer.parseInt(matcher.group(1));
                String group = matcher.group(2);
                if (!TextUtils.isEmpty(group)) {
                    return parseInt / Integer.parseInt(group);
                }
                return parseInt;
            }
            return f;
        }
        return f;
    }

    public static int P(XmlPullParser xmlPullParser, String str, int i) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue != null) {
            return Integer.parseInt(attributeValue);
        }
        return i;
    }

    public static long R(List list) {
        for (int i = 0; i < list.size(); i++) {
            tk1 tk1Var = (tk1) list.get(i);
            if ("http://dashif.org/guidelines/last-segment-number".equalsIgnoreCase(tk1Var.a)) {
                return Long.parseLong(tk1Var.b);
            }
        }
        return -1L;
    }

    public static long S(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue != null) {
            return Long.parseLong(attributeValue);
        }
        return j;
    }

    public static String h0(XmlPullParser xmlPullParser, String str, String str2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue != null) {
            return attributeValue;
        }
        return str2;
    }

    public static String i0(XmlPullParser xmlPullParser, String str) {
        String str2 = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                str2 = xmlPullParser.getText();
            } else {
                t(xmlPullParser);
            }
        } while (!l69.d(xmlPullParser, str));
        return str2;
    }

    public static int o(int i, int i2) {
        boolean z;
        if (i == -1) {
            return i2;
        }
        if (i2 == -1) {
            return i;
        }
        if (i == i2) {
            z = true;
        } else {
            z = false;
        }
        ju.g(z);
        return i;
    }

    public static String p(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        ju.g(str.equals(str2));
        return str;
    }

    public static void q(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            DrmInitData.SchemeData schemeData = (DrmInitData.SchemeData) arrayList.get(size);
            if (!schemeData.d()) {
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    } else if (((DrmInitData.SchemeData) arrayList.get(i)).b(schemeData)) {
                        arrayList.remove(size);
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
    }

    public static String s(String str, String str2) {
        if (ys4.l(str)) {
            return ys4.b(str2);
        }
        if (ys4.n(str)) {
            return ys4.k(str2);
        }
        if (u(str)) {
            return str;
        }
        if (MimeTypes.APPLICATION_MP4.equals(str)) {
            if (str2 != null) {
                if (str2.startsWith("stpp")) {
                    return MimeTypes.APPLICATION_TTML;
                }
                if (str2.startsWith("wvtt")) {
                    return MimeTypes.APPLICATION_MP4VTT;
                }
            }
        } else if (MimeTypes.APPLICATION_RAWCC.equals(str) && str2 != null) {
            if (str2.contains("cea708")) {
                return MimeTypes.APPLICATION_CEA708;
            }
            if (str2.contains("eia608") || str2.contains("cea608")) {
                return MimeTypes.APPLICATION_CEA608;
            }
        }
        return null;
    }

    public static void t(XmlPullParser xmlPullParser) {
        if (!l69.e(xmlPullParser)) {
            return;
        }
        int i = 1;
        while (i != 0) {
            xmlPullParser.next();
            if (l69.e(xmlPullParser)) {
                i++;
            } else if (l69.c(xmlPullParser)) {
                i--;
            }
        }
    }

    public static boolean u(String str) {
        if (!ys4.m(str) && !MimeTypes.APPLICATION_TTML.equals(str) && !MimeTypes.APPLICATION_MP4VTT.equals(str) && !MimeTypes.APPLICATION_CEA708.equals(str) && !MimeTypes.APPLICATION_CEA608.equals(str)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f8  */
    /* JADX WARN: Type inference failed for: r4v10, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.util.Pair C(org.xmlpull.v1.XmlPullParser r11) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.nb1.C(org.xmlpull.v1.XmlPullParser):android.util.Pair");
    }

    public int D(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "contentType");
        if (TextUtils.isEmpty(attributeValue)) {
            return -1;
        }
        if (MimeTypes.BASE_TYPE_AUDIO.equals(attributeValue)) {
            return 1;
        }
        if ("video".equals(attributeValue)) {
            return 2;
        }
        if (!"text".equals(attributeValue)) {
            return -1;
        }
        return 3;
    }

    public int E(String str) {
        if (str == null) {
            return 0;
        }
        char c2 = 65535;
        switch (str.hashCode()) {
            case -2060497896:
                if (str.equals("subtitle")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1724546052:
                if (str.equals(PubnativeAsset.DESCRIPTION)) {
                    c2 = 1;
                    break;
                }
                break;
            case -1580883024:
                if (str.equals("enhanced-audio-intelligibility")) {
                    c2 = 2;
                    break;
                }
                break;
            case -1408024454:
                if (str.equals("alternate")) {
                    c2 = 3;
                    break;
                }
                break;
            case 99825:
                if (str.equals("dub")) {
                    c2 = 4;
                    break;
                }
                break;
            case 3343801:
                if (str.equals("main")) {
                    c2 = 5;
                    break;
                }
                break;
            case 3530173:
                if (str.equals("sign")) {
                    c2 = 6;
                    break;
                }
                break;
            case 552573414:
                if (str.equals("caption")) {
                    c2 = 7;
                    break;
                }
                break;
            case 899152809:
                if (str.equals("commentary")) {
                    c2 = '\b';
                    break;
                }
                break;
            case 1629013393:
                if (str.equals("emergency")) {
                    c2 = '\t';
                    break;
                }
                break;
            case 1855372047:
                if (str.equals("supplementary")) {
                    c2 = '\n';
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return 128;
            case 1:
                return 512;
            case 2:
                return 2048;
            case 3:
                return 2;
            case 4:
                return 16;
            case 5:
                return 1;
            case 6:
                return 256;
            case 7:
                return 64;
            case '\b':
                return 8;
            case '\t':
                return 32;
            case '\n':
                return 4;
            default:
                return 0;
        }
    }

    public Pair K(XmlPullParser xmlPullParser, String str, String str2, long j, ByteArrayOutputStream byteArrayOutputStream) {
        long S = S(xmlPullParser, "id", 0L);
        long S2 = S(xmlPullParser, IntentUtil.DURATION, C.TIME_UNSET);
        long S3 = S(xmlPullParser, "presentationTime", 0L);
        long E0 = ni8.E0(S2, 1000L, j);
        long E02 = ni8.E0(S3, 1000000L, j);
        String h0 = h0(xmlPullParser, "messageData", null);
        byte[] L = L(xmlPullParser, byteArrayOutputStream);
        Long valueOf = Long.valueOf(E02);
        if (h0 != null) {
            L = ni8.f0(h0);
        }
        return Pair.create(valueOf, c(str, str2, S, E0, L));
    }

    public byte[] L(XmlPullParser xmlPullParser, ByteArrayOutputStream byteArrayOutputStream) {
        byteArrayOutputStream.reset();
        XmlSerializer newSerializer = Xml.newSerializer();
        newSerializer.setOutput(byteArrayOutputStream, "UTF-8");
        xmlPullParser.nextToken();
        while (!l69.d(xmlPullParser, "Event")) {
            switch (xmlPullParser.getEventType()) {
                case 0:
                    newSerializer.startDocument(null, Boolean.FALSE);
                    break;
                case 1:
                    newSerializer.endDocument();
                    break;
                case 2:
                    newSerializer.startTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                    for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
                        newSerializer.attribute(xmlPullParser.getAttributeNamespace(i), xmlPullParser.getAttributeName(i), xmlPullParser.getAttributeValue(i));
                    }
                    break;
                case 3:
                    newSerializer.endTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                    break;
                case 4:
                    newSerializer.text(xmlPullParser.getText());
                    break;
                case 5:
                    newSerializer.cdsect(xmlPullParser.getText());
                    break;
                case 6:
                    newSerializer.entityRef(xmlPullParser.getText());
                    break;
                case 7:
                    newSerializer.ignorableWhitespace(xmlPullParser.getText());
                    break;
                case 8:
                    newSerializer.processingInstruction(xmlPullParser.getText());
                    break;
                case 9:
                    newSerializer.comment(xmlPullParser.getText());
                    break;
                case 10:
                    newSerializer.docdecl(xmlPullParser.getText());
                    break;
            }
            xmlPullParser.nextToken();
        }
        newSerializer.flush();
        return byteArrayOutputStream.toByteArray();
    }

    public u52 M(XmlPullParser xmlPullParser) {
        String h0 = h0(xmlPullParser, "schemeIdUri", "");
        String h02 = h0(xmlPullParser, "value", "");
        long S = S(xmlPullParser, "timescale", 1L);
        ArrayList arrayList = new ArrayList();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        do {
            xmlPullParser.next();
            if (l69.f(xmlPullParser, "Event")) {
                arrayList.add(K(xmlPullParser, h0, h02, S, byteArrayOutputStream));
            } else {
                t(xmlPullParser);
            }
        } while (!l69.d(xmlPullParser, "EventStream"));
        long[] jArr = new long[arrayList.size()];
        EventMessage[] eventMessageArr = new EventMessage[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            Pair pair = (Pair) arrayList.get(i);
            jArr[i] = ((Long) pair.first).longValue();
            eventMessageArr[i] = (EventMessage) pair.second;
        }
        return d(h0, h02, S, jArr, eventMessageArr);
    }

    public rb6 O(XmlPullParser xmlPullParser) {
        return W(xmlPullParser, "sourceURL", "range");
    }

    public String Q(XmlPullParser xmlPullParser) {
        return i0(xmlPullParser, "Label");
    }

    public mb1 T(XmlPullParser xmlPullParser, String str) {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        nb1 nb1Var = this;
        long F = F(xmlPullParser, "availabilityStartTime", C.TIME_UNSET);
        long I = I(xmlPullParser, "mediaPresentationDuration", C.TIME_UNSET);
        long I2 = I(xmlPullParser, "minBufferTime", C.TIME_UNSET);
        boolean equals = "dynamic".equals(xmlPullParser.getAttributeValue(null, "type"));
        if (equals) {
            j = I(xmlPullParser, "minimumUpdatePeriod", C.TIME_UNSET);
        } else {
            j = -9223372036854775807L;
        }
        if (equals) {
            j2 = I(xmlPullParser, "timeShiftBufferDepth", C.TIME_UNSET);
        } else {
            j2 = -9223372036854775807L;
        }
        if (equals) {
            j3 = I(xmlPullParser, "suggestedPresentationDelay", C.TIME_UNSET);
        } else {
            j3 = -9223372036854775807L;
        }
        long F2 = F(xmlPullParser, "publishTime", C.TIME_UNSET);
        ArrayList arrayList = new ArrayList();
        if (equals) {
            j4 = -9223372036854775807L;
        } else {
            j4 = 0;
        }
        Uri uri = null;
        long j8 = j4;
        boolean z = false;
        boolean z2 = false;
        String str2 = str;
        m56 m56Var = null;
        yh8 yh8Var = null;
        while (true) {
            xmlPullParser.next();
            long j9 = j2;
            if (l69.f(xmlPullParser, "BaseURL")) {
                if (!z) {
                    str2 = nb1Var.z(xmlPullParser, str2);
                    j6 = j;
                    z = true;
                } else {
                    j5 = j8;
                    j6 = j;
                    j8 = j5;
                }
            } else if (l69.f(xmlPullParser, "ProgramInformation")) {
                j6 = j;
                m56Var = V(xmlPullParser);
            } else if (l69.f(xmlPullParser, "UTCTiming")) {
                j6 = j;
                yh8Var = l0(xmlPullParser);
            } else if (l69.f(xmlPullParser, "Location")) {
                j6 = j;
                uri = Uri.parse(xmlPullParser.nextText());
            } else if (l69.f(xmlPullParser, "Period") && !z2) {
                Pair U = nb1Var.U(xmlPullParser, str2, j8);
                long j10 = j8;
                do5 do5Var = (do5) U.first;
                j6 = j;
                if (do5Var.b == C.TIME_UNSET) {
                    if (equals) {
                        j8 = j10;
                        z2 = true;
                    } else {
                        throw new ParserException("Unable to determine start of period " + arrayList.size());
                    }
                } else {
                    long longValue = ((Long) U.second).longValue();
                    if (longValue == C.TIME_UNSET) {
                        j7 = C.TIME_UNSET;
                    } else {
                        j7 = do5Var.b + longValue;
                    }
                    arrayList.add(do5Var);
                    j8 = j7;
                }
            } else {
                j5 = j8;
                j6 = j;
                t(xmlPullParser);
                j8 = j5;
            }
            if (l69.d(xmlPullParser, "MPD")) {
                if (I == C.TIME_UNSET) {
                    if (j8 != C.TIME_UNSET) {
                        I = j8;
                    } else if (!equals) {
                        throw new ParserException("Unable to determine duration of static manifest.");
                    }
                }
                if (!arrayList.isEmpty()) {
                    return f(F, I, I2, equals, j6, j9, j3, F2, m56Var, yh8Var, uri, arrayList);
                }
                throw new ParserException("No periods found.");
            }
            nb1Var = this;
            j2 = j9;
            j = j6;
        }
    }

    public Pair U(XmlPullParser xmlPullParser, String str, long j) {
        String str2;
        String attributeValue = xmlPullParser.getAttributeValue(null, "id");
        long I = I(xmlPullParser, "start", j);
        long I2 = I(xmlPullParser, IntentUtil.DURATION, C.TIME_UNSET);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String str3 = str;
        m17 m17Var = null;
        tk1 tk1Var = null;
        boolean z = false;
        do {
            xmlPullParser.next();
            if (l69.f(xmlPullParser, "BaseURL")) {
                if (!z) {
                    str3 = z(xmlPullParser, str3);
                    z = true;
                } else {
                    str2 = str3;
                }
            } else if (l69.f(xmlPullParser, "AdaptationSet")) {
                str2 = str3;
                arrayList.add(w(xmlPullParser, str3, m17Var, I2));
            } else {
                str2 = str3;
                if (l69.f(xmlPullParser, "EventStream")) {
                    arrayList2.add(M(xmlPullParser));
                } else if (l69.f(xmlPullParser, "SegmentBase")) {
                    m17Var = b0(xmlPullParser, null);
                } else if (l69.f(xmlPullParser, "SegmentList")) {
                    m17Var = c0(xmlPullParser, null, I2);
                } else if (l69.f(xmlPullParser, "SegmentTemplate")) {
                    m17Var = d0(xmlPullParser, null, Collections.emptyList(), I2);
                } else if (l69.f(xmlPullParser, "AssetIdentifier")) {
                    tk1Var = G(xmlPullParser, "AssetIdentifier");
                } else {
                    t(xmlPullParser);
                }
            }
            str3 = str2;
        } while (!l69.d(xmlPullParser, "Period"));
        return Pair.create(g(attributeValue, I, arrayList, arrayList2, tk1Var), Long.valueOf(I2));
    }

    public m56 V(XmlPullParser xmlPullParser) {
        String str = null;
        String h0 = h0(xmlPullParser, "moreInformationURL", null);
        String h02 = h0(xmlPullParser, GuardianManager.LANG, null);
        String str2 = null;
        String str3 = null;
        while (true) {
            xmlPullParser.next();
            if (l69.f(xmlPullParser, "Title")) {
                str = xmlPullParser.nextText();
            } else if (l69.f(xmlPullParser, "Source")) {
                str2 = xmlPullParser.nextText();
            } else if (l69.f(xmlPullParser, "Copyright")) {
                str3 = xmlPullParser.nextText();
            } else {
                t(xmlPullParser);
            }
            String str4 = str3;
            if (l69.d(xmlPullParser, "ProgramInformation")) {
                return new m56(str, str2, str4, h0, h02);
            }
            str3 = str4;
        }
    }

    public rb6 W(XmlPullParser xmlPullParser, String str, String str2) {
        long j;
        long j2;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        if (attributeValue2 != null) {
            String[] split = attributeValue2.split("-");
            j = Long.parseLong(split[0]);
            if (split.length == 2) {
                j2 = (Long.parseLong(split[1]) - j) + 1;
                return h(attributeValue, j, j2);
            }
        } else {
            j = 0;
        }
        j2 = -1;
        return h(attributeValue, j, j2);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x019e A[LOOP:0: B:3:0x0064->B:50:0x019e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x015b A[EDGE_INSN: B:51:0x015b->B:44:0x015b ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public o.nb1.a X(org.xmlpull.v1.XmlPullParser r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, int r30, int r31, float r32, int r33, int r34, java.lang.String r35, java.util.List r36, java.util.List r37, java.util.List r38, java.util.List r39, o.m17 r40, long r41) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.nb1.X(org.xmlpull.v1.XmlPullParser, java.lang.String, java.lang.String, java.lang.String, int, int, float, int, int, java.lang.String, java.util.List, java.util.List, java.util.List, java.util.List, o.m17, long):o.nb1$a");
    }

    public int Y(List list) {
        int j0;
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            tk1 tk1Var = (tk1) list.get(i2);
            if ("urn:mpeg:dash:role:2011".equalsIgnoreCase(tk1Var.a)) {
                j0 = E(tk1Var.b);
            } else if ("urn:tva:metadata:cs:AudioPurposeCS:2007".equalsIgnoreCase(tk1Var.a)) {
                j0 = j0(tk1Var.b);
            }
            i |= j0;
        }
        return i;
    }

    public int Z(List list) {
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            if ("http://dashif.org/guidelines/trickmode".equalsIgnoreCase(((tk1) list.get(i2)).a)) {
                i = 16384;
            }
        }
        return i;
    }

    public final long a(List list, long j, long j2, int i, long j3) {
        int m;
        if (i >= 0) {
            m = i + 1;
        } else {
            m = (int) ni8.m(j3 - j, j2);
        }
        for (int i2 = 0; i2 < m; i2++) {
            list.add(l(j, j2));
            j += j2;
        }
        return j;
    }

    public int a0(List list) {
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            tk1 tk1Var = (tk1) list.get(i2);
            if ("urn:mpeg:dash:role:2011".equalsIgnoreCase(tk1Var.a)) {
                i |= E(tk1Var.b);
            }
        }
        return i;
    }

    public zc b(int i, int i2, List list, List list2, List list3, List list4) {
        return new zc(i, i2, list, list2, list3, list4);
    }

    public m17.e b0(XmlPullParser xmlPullParser, m17.e eVar) {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        if (eVar != null) {
            j = eVar.b;
        } else {
            j = 1;
        }
        long S = S(xmlPullParser, "timescale", j);
        long j6 = 0;
        if (eVar != null) {
            j2 = eVar.c;
        } else {
            j2 = 0;
        }
        long S2 = S(xmlPullParser, "presentationTimeOffset", j2);
        if (eVar != null) {
            j3 = eVar.d;
        } else {
            j3 = 0;
        }
        if (eVar != null) {
            j6 = eVar.e;
        }
        rb6 rb6Var = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue != null) {
            String[] split = attributeValue.split("-");
            j5 = Long.parseLong(split[0]);
            j4 = (Long.parseLong(split[1]) - j5) + 1;
        } else {
            j4 = j6;
            j5 = j3;
        }
        if (eVar != null) {
            rb6Var = eVar.a;
        }
        do {
            xmlPullParser.next();
            if (l69.f(xmlPullParser, "Initialization")) {
                rb6Var = O(xmlPullParser);
            } else {
                t(xmlPullParser);
            }
        } while (!l69.d(xmlPullParser, "SegmentBase"));
        return m(rb6Var, S, S2, j5, j4);
    }

    public EventMessage c(String str, String str2, long j, long j2, byte[] bArr) {
        return new EventMessage(str, str2, j2, j, bArr);
    }

    public m17.b c0(XmlPullParser xmlPullParser, m17.b bVar, long j) {
        long j2;
        long j3;
        long j4;
        long j5 = 1;
        if (bVar != null) {
            j2 = bVar.b;
        } else {
            j2 = 1;
        }
        long S = S(xmlPullParser, "timescale", j2);
        if (bVar != null) {
            j3 = bVar.c;
        } else {
            j3 = 0;
        }
        long S2 = S(xmlPullParser, "presentationTimeOffset", j3);
        if (bVar != null) {
            j4 = bVar.e;
        } else {
            j4 = C.TIME_UNSET;
        }
        long S3 = S(xmlPullParser, IntentUtil.DURATION, j4);
        if (bVar != null) {
            j5 = bVar.d;
        }
        long S4 = S(xmlPullParser, "startNumber", j5);
        List list = null;
        List list2 = null;
        rb6 rb6Var = null;
        do {
            xmlPullParser.next();
            if (l69.f(xmlPullParser, "Initialization")) {
                rb6Var = O(xmlPullParser);
            } else if (l69.f(xmlPullParser, "SegmentTimeline")) {
                list = e0(xmlPullParser, S, j);
            } else if (l69.f(xmlPullParser, "SegmentURL")) {
                if (list2 == null) {
                    list2 = new ArrayList();
                }
                list2.add(f0(xmlPullParser));
            } else {
                t(xmlPullParser);
            }
        } while (!l69.d(xmlPullParser, "SegmentList"));
        if (bVar != null) {
            if (rb6Var == null) {
                rb6Var = bVar.a;
            }
            if (list == null) {
                list = bVar.f;
            }
            if (list2 == null) {
                list2 = bVar.g;
            }
        }
        return j(rb6Var, S, S2, S4, S3, list, list2);
    }

    public u52 d(String str, String str2, long j, long[] jArr, EventMessage[] eventMessageArr) {
        return new u52(str, str2, j, jArr, eventMessageArr);
    }

    public m17.c d0(XmlPullParser xmlPullParser, m17.c cVar, List list, long j) {
        long j2;
        long j3;
        long j4;
        mg8 mg8Var;
        mg8 mg8Var2;
        long j5 = 1;
        if (cVar != null) {
            j2 = cVar.b;
        } else {
            j2 = 1;
        }
        long S = S(xmlPullParser, "timescale", j2);
        if (cVar != null) {
            j3 = cVar.c;
        } else {
            j3 = 0;
        }
        long S2 = S(xmlPullParser, "presentationTimeOffset", j3);
        if (cVar != null) {
            j4 = cVar.e;
        } else {
            j4 = C.TIME_UNSET;
        }
        long S3 = S(xmlPullParser, IntentUtil.DURATION, j4);
        if (cVar != null) {
            j5 = cVar.d;
        }
        long S4 = S(xmlPullParser, "startNumber", j5);
        long R = R(list);
        List list2 = null;
        if (cVar != null) {
            mg8Var = cVar.h;
        } else {
            mg8Var = null;
        }
        mg8 k0 = k0(xmlPullParser, "media", mg8Var);
        if (cVar != null) {
            mg8Var2 = cVar.g;
        } else {
            mg8Var2 = null;
        }
        mg8 k02 = k0(xmlPullParser, "initialization", mg8Var2);
        rb6 rb6Var = null;
        do {
            xmlPullParser.next();
            if (l69.f(xmlPullParser, "Initialization")) {
                rb6Var = O(xmlPullParser);
            } else if (l69.f(xmlPullParser, "SegmentTimeline")) {
                list2 = e0(xmlPullParser, S, j);
            } else {
                t(xmlPullParser);
            }
        } while (!l69.d(xmlPullParser, "SegmentTemplate"));
        if (cVar != null) {
            if (rb6Var == null) {
                rb6Var = cVar.a;
            }
            if (list2 == null) {
                list2 = cVar.f;
            }
        }
        return k(rb6Var, S, S2, S4, R, S3, list2, k02, k0);
    }

    public Format e(String str, String str2, int i, int i2, float f, int i3, int i4, int i5, String str3, List list, List list2, String str4, List list3, List list4) {
        String str5;
        int i6;
        int B;
        String s = s(str2, str4);
        int g0 = g0(list);
        int a0 = a0(list) | Y(list2) | Z(list3) | Z(list4);
        if (s != null) {
            String J = MimeTypes.AUDIO_E_AC3.equals(s) ? J(list4) : s;
            if (ys4.n(J)) {
                return Format.M(str, null, str2, J, str4, null, i5, i, i2, f, null, g0, a0);
            }
            if (ys4.l(J)) {
                return Format.s(str, null, str2, J, str4, null, i5, i3, i4, null, g0, a0, str3);
            }
            if (u(J)) {
                if (MimeTypes.APPLICATION_CEA608.equals(J)) {
                    B = A(list2);
                } else if (MimeTypes.APPLICATION_CEA708.equals(J)) {
                    B = B(list2);
                } else {
                    i6 = -1;
                    return Format.H(str, null, str2, J, str4, i5, g0, a0, str3, i6);
                }
                i6 = B;
                return Format.H(str, null, str2, J, str4, i5, g0, a0, str3, i6);
            }
            str5 = J;
        } else {
            str5 = s;
        }
        return Format.C(str, null, str2, str5, str4, i5, g0, a0, str3);
    }

    public List e0(XmlPullParser xmlPullParser, long j, long j2) {
        ArrayList arrayList = new ArrayList();
        long j3 = 0;
        long j4 = -9223372036854775807L;
        boolean z = false;
        int i = 0;
        do {
            xmlPullParser.next();
            if (l69.f(xmlPullParser, "S")) {
                long S = S(xmlPullParser, "t", C.TIME_UNSET);
                if (z) {
                    j3 = a(arrayList, j3, j4, i, S);
                }
                if (S == C.TIME_UNSET) {
                    S = j3;
                }
                j4 = S(xmlPullParser, "d", C.TIME_UNSET);
                i = P(xmlPullParser, CampaignEx.JSON_KEY_AD_R, 0);
                j3 = S;
                z = true;
            } else {
                t(xmlPullParser);
            }
        } while (!l69.d(xmlPullParser, "SegmentTimeline"));
        if (z) {
            a(arrayList, j3, j4, i, ni8.E0(j2, j, 1000L));
        }
        return arrayList;
    }

    public mb1 f(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, m56 m56Var, yh8 yh8Var, Uri uri, List list) {
        return new mb1(j, j2, j3, z, j4, j5, j6, j7, m56Var, yh8Var, uri, list);
    }

    public rb6 f0(XmlPullParser xmlPullParser) {
        return W(xmlPullParser, "media", "mediaRange");
    }

    public do5 g(String str, long j, List list, List list2, tk1 tk1Var) {
        return new do5(str, j, list, list2, tk1Var);
    }

    public int g0(List list) {
        for (int i = 0; i < list.size(); i++) {
            tk1 tk1Var = (tk1) list.get(i);
            if ("urn:mpeg:dash:role:2011".equalsIgnoreCase(tk1Var.a) && "main".equals(tk1Var.b)) {
                return 1;
            }
        }
        return 0;
    }

    public rb6 h(String str, long j, long j2) {
        return new rb6(str, j, j2);
    }

    public bi6 i(a aVar, String str, String str2, ArrayList arrayList, ArrayList arrayList2) {
        Format format = aVar.a;
        if (str != null) {
            format = format.i(str);
        }
        String str3 = aVar.d;
        if (str3 != null) {
            str2 = str3;
        }
        ArrayList arrayList3 = aVar.e;
        arrayList3.addAll(arrayList);
        if (!arrayList3.isEmpty()) {
            q(arrayList3);
            format = format.d(new DrmInitData(str2, arrayList3));
        }
        ArrayList arrayList4 = aVar.f;
        arrayList4.addAll(arrayList2);
        return bi6.k(aVar.g, format, aVar.b, aVar.c, arrayList4);
    }

    public m17.b j(rb6 rb6Var, long j, long j2, long j3, long j4, List list, List list2) {
        return new m17.b(rb6Var, j, j2, j3, j4, list, list2);
    }

    public int j0(String str) {
        if (str == null) {
            return 0;
        }
        char c2 = 65535;
        switch (str.hashCode()) {
            case 49:
                if (str.equals("1")) {
                    c2 = 0;
                    break;
                }
                break;
            case 50:
                if (str.equals(MBridgeConstans.API_REUQEST_CATEGORY_APP)) {
                    c2 = 1;
                    break;
                }
                break;
            case 51:
                if (str.equals("3")) {
                    c2 = 2;
                    break;
                }
                break;
            case 52:
                if (str.equals("4")) {
                    c2 = 3;
                    break;
                }
                break;
            case 54:
                if (str.equals("6")) {
                    c2 = 4;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return 512;
            case 1:
                return 2048;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 1;
            default:
                return 0;
        }
    }

    public m17.c k(rb6 rb6Var, long j, long j2, long j3, long j4, long j5, List list, mg8 mg8Var, mg8 mg8Var2) {
        return new m17.c(rb6Var, j, j2, j3, j4, j5, list, mg8Var, mg8Var2);
    }

    public mg8 k0(XmlPullParser xmlPullParser, String str, mg8 mg8Var) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue != null) {
            return mg8.b(attributeValue);
        }
        return mg8Var;
    }

    public m17.d l(long j, long j2) {
        return new m17.d(j, j2);
    }

    public yh8 l0(XmlPullParser xmlPullParser) {
        return n(xmlPullParser.getAttributeValue(null, "schemeIdUri"), xmlPullParser.getAttributeValue(null, "value"));
    }

    public m17.e m(rb6 rb6Var, long j, long j2, long j3, long j4) {
        return new m17.e(rb6Var, j, j2, j3, j4);
    }

    public yh8 n(String str, String str2) {
        return new yh8(str, str2);
    }

    public int r(Format format) {
        String str = format.i;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (ys4.n(str)) {
            return 2;
        }
        if (ys4.l(str)) {
            return 1;
        }
        if (!u(str)) {
            return -1;
        }
        return 3;
    }

    @Override // com.google.android.exoplayer2.upstream.h.a
    /* renamed from: v */
    public mb1 parse(Uri uri, InputStream inputStream) {
        try {
            XmlPullParser newPullParser = this.a.newPullParser();
            newPullParser.setInput(inputStream, null);
            if (newPullParser.next() == 2 && "MPD".equals(newPullParser.getName())) {
                return T(newPullParser, uri.toString());
            }
            throw new ParserException("inputStream does not contain a valid media presentation description");
        } catch (XmlPullParserException e) {
            throw new ParserException(e);
        }
    }

    public zc w(XmlPullParser xmlPullParser, String str, m17 m17Var, long j) {
        String str2;
        String str3;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        String str4;
        String str5;
        nb1 nb1Var;
        int i;
        ArrayList arrayList7;
        XmlPullParser xmlPullParser2;
        ArrayList arrayList8;
        m17 d0;
        nb1 nb1Var2 = this;
        XmlPullParser xmlPullParser3 = xmlPullParser;
        int P = P(xmlPullParser3, "id", -1);
        int D = D(xmlPullParser);
        String str6 = null;
        String attributeValue = xmlPullParser3.getAttributeValue(null, "mimeType");
        String attributeValue2 = xmlPullParser3.getAttributeValue(null, "codecs");
        int P2 = P(xmlPullParser3, "width", -1);
        int P3 = P(xmlPullParser3, "height", -1);
        float N = N(xmlPullParser3, -1.0f);
        int P4 = P(xmlPullParser3, "audioSamplingRate", -1);
        String str7 = GuardianManager.LANG;
        String attributeValue3 = xmlPullParser3.getAttributeValue(null, GuardianManager.LANG);
        String attributeValue4 = xmlPullParser3.getAttributeValue(null, "label");
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        String str8 = str;
        m17 m17Var2 = m17Var;
        String str9 = attributeValue4;
        String str10 = null;
        int i2 = -1;
        boolean z = false;
        int i3 = D;
        while (true) {
            xmlPullParser.next();
            if (l69.f(xmlPullParser3, "BaseURL")) {
                if (!z) {
                    z = true;
                    str8 = nb1Var2.z(xmlPullParser3, str8);
                    arrayList = arrayList14;
                    arrayList2 = arrayList13;
                    arrayList3 = arrayList12;
                    arrayList4 = arrayList11;
                    arrayList6 = arrayList9;
                    str4 = str7;
                    str5 = str6;
                    xmlPullParser2 = xmlPullParser3;
                    nb1Var = nb1Var2;
                    i = i3;
                    arrayList7 = arrayList15;
                    arrayList8 = arrayList10;
                }
                str2 = attributeValue3;
                str3 = str8;
                arrayList = arrayList14;
                arrayList2 = arrayList13;
                arrayList3 = arrayList12;
                arrayList4 = arrayList11;
                arrayList6 = arrayList9;
                str4 = str7;
                str5 = str6;
                xmlPullParser2 = xmlPullParser3;
                nb1Var = nb1Var2;
                i = i3;
                arrayList7 = arrayList15;
                arrayList8 = arrayList10;
                attributeValue3 = str2;
                str8 = str3;
            } else {
                if (l69.f(xmlPullParser3, "ContentProtection")) {
                    Pair C = C(xmlPullParser);
                    Object obj = C.first;
                    if (obj != null) {
                        str10 = (String) obj;
                    }
                    Object obj2 = C.second;
                    if (obj2 != null) {
                        arrayList9.add((DrmInitData.SchemeData) obj2);
                    }
                } else if (l69.f(xmlPullParser3, "ContentComponent")) {
                    attributeValue3 = p(attributeValue3, xmlPullParser3.getAttributeValue(str6, str7));
                    arrayList = arrayList14;
                    arrayList2 = arrayList13;
                    arrayList3 = arrayList12;
                    arrayList4 = arrayList11;
                    arrayList6 = arrayList9;
                    str4 = str7;
                    str5 = str6;
                    xmlPullParser2 = xmlPullParser3;
                    nb1Var = nb1Var2;
                    i = o(i3, D(xmlPullParser));
                    arrayList7 = arrayList15;
                    arrayList8 = arrayList10;
                } else {
                    if (l69.f(xmlPullParser3, "Role")) {
                        arrayList12.add(G(xmlPullParser3, "Role"));
                    } else if (l69.f(xmlPullParser3, "AudioChannelConfiguration")) {
                        i2 = y(xmlPullParser);
                    } else if (l69.f(xmlPullParser3, "Accessibility")) {
                        arrayList11.add(G(xmlPullParser3, "Accessibility"));
                    } else if (l69.f(xmlPullParser3, "EssentialProperty")) {
                        arrayList13.add(G(xmlPullParser3, "EssentialProperty"));
                    } else if (l69.f(xmlPullParser3, "SupplementalProperty")) {
                        arrayList14.add(G(xmlPullParser3, "SupplementalProperty"));
                    } else {
                        if (l69.f(xmlPullParser3, "Representation")) {
                            str2 = attributeValue3;
                            str3 = str8;
                            arrayList = arrayList14;
                            arrayList2 = arrayList13;
                            arrayList3 = arrayList12;
                            arrayList4 = arrayList11;
                            arrayList5 = arrayList10;
                            arrayList6 = arrayList9;
                            str4 = str7;
                            str5 = str6;
                            a X = X(xmlPullParser, str8, attributeValue, attributeValue2, P2, P3, N, i2, P4, str2, arrayList3, arrayList4, arrayList2, arrayList, m17Var2, j);
                            nb1Var = this;
                            int o2 = o(i3, nb1Var.r(X.a));
                            arrayList7 = arrayList15;
                            arrayList7.add(X);
                            xmlPullParser2 = xmlPullParser;
                            i = o2;
                        } else {
                            str2 = attributeValue3;
                            str3 = str8;
                            arrayList = arrayList14;
                            arrayList2 = arrayList13;
                            arrayList3 = arrayList12;
                            arrayList4 = arrayList11;
                            arrayList5 = arrayList10;
                            arrayList6 = arrayList9;
                            str4 = str7;
                            str5 = str6;
                            nb1Var = nb1Var2;
                            i = i3;
                            arrayList7 = arrayList15;
                            xmlPullParser2 = xmlPullParser;
                            if (l69.f(xmlPullParser2, "SegmentBase")) {
                                d0 = nb1Var.b0(xmlPullParser2, (m17.e) m17Var2);
                            } else if (l69.f(xmlPullParser2, "SegmentList")) {
                                d0 = nb1Var.c0(xmlPullParser2, (m17.b) m17Var2, j);
                            } else if (l69.f(xmlPullParser2, "SegmentTemplate")) {
                                d0 = d0(xmlPullParser, (m17.c) m17Var2, arrayList, j);
                            } else {
                                if (l69.f(xmlPullParser2, "InbandEventStream")) {
                                    arrayList8 = arrayList5;
                                    arrayList8.add(G(xmlPullParser2, "InbandEventStream"));
                                } else {
                                    arrayList8 = arrayList5;
                                    if (l69.f(xmlPullParser2, "Label")) {
                                        str9 = Q(xmlPullParser);
                                    } else if (l69.e(xmlPullParser)) {
                                        x(xmlPullParser);
                                    }
                                }
                                attributeValue3 = str2;
                                str8 = str3;
                            }
                            m17Var2 = d0;
                        }
                        attributeValue3 = str2;
                        str8 = str3;
                        arrayList8 = arrayList5;
                    }
                    str2 = attributeValue3;
                    str3 = str8;
                    arrayList = arrayList14;
                    arrayList2 = arrayList13;
                    arrayList3 = arrayList12;
                    arrayList4 = arrayList11;
                    arrayList6 = arrayList9;
                    str4 = str7;
                    str5 = str6;
                    xmlPullParser2 = xmlPullParser3;
                    nb1Var = nb1Var2;
                    i = i3;
                    arrayList7 = arrayList15;
                    arrayList8 = arrayList10;
                    attributeValue3 = str2;
                    str8 = str3;
                }
                arrayList = arrayList14;
                arrayList2 = arrayList13;
                arrayList3 = arrayList12;
                arrayList4 = arrayList11;
                arrayList6 = arrayList9;
                str4 = str7;
                str5 = str6;
                xmlPullParser2 = xmlPullParser3;
                nb1Var = nb1Var2;
                i = i3;
                arrayList7 = arrayList15;
                arrayList8 = arrayList10;
            }
            if (l69.d(xmlPullParser2, "AdaptationSet")) {
                break;
            }
            i3 = i;
            nb1Var2 = nb1Var;
            arrayList15 = arrayList7;
            xmlPullParser3 = xmlPullParser2;
            arrayList10 = arrayList8;
            arrayList14 = arrayList;
            arrayList13 = arrayList2;
            arrayList12 = arrayList3;
            arrayList11 = arrayList4;
            arrayList9 = arrayList6;
            str7 = str4;
            str6 = str5;
        }
        ArrayList arrayList16 = new ArrayList(arrayList7.size());
        for (int i4 = 0; i4 < arrayList7.size(); i4++) {
            arrayList16.add(i((a) arrayList7.get(i4), str9, str10, arrayList6, arrayList8));
        }
        return b(P, i, arrayList16, arrayList4, arrayList2, arrayList);
    }

    public void x(XmlPullParser xmlPullParser) {
        t(xmlPullParser);
    }

    public int y(XmlPullParser xmlPullParser) {
        String h0 = h0(xmlPullParser, "schemeIdUri", null);
        int i = -1;
        if ("urn:mpeg:dash:23003:3:audio_channel_configuration:2011".equals(h0)) {
            i = P(xmlPullParser, "value", -1);
        } else if ("tag:dolby.com,2014:dash:audio_channel_configuration:2011".equals(h0) || "urn:dolby:dash:audio_channel_configuration:2011".equals(h0)) {
            i = H(xmlPullParser);
        }
        do {
            xmlPullParser.next();
        } while (!l69.d(xmlPullParser, "AudioChannelConfiguration"));
        return i;
    }

    public String z(XmlPullParser xmlPullParser, String str) {
        return nf8.c(str, i0(xmlPullParser, "BaseURL"));
    }
}
