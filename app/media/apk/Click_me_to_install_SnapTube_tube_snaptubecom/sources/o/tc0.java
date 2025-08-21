package o;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.ads.infomobi.receiver.ReceiverDelegate;
import com.snaptube.ads.selfbuild.request.verify.AppInstalledReceiver;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.clean.CleanReceiver;
import com.snaptube.premium.configs.Config;
import o.sz;
/* loaded from: classes4.dex */
public final class tc0 implements sz {
    public final void a() {
        hd6.d.a().d();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
        Context y = PhoenixApplication.y();
        vc0.a(y, new CleanReceiver(), intentFilter, 2);
        if (Config.W2()) {
            IntentFilter intentFilter2 = new IntentFilter();
            intentFilter2.addAction("android.intent.action.PACKAGE_ADDED");
            intentFilter2.addAction("android.intent.action.PACKAGE_FIRST_LAUNCH");
            intentFilter2.addAction("android.intent.action.PACKAGE_REPLACED");
            intentFilter2.addAction("android.intent.action.PACKAGE_REMOVED");
            intentFilter2.addDataScheme("package");
            vc0.a(y, new AppInstalledReceiver(), intentFilter2, 2);
        }
        cr3.e(y, "appContext");
        b(y);
    }

    public final void b(Context context) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addDataScheme("package");
        vc0.a(PhoenixApplication.y(), new ReceiverDelegate(), intentFilter, 2);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("android.intent.action.USER_PRESENT");
        intentFilter2.addAction("android.intent.action.ACTION_POWER_CONNECTED");
        intentFilter2.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        vc0.a(PhoenixApplication.y(), new ReceiverDelegate(), intentFilter2, 2);
    }

    @Override // java.lang.Runnable
    public void run() {
        a();
    }

    @Override // o.vg3
    public String tag() {
        return "BroadcastInitTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
