package n1;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class b2 extends a2.a {

    /* renamed from: a  reason: collision with root package name */
    public final p.f f2747a = new p.f();

    @Override // a2.a
    public final void u(Throwable th, Throwable th2) {
        if (th2 != th) {
            p.f fVar = this.f2747a;
            for (Reference poll = ((ReferenceQueue) fVar.f3348c).poll(); poll != null; poll = ((ReferenceQueue) fVar.f3348c).poll()) {
                ((ConcurrentHashMap) fVar.f3347b).remove(poll);
            }
            List list = (List) ((ConcurrentHashMap) fVar.f3347b).get(new c2(th, null));
            if (list == null) {
                list = new Vector(2);
                List list2 = (List) ((ConcurrentHashMap) fVar.f3347b).putIfAbsent(new c2(th, (ReferenceQueue) fVar.f3348c), list);
                if (list2 != null) {
                    list = list2;
                }
            }
            list.add(th2);
            return;
        }
        throw new IllegalArgumentException("Self suppression is not allowed.", th2);
    }
}
