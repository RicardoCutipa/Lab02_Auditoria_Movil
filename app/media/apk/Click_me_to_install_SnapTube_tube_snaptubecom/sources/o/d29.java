package o;

import android.content.Context;
import android.net.Uri;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes2.dex */
public class d29 {
    public static d29 c;
    public Context a;
    public final HashSet b = new HashSet();

    public d29(Context context) {
        this.a = context.getApplicationContext();
    }

    public static d29 b(Context context) {
        if (c == null) {
            synchronized (d29.class) {
                try {
                    if (c == null) {
                        c = new d29(context);
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public void a() {
        if (Math.abs(g21.a(this.a, "whitelist_udpate_time_key", 0L) - System.currentTimeMillis()) > 3600000) {
            e();
        }
    }

    public boolean c(String str) {
        if (d(Uri.parse(str).getHost())) {
            return true;
        }
        a();
        return false;
    }

    public final boolean d(String str) {
        synchronized (this.b) {
            try {
                if (this.b.contains(str)) {
                    return true;
                }
                if (g21.a(this.a, "whitelist_udpate_time_key", 0L) == 0) {
                    return true;
                }
                Set b = g21.b(this.a, "whitelist_key", null);
                if (b != null && b.contains(str)) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
    }
}
