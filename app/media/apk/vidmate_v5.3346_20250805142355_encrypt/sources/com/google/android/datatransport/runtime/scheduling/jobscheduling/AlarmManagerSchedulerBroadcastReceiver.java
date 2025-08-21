package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import o0.c;
import o0.j;
import o0.n;
import r0.g;
import v0.a;
/* loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f405a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int intValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i6 = intent.getExtras().getInt("attemptNumber");
        n.b(context);
        c.a a6 = j.a();
        a6.b(queryParameter);
        a6.c(a.b(intValue));
        if (queryParameter2 != null) {
            a6.f3266b = Base64.decode(queryParameter2, 0);
        }
        r0.j jVar = n.a().f3286d;
        jVar.e.execute(new g(jVar, a6.a(), i6, new Runnable() { // from class: r0.a
            @Override // java.lang.Runnable
            public final void run() {
                int i7 = AlarmManagerSchedulerBroadcastReceiver.f405a;
            }
        }));
    }
}
