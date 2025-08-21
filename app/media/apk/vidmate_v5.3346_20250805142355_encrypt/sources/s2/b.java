package s2;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
/* compiled from: DefaultUserAgentPublisher.java */
/* loaded from: classes.dex */
public final class b implements g {

    /* renamed from: a  reason: collision with root package name */
    public final String f4401a;

    /* renamed from: b  reason: collision with root package name */
    public final c f4402b;

    public b(Set<d> set, c cVar) {
        this.f4401a = b(set);
        this.f4402b = cVar;
    }

    public static String b(Set<d> set) {
        StringBuilder sb = new StringBuilder();
        Iterator<d> it = set.iterator();
        while (it.hasNext()) {
            d next = it.next();
            sb.append(next.a());
            sb.append('/');
            sb.append(next.b());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    @Override // s2.g
    public final String a() {
        Set unmodifiableSet;
        Set unmodifiableSet2;
        c cVar = this.f4402b;
        synchronized (cVar.f4404a) {
            unmodifiableSet = Collections.unmodifiableSet(cVar.f4404a);
        }
        if (unmodifiableSet.isEmpty()) {
            return this.f4401a;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4401a);
        sb.append(' ');
        c cVar2 = this.f4402b;
        synchronized (cVar2.f4404a) {
            unmodifiableSet2 = Collections.unmodifiableSet(cVar2.f4404a);
        }
        sb.append(b(unmodifiableSet2));
        return sb.toString();
    }
}
