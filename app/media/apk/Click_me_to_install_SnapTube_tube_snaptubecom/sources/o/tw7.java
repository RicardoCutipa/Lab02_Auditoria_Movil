package o;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.webview.tab.TabDelegate;
/* loaded from: classes4.dex */
public final class tw7 implements hw7, ef5, f25, yv6 {
    public Intent a;
    public String b;
    public Bitmap c;
    public String d;
    public Boolean e;
    public TabDelegate f;
    public String g;
    public boolean h;
    public boolean i;

    public tw7(Intent intent) {
        Boolean bool;
        this.a = intent;
        if (intent != null) {
            cr3.c(intent);
            String stringExtra = intent.getStringExtra("url");
            this.b = stringExtra == null ? "speeddial://tabs" : stringExtra;
            Intent intent2 = this.a;
            cr3.c(intent2);
            this.g = intent2.getStringExtra(IntentUtil.POS);
            Intent intent3 = this.a;
            cr3.c(intent3);
            this.h = intent3.getBooleanExtra("is_from_retry", false);
        }
        if (this.e == null) {
            if (cr3.a(this.b, "speeddial://tabs/incognito")) {
                bool = Boolean.TRUE;
            } else {
                bool = Boolean.FALSE;
            }
            this.e = bool;
        }
        h(this, false, 1, null);
    }

    public static /* synthetic */ void h(tw7 tw7Var, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        tw7Var.g(z);
    }

    @Override // o.f25
    public void A1() {
        i70.a.b();
    }

    @Override // o.f25
    public boolean B1() {
        TabDelegate tabDelegate = this.f;
        if (tabDelegate != null) {
            return tabDelegate.B1();
        }
        return false;
    }

    @Override // o.hw7
    public boolean D1() {
        Boolean bool = this.e;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // o.hw7
    public void G(Bitmap bitmap) {
        this.c = bitmap;
    }

    @Override // o.yv6
    public void T0() {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setProperty("full_url", this.b);
        String str = this.g;
        if (str != null) {
            reportPropertyBuilder.setProperty("from", str);
        }
        bo6.K().h("/browser", reportPropertyBuilder);
    }

    public final void a() {
        String str;
        String str2;
        TabDelegate tabDelegate = this.f;
        if (tabDelegate == null || (str = tabDelegate.m()) == null) {
            str = this.b;
        }
        this.b = str;
        TabDelegate tabDelegate2 = this.f;
        if (tabDelegate2 == null || (str2 = tabDelegate2.G2()) == null) {
            str2 = this.d;
        }
        this.d = str2;
        this.f = null;
    }

    public Bitmap b() {
        return this.c;
    }

    public final Fragment c() {
        return this.f;
    }

    public final Intent d() {
        return this.a;
    }

    public String e() {
        String G2;
        TabDelegate tabDelegate = this.f;
        if (tabDelegate == null || (G2 = tabDelegate.G2()) == null) {
            return this.d;
        }
        return G2;
    }

    public void f(mw7 mw7Var) {
        TabDelegate tabDelegate = this.f;
        if (tabDelegate != null) {
            tabDelegate.H2(mw7Var);
        }
    }

    public final void g(boolean z) {
        Intent intent;
        if (this.f == null) {
            this.f = new TabDelegate();
            if (this.a == null) {
                this.a = new Intent();
            }
            String str = this.g;
            if (str != null && (intent = this.a) != null) {
                intent.putExtra(IntentUtil.POS, str);
            }
            Intent intent2 = this.a;
            if (intent2 != null) {
                intent2.putExtra("arg_show_speeddial", z);
            }
            Intent intent3 = this.a;
            if (intent3 != null) {
                intent3.putExtra("arg_is_restore", this.i);
            }
            TabDelegate tabDelegate = this.f;
            cr3.c(tabDelegate);
            tabDelegate.F2(this, this.a);
        }
    }

    @Override // o.f25
    public void h0() {
        i70.a.D(this);
    }

    public boolean i() {
        return this.h;
    }

    public void j(String str, mw7 mw7Var, Bundle bundle) {
        h(this, false, 1, null);
        TabDelegate tabDelegate = this.f;
        if (tabDelegate != null) {
            tabDelegate.L2(str, mw7Var, bundle);
        }
        this.b = str;
    }

    public void k(boolean z) {
        TabDelegate tabDelegate = this.f;
        if (tabDelegate != null) {
            tabDelegate.R2(z);
        }
    }

    public final void l(boolean z) {
        this.i = z;
    }

    @Override // o.hw7
    public String m() {
        String m;
        TabDelegate tabDelegate = this.f;
        if (tabDelegate == null || (m = tabDelegate.m()) == null) {
            return this.b;
        }
        return m;
    }

    public void n() {
        TabDelegate tabDelegate = this.f;
        if (tabDelegate != null) {
            tabDelegate.W2();
        }
    }

    @Override // o.hw7
    public void o2(mw7 mw7Var) {
        g(true);
        TabDelegate tabDelegate = this.f;
        if (tabDelegate != null) {
            tabDelegate.o2(mw7Var);
        }
    }

    @Override // o.ef5
    public boolean onBackPressed() {
        TabDelegate tabDelegate = this.f;
        if (tabDelegate != null) {
            return tabDelegate.onBackPressed();
        }
        return false;
    }

    @Override // o.f25
    public void t() {
        TabDelegate tabDelegate = this.f;
        if (tabDelegate != null) {
            tabDelegate.t();
        }
    }

    @Override // o.f25
    public void y() {
        TabDelegate tabDelegate = this.f;
        if (tabDelegate != null) {
            tabDelegate.y();
        }
    }

    @Override // o.f25
    public void y1() {
        TabDelegate tabDelegate = this.f;
        if (tabDelegate != null) {
            tabDelegate.y1();
        }
    }

    @Override // o.f25
    public void z0() {
        i70.a.c();
    }
}
