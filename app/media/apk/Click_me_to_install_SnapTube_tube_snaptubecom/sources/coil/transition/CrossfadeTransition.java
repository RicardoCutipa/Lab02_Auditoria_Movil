package coil.transition;

import android.graphics.drawable.Drawable;
import kotlin.Result;
import kotlin.SinceKotlin;
import o.c88;
import o.dd8;
import o.ei;
import o.h81;
import o.jh0;
import o.nf1;
/* loaded from: classes.dex */
public final class CrossfadeTransition implements c88 {
    public final int c;
    public final boolean d;

    /* loaded from: classes.dex */
    public static final class a extends ei {
        public final /* synthetic */ h81 a;
        public final /* synthetic */ jh0 b;

        public a(h81 h81Var, jh0 jh0Var) {
            this.a = h81Var;
            this.b = jh0Var;
        }

        @Override // o.ei
        public void a(Drawable drawable) {
            this.a.d(this);
            this.b.resumeWith(Result.m508constructorimpl(dd8.a));
        }
    }

    public CrossfadeTransition(int i, boolean z) {
        this.c = i;
        this.d = z;
        if (!(i > 0)) {
            throw new IllegalArgumentException("durationMillis must be > 0.".toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e2 A[Catch: all -> 0x00a0, TryCatch #0 {all -> 0x00a0, blocks: (B:27:0x0074, B:29:0x009d, B:37:0x00ad, B:39:0x00b2, B:41:0x00ba, B:46:0x00cc, B:48:0x00e2, B:52:0x00ed, B:54:0x00f7, B:49:0x00e6, B:51:0x00ea, B:35:0x00a7), top: B:71:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e6 A[Catch: all -> 0x00a0, TryCatch #0 {all -> 0x00a0, blocks: (B:27:0x0074, B:29:0x009d, B:37:0x00ad, B:39:0x00b2, B:41:0x00ba, B:46:0x00cc, B:48:0x00e2, B:52:0x00ed, B:54:0x00f7, B:49:0x00e6, B:51:0x00ea, B:35:0x00a7), top: B:71:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f7 A[Catch: all -> 0x00a0, TRY_LEAVE, TryCatch #0 {all -> 0x00a0, blocks: (B:27:0x0074, B:29:0x009d, B:37:0x00ad, B:39:0x00b2, B:41:0x00ba, B:46:0x00cc, B:48:0x00e2, B:52:0x00ed, B:54:0x00f7, B:49:0x00e6, B:51:0x00ea, B:35:0x00a7), top: B:71:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0107  */
    /* JADX WARN: Type inference failed for: r4v1, types: [o.h81, T, android.graphics.drawable.Drawable] */
    @Override // o.c88
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(o.i88 r13, o.ek3 r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.transition.CrossfadeTransition.a(o.i88, o.ek3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final int b() {
        return this.c;
    }

    public final boolean c() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this != obj && (!(obj instanceof CrossfadeTransition) || this.c != ((CrossfadeTransition) obj).c)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.c;
    }

    public String toString() {
        return "CrossfadeTransition(durationMillis=" + this.c + ')';
    }

    public /* synthetic */ CrossfadeTransition(int i, boolean z, int i2, nf1 nf1Var) {
        this((i2 & 1) != 0 ? 100 : i, (i2 & 2) != 0 ? false : z);
    }

    @SinceKotlin(version = "999.9")
    public CrossfadeTransition() {
        this(0, false, 3, null);
    }
}
