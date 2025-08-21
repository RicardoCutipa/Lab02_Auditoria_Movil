package o;

import android.net.NetworkInfo;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.premium.receiver.ReceiverMonitor;
/* loaded from: classes3.dex */
public class ap8 implements ReceiverMonitor.c {
    public VideoPlayInfo a;
    public NetworkInfo b;

    public ap8(VideoPlayInfo videoPlayInfo) {
        this.a = videoPlayInfo;
    }

    @Override // com.snaptube.premium.receiver.ReceiverMonitor.c
    public void x(NetworkInfo networkInfo) {
        NetworkInfo networkInfo2 = this.b;
        if (networkInfo2 == null) {
            this.b = networkInfo;
        } else if (this.a != null && !z35.D(networkInfo, networkInfo2)) {
            this.a.onNetworkChange();
        }
    }
}
