package com.bytedance.sdk.openadsdk.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Picture;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class jio {
    private static boolean AJB = true;
    private static float EW = -1.0f;
    private static int NP = -1;
    private static int Zd = -1;
    private static WindowManager bTk = null;
    private static Boolean dZO = null;
    private static float lc = -1.0f;
    private static int oA = -1;
    private static float oIF = -1.0f;
    private static final Object seu = new Object();

    public static int AJB(Context context) {
        return ((Integer) dZO(context).first).intValue();
    }

    private static boolean EW(int i) {
        return i == 0 || i == 8 || i == 4;
    }

    public static boolean Jjt(Context context) {
        return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
    }

    public static boolean Wd(Context context) {
        String str;
        try {
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier("config_mainBuiltInDisplayCutout", "string", "android");
            if (identifier > 0) {
                str = resources.getString(identifier);
            } else {
                str = null;
            }
            if (str != null) {
                if (!TextUtils.isEmpty(str)) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static boolean YB(Context context) {
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return ((Boolean) loadClass.getMethod("hasNotchInScreen", null).invoke(loadClass, null)).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return false;
        }
    }

    public static int Zd(Context context, float f) {
        EW(context, true);
        float oA2 = oA(context);
        if (oA2 <= 0.0f) {
            oA2 = 1.0f;
        }
        return (int) ((f / oA2) + 0.5f);
    }

    public static float bTk(Context context) {
        EW(context);
        return lc;
    }

    public static Pair<Integer, Integer> dZO(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.core.PS.EW();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return new Pair<>(Integer.valueOf(point.x), Integer.valueOf(point.y));
    }

    public static boolean dms(Context context) {
        String str = Build.MODEL;
        if (!str.equals("IN2010") && !str.equals("IN2020") && !str.equals("KB2000") && !str.startsWith("ONEPLUS")) {
            return false;
        }
        return true;
    }

    private static boolean lc() {
        return EW < 0.0f || NP < 0 || lc < 0.0f || Zd < 0 || oA < 0;
    }

    public static float oA(Context context) {
        EW(context, true);
        return EW;
    }

    public static int oIF(Context context) {
        EW(context);
        return NP;
    }

    public static int seu(Context context) {
        return ((Integer) dZO(context).second).intValue();
    }

    public static boolean ypP(Context context) {
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("android.util.FtFeature");
            return ((Boolean) loadClass.getMethod("isFeatureSupport", Integer.TYPE).invoke(loadClass, 32)).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return false;
        }
    }

    public static void EW(Context context) {
        EW(context, false);
    }

    public static int NP(Context context, float f) {
        EW(context);
        float bTk2 = bTk(context);
        if (bTk2 <= 0.0f) {
            bTk2 = 1.0f;
        }
        return (int) ((f / bTk2) + 0.5f);
    }

    public static int lc(Context context, float f) {
        return Float.valueOf(EW(context, f, true)).intValue();
    }

    public static void EW(Context context, boolean z) {
        Context EW2 = context == null ? com.bytedance.sdk.openadsdk.core.PS.EW() : context;
        if (EW2 == null) {
            return;
        }
        bTk = (WindowManager) EW2.getSystemService("window");
        if (lc() || z) {
            DisplayMetrics displayMetrics = EW2.getResources().getDisplayMetrics();
            EW = displayMetrics.density;
            NP = displayMetrics.densityDpi;
            lc = displayMetrics.scaledDensity;
            Zd = displayMetrics.widthPixels;
            oA = displayMetrics.heightPixels;
        }
        if (context == null || context.getResources() == null || context.getResources().getConfiguration() == null) {
            return;
        }
        if (context.getResources().getConfiguration().orientation == 1) {
            int i = Zd;
            int i2 = oA;
            if (i > i2) {
                Zd = i2;
                oA = i;
                return;
            }
            return;
        }
        int i3 = Zd;
        int i4 = oA;
        if (i3 < i4) {
            Zd = i4;
            oA = i3;
        }
    }

    public static int Zd(Context context) {
        EW(context);
        return oA;
    }

    public static void bTk(View view) {
        if (view == null) {
            return;
        }
        EW(view, 0);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.utils.jio.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationEnd(animator);
            }
        });
        ofFloat.setDuration(300L);
        ofFloat.start();
    }

    public static int lc(Context context) {
        EW(context);
        return Zd;
    }

    public static void oA(View view) {
        if (view == null) {
            return;
        }
        final WeakReference weakReference = new WeakReference(view);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.utils.jio.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                View view2 = (View) weakReference.get();
                if (view2 != null) {
                    jio.EW(view2, 8);
                    view2.setAlpha(1.0f);
                }
            }
        });
        ofFloat.setDuration(800L);
        ofFloat.start();
    }

    public static void oIF(View view) {
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(view);
        }
    }

    public static int[] NP(Context context) {
        if (context == null) {
            return null;
        }
        if (bTk == null) {
            bTk = (WindowManager) com.bytedance.sdk.openadsdk.core.PS.EW().getSystemService("window");
        }
        int[] iArr = new int[2];
        WindowManager windowManager = bTk;
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            int i = displayMetrics.widthPixels;
            int i2 = displayMetrics.heightPixels;
            try {
                Point point = new Point();
                Display.class.getMethod("getRealSize", Point.class).invoke(defaultDisplay, point);
                i = point.x;
                i2 = point.y;
            } catch (Exception unused) {
            }
            iArr[0] = i;
            iArr[1] = i2;
        }
        if (iArr[0] <= 0 || iArr[1] <= 0) {
            DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
            iArr[0] = displayMetrics2.widthPixels;
            iArr[1] = displayMetrics2.heightPixels;
        }
        return iArr;
    }

    public static boolean Zd(View view) {
        return view != null && view.getVisibility() == 0;
    }

    @Nullable
    public static int[] lc(View view) {
        if (view != null) {
            return new int[]{view.getWidth(), view.getHeight()};
        }
        return null;
    }

    public static boolean Zd(Activity activity) {
        WindowInsets rootWindowInsets;
        DisplayCutout displayCutout;
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                rootWindowInsets = activity.getWindow().getDecorView().getRootWindowInsets();
                if (rootWindowInsets != null) {
                    displayCutout = rootWindowInsets.getDisplayCutout();
                    AJB = false;
                } else {
                    displayCutout = null;
                }
                return displayCutout != null;
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.ypP.EW("UIUtils", e.getMessage());
                return false;
            }
        }
        return false;
    }

    public static boolean lc(Activity activity) {
        if (dZO == null) {
            synchronized (seu) {
                try {
                    if (dZO == null) {
                        String EW2 = com.bytedance.sdk.openadsdk.fg.EW.EW("cutout_devices", "");
                        String str = Build.MODEL;
                        boolean z = false;
                        if (!TextUtils.isEmpty(EW2) && !TextUtils.isEmpty(str)) {
                            try {
                                JSONArray jSONArray = new JSONArray(EW2);
                                for (int i = 0; i < jSONArray.length(); i++) {
                                    if (str.equals(jSONArray.getString(i))) {
                                        dZO = Boolean.TRUE;
                                        return true;
                                    }
                                }
                            } catch (Exception e) {
                                fg.lc("UIUtils", e.getMessage());
                            }
                        }
                        dZO = Boolean.valueOf((Zd(activity) || EW("ro.miui.notch", activity) == 1 || YB(activity) || Jjt(activity) || ypP(activity) || dms(activity) || Wd(activity)) ? true : true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return dZO.booleanValue();
    }

    public static float EW(Context context, float f) {
        EW(context);
        return f * bTk(context);
    }

    public static float EW(Context context, float f, boolean z) {
        EW(context);
        return (f * oA(context)) + (z ? 0.5f : 0.0f);
    }

    public static int[] NP(View view) {
        if (view != null) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            return iArr;
        }
        return null;
    }

    @Nullable
    public static int[] EW(View view) {
        if (view == null || view.getVisibility() != 0) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr;
    }

    public static void NP(Activity activity) {
        if (activity == null) {
            return;
        }
        try {
            activity.getWindow().getDecorView().setSystemUiVisibility(1792);
            activity.getWindow().clearFlags(1792);
        } catch (Exception unused) {
        }
    }

    public static void EW(View view, int i) {
        if (view == null || view.getVisibility() == i || !EW(i)) {
            return;
        }
        view.setVisibility(i);
    }

    public static boolean NP() {
        return AJB && Build.VERSION.SDK_INT >= 28;
    }

    public static void EW(TextView textView, CharSequence charSequence) {
        if (textView == null || TextUtils.isEmpty(charSequence)) {
            return;
        }
        textView.setText(charSequence);
    }

    private static Bitmap NP(com.bytedance.sdk.component.seu.Zd zd) {
        if (zd == null) {
            return null;
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(zd.getWidth(), zd.getHeight(), Bitmap.Config.RGB_565);
            zd.draw(new Canvas(createBitmap));
            return createBitmap;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lc(final com.bytedance.sdk.openadsdk.core.model.UtC utC, String str, String str2, final Bitmap bitmap, final String str3, final long j) {
        if (bitmap != null) {
            try {
                if (bitmap.getWidth() > 0 && bitmap.getHeight() > 0 && !bitmap.isRecycled()) {
                    com.bytedance.sdk.openadsdk.Zd.lc.EW(System.currentTimeMillis(), utC, str, str2, new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.utils.jio.4
                        @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
                        public JSONObject EW() {
                            try {
                                int EW2 = jio.EW(bitmap);
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("url", str3);
                                long j2 = j;
                                if (j2 != -1) {
                                    jSONObject.put("page_id", j2);
                                }
                                jSONObject.put("render_type", "h5");
                                int i = 0;
                                jSONObject.put("render_type_2", 0);
                                if (EW2 == 100) {
                                    i = 1;
                                }
                                jSONObject.put("is_blank", i);
                                jSONObject.put("is_playable", com.bytedance.sdk.openadsdk.core.model.rHn.NP(utC) ? 1 : 0);
                                jSONObject.put("usecache", com.bytedance.sdk.openadsdk.core.Wd.lc.EW.EW().EW(utC) ? 1 : 0);
                                JSONObject jSONObject2 = new JSONObject();
                                try {
                                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                                    return jSONObject2;
                                } catch (JSONException unused) {
                                    return jSONObject2;
                                }
                            } catch (JSONException unused2) {
                                return null;
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.ypP.EW("UIUtils", "(Developers can ignore this detection exception)checkWebViewIsTransparent->throwable ex>>>".concat(String.valueOf(th)));
            }
        }
    }

    public static void EW(View view, int i, int i2, int i3, int i4) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        EW(view, (ViewGroup.MarginLayoutParams) layoutParams, i, i2, i3, i4);
    }

    private static void EW(View view, ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2, int i3, int i4) {
        if (view == null || marginLayoutParams == null) {
            return;
        }
        if (marginLayoutParams.leftMargin == i && marginLayoutParams.topMargin == i2 && marginLayoutParams.rightMargin == i3 && marginLayoutParams.bottomMargin == i4) {
            return;
        }
        if (i != -3) {
            marginLayoutParams.leftMargin = i;
        }
        if (i2 != -3) {
            marginLayoutParams.topMargin = i2;
        }
        if (i3 != -3) {
            marginLayoutParams.rightMargin = i3;
        }
        if (i4 != -3) {
            marginLayoutParams.bottomMargin = i4;
        }
        view.setLayoutParams(marginLayoutParams);
    }

    private static ArrayList<Integer> NP(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i = width * height;
            int[] iArr = new int[i];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            ArrayList<Integer> arrayList = new ArrayList<>();
            for (int i2 = 0; i2 < i; i2++) {
                int i3 = iArr[i2];
                arrayList.add(Integer.valueOf(Color.rgb((16711680 & i3) >> 16, (65280 & i3) >> 8, i3 & 255)));
            }
            return arrayList;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Bitmap EW(WebView webView) {
        Bitmap bitmap = null;
        try {
            Picture capturePicture = webView.capturePicture();
            bitmap = Bitmap.createBitmap(capturePicture.getWidth(), capturePicture.getHeight(), Bitmap.Config.ARGB_8888);
            capturePicture.draw(new Canvas(bitmap));
            return bitmap;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("UIUtils", th.getMessage());
            return bitmap;
        }
    }

    public static void NP(View view, final float f) {
        if (view != null && f > 0.0f) {
            view.setOutlineProvider(new ViewOutlineProvider() { // from class: com.bytedance.sdk.openadsdk.utils.jio.5
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view2, Outline outline) {
                    if (outline == null) {
                        return;
                    }
                    outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), f);
                }
            });
            view.setClipToOutline(true);
        }
    }

    public static float EW() {
        float f = oIF;
        if (f > 0.0f) {
            return f;
        }
        Resources resources = com.bytedance.sdk.openadsdk.core.PS.EW().getResources();
        int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            float dimensionPixelSize = resources.getDimensionPixelSize(identifier);
            oIF = dimensionPixelSize;
            return dimensionPixelSize;
        }
        return 0.0f;
    }

    public static void EW(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        try {
            activity.getWindow().getDecorView().setSystemUiVisibility(3846);
            activity.getWindow().addFlags(1792);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.ypP.EW("UIUtils", e.getMessage());
        }
    }

    public static int EW(String str, Activity activity) {
        if (rkJ.oA()) {
            try {
                Class<?> loadClass = activity.getClassLoader().loadClass("android.os.SystemProperties");
                return ((Integer) loadClass.getMethod("getInt", String.class, Integer.TYPE).invoke(loadClass, new String(str), 0)).intValue();
            } catch (ClassNotFoundException e) {
                com.bytedance.sdk.component.utils.ypP.EW("UIUtils", e.getMessage());
                return 0;
            } catch (IllegalAccessException e2) {
                com.bytedance.sdk.component.utils.ypP.EW("UIUtils", e2.getMessage());
                return 0;
            } catch (IllegalArgumentException e3) {
                com.bytedance.sdk.component.utils.ypP.EW("UIUtils", e3.getMessage());
                return 0;
            } catch (NoSuchMethodException e4) {
                com.bytedance.sdk.component.utils.ypP.EW("UIUtils", e4.getMessage());
                return 0;
            } catch (InvocationTargetException e5) {
                com.bytedance.sdk.component.utils.ypP.EW("UIUtils", e5.getMessage());
                return 0;
            }
        }
        return 0;
    }

    public static void EW(View view, View.OnClickListener onClickListener, String str) {
        if (view == null) {
            com.bytedance.sdk.component.utils.ypP.EW("OnclickListener ", str + " is null , can not set OnClickListener !!!");
            return;
        }
        view.setOnClickListener(onClickListener);
    }

    public static void EW(View view, View.OnTouchListener onTouchListener, String str) {
        if (view == null) {
            com.bytedance.sdk.component.utils.ypP.EW("OnTouchListener ", str + " is null , can not set OnTouchListener !!!");
            return;
        }
        view.setOnTouchListener(onTouchListener);
    }

    public static void EW(View view, float f) {
        if (view == null) {
            return;
        }
        view.setAlpha(f);
    }

    public static void EW(TextView textView, com.bytedance.sdk.openadsdk.core.widget.Mw mw, com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        EW(textView, mw, utC, 14);
    }

    public static void EW(TextView textView, com.bytedance.sdk.openadsdk.core.widget.Mw mw, com.bytedance.sdk.openadsdk.core.model.UtC utC, int i) {
        EW(textView, mw, (utC == null || utC.XN() == null) ? -1.0d : utC.XN().Zd(), i);
    }

    public static void EW(TextView textView, com.bytedance.sdk.openadsdk.core.widget.Mw mw, double d, int i) {
        if (d == -1.0d) {
            if (textView != null) {
                textView.setVisibility(8);
            }
            mw.setVisibility(8);
            return;
        }
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%.1f", Double.valueOf(d)));
        }
        EW(mw, d, i);
    }

    public static void EW(com.bytedance.sdk.openadsdk.core.widget.Mw mw, double d, int i) {
        if (d < 0.0d) {
            mw.setVisibility(8);
            return;
        }
        mw.setVisibility(0);
        mw.EW(d, i);
    }

    public static Bitmap EW(com.bytedance.sdk.component.seu.Zd zd) {
        if (Build.VERSION.SDK_INT < 24) {
            return null;
        }
        WebView webView = zd.getWebView();
        int layerType = webView.getLayerType();
        webView.setLayerType(1, null);
        Bitmap NP2 = NP(zd);
        if (NP2 == null) {
            NP2 = EW(webView);
        }
        webView.setLayerType(layerType, null);
        if (NP2 == null) {
            return null;
        }
        return com.bytedance.sdk.component.utils.Zd.EW(NP2, NP2.getWidth() / 6, NP2.getHeight() / 6);
    }

    public static void EW(final com.bytedance.sdk.openadsdk.core.model.UtC utC, final String str, final String str2, final Bitmap bitmap, final String str3, final long j) {
        MP.NP(new com.bytedance.sdk.component.dZO.dZO("startCheckPlayableStatusPercentage") { // from class: com.bytedance.sdk.openadsdk.utils.jio.3
            @Override // java.lang.Runnable
            public void run() {
                jio.lc(utC, str, str2, bitmap, str3, j);
            }
        }, 10);
    }

    public static int EW(Bitmap bitmap) {
        try {
            ArrayList<Integer> NP2 = NP(bitmap);
            if (NP2 == null) {
                return -1;
            }
            HashMap hashMap = new HashMap();
            Iterator<Integer> it2 = NP2.iterator();
            while (it2.hasNext()) {
                Integer next = it2.next();
                if (hashMap.containsKey(next)) {
                    Integer valueOf = Integer.valueOf(((Integer) hashMap.get(next)).intValue() + 1);
                    hashMap.remove(next);
                    hashMap.put(next, valueOf);
                } else {
                    hashMap.put(next, 1);
                }
            }
            int i = 0;
            int i2 = 0;
            for (Map.Entry entry : hashMap.entrySet()) {
                int intValue = ((Integer) entry.getValue()).intValue();
                if (i2 < intValue) {
                    i = ((Integer) entry.getKey()).intValue();
                    i2 = intValue;
                }
            }
            if (i == 0) {
                return -1;
            }
            return (int) ((i2 / ((bitmap.getWidth() * bitmap.getHeight()) * 1.0f)) * 100.0f);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static void EW(boolean z) {
        dZO = Boolean.valueOf(z);
    }
}
