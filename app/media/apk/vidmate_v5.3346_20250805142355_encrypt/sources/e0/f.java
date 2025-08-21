package e0;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import x.h;
/* compiled from: StorageNotLowTracker.java */
/* loaded from: classes.dex */
public final class f extends c<Boolean> {
    static {
        h.b("StorageNotLowTracker");
    }

    public f(Context context, j0.a aVar) {
        super(context, aVar);
    }

    @Override // e0.d
    public final Object a() {
        Intent registerReceiver = this.f1166b.registerReceiver(null, e());
        if (registerReceiver != null && registerReceiver.getAction() != null) {
            String action = registerReceiver.getAction();
            action.getClass();
            if (!action.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
                if (!action.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                    return null;
                }
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }

    @Override // e0.c
    public final IntentFilter e() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
        intentFilter.addAction("android.intent.action.DEVICE_STORAGE_LOW");
        return intentFilter;
    }

    @Override // e0.c
    public final void f(Intent intent) {
        if (intent.getAction() == null) {
            return;
        }
        h a6 = h.a();
        String.format("Received %s", intent.getAction());
        a6.getClass();
        String action = intent.getAction();
        action.getClass();
        if (!action.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
            if (action.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                b(Boolean.TRUE);
                return;
            }
            return;
        }
        b(Boolean.FALSE);
    }
}
