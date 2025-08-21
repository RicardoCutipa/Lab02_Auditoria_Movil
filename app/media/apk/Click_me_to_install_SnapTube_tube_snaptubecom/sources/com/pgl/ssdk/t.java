package com.pgl.ssdk;

import android.content.SharedPreferences;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.javascript.Token;
/* loaded from: classes3.dex */
public class t {
    private static volatile String a = null;
    private static volatile String b = null;
    private static volatile boolean c = false;
    private static String d = null;
    private static String e = null;
    private static String f = null;
    private static int g = -1;
    private static long h = 0;
    private static long i = 0;
    private static volatile long j = -1;

    public static void a(File file, boolean z) {
        e a2;
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, CampaignEx.JSON_KEY_AD_R);
                try {
                    if (TextUtils.isEmpty(a) && (a2 = a(file)) != null) {
                        a = a(a2.a());
                        d = a2.b();
                        if (z) {
                            a();
                            try {
                                randomAccessFile2.close();
                                return;
                            } catch (IOException unused) {
                                return;
                            }
                        }
                    }
                    if (TextUtils.isEmpty(e)) {
                        e = a(randomAccessFile2);
                    }
                    if (h == 0) {
                        h = randomAccessFile2.length() / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
                    }
                    if (i == 0) {
                        i = b(file);
                    }
                    randomAccessFile2.close();
                } catch (FileNotFoundException unused2) {
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                } catch (IOException unused3) {
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused5) {
            }
        } catch (FileNotFoundException unused6) {
        } catch (IOException unused7) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String b() {
        String str;
        String str2;
        String str3;
        String str4;
        int i2;
        long j2;
        long j3;
        if (TextUtils.isEmpty(a) || TextUtils.isEmpty(e) || g == -1) {
            SharedPreferences a2 = u0.a(x.b());
            long j4 = -1;
            if (a2 != null) {
                j4 = a2.getLong("mt", -1L);
                str2 = a2.getString("sa", null);
                str3 = a2.getString("sj", null);
                str4 = a2.getString("md5", null);
                j2 = a2.getLong("as", 0L);
                j3 = a2.getLong("ds", 0L);
                i2 = a2.getInt("cpc", -1);
                str = a2.getString("ap", null);
            } else {
                str = null;
                str2 = null;
                str3 = null;
                str4 = null;
                i2 = 0;
                j2 = 0;
                j3 = 0;
            }
            String c2 = c();
            if (c2 == null) {
                return null;
            }
            File file = new File(c2);
            Object[] objArr = (Object[]) com.pgl.ssdk.ces.a.meta(Token.ARRAYCOMP, x.b(), c2);
            Integer num = (Integer) objArr[0];
            String str5 = (String) objArr[1];
            long lastModified = file.lastModified();
            if (lastModified == j4 && str2 != null && i2 != -1) {
                a = str2;
                d = str3;
                h = j2;
                i = j3;
                e = str4;
                g = i2;
                f = str;
            } else {
                j = lastModified;
                if (str5 != null) {
                    f = str5;
                }
                if (num != null) {
                    g = num.intValue();
                }
                a(file, false);
                a();
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(a)) {
                jSONObject.put("sign", a);
            }
            if (!TextUtils.isEmpty(d)) {
                jSONObject.put("subject", d);
            }
            if (!TextUtils.isEmpty(e)) {
                jSONObject.put("md5", e);
            }
            if (!TextUtils.isEmpty(f)) {
                jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, f);
            }
            long j5 = h;
            if (j5 != 0) {
                jSONObject.put("apkSize", j5);
            }
            long j6 = i;
            if (j6 != 0) {
                jSONObject.put("dexSize", j6);
            }
            int i3 = g;
            if (i3 != -1) {
                jSONObject.put("code", i3);
            }
            f();
            jSONObject.put("signpm", b);
            if (!TextUtils.isEmpty(b) && !TextUtils.isEmpty(a)) {
                if (!b.equals(a)) {
                    c = true;
                }
                jSONObject.put("rebud", c);
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return null;
        }
    }

    public static String c() {
        if (x.b() == null) {
            return null;
        }
        String packageCodePath = x.b().getPackageCodePath();
        if (TextUtils.isEmpty(packageCodePath)) {
            return null;
        }
        File file = new File(packageCodePath);
        if (!file.exists() || !file.canRead()) {
            return null;
        }
        return packageCodePath;
    }

    public static void d() {
        if (TextUtils.isEmpty(a)) {
            SharedPreferences a2 = u0.a(x.b());
            String str = null;
            long j2 = -1;
            if (a2 != null) {
                j2 = a2.getLong("mt", -1L);
                str = a2.getString("sa", null);
            }
            String c2 = c();
            if (TextUtils.isEmpty(c2)) {
                return;
            }
            File file = new File(c2);
            long lastModified = file.lastModified();
            if (lastModified == j2 && str != null) {
                a = str;
            } else {
                j = lastModified;
                a(file, true);
                a();
            }
        }
        f();
        if (!TextUtils.isEmpty(b) && !TextUtils.isEmpty(a) && !b.equals(a)) {
            c = true;
        }
    }

    public static String e() {
        d();
        return a;
    }

    public static String f() {
        if (!TextUtils.isEmpty(b)) {
            return b;
        }
        try {
            String a2 = a(x.b().getPackageManager().getPackageInfo(x.b().getPackageName(), 64).signatures[0].toByteArray());
            b = a2;
            return a2;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean g() {
        d();
        return c;
    }

    public static void a() {
        SharedPreferences a2 = u0.a(x.b());
        if (a2 != null) {
            if (!TextUtils.isEmpty(a)) {
                a2.edit().putString("sa", a).apply();
            }
            if (!TextUtils.isEmpty(e)) {
                a2.edit().putString("md5", e).apply();
            }
            if (!TextUtils.isEmpty(d)) {
                a2.edit().putString("sj", d).apply();
            }
            if (h != 0) {
                a2.edit().putLong("as", h).apply();
            }
            if (i != 0) {
                a2.edit().putLong("ds", i).apply();
            }
            if (j != -1) {
                a2.edit().putLong("mt", j).apply();
            }
            if (g != -1) {
                a2.edit().putInt("cpc", g).apply();
            }
            if (TextUtils.isEmpty(f)) {
                return;
            }
            a2.edit().putString("ap", f).apply();
        }
    }

    public static String a(byte[] bArr) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA1").digest(bArr);
            StringBuilder sb = new StringBuilder();
            for (byte b2 : digest) {
                sb.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3).toUpperCase());
                sb.append(":");
            }
            return sb.substring(0, sb.length() - 1);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0046  */
    @com.pgl.ssdk.ces.out.DungeonFlag
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.pgl.ssdk.e a(java.io.File r6) {
        /*
            r0 = 0
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L24 com.pgl.ssdk.f.a -> L26
            java.lang.String r2 = "r"
            r1.<init>(r6, r2)     // Catch: java.lang.Throwable -> L24 com.pgl.ssdk.f.a -> L26
            long r2 = r1.length()     // Catch: java.lang.Throwable -> L20 com.pgl.ssdk.f.a -> L22
            r4 = 0
            com.pgl.ssdk.o r2 = com.pgl.ssdk.p.a(r1, r4, r2)     // Catch: java.lang.Throwable -> L20 com.pgl.ssdk.f.a -> L22
            com.pgl.ssdk.c$a r3 = com.pgl.ssdk.c.a(r2)     // Catch: java.lang.Throwable -> L20 com.pgl.ssdk.f.a -> L22
            java.util.List r2 = com.pgl.ssdk.k.a(r2, r3)     // Catch: java.lang.Throwable -> L20 com.pgl.ssdk.f.a -> L22
            r1.close()     // Catch: java.io.IOException -> L1e
            goto L38
        L1e:
            goto L38
        L20:
            goto L29
        L22:
            goto L32
        L24:
            goto L28
        L26:
            goto L31
        L28:
            r1 = r0
        L29:
            if (r1 == 0) goto L37
            r1.close()     // Catch: java.io.IOException -> L2f
            goto L37
        L2f:
            goto L37
        L31:
            r1 = r0
        L32:
            if (r1 == 0) goto L37
            r1.close()     // Catch: java.io.IOException -> L2f
        L37:
            r2 = r0
        L38:
            if (r2 == 0) goto L40
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto L44
        L40:
            java.util.List r2 = com.pgl.ssdk.j.a(r6)
        L44:
            if (r2 == 0) goto L54
            boolean r6 = r2.isEmpty()
            if (r6 != 0) goto L54
            r6 = 0
            java.lang.Object r6 = r2.get(r6)
            com.pgl.ssdk.e r6 = (com.pgl.ssdk.e) r6
            return r6
        L54:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.t.a(java.io.File):com.pgl.ssdk.e");
    }

    public static long b(File file) {
        String format;
        ZipFile zipFile = null;
        try {
            try {
                ZipFile zipFile2 = new ZipFile(file);
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    if (i2 == 0) {
                        format = "classes.dex";
                    } else {
                        format = String.format(Locale.getDefault(), "classes%d.dex", Integer.valueOf(i2));
                    }
                    ZipEntry entry = zipFile2.getEntry(format);
                    if (entry == null) {
                        break;
                    }
                    try {
                        i3 = (int) (i3 + entry.getSize());
                        i2++;
                    } catch (ZipException unused) {
                        zipFile = zipFile2;
                        if (zipFile != null) {
                            zipFile.close();
                            return 0L;
                        }
                        return 0L;
                    } catch (IOException unused2) {
                        zipFile = zipFile2;
                        if (zipFile != null) {
                            zipFile.close();
                            return 0L;
                        }
                        return 0L;
                    } catch (Throwable th) {
                        th = th;
                        zipFile = zipFile2;
                        if (zipFile != null) {
                            try {
                                zipFile.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                }
                long j2 = i3 / 1000;
                try {
                    zipFile2.close();
                } catch (IOException unused4) {
                }
                return j2;
            } catch (IOException unused5) {
                return 0L;
            }
        } catch (ZipException unused6) {
        } catch (IOException unused7) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String a(RandomAccessFile randomAccessFile) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            byte[] bArr = new byte[ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES];
            while (true) {
                int read = randomAccessFile.read(bArr);
                if (read == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, read);
            }
            String bigInteger = new BigInteger(1, messageDigest.digest()).toString(16);
            while (bigInteger.length() < 32) {
                bigInteger = MBridgeConstans.ENDCARD_URL_TYPE_PL.concat(bigInteger);
            }
            return bigInteger;
        } catch (FileNotFoundException | IOException | NoSuchAlgorithmException unused) {
            return "";
        }
    }
}
