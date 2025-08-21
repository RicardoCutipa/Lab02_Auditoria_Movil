package o;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
/* loaded from: classes2.dex */
public final class wu7 implements j13 {
    public final Handler a;

    public wu7(Handler handler) {
        this.a = handler;
    }

    @Override // o.j13
    public Looper getLooper() {
        return this.a.getLooper();
    }

    @Override // o.j13
    public Message obtainMessage(int i, Object obj) {
        return this.a.obtainMessage(i, obj);
    }

    @Override // o.j13
    public void removeMessages(int i) {
        this.a.removeMessages(i);
    }

    @Override // o.j13
    public boolean sendEmptyMessage(int i) {
        return this.a.sendEmptyMessage(i);
    }

    @Override // o.j13
    public boolean sendEmptyMessageAtTime(int i, long j) {
        return this.a.sendEmptyMessageAtTime(i, j);
    }

    @Override // o.j13
    public Message obtainMessage(int i, int i2, int i3) {
        return this.a.obtainMessage(i, i2, i3);
    }

    @Override // o.j13
    public Message obtainMessage(int i, int i2, int i3, Object obj) {
        return this.a.obtainMessage(i, i2, i3, obj);
    }
}
