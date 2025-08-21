package com.snaptube.premium.viewmodel;

import android.content.Context;
import com.wandoujia.base.config.GlobalConfig;
import o.cr3;
import o.nf1;
import o.tu2;
import o.v45;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class UiDarkConfig {
    public static final a e = new a(null);
    public static final UiDarkConfig f = new UiDarkConfig(null, null, null, null, 15, null);
    public static final UiDarkConfig g = new UiDarkConfig(new tu2() { // from class: com.snaptube.premium.viewmodel.UiDarkConfig$Companion$DEFAULT_FORCE_DARK$1
        @Override // o.tu2
        @NotNull
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    }, new tu2() { // from class: com.snaptube.premium.viewmodel.UiDarkConfig$Companion$DEFAULT_FORCE_DARK$2
        @Override // o.tu2
        @NotNull
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    }, null, null, 12, null);
    public final tu2 a;
    public final tu2 b;
    public final tu2 c;
    public final tu2 d;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final UiDarkConfig a() {
            return UiDarkConfig.f;
        }

        public final UiDarkConfig b() {
            return UiDarkConfig.g;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public interface b {
        UiDarkConfig restoreUiDarkConfigure();
    }

    public UiDarkConfig() {
        this(null, null, null, null, 15, null);
    }

    public static final UiDarkConfig c() {
        return e.a();
    }

    public final tu2 d() {
        return this.c;
    }

    public final tu2 e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UiDarkConfig) {
            UiDarkConfig uiDarkConfig = (UiDarkConfig) obj;
            return cr3.a(this.a, uiDarkConfig.a) && cr3.a(this.b, uiDarkConfig.b) && cr3.a(this.c, uiDarkConfig.c) && cr3.a(this.d, uiDarkConfig.d);
        }
        return false;
    }

    public final tu2 f() {
        return this.b;
    }

    public final tu2 g() {
        return this.a;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    public String toString() {
        tu2 tu2Var = this.a;
        tu2 tu2Var2 = this.b;
        tu2 tu2Var3 = this.c;
        tu2 tu2Var4 = this.d;
        return "UiDarkConfig(isStatusBarDark=" + tu2Var + ", isNavBarDark=" + tu2Var2 + ", navBarColor=" + tu2Var3 + ", statusBarColor=" + tu2Var4 + ")";
    }

    public UiDarkConfig(tu2 tu2Var, tu2 tu2Var2, tu2 tu2Var3, tu2 tu2Var4) {
        cr3.f(tu2Var, "isStatusBarDark");
        cr3.f(tu2Var2, "isNavBarDark");
        cr3.f(tu2Var3, "navBarColor");
        cr3.f(tu2Var4, "statusBarColor");
        this.a = tu2Var;
        this.b = tu2Var2;
        this.c = tu2Var3;
        this.d = tu2Var4;
    }

    public /* synthetic */ UiDarkConfig(tu2 tu2Var, tu2 tu2Var2, tu2 tu2Var3, tu2 tu2Var4, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? new tu2() { // from class: com.snaptube.premium.viewmodel.UiDarkConfig.1
            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                Context appContext = GlobalConfig.getAppContext();
                cr3.e(appContext, "getAppContext()");
                return Boolean.valueOf(v45.b(appContext));
            }
        } : tu2Var, (i & 2) != 0 ? new tu2() { // from class: com.snaptube.premium.viewmodel.UiDarkConfig.2
            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                Context appContext = GlobalConfig.getAppContext();
                cr3.e(appContext, "getAppContext()");
                return Boolean.valueOf(v45.b(appContext));
            }
        } : tu2Var2, (i & 4) != 0 ? new tu2() { // from class: com.snaptube.premium.viewmodel.UiDarkConfig.3
            @Override // o.tu2
            @NotNull
            public final Integer invoke() {
                return 0;
            }
        } : tu2Var3, (i & 8) != 0 ? new tu2() { // from class: com.snaptube.premium.viewmodel.UiDarkConfig.4
            @Override // o.tu2
            @NotNull
            public final Integer invoke() {
                return 0;
            }
        } : tu2Var4);
    }
}
