package com.google.firebase.iid;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.firebase.iid.FirebaseInstanceIdReceiver;
import j2.b;
import j2.s;
import java.util.concurrent.ThreadPoolExecutor;
import n.a;
import s0.h;
import s1.c;
/* compiled from: com.google.firebase:firebase-iid@@20.1.6 */
/* loaded from: classes.dex */
public final class FirebaseInstanceIdReceiver extends a {

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ int f1000d = 0;

    /* renamed from: c  reason: collision with root package name */
    public final ThreadPoolExecutor f1001c = c1.a.u();

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Intent intent2;
        s bVar;
        if (intent == null) {
            return;
        }
        Parcelable parcelableExtra = intent.getParcelableExtra("wrapped_intent");
        if (parcelableExtra instanceof Intent) {
            intent2 = (Intent) parcelableExtra;
        } else {
            intent2 = null;
        }
        if (intent2 != null) {
            intent = intent2;
        }
        intent.setComponent(null);
        intent.setPackage(context.getPackageName());
        if ("google.com/iid".equals(intent.getStringExtra("from"))) {
            bVar = new h(8, this.f1001c);
        } else {
            bVar = new b(context, this.f1001c);
        }
        final boolean isOrderedBroadcast = isOrderedBroadcast();
        final BroadcastReceiver.PendingResult goAsync = goAsync();
        bVar.a(intent).c(this.f1001c, new c(isOrderedBroadcast, goAsync) { // from class: j2.e0

            /* renamed from: a  reason: collision with root package name */
            public final boolean f2011a;

            /* renamed from: b  reason: collision with root package name */
            public final BroadcastReceiver.PendingResult f2012b;

            {
                this.f2011a = isOrderedBroadcast;
                this.f2012b = goAsync;
            }

            @Override // s1.c
            public final void d(s1.h hVar) {
                int i6;
                boolean z5 = this.f2011a;
                BroadcastReceiver.PendingResult pendingResult = this.f2012b;
                int i7 = FirebaseInstanceIdReceiver.f1000d;
                if (z5) {
                    if (hVar.n()) {
                        i6 = ((Integer) hVar.j()).intValue();
                    } else {
                        i6 = 500;
                    }
                    pendingResult.setResultCode(i6);
                }
                pendingResult.finish();
            }
        });
    }
}
