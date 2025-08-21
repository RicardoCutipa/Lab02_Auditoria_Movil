package o;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
/* loaded from: classes.dex */
public final class a36 extends y91 {
    public static final Handler e = new Handler(Looper.getMainLooper(), new a());
    public final ti6 d;

    /* loaded from: classes.dex */
    public class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                ((a36) message.obj).a();
                return true;
            }
            return false;
        }
    }

    public a36(ti6 ti6Var, int i, int i2) {
        super(i, i2);
        this.d = ti6Var;
    }

    public static a36 d(ti6 ti6Var, int i, int i2) {
        return new a36(ti6Var, i, i2);
    }

    public void a() {
        this.d.j(this);
    }

    @Override // o.ax7
    public void i(Object obj, d88 d88Var) {
        ei6 b = b();
        if (b != null && b.h()) {
            e.obtainMessage(1, this).sendToTarget();
        }
    }

    @Override // o.ax7
    public void p(Drawable drawable) {
    }
}
