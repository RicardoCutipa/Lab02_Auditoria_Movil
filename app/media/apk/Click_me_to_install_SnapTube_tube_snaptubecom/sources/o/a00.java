package o;

import android.os.Handler;
/* loaded from: classes2.dex */
public interface a00 {

    /* loaded from: classes2.dex */
    public interface a {
        void onBandwidthSample(int i, long j, long j2);
    }

    void a(Handler handler, a aVar);

    void c(a aVar);

    r78 d();

    long getBitrateEstimate();
}
