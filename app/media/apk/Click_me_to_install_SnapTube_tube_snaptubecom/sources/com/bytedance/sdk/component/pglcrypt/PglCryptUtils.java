package com.bytedance.sdk.component.pglcrypt;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class PglCryptUtils {
    public static final int BASE64_FAILED = 504;
    public static final int COMPRESS_FAILED = 503;
    public static final int CRYPT_OK = 0;
    public static final int CYPHER_VERSION = 4;
    public static final int DECRYPT_FAILED = 506;
    public static final int ENCRYPT_FAILED = 505;
    private static volatile PglCryptUtils EW = null;
    public static final int INPUT_INVALID = 502;
    public static final String KEY_CYPHER = "cypher";
    public static final String KEY_MESSAGE = "message";
    public static final int LOAD_SO_FAILED = 501;
    private static volatile boolean NP = true;

    private PglCryptUtils() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.OutputStream, java.io.ByteArrayOutputStream] */
    private static byte[] EW(String str) {
        GZIPOutputStream gZIPOutputStream;
        GZIPOutputStream gZIPOutputStream2 = null;
        if (str != null) {
            ?? length = str.length();
            try {
                try {
                    if (length != 0) {
                        try {
                            length = new ByteArrayOutputStream();
                            try {
                                gZIPOutputStream = new GZIPOutputStream(length);
                                try {
                                    gZIPOutputStream.write(str.getBytes("utf-8"));
                                    gZIPOutputStream.close();
                                    byte[] byteArray = length.toByteArray();
                                    length.close();
                                    return byteArray;
                                } catch (Exception e) {
                                    e = e;
                                    Log.e("ARMOR", e.toString());
                                    if (gZIPOutputStream != null) {
                                        gZIPOutputStream.close();
                                    }
                                    if (length != 0) {
                                        byte[] byteArray2 = length.toByteArray();
                                        length.close();
                                        return byteArray2;
                                    }
                                    return null;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                gZIPOutputStream = null;
                            } catch (Throwable th) {
                                th = th;
                                if (gZIPOutputStream2 != null) {
                                    try {
                                        gZIPOutputStream2.close();
                                    } catch (Exception e3) {
                                        Log.e("ARMOR", e3.toString());
                                        throw th;
                                    }
                                }
                                if (length != 0) {
                                    length.toByteArray();
                                    length.close();
                                }
                                throw th;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            length = 0;
                            gZIPOutputStream = null;
                        } catch (Throwable th2) {
                            th = th2;
                            length = 0;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    gZIPOutputStream2 = gZIPOutputStream;
                }
            } catch (Exception e5) {
                Log.e("ARMOR", e5.toString());
                return null;
            }
        }
        return null;
    }

    public static native byte[] bc(int i, byte[] bArr);

    public static PglCryptUtils getInstance() {
        if (EW == null) {
            synchronized (PglCryptUtils.class) {
                try {
                    if (EW == null) {
                        System.loadLibrary("pglarmor");
                        EW = new PglCryptUtils();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    public Pair<Integer, String> cypher4Decrypt(String str) {
        byte[] bArr;
        if (!NP) {
            return new Pair<>(Integer.valueOf((int) LOAD_SO_FAILED), null);
        }
        if (str != null && str.length() != 0) {
            byte[] decode = Base64.decode(str, 0);
            if (decode != null && decode.length != 0) {
                try {
                    bArr = bc(TTAdConstant.IMAGE_MODE_1011, decode);
                } catch (Throwable th) {
                    Log.e("ARMOR", th.toString());
                    bArr = null;
                }
                if (bArr != null && bArr.length != 0) {
                    String EW2 = EW(bArr);
                    if (TextUtils.isEmpty(EW2)) {
                        return new Pair<>(Integer.valueOf((int) COMPRESS_FAILED), null);
                    }
                    return new Pair<>(0, EW2);
                }
                return new Pair<>(Integer.valueOf((int) DECRYPT_FAILED), null);
            }
            return new Pair<>(Integer.valueOf((int) BASE64_FAILED), null);
        }
        return new Pair<>(Integer.valueOf((int) INPUT_INVALID), null);
    }

    public Pair<Integer, JSONObject> cypher4Encrypt(JSONObject jSONObject) throws JSONException {
        byte[] bArr;
        if (NP) {
            if (jSONObject == null) {
                return new Pair<>(Integer.valueOf((int) INPUT_INVALID), null);
            }
            byte[] EW2 = EW(jSONObject.toString());
            if (EW2 != null && EW2.length != 0) {
                try {
                    bArr = bc(TTAdConstant.IMAGE_MODE_1010, EW2);
                } catch (Throwable th) {
                    Log.e("ARMOR", th.toString());
                    bArr = null;
                }
                if (bArr != null && bArr.length != 0) {
                    String encodeToString = Base64.encodeToString(bArr, 0);
                    JSONObject jSONObject2 = new JSONObject();
                    if (TextUtils.isEmpty(encodeToString)) {
                        return new Pair<>(Integer.valueOf((int) BASE64_FAILED), null);
                    }
                    jSONObject2.put("message", encodeToString);
                    jSONObject2.put("cypher", 4);
                    return new Pair<>(0, jSONObject2);
                }
                return new Pair<>(Integer.valueOf((int) ENCRYPT_FAILED), null);
            }
            return new Pair<>(Integer.valueOf((int) COMPRESS_FAILED), null);
        }
        return new Pair<>(Integer.valueOf((int) LOAD_SO_FAILED), null);
    }

    private static String EW(byte[] bArr) {
        GZIPInputStream gZIPInputStream;
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        Exception exc;
        String str;
        ByteArrayInputStream byteArrayInputStream;
        GZIPInputStream gZIPInputStream2 = null;
        String str2 = null;
        gZIPInputStream2 = null;
        gZIPInputStream2 = null;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr);
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                try {
                    gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                } catch (Exception e) {
                    exc = e;
                    str = null;
                }
            } catch (Throwable th2) {
                gZIPInputStream = gZIPInputStream2;
                th = th2;
            }
        } catch (Exception e2) {
            byteArrayOutputStream = null;
            exc = e2;
            str = null;
        } catch (Throwable th3) {
            gZIPInputStream = null;
            th = th3;
            byteArrayOutputStream = null;
        }
        try {
            byte[] bArr2 = new byte[1024];
            while (true) {
                int read = gZIPInputStream.read(bArr2);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr2, 0, read);
                } else {
                    str2 = byteArrayOutputStream.toString("utf-8");
                    byteArrayInputStream.close();
                    try {
                        gZIPInputStream.close();
                        byteArrayOutputStream.close();
                        return str2;
                    } catch (Exception e3) {
                        Log.e("ARMOR", e3.toString());
                        return str2;
                    }
                }
            }
        } catch (Exception e4) {
            str = str2;
            gZIPInputStream2 = gZIPInputStream;
            exc = e4;
            Log.e("ARMOR", exc.toString());
            if (gZIPInputStream2 != null) {
                try {
                    gZIPInputStream2.close();
                } catch (Exception e5) {
                    Log.e("ARMOR", e5.toString());
                    return str;
                }
            }
            if (byteArrayOutputStream != null) {
                byteArrayOutputStream.close();
            }
            return str;
        } catch (Throwable th4) {
            th = th4;
            if (gZIPInputStream != null) {
                try {
                    gZIPInputStream.close();
                } catch (Exception e6) {
                    Log.e("ARMOR", e6.toString());
                    throw th;
                }
            }
            if (byteArrayOutputStream != null) {
                byteArrayOutputStream.close();
            }
            throw th;
        }
    }

    public Pair<Integer, byte[]> cypher4Encrypt(byte[] bArr) {
        byte[] bArr2;
        if (!NP) {
            return new Pair<>(Integer.valueOf((int) LOAD_SO_FAILED), null);
        }
        if (bArr != null && bArr.length != 0) {
            try {
                bArr2 = bc(TTAdConstant.IMAGE_MODE_1010, bArr);
            } catch (Throwable th) {
                Log.e("ARMOR", th.toString());
                bArr2 = null;
            }
            if (bArr2 != null && bArr2.length != 0) {
                return new Pair<>(0, bArr2);
            }
            return new Pair<>(Integer.valueOf((int) ENCRYPT_FAILED), null);
        }
        return new Pair<>(Integer.valueOf((int) INPUT_INVALID), null);
    }
}
