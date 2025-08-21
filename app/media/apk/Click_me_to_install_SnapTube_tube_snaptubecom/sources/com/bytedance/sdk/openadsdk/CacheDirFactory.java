package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.bTk;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.multipro.NP;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import java.io.File;
import o.c05;
import o.tz1;
/* loaded from: classes.dex */
public class CacheDirFactory {
    private static String EW = null;
    public static volatile c05 MEDIA_CACHE_DIR = null;
    public static String ROOT_DIR = null;
    public static final int SPLASH_USE_INTERNAL_STORAGE = 1;

    private static c05 EW() {
        if (MEDIA_CACHE_DIR == null) {
            synchronized (CacheDirFactory.class) {
                try {
                    if (MEDIA_CACHE_DIR == null) {
                        tz1 tz1Var = new tz1();
                        MEDIA_CACHE_DIR = tz1Var;
                        tz1Var.EW(getRootDir());
                        MEDIA_CACHE_DIR.Zd();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return MEDIA_CACHE_DIR;
    }

    public static int getCacheType() {
        return 1;
    }

    public static String getDiskCacheDirPath(String str) {
        return getRootDir() + File.separator + str;
    }

    public static c05 getICacheDir(int i) {
        return EW();
    }

    public static String getImageCacheDir() {
        if (EW == null) {
            EW = getDiskCacheDirPath(AppearanceType.IMAGE);
        }
        return EW;
    }

    public static String getRootDir() {
        if (!TextUtils.isEmpty(ROOT_DIR)) {
            return ROOT_DIR;
        }
        File EW2 = bTk.EW(PS.EW(), NP.lc(), "tt_ad");
        if (EW2.isFile()) {
            EW2.delete();
        }
        if (!EW2.exists()) {
            EW2.mkdirs();
        }
        String absolutePath = EW2.getAbsolutePath();
        ROOT_DIR = absolutePath;
        return absolutePath;
    }
}
