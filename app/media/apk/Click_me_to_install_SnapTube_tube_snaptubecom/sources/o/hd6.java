package o;

import android.content.Context;
import android.content.IntentFilter;
import com.snaptube.premium.receiver.ConnectivityChangedReceiver;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
/* loaded from: classes4.dex */
public final class hd6 {
    public static final a d = new a(null);
    public static volatile hd6 e;
    public final String a = "ReceiverManager";
    public ConnectivityChangedReceiver b;
    public boolean c;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final hd6 a() {
            hd6 hd6Var = hd6.e;
            if (hd6Var == null) {
                synchronized (this) {
                    hd6Var = hd6.e;
                    if (hd6Var == null) {
                        hd6Var = new hd6();
                        hd6.e = hd6Var;
                    }
                }
            }
            return hd6Var;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public final void c(Context context) {
        if (context != null && this.b == null && !this.c) {
            this.b = new ConnectivityChangedReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            intentFilter.addAction("android.net.wifi.supplicant.CONNECTION_CHANGE");
            vc0.a(context, this.b, intentFilter, 2);
            this.c = true;
            ProductionEnv.debugLog(this.a, "register connectivity receiver success.");
        }
    }

    public final void d() {
        try {
            c(GlobalConfig.getAppContext());
        } catch (Exception e2) {
            ProductionEnv.errorLog(this.a, e2);
        }
    }
}
