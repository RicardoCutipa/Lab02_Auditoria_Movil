package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Collections;
import x.h;
import x.j;
import y.j;
/* loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {
    static {
        h.b("DiagnosticsRcvr");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        h.a().getClass();
        try {
            j b6 = j.b(context);
            b6.getClass();
            b6.a(Collections.singletonList(new j.a().a()));
        } catch (IllegalStateException unused) {
            h.a().getClass();
        }
    }
}
