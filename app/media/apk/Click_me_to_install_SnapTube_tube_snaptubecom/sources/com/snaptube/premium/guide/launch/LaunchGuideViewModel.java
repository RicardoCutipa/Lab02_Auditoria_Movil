package com.snaptube.premium.guide.launch;

import android.util.DisplayMetrics;
import com.wandoujia.base.config.GlobalConfig;
import kotlin.Pair;
import kotlin.b;
import o.gt8;
import o.i14;
import o.nf1;
import o.tu2;
import o.wv6;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class LaunchGuideViewModel extends gt8 {
    public static final a h = new a(null);
    public Pair a = new Pair(Integer.valueOf(wv6.h(GlobalConfig.getAppContext())), 0);
    public final i14 b = b.b(new tu2() { // from class: com.snaptube.premium.guide.launch.LaunchGuideViewModel$isSmallScreen$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final Boolean invoke() {
            int C;
            C = LaunchGuideViewModel.this.C();
            return Boolean.valueOf(C <= 640);
        }
    });
    public final i14 c = b.b(new tu2() { // from class: com.snaptube.premium.guide.launch.LaunchGuideViewModel$isMidScreen$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final Boolean invoke() {
            int C;
            C = LaunchGuideViewModel.this.C();
            boolean z = false;
            if (641 <= C && C < 720) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });
    public final i14 d = b.b(new tu2() { // from class: com.snaptube.premium.guide.launch.LaunchGuideViewModel$isBigScreen$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final Boolean invoke() {
            int T;
            boolean z;
            int C;
            T = LaunchGuideViewModel.this.T();
            if (T > 400) {
                C = LaunchGuideViewModel.this.C();
                if (C > 720) {
                    z = true;
                    return Boolean.valueOf(z);
                }
            }
            z = false;
            return Boolean.valueOf(z);
        }
    });
    public final i14 e = b.b(new tu2() { // from class: com.snaptube.premium.guide.launch.LaunchGuideViewModel$metrics$2
        @Override // o.tu2
        public final DisplayMetrics invoke() {
            return GlobalConfig.getAppContext().getResources().getDisplayMetrics();
        }
    });
    public final i14 f = b.b(new tu2() { // from class: com.snaptube.premium.guide.launch.LaunchGuideViewModel$widthDp$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final Integer invoke() {
            DisplayMetrics N;
            DisplayMetrics N2;
            N = LaunchGuideViewModel.this.N();
            N2 = LaunchGuideViewModel.this.N();
            return Integer.valueOf((int) (N.widthPixels / N2.density));
        }
    });
    public final i14 g = b.b(new tu2() { // from class: com.snaptube.premium.guide.launch.LaunchGuideViewModel$heightDp$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final Integer invoke() {
            DisplayMetrics N;
            DisplayMetrics N2;
            N = LaunchGuideViewModel.this.N();
            N2 = LaunchGuideViewModel.this.N();
            return Integer.valueOf((int) (N.heightPixels / N2.density));
        }
    });

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public final int C() {
        return ((Number) this.g.getValue()).intValue();
    }

    public final DisplayMetrics N() {
        return (DisplayMetrics) this.e.getValue();
    }

    public final Pair S() {
        return this.a;
    }

    public final int T() {
        return ((Number) this.f.getValue()).intValue();
    }

    public final boolean V() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    public final boolean W() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    public final boolean X() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    public final void Z(int[] iArr) {
        int i;
        if (iArr != null && iArr.length >= 2 && (i = iArr[0]) >= 1 && iArr[1] >= 1) {
            this.a = new Pair(Integer.valueOf(i), Integer.valueOf(iArr[1]));
        }
    }
}
