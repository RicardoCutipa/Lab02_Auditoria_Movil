package com.google.firebase.crashlytics.internal.model;

import c.b;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import k3.e;
/* loaded from: classes.dex */
final class AutoValue_CrashlyticsReport_Session_OperatingSystem extends CrashlyticsReport.Session.OperatingSystem {

    /* renamed from: a  reason: collision with root package name */
    public final int f867a;

    /* renamed from: b  reason: collision with root package name */
    public final String f868b;

    /* renamed from: c  reason: collision with root package name */
    public final String f869c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f870d;

    /* loaded from: classes.dex */
    public static final class Builder extends CrashlyticsReport.Session.OperatingSystem.Builder {

        /* renamed from: a  reason: collision with root package name */
        public Integer f871a;

        /* renamed from: b  reason: collision with root package name */
        public String f872b;

        /* renamed from: c  reason: collision with root package name */
        public String f873c;

        /* renamed from: d  reason: collision with root package name */
        public Boolean f874d;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder
        public CrashlyticsReport.Session.OperatingSystem build() {
            String str;
            if (this.f871a == null) {
                str = " platform";
            } else {
                str = "";
            }
            if (this.f872b == null) {
                str = e.e(str, " version");
            }
            if (this.f873c == null) {
                str = e.e(str, " buildVersion");
            }
            if (this.f874d == null) {
                str = e.e(str, " jailbroken");
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session_OperatingSystem(this.f871a.intValue(), this.f872b, this.f873c, this.f874d.booleanValue());
            }
            throw new IllegalStateException(e.e("Missing required properties:", str));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder
        public CrashlyticsReport.Session.OperatingSystem.Builder setBuildVersion(String str) {
            if (str != null) {
                this.f873c = str;
                return this;
            }
            throw new NullPointerException("Null buildVersion");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder
        public CrashlyticsReport.Session.OperatingSystem.Builder setJailbroken(boolean z5) {
            this.f874d = Boolean.valueOf(z5);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder
        public CrashlyticsReport.Session.OperatingSystem.Builder setPlatform(int i6) {
            this.f871a = Integer.valueOf(i6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder
        public CrashlyticsReport.Session.OperatingSystem.Builder setVersion(String str) {
            if (str != null) {
                this.f872b = str;
                return this;
            }
            throw new NullPointerException("Null version");
        }
    }

    public AutoValue_CrashlyticsReport_Session_OperatingSystem(int i6, String str, String str2, boolean z5) {
        this.f867a = i6;
        this.f868b = str;
        this.f869c = str2;
        this.f870d = z5;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.OperatingSystem)) {
            return false;
        }
        CrashlyticsReport.Session.OperatingSystem operatingSystem = (CrashlyticsReport.Session.OperatingSystem) obj;
        if (this.f867a == operatingSystem.getPlatform() && this.f868b.equals(operatingSystem.getVersion()) && this.f869c.equals(operatingSystem.getBuildVersion()) && this.f870d == operatingSystem.isJailbroken()) {
            return true;
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem
    public String getBuildVersion() {
        return this.f869c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem
    public int getPlatform() {
        return this.f867a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem
    public String getVersion() {
        return this.f868b;
    }

    public int hashCode() {
        int i6;
        int hashCode = (((((this.f867a ^ 1000003) * 1000003) ^ this.f868b.hashCode()) * 1000003) ^ this.f869c.hashCode()) * 1000003;
        if (this.f870d) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return hashCode ^ i6;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem
    public boolean isJailbroken() {
        return this.f870d;
    }

    public String toString() {
        StringBuilder c6 = b.c("OperatingSystem{platform=");
        c6.append(this.f867a);
        c6.append(", version=");
        c6.append(this.f868b);
        c6.append(", buildVersion=");
        c6.append(this.f869c);
        c6.append(", jailbroken=");
        c6.append(this.f870d);
        c6.append("}");
        return c6.toString();
    }
}
