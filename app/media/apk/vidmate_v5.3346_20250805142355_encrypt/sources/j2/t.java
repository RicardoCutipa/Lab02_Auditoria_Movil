package j2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.firebase.iid.FirebaseInstanceId;
import javax.annotation.Nullable;
/* compiled from: com.google.firebase:firebase-iid@@20.1.6 */
/* loaded from: classes.dex */
public final class t extends BroadcastReceiver {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public u f2061a;

    public t(u uVar) {
        this.f2061a = uVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        u uVar = this.f2061a;
        if (uVar == null || !uVar.b()) {
            return;
        }
        FirebaseInstanceId.g();
        FirebaseInstanceId.d(0L, this.f2061a);
        this.f2061a.a().unregisterReceiver(this);
        this.f2061a = null;
    }
}
