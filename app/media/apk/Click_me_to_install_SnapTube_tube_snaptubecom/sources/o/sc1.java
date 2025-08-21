package o;

import com.google.android.exoplayer2.upstream.DataSpec;
/* loaded from: classes2.dex */
public interface sc1 {

    /* loaded from: classes2.dex */
    public interface a {
        sc1 createDataSink();
    }

    void a(DataSpec dataSpec);

    void close();

    void write(byte[] bArr, int i, int i2);
}
