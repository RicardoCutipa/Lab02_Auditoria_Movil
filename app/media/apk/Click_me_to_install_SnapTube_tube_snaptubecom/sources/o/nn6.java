package o;

import com.mobiuspace.framework.launchconductor.Policy;
import o.jh4;
import rx.c;
import rx.internal.operators.OnSubscribeCreate;
/* loaded from: classes4.dex */
public final class nn6 implements jh4 {
    public static final c.a b(c.a aVar) {
        if (!(aVar instanceof bg5) && !(aVar instanceof OnSubscribeCreate) && !(aVar instanceof xi5)) {
            return new bg5(aVar, ri5.b());
        }
        return aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        xm6.t(new pu2() { // from class: o.mn6
            @Override // o.pu2
            public final Object call(Object obj) {
                c.a b;
                b = nn6.b((c.a) obj);
                return b;
            }
        });
    }

    @Override // o.vg3
    public String tag() {
        return "RxjavaHookTask";
    }

    @Override // o.vg3
    public Policy x() {
        return jh4.a.a(this);
    }
}
