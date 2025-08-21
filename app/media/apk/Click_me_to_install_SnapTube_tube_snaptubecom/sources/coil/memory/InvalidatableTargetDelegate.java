package coil.memory;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import o.cr3;
import o.cx7;
import o.hb4;
import o.pa0;
import o.y42;
import o.zw7;
/* loaded from: classes.dex */
public final class InvalidatableTargetDelegate extends cx7 {
    public final zw7 a;
    public final pa0 b;
    public final y42 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvalidatableTargetDelegate(zw7 zw7Var, pa0 pa0Var, y42 y42Var, hb4 hb4Var) {
        super(null);
        cr3.f(zw7Var, "target");
        cr3.f(pa0Var, "referenceCounter");
        cr3.f(y42Var, "eventListener");
        this.a = zw7Var;
        this.b = pa0Var;
        this.c = y42Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    @Override // o.cx7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(o.k42 r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof coil.memory.InvalidatableTargetDelegate$error$1
            if (r0 == 0) goto L13
            r0 = r8
            coil.memory.InvalidatableTargetDelegate$error$1 r0 = (coil.memory.InvalidatableTargetDelegate$error$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            coil.memory.InvalidatableTargetDelegate$error$1 r0 = new coil.memory.InvalidatableTargetDelegate$error$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = o.dr3.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r7 = r0.L$1
            o.y42 r7 = (o.y42) r7
            java.lang.Object r0 = r0.L$0
            o.k42 r0 = (o.k42) r0
            kotlin.c.b(r8)
            goto L85
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L39:
            kotlin.c.b(r8)
            o.zw7 r8 = r6.d()
            o.y42 r2 = r6.c
            o.dk3 r4 = r7.b()
            o.c88 r4 = r4.K()
            o.c88 r5 = o.c88.b
            if (r4 != r5) goto L56
            android.graphics.drawable.Drawable r7 = r7.a()
            r8.onError(r7)
            goto L8c
        L56:
            boolean r5 = r8 instanceof o.i88
            if (r5 != 0) goto L6d
            o.dk3 r0 = r7.b()
            o.ui1 r0 = r0.p()
            r0.l()
            android.graphics.drawable.Drawable r7 = r7.a()
            r8.onError(r7)
            goto L8c
        L6d:
            o.dk3 r5 = r7.b()
            r2.l(r5)
            o.i88 r8 = (o.i88) r8
            r0.L$0 = r7
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r8 = r4.a(r8, r7, r0)
            if (r8 != r1) goto L83
            return r1
        L83:
            r0 = r7
            r7 = r2
        L85:
            o.dk3 r8 = r0.b()
            r7.j(r8)
        L8c:
            o.dd8 r7 = o.dd8.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.memory.InvalidatableTargetDelegate.b(o.k42, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // o.cx7
    public zw7 d() {
        return this.a;
    }

    @Override // o.cx7
    public void e(Drawable drawable, Bitmap bitmap) {
        pa0 pa0Var = this.b;
        if (bitmap != null) {
            pa0Var.a(bitmap, false);
        }
        d().onStart(drawable);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    @Override // o.cx7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object f(o.rs7 r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof coil.memory.InvalidatableTargetDelegate$success$1
            if (r0 == 0) goto L13
            r0 = r8
            coil.memory.InvalidatableTargetDelegate$success$1 r0 = (coil.memory.InvalidatableTargetDelegate$success$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            coil.memory.InvalidatableTargetDelegate$success$1 r0 = new coil.memory.InvalidatableTargetDelegate$success$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = o.dr3.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r7 = r0.L$1
            o.y42 r7 = (o.y42) r7
            java.lang.Object r0 = r0.L$0
            o.rs7 r0 = (o.rs7) r0
            kotlin.c.b(r8)
            goto La2
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            kotlin.c.b(r8)
            o.pa0 r8 = r6.b
            android.graphics.drawable.Drawable r2 = r7.a()
            boolean r4 = r2 instanceof android.graphics.drawable.BitmapDrawable
            r5 = 0
            if (r4 == 0) goto L4b
            android.graphics.drawable.BitmapDrawable r2 = (android.graphics.drawable.BitmapDrawable) r2
            goto L4c
        L4b:
            r2 = r5
        L4c:
            if (r2 != 0) goto L4f
            goto L53
        L4f:
            android.graphics.Bitmap r5 = r2.getBitmap()
        L53:
            if (r5 == 0) goto L59
            r2 = 0
            r8.a(r5, r2)
        L59:
            o.zw7 r8 = r6.d()
            o.y42 r2 = r6.c
            o.dk3 r4 = r7.b()
            o.c88 r4 = r4.K()
            o.c88 r5 = o.c88.b
            if (r4 != r5) goto L73
            android.graphics.drawable.Drawable r7 = r7.a()
            r8.onSuccess(r7)
            goto La9
        L73:
            boolean r5 = r8 instanceof o.i88
            if (r5 != 0) goto L8a
            o.dk3 r0 = r7.b()
            o.ui1 r0 = r0.p()
            r0.l()
            android.graphics.drawable.Drawable r7 = r7.a()
            r8.onSuccess(r7)
            goto La9
        L8a:
            o.dk3 r5 = r7.b()
            r2.l(r5)
            o.i88 r8 = (o.i88) r8
            r0.L$0 = r7
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r8 = r4.a(r8, r7, r0)
            if (r8 != r1) goto La0
            return r1
        La0:
            r0 = r7
            r7 = r2
        La2:
            o.dk3 r8 = r0.b()
            r7.j(r8)
        La9:
            o.dd8 r7 = o.dd8.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.memory.InvalidatableTargetDelegate.f(o.rs7, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
