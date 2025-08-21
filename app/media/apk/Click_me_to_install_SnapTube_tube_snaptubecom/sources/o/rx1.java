package o;

import android.graphics.Color;
import android.graphics.Paint;
import o.u40;
/* loaded from: classes.dex */
public class rx1 implements u40.b {
    public final u40.b a;
    public final u40 b;
    public final u40 c;
    public final u40 d;
    public final u40 e;
    public final u40 f;
    public boolean g = true;

    /* loaded from: classes.dex */
    public class a extends be4 {
        public final /* synthetic */ be4 d;

        public a(be4 be4Var) {
            this.d = be4Var;
        }

        @Override // o.be4
        /* renamed from: d */
        public Float a(qd4 qd4Var) {
            Float f = (Float) this.d.a(qd4Var);
            if (f == null) {
                return null;
            }
            return Float.valueOf(f.floatValue() * 2.55f);
        }
    }

    public rx1(u40.b bVar, com.airbnb.lottie.model.layer.a aVar, px1 px1Var) {
        this.a = bVar;
        u40 a2 = px1Var.a().a();
        this.b = a2;
        a2.a(this);
        aVar.i(a2);
        u40 a3 = px1Var.d().a();
        this.c = a3;
        a3.a(this);
        aVar.i(a3);
        u40 a4 = px1Var.b().a();
        this.d = a4;
        a4.a(this);
        aVar.i(a4);
        u40 a5 = px1Var.c().a();
        this.e = a5;
        a5.a(this);
        aVar.i(a5);
        u40 a6 = px1Var.e().a();
        this.f = a6;
        a6.a(this);
        aVar.i(a6);
    }

    @Override // o.u40.b
    public void a() {
        this.g = true;
        this.a.a();
    }

    public void b(Paint paint) {
        if (!this.g) {
            return;
        }
        this.g = false;
        double floatValue = ((Float) this.d.h()).floatValue() * 0.017453292519943295d;
        float floatValue2 = ((Float) this.e.h()).floatValue();
        float sin = ((float) Math.sin(floatValue)) * floatValue2;
        float cos = ((float) Math.cos(floatValue + 3.141592653589793d)) * floatValue2;
        int intValue = ((Integer) this.b.h()).intValue();
        paint.setShadowLayer(((Float) this.f.h()).floatValue(), sin, cos, Color.argb(Math.round(((Float) this.c.h()).floatValue()), Color.red(intValue), Color.green(intValue), Color.blue(intValue)));
    }

    public void c(be4 be4Var) {
        this.b.n(be4Var);
    }

    public void d(be4 be4Var) {
        this.d.n(be4Var);
    }

    public void e(be4 be4Var) {
        this.e.n(be4Var);
    }

    public void f(be4 be4Var) {
        if (be4Var == null) {
            this.c.n(null);
        } else {
            this.c.n(new a(be4Var));
        }
    }

    public void g(be4 be4Var) {
        this.f.n(be4Var);
    }
}
