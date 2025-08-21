package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import o.xk3;
/* loaded from: classes2.dex */
public final class q extends CrashlyticsReport.e.d.a.b.AbstractC0255e {
    public final String a;
    public final int b;
    public final xk3 c;

    /* loaded from: classes2.dex */
    public static final class b extends CrashlyticsReport.e.d.a.b.AbstractC0255e.AbstractC0256a {
        public String a;
        public Integer b;
        public xk3 c;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0255e.AbstractC0256a
        public CrashlyticsReport.e.d.a.b.AbstractC0255e a() {
            String str = "";
            if (this.a == null) {
                str = " name";
            }
            if (this.b == null) {
                str = str + " importance";
            }
            if (this.c == null) {
                str = str + " frames";
            }
            if (str.isEmpty()) {
                return new q(this.a, this.b.intValue(), this.c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0255e.AbstractC0256a
        public CrashlyticsReport.e.d.a.b.AbstractC0255e.AbstractC0256a b(xk3 xk3Var) {
            if (xk3Var != null) {
                this.c = xk3Var;
                return this;
            }
            throw new NullPointerException("Null frames");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0255e.AbstractC0256a
        public CrashlyticsReport.e.d.a.b.AbstractC0255e.AbstractC0256a c(int i) {
            this.b = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0255e.AbstractC0256a
        public CrashlyticsReport.e.d.a.b.AbstractC0255e.AbstractC0256a d(String str) {
            if (str != null) {
                this.a = str;
                return this;
            }
            throw new NullPointerException("Null name");
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0255e
    public xk3 b() {
        return this.c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0255e
    public int c() {
        return this.b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0255e
    public String d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.e.d.a.b.AbstractC0255e)) {
            return false;
        }
        CrashlyticsReport.e.d.a.b.AbstractC0255e abstractC0255e = (CrashlyticsReport.e.d.a.b.AbstractC0255e) obj;
        if (this.a.equals(abstractC0255e.d()) && this.b == abstractC0255e.c() && this.c.equals(abstractC0255e.b())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode();
    }

    public String toString() {
        return "Thread{name=" + this.a + ", importance=" + this.b + ", frames=" + this.c + "}";
    }

    public q(String str, int i, xk3 xk3Var) {
        this.a = str;
        this.b = i;
        this.c = xk3Var;
    }
}
