package o;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import o.je2;
/* loaded from: classes4.dex */
public class je2 {

    /* loaded from: classes4.dex */
    public class a implements OnCompleteListener {
        public static /* synthetic */ void b(Task task) {
            if (!task.isSuccessful()) {
                ProductionEnv.d("FcmInstanceIdService", "Fetching FCM registration token failed" + task.getException());
                return;
            }
            String str = (String) task.getResult();
            String fcmToken = GlobalConfig.getFcmToken();
            ProductionEnv.d("FcmInstanceIdService", "newToken:" + str);
            if (fcmToken != null && TextUtils.equals(fcmToken, str)) {
                return;
            }
            bo6.K().d(str);
            oe2.c().e();
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public void onComplete(final Task task) {
            fo6.a(new Runnable() { // from class: o.ie2
                @Override // java.lang.Runnable
                public final void run() {
                    je2.a.b(Task.this);
                }
            });
        }
    }

    public static int a(Context context) {
        try {
            return GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    public static void b() {
        FirebaseMessaging.m().p().addOnCompleteListener(new a());
    }

    public static boolean c() {
        if (a(PhoenixApplication.y()) == 0) {
            return true;
        }
        return false;
    }
}
