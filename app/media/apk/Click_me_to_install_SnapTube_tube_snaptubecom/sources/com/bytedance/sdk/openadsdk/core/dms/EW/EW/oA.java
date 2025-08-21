package com.bytedance.sdk.openadsdk.core.dms.EW.EW;

import android.content.Context;
import android.text.TextUtils;
import android.util.Xml;
import com.bytedance.sdk.openadsdk.core.dms.EW.NP;
import com.bytedance.sdk.openadsdk.core.dms.NP.lc;
import com.bytedance.sdk.openadsdk.core.dms.lc.EW;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
/* loaded from: classes.dex */
public class oA extends com.bytedance.sdk.openadsdk.core.dms.EW.NP {
    public static final String oIF = null;

    public oA(Context context, int i, int i2) {
        super(context, i, i2);
    }

    public static int NP(String str) {
        if (TextUtils.isEmpty(str)) {
            return Integer.MIN_VALUE;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return Integer.MIN_VALUE;
        }
    }

    private static List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> Zd(String str) {
        return EW(str, false);
    }

    private void lc(String str) {
        com.bytedance.sdk.openadsdk.core.dms.EW.EW ew;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        List singletonList = Collections.singletonList(new lc.EW(str).EW());
        if (this.EW > 0) {
            ew = com.bytedance.sdk.openadsdk.core.dms.EW.EW.NO_ADS_VAST_RESPONSE;
        } else {
            ew = com.bytedance.sdk.openadsdk.core.dms.EW.EW.UNDEFINED_ERROR;
        }
        com.bytedance.sdk.openadsdk.core.dms.NP.lc.EW(com.bytedance.sdk.openadsdk.core.dms.NP.lc.EW(singletonList, ew, -1L, null), (lc.NP) null);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [boolean] */
    @Override // com.bytedance.sdk.openadsdk.core.dms.EW.NP
    public com.bytedance.sdk.openadsdk.core.dms.EW EW(String str, List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> list) {
        ByteArrayInputStream byteArrayInputStream;
        this.oA = 0;
        InputStream inputStream = null;
        if (this.NP == null) {
            this.oA = -1;
            return null;
        }
        ?? isEmpty = TextUtils.isEmpty(str);
        try {
            if (isEmpty != 0) {
                this.oA = -2;
                return null;
            }
            try {
                byteArrayInputStream = new ByteArrayInputStream(str.getBytes("UTF-8"));
                try {
                    XmlPullParser newPullParser = Xml.newPullParser();
                    newPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
                    newPullParser.setInput(byteArrayInputStream, "UTF-8");
                    newPullParser.nextTag();
                    com.bytedance.sdk.openadsdk.core.dms.EW EW2 = EW(newPullParser, list);
                    EW(EW2);
                    try {
                        byteArrayInputStream.close();
                    } catch (IOException unused) {
                    }
                    return EW2;
                } catch (Exception unused2) {
                    this.oA = -3;
                    EW((com.bytedance.sdk.openadsdk.core.dms.EW) null);
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    return null;
                }
            } catch (Exception unused4) {
                byteArrayInputStream = null;
            } catch (Throwable th) {
                th = th;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused5) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = isEmpty;
        }
    }

    /* loaded from: classes.dex */
    public static class EW {
        String EW;
        EW.EnumC0159EW NP;
        String Zd;
        EW.NP lc;
        final List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> oA = new ArrayList();
        final List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> bTk = new ArrayList();
        float oIF = Float.MIN_VALUE;

        public EW() {
        }

        public void EW(String str, EW.EnumC0159EW enumC0159EW, EW.NP np) {
            this.EW = str;
            this.NP = enumC0159EW;
            this.lc = np;
        }

        public void NP(String str) {
            this.bTk.add(new lc.EW(str).EW());
        }

        public void EW(String str) {
            this.oA.add(new lc.EW(str).EW());
        }

        public EW(String str, EW.EnumC0159EW enumC0159EW, EW.NP np) {
            EW(str, enumC0159EW, np);
        }
    }

    public static String NP(XmlPullParser xmlPullParser, String str) throws IOException, XmlPullParserException {
        String str2;
        String str3 = oIF;
        xmlPullParser.require(2, str3, str);
        if (xmlPullParser.next() == 4) {
            str2 = xmlPullParser.getText().trim();
            xmlPullParser.nextTag();
        } else {
            str2 = "";
        }
        xmlPullParser.require(3, str3, str);
        return str2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x00e4, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.bytedance.sdk.openadsdk.core.dms.EW NP(org.xmlpull.v1.XmlPullParser r18, java.util.List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> r19) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.dms.EW.EW.oA.NP(org.xmlpull.v1.XmlPullParser, java.util.List):com.bytedance.sdk.openadsdk.core.dms.EW");
    }

    private void EW(com.bytedance.sdk.openadsdk.core.dms.EW ew) {
        if (this.bTk == null) {
            this.bTk = new NP.EW();
        }
        NP.EW ew2 = this.bTk;
        ew2.EW = this.oA;
        ew2.NP = this.EW;
        if (ew != null) {
            ew2.lc = ew.EW().NP.size() <= 0;
        }
    }

    private com.bytedance.sdk.openadsdk.core.dms.EW EW(XmlPullParser xmlPullParser, List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> list) throws IOException, XmlPullParserException {
        xmlPullParser.require(2, oIF, "VAST");
        boolean z = false;
        String str = null;
        while (xmlPullParser.next() != 1) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if ("Error".equals(name)) {
                    str = NP(xmlPullParser, name);
                } else if ("Ad".equals(name)) {
                    if (EW(xmlPullParser.getAttributeValue(oIF, "sequence"))) {
                        while (true) {
                            if (xmlPullParser.next() == 3 && "Ad".equals(xmlPullParser.getName())) {
                                break;
                            } else if (xmlPullParser.getEventType() == 2) {
                                String name2 = xmlPullParser.getName();
                                if ("InLine".equals(name2)) {
                                    com.bytedance.sdk.openadsdk.core.dms.EW EW2 = NP.EW(this.NP, xmlPullParser, list, this.lc, this.Zd);
                                    if (EW2 != null) {
                                        if (TextUtils.isEmpty(EW2.oIF())) {
                                            this.oA = -6;
                                            return null;
                                        }
                                        return EW2;
                                    }
                                } else if ("Wrapper".equals(name2)) {
                                    com.bytedance.sdk.openadsdk.core.dms.EW NP = NP(xmlPullParser, list);
                                    if (NP != null) {
                                        return NP;
                                    }
                                } else {
                                    EW(xmlPullParser);
                                }
                            }
                        }
                    } else {
                        EW(xmlPullParser);
                    }
                    z = true;
                } else {
                    EW(xmlPullParser);
                }
            }
        }
        if (!z) {
            this.oA = -4;
            lc(str);
        }
        if (this.oA == 0) {
            this.oA = -5;
        }
        return null;
    }

    public static List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> EW(XmlPullParser xmlPullParser, String str) throws IOException, XmlPullParserException {
        return Zd(NP(xmlPullParser, str));
    }

    public static void EW(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (xmlPullParser.getEventType() != 2) {
            throw new IllegalStateException();
        }
        int i = 1;
        while (i != 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }

    public static void EW(XmlPullParser xmlPullParser, String str, int i) throws XmlPullParserException, IOException {
        while (xmlPullParser.getEventType() != 1) {
            if (str.equals(xmlPullParser.getName()) && xmlPullParser.getEventType() == i) {
                return;
            }
            xmlPullParser.next();
        }
    }

    private static List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> EW(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        return Collections.singletonList(new lc.EW(str).EW(z).EW());
    }
}
