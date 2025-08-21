package o;

import android.util.Log;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes.dex */
public class db4 implements td4 {
    public static final Set a = new HashSet();

    @Override // o.td4
    public void a(String str) {
        d(str, null);
    }

    @Override // o.td4
    public void b(String str, Throwable th) {
        if (yy3.a) {
            Log.d("LOTTIE", str, th);
        }
    }

    @Override // o.td4
    public void c(String str) {
        e(str, null);
    }

    @Override // o.td4
    public void d(String str, Throwable th) {
        Set set = a;
        if (set.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str, th);
        set.add(str);
    }

    public void e(String str, Throwable th) {
        if (yy3.a) {
            Log.d("LOTTIE", str, th);
        }
    }
}
