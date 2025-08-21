package o;

import android.app.Activity;
import android.view.View;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.wandoujia.base.config.GlobalConfig;
/* loaded from: classes4.dex */
public class hl1 implements View.OnClickListener {
    public final Activity a;
    public final he3 b;
    public View c;
    public View d;
    public View e;
    public boolean f;
    public View[] g;
    public String h;
    public String i;
    public View j;

    public hl1(he3 he3Var) {
        this.a = he3Var.getActivity();
        this.b = he3Var;
    }

    public void a(String str) {
        if (c(str)) {
            for (View view : this.g) {
                view.setVisibility(8);
            }
        }
    }

    public void b(View view) {
        this.c = view.findViewById(R.id.outer_button_bar);
        View findViewById = view.findViewById(R.id.iv_play_in_background);
        this.d = findViewById;
        findViewById.setOnClickListener(this);
        View findViewById2 = view.findViewById(R.id.download_button);
        this.e = findViewById2;
        findViewById2.setOnClickListener(this);
        View findViewById3 = view.findViewById(R.id.iv_more);
        this.j = findViewById3;
        this.g = new View[]{this.d, this.e, findViewById3};
        findViewById3.setOnClickListener(this);
    }

    public final boolean c(String str) {
        if (hb9.B(str) && !hb9.p(PhoenixApplication.y())) {
            return true;
        }
        return false;
    }

    public void d(boolean z) {
        this.f = z;
    }

    public void e(String str) {
        this.h = str;
    }

    public void f(String str) {
        this.i = str;
    }

    public void g(String str) {
        if (this.c != null && !c(str)) {
            this.c.setVisibility(0);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.download_button) {
            if (id != R.id.iv_more) {
                if (id == R.id.iv_play_in_background) {
                    this.b.o0();
                    return;
                }
                return;
            }
            this.b.A0();
        } else if (!z35.B(GlobalConfig.getAppContext())) {
            q48.l(GlobalConfig.getAppContext(), R.string.no_network_tips2);
        } else if (this.f || !oj8.m(this.a)) {
            qx7.b(this.h, og8.j(this.i), false);
            this.b.s1();
        }
    }
}
