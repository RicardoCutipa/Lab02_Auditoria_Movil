package o;

import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import java.util.ArrayList;
import java.util.List;
import o.u40;
/* loaded from: classes.dex */
public class zl6 implements o67, u40.b {
    public final LottieDrawable a;
    public final String b;
    public final u40 c;
    public g67 d;

    public zl6(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, yl6 yl6Var) {
        this.a = lottieDrawable;
        this.b = yl6Var.c();
        u40 a = yl6Var.b().a();
        this.c = a;
        aVar.i(a);
        a.a(this);
    }

    public static int c(int i, int i2) {
        int i3 = i / i2;
        if ((i ^ i2) < 0 && i2 * i3 != i) {
            return i3 - 1;
        }
        return i3;
    }

    public static int d(int i, int i2) {
        return i - (c(i, i2) * i2);
    }

    @Override // o.u40.b
    public void a() {
        this.a.invalidateSelf();
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x009c, code lost:
        if (r7 == (r0.size() - 1)) goto L23;
     */
    @Override // o.o67
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public o.g67 e(o.g67 r19) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.zl6.e(o.g67):o.g67");
    }

    public u40 g() {
        return this.c;
    }

    public final g67 i(g67 g67Var) {
        PointF c;
        PointF b;
        boolean z;
        List a = g67Var.a();
        boolean d = g67Var.d();
        int i = 0;
        for (int size = a.size() - 1; size >= 0; size--) {
            t81 t81Var = (t81) a.get(size);
            t81 t81Var2 = (t81) a.get(d(size - 1, a.size()));
            if (size == 0 && !d) {
                c = g67Var.b();
            } else {
                c = t81Var2.c();
            }
            if (size == 0 && !d) {
                b = c;
            } else {
                b = t81Var2.b();
            }
            PointF a2 = t81Var.a();
            if (!g67Var.d() && size == 0 && size == a.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            if (b.equals(c) && a2.equals(c) && !z) {
                i += 2;
            } else {
                i++;
            }
        }
        g67 g67Var2 = this.d;
        if (g67Var2 == null || g67Var2.a().size() != i) {
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(new t81());
            }
            this.d = new g67(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.d.e(d);
        return this.d;
    }

    @Override // o.p31
    public void b(List list, List list2) {
    }
}
