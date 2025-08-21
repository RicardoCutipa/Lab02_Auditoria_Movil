package o;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.snaptube.premium.receiver.ReceiverMonitor;
/* loaded from: classes4.dex */
public class l35 implements k35 {
    public volatile boolean a = false;
    public volatile String b = "none";
    public ReceiverMonitor.c c;

    /* loaded from: classes4.dex */
    public class a implements ReceiverMonitor.c {
        public a() {
        }

        @Override // com.snaptube.premium.receiver.ReceiverMonitor.c
        public void x(NetworkInfo networkInfo) {
            if (networkInfo == null || !networkInfo.isConnected()) {
                l35.this.a = false;
                l35.this.b = "none";
                return;
            }
            l35.this.a = true;
            l35.this.b = networkInfo.getTypeName();
        }
    }

    public l35(Context context) {
        d(context);
    }

    @Override // o.k35
    public String a() {
        return this.b;
    }

    public final void d(Context context) {
        this.c = new a();
        ReceiverMonitor.d().c(this.c);
        try {
            ReceiverMonitor.d().h(((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo());
        } catch (Exception unused) {
        }
    }

    @Override // o.k35
    public boolean isConnected() {
        return this.a;
    }
}
