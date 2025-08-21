package o;

import o.zy1;
/* loaded from: classes.dex */
public final class hl7 extends zy1 {
    public il7 A;
    public float B;
    public boolean C;

    public hl7(Object obj, sn2 sn2Var) {
        super(obj, sn2Var);
        this.A = null;
        this.B = Float.MAX_VALUE;
        this.C = false;
    }

    @Override // o.zy1
    public void j() {
        o();
        this.A.g(e());
        super.j();
    }

    @Override // o.zy1
    public boolean l(long j) {
        if (this.C) {
            float f = this.B;
            if (f != Float.MAX_VALUE) {
                this.A.e(f);
                this.B = Float.MAX_VALUE;
            }
            this.b = this.A.a();
            this.a = 0.0f;
            this.C = false;
            return true;
        }
        if (this.B != Float.MAX_VALUE) {
            this.A.a();
            long j2 = j / 2;
            zy1.o h = this.A.h(this.b, this.a, j2);
            this.A.e(this.B);
            this.B = Float.MAX_VALUE;
            zy1.o h2 = this.A.h(h.a, h.b, j2);
            this.b = h2.a;
            this.a = h2.b;
        } else {
            zy1.o h3 = this.A.h(this.b, this.a, j);
            this.b = h3.a;
            this.a = h3.b;
        }
        float max = Math.max(this.b, this.h);
        this.b = max;
        float min = Math.min(max, this.g);
        this.b = min;
        if (!n(min, this.a)) {
            return false;
        }
        this.b = this.A.a();
        this.a = 0.0f;
        return true;
    }

    public void m(float f) {
        if (f()) {
            this.B = f;
            return;
        }
        if (this.A == null) {
            this.A = new il7(f);
        }
        this.A.e(f);
        j();
    }

    public boolean n(float f, float f2) {
        return this.A.c(f, f2);
    }

    public final void o() {
        il7 il7Var = this.A;
        if (il7Var != null) {
            double a = il7Var.a();
            if (a <= this.g) {
                if (a >= this.h) {
                    return;
                }
                throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
            }
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }

    public hl7 p(il7 il7Var) {
        this.A = il7Var;
        return this;
    }
}
