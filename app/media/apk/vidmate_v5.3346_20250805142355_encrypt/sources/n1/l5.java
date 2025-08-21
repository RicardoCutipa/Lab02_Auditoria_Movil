package n1;

import java.util.Map;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class l5 implements Comparable, Map.Entry {

    /* renamed from: a  reason: collision with root package name */
    public final Comparable f2930a;

    /* renamed from: b  reason: collision with root package name */
    public Object f2931b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ f5 f2932c;

    public l5(f5 f5Var, Comparable comparable, Object obj) {
        this.f2932c = f5Var;
        this.f2930a = comparable;
        this.f2931b = obj;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return this.f2930a.compareTo(((l5) obj).f2930a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean equals;
        boolean equals2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Comparable comparable = this.f2930a;
        Object key = entry.getKey();
        if (comparable == null) {
            if (key == null) {
                equals = true;
            } else {
                equals = false;
            }
        } else {
            equals = comparable.equals(key);
        }
        if (equals) {
            Object obj2 = this.f2931b;
            Object value = entry.getValue();
            if (obj2 == null) {
                if (value == null) {
                    equals2 = true;
                } else {
                    equals2 = false;
                }
            } else {
                equals2 = obj2.equals(value);
            }
            if (equals2) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f2930a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f2931b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        int hashCode;
        Comparable comparable = this.f2930a;
        int i6 = 0;
        if (comparable == null) {
            hashCode = 0;
        } else {
            hashCode = comparable.hashCode();
        }
        Object obj = this.f2931b;
        if (obj != null) {
            i6 = obj.hashCode();
        }
        return hashCode ^ i6;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        f5 f5Var = this.f2932c;
        int i6 = f5.f2812g;
        f5Var.h();
        Object obj2 = this.f2931b;
        this.f2931b = obj;
        return obj2;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f2930a);
        String valueOf2 = String.valueOf(this.f2931b);
        StringBuilder sb = new StringBuilder(valueOf2.length() + valueOf.length() + 1);
        sb.append(valueOf);
        sb.append("=");
        sb.append(valueOf2);
        return sb.toString();
    }
}
