package o;

import com.wandoujia.base.utils.RxBus;
import java.util.Arrays;
/* loaded from: classes3.dex */
public abstract class ib7 implements mo5 {
    @Override // o.mo5
    public void a() {
        d();
    }

    @Override // o.mo5
    public void b(Throwable th) {
        d();
    }

    @Override // o.mo5
    public void c(String[] strArr) {
        d();
        RxBus.d().i(new RxBus.d(1250, Arrays.asList(strArr)));
    }

    public abstract void d();
}
