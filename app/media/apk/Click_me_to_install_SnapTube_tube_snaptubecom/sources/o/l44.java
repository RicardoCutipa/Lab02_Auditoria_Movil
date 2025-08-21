package o;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.video.videoextractor.net.HttpHeader;
import io.intercom.android.sdk.views.holder.AttributeType;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class l44 {

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public final /* synthetic */ Class a;
        public final /* synthetic */ Object b;
        public final /* synthetic */ Context c;
        public final /* synthetic */ long d;

        public a(Class cls, Object obj, Context context, long j) {
            this.a = cls;
            this.b = obj;
            this.c = context;
            this.d = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (l44.m(this.a, this.b)) {
                l44.f(this.a, this.b);
            } else {
                l44.g(this.c, this.a, this.b, this.d + 500);
            }
        }
    }

    public static void f(Class cls, Object obj) {
        Method[] declaredMethods;
        for (Method method : cls.getDeclaredMethods()) {
            if (l(method)) {
                try {
                    if (!method.isAccessible()) {
                        method.setAccessible(true);
                    }
                    method.invoke(obj, Boolean.TRUE);
                    return;
                } catch (Throwable th) {
                    th.printStackTrace();
                    return;
                }
            }
        }
    }

    public static void g(Context context, Class cls, Object obj, long j) {
        if (j > AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS) {
            return;
        }
        new Handler(context.getMainLooper()).postDelayed(new a(cls, obj, context, j), 500L);
    }

    public static void h(final Context context) {
        final String y = sb2.y(context);
        if (TextUtils.isEmpty(y)) {
            Log.w("LiveChatHook", "udid is empty");
            return;
        }
        final int a2 = jj8.a(context);
        if (a2 < 6200000) {
            return;
        }
        o18.h(new Runnable() { // from class: o.k44
            @Override // java.lang.Runnable
            public final void run() {
                l44.n(y, a2, context);
            }
        });
    }

    public static Class i(ClassLoader classLoader) {
        try {
            return classLoader.loadClass("com.wandoujia.livechat.LiveChatManager");
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static Object j(Class cls) {
        Field[] declaredFields;
        for (Field field : cls.getDeclaredFields()) {
            if (field.getType() == cls) {
                try {
                    field.setAccessible(true);
                    return field.get(cls);
                } catch (Throwable th) {
                    th.printStackTrace();
                    return null;
                }
            }
        }
        return null;
    }

    public static void k(final Context context) {
        if (!sb2.D(context)) {
            return;
        }
        if (sb2.C(context)) {
            if (sb2.B(context)) {
                p(context);
            }
        } else if (!TextUtils.isEmpty(sb2.y(context))) {
            h(context);
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: o.j44
                @Override // java.lang.Runnable
                public final void run() {
                    l44.h(context);
                }
            }, 50L);
        }
    }

    public static boolean l(Method method) {
        try {
            if ((method.getModifiers() & 16) == 0 || method.getParameterTypes().length != 1) {
                return false;
            }
            if (!method.getParameterTypes()[0].getName().equals(AttributeType.BOOLEAN)) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public static boolean m(Class cls, Object obj) {
        Field[] declaredFields;
        for (Field field : cls.getDeclaredFields()) {
            if (field.getType().getName().equals("android.app.Application")) {
                try {
                    field.setAccessible(true);
                    if (field.get(obj) != null) {
                        return true;
                    }
                    return false;
                } catch (Throwable th) {
                    th.printStackTrace();
                    return false;
                }
            }
        }
        return false;
    }

    public static /* synthetic */ void n(String str, int i, Context context) {
        try {
            Uri.Builder buildUpon = Uri.parse("https://api.thejeu.com/v1/return/visit").buildUpon();
            buildUpon.appendQueryParameter("u", str);
            buildUpon.appendQueryParameter("vc", String.valueOf(i));
            Uri build = buildUpon.build();
            HashMap hashMap = new HashMap();
            hashMap.put(HttpHeader.KEY_ACCEPT_LANGUAGE, Locale.getDefault().toString());
            j73 e = p73.e(build.toString(), hashMap, null);
            if (e != null && e.h() == 200) {
                String j = e.j();
                if (!TextUtils.isEmpty(j)) {
                    JSONObject jSONObject = new JSONObject(j);
                    int optInt = jSONObject.optInt("code", -1);
                    boolean optBoolean = jSONObject.optBoolean(DbParams.KEY_CHANNEL_RESULT, false);
                    if (optInt == 200) {
                        sb2.F(context, optBoolean);
                        if (optBoolean) {
                            p(context);
                        }
                    }
                    int b = c73.b(e.e());
                    if (b <= 0) {
                        b = 86400;
                    }
                    sb2.G(context, System.currentTimeMillis() + (b * 1000));
                }
            }
        } catch (Exception e2) {
            Log.w("LiveChatHook", "check survey user fail", e2);
        }
    }

    public static void p(Context context) {
        Object j;
        context.getSharedPreferences("com.snaptube.premium", 0).edit().putLong("last_live_chat_time", System.currentTimeMillis()).apply();
        Class i = i(context.getClassLoader());
        if (i == null || (j = j(i)) == null) {
            return;
        }
        g(context, i, j, 0L);
    }
}
