package com.sensorsdata.analytics.android.sdk.encrypt;

import android.content.Context;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.R;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.plugin.encrypt.SAStoreManager;
import com.sensorsdata.analytics.android.sdk.util.SADisplayUtil;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class SensorsDataEncrypt {
    private static final int KEY_VERSION_DEFAULT = 0;
    private static final String SP_SECRET_KEY = "secret_key";
    private static final String TAG = "SA.SensorsDataEncrypt";
    private Context mContext;
    private SAEncryptListener mEncryptListener;
    private List<SAEncryptListener> mListeners;
    private IPersistentSecretKey mPersistentSecretKey;
    private SecreteKey mSecreteKey;

    public SensorsDataEncrypt(Context context, IPersistentSecretKey iPersistentSecretKey, List<SAEncryptListener> list) {
        this.mPersistentSecretKey = iPersistentSecretKey;
        this.mContext = context;
        this.mListeners = list;
        list.add(new SARSAEncrypt());
        if (isECEncrypt()) {
            this.mListeners.add(new SAECEncrypt());
        }
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0023: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:11:0x0023 */
    /* JADX WARN: Removed duplicated region for block: B:31:0x003b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private byte[] gzipEventData(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 0
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            r1.<init>()     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            java.util.zip.GZIPOutputStream r2 = new java.util.zip.GZIPOutputStream     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            byte[] r4 = r4.getBytes()     // Catch: java.lang.Throwable -> L22 java.lang.Exception -> L25
            r2.write(r4)     // Catch: java.lang.Throwable -> L22 java.lang.Exception -> L25
            r2.finish()     // Catch: java.lang.Throwable -> L22 java.lang.Exception -> L25
            byte[] r4 = r1.toByteArray()     // Catch: java.lang.Throwable -> L22 java.lang.Exception -> L25
            r2.close()     // Catch: java.lang.Exception -> L1d
            goto L21
        L1d:
            r0 = move-exception
            com.sensorsdata.analytics.android.sdk.SALog.printStackTrace(r0)
        L21:
            return r4
        L22:
            r4 = move-exception
            r0 = r2
            goto L39
        L25:
            r4 = move-exception
            goto L2b
        L27:
            r4 = move-exception
            goto L39
        L29:
            r4 = move-exception
            r2 = r0
        L2b:
            com.sensorsdata.analytics.android.sdk.SALog.printStackTrace(r4)     // Catch: java.lang.Throwable -> L22
            if (r2 == 0) goto L38
            r2.close()     // Catch: java.lang.Exception -> L34
            goto L38
        L34:
            r4 = move-exception
            com.sensorsdata.analytics.android.sdk.SALog.printStackTrace(r4)
        L38:
            return r0
        L39:
            if (r0 == 0) goto L43
            r0.close()     // Catch: java.lang.Exception -> L3f
            goto L43
        L3f:
            r0 = move-exception
            com.sensorsdata.analytics.android.sdk.SALog.printStackTrace(r0)
        L43:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.encrypt.SensorsDataEncrypt.gzipEventData(java.lang.String):byte[]");
    }

    public static boolean isECEncrypt() {
        try {
            Class.forName("org.spongycastle.jce.provider.BouncyCastleProvider");
            return true;
        } catch (Exception e) {
            SALog.printStackTrace(e);
            return false;
        }
    }

    private boolean isEncryptorTypeNull(SAEncryptListener sAEncryptListener) {
        if (!TextUtils.isEmpty(sAEncryptListener.asymmetricEncryptType()) && !TextUtils.isEmpty(sAEncryptListener.symmetricEncryptType())) {
            return false;
        }
        return true;
    }

    private boolean isSecretKeyNull(SecreteKey secreteKey) {
        if (secreteKey != null && !TextUtils.isEmpty(secreteKey.key) && secreteKey.version != 0) {
            return false;
        }
        return true;
    }

    private SecreteKey loadSecretKey() throws JSONException {
        if (this.mPersistentSecretKey != null) {
            return readAppKey();
        }
        return readLocalKey();
    }

    private SecreteKey readAppKey() {
        String str;
        int i;
        String str2;
        String str3;
        SecreteKey loadSecretKey = this.mPersistentSecretKey.loadSecretKey();
        if (loadSecretKey != null) {
            str = loadSecretKey.key;
            i = loadSecretKey.version;
            str3 = loadSecretKey.symmetricEncryptType;
            str2 = loadSecretKey.asymmetricEncryptType;
        } else {
            str = null;
            i = 0;
            str2 = null;
            str3 = null;
        }
        SALog.i(TAG, "readAppKey [key = " + str + " ,v = " + i + " ,symmetricEncryptType = " + str3 + " ,asymmetricEncryptType = " + str2 + "]");
        return new SecreteKey(str, i, str3, str2);
    }

    private SecreteKey readLocalKey() throws JSONException {
        String str;
        String str2;
        String str3;
        String string = SAStoreManager.getInstance().getString(SP_SECRET_KEY, "");
        int i = 0;
        if (!TextUtils.isEmpty(string)) {
            JSONObject jSONObject = new JSONObject(string);
            str = jSONObject.optString("key", "");
            i = jSONObject.optInt("version", 0);
            str3 = jSONObject.optString("symmetricEncryptType", "");
            str2 = jSONObject.optString("asymmetricEncryptType", "");
        } else {
            str = null;
            str2 = null;
            str3 = null;
        }
        SALog.i(TAG, "readLocalKey [key = " + str + " ,v = " + i + " ,symmetricEncryptType = " + str3 + " ,asymmetricEncryptType = " + str2 + "]");
        return new SecreteKey(str, i, str3, str2);
    }

    public String checkPublicSecretKey(Context context, String str, String str2, String str3, String str4) {
        try {
            SecreteKey loadSecretKey = loadSecretKey();
            if (loadSecretKey != null && !TextUtils.isEmpty(loadSecretKey.key)) {
                if (str.equals(loadSecretKey.version + "") && disposeECPublicKey(str2).equals(disposeECPublicKey(loadSecretKey.key))) {
                    if (str3 != null && str4 != null && (!str3.equals(loadSecretKey.symmetricEncryptType) || !str4.equals(loadSecretKey.asymmetricEncryptType))) {
                        return String.format(SADisplayUtil.getStringResource(context, R.string.sensors_analytics_encrypt_verify_fail_type), str3, str4, loadSecretKey.symmetricEncryptType, loadSecretKey.asymmetricEncryptType);
                    }
                    return SADisplayUtil.getStringResource(context, R.string.sensors_analytics_encrypt_pass);
                }
                return String.format(SADisplayUtil.getStringResource(context, R.string.sensors_analytics_encrypt_verify_fail_version), str, Integer.valueOf(loadSecretKey.version));
            }
            return SADisplayUtil.getStringResource(context, R.string.sensors_analytics_encrypt_key_null);
        } catch (Exception e) {
            SALog.printStackTrace(e);
            return "";
        }
    }

    public String disposeECPublicKey(String str) {
        if (!TextUtils.isEmpty(str) && str.startsWith("EC:")) {
            return str.substring(str.indexOf(":") + 1);
        }
        return str;
    }

    public JSONObject encryptTrackData(JSONObject jSONObject) {
        try {
            if (isSecretKeyNull(this.mSecreteKey)) {
                SecreteKey loadSecretKey = loadSecretKey();
                this.mSecreteKey = loadSecretKey;
                if (isSecretKeyNull(loadSecretKey)) {
                    return jSONObject;
                }
            }
            if (!isMatchEncryptType(this.mEncryptListener, this.mSecreteKey)) {
                this.mEncryptListener = getEncryptListener(this.mSecreteKey);
            }
            if (this.mEncryptListener == null) {
                return jSONObject;
            }
            String str = this.mSecreteKey.key;
            if (str.startsWith("EC:")) {
                str = str.substring(str.indexOf(":") + 1);
            }
            String encryptSymmetricKeyWithPublicKey = this.mEncryptListener.encryptSymmetricKeyWithPublicKey(str);
            if (TextUtils.isEmpty(encryptSymmetricKeyWithPublicKey)) {
                return jSONObject;
            }
            String encryptEvent = this.mEncryptListener.encryptEvent(gzipEventData(jSONObject.toString()));
            if (TextUtils.isEmpty(encryptEvent)) {
                return jSONObject;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("ekey", encryptSymmetricKeyWithPublicKey);
            jSONObject2.put("pkv", this.mSecreteKey.version);
            jSONObject2.put("payloads", encryptEvent);
            return jSONObject2;
        } catch (Exception e) {
            SALog.printStackTrace(e);
            return jSONObject;
        }
    }

    public SAEncryptListener getEncryptListener(SecreteKey secreteKey) {
        if (!isSecretKeyNull(secreteKey)) {
            for (SAEncryptListener sAEncryptListener : this.mListeners) {
                if (sAEncryptListener != null && isMatchEncryptType(sAEncryptListener, secreteKey)) {
                    return sAEncryptListener;
                }
            }
            return null;
        }
        return null;
    }

    public boolean isMatchEncryptType(SAEncryptListener sAEncryptListener, SecreteKey secreteKey) {
        if (sAEncryptListener != null && !isSecretKeyNull(secreteKey) && !isEncryptorTypeNull(sAEncryptListener) && sAEncryptListener.asymmetricEncryptType().equals(secreteKey.asymmetricEncryptType) && sAEncryptListener.symmetricEncryptType().equals(secreteKey.symmetricEncryptType)) {
            return true;
        }
        return false;
    }

    public boolean isPublicSecretKeyNull() {
        try {
            return TextUtils.isEmpty(loadSecretKey().key);
        } catch (Exception e) {
            SALog.printStackTrace(e);
            return true;
        }
    }

    public void saveSecretKey(SecreteKey secreteKey) {
        try {
            SALog.i(TAG, "[saveSecretKey] publicKey = " + secreteKey.toString());
            if (getEncryptListener(secreteKey) != null) {
                IPersistentSecretKey iPersistentSecretKey = this.mPersistentSecretKey;
                if (iPersistentSecretKey != null) {
                    iPersistentSecretKey.saveSecretKey(secreteKey);
                    SAStoreManager.getInstance().setString(SP_SECRET_KEY, "");
                } else {
                    SAStoreManager.getInstance().setString(SP_SECRET_KEY, secreteKey.toString());
                }
            }
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
    }
}
