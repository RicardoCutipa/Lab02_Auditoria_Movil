package o;

import android.content.Context;
import android.preference.PreferenceManager;
/* loaded from: classes2.dex */
public final class j87 implements ch3 {
    public static final a b = new a(null);
    public final Context a;

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes2.dex */
    public static final class b extends Thread {
        public final /* synthetic */ String b;

        public b(String str) {
            this.b = str;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            PreferenceManager.getDefaultSharedPreferences(j87.this.a).edit().putString("udid", this.b).apply();
        }
    }

    public j87(Context context) {
        cr3.f(context, "context");
        this.a = context;
    }

    @Override // o.ch3
    public void a(String str) {
        cr3.f(str, "udid");
        new b(str).start();
    }

    @Override // o.ch3
    public String b() {
        return PreferenceManager.getDefaultSharedPreferences(this.a).getString("udid", null);
    }
}
