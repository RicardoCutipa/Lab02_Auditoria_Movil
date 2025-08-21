package o;

import java.util.concurrent.Callable;
/* loaded from: classes4.dex */
public class yc5 extends rx.c {
    public Callable b;

    public yc5(Callable callable) {
        super(xm6.h(new ag5(callable)));
        this.b = callable;
    }

    public Object V0() {
        return this.b.call();
    }
}
