package coil.memory;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import o.cr3;
import o.cx7;
import o.f;
import o.f06;
import o.hb4;
import o.j22;
import o.pa0;
import o.y42;
/* loaded from: classes.dex */
public final class PoolableTargetDelegate extends cx7 {
    public final f06 a;
    public final pa0 b;
    public final y42 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoolableTargetDelegate(f06 f06Var, pa0 pa0Var, y42 y42Var, hb4 hb4Var) {
        super(null);
        cr3.f(f06Var, "target");
        cr3.f(pa0Var, "referenceCounter");
        cr3.f(y42Var, "eventListener");
        this.a = f06Var;
        this.b = pa0Var;
        this.c = y42Var;
    }

    @Override // o.cx7
    public void a() {
        if (!(this.b instanceof j22)) {
            m(null);
            d().a();
            k(null);
            return;
        }
        d().a();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    @Override // o.cx7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(o.k42 r8, kotlin.coroutines.Continuation r9) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.memory.PoolableTargetDelegate.b(o.k42, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // o.cx7
    public void e(Drawable drawable, Bitmap bitmap) {
        if (!(this.b instanceof j22)) {
            m(bitmap);
            d().onStart(drawable);
            k(bitmap);
            return;
        }
        d().onStart(drawable);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    @Override // o.cx7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object f(o.rs7 r8, kotlin.coroutines.Continuation r9) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.memory.PoolableTargetDelegate.f(o.rs7, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void k(Bitmap bitmap) {
        Bitmap b = f.g(d().getView()).b(this, bitmap);
        if (b != null) {
            this.b.b(b);
        }
    }

    @Override // o.cx7
    /* renamed from: l */
    public f06 d() {
        return this.a;
    }

    public final void m(Bitmap bitmap) {
        if (bitmap != null) {
            this.b.c(bitmap);
        }
    }
}
