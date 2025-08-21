package o;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.iab.omid.library.vungle.publisher.AdSessionStatePublisher;
import java.lang.ref.WeakReference;
/* loaded from: classes2.dex */
public class ki9 {
    public static ki9 d = new ki9();
    public WeakReference a;
    public boolean b = false;
    public boolean c = false;

    /* loaded from: classes2.dex */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            ki9 ki9Var;
            boolean z;
            boolean z2;
            if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                ki9Var = ki9.this;
                z = ki9Var.c;
                z2 = true;
            } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                ki9Var = ki9.this;
                z = ki9Var.c;
                z2 = false;
            } else {
                return;
            }
            ki9Var.c(z2, z);
            ki9.this.b = z2;
        }
    }

    public static ki9 f() {
        return d;
    }

    public void a() {
        boolean inKeyguardRestrictedInputMode;
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
        if (Build.VERSION.SDK_INT >= 22) {
            inKeyguardRestrictedInputMode = keyguardManager.isDeviceLocked();
        } else {
            inKeyguardRestrictedInputMode = keyguardManager.inKeyguardRestrictedInputMode();
        }
        c(this.b, inKeyguardRestrictedInputMode);
        this.c = inKeyguardRestrictedInputMode;
    }

    public void b(Context context) {
        if (context == null) {
            return;
        }
        this.a = new WeakReference(context);
        IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        context.registerReceiver(new a(), intentFilter);
    }

    public void c(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        if (!z2 && !z) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!this.c && !this.b) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (z3 == z4) {
            return;
        }
        for (se9 se9Var : qg9.e().c()) {
            AdSessionStatePublisher p = se9Var.p();
            if (!z2 && !z) {
                z5 = false;
            } else {
                z5 = true;
            }
            p.n(z5);
        }
    }
}
