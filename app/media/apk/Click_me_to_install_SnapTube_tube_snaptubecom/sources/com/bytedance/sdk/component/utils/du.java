package com.bytedance.sdk.component.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.lang.reflect.Method;
/* loaded from: classes.dex */
public final class du {
    @SuppressLint({"StaticFieldLeak"})
    private static Context EW = null;
    private static String NP = null;
    private static String Zd = null;
    private static boolean bTk = false;
    private static Resources lc = null;
    private static boolean oA = false;

    public static void EW(Context context) {
        EW = context;
    }

    public static int NP(Context context, String str) {
        return EW(context, str, "string");
    }

    private static String Zd(Context context) {
        if (Zd == null) {
            Zd = context.getPackageName();
        }
        return Zd;
    }

    public static int bTk(Context context, String str) {
        return EW(context, str, TtmlNode.TAG_STYLE);
    }

    public static int dZO(Context context, String str) {
        return EW(context, str, TtmlNode.ATTR_TTS_COLOR);
    }

    public static Drawable lc(Context context, String str) {
        try {
            return NP(context).getDrawable(Zd(context, str));
        } catch (Exception unused) {
            return null;
        }
    }

    public static int oA(Context context, String str) {
        return EW(context, str, "id");
    }

    public static int oIF(Context context, String str) {
        return NP(context).getColor(dZO(context, str));
    }

    public static int seu(Context context, String str) {
        return EW(context, str, "anim");
    }

    public static void EW(String str) {
        Zd = str;
    }

    public static Resources NP(Context context) {
        Resources resources = lc;
        if (resources == null) {
            resources = null;
        }
        Context context2 = EW;
        if (context2 != null) {
            resources = context2.getResources();
        }
        return resources == null ? context.getResources() : resources;
    }

    private static int EW(Context context, String str, String str2) {
        int identifier = NP(context).getIdentifier(str, str2, Zd(context));
        if (identifier == 0) {
            if (!oA) {
                lc(context);
                return NP(context).getIdentifier(str, str2, Zd(context));
            }
            return context.getResources().getIdentifier(str, str2, Zd(context));
        }
        return identifier;
    }

    public static synchronized void lc(Context context) {
        synchronized (du.class) {
            try {
                if (TextUtils.isEmpty(NP)) {
                    return;
                }
                Resources resources = context.getResources();
                lc = new Resources(NP(resources.getAssets(), NP + "/apk/base-1.apk"), resources.getDisplayMetrics(), resources.getConfiguration());
                Zd = context.getPackageName();
                oA = true;
            } catch (Throwable th) {
                Log.e("ResourceHelp", "makePluginResources failed", th);
            }
        }
    }

    public static int Zd(Context context, String str) {
        try {
            return EW(context, str, "drawable");
        } catch (Exception unused) {
            return 0;
        }
    }

    private static AssetManager NP(AssetManager assetManager, String str) {
        AssetManager assetManager2;
        try {
            if (assetManager.getClass().getName().equals("android.content.res.BaiduAssetManager")) {
                assetManager2 = (AssetManager) Class.forName("android.content.res.BaiduAssetManager").getConstructor(null).newInstance(null);
            } else {
                assetManager2 = (AssetManager) AssetManager.class.newInstance();
            }
            EW(assetManager2, str);
            assetManager = assetManager2;
        } catch (Exception unused) {
            EW(assetManager, str);
        }
        try {
            XiW.EW(assetManager, "ensureStringBlocks", new Object[0]);
        } catch (Exception unused2) {
        }
        return assetManager;
    }

    public static String EW(Context context, String str) {
        return NP(context).getString(NP(context, str));
    }

    public static boolean EW(AssetManager assetManager, String str) {
        Method EW2 = XiW.EW((Class<?>) AssetManager.class, "addAssetPath", (Class<?>[]) new Class[]{String.class});
        if (EW2 == null) {
            EW2 = XiW.EW((Class<?>) AssetManager.class, "addAssetPath", (Class<?>[]) new Class[]{String.class});
        }
        if (EW2 != null) {
            int i = 3;
            while (true) {
                int i2 = i - 1;
                if (i < 0) {
                    break;
                } else if (((Integer) EW2.invoke(assetManager, str)).intValue() != 0) {
                    return true;
                } else {
                    i = i2;
                }
            }
        }
        return false;
    }
}
