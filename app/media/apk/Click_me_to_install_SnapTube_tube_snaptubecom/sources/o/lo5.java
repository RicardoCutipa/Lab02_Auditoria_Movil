package o;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import androidx.fragment.app.Fragment;
import com.snaptube.permission.PermissionHelper;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.notification.STNotification;
import com.snaptube.premium.vault.LockManager;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.base.utils.ThreadPool;
import com.wandoujia.download.storage.DownloadRootDirStore;
import o.lo5;
/* loaded from: classes4.dex */
public class lo5 {
    public static lo5 a = new lo5();

    public static lo5 a() {
        return a;
    }

    public static void b(Context context) {
        String str;
        if (context != null && eo5.c()) {
            boolean j4 = Config.j4();
            if (Build.VERSION.SDK_INT >= 26) {
                if (j4 && STNotification.PUSH.isChannelEnabled()) {
                    j4 = true;
                } else {
                    j4 = false;
                }
            }
            if (j4) {
                str = "permission_granted";
            } else {
                str = "permission_denied";
            }
            jo5.a(str, "push_permission", "Settings", eo5.a());
            eo5.b(false, null);
        }
    }

    public static void d(Context context, String str) {
        Activity d;
        if (context instanceof Activity) {
            d = (Activity) context;
        } else {
            d = g6.d();
        }
        PermissionHelper.a.h(d, str, new a());
    }

    public void c(Activity activity, String str) {
        PermissionHelper.a.h(activity, str, new a());
    }

    public void e(Activity activity, com.snaptube.permission.a aVar) {
        PermissionHelper.a.i(activity, aVar, new a());
    }

    public void f(Fragment fragment, com.snaptube.permission.a aVar) {
        PermissionHelper.a.j(fragment, aVar, new a());
    }

    /* loaded from: classes4.dex */
    public static class a implements PermissionHelper.a {
        public static /* synthetic */ void d() {
            ap7.n().y();
            DownloadRootDirStore.a.z();
        }

        @Override // com.snaptube.permission.PermissionHelper.a
        public void b() {
            di2.m(Config.K());
            RxBus.d().f(1113);
            LockManager.a.w();
            ThreadPool.a(new Runnable() { // from class: o.ko5
                @Override // java.lang.Runnable
                public final void run() {
                    lo5.a.d();
                }
            });
        }

        @Override // com.snaptube.permission.PermissionHelper.a
        public void a() {
        }
    }
}
