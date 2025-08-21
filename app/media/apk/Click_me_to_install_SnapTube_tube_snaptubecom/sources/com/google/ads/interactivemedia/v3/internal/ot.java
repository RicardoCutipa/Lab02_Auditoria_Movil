package com.google.ads.interactivemedia.v3.internal;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.pubnative.library.request.PubnativeAsset;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
/* loaded from: classes2.dex */
public final class ot extends DefaultHandler implements tv<tc> {
    private static final Pattern a = Pattern.compile("(\\d+)(?:/(\\d+))?");
    private static final Pattern b = Pattern.compile("CC([1-4])=.*");
    private static final Pattern c = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");
    private final XmlPullParserFactory d;

    public ot() {
        try {
            this.d = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    private static int a(XmlPullParser xmlPullParser) {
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
        return "text".equals(attributeValue) ? 3 : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:341:0x07fd  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0800 A[Catch: XmlPullParserException -> 0x02d8, TryCatch #6 {XmlPullParserException -> 0x02d8, blocks: (B:80:0x02af, B:91:0x030d, B:93:0x0317, B:94:0x031b, B:96:0x031f, B:102:0x034d, B:108:0x035f, B:107:0x0358, B:113:0x038d, B:117:0x03bc, B:121:0x03d5, B:125:0x03e5, B:131:0x03f8, B:132:0x0456, B:135:0x0465, B:180:0x053b, B:182:0x0543, B:184:0x0549, B:213:0x05ad, B:217:0x05b9, B:219:0x05cd, B:225:0x05ef, B:227:0x05f5, B:229:0x0605, B:230:0x060c, B:232:0x0615, B:234:0x061d, B:236:0x062b, B:274:0x069b, B:275:0x069c, B:237:0x0635, B:239:0x0641, B:241:0x0645, B:242:0x064a, B:244:0x064e, B:247:0x0658, B:250:0x0662, B:253:0x066c, B:256:0x0676, B:276:0x06a4, B:278:0x06a9, B:281:0x06b2, B:283:0x06b8, B:285:0x06c8, B:288:0x06d5, B:290:0x06da, B:292:0x06e0, B:343:0x0807, B:345:0x081c, B:355:0x083c, B:348:0x0826, B:351:0x0830, B:342:0x0800, B:294:0x06f6, B:296:0x06fc, B:297:0x0715, B:299:0x071b, B:302:0x0724, B:304:0x072a, B:306:0x073a, B:308:0x073e, B:310:0x074a, B:338:0x07d3, B:311:0x0754, B:313:0x0764, B:315:0x076e, B:314:0x0769, B:316:0x0771, B:319:0x0778, B:322:0x0781, B:324:0x0787, B:326:0x0797, B:328:0x079b, B:330:0x07a7, B:331:0x07b1, B:333:0x07c1, B:335:0x07cb, B:334:0x07c6, B:336:0x07ce, B:339:0x07e7, B:222:0x05d9, B:185:0x054e, B:187:0x0554, B:188:0x0559, B:191:0x0561, B:194:0x056b, B:197:0x0576, B:200:0x0581, B:203:0x058b, B:206:0x0596, B:208:0x059e, B:138:0x0486, B:140:0x0490, B:141:0x049f, B:153:0x04d4, B:159:0x04e9, B:165:0x04fc, B:167:0x0504, B:169:0x050c, B:170:0x0510, B:172:0x0514, B:173:0x051a, B:175:0x0520, B:176:0x0528, B:178:0x052e, B:179:0x0536, B:426:0x0a1f, B:427:0x0a43, B:429:0x0a4e, B:430:0x0a90, B:453:0x0b42, B:457:0x0b54, B:459:0x0b87, B:461:0x0b8f, B:462:0x0b9c, B:464:0x0ba2, B:465:0x0bbb, B:456:0x0b50, B:458:0x0b77, B:467:0x0bdd), top: B:535:0x02af }] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x081c A[Catch: XmlPullParserException -> 0x02d8, TryCatch #6 {XmlPullParserException -> 0x02d8, blocks: (B:80:0x02af, B:91:0x030d, B:93:0x0317, B:94:0x031b, B:96:0x031f, B:102:0x034d, B:108:0x035f, B:107:0x0358, B:113:0x038d, B:117:0x03bc, B:121:0x03d5, B:125:0x03e5, B:131:0x03f8, B:132:0x0456, B:135:0x0465, B:180:0x053b, B:182:0x0543, B:184:0x0549, B:213:0x05ad, B:217:0x05b9, B:219:0x05cd, B:225:0x05ef, B:227:0x05f5, B:229:0x0605, B:230:0x060c, B:232:0x0615, B:234:0x061d, B:236:0x062b, B:274:0x069b, B:275:0x069c, B:237:0x0635, B:239:0x0641, B:241:0x0645, B:242:0x064a, B:244:0x064e, B:247:0x0658, B:250:0x0662, B:253:0x066c, B:256:0x0676, B:276:0x06a4, B:278:0x06a9, B:281:0x06b2, B:283:0x06b8, B:285:0x06c8, B:288:0x06d5, B:290:0x06da, B:292:0x06e0, B:343:0x0807, B:345:0x081c, B:355:0x083c, B:348:0x0826, B:351:0x0830, B:342:0x0800, B:294:0x06f6, B:296:0x06fc, B:297:0x0715, B:299:0x071b, B:302:0x0724, B:304:0x072a, B:306:0x073a, B:308:0x073e, B:310:0x074a, B:338:0x07d3, B:311:0x0754, B:313:0x0764, B:315:0x076e, B:314:0x0769, B:316:0x0771, B:319:0x0778, B:322:0x0781, B:324:0x0787, B:326:0x0797, B:328:0x079b, B:330:0x07a7, B:331:0x07b1, B:333:0x07c1, B:335:0x07cb, B:334:0x07c6, B:336:0x07ce, B:339:0x07e7, B:222:0x05d9, B:185:0x054e, B:187:0x0554, B:188:0x0559, B:191:0x0561, B:194:0x056b, B:197:0x0576, B:200:0x0581, B:203:0x058b, B:206:0x0596, B:208:0x059e, B:138:0x0486, B:140:0x0490, B:141:0x049f, B:153:0x04d4, B:159:0x04e9, B:165:0x04fc, B:167:0x0504, B:169:0x050c, B:170:0x0510, B:172:0x0514, B:173:0x051a, B:175:0x0520, B:176:0x0528, B:178:0x052e, B:179:0x0536, B:426:0x0a1f, B:427:0x0a43, B:429:0x0a4e, B:430:0x0a90, B:453:0x0b42, B:457:0x0b54, B:459:0x0b87, B:461:0x0b8f, B:462:0x0b9c, B:464:0x0ba2, B:465:0x0bbb, B:456:0x0b50, B:458:0x0b77, B:467:0x0bdd), top: B:535:0x02af }] */
    /* JADX WARN: Removed duplicated region for block: B:420:0x09dc A[LOOP:3: B:77:0x02a4->B:420:0x09dc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:496:0x0c95 A[LOOP:2: B:66:0x01bc->B:496:0x0c95, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:518:0x0d0e A[LOOP:0: B:30:0x00a5->B:518:0x0d0e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:541:0x0cd4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:544:0x0c21 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:545:0x08f0 A[SYNTHETIC] */
    @Override // com.google.ads.interactivemedia.v3.internal.tv
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.ads.interactivemedia.v3.internal.tc a(android.net.Uri r108, java.io.InputStream r109) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 3420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.ot.a(android.net.Uri, java.io.InputStream):com.google.ads.interactivemedia.v3.internal.tc");
    }

    private final List<pf> c(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        long j = 0;
        do {
            xmlPullParser.next();
            if (qi.b(xmlPullParser, "S")) {
                j = c(xmlPullParser, "t", j);
                long c2 = c(xmlPullParser, "d", C.TIME_UNSET);
                int a2 = a(xmlPullParser, CampaignEx.JSON_KEY_AD_R, 0) + 1;
                for (int i = 0; i < a2; i++) {
                    arrayList.add(new pf(j, c2));
                    j += c2;
                }
            } else {
                f(xmlPullParser);
            }
        } while (!qi.a(xmlPullParser, "SegmentTimeline"));
        return arrayList;
    }

    private final ox d(XmlPullParser xmlPullParser) {
        return a(xmlPullParser, "sourceURL", "range");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static int e(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String d;
        char c2;
        int i = 2;
        String b2 = b(xmlPullParser, "schemeIdUri", (String) null);
        if ("urn:mpeg:dash:23003:3:audio_channel_configuration:2011".equals(b2)) {
            i = a(xmlPullParser, "value", -1);
        } else {
            if ("tag:dolby.com,2014:dash:audio_channel_configuration:2011".equals(b2) && (d = vf.d(xmlPullParser.getAttributeValue(null, "value"))) != null) {
                switch (d.hashCode()) {
                    case 1596796:
                        if (d.equals("4000")) {
                            c2 = 0;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 2937391:
                        if (d.equals("a000")) {
                            c2 = 1;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 3094035:
                        if (d.equals("f801")) {
                            c2 = 2;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 3133436:
                        if (d.equals("fa01")) {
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
                        i = 1;
                        break;
                    case 2:
                        i = 6;
                        break;
                    case 3:
                        i = 8;
                        break;
                }
            }
            i = -1;
        }
        do {
            xmlPullParser.next();
        } while (!qi.a(xmlPullParser, "AudioChannelConfiguration"));
        return i;
    }

    private static void f(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        if (!qi.b(xmlPullParser)) {
            return;
        }
        int i = 1;
        while (i != 0) {
            xmlPullParser.next();
            if (qi.b(xmlPullParser)) {
                i++;
            } else if (qi.a(xmlPullParser)) {
                i--;
            }
        }
    }

    private final pg a(XmlPullParser xmlPullParser, pg pgVar) throws XmlPullParserException, IOException {
        long j;
        long j2;
        long c2 = c(xmlPullParser, "timescale", pgVar != null ? pgVar.b : 1L);
        long c3 = c(xmlPullParser, "presentationTimeOffset", pgVar != null ? pgVar.c : 0L);
        long j3 = pgVar != null ? pgVar.d : 0L;
        long j4 = pgVar != null ? pgVar.e : 0L;
        String attributeValue = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue != null) {
            String[] split = attributeValue.split("-");
            j2 = Long.parseLong(split[0]);
            j = (Long.parseLong(split[1]) - j2) + 1;
        } else {
            j = j4;
            j2 = j3;
        }
        ox oxVar = pgVar != null ? pgVar.a : null;
        do {
            xmlPullParser.next();
            if (qi.b(xmlPullParser, "Initialization")) {
                oxVar = d(xmlPullParser);
            } else {
                f(xmlPullParser);
            }
        } while (!qi.a(xmlPullParser, "SegmentBase"));
        return new pg(oxVar, c2, c3, j2, j);
    }

    private static long c(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : Long.parseLong(attributeValue);
    }

    private final pd a(XmlPullParser xmlPullParser, pd pdVar) throws XmlPullParserException, IOException {
        long c2 = c(xmlPullParser, "timescale", pdVar != null ? pdVar.b : 1L);
        long c3 = c(xmlPullParser, "presentationTimeOffset", pdVar != null ? pdVar.c : 0L);
        long c4 = c(xmlPullParser, IntentUtil.DURATION, pdVar != null ? pdVar.e : C.TIME_UNSET);
        long c5 = c(xmlPullParser, "startNumber", pdVar != null ? pdVar.d : 1L);
        List list = null;
        ox oxVar = null;
        List<pf> list2 = null;
        do {
            xmlPullParser.next();
            if (qi.b(xmlPullParser, "Initialization")) {
                oxVar = d(xmlPullParser);
            } else if (qi.b(xmlPullParser, "SegmentTimeline")) {
                list2 = c(xmlPullParser);
            } else if (qi.b(xmlPullParser, "SegmentURL")) {
                if (list == null) {
                    list = new ArrayList();
                }
                list.add(a(xmlPullParser, "media", "mediaRange"));
            } else {
                f(xmlPullParser);
            }
        } while (!qi.a(xmlPullParser, "SegmentList"));
        if (pdVar != null) {
            if (oxVar == null) {
                oxVar = pdVar.a;
            }
            if (list2 == null) {
                list2 = pdVar.f;
            }
            if (list == null) {
                list = pdVar.g;
            }
        }
        return new pd(oxVar, c2, c3, c5, c4, list2, list);
    }

    private final pe a(XmlPullParser xmlPullParser, pe peVar) throws XmlPullParserException, IOException {
        long c2 = c(xmlPullParser, "timescale", peVar != null ? peVar.b : 1L);
        long c3 = c(xmlPullParser, "presentationTimeOffset", peVar != null ? peVar.c : 0L);
        long c4 = c(xmlPullParser, IntentUtil.DURATION, peVar != null ? peVar.e : C.TIME_UNSET);
        long c5 = c(xmlPullParser, "startNumber", peVar != null ? peVar.d : 1L);
        ox oxVar = null;
        pi a2 = a(xmlPullParser, "media", peVar != null ? peVar.h : null);
        pi a3 = a(xmlPullParser, "initialization", peVar != null ? peVar.g : null);
        List<pf> list = null;
        do {
            xmlPullParser.next();
            if (qi.b(xmlPullParser, "Initialization")) {
                oxVar = d(xmlPullParser);
            } else if (qi.b(xmlPullParser, "SegmentTimeline")) {
                list = c(xmlPullParser);
            } else {
                f(xmlPullParser);
            }
        } while (!qi.a(xmlPullParser, "SegmentTemplate"));
        if (peVar != null) {
            if (oxVar == null) {
                oxVar = peVar.a;
            }
            if (list == null) {
                list = peVar.f;
            }
        }
        return new pe(oxVar, c2, c3, c5, c4, list, a3, a2);
    }

    private static pi a(XmlPullParser xmlPullParser, String str, pi piVar) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue != null ? pi.a(attributeValue) : piVar;
    }

    private final ox a(XmlPullParser xmlPullParser, String str, String str2) {
        long j;
        long j2;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        if (attributeValue2 != null) {
            String[] split = attributeValue2.split("-");
            j = Long.parseLong(split[0]);
            if (split.length == 2) {
                j2 = (Long.parseLong(split[1]) - j) + 1;
                return new ox(attributeValue, j, j2);
            }
        } else {
            j = 0;
        }
        j2 = -1;
        return new ox(attributeValue, j, j2);
    }

    private static int a(String str) {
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
                return 1024;
            case 2:
                return 512;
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

    private static int a(int i, int i2) {
        if (i == -1) {
            return i2;
        }
        if (i2 == -1) {
            return i;
        }
        qi.c(i == i2);
        return i;
    }

    private static ou a(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String b2 = b(xmlPullParser, "schemeIdUri", "");
        String b3 = b(xmlPullParser, "value", (String) null);
        String b4 = b(xmlPullParser, "id", (String) null);
        do {
            xmlPullParser.next();
        } while (!qi.a(xmlPullParser, str));
        return new ou(b2, b3, b4);
    }

    private static float a(XmlPullParser xmlPullParser, float f) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue != null) {
            Matcher matcher = a.matcher(attributeValue);
            if (matcher.matches()) {
                int parseInt = Integer.parseInt(matcher.group(1));
                String group = matcher.group(2);
                return !TextUtils.isEmpty(group) ? parseInt / Integer.parseInt(group) : parseInt;
            }
            return f;
        }
        return f;
    }

    private static long a(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : vf.f(attributeValue);
    }

    private static int a(XmlPullParser xmlPullParser, String str, int i) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? i : Integer.parseInt(attributeValue);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0126 A[LOOP:1: B:38:0x0088->B:77:0x0126, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0117 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.util.Pair<java.lang.String, com.google.ads.interactivemedia.v3.internal.fa.a> b(org.xmlpull.v1.XmlPullParser r14) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.ot.b(org.xmlpull.v1.XmlPullParser):android.util.Pair");
    }

    private static boolean b(String str) {
        return un.c(str) || MimeTypes.APPLICATION_TTML.equals(str) || MimeTypes.APPLICATION_MP4VTT.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str) || MimeTypes.APPLICATION_CEA608.equals(str);
    }

    private static long b(XmlPullParser xmlPullParser, String str, long j) throws ca {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? C.TIME_UNSET : vf.g(attributeValue);
    }

    private static String b(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        xmlPullParser.next();
        return qi.b(str, xmlPullParser.getText());
    }

    private static String b(XmlPullParser xmlPullParser, String str, String str2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? str2 : attributeValue;
    }
}
