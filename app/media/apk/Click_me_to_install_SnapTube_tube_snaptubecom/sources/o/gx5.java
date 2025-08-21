package o;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.snaptube.premium.dialog.SnaptubeDialog;
/* loaded from: classes4.dex */
public abstract class gx5 implements aa3 {
    public int a;
    public ImageView b;
    public ProgressBar c;
    public TextView d;
    public View e;
    public em1 f;
    public SnaptubeDialog g;
    public qr7 h;
    public Context i;
    public boolean j;

    public final void A() {
        qr7 qr7Var = this.h;
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            this.h.unsubscribe();
            this.h = null;
        }
    }

    @Override // o.aa3
    public View a() {
        return this.f.e;
    }

    @Override // o.aa3
    public void b() {
        this.j = false;
        A();
    }

    @Override // o.aa3
    public View c(Context context, SnaptubeDialog snaptubeDialog) {
        this.j = true;
        this.i = context;
        this.g = snaptubeDialog;
        em1 c = em1.c(LayoutInflater.from(context));
        this.f = c;
        this.e = c.b();
        em1 em1Var = this.f;
        this.b = em1Var.f;
        this.d = em1Var.i;
        this.c = em1Var.m;
        em1Var.j.setOnClickListener(new View.OnClickListener() { // from class: o.bx5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                gx5.this.o(view);
            }
        });
        this.f.l.setOnClickListener(new View.OnClickListener() { // from class: o.cx5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                gx5.this.p(view);
            }
        });
        this.f.c.setOnClickListener(new View.OnClickListener() { // from class: o.dx5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                gx5.this.q(view);
            }
        });
        this.f.n.setOnClickListener(new View.OnClickListener() { // from class: o.ex5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                gx5.this.r(view);
            }
        });
        this.f.g.setOnClickListener(new View.OnClickListener() { // from class: o.fx5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                gx5.this.s(view);
            }
        });
        v();
        return this.e;
    }

    @Override // o.aa3
    public View d() {
        return this.f.k;
    }

    @Override // o.aa3
    public void e() {
        this.j = false;
        A();
    }

    public abstract void l();

    public abstract void m();

    public abstract void n();

    public final /* synthetic */ void o(View view) {
        SnaptubeDialog snaptubeDialog = this.g;
        if (snaptubeDialog != null) {
            snaptubeDialog.dismiss();
        }
        n();
    }

    public final /* synthetic */ void p(View view) {
        SnaptubeDialog snaptubeDialog = this.g;
        if (snaptubeDialog != null) {
            snaptubeDialog.dismiss();
        }
        t();
    }

    public final /* synthetic */ void q(View view) {
        SnaptubeDialog snaptubeDialog = this.g;
        if (snaptubeDialog != null) {
            snaptubeDialog.dismiss();
        }
        l();
    }

    public final /* synthetic */ void r(View view) {
        u();
    }

    public final /* synthetic */ void s(View view) {
        m();
    }

    public abstract void t();

    public abstract void u();

    public void v() {
        A();
    }

    public void w(int i) {
        this.a = 4;
        this.f.c.setVisibility(8);
        this.f.g.setVisibility(8);
        this.f.n.setVisibility(8);
        this.f.j.setVisibility(8);
        this.f.l.setVisibility(0);
        this.f.h.setVisibility(8);
        this.f.d.setVisibility(0);
        this.f.d.setText(i);
    }

    public void x(int i) {
        this.a = 1;
        this.f.c.setVisibility(0);
        this.f.g.setVisibility(0);
        this.f.n.setVisibility(8);
        this.f.j.setVisibility(8);
        this.f.h.setVisibility(8);
        this.f.d.setVisibility(0);
        this.f.d.setText(i);
    }

    public void y(String str, int i) {
        hx5.a = true;
        this.a = 2;
        this.f.c.setVisibility(0);
        this.f.g.setVisibility(8);
        this.f.n.setVisibility(8);
        this.f.j.setVisibility(8);
        this.f.h.setVisibility(0);
        this.f.d.setVisibility(8);
        this.f.m.setProgress(i);
        this.f.i.setText(str);
    }

    public void z(int i) {
        this.a = 3;
        this.f.c.setVisibility(0);
        this.f.g.setVisibility(8);
        this.f.j.setVisibility(8);
        this.f.n.setVisibility(0);
        this.f.h.setVisibility(0);
        this.f.i.setText(i);
        this.f.m.setVisibility(8);
        this.f.b.setVisibility(0);
    }

    @Override // o.aa3
    public void f() {
    }
}
