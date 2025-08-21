package com.snaptube.premium.system;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.snaptube.premium.system.ScreenStatusManager;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import o.cr3;
import o.vc0;
/* loaded from: classes4.dex */
public final class ScreenStatusManager {
    public static final ScreenStatusManager a = new ScreenStatusManager();
    public static final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public static boolean c;
    public static final IntentFilter d;
    public static final ScreenStatusManager$receiver$1 e;

    /* loaded from: classes4.dex */
    public interface a {
        void a();

        void b();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.snaptube.premium.system.ScreenStatusManager$receiver$1] */
    static {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        d = intentFilter;
        e = new BroadcastReceiver() { // from class: com.snaptube.premium.system.ScreenStatusManager$receiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                String action;
                CopyOnWriteArrayList copyOnWriteArrayList;
                CopyOnWriteArrayList copyOnWriteArrayList2;
                if (context != null && intent != null && intent.getAction() != null && (action = intent.getAction()) != null) {
                    int hashCode = action.hashCode();
                    if (hashCode != -2128145023) {
                        if (hashCode == -1454123155 && action.equals("android.intent.action.SCREEN_ON")) {
                            copyOnWriteArrayList2 = ScreenStatusManager.b;
                            Iterator it2 = copyOnWriteArrayList2.iterator();
                            while (it2.hasNext()) {
                                ProductionEnv.d("ScreenStatusManager", "onReceive ACTION_SCREEN_ON");
                                ((ScreenStatusManager.a) it2.next()).a();
                            }
                        }
                    } else if (action.equals("android.intent.action.SCREEN_OFF")) {
                        copyOnWriteArrayList = ScreenStatusManager.b;
                        Iterator it3 = copyOnWriteArrayList.iterator();
                        while (it3.hasNext()) {
                            ProductionEnv.d("ScreenStatusManager", "onReceive ACTION_SCREEN_OFF");
                            ((ScreenStatusManager.a) it3.next()).b();
                        }
                    }
                }
            }
        };
    }

    public static final void b(a aVar) {
        cr3.f(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        a.c();
        b.add(aVar);
    }

    public static final void d(a aVar) {
        cr3.f(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        CopyOnWriteArrayList copyOnWriteArrayList = b;
        copyOnWriteArrayList.remove(aVar);
        if (copyOnWriteArrayList.size() == 0) {
            a.e();
        }
    }

    public final void c() {
        if (c) {
            return;
        }
        vc0.a(GlobalConfig.getAppContext(), e, d, 2);
        c = true;
    }

    public final void e() {
        if (!c) {
            return;
        }
        GlobalConfig.getAppContext().unregisterReceiver(e);
        c = false;
    }
}
