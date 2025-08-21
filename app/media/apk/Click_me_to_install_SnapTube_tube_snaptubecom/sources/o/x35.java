package o;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.wandoujia.download.listener.NetworkStatusStub;
/* loaded from: classes3.dex */
public class x35 implements NetworkStatusStub {
    public Context a;

    public x35(Context context) {
        this.a = context;
    }

    @Override // com.wandoujia.download.listener.NetworkStatusStub
    public NetworkStatusStub.NetworkStatus a() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.a.getApplicationContext().getSystemService("connectivity");
        if (connectivityManager == null) {
            return NetworkStatusStub.NetworkStatus.NETWORK_NO_CONNECTION;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return NetworkStatusStub.NetworkStatus.NETWORK_NO_CONNECTION;
        }
        if (activeNetworkInfo.getType() == 0) {
            return NetworkStatusStub.NetworkStatus.NETWORK_MOBILE_CONNECTED;
        }
        if (activeNetworkInfo.getType() == 1) {
            if (z35.j(this.a)) {
                return NetworkStatusStub.NetworkStatus.NETWORK_MOBILE_CONNECTED;
            }
            return NetworkStatusStub.NetworkStatus.NETWORK_WIFI_CONNECTED;
        }
        return NetworkStatusStub.NetworkStatus.NETWORK_NO_CONNECTION;
    }
}
