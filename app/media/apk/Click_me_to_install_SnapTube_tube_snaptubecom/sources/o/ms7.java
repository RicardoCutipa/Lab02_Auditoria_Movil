package o;

import java.util.List;
/* loaded from: classes2.dex */
public abstract class ms7 extends yj5 implements es7 {
    public es7 d;
    public long e;

    @Override // o.rd0
    public void b() {
        super.b();
        this.d = null;
    }

    @Override // o.es7
    public List getCues(long j) {
        return ((es7) ju.e(this.d)).getCues(j - this.e);
    }

    @Override // o.es7
    public long getEventTime(int i) {
        return ((es7) ju.e(this.d)).getEventTime(i) + this.e;
    }

    @Override // o.es7
    public int getEventTimeCount() {
        return ((es7) ju.e(this.d)).getEventTimeCount();
    }

    @Override // o.es7
    public int getNextEventTimeIndex(long j) {
        return ((es7) ju.e(this.d)).getNextEventTimeIndex(j - this.e);
    }

    @Override // o.yj5
    public abstract void k();

    public void l(long j, es7 es7Var, long j2) {
        this.b = j;
        this.d = es7Var;
        if (j2 != Long.MAX_VALUE) {
            j = j2;
        }
        this.e = j;
    }
}
