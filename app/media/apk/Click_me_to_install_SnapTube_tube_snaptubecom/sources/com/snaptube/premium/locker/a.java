package com.snaptube.premium.locker;

import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.locker.LockerResult;
import com.snaptube.premium.locker.exception.LockerException;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.MediaScanUtil;
import java.io.File;
import java.io.FileFilter;
import java.nio.charset.Charset;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.di2;
import o.e08;
import o.gl0;
import o.nf1;
import o.no5;
import o.pb6;
import o.qd3;
import o.wq7;
import o.zb3;
/* loaded from: classes4.dex */
public final class a implements zb3 {
    public static final C0414a b = new C0414a(null);
    public final qd3 a;

    /* renamed from: com.snaptube.premium.locker.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class C0414a {
        public C0414a() {
        }

        public /* synthetic */ C0414a(nf1 nf1Var) {
            this();
        }
    }

    public a(qd3 qd3Var) {
        cr3.f(qd3Var, "pathValidator");
        this.a = qd3Var;
    }

    public static final boolean g(File file) {
        return !cr3.a(file.getName(), ".nomedia");
    }

    public static final boolean h(File file) {
        return !cr3.a(file.getName(), ".nomedia");
    }

    @Override // o.zb3
    public String a(String str, String str2) {
        cr3.f(str, "dir");
        cr3.f(str2, "originFilePath");
        String b2 = b(str, str2);
        if (b2 != null) {
            if (f(str)) {
                k(str2, b2);
                return b2;
            }
            throw new LockerException(LockerResult.ErrorType.CREATE_NO_MEDIA_ERROR, "create no media file error", str2, b2);
        }
        throw new LockerException(LockerResult.ErrorType.DEST_IS_NULL, "makeSecretPath failed", str2, b2);
    }

    @Override // o.zb3
    public String b(String str, String str2) {
        String G;
        String str3;
        String str4;
        File[] listFiles;
        cr3.f(str, "dir");
        cr3.f(str2, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        if (!new File(str).exists() || (listFiles = new File(str).listFiles(new FileFilter() { // from class: o.aa4
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                boolean g;
                g = com.snaptube.premium.locker.a.g(file);
                return g;
            }
        })) == null || listFiles.length == 0) {
            for (int i = 0; i < 41; i++) {
                String j = j();
                String str5 = File.separator;
                File file = new File(str, j + str5);
                if (file.mkdirs()) {
                    new File(file, ".video" + str5).mkdirs();
                    new File(file, ".audio" + str5).mkdirs();
                    new File(file, ".image" + str5).mkdirs();
                }
            }
        }
        String str6 = str2;
        boolean z = false;
        for (int i2 = 0; i2 < 10000; i2++) {
            String obj = StringsKt__StringsKt.a1(wq7.G(str6, "&", "", false, 4, null)).toString();
            if (i2 != 0 && !z) {
                String str7 = File.separator;
                cr3.e(str7, "separator");
                G = wq7.G(obj, str7, "&", false, 4, null) + "snap_secret_end" + i2;
            } else {
                String str8 = File.separator;
                cr3.e(str8, "separator");
                G = wq7.G(obj, str8, "&", false, 4, null);
            }
            String str9 = G;
            File[] listFiles2 = new File(str).listFiles(new FileFilter() { // from class: o.ba4
                @Override // java.io.FileFilter
                public final boolean accept(File file2) {
                    boolean h;
                    h = com.snaptube.premium.locker.a.h(file2);
                    return h;
                }
            });
            if (listFiles2 == null || listFiles2.length == 0) {
                return str2;
            }
            int i3 = 0;
            File file2 = null;
            do {
                if (i3 < listFiles2.length) {
                    file2 = listFiles2[i3];
                    i3++;
                }
                if (file2 == null || file2.isDirectory()) {
                    break;
                }
            } while (i3 < listFiles2.length);
            if (file2 != null && !file2.isDirectory()) {
                return str2;
            }
            File file3 = new File(file2, i(str2) + File.separator);
            if (!file3.exists()) {
                file3.mkdirs();
            }
            Charset charset = gl0.b;
            byte[] bytes = str9.getBytes(charset);
            cr3.e(bytes, "this as java.lang.String).getBytes(charset)");
            int length = bytes.length;
            byte[] bytes2 = ".download".getBytes(charset);
            cr3.e(bytes2, "this as java.lang.String).getBytes(charset)");
            if (length > 170 - bytes2.length) {
                String name = new File(str6).getName();
                cr3.e(name, "originName");
                String substring = str6.substring(0, StringsKt__StringsKt.h0(str6, name, 0, false, 6, null));
                cr3.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                byte[] bytes3 = substring.getBytes(charset);
                cr3.e(bytes3, "this as java.lang.String).getBytes(charset)");
                byte[] bytes4 = ".download".getBytes(charset);
                cr3.e(bytes4, "this as java.lang.String).getBytes(charset)");
                int length2 = (170 - bytes3.length) - bytes4.length;
                int h0 = StringsKt__StringsKt.h0(name, ".", 0, false, 6, null);
                if (h0 >= 0) {
                    str3 = name.substring(0, h0);
                    cr3.e(str3, "this as java.lang.String…ing(startIndex, endIndex)");
                    str4 = name.substring(h0, name.length());
                    cr3.e(str4, "this as java.lang.String…ing(startIndex, endIndex)");
                    String substring2 = name.substring(h0, name.length());
                    cr3.e(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    byte[] bytes5 = substring2.getBytes(charset);
                    cr3.e(bytes5, "this as java.lang.String).getBytes(charset)");
                    length2 -= bytes5.length;
                } else {
                    str3 = name;
                    str4 = null;
                }
                int h02 = StringsKt__StringsKt.h0(str9, "snap_secret_end", 0, false, 6, null);
                if (h02 >= 0) {
                    String substring3 = str9.substring(h02, str9.length());
                    cr3.e(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    byte[] bytes6 = substring3.getBytes(charset);
                    cr3.e(bytes6, "this as java.lang.String).getBytes(charset)");
                    length2 -= bytes6.length;
                }
                String d = e08.d(str3, length2);
                if (str4 != null) {
                    d = d + str4;
                }
                str6 = new File(new File(str2).getParent(), d).getAbsolutePath();
                cr3.e(str6, "File(File(path).parent, cutName).absolutePath");
                z = true;
            } else {
                File file4 = new File(file3, str9);
                qd3 qd3Var = this.a;
                String absolutePath = file4.getAbsolutePath();
                cr3.e(absolutePath, "file.absolutePath");
                if (qd3Var.a(absolutePath)) {
                    String absolutePath2 = file4.getAbsolutePath();
                    cr3.e(absolutePath2, "file.absolutePath");
                    return StringsKt__StringsKt.a1(absolutePath2).toString();
                }
                z = false;
            }
        }
        return null;
    }

    @Override // o.zb3
    public void c(String str, String str2) {
        cr3.f(str, "lockFilePath");
        cr3.f(str2, "originFilePath");
        k(str, str2);
    }

    public final boolean f(String str) {
        if (!no5.c() || str.length() <= 0) {
            return false;
        }
        File file = new File(str);
        if (!file.exists() || !file.isDirectory()) {
            file.mkdirs();
        }
        File file2 = new File(str, ".nomedia");
        if (file2.exists()) {
            return true;
        }
        try {
            return file2.createNewFile();
        } catch (Throwable th) {
            ProductionEnv.logException("CreateSecretDirException", new Throwable(file2.getAbsolutePath(), th));
            return false;
        }
    }

    public final String i(String str) {
        int d = MediaScanUtil.d(str);
        if (d != 1) {
            if (d != 3) {
                return ".audio";
            }
            return ".image";
        }
        return ".video";
    }

    public final String j() {
        return pb6.b(10);
    }

    public final void k(String str, String str2) {
        boolean z;
        if (str != null) {
            if (str2 != null) {
                File file = new File(str);
                if (file.exists()) {
                    boolean z2 = false;
                    try {
                        z = file.renameTo(new File(str2));
                    } catch (Exception e) {
                        ProductionEnv.errorLog("Locker", e);
                        z = false;
                    }
                    if (z) {
                        return;
                    }
                    File file2 = new File(str2);
                    if (di2.d(file2.getParentFile())) {
                        if (file.isFile()) {
                            if (!file2.isDirectory()) {
                                try {
                                    z2 = di2.i(file, file2);
                                } catch (Exception unused) {
                                }
                                if (z2) {
                                    if (new File(str).delete()) {
                                        return;
                                    }
                                    throw new LockerException(LockerResult.ErrorType.DELETE_FAIL, null, str, str2);
                                }
                                throw new LockerException(LockerResult.ErrorType.COPY_FAIL, null, str, str2);
                            }
                            throw new LockerException(LockerResult.ErrorType.DEST_IS_NOT_FILE, null, str, str2);
                        }
                        throw new LockerException(LockerResult.ErrorType.SRC_IS_NOT_FILE, null, str, str2);
                    }
                    throw new LockerException(LockerResult.ErrorType.NO_PERMISSION, null, str, str2);
                }
                throw new LockerException(LockerResult.ErrorType.SRC_NOT_EXIST, null, str, str2);
            }
            throw new LockerException(LockerResult.ErrorType.DEST_PATH_INVALID, null, str, null);
        }
        throw new LockerException(LockerResult.ErrorType.SRC_PATH_INVALID, null, null, str2);
    }
}
