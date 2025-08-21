package o;

import android.os.Handler;
import android.os.Looper;
/* loaded from: classes2.dex */
public interface ut0 {
    public static final ut0 a = new su7();

    j13 createHandler(Looper looper, Handler.Callback callback);

    long elapsedRealtime();

    long uptimeMillis();
}
