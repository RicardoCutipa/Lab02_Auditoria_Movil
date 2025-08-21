package com.bytedance.sdk.openadsdk.core.dms.EW.EW;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.core.dms.EW.EW.oA;
import com.bytedance.sdk.openadsdk.core.dms.NP.lc;
import com.bytedance.sdk.openadsdk.core.dms.lc.EW;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import io.intercom.android.sdk.models.carousel.ActionType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
/* loaded from: classes.dex */
public class lc {
    public static void EW(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.dms.EW ew, int i, double d) throws IOException, XmlPullParserException {
        boolean z = false;
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("Linear")) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                if (z && TextUtils.isEmpty(ew.oIF())) {
                    oA.EW(xmlPullParser);
                }
                String name = xmlPullParser.getName();
                name.hashCode();
                char c = 65535;
                switch (name.hashCode()) {
                    case -2049897434:
                        if (name.equals("VideoClicks")) {
                            c = 0;
                            break;
                        }
                        break;
                    case -1927368268:
                        if (name.equals("Duration")) {
                            c = 1;
                            break;
                        }
                        break;
                    case -385055469:
                        if (name.equals("MediaFiles")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 70476538:
                        if (name.equals("Icons")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 611554000:
                        if (name.equals("TrackingEvents")) {
                            c = 4;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        EW(xmlPullParser, ew);
                        continue;
                    case 1:
                        ew.EW(NP(xmlPullParser));
                        continue;
                    case 2:
                        EW(xmlPullParser, i, d, ew);
                        z = true;
                        continue;
                    case 3:
                        com.bytedance.sdk.openadsdk.core.dms.NP EW = EW(xmlPullParser);
                        if (EW == null) {
                            continue;
                        } else if (ew.NP() != null) {
                            break;
                        } else {
                            ew.EW(EW);
                            break;
                        }
                    case 4:
                        EW(xmlPullParser, ew.EW());
                        continue;
                    default:
                        oA.EW(xmlPullParser);
                        continue;
                }
            }
        }
    }

    public static double NP(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        String[] split = oA.NP(xmlPullParser, "Duration").split(":");
        if (split.length == 3) {
            try {
                return (Integer.parseInt(split[0].trim()) * 3600) + (Integer.parseInt(split[1].trim()) * 60) + Float.parseFloat(split[2].trim());
            } catch (Exception unused) {
                return 0.0d;
            }
        }
        return 0.0d;
    }

    private static List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> lc(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        return oA.EW(xmlPullParser, "Tracking");
    }

    private static String EW(XmlPullParser xmlPullParser, int i, double d, com.bytedance.sdk.openadsdk.core.dms.EW ew) throws IOException, XmlPullParserException {
        double d2 = Double.NEGATIVE_INFINITY;
        String str = null;
        int i2 = Integer.MIN_VALUE;
        int i3 = Integer.MIN_VALUE;
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("MediaFiles")) {
                break;
            } else if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("MediaFile")) {
                String str2 = oA.oIF;
                String attributeValue = xmlPullParser.getAttributeValue(str2, "type");
                int NP = oA.NP(xmlPullParser.getAttributeValue(str2, "width"));
                int NP2 = oA.NP(xmlPullParser.getAttributeValue(str2, "height"));
                int NP3 = oA.NP(xmlPullParser.getAttributeValue(str2, "bitrate"));
                String NP4 = oA.NP(xmlPullParser, "MediaFile");
                if (NP > 0 && NP2 > 0 && com.bytedance.sdk.openadsdk.core.dms.lc.Zd.EW.contains(attributeValue) && !TextUtils.isEmpty(NP4)) {
                    double EW = com.bytedance.sdk.openadsdk.core.dms.lc.Zd.EW(i, d, NP, NP2, NP3, attributeValue);
                    if (EW > d2) {
                        str = NP4;
                        d2 = EW;
                        i2 = NP;
                        i3 = NP2;
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            ew.Zd(str);
            ew.EW(i2);
            ew.NP(i3);
        }
        return str;
    }

    public static com.bytedance.sdk.openadsdk.core.dms.NP EW(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String str;
        String str2;
        String str3;
        com.bytedance.sdk.openadsdk.core.dms.NP np;
        String str4;
        String str5;
        int i;
        com.bytedance.sdk.openadsdk.core.dms.NP np2;
        String str6;
        String str7;
        String str8;
        char c;
        EW.EnumC0159EW enumC0159EW;
        String str9;
        String str10;
        String str11 = "HTMLResource";
        String str12 = "IconClicks";
        String str13 = "StaticResource";
        String str14 = "IFrameResource";
        String str15 = "IconViewTracking";
        int i2 = 2;
        int i3 = 3;
        com.bytedance.sdk.openadsdk.core.dms.NP np3 = null;
        while (true) {
            if (xmlPullParser.getEventType() == i3 && xmlPullParser.getName().equals("Icons")) {
                return np3;
            }
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == i2 && xmlPullParser.getName().equals("Icon")) {
                String str16 = oA.oIF;
                int NP = oA.NP(xmlPullParser.getAttributeValue(str16, "width"));
                int NP2 = oA.NP(xmlPullParser.getAttributeValue(str16, "height"));
                if (NP > 0 && NP <= 300 && NP2 > 0 && NP2 <= 300) {
                    int EW = com.bytedance.sdk.openadsdk.core.dms.NP.EW.EW(xmlPullParser.getAttributeValue(str16, "offset"));
                    int EW2 = com.bytedance.sdk.openadsdk.core.dms.NP.EW.EW(xmlPullParser.getAttributeValue(str16, IntentUtil.DURATION));
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    String str17 = str14;
                    String str18 = str15;
                    oA.EW ew = null;
                    String str19 = null;
                    while (true) {
                        if (xmlPullParser.next() == i3 && xmlPullParser.getName().equals("Icon")) {
                            if (ew == null || !(np3 == null || TextUtils.isEmpty(np3.bTk()))) {
                                str9 = str12;
                                str10 = str13;
                            } else {
                                str9 = str12;
                                str10 = str13;
                                com.bytedance.sdk.openadsdk.core.dms.NP np4 = new com.bytedance.sdk.openadsdk.core.dms.NP(NP, NP2, EW, EW2, ew.NP, ew.lc, ew.EW, arrayList, arrayList2, str19);
                                oA.EW(xmlPullParser, "Icons", i3);
                                np3 = np4;
                            }
                            str15 = str18;
                            str14 = str17;
                            str12 = str9;
                            str13 = str10;
                            i2 = 2;
                        } else {
                            String str20 = str12;
                            String str21 = str13;
                            if (xmlPullParser.getEventType() == 2) {
                                String name = xmlPullParser.getName();
                                name.hashCode();
                                switch (name.hashCode()) {
                                    case -1044238411:
                                        i = EW2;
                                        str6 = str18;
                                        str7 = str17;
                                        str8 = str20;
                                        str13 = str21;
                                        if (name.equals(str6)) {
                                            c = 0;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -375340334:
                                        str7 = str17;
                                        str8 = str20;
                                        str13 = str21;
                                        if (!name.equals(str7)) {
                                            i = EW2;
                                            str6 = str18;
                                            c = 65535;
                                            break;
                                        } else {
                                            i = EW2;
                                            str6 = str18;
                                            c = 1;
                                            break;
                                        }
                                    case 676623548:
                                        str8 = str20;
                                        str13 = str21;
                                        i = EW2;
                                        str6 = str18;
                                        str7 = str17;
                                        if (name.equals(str13)) {
                                            c = 2;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1030746596:
                                        str8 = str20;
                                        i = EW2;
                                        str6 = str18;
                                        str7 = str17;
                                        str13 = str21;
                                        if (name.equals(str8)) {
                                            c = 3;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1928285401:
                                        if (name.equals(str11)) {
                                            i = EW2;
                                            str6 = str18;
                                            str7 = str17;
                                            str8 = str20;
                                            str13 = str21;
                                            c = 4;
                                            break;
                                        }
                                    default:
                                        i = EW2;
                                        str6 = str18;
                                        str7 = str17;
                                        str8 = str20;
                                        str13 = str21;
                                        c = 65535;
                                        break;
                                }
                                switch (c) {
                                    case 0:
                                        str5 = str11;
                                        np2 = np3;
                                        arrayList2.add(new lc.EW(oA.NP(xmlPullParser, str6)).EW());
                                        break;
                                    case 1:
                                        str5 = str11;
                                        np2 = np3;
                                        if (ew == null) {
                                            ew = new oA.EW(oA.NP(xmlPullParser, str7), EW.EnumC0159EW.NONE, EW.NP.IFRAME_RESOURCE);
                                            break;
                                        }
                                        oA.EW(xmlPullParser);
                                        break;
                                    case 2:
                                        str5 = str11;
                                        np2 = np3;
                                        EW.EnumC0159EW enumC0159EW2 = EW.EnumC0159EW.NONE;
                                        String lowerCase = xmlPullParser.getAttributeValue(oA.oIF, "creativeType").toLowerCase();
                                        Set<String> set = com.bytedance.sdk.openadsdk.core.dms.lc.EW.EW;
                                        String NP3 = (set.contains(lowerCase) || com.bytedance.sdk.openadsdk.core.dms.lc.EW.NP.contains(lowerCase)) ? oA.NP(xmlPullParser, str13) : null;
                                        if (set.contains(lowerCase)) {
                                            enumC0159EW = EW.EnumC0159EW.IMAGE;
                                        } else {
                                            enumC0159EW = EW.EnumC0159EW.JAVASCRIPT;
                                        }
                                        ew = new oA.EW(NP3, enumC0159EW, EW.NP.STATIC_RESOURCE);
                                        break;
                                    case 3:
                                        str5 = str11;
                                        np2 = np3;
                                        while (true) {
                                            if (xmlPullParser.next() != 3 || !xmlPullParser.getName().equals(str8)) {
                                                if (xmlPullParser.getEventType() == 2) {
                                                    if (xmlPullParser.getName().equals("IconClickThrough")) {
                                                        str19 = oA.NP(xmlPullParser, "IconClickThrough");
                                                    } else if (xmlPullParser.getName().equals("IconClickTracking")) {
                                                        arrayList.add(new lc.EW(oA.NP(xmlPullParser, "IconClickTracking")).EW());
                                                    }
                                                }
                                            }
                                        }
                                        break;
                                    case 4:
                                        if (ew != null) {
                                            np2 = np3;
                                            if (ew.lc != EW.NP.IFRAME_RESOURCE) {
                                                str5 = str11;
                                                oA.EW(xmlPullParser);
                                                break;
                                            }
                                        } else {
                                            np2 = np3;
                                        }
                                        str5 = str11;
                                        ew = new oA.EW(oA.NP(xmlPullParser, str11), EW.EnumC0159EW.NONE, EW.NP.HTML_RESOURCE);
                                        break;
                                    default:
                                        str5 = str11;
                                        np2 = np3;
                                        oA.EW(xmlPullParser);
                                        break;
                                }
                            } else {
                                str5 = str11;
                                i = EW2;
                                np2 = np3;
                                str6 = str18;
                                str7 = str17;
                                str8 = str20;
                                str13 = str21;
                            }
                            str12 = str8;
                            str17 = str7;
                            str18 = str6;
                            np3 = np2;
                            EW2 = i;
                            str11 = str5;
                            i3 = 3;
                        }
                    }
                } else {
                    str = str11;
                    str2 = str14;
                    str3 = str15;
                    np = np3;
                    str4 = str12;
                    oA.EW(xmlPullParser);
                }
            } else {
                str = str11;
                str2 = str14;
                str3 = str15;
                np = np3;
                str4 = str12;
            }
            str12 = str4;
            str14 = str2;
            str15 = str3;
            np3 = np;
            str11 = str;
            i2 = 2;
            i3 = 3;
        }
    }

    public static void EW(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.dms.Zd zd) throws IOException, XmlPullParserException {
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("TrackingEvents")) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                if ("Tracking".equals(xmlPullParser.getName())) {
                    String attributeValue = xmlPullParser.getAttributeValue(oA.oIF, NotificationCompat.CATEGORY_EVENT);
                    if (TextUtils.isEmpty(attributeValue)) {
                        oA.EW(xmlPullParser, "Tracking", 3);
                    } else {
                        attributeValue.hashCode();
                        char c = 65535;
                        switch (attributeValue.hashCode()) {
                            case -1638835128:
                                if (attributeValue.equals(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT)) {
                                    c = 0;
                                    break;
                                }
                                break;
                            case -1337830390:
                                if (attributeValue.equals("thirdQuartile")) {
                                    c = 1;
                                    break;
                                }
                                break;
                            case -934426579:
                                if (attributeValue.equals(CampaignEx.JSON_NATIVE_VIDEO_RESUME)) {
                                    c = 2;
                                    break;
                                }
                                break;
                            case -840405966:
                                if (attributeValue.equals(CampaignEx.JSON_NATIVE_VIDEO_UNMUTE)) {
                                    c = 3;
                                    break;
                                }
                                break;
                            case -599445191:
                                if (attributeValue.equals("complete")) {
                                    c = 4;
                                    break;
                                }
                                break;
                            case 3363353:
                                if (attributeValue.equals(CampaignEx.JSON_NATIVE_VIDEO_MUTE)) {
                                    c = 5;
                                    break;
                                }
                                break;
                            case 3532159:
                                if (attributeValue.equals(ActionType.SKIP)) {
                                    c = 6;
                                    break;
                                }
                                break;
                            case 94756344:
                                if (attributeValue.equals("close")) {
                                    c = 7;
                                    break;
                                }
                                break;
                            case 106440182:
                                if (attributeValue.equals(CampaignEx.JSON_NATIVE_VIDEO_PAUSE)) {
                                    c = '\b';
                                    break;
                                }
                                break;
                            case 109757538:
                                if (attributeValue.equals("start")) {
                                    c = '\t';
                                    break;
                                }
                                break;
                            case 560220243:
                                if (attributeValue.equals("firstQuartile")) {
                                    c = '\n';
                                    break;
                                }
                                break;
                            case 1778167540:
                                if (attributeValue.equals("creativeView")) {
                                    c = 11;
                                    break;
                                }
                                break;
                        }
                        switch (c) {
                            case 0:
                                zd.EW(oA.NP(xmlPullParser, "Tracking"), 0.5f);
                                continue;
                            case 1:
                                zd.EW(oA.NP(xmlPullParser, "Tracking"), 0.75f);
                                continue;
                            case 2:
                                zd.lc(lc(xmlPullParser));
                                continue;
                            case 3:
                                zd.ypP(lc(xmlPullParser));
                                continue;
                            case 4:
                                zd.Zd(lc(xmlPullParser));
                                continue;
                            case 5:
                                zd.YB(lc(xmlPullParser));
                                continue;
                            case 6:
                                zd.bTk(lc(xmlPullParser));
                                continue;
                            case 7:
                                zd.oA(lc(xmlPullParser));
                                continue;
                            case '\b':
                                zd.NP(lc(xmlPullParser));
                                continue;
                            case '\t':
                            case 11:
                                zd.EW(oA.NP(xmlPullParser, "Tracking"), 0L);
                                continue;
                            case '\n':
                                zd.EW(oA.NP(xmlPullParser, "Tracking"), 0.25f);
                                continue;
                        }
                    }
                } else if (xmlPullParser.getEventType() == 4) {
                    xmlPullParser.nextTag();
                } else {
                    oA.EW(xmlPullParser);
                }
            }
        }
    }

    private static void EW(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.dms.EW ew) throws IOException, XmlPullParserException {
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("VideoClicks")) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                name.hashCode();
                if (!name.equals("ClickThrough")) {
                    if (name.equals("ClickTracking")) {
                        ew.EW().oIF(oA.EW(xmlPullParser, "ClickTracking"));
                    } else {
                        oA.EW(xmlPullParser);
                    }
                } else {
                    ew.lc(oA.NP(xmlPullParser, "ClickThrough"));
                }
            }
        }
    }
}
