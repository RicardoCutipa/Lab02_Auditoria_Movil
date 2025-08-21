package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.AnyThread;
import androidx.annotation.CallSuper;
import androidx.annotation.DoNotInline;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.app.b;
import androidx.appcompat.view.a;
import androidx.appcompat.widget.Toolbar;
import androidx.core.os.BuildCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import o.a4;
import o.hl8;
import o.pt;
import o.sm;
/* loaded from: classes.dex */
public abstract class AppCompatDelegate {
    static b.a a = new b.a(new b.ExecutorC0001b());
    private static int b = -100;
    private static androidx.core.os.a c = null;
    private static androidx.core.os.a d = null;
    private static Boolean e = null;
    private static boolean f = false;
    private static final pt g = new pt();
    private static final Object h = new Object();
    private static final Object i = new Object();

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface NightMode {
    }

    @RequiresApi(24)
    /* loaded from: classes.dex */
    public static class a {
        @DoNotInline
        public static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    @RequiresApi(33)
    /* loaded from: classes.dex */
    public static class b {
        @DoNotInline
        public static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        @DoNotInline
        public static void b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    public static void G(@NonNull AppCompatDelegate appCompatDelegate) {
        synchronized (h) {
            H(appCompatDelegate);
        }
    }

    private static void H(@NonNull AppCompatDelegate appCompatDelegate) {
        synchronized (h) {
            try {
                Iterator it2 = g.iterator();
                while (it2.hasNext()) {
                    AppCompatDelegate appCompatDelegate2 = (AppCompatDelegate) ((WeakReference) it2.next()).get();
                    if (appCompatDelegate2 == appCompatDelegate || appCompatDelegate2 == null) {
                        it2.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void J(boolean z) {
        hl8.c(z);
    }

    public static void N(int i2) {
        if (i2 != -1 && i2 != 0 && i2 != 1 && i2 != 2 && i2 != 3) {
            Log.d("AppCompatDelegate", "setDefaultNightMode() called with an unknown mode");
        } else if (b != i2) {
            b = i2;
            e();
        }
    }

    @OptIn(markerClass = {BuildCompat.PrereleaseSdkCheck.class})
    public static void U(final Context context) {
        if (!w(context)) {
            return;
        }
        if (BuildCompat.d()) {
            if (!f) {
                a.execute(new Runnable() { // from class: o.tm
                    @Override // java.lang.Runnable
                    public final void run() {
                        AppCompatDelegate.x(context);
                    }
                });
                return;
            }
            return;
        }
        synchronized (i) {
            try {
                androidx.core.os.a aVar = c;
                if (aVar == null) {
                    if (d == null) {
                        d = androidx.core.os.a.c(androidx.appcompat.app.b.b(context));
                    }
                    if (d.f()) {
                        return;
                    }
                    c = d;
                } else if (!aVar.equals(d)) {
                    androidx.core.os.a aVar2 = c;
                    d = aVar2;
                    androidx.appcompat.app.b.a(context, aVar2.h());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void b(@NonNull AppCompatDelegate appCompatDelegate) {
        synchronized (h) {
            H(appCompatDelegate);
            g.add(new WeakReference(appCompatDelegate));
        }
    }

    private static void e() {
        synchronized (h) {
            try {
                Iterator it2 = g.iterator();
                while (it2.hasNext()) {
                    AppCompatDelegate appCompatDelegate = (AppCompatDelegate) ((WeakReference) it2.next()).get();
                    if (appCompatDelegate != null) {
                        appCompatDelegate.d();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    public static AppCompatDelegate h(@NonNull Activity activity, @Nullable sm smVar) {
        return new AppCompatDelegateImpl(activity, smVar);
    }

    @NonNull
    public static AppCompatDelegate i(@NonNull Dialog dialog, @Nullable sm smVar) {
        return new AppCompatDelegateImpl(dialog, smVar);
    }

    @NonNull
    @AnyThread
    @OptIn(markerClass = {BuildCompat.PrereleaseSdkCheck.class})
    public static androidx.core.os.a l() {
        if (BuildCompat.d()) {
            Object q = q();
            if (q != null) {
                return androidx.core.os.a.i(b.a(q));
            }
        } else {
            androidx.core.os.a aVar = c;
            if (aVar != null) {
                return aVar;
            }
        }
        return androidx.core.os.a.e();
    }

    public static int n() {
        return b;
    }

    @RequiresApi(33)
    public static Object q() {
        Context m;
        Iterator it2 = g.iterator();
        while (it2.hasNext()) {
            AppCompatDelegate appCompatDelegate = (AppCompatDelegate) ((WeakReference) it2.next()).get();
            if (appCompatDelegate != null && (m = appCompatDelegate.m()) != null) {
                return m.getSystemService("locale");
            }
        }
        return null;
    }

    @Nullable
    public static androidx.core.os.a s() {
        return c;
    }

    public static boolean w(Context context) {
        if (e == null) {
            try {
                Bundle bundle = AppLocalesMetadataHolderService.a(context).metaData;
                if (bundle != null) {
                    e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                e = Boolean.FALSE;
            }
        }
        return e.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void x(Context context) {
        androidx.appcompat.app.b.c(context);
        f = true;
    }

    public abstract void A();

    public abstract void B(Bundle bundle);

    public abstract void C();

    public abstract void D(Bundle bundle);

    public abstract void E();

    public abstract void F();

    public abstract boolean I(int i2);

    public abstract void K(@LayoutRes int i2);

    public abstract void L(View view);

    public abstract void M(View view, ViewGroup.LayoutParams layoutParams);

    @RequiresApi(17)
    public abstract void O(int i2);

    @RequiresApi(33)
    @CallSuper
    public void P(@Nullable OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    public abstract void Q(@Nullable Toolbar toolbar);

    public void R(@StyleRes int i2) {
    }

    public abstract void S(@Nullable CharSequence charSequence);

    @Nullable
    public abstract androidx.appcompat.view.a T(@NonNull a.InterfaceC0002a interfaceC0002a);

    public abstract void c(View view, ViewGroup.LayoutParams layoutParams);

    public abstract boolean d();

    @Deprecated
    public void f(Context context) {
    }

    @NonNull
    @CallSuper
    public Context g(@NonNull Context context) {
        f(context);
        return context;
    }

    public abstract View j(@Nullable View view, String str, @NonNull Context context, @NonNull AttributeSet attributeSet);

    @Nullable
    public abstract <T extends View> T k(@IdRes int i2);

    @Nullable
    public Context m() {
        return null;
    }

    @Nullable
    public abstract a4 o();

    public int p() {
        return -100;
    }

    public abstract MenuInflater r();

    @Nullable
    public abstract ActionBar t();

    public abstract void u();

    public abstract void v();

    public abstract void y(Configuration configuration);

    public abstract void z(Bundle bundle);
}
