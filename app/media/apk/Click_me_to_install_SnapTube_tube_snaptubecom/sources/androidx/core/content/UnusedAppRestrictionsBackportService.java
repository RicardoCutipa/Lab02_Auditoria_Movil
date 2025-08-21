package androidx.core.content;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import o.be8;
import o.eh3;
import o.fh3;
/* loaded from: classes.dex */
public abstract class UnusedAppRestrictionsBackportService extends Service {
    public fh3.a a = new a();

    /* loaded from: classes.dex */
    public class a extends fh3.a {
        public a() {
        }

        @Override // o.fh3
        public void X(eh3 eh3Var) {
            if (eh3Var == null) {
                return;
            }
            UnusedAppRestrictionsBackportService.this.a(new be8(eh3Var));
        }
    }

    public abstract void a(be8 be8Var);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.a;
    }
}
