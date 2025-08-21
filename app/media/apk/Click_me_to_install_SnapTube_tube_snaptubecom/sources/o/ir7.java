package o;

import com.google.android.exoplayer2.text.Cue;
import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public final class ir7 implements es7 {
    public final Cue[] a;
    public final long[] b;

    public ir7(Cue[] cueArr, long[] jArr) {
        this.a = cueArr;
        this.b = jArr;
    }

    @Override // o.es7
    public List getCues(long j) {
        Cue cue;
        int i = ni8.i(this.b, j, true, false);
        if (i != -1 && (cue = this.a[i]) != Cue.f217o) {
            return Collections.singletonList(cue);
        }
        return Collections.emptyList();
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
        if (i < this.b.length) {
            z2 = true;
        }
        ju.a(z2);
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
