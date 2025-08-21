package o;

import android.os.Handler;
import android.os.Looper;
/* loaded from: classes2.dex */
public final class na4 extends Handler {
    public final o32 a;

    /* loaded from: classes2.dex */
    public static final class a implements Runnable {
        public final /* synthetic */ ja4 b;

        public a(ja4 ja4Var) {
            this.b = ja4Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            na4.this.a().a(this.b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na4(Looper looper, o32 o32Var) {
        super(looper);
        cr3.f(looper, "looper");
        cr3.f(o32Var, "endpoint");
        this.a = o32Var;
    }

    public final o32 a() {
        return this.a;
    }

    public final void b(ja4 ja4Var) {
        cr3.f(ja4Var, "entity");
        post(new a(ja4Var));
    }
}
