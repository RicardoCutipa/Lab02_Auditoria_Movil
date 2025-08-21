package com.wandoujia.download.utils;

import android.content.Context;
import android.os.Environment;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Pair;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.model.AdPayload;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.download.rpc.DownloadConstants;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o.ai;
import o.ap7;
import o.di2;
import o.rh2;
import o.up1;
import o.us4;
/* loaded from: classes4.dex */
public abstract class StorageUtil {
    public static final String a = "StorageUtil";
    public static String b;
    public static String c;

    /* loaded from: classes4.dex */
    public static class GenerateSaveFileException extends Exception {
        private static final long serialVersionUID = -7012378141199515715L;
        String mMessage;
        int mStatus;

        public GenerateSaveFileException(int i, String str) {
            this.mStatus = i;
            this.mMessage = str;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return this.mMessage;
        }

        public int getStatus() {
            return this.mStatus;
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[DownloadConstants.ResourceType.values().length];
            a = iArr;
            try {
                iArr[DownloadConstants.ResourceType.APP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[DownloadConstants.ResourceType.PATCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[DownloadConstants.ResourceType.IMAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[DownloadConstants.ResourceType.VIDEO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[DownloadConstants.ResourceType.COMIC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static String a(String str, String str2, String str3, String str4, DownloadConstants.ResourceType resourceType, long j, String str5) {
        if (TextUtils.isEmpty(str3)) {
            if (j > 0) {
                str3 = f(resourceType, j);
            } else {
                str3 = e(resourceType);
            }
        }
        String str6 = null;
        if (TextUtils.isEmpty(str3)) {
            return null;
        }
        String replaceFirst = str3.replaceFirst(AdPayload.FILE_SCHEME, "");
        if (!replaceFirst.endsWith("/")) {
            replaceFirst = replaceFirst + "/";
        }
        File file = new File(replaceFirst);
        if (!file.exists() && !file.mkdirs() && !file.exists()) {
            throw new GenerateSaveFileException(492, "unable to make folder");
        }
        if (TextUtils.isEmpty(str)) {
            str = h(str2);
        }
        if (!TextUtils.isEmpty(str)) {
            str = rh2.k(str);
        }
        String c2 = c(str2);
        if (TextUtils.isEmpty(c2)) {
            c2 = b(resourceType);
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(c2)) {
            if (TextUtils.isEmpty(str5)) {
                str5 = String.valueOf(System.currentTimeMillis());
            }
            str6 = replaceFirst + str + "_" + str5 + "." + c2;
        } else if (!TextUtils.isEmpty(str4)) {
            String replace = str4.replace("\"", "");
            if (!TextUtils.isEmpty(replace)) {
                Matcher matcher = Pattern.compile(".*filename=(.*)").matcher(replace.toLowerCase());
                if (matcher.find()) {
                    String group = matcher.group(1);
                    int indexOf = group.indexOf(59);
                    if (indexOf != -1) {
                        group = group.substring(0, indexOf);
                    }
                    str6 = replaceFirst + System.currentTimeMillis() + "_" + group;
                }
            }
        }
        if (!TextUtils.isEmpty(str6)) {
            if (di2.y(i(str6).getAbsolutePath()) >= j) {
                ProductionEnv.debugLog(a, "generateSaveFile: " + str6);
                return str6;
            }
            throw new GenerateSaveFileException(498, "insufficient space on external storage");
        }
        throw new GenerateSaveFileException(492, "unable to generate file name");
    }

    public static String b(DownloadConstants.ResourceType resourceType) {
        int i = a.a[resourceType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return "";
                        }
                        return ".buka";
                    }
                    return ".mp4";
                }
                return ".png";
            }
            return ".patch";
        }
        return ".apk";
    }

    public static String c(String str) {
        return us4.a(str);
    }

    public static File[] d(Context context) {
        return context.getExternalCacheDirs();
    }

    public static String e(DownloadConstants.ResourceType resourceType) {
        return f(resourceType, -1L);
    }

    public static String f(DownloadConstants.ResourceType resourceType, long j) {
        if (ai.c()) {
            return g(k().getAbsolutePath(), resourceType);
        }
        return g(ap7.n().m(j), resourceType);
    }

    public static String g(String str, DownloadConstants.ResourceType resourceType) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String str2 = str + "/" + up1.b + "/" + resourceType.name().toLowerCase() + "/";
        File file = new File(str2);
        if (!file.exists() && !file.mkdirs() && !file.exists()) {
            return null;
        }
        return str2;
    }

    public static String h(String str) {
        return us4.b(str);
    }

    public static File i(String str) {
        File downloadCacheDirectory = Environment.getDownloadCacheDirectory();
        if (str.startsWith(downloadCacheDirectory.getPath())) {
            return downloadCacheDirectory;
        }
        File file = new File(rh2.e(str));
        if (file.exists()) {
            return file;
        }
        throw new IllegalArgumentException("Cannot determine filesystem root for " + str);
    }

    public static List j() {
        String str;
        String str2;
        List<String> l = ap7.n().l();
        try {
            str = Environment.getExternalStorageDirectory().getCanonicalPath();
        } catch (IOException e) {
            e.printStackTrace();
            str = null;
        }
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            for (String str3 : l) {
                arrayList.add(Pair.create(str3, 0));
            }
        } else {
            for (String str4 : l) {
                try {
                    str2 = new File(str4).getCanonicalPath();
                } catch (IOException e2) {
                    e2.printStackTrace();
                    str2 = null;
                }
                if (rh2.h(str2, str)) {
                    arrayList.add(Pair.create(str4, 0));
                } else {
                    arrayList.add(Pair.create(str4, 1));
                }
            }
        }
        return arrayList;
    }

    public static File k() {
        File B = di2.B(GlobalConfig.getAppContext());
        if (B == null) {
            return di2.I(GlobalConfig.getAppContext());
        }
        return B;
    }

    public static boolean l(long j) {
        if (j < 0) {
            return true;
        }
        List l = ap7.n().l();
        if (l.size() == 0) {
            String K = Config.K();
            if (di2.e(K)) {
                l.add(K);
            }
        }
        Iterator it2 = l.iterator();
        while (it2.hasNext()) {
            if (di2.y((String) it2.next()) >= j) {
                return true;
            }
        }
        return false;
    }

    public static boolean m() {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return false;
        }
        return true;
    }

    public static boolean n(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(PhoenixApplication.y().getFilesDir().getParentFile().getAbsolutePath());
    }

    public static boolean o(String str) {
        return !str.startsWith(Environment.getExternalStorageDirectory().getAbsolutePath());
    }

    public static boolean p(String str) {
        File parentFile;
        File externalFilesDir;
        File parentFile2;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Context y = PhoenixApplication.y();
            if (TextUtils.isEmpty(b) && (externalFilesDir = y.getExternalFilesDir(null)) != null && (parentFile2 = externalFilesDir.getParentFile()) != null) {
                b = parentFile2.getAbsolutePath();
            }
            if (TextUtils.isEmpty(c) && (parentFile = y.getFilesDir().getParentFile()) != null) {
                c = parentFile.getAbsolutePath();
            }
            if (!str.startsWith(b)) {
                if (!str.startsWith(c)) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean q(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String absolutePath = new File(str).getAbsolutePath();
        File[] d = d(context);
        if (d != null && d.length != 0) {
            for (File file : d) {
                if (file != null && absolutePath.startsWith(file.getParentFile().getAbsolutePath())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static long r(long j) {
        if (j <= 0) {
            return -1L;
        }
        long j2 = (j / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        long highestOneBit = Long.highestOneBit(j2);
        if ((j2 - highestOneBit) * 2 > highestOneBit) {
            return highestOneBit << 1;
        }
        return highestOneBit;
    }
}
