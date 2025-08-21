package coil.intercept;

import android.graphics.Bitmap;
import coil.size.Size;
import com.snaptube.extractor.pluginlib.models.Format;
import com.vungle.ads.internal.ui.AdActivity;
import java.util.List;
import o.cr3;
import o.dk3;
import o.hq3;
import o.ic5;
import o.y42;
/* loaded from: classes.dex */
public final class RealInterceptorChain implements hq3.a {
    public final dk3 a;
    public final int b;
    public final List c;
    public final int d;
    public final dk3 e;
    public final Size f;
    public final Bitmap g;
    public final y42 h;

    public RealInterceptorChain(dk3 dk3Var, int i, List list, int i2, dk3 dk3Var2, Size size, Bitmap bitmap, y42 y42Var) {
        cr3.f(dk3Var, "initialRequest");
        cr3.f(list, "interceptors");
        cr3.f(dk3Var2, AdActivity.REQUEST_KEY_EXTRA);
        cr3.f(size, Format.Fields.SIZE);
        cr3.f(y42Var, "eventListener");
        this.a = dk3Var;
        this.b = i;
        this.c = list;
        this.d = i2;
        this.e = dk3Var2;
        this.f = size;
        this.g = bitmap;
        this.h = y42Var;
    }

    public static /* synthetic */ RealInterceptorChain e(RealInterceptorChain realInterceptorChain, int i, dk3 dk3Var, Size size, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = realInterceptorChain.d;
        }
        if ((i2 & 2) != 0) {
            dk3Var = realInterceptorChain.b();
        }
        if ((i2 & 4) != 0) {
            size = realInterceptorChain.a();
        }
        return realInterceptorChain.d(i, dk3Var, size);
    }

    @Override // o.hq3.a
    public Size a() {
        return this.f;
    }

    @Override // o.hq3.a
    public dk3 b() {
        return this.e;
    }

    public final void c(dk3 dk3Var, hq3 hq3Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5 = false;
        if (dk3Var.l() == this.a.l()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (dk3Var.m() != ic5.a) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (dk3Var.I() == this.a.I()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    if (dk3Var.w() == this.a.w()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        if (dk3Var.H() == this.a.H()) {
                            z5 = true;
                        }
                        if (z5) {
                            return;
                        }
                        throw new IllegalStateException(("Interceptor '" + hq3Var + "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.").toString());
                    }
                    throw new IllegalStateException(("Interceptor '" + hq3Var + "' cannot modify the request's lifecycle.").toString());
                }
                throw new IllegalStateException(("Interceptor '" + hq3Var + "' cannot modify the request's target.").toString());
            }
            throw new IllegalStateException(("Interceptor '" + hq3Var + "' cannot set the request's data to null.").toString());
        }
        throw new IllegalStateException(("Interceptor '" + hq3Var + "' cannot modify the request's context.").toString());
    }

    public final RealInterceptorChain d(int i, dk3 dk3Var, Size size) {
        return new RealInterceptorChain(this.a, this.b, this.c, i, dk3Var, size, this.g, this.h);
    }

    public final Bitmap f() {
        return this.g;
    }

    public final y42 g() {
        return this.h;
    }

    public final int h() {
        return this.d;
    }

    public final List i() {
        return this.c;
    }

    public final int j() {
        return this.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object k(o.dk3 r12, kotlin.coroutines.Continuation r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof coil.intercept.RealInterceptorChain$proceed$1
            if (r0 == 0) goto L13
            r0 = r13
            coil.intercept.RealInterceptorChain$proceed$1 r0 = (coil.intercept.RealInterceptorChain$proceed$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            coil.intercept.RealInterceptorChain$proceed$1 r0 = new coil.intercept.RealInterceptorChain$proceed$1
            r0.<init>(r11, r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = o.dr3.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r12 = r0.L$1
            o.hq3 r12 = (o.hq3) r12
            java.lang.Object r0 = r0.L$0
            coil.intercept.RealInterceptorChain r0 = (coil.intercept.RealInterceptorChain) r0
            kotlin.c.b(r13)
            goto L82
        L31:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L39:
            kotlin.c.b(r13)
            int r13 = r11.h()
            if (r13 <= 0) goto L54
            java.util.List r13 = r11.i()
            int r2 = r11.h()
            int r2 = r2 - r3
            java.lang.Object r13 = r13.get(r2)
            o.hq3 r13 = (o.hq3) r13
            r11.c(r12, r13)
        L54:
            java.util.List r13 = r11.i()
            int r2 = r11.h()
            java.lang.Object r13 = r13.get(r2)
            o.hq3 r13 = (o.hq3) r13
            int r2 = r11.h()
            int r5 = r2 + 1
            r8 = 4
            r9 = 0
            r7 = 0
            r4 = r11
            r6 = r12
            coil.intercept.RealInterceptorChain r12 = e(r4, r5, r6, r7, r8, r9)
            r0.L$0 = r11
            r0.L$1 = r13
            r0.label = r3
            java.lang.Object r12 = r13.a(r12, r0)
            if (r12 != r1) goto L7e
            return r1
        L7e:
            r0 = r11
            r10 = r13
            r13 = r12
            r12 = r10
        L82:
            o.ek3 r13 = (o.ek3) r13
            o.dk3 r1 = r13.b()
            r0.c(r1, r12)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.intercept.RealInterceptorChain.k(o.dk3, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
