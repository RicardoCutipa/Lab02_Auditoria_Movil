package com.bytedance.sdk.component.adexpress.EW.NP;

import com.bytedance.sdk.component.utils.ypP;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class dZO {
    private static com.bytedance.sdk.component.adexpress.EW.lc.EW EW;

    public static void EW() {
        FileInputStream fileInputStream;
        Throwable th;
        FileInputStream fileInputStream2 = null;
        try {
            File file = new File(oA.dZO(), "temp_pkg_info.json");
            long length = file.length();
            Long valueOf = Long.valueOf(length);
            if (length > 0 && file.exists() && file.isFile()) {
                byte[] bArr = new byte[valueOf.intValue()];
                fileInputStream = new FileInputStream(file);
                try {
                    fileInputStream.read(bArr);
                    com.bytedance.sdk.component.adexpress.EW.lc.EW EW2 = com.bytedance.sdk.component.adexpress.EW.lc.EW.EW(new JSONObject(new String(bArr, "utf-8")));
                    if (EW2 != null) {
                        EW = EW2;
                        EW.lc();
                    }
                    fileInputStream2 = fileInputStream;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        ypP.EW("Version", "version init error", th);
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                                return;
                            } catch (IOException unused) {
                                return;
                            }
                        }
                        return;
                    } catch (Throwable th3) {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th3;
                    }
                }
            }
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException unused3) {
                }
            }
        } catch (Throwable th4) {
            fileInputStream = null;
            th = th4;
        }
    }

    public static synchronized com.bytedance.sdk.component.adexpress.EW.lc.EW NP() {
        com.bytedance.sdk.component.adexpress.EW.lc.EW ew;
        synchronized (dZO.class) {
            ew = EW;
        }
        return ew;
    }

    public static void Zd() {
        lc.NP(oA.dZO(), NP(), "temp_pkg_info.json");
        EW = null;
    }

    public static void lc() {
        lc.EW(oA.dZO(), NP(), "temp_pkg_info.json");
    }

    public static boolean NP(com.bytedance.sdk.component.adexpress.EW.lc.EW ew) {
        return lc.lc(NP(), ew);
    }

    public static synchronized void EW(com.bytedance.sdk.component.adexpress.EW.lc.EW ew) {
        synchronized (dZO.class) {
            if (ew != null) {
                if (ew.oIF()) {
                    EW = ew;
                }
            }
        }
    }

    public static boolean EW(String str) {
        return lc.EW(NP(), str);
    }
}
