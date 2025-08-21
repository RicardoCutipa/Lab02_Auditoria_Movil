package m1;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
/* compiled from: com.google.firebase:firebase-iid@@20.1.6 */
/* loaded from: classes.dex */
public final class g extends a2.a {

    /* renamed from: a  reason: collision with root package name */
    public final s.a f2474a = new s.a();

    @Override // a2.a
    public final void u(Throwable th, Throwable th2) {
        if (th2 != th) {
            s.a aVar = this.f2474a;
            for (Reference poll = ((ReferenceQueue) aVar.f4326b).poll(); poll != null; poll = ((ReferenceQueue) aVar.f4326b).poll()) {
                ((ConcurrentHashMap) aVar.f4325a).remove(poll);
            }
            List list = (List) ((ConcurrentHashMap) aVar.f4325a).get(new h(th, null));
            if (list == null) {
                list = new Vector(2);
                List list2 = (List) ((ConcurrentHashMap) aVar.f4325a).putIfAbsent(new h(th, (ReferenceQueue) aVar.f4326b), list);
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
