package o;
/* loaded from: classes2.dex */
public class uz0 implements com.google.android.exoplayer2.source.n {
    public final com.google.android.exoplayer2.source.n[] a;

    public uz0(com.google.android.exoplayer2.source.n[] nVarArr) {
        this.a = nVarArr;
    }

    @Override // com.google.android.exoplayer2.source.n
    public boolean continueLoading(long j) {
        com.google.android.exoplayer2.source.n[] nVarArr;
        boolean z;
        boolean z2;
        boolean z3 = false;
        do {
            long nextLoadPositionUs = getNextLoadPositionUs();
            if (nextLoadPositionUs == Long.MIN_VALUE) {
                break;
            }
            z = false;
            for (com.google.android.exoplayer2.source.n nVar : this.a) {
                long nextLoadPositionUs2 = nVar.getNextLoadPositionUs();
                if (nextLoadPositionUs2 != Long.MIN_VALUE && nextLoadPositionUs2 <= j) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (nextLoadPositionUs2 == nextLoadPositionUs || z2) {
                    z |= nVar.continueLoading(j);
                }
            }
            z3 |= z;
        } while (z);
        return z3;
    }

    @Override // com.google.android.exoplayer2.source.n
    public final long getBufferedPositionUs() {
        long j = Long.MAX_VALUE;
        for (com.google.android.exoplayer2.source.n nVar : this.a) {
            long bufferedPositionUs = nVar.getBufferedPositionUs();
            if (bufferedPositionUs != Long.MIN_VALUE) {
                j = Math.min(j, bufferedPositionUs);
            }
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.n
    public final long getNextLoadPositionUs() {
        long j = Long.MAX_VALUE;
        for (com.google.android.exoplayer2.source.n nVar : this.a) {
            long nextLoadPositionUs = nVar.getNextLoadPositionUs();
            if (nextLoadPositionUs != Long.MIN_VALUE) {
                j = Math.min(j, nextLoadPositionUs);
            }
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.n
    public boolean isLoading() {
        for (com.google.android.exoplayer2.source.n nVar : this.a) {
            if (nVar.isLoading()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.n
    public final void reevaluateBuffer(long j) {
        for (com.google.android.exoplayer2.source.n nVar : this.a) {
            nVar.reevaluateBuffer(j);
        }
    }
}
