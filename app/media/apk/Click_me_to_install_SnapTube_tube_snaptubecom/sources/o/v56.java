package o;

import com.mbridge.msdk.playercommon.exoplayer2.C;
/* loaded from: classes3.dex */
public final class v56 {
    public static final v56 a = new v56();

    public static /* synthetic */ long b(v56 v56Var, long j, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 1000;
        }
        return v56Var.a(j, i, i2);
    }

    public static /* synthetic */ int d(v56 v56Var, long j, long j2, int i, int i2, Object obj) {
        int i3;
        if ((i2 & 4) != 0) {
            i3 = 1000;
        } else {
            i3 = i;
        }
        return v56Var.c(j, j2, i3);
    }

    public final long a(long j, int i, int i2) {
        if (j == C.TIME_UNSET || j < 0) {
            return 0L;
        }
        return (j * i) / i2;
    }

    public final int c(long j, long j2, int i) {
        if (j != C.TIME_UNSET && j > 0) {
            return (int) ((j2 * i) / j);
        }
        return 0;
    }
}
