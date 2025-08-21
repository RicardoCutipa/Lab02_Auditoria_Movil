package com.bytedance.adsdk.NP;

import android.content.Context;
import android.os.Trace;
import com.bytedance.component.sdk.annotation.RestrictTo;
import java.io.File;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class oA {
    private static com.bytedance.adsdk.NP.Zd.oA AJB = null;
    public static boolean EW = false;
    private static boolean NP = false;
    private static volatile com.bytedance.adsdk.NP.Zd.dZO YB = null;
    private static boolean Zd = true;
    private static long[] bTk = null;
    private static int dZO = 0;
    private static boolean lc = true;
    private static String[] oA;
    private static int oIF;
    private static com.bytedance.adsdk.NP.Zd.bTk seu;
    private static volatile com.bytedance.adsdk.NP.Zd.oIF ypP;

    public static void EW(String str) {
        if (NP) {
            int i = oIF;
            if (i == 20) {
                dZO++;
                return;
            }
            oA[i] = str;
            bTk[i] = System.nanoTime();
            Trace.beginSection(str);
            oIF++;
        }
    }

    public static float NP(String str) {
        int i = dZO;
        if (i > 0) {
            dZO = i - 1;
            return 0.0f;
        } else if (NP) {
            int i2 = oIF - 1;
            oIF = i2;
            if (i2 != -1) {
                if (str.equals(oA[i2])) {
                    Trace.endSection();
                    return ((float) (System.nanoTime() - bTk[oIF])) / 1000000.0f;
                }
                throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + oA[oIF] + ".");
            }
            throw new IllegalStateException("Can't end trace section. There are none.");
        } else {
            return 0.0f;
        }
    }

    public static com.bytedance.adsdk.NP.Zd.dZO EW(Context context) {
        com.bytedance.adsdk.NP.Zd.dZO dzo;
        com.bytedance.adsdk.NP.Zd.dZO dzo2 = YB;
        if (dzo2 == null) {
            synchronized (com.bytedance.adsdk.NP.Zd.dZO.class) {
                try {
                    dzo = YB;
                    if (dzo == null) {
                        com.bytedance.adsdk.NP.Zd.oIF NP2 = NP(context);
                        com.bytedance.adsdk.NP.Zd.bTk btk = seu;
                        if (btk == null) {
                            btk = new com.bytedance.adsdk.NP.Zd.NP();
                        }
                        dzo = new com.bytedance.adsdk.NP.Zd.dZO(NP2, btk);
                        YB = dzo;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return dzo;
        }
        return dzo2;
    }

    public static com.bytedance.adsdk.NP.Zd.oIF NP(Context context) {
        com.bytedance.adsdk.NP.Zd.oIF oif;
        if (lc) {
            final Context applicationContext = context.getApplicationContext();
            com.bytedance.adsdk.NP.Zd.oIF oif2 = ypP;
            if (oif2 == null) {
                synchronized (com.bytedance.adsdk.NP.Zd.oIF.class) {
                    try {
                        oif = ypP;
                        if (oif == null) {
                            com.bytedance.adsdk.NP.Zd.oA oAVar = AJB;
                            if (oAVar == null) {
                                oAVar = new com.bytedance.adsdk.NP.Zd.oA() { // from class: com.bytedance.adsdk.NP.oA.1
                                    @Override // com.bytedance.adsdk.NP.Zd.oA
                                    public File EW() {
                                        return new File(applicationContext.getCacheDir(), "lottie_network_cache");
                                    }
                                };
                            }
                            oif = new com.bytedance.adsdk.NP.Zd.oIF(oAVar);
                            ypP = oif;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return oif;
            }
            return oif2;
        }
        return null;
    }

    public static boolean EW() {
        return Zd;
    }
}
