package o;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes2.dex */
public class iv6 {
    public static Map a;
    public static int b;
    public static int c;
    public static int d;
    public static int e;

    /* loaded from: classes2.dex */
    public static class c {
        public float a;
        public int b;
        public float c;

        public c(float f, int i, float f2) {
            this.a = f;
            this.b = i;
            this.c = f2;
        }

        public String toString() {
            return "AdaptInfo{density=" + this.a + ", densityDpi=" + this.b + ", scaledDensity=" + this.c + '}';
        }
    }

    public static /* synthetic */ c a() {
        return j();
    }

    public static void f(Activity activity, boolean z, int i) {
        int i2;
        if (i <= 0) {
            if (z) {
                i = d;
            } else {
                i = e;
            }
        }
        String i3 = i(z, i);
        c cVar = (c) a.get(i3);
        if (cVar == null) {
            c j = j();
            if (z) {
                i2 = b;
            } else {
                i2 = c;
            }
            float f = (i2 * 1.0f) / i;
            cVar = new c(f, (int) (160.0f * f), (j.c * f) / j.a);
            a.put(i3, cVar);
        }
        m(activity, cVar);
    }

    public static void g(Activity activity) {
        if (j() != null) {
            m(activity, j());
        }
    }

    public static void h(Activity activity, c cVar) {
        ArrayList<Resources> arrayList = new ArrayList(2);
        arrayList.add(activity.getApplication().getResources());
        arrayList.add(activity.getResources());
        for (Resources resources : arrayList) {
            if ("MiuiResources".equals(resources.getClass().getSimpleName()) || "XResources".equals(resources.getClass().getSimpleName())) {
                try {
                    Field declaredField = Resources.class.getDeclaredField("mTmpMetrics");
                    declaredField.setAccessible(true);
                    DisplayMetrics displayMetrics = (DisplayMetrics) declaredField.get(resources);
                    displayMetrics.scaledDensity = cVar.c;
                    displayMetrics.densityDpi = cVar.b;
                    displayMetrics.density = cVar.a;
                } catch (Exception unused) {
                }
            }
        }
    }

    public static String i(boolean z, int i) {
        return z + "&" + i;
    }

    public static c j() {
        Map map = a;
        if (map != null) {
            return (c) map.get("system_config");
        }
        return null;
    }

    public static void k(Application application) {
        d = 360;
        e = 688;
        l(application);
    }

    public static void l(Application application) {
        a = new HashMap();
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        c = displayMetrics.heightPixels;
        b = displayMetrics.widthPixels;
        application.registerComponentCallbacks(new a());
        a.put("system_config", new c(displayMetrics.density, displayMetrics.densityDpi, displayMetrics.scaledDensity));
        application.registerActivityLifecycleCallbacks(new b());
    }

    public static void m(Activity activity, c cVar) {
        if (cVar == null) {
            return;
        }
        DisplayMetrics displayMetrics = activity.getApplication().getResources().getDisplayMetrics();
        displayMetrics.density = cVar.a;
        displayMetrics.densityDpi = cVar.b;
        displayMetrics.scaledDensity = cVar.c;
        DisplayMetrics displayMetrics2 = activity.getResources().getDisplayMetrics();
        displayMetrics2.scaledDensity = cVar.c;
        displayMetrics2.densityDpi = cVar.b;
        displayMetrics2.density = cVar.a;
        h(activity, cVar);
    }

    /* loaded from: classes2.dex */
    public class a implements ComponentCallbacks {
        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
            DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
            if (configuration != null && configuration.fontScale > 0.0f && iv6.a() != null) {
                iv6.a().c = displayMetrics.scaledDensity;
            }
            int unused = iv6.c = displayMetrics.heightPixels;
            int unused2 = iv6.b = displayMetrics.widthPixels;
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }
    }

    /* loaded from: classes2.dex */
    public class b implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (activity instanceof l83) {
                l83 l83Var = (l83) activity;
                if (!l83Var.s()) {
                    iv6.f(activity, l83Var.H(), l83Var.x());
                } else {
                    iv6.g(activity);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (activity instanceof l83) {
                iv6.g(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    }
}
