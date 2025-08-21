package com.snaptube.ads.keeper;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.snaptube.ads.keeper.DaemonConfigurations;
/* loaded from: classes3.dex */
public class a {

    /* renamed from: com.snaptube.ads.keeper.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public class RunnableC0370a implements Runnable {
        public final /* synthetic */ Context a;

        public RunnableC0370a(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Thread.sleep(500L);
                this.a.startService(new Intent(this.a, StubService.class));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void a(Context context) {
        Log.d("DaemonHelper", "init() called with: base = [" + context + "]");
        DaemonCrashInspector.h(context);
        DaemonCrashInspector.f().a();
        DaemonConfigurations.DaemonConfiguration daemonConfiguration = new DaemonConfigurations.DaemonConfiguration(context.getPackageName(), StubService.class.getCanonicalName(), StubReceiver.class.getCanonicalName());
        new DaemonClient(new DaemonConfigurations(daemonConfiguration, new DaemonConfigurations.DaemonConfiguration(context.getPackageName() + ":keeper", KeeperService.class.getCanonicalName(), KeeperReceiver.class.getCanonicalName()))).onAttachBaseContext(context);
        new Thread(new RunnableC0370a(context)).start();
    }
}
