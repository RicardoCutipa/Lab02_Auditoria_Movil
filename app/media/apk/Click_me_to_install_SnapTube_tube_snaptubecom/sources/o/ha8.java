package o;

import com.google.android.exoplayer2.text.Cue;
import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public final class ha8 implements es7 {
    public static final ha8 b = new ha8();
    public final List a;

    public ha8(Cue cue) {
        this.a = Collections.singletonList(cue);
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

    public ha8() {
        this.a = Collections.emptyList();
    }
}
