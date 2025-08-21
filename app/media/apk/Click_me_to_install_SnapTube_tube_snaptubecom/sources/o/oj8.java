package o;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.wandoujia.base.config.GlobalConfig;
import o.oj8;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public final class oj8 {
    public static final oj8 a = new oj8();
    public static zh3 b;

    /* loaded from: classes3.dex */
    public static final class a {
        public static final C0547a f = new C0547a(null);
        public boolean a;
        public boolean b;
        public boolean c;
        public int d;
        public int e;

        /* renamed from: o.oj8$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C0547a {
            public C0547a() {
            }

            public final JSONObject a(String str) {
                cr3.f(str, "json");
                try {
                    return new JSONObject(str);
                } catch (Exception unused) {
                    return null;
                }
            }

            public /* synthetic */ C0547a(nf1 nf1Var) {
                this();
            }
        }

        public a(String str) {
            cr3.f(str, "json");
            this.d = -1;
            this.e = -1;
            JSONObject a = f.a(str);
            if (a != null) {
                oj8 oj8Var = oj8.a;
                this.a = a.optBoolean("a", oj8Var.r(0, 33));
                this.b = a.optBoolean("b", oj8Var.r(33, 66));
                this.c = a.optBoolean(com.snaptube.player_guide.c.a, oj8Var.r(66, 100));
                this.d = a.optInt("activeDay", 3);
                this.e = a.optInt("guideInterval", 2);
            }
        }

        public final int a() {
            return this.d;
        }

        public final int b() {
            return this.e;
        }

        public final boolean c() {
            return this.a;
        }

        public final boolean d() {
            return this.b;
        }
    }

    /* loaded from: classes3.dex */
    public static final class b implements zh3 {
        public final zh3 a;

        public b(zh3 zh3Var) {
            cr3.f(zh3Var, "subject");
            this.a = zh3Var;
        }

        @Override // o.zh3
        public void a(Context context, Intent intent) {
            cr3.f(context, "context");
            this.a.a(context, intent);
        }

        @Override // o.zh3
        public boolean b() {
            if (!oj8.a.p() && this.a.b()) {
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes3.dex */
    public static final class c implements zh3 {
        public boolean a;

        public static final void e(c cVar, DialogInterface dialogInterface) {
            cr3.f(cVar, "this$0");
            cVar.a = false;
            Config.B5();
        }

        public static final void f(c cVar, DialogInterface dialogInterface) {
            cr3.f(cVar, "this$0");
            cVar.a = true;
        }

        @Override // o.zh3
        public void a(Context context, Intent intent) {
            cr3.f(context, "context");
            if (this.a) {
                return;
            }
            ea9 ea9Var = new ea9(context);
            ea9Var.i(intent);
            ea9Var.n();
            ea9Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o.pj8
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    oj8.c.e(oj8.c.this, dialogInterface);
                }
            });
            ea9Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: o.qj8
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    oj8.c.f(oj8.c.this, dialogInterface);
                }
            });
            ea9Var.show();
        }

        @Override // o.zh3
        public boolean b() {
            return oj8.a.i();
        }
    }

    /* loaded from: classes3.dex */
    public static final class d implements zh3 {
        public final int a;
        public final int b;
        public boolean c;

        public d(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public static final void e(d dVar, DialogInterface dialogInterface) {
            cr3.f(dVar, "this$0");
            dVar.c = false;
            Config.S5();
        }

        public static final void f(d dVar, DialogInterface dialogInterface) {
            cr3.f(dVar, "this$0");
            dVar.c = true;
        }

        @Override // o.zh3
        public void a(Context context, Intent intent) {
            cr3.f(context, "context");
            if (this.c) {
                return;
            }
            ea9 ea9Var = new ea9(context);
            ea9Var.i(intent);
            ea9Var.n();
            ea9Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o.rj8
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    oj8.d.e(oj8.d.this, dialogInterface);
                }
            });
            ea9Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: o.sj8
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    oj8.d.f(oj8.d.this, dialogInterface);
                }
            });
            ea9Var.show();
        }

        @Override // o.zh3
        public boolean b() {
            return oj8.a.j(this.a, this.b);
        }
    }

    /* loaded from: classes3.dex */
    public static final class e implements zh3 {
        @Override // o.zh3
        public void a(Context context, Intent intent) {
            cr3.f(context, "context");
        }

        @Override // o.zh3
        public boolean b() {
            return false;
        }
    }

    static {
        PhoenixApplication.y().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).registerOnSharedPreferenceChangeListener(new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: o.mj8
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                oj8.c(sharedPreferences, str);
            }
        });
    }

    public static final void c(SharedPreferences sharedPreferences, String str) {
        if (TextUtils.equals(str, "key.guide_youtube_login")) {
            b = null;
        }
    }

    public static final boolean m(Context context) {
        cr3.f(context, "context");
        return o(context, null, 2, null);
    }

    public static final boolean n(Context context, Intent intent) {
        cr3.f(context, "context");
        oj8 oj8Var = a;
        if (oj8Var.p()) {
            return false;
        }
        if (Config.z3()) {
            oj8Var.s(context, intent);
        } else if (!oj8Var.k().b()) {
            return false;
        } else {
            oj8Var.k().a(context, intent);
        }
        return true;
    }

    public static /* synthetic */ boolean o(Context context, Intent intent, int i, Object obj) {
        if ((i & 2) != 0) {
            intent = null;
        }
        return n(context, intent);
    }

    public final zh3 h() {
        zh3 eVar;
        a l = l();
        if (l.c()) {
            eVar = new c();
        } else if (l.d()) {
            eVar = new d(l.a(), l.b());
        } else {
            eVar = new e();
        }
        return new b(eVar);
    }

    public final boolean i() {
        if (q() && !Config.A3()) {
            return true;
        }
        return false;
    }

    public final boolean j(int i, int i2) {
        if (Config.U() < i) {
            return false;
        }
        if (Config.D0() != 0 && Config.C0() < i2) {
            return false;
        }
        return true;
    }

    public final zh3 k() {
        if (b == null) {
            b = h();
        }
        zh3 zh3Var = b;
        cr3.c(zh3Var);
        return zh3Var;
    }

    public final a l() {
        String g0 = Config.g0();
        cr3.e(g0, "getGuideYtbLoginPlan()");
        return new a(g0);
    }

    public final boolean p() {
        return ga9.a.g();
    }

    public final boolean q() {
        if (Config.U() <= 1) {
            return true;
        }
        return false;
    }

    public final boolean r(int i, int i2) {
        int a2 = nb6.a();
        if (i > a2 || a2 >= i2) {
            return false;
        }
        return true;
    }

    public final void s(Context context, Intent intent) {
        ea9 ea9Var = new ea9(context);
        ea9Var.i(intent);
        ea9Var.f();
        ea9Var.setCanceledOnTouchOutside(false);
        ea9Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o.nj8
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                oj8.t(dialogInterface);
            }
        });
        ea9Var.show();
    }

    public static final void t(DialogInterface dialogInterface) {
    }
}
