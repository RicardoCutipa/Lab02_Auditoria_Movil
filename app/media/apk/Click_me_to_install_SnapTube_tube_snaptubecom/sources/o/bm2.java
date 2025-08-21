package o;

import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
/* loaded from: classes2.dex */
public class bm2 {
    public final long a;
    public final long b;

    /* loaded from: classes2.dex */
    public static class b {
        public long a = 60;
        public long b = ConfigFetchHandler.j;

        public bm2 c() {
            return new bm2(this);
        }

        public b d(long j) {
            if (j >= 0) {
                this.a = j;
                return this;
            }
            throw new IllegalArgumentException(String.format("Fetch connection timeout has to be a non-negative number. %d is an invalid argument", Long.valueOf(j)));
        }

        public b e(long j) {
            if (j >= 0) {
                this.b = j;
                return this;
            }
            throw new IllegalArgumentException("Minimum interval between fetches has to be a non-negative number. " + j + " is an invalid argument");
        }
    }

    public bm2(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
    }
}
