package com.wandoujia.mtdownload.dashmpd.download;

import com.mbridge.msdk.foundation.tools.SameMD5;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.mtdownload.dashmpd.download.DashMpdDownloadHelper;
import java.io.File;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.gl0;
import o.i14;
import o.nf1;
import o.tu2;
import o.wq7;
import o.zp7;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public final class DashMpdDownloadHelper {
    public static final a c = new a(null);
    public static final long d = TimeUnit.DAYS.toMillis(2);
    public final String a;
    public final i14 b;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(String str) {
            File[] listFiles;
            if (str != null && str.length() != 0) {
                File file = new File(str);
                if (!file.exists()) {
                    return;
                }
                if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
                    for (File file2 : listFiles) {
                        if (file2.isDirectory()) {
                            DashMpdDownloadHelper.c.a(file2.getAbsolutePath());
                        } else {
                            file2.delete();
                        }
                    }
                }
                file.delete();
            }
        }

        public final void b(String str) {
            if (str == null) {
                return;
            }
            File file = new File(str);
            if (file.isFile() && file.exists() && !file.delete()) {
                File file2 = new File(file.getAbsolutePath() + System.currentTimeMillis());
                if (file.renameTo(file2)) {
                    file = file2;
                }
                file.delete();
            }
        }

        public final long c(String str) {
            if (str == null) {
                return -1L;
            }
            File file = new File(str);
            if (!file.exists() || !file.isFile()) {
                return -1L;
            }
            return file.length();
        }

        public final String d(byte[] bArr) {
            BigInteger bigInteger = new BigInteger(1, bArr);
            zp7 zp7Var = zp7.a;
            String format = String.format("%032x", Arrays.copyOf(new Object[]{bigInteger}, 1));
            cr3.e(format, "format(format, *args)");
            return format;
        }

        public final String e(String str) {
            if (str != null && str.length() != 0) {
                String f = f(str);
                if (f != null && f.length() != 0) {
                    File parentFile = new File(str).getParentFile();
                    return new File(parentFile, "dashmpd/" + f).getAbsolutePath();
                }
                return f;
            }
            return str;
        }

        public final String f(String str) {
            if (str == null || str.length() == 0) {
                return null;
            }
            try {
                return i(str);
            } catch (NoSuchAlgorithmException e) {
                ProductionEnv.errorLog("DashMpdDownloadHelper", e);
                return null;
            }
        }

        public final boolean g(String str) {
            if (str == null) {
                return false;
            }
            File file = new File(str);
            if (!file.exists() || file.length() <= 0 || file.lastModified() + DashMpdDownloadHelper.d <= System.currentTimeMillis()) {
                return false;
            }
            return true;
        }

        public final String h(String str, String str2) {
            if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
                return null;
            }
            String str3 = File.separator;
            cr3.e(str3, "separator");
            if (wq7.M(str2, str3, false, 2, null)) {
                return str2;
            }
            cr3.e(str3, "separator");
            if (wq7.w(str, str3, false, 2, null)) {
                return str + str2;
            }
            return str + str3 + str2;
        }

        public final String i(String str) {
            if (str == null) {
                return null;
            }
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            byte[] bytes = str.getBytes(gl0.b);
            cr3.e(bytes, "this as java.lang.String).getBytes(charset)");
            messageDigest.update(bytes);
            return d(messageDigest.digest());
        }

        public final boolean j(String str, String str2) {
            if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
                File file = new File(str);
                File file2 = new File(str2);
                if (file2.exists()) {
                    file2.delete();
                }
                if (!file2.getParentFile().exists()) {
                    file2.getParentFile().mkdirs();
                }
                return file.renameTo(file2);
            }
            return false;
        }

        public final String k(String str) {
            cr3.f(str, "downloadFilePath");
            if (wq7.w(str, ".download", false, 2, null)) {
                String substring = str.substring(0, StringsKt__StringsKt.g0(str, '.', 0, false, 6, null));
                cr3.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                return e(substring);
            }
            return e(str);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public DashMpdDownloadHelper(String str) {
        cr3.f(str, "downloadFilePath");
        this.a = str;
        this.b = kotlin.b.b(new tu2() { // from class: com.wandoujia.mtdownload.dashmpd.download.DashMpdDownloadHelper$saveDir$2
            {
                super(0);
            }

            @Override // o.tu2
            @Nullable
            public final String invoke() {
                String str2;
                DashMpdDownloadHelper.a aVar = DashMpdDownloadHelper.c;
                str2 = DashMpdDownloadHelper.this.a;
                return aVar.k(str2);
            }
        });
    }

    public final String c(String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    a aVar = c;
                    String f = aVar.f(str);
                    if (f != null) {
                        String h = aVar.h(d(), f);
                        if (aVar.g(h)) {
                            cr3.c(h);
                            return h;
                        } else if (h != null && h.length() != 0) {
                            ProductionEnv.d("DashMpdDownloadHelper", "download:mpdUrl = " + str);
                            c.a.b(str, h);
                            if (aVar.c(h) > 0) {
                                return h;
                            }
                            aVar.b(h);
                            throw new DashMpdException(2, "file length invalid");
                        } else {
                            throw new DashMpdException(1, "savePath error is null, mpdUrl:" + str);
                        }
                    }
                    throw new DashMpdException(1, "getSaveName error, mpdUrl:" + str);
                }
            } catch (Exception e) {
                if (e instanceof DashMpdException) {
                    throw e;
                }
                throw new DashMpdException(e);
            }
        }
        throw new DashMpdException(3, "url is empty");
    }

    public final String d() {
        return (String) this.b.getValue();
    }
}
