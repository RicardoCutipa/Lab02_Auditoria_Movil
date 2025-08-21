package androidx.preference;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.core.content.ContextCompat;
import o.l26;
import o.n26;
/* loaded from: classes.dex */
public class c {
    public Context a;
    public SharedPreferences c;
    public l26 d;
    public SharedPreferences.Editor e;
    public boolean f;
    public String g;
    public int h;
    public PreferenceScreen j;
    public d k;
    public InterfaceC0036c l;
    public a m;
    public b n;
    public long b = 0;
    public int i = 0;

    /* loaded from: classes.dex */
    public interface a {
        void d2(Preference preference);
    }

    /* loaded from: classes.dex */
    public interface b {
        void O0(PreferenceScreen preferenceScreen);
    }

    /* renamed from: androidx.preference.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0036c {
        boolean r2(Preference preference);
    }

    /* loaded from: classes.dex */
    public static abstract class d {
        public abstract boolean a(Preference preference, Preference preference2);

        public abstract boolean b(Preference preference, Preference preference2);
    }

    public c(Context context) {
        this.a = context;
        q(b(context));
    }

    public static String b(Context context) {
        return context.getPackageName() + "_preferences";
    }

    public Preference a(CharSequence charSequence) {
        PreferenceScreen preferenceScreen = this.j;
        if (preferenceScreen == null) {
            return null;
        }
        return preferenceScreen.F0(charSequence);
    }

    public SharedPreferences.Editor c() {
        if (this.d != null) {
            return null;
        }
        if (this.f) {
            if (this.e == null) {
                this.e = j().edit();
            }
            return this.e;
        }
        return j().edit();
    }

    public long d() {
        long j;
        synchronized (this) {
            j = this.b;
            this.b = 1 + j;
        }
        return j;
    }

    public b e() {
        return this.n;
    }

    public InterfaceC0036c f() {
        return this.l;
    }

    public d g() {
        return this.k;
    }

    public l26 h() {
        return this.d;
    }

    public PreferenceScreen i() {
        return this.j;
    }

    public SharedPreferences j() {
        Context createDeviceProtectedStorageContext;
        if (h() != null) {
            return null;
        }
        if (this.c == null) {
            if (this.i != 1) {
                createDeviceProtectedStorageContext = this.a;
            } else {
                createDeviceProtectedStorageContext = ContextCompat.createDeviceProtectedStorageContext(this.a);
            }
            this.c = createDeviceProtectedStorageContext.getSharedPreferences(this.g, this.h);
        }
        return this.c;
    }

    public PreferenceScreen k(Context context, int i, PreferenceScreen preferenceScreen) {
        l(true);
        PreferenceScreen preferenceScreen2 = (PreferenceScreen) new n26(context, this).d(i, preferenceScreen);
        preferenceScreen2.N(this);
        l(false);
        return preferenceScreen2;
    }

    public final void l(boolean z) {
        SharedPreferences.Editor editor;
        if (!z && (editor = this.e) != null) {
            editor.apply();
        }
        this.f = z;
    }

    public void m(a aVar) {
        this.m = aVar;
    }

    public void n(b bVar) {
        this.n = bVar;
    }

    public void o(InterfaceC0036c interfaceC0036c) {
        this.l = interfaceC0036c;
    }

    public boolean p(PreferenceScreen preferenceScreen) {
        PreferenceScreen preferenceScreen2 = this.j;
        if (preferenceScreen != preferenceScreen2) {
            if (preferenceScreen2 != null) {
                preferenceScreen2.S();
            }
            this.j = preferenceScreen;
            return true;
        }
        return false;
    }

    public void q(String str) {
        this.g = str;
        this.c = null;
    }

    public boolean r() {
        return !this.f;
    }

    public void s(Preference preference) {
        a aVar = this.m;
        if (aVar != null) {
            aVar.d2(preference);
        }
    }
}
