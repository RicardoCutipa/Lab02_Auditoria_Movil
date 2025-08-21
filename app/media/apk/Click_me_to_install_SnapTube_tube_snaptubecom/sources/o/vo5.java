package o;

import java.util.List;
/* loaded from: classes2.dex */
public final class vo5 implements es7 {
    public final List a;

    public vo5(List list) {
        this.a = list;
    }

    @Override // o.es7
    public List getCues(long j) {
        return this.a;
    }

    @Override // o.es7
    public long getEventTime(int i) {
        return 0L;
    }

    @Override // o.es7
    public int getEventTimeCount() {
        return 1;
    }

    @Override // o.es7
    public int getNextEventTimeIndex(long j) {
        return -1;
    }
}
