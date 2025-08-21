package n1;

import java.util.Iterator;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class k5 implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public int f2916a = -1;

    /* renamed from: b  reason: collision with root package name */
    public boolean f2917b;

    /* renamed from: c  reason: collision with root package name */
    public Iterator f2918c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ f5 f2919d;

    public k5(f5 f5Var) {
        this.f2919d = f5Var;
    }

    public final Iterator a() {
        if (this.f2918c == null) {
            this.f2918c = this.f2919d.f2815c.entrySet().iterator();
        }
        return this.f2918c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f2916a + 1 < this.f2919d.f2814b.size() || (!this.f2919d.f2815c.isEmpty() && a().hasNext())) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        this.f2917b = true;
        int i6 = this.f2916a + 1;
        this.f2916a = i6;
        if (i6 < this.f2919d.f2814b.size()) {
            return this.f2919d.f2814b.get(this.f2916a);
        }
        return (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f2917b) {
            this.f2917b = false;
            f5 f5Var = this.f2919d;
            int i6 = f5.f2812g;
            f5Var.h();
            if (this.f2916a < this.f2919d.f2814b.size()) {
                f5 f5Var2 = this.f2919d;
                int i7 = this.f2916a;
                this.f2916a = i7 - 1;
                f5Var2.f(i7);
                return;
            }
            a().remove();
            return;
        }
        throw new IllegalStateException("remove() was called before next()");
    }
}
