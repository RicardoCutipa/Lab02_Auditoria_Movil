package com.google.firebase.crashlytics.internal.model;

import c.b;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import k3.e;
/* loaded from: classes.dex */
final class AutoValue_CrashlyticsReport_Session_Application extends CrashlyticsReport.Session.Application {

    /* renamed from: a  reason: collision with root package name */
    public final String f769a;

    /* renamed from: b  reason: collision with root package name */
    public final String f770b;

    /* renamed from: c  reason: collision with root package name */
    public final String f771c;

    /* renamed from: d  reason: collision with root package name */
    public final CrashlyticsReport.Session.Application.Organization f772d;
    public final String e;

    /* loaded from: classes.dex */
    public static final class Builder extends CrashlyticsReport.Session.Application.Builder {

        /* renamed from: a  reason: collision with root package name */
        public String f773a;

        /* renamed from: b  reason: collision with root package name */
        public String f774b;

        /* renamed from: c  reason: collision with root package name */
        public String f775c;

        /* renamed from: d  reason: collision with root package name */
        public CrashlyticsReport.Session.Application.Organization f776d;
        public String e;

        public Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        public CrashlyticsReport.Session.Application build() {
            String str;
            if (this.f773a == null) {
                str = " identifier";
            } else {
                str = "";
            }
            if (this.f774b == null) {
                str = e.e(str, " version");
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session_Application(this.f773a, this.f774b, this.f775c, this.f776d, this.e);
            }
            throw new IllegalStateException(e.e("Missing required properties:", str));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        public CrashlyticsReport.Session.Application.Builder setDisplayVersion(String str) {
            this.f775c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        public CrashlyticsReport.Session.Application.Builder setIdentifier(String str) {
            if (str != null) {
                this.f773a = str;
                return this;
            }
            throw new NullPointerException("Null identifier");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        public CrashlyticsReport.Session.Application.Builder setInstallationUuid(String str) {
            this.e = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        public CrashlyticsReport.Session.Application.Builder setOrganization(CrashlyticsReport.Session.Application.Organization organization) {
            this.f776d = organization;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        public CrashlyticsReport.Session.Application.Builder setVersion(String str) {
            if (str != null) {
                this.f774b = str;
                return this;
            }
            throw new NullPointerException("Null version");
        }

        public Builder(CrashlyticsReport.Session.Application application) {
            this.f773a = application.getIdentifier();
            this.f774b = application.getVersion();
            this.f775c = application.getDisplayVersion();
            this.f776d = application.getOrganization();
            this.e = application.getInstallationUuid();
        }
    }

    public AutoValue_CrashlyticsReport_Session_Application(String str, String str2, String str3, CrashlyticsReport.Session.Application.Organization organization, String str4) {
        this.f769a = str;
        this.f770b = str2;
        this.f771c = str3;
        this.f772d = organization;
        this.e = str4;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    public final CrashlyticsReport.Session.Application.Builder a() {
        return new Builder(this);
    }

    public boolean equals(Object obj) {
        String str;
        CrashlyticsReport.Session.Application.Organization organization;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Application)) {
            return false;
        }
        CrashlyticsReport.Session.Application application = (CrashlyticsReport.Session.Application) obj;
        if (this.f769a.equals(application.getIdentifier()) && this.f770b.equals(application.getVersion()) && ((str = this.f771c) != null ? str.equals(application.getDisplayVersion()) : application.getDisplayVersion() == null) && ((organization = this.f772d) != null ? organization.equals(application.getOrganization()) : application.getOrganization() == null)) {
            String str2 = this.e;
            if (str2 == null) {
                if (application.getInstallationUuid() == null) {
                    return true;
                }
            } else if (str2.equals(application.getInstallationUuid())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    public String getDisplayVersion() {
        return this.f771c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    public String getIdentifier() {
        return this.f769a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    public String getInstallationUuid() {
        return this.e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    public CrashlyticsReport.Session.Application.Organization getOrganization() {
        return this.f772d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    public String getVersion() {
        return this.f770b;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = (((this.f769a.hashCode() ^ 1000003) * 1000003) ^ this.f770b.hashCode()) * 1000003;
        String str = this.f771c;
        int i6 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i7 = (hashCode3 ^ hashCode) * 1000003;
        CrashlyticsReport.Session.Application.Organization organization = this.f772d;
        if (organization == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = organization.hashCode();
        }
        int i8 = (i7 ^ hashCode2) * 1000003;
        String str2 = this.e;
        if (str2 != null) {
            i6 = str2.hashCode();
        }
        return i8 ^ i6;
    }

    public String toString() {
        StringBuilder c6 = b.c("Application{identifier=");
        c6.append(this.f769a);
        c6.append(", version=");
        c6.append(this.f770b);
        c6.append(", displayVersion=");
        c6.append(this.f771c);
        c6.append(", organization=");
        c6.append(this.f772d);
        c6.append(", installationUuid=");
        return e.f(c6, this.e, "}");
    }
}
