package o;

import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes4.dex */
public abstract class lh4 implements co1 {
    public final AtomicBoolean a = new AtomicBoolean();

    public abstract void a();

    @Override // o.co1
    public final void dispose() {
        if (this.a.compareAndSet(false, true)) {
            if (yx.b()) {
                a();
            } else {
                xh.c().b(new Runnable() { // from class: o.kh4
                    @Override // java.lang.Runnable
                    public final void run() {
                        lh4.this.a();
                    }
                });
            }
        }
    }

    @Override // o.co1
    public final boolean isDisposed() {
        return this.a.get();
    }
}
