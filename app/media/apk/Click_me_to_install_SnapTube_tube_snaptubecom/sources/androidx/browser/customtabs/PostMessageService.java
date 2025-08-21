package androidx.browser.customtabs;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import o.t93;
import o.ue3;
/* loaded from: classes.dex */
public class PostMessageService extends Service {
    public ue3.a a = new a();

    /* loaded from: classes.dex */
    public class a extends ue3.a {
        public a() {
        }

        @Override // o.ue3
        public void Z(t93 t93Var, Bundle bundle) {
            t93Var.c0(bundle);
        }

        @Override // o.ue3
        public void c(t93 t93Var, String str, Bundle bundle) {
            t93Var.a0(str, bundle);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.a;
    }
}
