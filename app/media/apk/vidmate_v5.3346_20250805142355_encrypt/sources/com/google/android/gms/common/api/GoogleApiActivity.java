package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.HandlerThread;
import com.google.android.gms.common.annotation.KeepName;
import x0.e;
import z0.b;
@KeepName
/* loaded from: classes.dex */
public class GoogleApiActivity extends Activity implements DialogInterface.OnCancelListener {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int f407b = 0;

    /* renamed from: a  reason: collision with root package name */
    public int f408a = 0;

    @Override // android.app.Activity
    public final void onActivityResult(int i6, int i7, Intent intent) {
        b bVar;
        super.onActivityResult(i6, i7, intent);
        if (i6 == 1) {
            boolean booleanExtra = getIntent().getBooleanExtra("notify_manager", true);
            this.f408a = 0;
            setResult(i7, intent);
            if (booleanExtra) {
                synchronized (b.f4822g) {
                    if (b.f4823h == null) {
                        HandlerThread handlerThread = new HandlerThread("GoogleApiHandler", 9);
                        handlerThread.start();
                        b.f4823h = new b(getApplicationContext(), handlerThread.getLooper(), e.f4645d);
                    }
                    bVar = b.f4823h;
                }
                if (i7 != -1) {
                    if (i7 == 0) {
                        x0.b bVar2 = new x0.b(13, null);
                        int intExtra = getIntent().getIntExtra("failing_client_id", -1);
                        if (!bVar.a(bVar2, intExtra)) {
                            k1.b bVar3 = bVar.f4828f;
                            bVar3.sendMessage(bVar3.obtainMessage(5, intExtra, 0, bVar2));
                        }
                    }
                } else {
                    k1.b bVar4 = bVar.f4828f;
                    bVar4.sendMessage(bVar4.obtainMessage(3));
                }
            }
        } else if (i6 == 2) {
            this.f408a = 0;
            setResult(i7, intent);
        }
        finish();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f408a = 0;
        setResult(0);
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f408a = bundle.getInt("resolution");
        }
        if (this.f408a != 1) {
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                finish();
                return;
            }
            PendingIntent pendingIntent = (PendingIntent) extras.get("pending_intent");
            Integer num = (Integer) extras.get("error_code");
            if (pendingIntent == null && num == null) {
                finish();
            } else if (pendingIntent != null) {
                try {
                    startIntentSenderForResult(pendingIntent.getIntentSender(), 1, null, 0, 0, 0);
                    this.f408a = 1;
                } catch (IntentSender.SendIntentException unused) {
                    finish();
                }
            } else {
                e.f4645d.d(this, num.intValue(), this);
                this.f408a = 1;
            }
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("resolution", this.f408a);
        super.onSaveInstanceState(bundle);
    }
}
