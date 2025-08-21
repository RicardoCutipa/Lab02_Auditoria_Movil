package com.bytedance.sdk.openadsdk.mediation.dZO;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.JProtect;
import com.google.android.gms.common.util.Base64Utils;
import java.io.ByteArrayOutputStream;
import java.security.Key;
import java.security.KeyFactory;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import org.json.JSONException;
import org.json.JSONObject;
@JProtect
/* loaded from: classes.dex */
public class oIF {
    private static volatile oIF EW;
    private Key NP;
    private Cipher lc;

    private oIF() {
        try {
            this.NP = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64Utils.decode(com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().ktR())));
            this.lc = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        } catch (Exception unused) {
        }
    }

    public static oIF EW() {
        if (EW == null) {
            synchronized (oIF.class) {
                try {
                    if (EW == null) {
                        EW = new oIF();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    public String EW(byte[] bArr) throws Exception {
        byte[] doFinal;
        if (bArr == null) {
            return null;
        }
        if (this.lc == null) {
            this.NP = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64Utils.decode(com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().ktR())));
            this.lc = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        }
        this.lc.init(1, this.NP);
        int length = bArr.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = length - i;
            if (i3 > 0) {
                if (i3 > 117) {
                    doFinal = this.lc.doFinal(bArr, i, 117);
                } else {
                    doFinal = this.lc.doFinal(bArr, i, i3);
                }
                byteArrayOutputStream.write(doFinal, 0, doFinal.length);
                i2++;
                i = i2 * 117;
            } else {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return Base64.encodeToString(byteArray, 2);
            }
        }
    }

    @JProtect
    public String EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar) {
        if (lcVar == null || "pangle".equals(lcVar.du())) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(lcVar.FEW())) {
                jSONObject.putOpt("t", lcVar.FEW());
            }
            if (!TextUtils.isEmpty(lcVar.Jd())) {
                jSONObject.putOpt("d", lcVar.Jd());
            }
            jSONObject.putOpt("e", String.valueOf(lcVar.MsH()));
            if (!TextUtils.isEmpty(lcVar.XiW())) {
                jSONObject.putOpt("an", lcVar.XiW());
            }
            if (!TextUtils.isEmpty(lcVar.PVN())) {
                jSONObject.putOpt("aun", lcVar.PVN());
            }
        } catch (JSONException unused) {
        }
        if (jSONObject.length() > 0) {
            try {
                return EW(jSONObject.toString().getBytes());
            } catch (Exception unused2) {
                return null;
            }
        }
        return null;
    }
}
