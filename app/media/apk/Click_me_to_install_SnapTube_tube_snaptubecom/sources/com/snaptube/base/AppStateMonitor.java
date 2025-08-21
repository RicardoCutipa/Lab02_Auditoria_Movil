package com.snaptube.base;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.nf1;
import o.vc0;
import o.w83;
import o.wq7;
/* loaded from: classes3.dex */
public final class AppStateMonitor {
    public static final a d = new a(null);
    public static volatile AppStateMonitor e;
    public final Context a;
    public final BroadcastReceiver b;
    public final List c;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final AppStateMonitor a(Context context) {
            cr3.f(context, "context");
            AppStateMonitor appStateMonitor = AppStateMonitor.e;
            if (appStateMonitor == null) {
                synchronized (this) {
                    appStateMonitor = AppStateMonitor.e;
                    if (appStateMonitor == null) {
                        Context applicationContext = context.getApplicationContext();
                        cr3.e(applicationContext, "context.applicationContext");
                        appStateMonitor = new AppStateMonitor(applicationContext, null);
                        AppStateMonitor.e = appStateMonitor;
                    }
                }
            }
            return appStateMonitor;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public /* synthetic */ AppStateMonitor(Context context, nf1 nf1Var) {
        this(context);
    }

    public final void d(w83 w83Var) {
        cr3.f(w83Var, "callback");
        this.c.add(w83Var);
    }

    public final void e(Intent intent) {
        String dataString;
        String G;
        String obj;
        String action = intent.getAction();
        if (action == null || (dataString = intent.getDataString()) == null || (G = wq7.G(dataString, "package:", "", false, 4, null)) == null || (obj = StringsKt__StringsKt.a1(G).toString()) == null || wq7.A(obj)) {
            return;
        }
        if (cr3.a("android.intent.action.PACKAGE_REMOVED", action) && !intent.getBooleanExtra("android.intent.extra.REPLACING", false)) {
            for (w83 w83Var : this.c) {
                w83Var.a(this.a, obj);
            }
        } else if (cr3.a("android.intent.action.PACKAGE_ADDED", action)) {
            for (w83 w83Var2 : this.c) {
                w83Var2.b(this.a, obj);
            }
        }
    }

    public AppStateMonitor(Context context) {
        this.a = context;
        this.c = new ArrayList();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.snaptube.base.AppStateMonitor.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                ProductionEnv.debugLog("AppStateMonitor", "context: " + context2 + " intent: " + intent);
                if (intent != null) {
                    AppStateMonitor.this.e(intent);
                }
            }
        };
        this.b = broadcastReceiver;
        vc0.a(context, broadcastReceiver, intentFilter, 2);
    }
}
