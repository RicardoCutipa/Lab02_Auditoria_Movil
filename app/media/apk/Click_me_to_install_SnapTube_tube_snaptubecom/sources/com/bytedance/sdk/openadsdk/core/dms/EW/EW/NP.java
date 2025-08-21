package com.bytedance.sdk.openadsdk.core.dms.EW.EW;

import android.content.Context;
import android.text.TextUtils;
import java.io.IOException;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
/* loaded from: classes.dex */
public class NP {
    public static com.bytedance.sdk.openadsdk.core.dms.EW EW(Context context, XmlPullParser xmlPullParser, List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> list, int i, double d) throws IOException, XmlPullParserException {
        xmlPullParser.require(2, oA.oIF, "InLine");
        com.bytedance.sdk.openadsdk.core.dms.EW ew = new com.bytedance.sdk.openadsdk.core.dms.EW();
        while (true) {
            if (xmlPullParser.next() == 3 && "InLine".equals(xmlPullParser.getName())) {
                ew.EW().AJB(list);
                return ew;
            } else if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                name.hashCode();
                char c = 65535;
                switch (name.hashCode()) {
                    case -2077435339:
                        if (name.equals("AdVerifications")) {
                            c = 0;
                            break;
                        }
                        break;
                    case -1692490108:
                        if (name.equals("Creatives")) {
                            c = 1;
                            break;
                        }
                        break;
                    case -56677412:
                        if (name.equals("Description")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 67232232:
                        if (name.equals("Error")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 184043572:
                        if (name.equals("Extensions")) {
                            c = 4;
                            break;
                        }
                        break;
                    case 501930965:
                        if (name.equals("AdTitle")) {
                            c = 5;
                            break;
                        }
                        break;
                    case 2114088489:
                        if (name.equals("Impression")) {
                            c = 6;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        ew.EW(Zd.EW(xmlPullParser));
                        break;
                    case 1:
                        if (!TextUtils.isEmpty(ew.oIF()) && ew.lc() != null) {
                            oA.EW(xmlPullParser);
                            break;
                        } else {
                            while (xmlPullParser.next() != 3) {
                                if (xmlPullParser.getEventType() == 2) {
                                    if ("Creative".equals(xmlPullParser.getName())) {
                                        EW(context, xmlPullParser, ew, i, d);
                                    } else {
                                        oA.EW(xmlPullParser);
                                    }
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        ew.NP(oA.NP(xmlPullParser, name));
                        break;
                    case 3:
                        list.addAll(oA.EW(xmlPullParser, name));
                        break;
                    case 4:
                        while (true) {
                            if (xmlPullParser.getEventType() != 3 || !"Extensions".equals(xmlPullParser.getName())) {
                                xmlPullParser.next();
                                if (xmlPullParser.getEventType() == 2 && "AdVerifications".equals(xmlPullParser.getName())) {
                                    ew.EW(Zd.EW(xmlPullParser));
                                }
                            }
                        }
                        break;
                    case 5:
                        ew.EW(oA.NP(xmlPullParser, name));
                        break;
                    case 6:
                        ew.EW().EW(oA.EW(xmlPullParser, name));
                        break;
                    default:
                        oA.EW(xmlPullParser);
                        break;
                }
            }
        }
    }

    public static void EW(Context context, XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.dms.EW ew, int i, double d) throws IOException, XmlPullParserException {
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if ("Linear".equals(xmlPullParser.getName()) && TextUtils.isEmpty(ew.oIF())) {
                    lc.EW(xmlPullParser, ew, i, d);
                } else if ("CompanionAds".equals(xmlPullParser.getName()) && ew.lc() == null) {
                    ew.EW(EW.EW(context, xmlPullParser));
                } else {
                    oA.EW(xmlPullParser);
                }
            }
        }
    }
}
