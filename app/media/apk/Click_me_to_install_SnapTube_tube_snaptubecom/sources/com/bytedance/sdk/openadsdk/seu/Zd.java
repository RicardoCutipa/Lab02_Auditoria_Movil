package com.bytedance.sdk.openadsdk.seu;

import android.content.Context;
import com.bytedance.sdk.component.NP.EW.YB;
import com.bytedance.sdk.component.NP.EW.bTk;
import com.bytedance.sdk.component.NP.EW.dms;
import com.bytedance.sdk.component.oA.AJB;
import com.bytedance.sdk.component.oA.Jjt;
import com.bytedance.sdk.component.oA.lc.oA;
import com.bytedance.sdk.component.oA.phC;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.utils.DF;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.jio;
import java.io.File;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
/* loaded from: classes.dex */
public class Zd {

    /* loaded from: classes.dex */
    public static final class EW {
        private static final Jjt EW = EW(PS.EW());

        /* JADX INFO: Access modifiers changed from: private */
        public static AJB NP(String str) {
            return EW(EW.EW(str).oA(jio.Zd(PS.EW())).Zd(jio.lc(PS.EW())));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static AJB NP(com.bytedance.sdk.openadsdk.core.model.Jjt jjt) {
            return EW(EW.EW(jjt.EW()).EW(jjt.NP()).NP(jjt.lc()).oA(jio.Zd(PS.EW())).Zd(jio.lc(PS.EW())).EW(jjt.oIF()));
        }

        private static Jjt EW(Context context) {
            return com.bytedance.sdk.component.oA.lc.NP.EW(context, new oA.EW().EW(new com.bytedance.sdk.component.oA.lc.EW.EW(Math.max(Math.min(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16, 83886080), 10485760), 41943040L, new File(CacheDirFactory.getImageCacheDir()))).EW(new phC() { // from class: com.bytedance.sdk.openadsdk.seu.Zd.EW.2
                @Override // com.bytedance.sdk.component.oA.phC
                public ExecutorService EW() {
                    return MP.NP();
                }
            }).EW(new com.bytedance.sdk.component.oA.Zd() { // from class: com.bytedance.sdk.openadsdk.seu.Zd.EW.1
                @Override // com.bytedance.sdk.component.oA.Zd
                /* renamed from: NP */
                public com.bytedance.sdk.component.oA.NP.Zd EW(com.bytedance.sdk.component.oA.oA oAVar) {
                    com.bytedance.sdk.component.oA.NP.oA oAVar2;
                    YB oA = com.bytedance.sdk.openadsdk.PS.lc.EW().NP().oA();
                    dms NP = new dms.EW().NP(oAVar.EW()).EW().NP();
                    com.bytedance.sdk.component.NP.EW.Jjt jjt = null;
                    if (oAVar.lc()) {
                        oAVar2 = new com.bytedance.sdk.component.oA.NP.oA();
                    } else {
                        oAVar2 = null;
                    }
                    if (oAVar2 != null) {
                        oAVar2.EW(System.currentTimeMillis());
                    }
                    try {
                        jjt = oA.EW(NP).NP();
                        if (oAVar2 != null) {
                            oAVar2.NP(System.currentTimeMillis());
                        }
                        Map<String, String> EW2 = EW(oAVar, jjt);
                        byte[] Zd = jjt.bTk().Zd();
                        if (oAVar2 != null) {
                            oAVar2.lc(System.currentTimeMillis());
                        }
                        com.bytedance.sdk.component.oA.NP.Zd zd = new com.bytedance.sdk.component.oA.NP.Zd(jjt.lc(), Zd, "", EW2);
                        zd.EW(oAVar2);
                        return zd;
                    } catch (Throwable th) {
                        try {
                            return EW(oAVar2, th);
                        } finally {
                            com.bytedance.sdk.component.oA.lc.lc.NP.EW(jjt);
                        }
                    }
                }

                private Map<String, String> EW(com.bytedance.sdk.component.oA.oA oAVar, com.bytedance.sdk.component.NP.EW.Jjt jjt) {
                    if (oAVar.NP()) {
                        bTk oIF = jjt.oIF();
                        HashMap hashMap = new HashMap();
                        int EW2 = oIF.EW();
                        for (int i = 0; i < EW2; i++) {
                            String EW3 = oIF.EW(i);
                            String NP = oIF.NP(i);
                            if (EW3 != null) {
                                hashMap.put(EW3, NP);
                            }
                        }
                        return hashMap;
                    }
                    return null;
                }

                private com.bytedance.sdk.component.oA.NP.Zd EW(com.bytedance.sdk.component.oA.NP.oA oAVar, Throwable th) {
                    th.getMessage();
                    if (oAVar != null) {
                        oAVar.lc(System.currentTimeMillis());
                    }
                    com.bytedance.sdk.component.oA.NP.Zd zd = new com.bytedance.sdk.component.oA.NP.Zd(98765, th, "net failed");
                    zd.EW(oAVar);
                    return zd;
                }
            }).EW());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static InputStream NP(String str, String str2) {
            return EW.EW(str, str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean NP(String str, String str2, String str3) {
            return EW.EW(str, str2, str3);
        }

        private static AJB EW(AJB ajb) {
            return DF.EW() ? ajb.EW(new oA()) : ajb;
        }
    }

    public static AJB EW(String str) {
        return EW.NP(str);
    }

    public static AJB EW(com.bytedance.sdk.openadsdk.core.model.Jjt jjt) {
        return EW.NP(jjt);
    }

    public static InputStream EW(String str, String str2) {
        return EW.NP(str, str2);
    }

    public static boolean EW(String str, String str2, String str3) {
        return EW.NP(str, str2, str3);
    }

    public static Jjt EW() {
        return EW.EW;
    }
}
