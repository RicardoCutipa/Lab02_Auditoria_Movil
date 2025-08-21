package n1;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public class f5<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ int f2812g = 0;

    /* renamed from: a  reason: collision with root package name */
    public final int f2813a;

    /* renamed from: d  reason: collision with root package name */
    public boolean f2816d;
    public volatile n5 e;

    /* renamed from: b  reason: collision with root package name */
    public List<l5> f2814b = Collections.emptyList();

    /* renamed from: c  reason: collision with root package name */
    public Map<K, V> f2815c = Collections.emptyMap();

    /* renamed from: f  reason: collision with root package name */
    public Map<K, V> f2817f = Collections.emptyMap();

    public f5(int i6) {
        this.f2813a = i6;
    }

    public final int a(K k6) {
        int size = this.f2814b.size() - 1;
        if (size >= 0) {
            int compareTo = k6.compareTo(this.f2814b.get(size).f2930a);
            if (compareTo > 0) {
                return -(size + 2);
            }
            if (compareTo == 0) {
                return size;
            }
        }
        int i6 = 0;
        while (i6 <= size) {
            int i7 = (i6 + size) / 2;
            int compareTo2 = k6.compareTo(this.f2814b.get(i7).f2930a);
            if (compareTo2 < 0) {
                size = i7 - 1;
            } else if (compareTo2 > 0) {
                i6 = i7 + 1;
            } else {
                return i7;
            }
        }
        return -(i6 + 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: b */
    public final V put(K k6, V v5) {
        h();
        int a6 = a(k6);
        if (a6 >= 0) {
            return (V) this.f2814b.get(a6).setValue(v5);
        }
        h();
        if (this.f2814b.isEmpty() && !(this.f2814b instanceof ArrayList)) {
            this.f2814b = new ArrayList(this.f2813a);
        }
        int i6 = -(a6 + 1);
        if (i6 >= this.f2813a) {
            return i().put(k6, v5);
        }
        int size = this.f2814b.size();
        int i7 = this.f2813a;
        if (size == i7) {
            l5 remove = this.f2814b.remove(i7 - 1);
            i().put((K) remove.f2930a, (V) remove.f2931b);
        }
        this.f2814b.add(i6, new l5(this, k6, v5));
        return null;
    }

    public void c() {
        Map<K, V> unmodifiableMap;
        Map<K, V> unmodifiableMap2;
        if (!this.f2816d) {
            if (this.f2815c.isEmpty()) {
                unmodifiableMap = Collections.emptyMap();
            } else {
                unmodifiableMap = Collections.unmodifiableMap(this.f2815c);
            }
            this.f2815c = unmodifiableMap;
            if (this.f2817f.isEmpty()) {
                unmodifiableMap2 = Collections.emptyMap();
            } else {
                unmodifiableMap2 = Collections.unmodifiableMap(this.f2817f);
            }
            this.f2817f = unmodifiableMap2;
            this.f2816d = true;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        h();
        if (!this.f2814b.isEmpty()) {
            this.f2814b.clear();
        }
        if (!this.f2815c.isEmpty()) {
            this.f2815c.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        if (a(comparable) < 0 && !this.f2815c.containsKey(comparable)) {
            return false;
        }
        return true;
    }

    public final Map.Entry<K, V> d(int i6) {
        return this.f2814b.get(i6);
    }

    public final int e() {
        return this.f2814b.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.e == null) {
            this.e = new n5(this);
        }
        return this.e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f5)) {
            return super.equals(obj);
        }
        f5 f5Var = (f5) obj;
        int size = size();
        if (size != f5Var.size()) {
            return false;
        }
        int e = e();
        if (e != f5Var.e()) {
            return entrySet().equals(f5Var.entrySet());
        }
        for (int i6 = 0; i6 < e; i6++) {
            if (!d(i6).equals(f5Var.d(i6))) {
                return false;
            }
        }
        if (e == size) {
            return true;
        }
        return this.f2815c.equals(f5Var.f2815c);
    }

    public final V f(int i6) {
        h();
        V v5 = (V) this.f2814b.remove(i6).f2931b;
        if (!this.f2815c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = i().entrySet().iterator();
            List<l5> list = this.f2814b;
            Map.Entry<K, V> next = it.next();
            list.add(new l5(this, next.getKey(), next.getValue()));
            it.remove();
        }
        return v5;
    }

    public final Iterable<Map.Entry<K, V>> g() {
        if (this.f2815c.isEmpty()) {
            return c1.a.f361j;
        }
        return this.f2815c.entrySet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int a6 = a(comparable);
        if (a6 >= 0) {
            return (V) this.f2814b.get(a6).f2931b;
        }
        return this.f2815c.get(comparable);
    }

    public final void h() {
        if (!this.f2816d) {
            return;
        }
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int e = e();
        int i6 = 0;
        for (int i7 = 0; i7 < e; i7++) {
            i6 += this.f2814b.get(i7).hashCode();
        }
        if (this.f2815c.size() > 0) {
            return i6 + this.f2815c.hashCode();
        }
        return i6;
    }

    public final SortedMap<K, V> i() {
        h();
        if (this.f2815c.isEmpty() && !(this.f2815c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f2815c = treeMap;
            this.f2817f = treeMap.descendingMap();
        }
        return (SortedMap) this.f2815c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        h();
        Comparable comparable = (Comparable) obj;
        int a6 = a(comparable);
        if (a6 >= 0) {
            return (V) f(a6);
        }
        if (this.f2815c.isEmpty()) {
            return null;
        }
        return this.f2815c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f2815c.size() + this.f2814b.size();
    }
}
