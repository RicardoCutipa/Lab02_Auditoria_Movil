package j;

import android.os.Handler;
import android.os.Looper;
/* compiled from: HandlerCompat.java */
/* loaded from: classes.dex */
public final class b {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}
