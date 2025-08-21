package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.RestrictTo;
import androidx.work.c;
import androidx.work.impl.workers.DiagnosticsWorker;
import o.a59;
import o.gb4;
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {
    public static final String a = gb4.f("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        gb4.c().a(a, "Requesting diagnostics", new Throwable[0]);
        try {
            a59.h(context).c(c.d(DiagnosticsWorker.class));
        } catch (IllegalStateException e) {
            gb4.c().b(a, "WorkManager is not initialized", e);
        }
    }
}
