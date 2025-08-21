package d;

import d.e;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
/* compiled from: ArrayMap.java */
/* loaded from: classes.dex */
public final class b<K, V> extends f<K, V> implements Map<K, V> {

    /* renamed from: h  reason: collision with root package name */
    public a f1082h;

    public b() {
    }

    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.f1082h == null) {
            this.f1082h = new a(this);
        }
        a aVar = this.f1082h;
        if (aVar.f1093a == null) {
            aVar.f1093a = new e.b();
        }
        return aVar.f1093a;
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        if (this.f1082h == null) {
            this.f1082h = new a(this);
        }
        a aVar = this.f1082h;
        if (aVar.f1094b == null) {
            aVar.f1094b = new e.c();
        }
        return aVar.f1094b;
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        b(map.size() + this.f1112c);
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        if (this.f1082h == null) {
            this.f1082h = new a(this);
        }
        a aVar = this.f1082h;
        if (aVar.f1095c == null) {
            aVar.f1095c = new e.C0016e();
        }
        return aVar.f1095c;
    }

    public b(int i6) {
        super(i6);
    }
}
