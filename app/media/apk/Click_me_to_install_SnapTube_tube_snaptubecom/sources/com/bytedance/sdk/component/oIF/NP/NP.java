package com.bytedance.sdk.component.oIF.NP;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.NP.EW.EW;
import com.bytedance.sdk.component.NP.EW.Jjt;
import com.bytedance.sdk.component.NP.EW.Mw;
import com.bytedance.sdk.component.NP.EW.YB;
import com.bytedance.sdk.component.NP.EW.bTk;
import com.bytedance.sdk.component.NP.EW.dms;
import com.bytedance.sdk.component.NP.EW.oIF;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public class NP extends lc {
    public static final com.bytedance.sdk.component.NP.EW.EW EW = new EW.C0101EW().EW().NP();
    public static final com.bytedance.sdk.component.NP.EW.EW NP = new EW.C0101EW().NP();
    private com.bytedance.sdk.component.NP.EW.EW AJB;
    private boolean YB;
    private Map<String, String> ypP;

    public NP(YB yb) {
        super(yb);
        this.AJB = EW;
        this.YB = false;
        this.ypP = new HashMap();
    }

    public void EW(String str, String str2) {
        if (str == null) {
            return;
        }
        this.ypP.put(str, str2);
    }

    public void EW(boolean z) {
        this.YB = z;
    }

    public void EW(final com.bytedance.sdk.component.oIF.EW.EW ew) {
        try {
            dms.EW ew2 = new dms.EW();
            if (this.YB) {
                ew2.NP(this.dZO);
            } else {
                oIF.EW ew3 = new oIF.EW();
                Uri parse = Uri.parse(this.dZO);
                ew3.EW(parse.getScheme());
                ew3.NP(parse.getHost());
                String encodedPath = parse.getEncodedPath();
                if (!TextUtils.isEmpty(encodedPath)) {
                    if (encodedPath.startsWith("/")) {
                        encodedPath = encodedPath.substring(1);
                    }
                    ew3.lc(encodedPath);
                }
                Set<String> queryParameterNames = parse.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    for (String str : queryParameterNames) {
                        this.ypP.put(str, parse.getQueryParameter(str));
                    }
                }
                for (Map.Entry<String, String> entry : this.ypP.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key)) {
                        String encode = URLEncoder.encode(key, "UTF-8");
                        if (value == null) {
                            value = "";
                        }
                        ew3.EW(encode, URLEncoder.encode(value, "UTF-8"));
                    }
                }
                ew2.EW(ew3.NP());
            }
            EW(ew2);
            ew2.EW(this.AJB);
            ew2.EW((Object) lc());
            if (!TextUtils.isEmpty(this.oA)) {
                ew2.EW(this.oA);
            }
            int i = this.bTk;
            if (i > 0) {
                ew2.EW(i);
            }
            this.lc.EW(ew2.EW().NP()).EW(new com.bytedance.sdk.component.NP.EW.lc() { // from class: com.bytedance.sdk.component.oIF.NP.NP.1
                @Override // com.bytedance.sdk.component.NP.EW.lc
                public void EW(com.bytedance.sdk.component.NP.EW.NP np, IOException iOException) {
                    com.bytedance.sdk.component.oIF.EW.EW ew4 = ew;
                    if (ew4 != null) {
                        ew4.EW(NP.this, iOException);
                    }
                }

                @Override // com.bytedance.sdk.component.NP.EW.lc
                public void EW(com.bytedance.sdk.component.NP.EW.NP np, Jjt jjt) throws IOException {
                    String NP2;
                    if (ew != null) {
                        HashMap hashMap = new HashMap();
                        if (jjt != null) {
                            bTk oIF = jjt.oIF();
                            if (oIF != null) {
                                for (int i2 = 0; i2 < oIF.EW(); i2++) {
                                    hashMap.put(oIF.EW(i2), oIF.NP(i2));
                                }
                            }
                            Mw bTk = jjt.bTk();
                            if (bTk == null) {
                                NP2 = "";
                            } else {
                                NP2 = bTk.NP();
                            }
                            ew.EW(NP.this, new com.bytedance.sdk.component.oIF.NP(jjt.Zd(), jjt.lc(), jjt.oA(), hashMap, NP2, jjt.NP(), jjt.EW()));
                        }
                    }
                }
            });
        } catch (Throwable th) {
            if (ew != null) {
                ew.EW(this, new IOException(th.getMessage()));
            }
        }
    }

    public com.bytedance.sdk.component.oIF.NP EW() {
        try {
            dms.EW ew = new dms.EW();
            if (this.YB) {
                ew.NP(this.dZO);
            } else {
                oIF.EW ew2 = new oIF.EW();
                Uri parse = Uri.parse(this.dZO);
                ew2.EW(parse.getScheme());
                ew2.NP(parse.getHost());
                String encodedPath = parse.getEncodedPath();
                if (!TextUtils.isEmpty(encodedPath)) {
                    if (encodedPath.startsWith("/")) {
                        encodedPath = encodedPath.substring(1);
                    }
                    ew2.lc(encodedPath);
                }
                Set<String> queryParameterNames = parse.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    for (String str : queryParameterNames) {
                        this.ypP.put(str, parse.getQueryParameter(str));
                    }
                }
                for (Map.Entry<String, String> entry : this.ypP.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key)) {
                        String encode = URLEncoder.encode(key, "UTF-8");
                        if (value == null) {
                            value = "";
                        }
                        ew2.EW(encode, URLEncoder.encode(value, "UTF-8"));
                    }
                }
                ew.EW(ew2.NP());
            }
            EW(ew);
            ew.EW(this.AJB);
            ew.EW((Object) lc());
            Jjt NP2 = this.lc.EW(ew.EW().NP()).NP();
            if (NP2 != null) {
                HashMap hashMap = new HashMap();
                bTk oIF = NP2.oIF();
                if (oIF != null) {
                    for (int i = 0; i < oIF.EW(); i++) {
                        hashMap.put(oIF.EW(i), oIF.NP(i));
                    }
                }
                Mw bTk = NP2.bTk();
                return new com.bytedance.sdk.component.oIF.NP(NP2.Zd(), NP2.lc(), NP2.oA(), hashMap, bTk != null ? bTk.NP() : "", NP2.NP(), NP2.EW());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
