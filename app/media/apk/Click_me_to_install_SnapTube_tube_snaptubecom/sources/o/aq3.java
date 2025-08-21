package o;

import android.content.Context;
import android.content.Intent;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.push.PushReporter;
/* loaded from: classes4.dex */
public final class aq3 extends rh1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aq3(Context context, boolean z, qn5 qn5Var) {
        super(context, z, qn5Var);
        cr3.f(context, "context");
        cr3.f(qn5Var, "payloadData");
    }

    @Override // o.rh1, o.ef3
    public void a() {
        Intent intent = l().d.getIntent();
        if (intent == null) {
            return;
        }
        PushReporter.i(intent, l().b, "auto_launch", l().f);
    }

    @Override // o.ef3
    public boolean d() {
        Intent intent = l().d.getIntent();
        if (intent == null) {
            return false;
        }
        NavigationManager.q1(k(), intent);
        return true;
    }

    @Override // o.rh1, o.ef3
    public boolean h() {
        return false;
    }

    @Override // o.ef3
    public String tag() {
        return "IntentPushHandler";
    }
}
