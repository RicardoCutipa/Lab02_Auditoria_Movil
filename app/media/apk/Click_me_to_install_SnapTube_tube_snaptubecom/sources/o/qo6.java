package o;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.FileDataSource;
import java.io.EOFException;
import java.io.IOException;
/* loaded from: classes3.dex */
public class qo6 extends v20 {
    public wa3 e;
    public Uri f;
    public long g;
    public boolean h;

    public qo6() {
        super(false);
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public long a(DataSpec dataSpec) {
        try {
            this.f = dataSpec.a;
            e(dataSpec);
            wa3 b = a46.b(dataSpec.a.getPath());
            this.e = b;
            b.seek(dataSpec.f);
            long j = dataSpec.g;
            if (j == -1) {
                j = this.e.length() - dataSpec.f;
            }
            this.g = j;
            if (j >= 0) {
                this.h = true;
                f(dataSpec);
                return this.g;
            }
            throw new EOFException();
        } catch (IOException e) {
            throw new FileDataSource.FileDataSourceException(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void close() {
        this.f = null;
        try {
            wa3 wa3Var = this.e;
            if (wa3Var != null) {
                wa3Var.close();
            }
        } finally {
            this.e = null;
            if (this.h) {
                this.h = false;
                d();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public Uri getUri() {
        return this.f;
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.g;
        if (j == 0) {
            return -1;
        }
        try {
            int read = this.e.read(bArr, i, (int) Math.min(j, i2));
            if (read > 0) {
                this.g -= read;
                c(read);
            }
            return read;
        } catch (IOException e) {
            e.printStackTrace();
            return -1;
        }
    }

    public qo6(r78 r78Var) {
        this();
        if (r78Var != null) {
            b(r78Var);
        }
    }
}
