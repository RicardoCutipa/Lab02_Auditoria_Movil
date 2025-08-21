package o;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
/* loaded from: classes2.dex */
public class su7 implements ut0 {
    @Override // o.ut0
    public j13 createHandler(Looper looper, Handler.Callback callback) {
        return new wu7(new Handler(looper, callback));
    }

    @Override // o.ut0
    public long elapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }

    @Override // o.ut0
    public long uptimeMillis() {
        return SystemClock.uptimeMillis();
    }
}
