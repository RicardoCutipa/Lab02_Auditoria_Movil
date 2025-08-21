package o;

import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public final class xv4 implements es7 {
    public final List a;

    public xv4(List list) {
        this.a = Collections.unmodifiableList(list);
    }

    @Override // o.es7
    public List getCues(long j) {
        if (j >= 0) {
            return this.a;
        }
        return Collections.emptyList();
    }

    @Override // o.es7
    public long getEventTime(int i) {
        boolean z;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        ju.a(z);
        return 0L;
    }

    @Override // o.es7
    public int getEventTimeCount() {
        return 1;
    }

    @Override // o.es7
    public int getNextEventTimeIndex(long j) {
        if (j < 0) {
            return 0;
        }
        return -1;
    }
}
