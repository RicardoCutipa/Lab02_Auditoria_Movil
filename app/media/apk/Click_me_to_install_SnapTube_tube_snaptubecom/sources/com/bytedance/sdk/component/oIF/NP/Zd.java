package com.bytedance.sdk.component.oIF.NP;

import android.text.TextUtils;
import com.bytedance.sdk.component.NP.EW.Jjt;
import com.bytedance.sdk.component.NP.EW.Mw;
import com.bytedance.sdk.component.NP.EW.Wd;
import com.bytedance.sdk.component.NP.EW.YB;
import com.bytedance.sdk.component.NP.EW.bTk;
import com.bytedance.sdk.component.NP.EW.dms;
import com.bytedance.sdk.component.NP.EW.seu;
import com.bytedance.sdk.component.utils.ypP;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;
import org.jsoup.helper.HttpConnection;
/* loaded from: classes.dex */
public class Zd extends lc {
    Wd EW;

    public Zd(YB yb) {
        super(yb);
        this.EW = null;
    }

    private byte[] oA(String str) {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        GZIPOutputStream gZIPOutputStream2 = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        byte[] bArr = new byte[0];
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    } catch (IOException e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException e2) {
                ypP.EW("PostExecutor", e2.toString());
            }
            try {
                gZIPOutputStream.write(str.getBytes("utf-8"));
                try {
                    gZIPOutputStream.close();
                } catch (IOException e3) {
                    ypP.EW("PostExecutor", e3.toString());
                }
                bArr = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
            } catch (IOException e4) {
                e = e4;
                gZIPOutputStream2 = gZIPOutputStream;
                ypP.EW("PostExecutor", e.toString());
                if (gZIPOutputStream2 != null) {
                    try {
                        gZIPOutputStream2.close();
                    } catch (IOException e5) {
                        ypP.EW("PostExecutor", e5.toString());
                    }
                }
                if (byteArrayOutputStream != null) {
                    bArr = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                }
                return bArr;
            } catch (Throwable th2) {
                th = th2;
                gZIPOutputStream2 = gZIPOutputStream;
                if (gZIPOutputStream2 != null) {
                    try {
                        gZIPOutputStream2.close();
                    } catch (IOException e6) {
                        ypP.EW("PostExecutor", e6.toString());
                    }
                }
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.toByteArray();
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e7) {
                        ypP.EW("PostExecutor", e7.toString());
                    }
                }
                throw th;
            }
        } catch (IOException e8) {
            e = e8;
            byteArrayOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
        return bArr;
    }

    public void Zd(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "{}";
        }
        this.EW = Wd.EW(seu.EW("application/json; charset=utf-8"), str);
    }

    public void EW(JSONObject jSONObject) {
        String str;
        if (jSONObject != null) {
            str = jSONObject.toString();
        } else {
            str = "{}";
        }
        this.EW = Wd.EW(seu.EW("application/json; charset=utf-8"), str);
    }

    public Wd Zd() {
        return this.EW;
    }

    public void EW(String str, byte[] bArr) {
        this.EW = Wd.EW(seu.EW(str), bArr);
    }

    public void EW(final com.bytedance.sdk.component.oIF.EW.EW ew) {
        try {
            dms.EW ew2 = new dms.EW();
            if (TextUtils.isEmpty(this.dZO)) {
                ew.EW(this, new IOException("Url is Empty"));
                return;
            }
            if (!TextUtils.isEmpty(this.oA)) {
                ew2.EW(this.oA);
            }
            int i = this.bTk;
            if (i > 0) {
                ew2.EW(i);
            }
            ew2.NP(this.dZO);
            if (this.EW == null) {
                if (ew != null) {
                    ew.EW(this, new IOException("RequestBody is null, content type is not support!!"));
                    return;
                }
                return;
            }
            EW(ew2);
            ew2.EW((Object) lc());
            this.lc.EW(ew2.EW(this.EW).NP()).EW(new com.bytedance.sdk.component.NP.EW.lc() { // from class: com.bytedance.sdk.component.oIF.NP.Zd.1
                @Override // com.bytedance.sdk.component.NP.EW.lc
                public void EW(com.bytedance.sdk.component.NP.EW.NP np, IOException iOException) {
                    com.bytedance.sdk.component.oIF.EW.EW ew3 = ew;
                    if (ew3 != null) {
                        ew3.EW(Zd.this, iOException);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:46:0x00f5  */
                /* JADX WARN: Removed duplicated region for block: B:48:0x00fd  */
                /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.sdk.component.oIF.EW.EW] */
                /* JADX WARN: Type inference failed for: r14v0 */
                /* JADX WARN: Type inference failed for: r14v1, types: [com.bytedance.sdk.component.oIF.NP] */
                /* JADX WARN: Type inference failed for: r14v5 */
                @Override // com.bytedance.sdk.component.NP.EW.lc
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void EW(com.bytedance.sdk.component.NP.EW.NP r17, com.bytedance.sdk.component.NP.EW.Jjt r18) throws java.io.IOException {
                    /*
                        Method dump skipped, instructions count: 317
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.oIF.NP.Zd.AnonymousClass1.EW(com.bytedance.sdk.component.NP.EW.NP, com.bytedance.sdk.component.NP.EW.Jjt):void");
                }
            });
        } catch (Throwable th) {
            ew.EW(this, new IOException(th.getMessage()));
        }
    }

    public com.bytedance.sdk.component.oIF.NP EW() {
        com.bytedance.sdk.component.oIF.NP np;
        try {
            dms.EW ew = new dms.EW();
            if (TextUtils.isEmpty(this.dZO)) {
                return new com.bytedance.sdk.component.oIF.NP(false, 5000, "URL_NULL_MSG", null, "URL_NULL_BODY", 1L, 1L);
            }
            ew.NP(this.dZO);
            if (this.EW == null) {
                return new com.bytedance.sdk.component.oIF.NP(false, 5000, "BODY_NULL_MSG", null, "BODY_NULL_BODY", 1L, 1L);
            }
            EW(ew);
            ew.EW((Object) lc());
            Jjt NP = this.lc.EW(ew.EW(this.EW).NP()).NP();
            if (NP != null) {
                HashMap hashMap = new HashMap();
                bTk oIF = NP.oIF();
                if (oIF != null) {
                    for (int i = 0; i < oIF.EW(); i++) {
                        String EW = oIF.EW(i);
                        String NP2 = oIF.NP(i);
                        hashMap.put(EW, NP2);
                        if (EW != null && EW.equalsIgnoreCase("content-type")) {
                            hashMap.put("content-type", NP2 == null ? "" : NP2.toLowerCase());
                        }
                    }
                }
                Mw bTk = NP.bTk();
                if (com.bytedance.sdk.component.oIF.Zd.EW.EW(hashMap)) {
                    byte[] Zd = bTk.Zd();
                    np = new com.bytedance.sdk.component.oIF.NP(NP.Zd(), NP.lc(), NP.oA(), hashMap, null, NP.NP(), NP.EW());
                    np.EW(Zd);
                } else if (this.seu) {
                    byte[] Zd2 = bTk.Zd();
                    com.bytedance.sdk.component.oIF.NP np2 = new com.bytedance.sdk.component.oIF.NP(NP.Zd(), NP.lc(), NP.oA(), hashMap, new String(Zd2, EW(EW(bTk))), NP.NP(), NP.EW());
                    np2.EW(Zd2);
                    np = np2;
                } else if (bTk != null) {
                    np = new com.bytedance.sdk.component.oIF.NP(NP.Zd(), NP.lc(), NP.oA(), hashMap, bTk.NP(), NP.NP(), NP.EW());
                } else {
                    throw new IOException(NP.oA());
                }
                EW(np, NP);
                return np;
            }
            return null;
        } catch (Throwable th) {
            return new com.bytedance.sdk.component.oIF.NP(false, 5001, th.getMessage(), null, "BODY_NULL_BODY", 1L, 1L);
        }
    }

    public void EW(String str, boolean z) {
        if (z) {
            EW("application/json; charset=utf-8", oA(str));
            NP(HttpConnection.CONTENT_ENCODING, "gzip");
            return;
        }
        Zd(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Charset EW(seu seuVar) {
        try {
            return seuVar != null ? seuVar.EW(com.bytedance.sdk.component.NP.EW.NP.seu.EW) : com.bytedance.sdk.component.NP.EW.NP.seu.EW;
        } catch (Exception unused) {
            return com.bytedance.sdk.component.NP.EW.NP.seu.EW;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public seu EW(Mw mw) {
        try {
            return mw.oA();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(com.bytedance.sdk.component.oIF.NP np, Jjt jjt) {
        if (np == null || jjt == null) {
            return;
        }
        np.EW(jjt.seu());
    }
}
