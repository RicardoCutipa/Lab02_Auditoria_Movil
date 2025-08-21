package o;

import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public final class jm7 implements es7 {
    public final List a;
    public final List b;

    public jm7(List list, List list2) {
        this.a = list;
        this.b = list2;
    }

    @Override // o.es7
    public List getCues(long j) {
        int h = ni8.h(this.b, Long.valueOf(j), true, false);
        if (h == -1) {
            return Collections.emptyList();
        }
        return (List) this.a.get(h);
    }

    @Override // o.es7
    public long getEventTime(int i) {
        boolean z;
        boolean z2 = false;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        ju.a(z);
        if (i < this.b.size()) {
            z2 = true;
        }
        ju.a(z2);
        return ((Long) this.b.get(i)).longValue();
    }

    @Override // o.es7
    public int getEventTimeCount() {
        return this.b.size();
    }

    @Override // o.es7
    public int getNextEventTimeIndex(long j) {
        int f = ni8.f(this.b, Long.valueOf(j), false, false);
        if (f >= this.b.size()) {
            return -1;
        }
        return f;
    }
}
