package com.bytedance.sdk.component.oIF.NP;

import android.text.TextUtils;
import com.bytedance.sdk.component.NP.EW.YB;
import com.bytedance.sdk.component.NP.EW.dms;
import com.mbridge.msdk.foundation.download.Command;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import org.jsoup.helper.HttpConnection;
/* loaded from: classes.dex */
public class EW extends lc {
    private volatile boolean AJB;
    public File EW;
    public File NP;

    public EW(YB yb) {
        super(yb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Zd() {
        try {
            this.EW.delete();
        } catch (Throwable unused) {
        }
        try {
            this.NP.delete();
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long bTk(Map<String, String> map) {
        String str;
        if (map.containsKey("content-length")) {
            str = map.get("content-length");
        } else if (map.containsKey("Content-Length")) {
            str = map.get("Content-Length");
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str) || str == null) {
            return 0L;
        }
        try {
            return Long.valueOf(str).longValue();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean oA(Map<String, String> map) {
        if (TextUtils.equals(map.get("Accept-Ranges"), "bytes") || TextUtils.equals(map.get("accept-ranges"), "bytes")) {
            return true;
        }
        String str = map.get("Content-Range");
        if (TextUtils.isEmpty(str)) {
            str = map.get("content-range");
        }
        if (str != null && str.startsWith("bytes")) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean oIF(Map<String, String> map) {
        return TextUtils.equals(map.get(HttpConnection.CONTENT_ENCODING), "gzip");
    }

    public void EW(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        this.EW = new File(str, str2);
        this.NP = new File(str, str2 + ".temp");
    }

    @Override // com.bytedance.sdk.component.oIF.NP.lc
    public void NP() {
        this.AJB = true;
        super.NP();
    }

    public void EW(final com.bytedance.sdk.component.oIF.EW.EW ew) {
        File file = this.EW;
        if (file == null || this.NP == null) {
            if (ew != null) {
                ew.EW(this, new IOException("File info is null, please exec setFileInfo(String dir, String fileName)"));
                return;
            }
            return;
        }
        if (file.exists() && this.EW.length() != 0 && ew != null) {
            long currentTimeMillis = System.currentTimeMillis();
            com.bytedance.sdk.component.oIF.NP np = new com.bytedance.sdk.component.oIF.NP(true, 200, "Success", null, null, currentTimeMillis, currentTimeMillis);
            np.EW(this.EW);
            ew.EW(this, np);
            return;
        }
        long length = this.NP.length();
        final long j = length >= 0 ? length : 0L;
        dms.EW ew2 = new dms.EW();
        ew2.EW((Object) lc());
        NP(Command.HTTP_HEADER_RANGE, "bytes=" + j + "-");
        if (TextUtils.isEmpty(this.dZO)) {
            ew.EW(this, new IOException("Url is Empty"));
            return;
        }
        try {
            ew2.NP(this.dZO);
            if (!TextUtils.isEmpty(this.oA)) {
                ew2.EW(this.oA);
            }
            int i = this.bTk;
            if (i > 0) {
                ew2.EW(i);
            }
            EW(ew2);
            this.lc.EW(ew2.EW().NP()).EW(new com.bytedance.sdk.component.NP.EW.lc() { // from class: com.bytedance.sdk.component.oIF.NP.EW.1
                @Override // com.bytedance.sdk.component.NP.EW.lc
                public void EW(com.bytedance.sdk.component.NP.EW.NP np2, IOException iOException) {
                    com.bytedance.sdk.component.oIF.EW.EW ew3 = ew;
                    if (ew3 != null) {
                        ew3.EW(EW.this, iOException);
                    }
                    EW.this.Zd();
                }

                /* JADX WARN: Removed duplicated region for block: B:131:0x018f A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:54:0x015b A[Catch: all -> 0x0149, TryCatch #6 {all -> 0x0149, blocks: (B:44:0x0130, B:46:0x013e, B:48:0x0142, B:51:0x014c, B:52:0x0153, B:54:0x015b, B:56:0x0169, B:59:0x017b, B:62:0x0187, B:63:0x018e, B:58:0x0171, B:66:0x0193, B:69:0x019e, B:72:0x01aa, B:74:0x01b4, B:76:0x01c0, B:78:0x01cc, B:79:0x01db, B:80:0x01ea, B:84:0x0206), top: B:123:0x0130 }] */
                @Override // com.bytedance.sdk.component.NP.EW.lc
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void EW(com.bytedance.sdk.component.NP.EW.NP r20, com.bytedance.sdk.component.NP.EW.Jjt r21) throws java.io.IOException {
                    /*
                        Method dump skipped, instructions count: 590
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.oIF.NP.EW.AnonymousClass1.EW(com.bytedance.sdk.component.NP.EW.NP, com.bytedance.sdk.component.NP.EW.Jjt):void");
                }
            });
        } catch (IllegalArgumentException unused) {
            ew.EW(this, new IOException("Url is not a valid HTTP or HTTPS URL"));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x01cb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01d5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x019f A[Catch: all -> 0x01d3, TryCatch #9 {all -> 0x01d3, blocks: (B:63:0x0180, B:65:0x0186, B:67:0x018a, B:68:0x0190, B:69:0x0197, B:71:0x019f, B:73:0x01af, B:78:0x01c2, B:81:0x01cb, B:82:0x01d2, B:77:0x01b8, B:86:0x01da, B:94:0x01f2, B:96:0x01fa, B:98:0x0204, B:100:0x020e, B:108:0x0224, B:91:0x01e8), top: B:158:0x0180 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01c6 A[LOOP:1: B:69:0x0197->B:80:0x01c6, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.sdk.component.oIF.NP EW() {
        /*
            Method dump skipped, instructions count: 605
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.oIF.NP.EW.EW():com.bytedance.sdk.component.oIF.NP");
    }
}
