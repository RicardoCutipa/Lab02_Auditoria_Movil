package o;

import android.util.Base64;
import com.google.android.datatransport.Priority;
import o.gz;
/* loaded from: classes2.dex */
public abstract class p88 {

    /* loaded from: classes2.dex */
    public static abstract class a {
        public abstract p88 a();

        public abstract a b(String str);

        public abstract a c(byte[] bArr);

        public abstract a d(Priority priority);
    }

    public static a a() {
        return new gz.b().d(Priority.DEFAULT);
    }

    public abstract String b();

    public abstract byte[] c();

    public abstract Priority d();

    public boolean e() {
        if (c() != null) {
            return true;
        }
        return false;
    }

    public p88 f(Priority priority) {
        return a().b(b()).d(priority).c(c()).a();
    }

    public final String toString() {
        String encodeToString;
        String b = b();
        Priority d = d();
        if (c() == null) {
            encodeToString = "";
        } else {
            encodeToString = Base64.encodeToString(c(), 2);
        }
        return String.format("TransportContext(%s, %s, %s)", b, d, encodeToString);
    }
}
