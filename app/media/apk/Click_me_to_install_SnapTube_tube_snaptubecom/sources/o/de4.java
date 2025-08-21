package o;

import android.graphics.Canvas;
import android.text.StaticLayout;
import android.text.TextPaint;
/* loaded from: classes4.dex */
public final class de4 implements s {
    public final sf4 a;
    public final int b;
    public final ee4 c;
    public StaticLayout d;
    public StaticLayout e;

    public de4(sf4 sf4Var, int i, ee4 ee4Var) {
        cr3.f(sf4Var, "lyricsInfo");
        cr3.f(ee4Var, "delegate");
        this.a = sf4Var;
        this.b = i;
        this.c = ee4Var;
    }

    @Override // o.r
    public long a() {
        return this.a.d();
    }

    public final void b(Canvas canvas, boolean z) {
        int c;
        StaticLayout f;
        cr3.f(canvas, "canvas");
        canvas.translate(0.0f, g());
        TextPaint d = this.c.d();
        if (z && this.c.a().getCenterVisibleItem() == this.b) {
            c = this.c.b();
        } else {
            c = this.c.c();
        }
        d.setColor(c);
        m();
        if (j()) {
            f = h();
            if (f == null) {
                return;
            }
        } else {
            f = f();
            if (f == null) {
                return;
            }
        }
        f.draw(canvas);
    }

    public final sf4 c() {
        return this.a;
    }

    public final int d() {
        int i;
        StaticLayout h = h();
        if (h != null) {
            i = h.getHeight();
        } else {
            i = 20;
        }
        return i + (this.c.f() * 2);
    }

    public final int e() {
        int i;
        StaticLayout f = f();
        if (f != null) {
            i = f.getHeight();
        } else {
            i = 20;
        }
        return i + (this.c.f() * 2);
    }

    public final StaticLayout f() {
        if (this.d == null && this.c.a().getWidth() > 0) {
            ee4 ee4Var = this.c;
            this.d = ee4Var.j(ee4Var.d(), this.a);
        }
        return this.d;
    }

    public int g() {
        return this.c.f();
    }

    @Override // o.s
    public int getHeight() {
        if (j()) {
            return d();
        }
        if (i() && k()) {
            return (int) (d() - ((d() - e()) * l()));
        }
        return e();
    }

    public final StaticLayout h() {
        if (this.e == null && this.c.a().getWidth() > 0) {
            ee4 ee4Var = this.c;
            this.e = ee4Var.j(ee4Var.g(), this.a);
        }
        return this.e;
    }

    public final boolean i() {
        if (this.b == this.c.a().getLastSelectIndex()) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        if (this.b == this.c.a().getSelectIndex()) {
            return true;
        }
        return false;
    }

    public final boolean k() {
        return this.c.a().r();
    }

    public final float l() {
        return this.c.a().getSizeProgress() / 100.0f;
    }

    public final void m() {
        if (j() && k()) {
            h();
            this.c.g().setTextSize(this.c.e() + (this.c.i() * l()));
        } else if (i() && k()) {
            f();
            this.c.d().setTextSize(this.c.h() - (this.c.i() * l()));
        } else {
            this.c.g().setTextSize(this.c.h());
            this.c.d().setTextSize(this.c.e());
        }
    }
}
