package o;

import android.os.Build;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes.dex */
public abstract class ek implements p01 {
    public static final Set c = new HashSet();
    public final String a;
    public final String b;

    /* loaded from: classes.dex */
    public static class a {
        public static final Set a = new HashSet(Arrays.asList(kz8.d().a()));
    }

    /* loaded from: classes.dex */
    public static class b extends ek {
        public b(String str, String str2) {
            super(str, str2);
        }

        @Override // o.ek
        public final boolean b() {
            if (Build.VERSION.SDK_INT >= 23) {
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static class c extends ek {
        public c(String str, String str2) {
            super(str, str2);
        }

        @Override // o.ek
        public final boolean b() {
            if (Build.VERSION.SDK_INT >= 24) {
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static class d extends ek {
        public d(String str, String str2) {
            super(str, str2);
        }

        @Override // o.ek
        public final boolean b() {
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static class e extends ek {
        public e(String str, String str2) {
            super(str, str2);
        }

        @Override // o.ek
        public final boolean b() {
            if (Build.VERSION.SDK_INT >= 26) {
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static class f extends ek {
        public f(String str, String str2) {
            super(str, str2);
        }

        @Override // o.ek
        public final boolean b() {
            if (Build.VERSION.SDK_INT >= 27) {
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static class g extends ek {
        public g(String str, String str2) {
            super(str, str2);
        }

        @Override // o.ek
        public final boolean b() {
            if (Build.VERSION.SDK_INT >= 28) {
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static class h extends ek {
        public h(String str, String str2) {
            super(str, str2);
        }

        @Override // o.ek
        public final boolean b() {
            if (Build.VERSION.SDK_INT >= 29) {
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static class i extends ek {
        public i(String str, String str2) {
            super(str, str2);
        }

        @Override // o.ek
        public final boolean b() {
            if (Build.VERSION.SDK_INT >= 33) {
                return true;
            }
            return false;
        }
    }

    public ek(String str, String str2) {
        this.a = str;
        this.b = str2;
        c.add(this);
    }

    public static Set d() {
        return Collections.unmodifiableSet(c);
    }

    @Override // o.p01
    public String a() {
        return this.a;
    }

    public abstract boolean b();

    public boolean c() {
        return lc0.b(a.a, this.b);
    }

    @Override // o.p01
    public boolean isSupported() {
        if (!b() && !c()) {
            return false;
        }
        return true;
    }
}
