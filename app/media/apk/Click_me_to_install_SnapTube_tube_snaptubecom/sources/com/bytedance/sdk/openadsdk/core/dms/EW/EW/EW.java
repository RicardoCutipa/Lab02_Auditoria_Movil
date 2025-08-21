package com.bytedance.sdk.openadsdk.core.dms.EW.EW;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.bytedance.sdk.openadsdk.core.dms.EW.EW.oA;
import com.bytedance.sdk.openadsdk.core.dms.lc.EW;
import java.io.IOException;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
/* loaded from: classes.dex */
public class EW {
    public static com.bytedance.sdk.openadsdk.core.dms.lc EW(Context context, XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        String str;
        String str2;
        int i;
        int i2;
        XmlPullParser xmlPullParser2;
        Context context2;
        String str3;
        String str4;
        Context context3;
        String str5;
        oA.EW ew;
        EW.EnumC0159EW enumC0159EW;
        String NP;
        Context context4 = context;
        XmlPullParser xmlPullParser3 = xmlPullParser;
        String str6 = "HTMLResource";
        String str7 = "IFrameResource";
        int i3 = 2;
        int i4 = 3;
        if (context4 == null) {
            oA.EW(xmlPullParser);
            return null;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i5 = displayMetrics.widthPixels;
        int i6 = displayMetrics.heightPixels;
        float f = displayMetrics.density;
        int i7 = (int) (i5 / f);
        int i8 = (int) (i6 / f);
        float f2 = Float.MIN_VALUE;
        com.bytedance.sdk.openadsdk.core.dms.lc lcVar = null;
        while (true) {
            if (xmlPullParser.getEventType() == i4 && xmlPullParser.getName().equals("CompanionAds")) {
                return lcVar;
            }
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == i3) {
                String str8 = "Companion";
                if (xmlPullParser.getName().equals("Companion")) {
                    String str9 = oA.oIF;
                    int NP2 = oA.NP(xmlPullParser3.getAttributeValue(str9, "width"));
                    int NP3 = oA.NP(xmlPullParser3.getAttributeValue(str9, "height"));
                    if (NP2 < 300 || NP3 < 250) {
                        str = str6;
                        str2 = str7;
                        i = i8;
                        i2 = i7;
                        xmlPullParser2 = xmlPullParser3;
                        context2 = context4;
                        oA.EW(xmlPullParser);
                        context4 = context2;
                        str7 = str2;
                        xmlPullParser3 = xmlPullParser2;
                        str6 = str;
                        i8 = i;
                        i7 = i2;
                        i3 = 2;
                        i4 = 3;
                    } else {
                        oA.EW ew2 = new oA.EW();
                        while (true) {
                            if (xmlPullParser.getEventType() != i4 || !xmlPullParser.getName().equals(str8)) {
                                int i9 = i8;
                                int i10 = i7;
                                xmlPullParser.next();
                                if (xmlPullParser.getEventType() == 2) {
                                    String name = xmlPullParser.getName();
                                    name.hashCode();
                                    char c = 65535;
                                    switch (name.hashCode()) {
                                        case -375340334:
                                            if (name.equals(str7)) {
                                                c = 0;
                                                break;
                                            }
                                            break;
                                        case -348198615:
                                            if (name.equals("CompanionClickThrough")) {
                                                c = 1;
                                                break;
                                            }
                                            break;
                                        case 611554000:
                                            if (name.equals("TrackingEvents")) {
                                                c = 2;
                                                break;
                                            }
                                            break;
                                        case 676623548:
                                            if (name.equals("StaticResource")) {
                                                c = 3;
                                                break;
                                            }
                                            break;
                                        case 1877773523:
                                            if (name.equals("CompanionClickTracking")) {
                                                c = 4;
                                                break;
                                            }
                                            break;
                                        case 1928285401:
                                            if (name.equals(str6)) {
                                                c = 5;
                                                break;
                                            }
                                            break;
                                    }
                                    switch (c) {
                                        case 0:
                                            str3 = str6;
                                            String str10 = str7;
                                            oA.EW ew3 = ew2;
                                            str4 = str8;
                                            Point EW = com.bytedance.sdk.openadsdk.core.dms.lc.EW.EW(context, NP2, NP3, EW.NP.HTML_RESOURCE);
                                            int i11 = EW.x;
                                            int i12 = EW.y;
                                            EW.NP np = EW.NP.IFRAME_RESOURCE;
                                            EW.EnumC0159EW enumC0159EW2 = EW.EnumC0159EW.NONE;
                                            float EW2 = com.bytedance.sdk.openadsdk.core.dms.lc.EW(i10, i9, i11, i12, np, enumC0159EW2);
                                            String NP4 = oA.NP(xmlPullParser, str10);
                                            if (!TextUtils.isEmpty(NP4) && EW2 > ew3.oIF && EW2 > f2) {
                                                ew3.oIF = EW2;
                                                ew3.EW(NP4, enumC0159EW2, np);
                                            } else {
                                                oA.EW(xmlPullParser, str10, 3);
                                            }
                                            ew2 = ew3;
                                            str7 = str10;
                                            str8 = str4;
                                            str6 = str3;
                                            break;
                                        case 1:
                                            str3 = str6;
                                            ew2.Zd = oA.NP(xmlPullParser, "CompanionClickThrough");
                                            str7 = str7;
                                            str6 = str3;
                                            break;
                                        case 2:
                                            context3 = context;
                                            str3 = str6;
                                            str5 = str7;
                                            ew = ew2;
                                            str4 = str8;
                                            while (true) {
                                                if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("TrackingEvents")) {
                                                    ew2 = ew;
                                                    str7 = str5;
                                                    str8 = str4;
                                                    str6 = str3;
                                                    break;
                                                } else if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("Tracking")) {
                                                    ew.NP(oA.NP(xmlPullParser, "Tracking"));
                                                }
                                            }
                                            break;
                                        case 3:
                                            context3 = context;
                                            str5 = str7;
                                            ew = ew2;
                                            str4 = str8;
                                            EW.EnumC0159EW enumC0159EW3 = EW.EnumC0159EW.NONE;
                                            String lowerCase = xmlPullParser.getAttributeValue(oA.oIF, "creativeType").toLowerCase();
                                            Set<String> set = com.bytedance.sdk.openadsdk.core.dms.lc.EW.EW;
                                            if (set.contains(lowerCase)) {
                                                enumC0159EW = EW.EnumC0159EW.IMAGE;
                                            } else {
                                                enumC0159EW = EW.EnumC0159EW.JAVASCRIPT;
                                            }
                                            EW.NP np2 = EW.NP.STATIC_RESOURCE;
                                            Point EW3 = com.bytedance.sdk.openadsdk.core.dms.lc.EW.EW(context3, NP2, NP3, np2);
                                            str3 = str6;
                                            float EW4 = com.bytedance.sdk.openadsdk.core.dms.lc.EW(i10, i9, EW3.x, EW3.y, np2, enumC0159EW);
                                            if (!set.contains(lowerCase) && !com.bytedance.sdk.openadsdk.core.dms.lc.EW.NP.contains(lowerCase)) {
                                                NP = null;
                                            } else {
                                                NP = oA.NP(xmlPullParser, "StaticResource");
                                            }
                                            if (EW4 >= ew.oIF && EW4 > f2 && !TextUtils.isEmpty(NP)) {
                                                ew.oIF = EW4;
                                                ew.EW(NP, enumC0159EW, np2);
                                            } else {
                                                oA.EW(xmlPullParser, "StaticResource", 3);
                                            }
                                            ew2 = ew;
                                            str7 = str5;
                                            str8 = str4;
                                            str6 = str3;
                                            break;
                                        case 4:
                                            ew2.EW(oA.NP(xmlPullParser, "CompanionClickTracking"));
                                            str7 = str7;
                                            break;
                                        case 5:
                                            EW.NP np3 = EW.NP.HTML_RESOURCE;
                                            Point EW5 = com.bytedance.sdk.openadsdk.core.dms.lc.EW.EW(context, NP2, NP3, np3);
                                            int i13 = EW5.x;
                                            int i14 = EW5.y;
                                            EW.EnumC0159EW enumC0159EW4 = EW.EnumC0159EW.NONE;
                                            String str11 = str7;
                                            oA.EW ew4 = ew2;
                                            String str12 = str8;
                                            float EW6 = com.bytedance.sdk.openadsdk.core.dms.lc.EW(i10, i9, i13, i14, np3, enumC0159EW4);
                                            String NP5 = oA.NP(xmlPullParser, str6);
                                            if (!TextUtils.isEmpty(NP5) && EW6 > ew4.oIF && EW6 > f2) {
                                                ew4.oIF = EW6;
                                                ew4.EW(NP5, enumC0159EW4, np3);
                                            } else {
                                                oA.EW(xmlPullParser, str6, 3);
                                            }
                                            ew2 = ew4;
                                            str7 = str11;
                                            str8 = str12;
                                            break;
                                        default:
                                            oA.EW(xmlPullParser);
                                            context3 = context;
                                            str3 = str6;
                                            str5 = str7;
                                            ew = ew2;
                                            str4 = str8;
                                            ew2 = ew;
                                            str7 = str5;
                                            str8 = str4;
                                            str6 = str3;
                                            break;
                                    }
                                }
                                i8 = i9;
                                i7 = i10;
                                i4 = 3;
                            } else {
                                if (!TextUtils.isEmpty(ew2.EW) && ew2.oIF >= f2) {
                                    i = i8;
                                    i2 = i7;
                                    com.bytedance.sdk.openadsdk.core.dms.lc lcVar2 = new com.bytedance.sdk.openadsdk.core.dms.lc(NP2, NP3, ew2.NP, ew2.lc, ew2.EW, ew2.oA, ew2.bTk, ew2.Zd);
                                    f2 = ew2.oIF;
                                    lcVar = lcVar2;
                                } else {
                                    i = i8;
                                    i2 = i7;
                                }
                                context4 = context;
                                xmlPullParser3 = xmlPullParser;
                                i8 = i;
                                i7 = i2;
                                i3 = 2;
                                i4 = 3;
                            }
                        }
                    }
                }
            }
            str = str6;
            str2 = str7;
            i = i8;
            i2 = i7;
            xmlPullParser2 = xmlPullParser3;
            context2 = context4;
            context4 = context2;
            str7 = str2;
            xmlPullParser3 = xmlPullParser2;
            str6 = str;
            i8 = i;
            i7 = i2;
            i3 = 2;
            i4 = 3;
        }
    }
}
