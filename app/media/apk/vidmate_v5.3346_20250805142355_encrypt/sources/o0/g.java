package o0;

import com.google.auto.value.AutoValue;
import java.util.HashMap;
import java.util.Map;
import o0.a;
/* compiled from: EventInternal.java */
@AutoValue
/* loaded from: classes.dex */
public abstract class g {

    /* compiled from: EventInternal.java */
    @AutoValue.Builder
    /* loaded from: classes.dex */
    public static abstract class a {
        public final void a(String str, String str2) {
            Map<String, String> map = ((a.C0047a) this).f3257f;
            if (map != null) {
                map.put(str, str2);
                return;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
    }

    public final String a(String str) {
        String str2 = b().get(str);
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public abstract Map<String, String> b();

    public abstract Integer c();

    public abstract f d();

    public abstract long e();

    public final int f(String str) {
        String str2 = b().get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public abstract String g();

    public abstract long h();

    public final a.C0047a i() {
        a.C0047a c0047a = new a.C0047a();
        String g6 = g();
        if (g6 != null) {
            c0047a.f3253a = g6;
            c0047a.f3254b = c();
            c0047a.c(d());
            c0047a.f3256d = Long.valueOf(e());
            c0047a.e = Long.valueOf(h());
            c0047a.f3257f = new HashMap(b());
            return c0047a;
        }
        throw new NullPointerException("Null transportName");
    }
}
