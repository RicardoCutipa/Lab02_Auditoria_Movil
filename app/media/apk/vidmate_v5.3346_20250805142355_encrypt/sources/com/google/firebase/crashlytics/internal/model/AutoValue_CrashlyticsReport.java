package com.google.firebase.crashlytics.internal.model;

import c.b;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import k3.e;
/* loaded from: classes.dex */
final class AutoValue_CrashlyticsReport extends CrashlyticsReport {

    /* renamed from: b  reason: collision with root package name */
    public final String f723b;

    /* renamed from: c  reason: collision with root package name */
    public final String f724c;

    /* renamed from: d  reason: collision with root package name */
    public final int f725d;
    public final String e;

    /* renamed from: f  reason: collision with root package name */
    public final String f726f;

    /* renamed from: g  reason: collision with root package name */
    public final String f727g;

    /* renamed from: h  reason: collision with root package name */
    public final CrashlyticsReport.Session f728h;

    /* renamed from: i  reason: collision with root package name */
    public final CrashlyticsReport.FilesPayload f729i;

    /* loaded from: classes.dex */
    public static final class Builder extends CrashlyticsReport.Builder {

        /* renamed from: a  reason: collision with root package name */
        public String f730a;

        /* renamed from: b  reason: collision with root package name */
        public String f731b;

        /* renamed from: c  reason: collision with root package name */
        public Integer f732c;

        /* renamed from: d  reason: collision with root package name */
        public String f733d;
        public String e;

        /* renamed from: f  reason: collision with root package name */
        public String f734f;

        /* renamed from: g  reason: collision with root package name */
        public CrashlyticsReport.Session f735g;

        /* renamed from: h  reason: collision with root package name */
        public CrashlyticsReport.FilesPayload f736h;

        public Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport build() {
            String str;
            if (this.f730a == null) {
                str = " sdkVersion";
            } else {
                str = "";
            }
            if (this.f731b == null) {
                str = e.e(str, " gmpAppId");
            }
            if (this.f732c == null) {
                str = e.e(str, " platform");
            }
            if (this.f733d == null) {
                str = e.e(str, " installationUuid");
            }
            if (this.e == null) {
                str = e.e(str, " buildVersion");
            }
            if (this.f734f == null) {
                str = e.e(str, " displayVersion");
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport(this.f730a, this.f731b, this.f732c.intValue(), this.f733d, this.e, this.f734f, this.f735g, this.f736h);
            }
            throw new IllegalStateException(e.e("Missing required properties:", str));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder setBuildVersion(String str) {
            if (str != null) {
                this.e = str;
                return this;
            }
            throw new NullPointerException("Null buildVersion");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder setDisplayVersion(String str) {
            if (str != null) {
                this.f734f = str;
                return this;
            }
            throw new NullPointerException("Null displayVersion");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder setGmpAppId(String str) {
            if (str != null) {
                this.f731b = str;
                return this;
            }
            throw new NullPointerException("Null gmpAppId");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder setInstallationUuid(String str) {
            if (str != null) {
                this.f733d = str;
                return this;
            }
            throw new NullPointerException("Null installationUuid");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder setNdkPayload(CrashlyticsReport.FilesPayload filesPayload) {
            this.f736h = filesPayload;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder setPlatform(int i6) {
            this.f732c = Integer.valueOf(i6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder setSdkVersion(String str) {
            if (str != null) {
                this.f730a = str;
                return this;
            }
            throw new NullPointerException("Null sdkVersion");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        public CrashlyticsReport.Builder setSession(CrashlyticsReport.Session session) {
            this.f735g = session;
            return this;
        }

        public Builder(CrashlyticsReport crashlyticsReport) {
            this.f730a = crashlyticsReport.getSdkVersion();
            this.f731b = crashlyticsReport.getGmpAppId();
            this.f732c = Integer.valueOf(crashlyticsReport.getPlatform());
            this.f733d = crashlyticsReport.getInstallationUuid();
            this.e = crashlyticsReport.getBuildVersion();
            this.f734f = crashlyticsReport.getDisplayVersion();
            this.f735g = crashlyticsReport.getSession();
            this.f736h = crashlyticsReport.getNdkPayload();
        }
    }

    public AutoValue_CrashlyticsReport(String str, String str2, int i6, String str3, String str4, String str5, CrashlyticsReport.Session session, CrashlyticsReport.FilesPayload filesPayload) {
        this.f723b = str;
        this.f724c = str2;
        this.f725d = i6;
        this.e = str3;
        this.f726f = str4;
        this.f727g = str5;
        this.f728h = session;
        this.f729i = filesPayload;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public final CrashlyticsReport.Builder a() {
        return new Builder(this);
    }

    public boolean equals(Object obj) {
        CrashlyticsReport.Session session;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport)) {
            return false;
        }
        CrashlyticsReport crashlyticsReport = (CrashlyticsReport) obj;
        if (this.f723b.equals(crashlyticsReport.getSdkVersion()) && this.f724c.equals(crashlyticsReport.getGmpAppId()) && this.f725d == crashlyticsReport.getPlatform() && this.e.equals(crashlyticsReport.getInstallationUuid()) && this.f726f.equals(crashlyticsReport.getBuildVersion()) && this.f727g.equals(crashlyticsReport.getDisplayVersion()) && ((session = this.f728h) != null ? session.equals(crashlyticsReport.getSession()) : crashlyticsReport.getSession() == null)) {
            CrashlyticsReport.FilesPayload filesPayload = this.f729i;
            if (filesPayload == null) {
                if (crashlyticsReport.getNdkPayload() == null) {
                    return true;
                }
            } else if (filesPayload.equals(crashlyticsReport.getNdkPayload())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public String getBuildVersion() {
        return this.f726f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public String getDisplayVersion() {
        return this.f727g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public String getGmpAppId() {
        return this.f724c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public String getInstallationUuid() {
        return this.e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public CrashlyticsReport.FilesPayload getNdkPayload() {
        return this.f729i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public int getPlatform() {
        return this.f725d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public String getSdkVersion() {
        return this.f723b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    public CrashlyticsReport.Session getSession() {
        return this.f728h;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = (((((((((((this.f723b.hashCode() ^ 1000003) * 1000003) ^ this.f724c.hashCode()) * 1000003) ^ this.f725d) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f726f.hashCode()) * 1000003) ^ this.f727g.hashCode()) * 1000003;
        CrashlyticsReport.Session session = this.f728h;
        int i6 = 0;
        if (session == null) {
            hashCode = 0;
        } else {
            hashCode = session.hashCode();
        }
        int i7 = (hashCode2 ^ hashCode) * 1000003;
        CrashlyticsReport.FilesPayload filesPayload = this.f729i;
        if (filesPayload != null) {
            i6 = filesPayload.hashCode();
        }
        return i7 ^ i6;
    }

    public String toString() {
        StringBuilder c6 = b.c("CrashlyticsReport{sdkVersion=");
        c6.append(this.f723b);
        c6.append(", gmpAppId=");
        c6.append(this.f724c);
        c6.append(", platform=");
        c6.append(this.f725d);
        c6.append(", installationUuid=");
        c6.append(this.e);
        c6.append(", buildVersion=");
        c6.append(this.f726f);
        c6.append(", displayVersion=");
        c6.append(this.f727g);
        c6.append(", session=");
        c6.append(this.f728h);
        c6.append(", ndkPayload=");
        c6.append(this.f729i);
        c6.append("}");
        return c6.toString();
    }
}
