package o;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import com.snaptube.extractor.pluginlib.common.QuickDownloadConfigProvider;
import com.snaptube.premium.R;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Iterator;
import java.util.Set;
import java.util.Stack;
import kotlin.Result;
/* loaded from: classes3.dex */
public final class mo7 {
    public static Method b;
    public static Method c;
    public static boolean d;
    public static final mo7 a = new mo7();
    public static final Set e = h57.g(new a(74170801, "o.c5", R.id.status_bar_latest_event_content), new a(74060910, "o.b5", R.id.tv_negative), new a(74160610, "o.c5", R.id.tv_more), new a(74050210, "o.b5", R.id.stretch), new a(74030510, "o.d6", R.id.stretch), new a(74030210, "o.k6", R.id.tv_negative), new a(74150110, "o.c5", R.id.status_bar_latest_event_content), new a(74061410, "o.b5", R.id.tv_negative), new a(74030810, "o.d6", R.id.stretch), new a(74030410, "o.d6", R.id.stretch), new a(74030710, "o.b5", R.id.stretch), new a(74030310, "o.d6", R.id.stretch), new a(74060610, "o.b5", R.id.tv_negative), new a(74170201, "o.c5", R.id.status_bar_latest_event_content), new a(74170101, "o.c5", R.id.status_bar_latest_event_content), new a(74161210, "o.c5", R.id.tv_more), new a(74061610, "o.b5", R.id.tv_negative), new a(74061710, "o.b5", R.id.tv_negative), new a(74160510, "o.c5", R.id.tv_more), new a(74102201, "o.b5", R.id.status_bar_latest_event_content), new a(74102301, "o.c5", R.id.stretch), new a(74061910, "o.b5", R.id.tv_negative), new a(74072101, "o.b5", R.id.stretch), new a(74102401, "o.c5", R.id.status_bar_latest_event_content), new a(74103001, "o.k6", R.id.start), new a(74102901, "o.c5", R.id.status_bar_latest_event_content), new a(74070301, "o.b5", R.id.stretch), new a(74060710, "o.b5", R.id.tv_negative), new a(74070401, "o.b5", R.id.stretch), new a(74103101, "o.c5", R.id.status_bar_latest_event_content), new a(74073601, "o.b5", R.id.stretch), new a(74170601, "o.c5", R.id.status_bar_latest_event_content), new a(74001501, "o.b5", R.id.stop_service), new a(74001601, "o.b5", R.id.stretch), new a(74001401, "o.x4", R.id.stroke), new a(74062010, "o.b5", R.id.tv_negative), new a(74062110, "o.o6", R.id.tv_me_about_setting_terms), new a(74071201, "o.b5", R.id.stretch), new a(74071401, "o.o6", R.id.startVertical), new a(74071301, "o.p6", R.id.startVertical), new a(74161010, "o.j6", R.id.tv_me_about_community_policy), new a(74160910, "o.o6", R.id.tv_lyric), new a(74073101, "o.b5", R.id.stretch), new a(74073001, "o.b5", R.id.stretch), new a(74003101, "o.b5", R.id.stretch), new a(74074201, "o.b5", R.id.stretch), new a(74170401, "o.c5", R.id.status_bar_latest_event_content), new a(74074101, "o.b5", R.id.stretch), new a(74201401, "o.w6", R.id.square), new a(74260210, "o.v6", R.id.tv_lock_faq), new a(74200301, "o.c5", R.id.status_bar_latest_event_content), new a(74202101, "o.c5", R.id.status_bar_latest_event_content), new a(74202001, "o.b5", R.id.start), new a(74202201, "o.p6", R.id.srl_classics_title), new a(74201901, "o.w6", R.id.square), new a(74202301, "o.c5", R.id.status_bar_latest_event_content), new a(74202401, "o.c5", R.id.status_bar_latest_event_content));

    /* loaded from: classes3.dex */
    public static final class a {
        public final int a;
        public final String b;
        public final int c;

        public a(int i, String str, int i2) {
            cr3.f(str, "activityStackUtilsClassName");
            this.a = i;
            this.b = str;
            this.c = i2;
        }

        public final String a() {
            return this.b;
        }

        public final int b() {
            return this.c;
        }

        public final int c() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.a == aVar.a && cr3.a(this.b, aVar.b) && this.c == aVar.c) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (((this.a * 31) + this.b.hashCode()) * 31) + this.c;
        }

        public String toString() {
            int i = this.a;
            String str = this.b;
            int i2 = this.c;
            return "ReflectInfo(versionCode=" + i + ", activityStackUtilsClassName=" + str + ", statusBarViewId=" + i2 + ")";
        }
    }

    /* loaded from: classes3.dex */
    public static final class b {
        public String a = "";

        public final void a(String str) {
            if (str == null) {
                return;
            }
            String str2 = this.a;
            if (str2 != null && str2.length() != 0) {
                str = "|" + str;
            }
            this.a = str;
        }

        public final String b() {
            return this.a;
        }
    }

    public static final void f() {
        Object m508constructorimpl;
        a j;
        final b bVar = new b();
        final mo7 mo7Var = a;
        try {
            Result.a aVar = Result.Companion;
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(kotlin.c.a(th));
        }
        if (!mo7Var.n() || !mo7Var.m() || (j = j(ol8.a())) == null) {
            return;
        }
        Activity c2 = mo7Var.c(j, bVar);
        if (c2 == null) {
            String b2 = bVar.b();
            mo7Var.o(false, 0, "ExploreActivity not found: " + b2);
            return;
        }
        final View findViewById = c2.findViewById(j.b());
        if (findViewById == null) {
            String b3 = bVar.b();
            mo7Var.o(false, 0, "statusBarView not found: " + b3);
            return;
        }
        cr3.e(findViewById, "exploreActivity.findView…\")\n        return\n      }");
        if (!TextUtils.equals(findViewById.getClass().getName(), "android.view.View")) {
            String b4 = bVar.b();
            mo7Var.o(false, 0, "statusBarView not View: " + b4);
            return;
        }
        final View decorView = c2.getWindow().getDecorView();
        cr3.e(decorView, "exploreActivity.window.decorView");
        if (decorView.getHeight() <= 0) {
            return;
        }
        m508constructorimpl = Result.m508constructorimpl(Boolean.valueOf(findViewById.post(new Runnable() { // from class: o.ko7
            @Override // java.lang.Runnable
            public final void run() {
                mo7.g(mo7.this, findViewById, decorView, bVar);
            }
        })));
        Throwable m511exceptionOrNullimpl = Result.m511exceptionOrNullimpl(m508constructorimpl);
        if (m511exceptionOrNullimpl != null) {
            bVar.a(m511exceptionOrNullimpl.getMessage());
            a.o(false, 0, m511exceptionOrNullimpl.getMessage());
        }
    }

    public static final void g(mo7 mo7Var, View view, View view2, b bVar) {
        Object m508constructorimpl;
        int i;
        String str;
        cr3.f(mo7Var, "$this_runCatching");
        cr3.f(view, "$statusBarView");
        cr3.f(view2, "$decorView");
        cr3.f(bVar, "$trackModel");
        try {
            Result.a aVar = Result.Companion;
            int height = view.getHeight();
            if (view.isAttachedToWindow() && height > view2.getHeight() / 2) {
                int k = mo7Var.k();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (k > 0) {
                    i = k;
                } else {
                    i = mo7Var.i(25.0f);
                }
                layoutParams.height = i;
                view.setLayoutParams(layoutParams);
                view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: o.lo7
                    @Override // android.view.View.OnApplyWindowInsetsListener
                    public final WindowInsets onApplyWindowInsets(View view3, WindowInsets windowInsets) {
                        WindowInsets h;
                        h = mo7.h(view3, windowInsets);
                        return h;
                    }
                });
                if (k > 0) {
                    str = "system bar height: " + k;
                } else {
                    str = "default height apply";
                }
                mo7Var.o(true, height, str);
            }
            m508constructorimpl = Result.m508constructorimpl(dd8.a);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(kotlin.c.a(th));
        }
        Throwable m511exceptionOrNullimpl = Result.m511exceptionOrNullimpl(m508constructorimpl);
        if (m511exceptionOrNullimpl != null) {
            bVar.a(m511exceptionOrNullimpl.getMessage());
            mo7Var.o(false, 0, "height update fail: " + bVar.b());
        }
    }

    public static final WindowInsets h(View view, WindowInsets windowInsets) {
        cr3.f(view, "<anonymous parameter 0>");
        cr3.f(windowInsets, "insets");
        return windowInsets;
    }

    public static final a j(int i) {
        Object obj;
        Iterator it2 = e.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (((a) obj).c() == i) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return (a) obj;
    }

    public final Activity c(a aVar, b bVar) {
        Activity d2 = d(aVar, bVar);
        if (d2 == null) {
            return e(bVar);
        }
        return d2;
    }

    public final Activity d(a aVar, b bVar) {
        Object obj;
        if (d) {
            bVar.a("ActivityStackUtils failed past");
            return null;
        }
        try {
            if (b == null) {
                Method[] declaredMethods = a51.a().getClassLoader().loadClass(aVar.a()).getDeclaredMethods();
                cr3.e(declaredMethods, "clazz.declaredMethods");
                for (Method method : declaredMethods) {
                    if (Modifier.isStatic(method.getModifiers()) && (Build.VERSION.SDK_INT < 26 || jo7.a(method) <= 0)) {
                        if (cr3.a(method.getReturnType(), Activity.class)) {
                            b = method;
                        } else if (cr3.a(method.getReturnType(), Stack.class)) {
                            c = method;
                        }
                    }
                }
            }
            Method method2 = b;
            if (method2 != null) {
                cr3.c(method2);
                Activity activity = (Activity) method2.invoke(null, null);
                if (l(activity)) {
                    return activity;
                }
            }
            Method method3 = c;
            if (method3 != null) {
                cr3.c(method3);
                Stack stack = (Stack) method3.invoke(null, null);
                if (stack != null) {
                    Iterator it2 = stack.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            obj = it2.next();
                            if (a.l((Activity) obj)) {
                                break;
                            }
                        } else {
                            obj = null;
                            break;
                        }
                    }
                    return (Activity) obj;
                }
            }
        } catch (Throwable th) {
            bVar.a("ActivityStackUtils catch: " + th.getMessage());
        }
        d = true;
        return null;
    }

    public final Activity e(b bVar) {
        Activity activity;
        try {
            Class<?> loadClass = a51.a().getClassLoader().loadClass("com.sensorsdata.analytics.android.sdk.AppStateManager");
            activity = (Activity) loadClass.getMethod("getForegroundActivity", null).invoke(loadClass.getMethod(QuickDownloadConfigProvider.METHOD_GET_INSTANCE, null).invoke(null, null), null);
        } catch (Throwable th) {
            String message = th.getMessage();
            bVar.a("AppStateManager catch:" + message);
        }
        if (!l(activity)) {
            return null;
        }
        return activity;
    }

    public final int i(float f) {
        return (int) TypedValue.applyDimension(1, f, a51.a().getResources().getDisplayMetrics());
    }

    public final int k() {
        Context a2 = a51.a();
        int identifier = a2.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return a2.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public final boolean l(Activity activity) {
        if (activity != null && TextUtils.equals(activity.getClass().getName(), "com.snaptube.premium.activity.ExploreActivity")) {
            return true;
        }
        return false;
    }

    public final boolean m() {
        if (mo7.class.getClassLoader() != a51.a().getClassLoader()) {
            return true;
        }
        return false;
    }

    public final boolean n() {
        int a2 = ol8.a();
        if (74000001 > a2 || a2 >= 74300000) {
            return false;
        }
        return true;
    }

    public final void o(boolean z, int i, String str) {
        try {
            Result.a aVar = Result.Companion;
            new h78().f("Search").e("hotfix_status_bar_view").g("error", str).g("success", Boolean.valueOf(z)).g("arg2", Integer.valueOf(i)).d();
            Result.m508constructorimpl(dd8.a);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            Result.m508constructorimpl(kotlin.c.a(th));
        }
    }
}
