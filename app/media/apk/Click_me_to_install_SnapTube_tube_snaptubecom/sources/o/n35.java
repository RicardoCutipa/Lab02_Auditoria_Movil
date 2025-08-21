package o;

import android.content.Context;
import android.net.ConnectivityManager;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
/* loaded from: classes.dex */
public interface n35 {
    public static final a a = a.a;

    /* loaded from: classes.dex */
    public static final class a {
        public static final /* synthetic */ a a = new a();

        public final n35 a(Context context, boolean z, b bVar, hb4 hb4Var) {
            cr3.f(context, "context");
            cr3.f(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            if (!z) {
                return s22.b;
            }
            ConnectivityManager connectivityManager = (ConnectivityManager) ContextCompat.getSystemService(context, ConnectivityManager.class);
            if (connectivityManager != null && ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                try {
                    return new p35(connectivityManager, bVar);
                } catch (Exception e) {
                    if (hb4Var != null) {
                        j.a(hb4Var, "NetworkObserver", new RuntimeException("Failed to register network observer.", e));
                    }
                    return s22.b;
                }
            }
            if (hb4Var != null && hb4Var.b() <= 5) {
                hb4Var.a("NetworkObserver", 5, "Unable to register network observer.", null);
            }
            return s22.b;
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(boolean z);
    }

    boolean a();

    void shutdown();
}
