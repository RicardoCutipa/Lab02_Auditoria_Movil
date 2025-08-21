package com.google.ads.interactivemedia.v3.internal;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
/* loaded from: classes2.dex */
public final class k {
    @SuppressLint({"StaticFieldLeak"})
    private static k a = new k();
    private Context b;
    private BroadcastReceiver c;
    private boolean d;
    private boolean e;
    private m f;

    private k() {
    }

    public static k a() {
        return a;
    }

    private final void e() {
        String str;
        boolean z = !this.e;
        for (e eVar : j.a().b()) {
            v e = eVar.e();
            if (e.d()) {
                if (z) {
                    str = "foregrounded";
                } else {
                    str = "backgrounded";
                }
                o.a().a(e.c(), "setState", str);
            }
        }
    }

    public final void b() {
        this.c = new l(this);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        this.b.registerReceiver(this.c, intentFilter);
        this.d = true;
        e();
    }

    public final void c() {
        BroadcastReceiver broadcastReceiver;
        Context context = this.b;
        if (context != null && (broadcastReceiver = this.c) != null) {
            context.unregisterReceiver(broadcastReceiver);
            this.c = null;
        }
        this.d = false;
        this.e = false;
        this.f = null;
    }

    public final boolean d() {
        if (!this.e) {
            return true;
        }
        return false;
    }

    public final void a(Context context) {
        this.b = context.getApplicationContext();
    }

    public final void a(m mVar) {
        this.f = mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        if (this.e != z) {
            this.e = z;
            if (this.d) {
                e();
                m mVar = this.f;
                if (mVar != null) {
                    mVar.a(d());
                }
            }
        }
    }
}
