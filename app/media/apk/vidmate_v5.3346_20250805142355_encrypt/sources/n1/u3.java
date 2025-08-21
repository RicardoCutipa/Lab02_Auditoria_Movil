package n1;

import java.util.Iterator;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class u3<K> implements Iterator<Map.Entry<K, Object>> {

    /* renamed from: a  reason: collision with root package name */
    public Iterator<Map.Entry<K, Object>> f3087a;

    public u3(Iterator<Map.Entry<K, Object>> it) {
        this.f3087a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3087a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        Map.Entry<K, Object> next = this.f3087a.next();
        if (next.getValue() instanceof t3) {
            return new v3(next);
        }
        return next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f3087a.remove();
    }
}
