package o;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public final class h61 {
    public final String a;
    public final AtomicInteger b;
    public final boolean c;
    public volatile long d;
    public volatile long e;

    public h61(String str) {
        this(str, false);
    }

    public void a() {
        int decrementAndGet = this.b.decrementAndGet();
        if (decrementAndGet == 0) {
            this.e = SystemClock.uptimeMillis();
        }
        if (this.c) {
            if (decrementAndGet == 0) {
                String str = this.a;
                long j = this.e - this.d;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 65);
                sb.append("Resource: ");
                sb.append(str);
                sb.append(" went idle! (Time spent not idle: ");
                sb.append(j);
                sb.append(")");
                Log.i("CountingIdlingResource", sb.toString());
            } else {
                String str2 = this.a;
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 51);
                sb2.append("Resource: ");
                sb2.append(str2);
                sb2.append(" in-use-count decremented to: ");
                sb2.append(decrementAndGet);
                Log.i("CountingIdlingResource", sb2.toString());
            }
        }
        if (decrementAndGet > -1) {
            return;
        }
        StringBuilder sb3 = new StringBuilder(50);
        sb3.append("Counter has been corrupted! counterVal=");
        sb3.append(decrementAndGet);
        throw new IllegalStateException(sb3.toString());
    }

    public void b() {
        int andIncrement = this.b.getAndIncrement();
        if (andIncrement == 0) {
            this.d = SystemClock.uptimeMillis();
        }
        if (this.c) {
            String str = this.a;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 51);
            sb.append("Resource: ");
            sb.append(str);
            sb.append(" in-use-count incremented to: ");
            sb.append(andIncrement + 1);
            Log.i("CountingIdlingResource", sb.toString());
        }
    }

    public boolean c() {
        if (this.b.get() == 0) {
            return true;
        }
        return false;
    }

    public h61(String str, boolean z) {
        this.b = new AtomicInteger(0);
        this.d = 0L;
        this.e = 0L;
        if (!TextUtils.isEmpty(str)) {
            this.a = str;
            this.c = z;
            return;
        }
        throw new IllegalArgumentException("resourceName cannot be empty or null!");
    }
}
