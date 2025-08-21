package com.bytedance.sdk.openadsdk.core.dms.EW.EW;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.core.dms.AJB;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
/* loaded from: classes.dex */
public class Zd {
    public static Set<AJB> EW(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        AJB EW;
        if (xmlPullParser == null) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if ("Verification".equals(xmlPullParser.getName())) {
                    String attributeValue = xmlPullParser.getAttributeValue(oA.oIF, "vendor");
                    String str = null;
                    String str2 = null;
                    String str3 = null;
                    while (true) {
                        if (xmlPullParser.getEventType() == 3 && "Verification".equals(xmlPullParser.getName())) {
                            if (!TextUtils.isEmpty(str) && (EW = AJB.EW(CampaignEx.KEY_OMID, str, attributeValue, str2, str3)) != null) {
                                hashSet.add(EW);
                            }
                        } else {
                            xmlPullParser.next();
                            if (xmlPullParser.getEventType() == 2) {
                                String name = xmlPullParser.getName();
                                name.hashCode();
                                char c = 65535;
                                switch (name.hashCode()) {
                                    case 1335132887:
                                        if (name.equals("Tracking")) {
                                            c = 0;
                                            break;
                                        }
                                        break;
                                    case 1561251035:
                                        if (name.equals("JavaScriptResource")) {
                                            c = 1;
                                            break;
                                        }
                                        break;
                                    case 1749252741:
                                        if (name.equals("VerificationParameters")) {
                                            c = 2;
                                            break;
                                        }
                                        break;
                                }
                                switch (c) {
                                    case 0:
                                        if (!"verificationNotExecuted".equals(xmlPullParser.getAttributeValue(oA.oIF, NotificationCompat.CATEGORY_EVENT))) {
                                            break;
                                        } else {
                                            str3 = oA.NP(xmlPullParser, "Tracking");
                                            break;
                                        }
                                    case 1:
                                        if (!CampaignEx.KEY_OMID.equals(xmlPullParser.getAttributeValue(oA.oIF, "apiFramework"))) {
                                            break;
                                        } else {
                                            str = oA.NP(xmlPullParser, "JavaScriptResource");
                                            break;
                                        }
                                    case 2:
                                        str2 = oA.NP(xmlPullParser, "VerificationParameters");
                                        break;
                                }
                            }
                        }
                    }
                } else {
                    oA.EW(xmlPullParser);
                }
            }
        }
        return hashSet;
    }
}
