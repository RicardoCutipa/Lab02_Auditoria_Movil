package n1;

import java.util.Map;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class v3<K> implements Map.Entry<K, Object> {

    /* renamed from: a  reason: collision with root package name */
    public Map.Entry<K, t3> f3104a;

    public v3() {
        throw null;
    }

    public v3(Map.Entry entry) {
        this.f3104a = entry;
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.f3104a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f3104a.getValue() == null) {
            return null;
        }
        int i6 = t3.f3070c;
        throw new NoSuchMethodError();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof n4) {
            t3 value = this.f3104a.getValue();
            n4 n4Var = value.f3155a;
            value.f3156b = null;
            value.f3155a = (n4) obj;
            return n4Var;
        }
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }
}
