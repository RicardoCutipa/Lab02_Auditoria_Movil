package com.snaptube.premium.home.viewmodel;

import androidx.lifecycle.LiveData;
import com.snaptube.premium.R;
import com.snaptube.premium.home.viewmodel.MoreViewModel;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import o.bl5;
import o.cr3;
import o.cz4;
import o.gt8;
import o.i14;
import o.it8;
import o.nf1;
import o.nn1;
import o.tu2;
import o.wv6;
import o.zd0;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class MoreViewModel extends gt8 {
    public static final b d = new b(null);
    public final i14 a = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.home.viewmodel.MoreViewModel$cardStyle$2
        @Override // o.tu2
        @NotNull
        public final MoreViewModel.a invoke() {
            double g = wv6.g(GlobalConfig.getAppContext()) / wv6.f(GlobalConfig.getAppContext());
            if (g < 0.5d) {
                return MoreViewModel.a.d.a();
            }
            if (g > 0.6d) {
                return MoreViewModel.a.d.c();
            }
            return MoreViewModel.a.d.b();
        }
    });
    public final cz4 b;
    public final LiveData c;

    /* loaded from: classes4.dex */
    public static final class a {
        public static final C0413a d = new C0413a(null);
        public static final a e = new a(120, R.style.body_regular, 80);
        public static final a f = new a(96, R.style.body_regular, 72);
        public static final a g = new a(88, R.style.caption_regular, 64);
        public final int a;
        public final int b;
        public final int c;

        /* renamed from: com.snaptube.premium.home.viewmodel.MoreViewModel$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C0413a {
            public C0413a() {
            }

            public final a a() {
                return a.e;
            }

            public final a b() {
                return a.f;
            }

            public final a c() {
                return a.g;
            }

            public /* synthetic */ C0413a(nf1 nf1Var) {
                this();
            }
        }

        public a(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }

        public final int d() {
            return this.a;
        }

        public final int e() {
            return this.c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof a) {
                a aVar = (a) obj;
                return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c;
            }
            return false;
        }

        public final int f() {
            return this.b;
        }

        public int hashCode() {
            return (((this.a * 31) + this.b) * 31) + this.c;
        }

        public String toString() {
            int i = this.a;
            int i2 = this.b;
            int i3 = this.c;
            return "CardStyle(cardHeight=" + i + ", titleStyle=" + i2 + ", iconSize=" + i3 + ")";
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {
        public b() {
        }

        public final boolean a(List list) {
            cr3.f(list, "packages");
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (bl5.e(GlobalConfig.getAppContext(), (String) it2.next())) {
                    return true;
                }
            }
            return false;
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    public MoreViewModel() {
        cz4 cz4Var = new cz4();
        this.b = cz4Var;
        this.c = cz4Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String S(int i) {
        String string = GlobalConfig.getAppContext().getString(i);
        cr3.e(string, "getAppContext().getString(resId)");
        return string;
    }

    public final a C() {
        return (a) this.a.getValue();
    }

    public final LiveData N() {
        return this.c;
    }

    public final void T() {
        zd0.d(it8.a(this), nn1.b(), null, new MoreViewModel$initData$1(this, null), 2, null);
    }

    /* loaded from: classes4.dex */
    public static final class c {
        public final int a;
        public final String b;
        public final int c;
        public final a d;
        public final String e;
        public final boolean f;

        public c(int i, String str, int i2, a aVar, String str2, boolean z) {
            cr3.f(str, "title");
            cr3.f(aVar, "cardStyle");
            cr3.f(str2, "siteName");
            this.a = i;
            this.b = str;
            this.c = i2;
            this.d = aVar;
            this.e = str2;
            this.f = z;
        }

        public final a a() {
            return this.d;
        }

        public final int b() {
            return this.c;
        }

        public final String c() {
            return this.e;
        }

        public final String d() {
            return this.b;
        }

        public final int e() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                c cVar = (c) obj;
                return this.a == cVar.a && cr3.a(this.b, cVar.b) && this.c == cVar.c && cr3.a(this.d, cVar.d) && cr3.a(this.e, cVar.e) && this.f == cVar.f;
            }
            return false;
        }

        public final boolean f() {
            return this.f;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int hashCode = ((((((((this.a * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31;
            boolean z = this.f;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            return hashCode + i;
        }

        public String toString() {
            int i = this.a;
            String str = this.b;
            int i2 = this.c;
            a aVar = this.d;
            String str2 = this.e;
            boolean z = this.f;
            return "SocialGuideModel(type=" + i + ", title=" + str + ", drawable=" + i2 + ", cardStyle=" + aVar + ", siteName=" + str2 + ", isInstalled=" + z + ")";
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* synthetic */ c(int r8, java.lang.String r9, int r10, com.snaptube.premium.home.viewmodel.MoreViewModel.a r11, java.lang.String r12, boolean r13, int r14, o.nf1 r15) {
            /*
                r7 = this;
                r15 = r14 & 16
                if (r15 == 0) goto L6
                r5 = r9
                goto L7
            L6:
                r5 = r12
            L7:
                r12 = r14 & 32
                if (r12 == 0) goto L17
                com.snaptube.premium.home.viewmodel.MoreViewModel$b r12 = com.snaptube.premium.home.viewmodel.MoreViewModel.d
                o.dh7 r13 = o.dh7.a
                java.util.List r13 = r13.c(r5)
                boolean r13 = r12.a(r13)
            L17:
                r6 = r13
                r0 = r7
                r1 = r8
                r2 = r9
                r3 = r10
                r4 = r11
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.home.viewmodel.MoreViewModel.c.<init>(int, java.lang.String, int, com.snaptube.premium.home.viewmodel.MoreViewModel$a, java.lang.String, boolean, int, o.nf1):void");
        }
    }
}
