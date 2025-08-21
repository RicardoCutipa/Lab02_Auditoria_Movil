package o;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSpec;
import java.util.Map;
/* loaded from: classes2.dex */
public final class dz7 implements com.google.android.exoplayer2.upstream.a {
    public final com.google.android.exoplayer2.upstream.a a;
    public final sc1 b;
    public boolean c;
    public long d;

    public dz7(com.google.android.exoplayer2.upstream.a aVar, sc1 sc1Var) {
        this.a = (com.google.android.exoplayer2.upstream.a) ju.e(aVar);
        this.b = (sc1) ju.e(sc1Var);
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public long a(DataSpec dataSpec) {
        long a = this.a.a(dataSpec);
        this.d = a;
        if (a == 0) {
            return 0L;
        }
        if (dataSpec.g == -1 && a != -1) {
            dataSpec = dataSpec.f(0L, a);
        }
        this.c = true;
        this.b.a(dataSpec);
        return this.d;
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void b(r78 r78Var) {
        this.a.b(r78Var);
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void close() {
        try {
            this.a.close();
        } finally {
            if (this.c) {
                this.c = false;
                this.b.close();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public Uri getUri() {
        return this.a.getUri();
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public int read(byte[] bArr, int i, int i2) {
        if (this.d == 0) {
            return -1;
        }
        int read = this.a.read(bArr, i, i2);
        if (read > 0) {
            this.b.write(bArr, i, read);
            long j = this.d;
            if (j != -1) {
                this.d = j - read;
            }
        }
        return read;
    }
}
