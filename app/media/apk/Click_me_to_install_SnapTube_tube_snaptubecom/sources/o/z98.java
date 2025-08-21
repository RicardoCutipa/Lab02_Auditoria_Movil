package o;

import java.util.Collections;
import java.util.List;
import java.util.Map;
/* loaded from: classes2.dex */
public final class z98 implements es7 {
    public final w98 a;
    public final long[] b;
    public final Map c;
    public final Map d;
    public final Map e;

    public z98(w98 w98Var, Map map, Map map2, Map map3) {
        Map emptyMap;
        this.a = w98Var;
        this.d = map2;
        this.e = map3;
        if (map != null) {
            emptyMap = Collections.unmodifiableMap(map);
        } else {
            emptyMap = Collections.emptyMap();
        }
        this.c = emptyMap;
        this.b = w98Var.j();
    }

    @Override // o.es7
    public List getCues(long j) {
        return this.a.h(j, this.c, this.d, this.e);
    }

    @Override // o.es7
    public long getEventTime(int i) {
        return this.b[i];
    }

    @Override // o.es7
    public int getEventTimeCount() {
        return this.b.length;
    }

    @Override // o.es7
    public int getNextEventTimeIndex(long j) {
        int g = ni8.g(this.b, j, false, false);
        if (g >= this.b.length) {
            return -1;
        }
        return g;
    }
}
