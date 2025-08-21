package androidx.activity;

import android.content.res.Resources;
import o.cr3;
import o.nf1;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes.dex */
public final class SystemBarStyle {
    public static final Companion e = new Companion(null);
    public final int a;
    public final int b;
    public final int c;
    public final vu2 d;

    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        public static /* synthetic */ SystemBarStyle b(Companion companion, int i, int i2, vu2 vu2Var, int i3, Object obj) {
            if ((i3 & 4) != 0) {
                vu2Var = new vu2() { // from class: androidx.activity.SystemBarStyle$Companion$auto$1
                    @Override // o.vu2
                    @NotNull
                    public final Boolean invoke(@NotNull Resources resources) {
                        cr3.f(resources, "resources");
                        return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
                    }
                };
            }
            return companion.a(i, i2, vu2Var);
        }

        public final SystemBarStyle a(int i, int i2, vu2 vu2Var) {
            cr3.f(vu2Var, "detectDarkMode");
            return new SystemBarStyle(i, i2, 0, vu2Var, null);
        }

        public final SystemBarStyle c(int i) {
            return new SystemBarStyle(i, i, 2, new vu2() { // from class: androidx.activity.SystemBarStyle$Companion$dark$1
                @Override // o.vu2
                @NotNull
                public final Boolean invoke(@NotNull Resources resources) {
                    cr3.f(resources, "<anonymous parameter 0>");
                    return Boolean.TRUE;
                }
            }, null);
        }

        public final SystemBarStyle d(int i, int i2) {
            return new SystemBarStyle(i, i2, 1, new vu2() { // from class: androidx.activity.SystemBarStyle$Companion$light$1
                @Override // o.vu2
                @NotNull
                public final Boolean invoke(@NotNull Resources resources) {
                    cr3.f(resources, "<anonymous parameter 0>");
                    return Boolean.FALSE;
                }
            }, null);
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    public /* synthetic */ SystemBarStyle(int i, int i2, int i3, vu2 vu2Var, nf1 nf1Var) {
        this(i, i2, i3, vu2Var);
    }

    public static final SystemBarStyle a(int i) {
        return e.c(i);
    }

    public static final SystemBarStyle g(int i, int i2) {
        return e.d(i, i2);
    }

    public final int b() {
        return this.b;
    }

    public final vu2 c() {
        return this.d;
    }

    public final int d() {
        return this.c;
    }

    public final int e(boolean z) {
        if (z) {
            return this.b;
        }
        return this.a;
    }

    public final int f(boolean z) {
        if (this.c == 0) {
            return 0;
        }
        if (z) {
            return this.b;
        }
        return this.a;
    }

    public SystemBarStyle(int i, int i2, int i3, vu2 vu2Var) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = vu2Var;
    }
}
