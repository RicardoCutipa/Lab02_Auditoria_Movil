package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import o.xk3;
/* loaded from: classes2.dex */
public final class l extends CrashlyticsReport.e.d.a {
    public final CrashlyticsReport.e.d.a.b a;
    public final xk3 b;
    public final xk3 c;
    public final Boolean d;
    public final int e;

    /* loaded from: classes2.dex */
    public static final class b extends CrashlyticsReport.e.d.a.AbstractC0248a {
        public CrashlyticsReport.e.d.a.b a;
        public xk3 b;
        public xk3 c;
        public Boolean d;
        public Integer e;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.AbstractC0248a
        public CrashlyticsReport.e.d.a a() {
            String str = "";
            if (this.a == null) {
                str = " execution";
            }
            if (this.e == null) {
                str = str + " uiOrientation";
            }
            if (str.isEmpty()) {
                return new l(this.a, this.b, this.c, this.d, this.e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.AbstractC0248a
        public CrashlyticsReport.e.d.a.AbstractC0248a b(Boolean bool) {
            this.d = bool;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.AbstractC0248a
        public CrashlyticsReport.e.d.a.AbstractC0248a c(xk3 xk3Var) {
            this.b = xk3Var;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.AbstractC0248a
        public CrashlyticsReport.e.d.a.AbstractC0248a d(CrashlyticsReport.e.d.a.b bVar) {
            if (bVar != null) {
                this.a = bVar;
                return this;
            }
            throw new NullPointerException("Null execution");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.AbstractC0248a
        public CrashlyticsReport.e.d.a.AbstractC0248a e(xk3 xk3Var) {
            this.c = xk3Var;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.AbstractC0248a
        public CrashlyticsReport.e.d.a.AbstractC0248a f(int i) {
            this.e = Integer.valueOf(i);
            return this;
        }

        public b() {
        }

        public b(CrashlyticsReport.e.d.a aVar) {
            this.a = aVar.d();
            this.b = aVar.c();
            this.c = aVar.e();
            this.d = aVar.b();
            this.e = Integer.valueOf(aVar.f());
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a
    public Boolean b() {
        return this.d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a
    public xk3 c() {
        return this.b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a
    public CrashlyticsReport.e.d.a.b d() {
        return this.a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a
    public xk3 e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        xk3 xk3Var;
        xk3 xk3Var2;
        Boolean bool;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.e.d.a)) {
            return false;
        }
        CrashlyticsReport.e.d.a aVar = (CrashlyticsReport.e.d.a) obj;
        if (this.a.equals(aVar.d()) && ((xk3Var = this.b) != null ? xk3Var.equals(aVar.c()) : aVar.c() == null) && ((xk3Var2 = this.c) != null ? xk3Var2.equals(aVar.e()) : aVar.e() == null) && ((bool = this.d) != null ? bool.equals(aVar.b()) : aVar.b() == null) && this.e == aVar.f()) {
            return true;
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a
    public int f() {
        return this.e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a
    public CrashlyticsReport.e.d.a.AbstractC0248a g() {
        return new b(this);
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = (this.a.hashCode() ^ 1000003) * 1000003;
        xk3 xk3Var = this.b;
        int i = 0;
        if (xk3Var == null) {
            hashCode = 0;
        } else {
            hashCode = xk3Var.hashCode();
        }
        int i2 = (hashCode3 ^ hashCode) * 1000003;
        xk3 xk3Var2 = this.c;
        if (xk3Var2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = xk3Var2.hashCode();
        }
        int i3 = (i2 ^ hashCode2) * 1000003;
        Boolean bool = this.d;
        if (bool != null) {
            i = bool.hashCode();
        }
        return ((i3 ^ i) * 1000003) ^ this.e;
    }

    public String toString() {
        return "Application{execution=" + this.a + ", customAttributes=" + this.b + ", internalKeys=" + this.c + ", background=" + this.d + ", uiOrientation=" + this.e + "}";
    }

    public l(CrashlyticsReport.e.d.a.b bVar, xk3 xk3Var, xk3 xk3Var2, Boolean bool, int i) {
        this.a = bVar;
        this.b = xk3Var;
        this.c = xk3Var2;
        this.d = bool;
        this.e = i;
    }
}
