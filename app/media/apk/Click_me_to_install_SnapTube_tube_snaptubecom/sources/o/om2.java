package o;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.snaptube.extractor.pluginlib.common.HttpException;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.extractor.pluginlib.utils.PluginContextUtil;
import com.snaptube.extractor.pluginlib.youtube.Parser;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import o.sb2;
/* loaded from: classes3.dex */
public class om2 {
    public static final long a = TimeUnit.MINUTES.toMillis(5);
    public static final Handler b = new Handler(Looper.getMainLooper());
    public static final HashMap c = new HashMap();
    public static String d = null;
    public static boolean e = false;
    public static long f = 0;
    public static Runnable g = new c();
    public static final String[] h = {"com.android.browser", "com.android.chrome"};

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public a(Context context, String str, String str2) {
            this.a = context;
            this.b = str;
            this.c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                om2.A(this.a, this.b, this.c);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ sb2.a b;
        public final /* synthetic */ String c;

        public b(Context context, sb2.a aVar, String str) {
            this.a = context;
            this.b = aVar;
            this.c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            om2.x(this.a);
            if (this.b.g()) {
                om2.y();
            } else {
                om2.w(this.a, om2.m(this.c));
            }
            long unused = om2.f = System.currentTimeMillis();
            String unused2 = om2.d = this.c;
            om2.B();
            boolean unused3 = om2.e = false;
        }
    }

    /* loaded from: classes3.dex */
    public class c implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            Context appContext;
            if (System.currentTimeMillis() - om2.f > om2.a || (appContext = PluginContextUtil.getAppContext()) == null) {
                return;
            }
            Map c = p73.c(p73.a(om2.d, appContext));
            String str = (String) c.get("LOGIN_INFO");
            String str2 = (String) c.get(Parser.RECAPTCHA_KEY);
            if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                om2.B();
            }
            if (!TextUtils.isEmpty(str)) {
                om2.x(appContext);
                om2.w(appContext, om2.d);
            }
        }
    }

    public static void A(Context context, String str, String str2) {
        sb2.a s = sb2.s(context, str);
        if (!s.f()) {
            Log.d("FixRobotCheckUtil", "showRobotCheckingInternal disabled");
        } else if (!s.g() && q()) {
            Log.d("FixRobotCheckUtil", "showRobotCheckingInternal cancel: is checking!");
        } else {
            HashMap hashMap = c;
            Long l = (Long) hashMap.get(str);
            if (l != null && l.longValue() + s.e() > System.currentTimeMillis()) {
                Log.d("FixRobotCheckUtil", "showRobotCheckingInternal failed: the checking time is too close");
            } else if (e) {
            } else {
                e = true;
                b.post(new b(context, s, str2));
                hashMap.put(str, Long.valueOf(System.currentTimeMillis()));
            }
        }
    }

    public static void B() {
        Handler handler = b;
        handler.removeCallbacks(g);
        handler.postDelayed(g, 1000L);
    }

    public static String m(String str) {
        Uri parse = Uri.parse("https://static.snaptube.in/lottie/index.html");
        return new Uri.Builder().scheme(parse.getScheme()).authority(parse.getAuthority()).path(parse.getPath()).appendQueryParameter("url", str).appendQueryParameter("lan", Locale.getDefault().getLanguage()).toString();
    }

    public static boolean n(PageContext pageContext, boolean z) {
        if (z) {
            if (!TextUtils.equals(pageContext.i("EXTRACT_POS"), "play") && !v() && !u()) {
                return false;
            }
            return true;
        }
        String h2 = pageContext.h();
        if (h2 != null && h2.startsWith("EXTRACT_FROM_RETRY:")) {
            return false;
        }
        String i = pageContext.i("EXTRACT_POS");
        if (!TextUtils.equals(h2, "EXTRACT_FROM_QUERY") || !TextUtils.equals(i, NativeAdPresenter.DOWNLOAD)) {
            return true;
        }
        Context appContext = PluginContextUtil.getAppContext();
        if (!ua2.e(appContext)) {
            return true;
        }
        if (ua2.c(appContext)) {
            ua2.a(appContext);
            return true;
        } else if (!TextUtils.equals(ua2.b(appContext), pageContext.j())) {
            return false;
        } else {
            ua2.d(appContext);
            return true;
        }
    }

    public static WebView o(ViewGroup viewGroup) {
        WebView o2;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof WebView) {
                return (WebView) childAt;
            }
            if ((childAt instanceof ViewGroup) && (o2 = o((ViewGroup) childAt)) != null) {
                return o2;
            }
        }
        return null;
    }

    public static Activity p() {
        Method[] declaredMethods;
        if (PluginContextUtil.getAppContext() == null) {
            return null;
        }
        try {
            Class<?> loadClass = PluginContextUtil.getAppContext().getClassLoader().loadClass("com.snaptube.premium.app.PhoenixApplication");
            if (loadClass != null) {
                for (Method method : loadClass.getDeclaredMethods()) {
                    Class<?> returnType = method.getReturnType();
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    if (returnType != Activity.class || (parameterTypes != null && parameterTypes.length != 0)) {
                    }
                    method.setAccessible(true);
                    return (Activity) method.invoke(null, null);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return null;
    }

    public static boolean q() {
        Activity p;
        WebView o2;
        try {
            p = p();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (p == null) {
            return false;
        }
        String name = p.getClass().getName();
        if (TextUtils.equals(name, "com.snaptube.premium.activity.YouTubeLoginActivity")) {
            return true;
        }
        if (!TextUtils.equals(name, "com.snaptube.premium.activity.YoutubeVideoWebViewActivity") && !TextUtils.equals(name, "com.snaptube.premium.activity.VideoWebViewActivity")) {
            return false;
        }
        View decorView = p.getWindow().getDecorView();
        if ((decorView instanceof ViewGroup) && (o2 = o((ViewGroup) decorView)) != null) {
            String url = o2.getUrl();
            String i = hb9.i(url, "rc_rgm_st");
            if (!TextUtils.isEmpty(url)) {
                if (!url.startsWith("https://static.snaptube.in/lottie/index.html")) {
                    if (!TextUtils.isEmpty(i)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static boolean r(String str) {
        Activity p = p();
        if (p != null && TextUtils.equals(p.getClass().getName(), str)) {
            return true;
        }
        return false;
    }

    public static boolean s(Activity activity) {
        if (!TextUtils.equals(activity.getClass().getName(), "com.snaptube.premium.activity.YoutubeVideoWebViewActivity") && !TextUtils.equals(activity.getClass().getName(), "com.snaptube.premium.activity.VideoWebViewActivity") && !TextUtils.equals(activity.getClass().getName(), "com.snaptube.premium.activity.VideoPlaybackActivity")) {
            return false;
        }
        return true;
    }

    public static boolean t(Throwable th) {
        while (th != null) {
            if ((th instanceof HttpException) && ((HttpException) th).getStatusCode() == 429) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    public static boolean u() {
        return r("com.snaptube.premium.activity.FeedVideoPlaybackActivity");
    }

    public static boolean v() {
        return r("com.snaptube.premium.activity.VideoPlaybackActivity");
    }

    public static void w(Context context, String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            intent.addFlags(268435456);
            intent.setPackage(context.getPackageName());
            context.startActivity(intent);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void x(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("pref.switches", 0);
        if (sharedPreferences.getBoolean("key.night_mode_hint_enable", true)) {
            sharedPreferences.edit().putBoolean("key.night_mode_hint_enable", false).commit();
        }
    }

    public static void y() {
        Activity p = p();
        if (p != null && s(p)) {
            try {
                p.getClass().getMethod("showYtbLoginDialog", null).invoke(p, null);
            } catch (Exception e2) {
                Log.e("FixRobotCheckUtil", "showLoginDialog error", e2);
            }
        }
    }

    public static void z(Context context, String str, String str2) {
        if (context == null) {
            Log.d("FixRobotCheckUtil", "showRobotChecking error: context is null");
        } else if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            b.post(new a(context, str, str2));
        } else {
            Log.d("FixRobotCheckUtil", "showRobotChecking error: key or url is null");
        }
    }
}
