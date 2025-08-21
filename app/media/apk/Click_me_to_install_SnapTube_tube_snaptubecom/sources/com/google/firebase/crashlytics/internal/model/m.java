package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import o.xk3;
/* loaded from: classes2.dex */
public final class m extends CrashlyticsReport.e.d.a.b {
    public final xk3 a;
    public final CrashlyticsReport.e.d.a.b.c b;
    public final CrashlyticsReport.a c;
    public final CrashlyticsReport.e.d.a.b.AbstractC0253d d;
    public final xk3 e;

    /* loaded from: classes2.dex */
    public static final class b extends CrashlyticsReport.e.d.a.b.AbstractC0251b {
        public xk3 a;
        public CrashlyticsReport.e.d.a.b.c b;
        public CrashlyticsReport.a c;
        public CrashlyticsReport.e.d.a.b.AbstractC0253d d;
        public xk3 e;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0251b
        public CrashlyticsReport.e.d.a.b a() {
            String str = "";
            if (this.d == null) {
                str = " signal";
            }
            if (this.e == null) {
                str = str + " binaries";
            }
            if (str.isEmpty()) {
                return new m(this.a, this.b, this.c, this.d, this.e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0251b
        public CrashlyticsReport.e.d.a.b.AbstractC0251b b(CrashlyticsReport.a aVar) {
            this.c = aVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0251b
        public CrashlyticsReport.e.d.a.b.AbstractC0251b c(xk3 xk3Var) {
            if (xk3Var != null) {
                this.e = xk3Var;
                return this;
            }
            throw new NullPointerException("Null binaries");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0251b
        public CrashlyticsReport.e.d.a.b.AbstractC0251b d(CrashlyticsReport.e.d.a.b.c cVar) {
            this.b = cVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0251b
        public CrashlyticsReport.e.d.a.b.AbstractC0251b e(CrashlyticsReport.e.d.a.b.AbstractC0253d abstractC0253d) {
            if (abstractC0253d != null) {
                this.d = abstractC0253d;
                return this;
            }
            throw new NullPointerException("Null signal");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0251b
        public CrashlyticsReport.e.d.a.b.AbstractC0251b f(xk3 xk3Var) {
            this.a = xk3Var;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b
    public CrashlyticsReport.a b() {
        return this.c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b
    public xk3 c() {
        return this.e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b
    public CrashlyticsReport.e.d.a.b.c d() {
        return this.b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b
    public CrashlyticsReport.e.d.a.b.AbstractC0253d e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.e.d.a.b)) {
            return false;
        }
        CrashlyticsReport.e.d.a.b bVar = (CrashlyticsReport.e.d.a.b) obj;
        xk3 xk3Var = this.a;
        if (xk3Var != null ? xk3Var.equals(bVar.f()) : bVar.f() == null) {
            CrashlyticsReport.e.d.a.b.c cVar = this.b;
            if (cVar != null ? cVar.equals(bVar.d()) : bVar.d() == null) {
                CrashlyticsReport.a aVar = this.c;
                if (aVar != null ? aVar.equals(bVar.b()) : bVar.b() == null) {
                    if (this.d.equals(bVar.e()) && this.e.equals(bVar.c())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b
    public xk3 f() {
        return this.a;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        xk3 xk3Var = this.a;
        int i = 0;
        if (xk3Var == null) {
            hashCode = 0;
        } else {
            hashCode = xk3Var.hashCode();
        }
        int i2 = (hashCode ^ 1000003) * 1000003;
        CrashlyticsReport.e.d.a.b.c cVar = this.b;
        if (cVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = cVar.hashCode();
        }
        int i3 = (i2 ^ hashCode2) * 1000003;
        CrashlyticsReport.a aVar = this.c;
        if (aVar != null) {
            i = aVar.hashCode();
        }
        return ((((i3 ^ i) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode();
    }

    public String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", signal=" + this.d + ", binaries=" + this.e + "}";
    }

    public m(xk3 xk3Var, CrashlyticsReport.e.d.a.b.c cVar, CrashlyticsReport.a aVar, CrashlyticsReport.e.d.a.b.AbstractC0253d abstractC0253d, xk3 xk3Var2) {
        this.a = xk3Var;
        this.b = cVar;
        this.c = aVar;
        this.d = abstractC0253d;
        this.e = xk3Var2;
    }
}
