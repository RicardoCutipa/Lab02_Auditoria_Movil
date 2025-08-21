package com.google.firebase.crashlytics.internal.model;

import c.b;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import k3.e;
/* loaded from: classes.dex */
final class AutoValue_CrashlyticsReport_Session extends CrashlyticsReport.Session {

    /* renamed from: a  reason: collision with root package name */
    public final String f749a;

    /* renamed from: b  reason: collision with root package name */
    public final String f750b;

    /* renamed from: c  reason: collision with root package name */
    public final long f751c;

    /* renamed from: d  reason: collision with root package name */
    public final Long f752d;
    public final boolean e;

    /* renamed from: f  reason: collision with root package name */
    public final CrashlyticsReport.Session.Application f753f;

    /* renamed from: g  reason: collision with root package name */
    public final CrashlyticsReport.Session.User f754g;

    /* renamed from: h  reason: collision with root package name */
    public final CrashlyticsReport.Session.OperatingSystem f755h;

    /* renamed from: i  reason: collision with root package name */
    public final CrashlyticsReport.Session.Device f756i;

    /* renamed from: j  reason: collision with root package name */
    public final ImmutableList<CrashlyticsReport.Session.Event> f757j;

    /* renamed from: k  reason: collision with root package name */
    public final int f758k;

    /* loaded from: classes.dex */
    public static final class Builder extends CrashlyticsReport.Session.Builder {

        /* renamed from: a  reason: collision with root package name */
        public String f759a;

        /* renamed from: b  reason: collision with root package name */
        public String f760b;

        /* renamed from: c  reason: collision with root package name */
        public Long f761c;

        /* renamed from: d  reason: collision with root package name */
        public Long f762d;
        public Boolean e;

        /* renamed from: f  reason: collision with root package name */
        public CrashlyticsReport.Session.Application f763f;

        /* renamed from: g  reason: collision with root package name */
        public CrashlyticsReport.Session.User f764g;

        /* renamed from: h  reason: collision with root package name */
        public CrashlyticsReport.Session.OperatingSystem f765h;

        /* renamed from: i  reason: collision with root package name */
        public CrashlyticsReport.Session.Device f766i;

        /* renamed from: j  reason: collision with root package name */
        public ImmutableList<CrashlyticsReport.Session.Event> f767j;

        /* renamed from: k  reason: collision with root package name */
        public Integer f768k;

        public Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session build() {
            String str;
            if (this.f759a == null) {
                str = " generator";
            } else {
                str = "";
            }
            if (this.f760b == null) {
                str = e.e(str, " identifier");
            }
            if (this.f761c == null) {
                str = e.e(str, " startedAt");
            }
            if (this.e == null) {
                str = e.e(str, " crashed");
            }
            if (this.f763f == null) {
                str = e.e(str, " app");
            }
            if (this.f768k == null) {
                str = e.e(str, " generatorType");
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session(this.f759a, this.f760b, this.f761c.longValue(), this.f762d, this.e.booleanValue(), this.f763f, this.f764g, this.f765h, this.f766i, this.f767j, this.f768k.intValue());
            }
            throw new IllegalStateException(e.e("Missing required properties:", str));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder setApp(CrashlyticsReport.Session.Application application) {
            if (application != null) {
                this.f763f = application;
                return this;
            }
            throw new NullPointerException("Null app");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder setCrashed(boolean z5) {
            this.e = Boolean.valueOf(z5);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder setDevice(CrashlyticsReport.Session.Device device) {
            this.f766i = device;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder setEndedAt(Long l6) {
            this.f762d = l6;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder setEvents(ImmutableList<CrashlyticsReport.Session.Event> immutableList) {
            this.f767j = immutableList;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder setGenerator(String str) {
            if (str != null) {
                this.f759a = str;
                return this;
            }
            throw new NullPointerException("Null generator");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder setGeneratorType(int i6) {
            this.f768k = Integer.valueOf(i6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder setIdentifier(String str) {
            if (str != null) {
                this.f760b = str;
                return this;
            }
            throw new NullPointerException("Null identifier");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder setOs(CrashlyticsReport.Session.OperatingSystem operatingSystem) {
            this.f765h = operatingSystem;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder setStartedAt(long j6) {
            this.f761c = Long.valueOf(j6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        public CrashlyticsReport.Session.Builder setUser(CrashlyticsReport.Session.User user) {
            this.f764g = user;
            return this;
        }

        public Builder(CrashlyticsReport.Session session) {
            this.f759a = session.getGenerator();
            this.f760b = session.getIdentifier();
            this.f761c = Long.valueOf(session.getStartedAt());
            this.f762d = session.getEndedAt();
            this.e = Boolean.valueOf(session.isCrashed());
            this.f763f = session.getApp();
            this.f764g = session.getUser();
            this.f765h = session.getOs();
            this.f766i = session.getDevice();
            this.f767j = session.getEvents();
            this.f768k = Integer.valueOf(session.getGeneratorType());
        }
    }

    public AutoValue_CrashlyticsReport_Session() {
        throw null;
    }

    public AutoValue_CrashlyticsReport_Session(String str, String str2, long j6, Long l6, boolean z5, CrashlyticsReport.Session.Application application, CrashlyticsReport.Session.User user, CrashlyticsReport.Session.OperatingSystem operatingSystem, CrashlyticsReport.Session.Device device, ImmutableList immutableList, int i6) {
        this.f749a = str;
        this.f750b = str2;
        this.f751c = j6;
        this.f752d = l6;
        this.e = z5;
        this.f753f = application;
        this.f754g = user;
        this.f755h = operatingSystem;
        this.f756i = device;
        this.f757j = immutableList;
        this.f758k = i6;
    }

    public boolean equals(Object obj) {
        Long l6;
        CrashlyticsReport.Session.User user;
        CrashlyticsReport.Session.OperatingSystem operatingSystem;
        CrashlyticsReport.Session.Device device;
        ImmutableList<CrashlyticsReport.Session.Event> immutableList;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session)) {
            return false;
        }
        CrashlyticsReport.Session session = (CrashlyticsReport.Session) obj;
        if (this.f749a.equals(session.getGenerator()) && this.f750b.equals(session.getIdentifier()) && this.f751c == session.getStartedAt() && ((l6 = this.f752d) != null ? l6.equals(session.getEndedAt()) : session.getEndedAt() == null) && this.e == session.isCrashed() && this.f753f.equals(session.getApp()) && ((user = this.f754g) != null ? user.equals(session.getUser()) : session.getUser() == null) && ((operatingSystem = this.f755h) != null ? operatingSystem.equals(session.getOs()) : session.getOs() == null) && ((device = this.f756i) != null ? device.equals(session.getDevice()) : session.getDevice() == null) && ((immutableList = this.f757j) != null ? immutableList.equals(session.getEvents()) : session.getEvents() == null) && this.f758k == session.getGeneratorType()) {
            return true;
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public CrashlyticsReport.Session.Application getApp() {
        return this.f753f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public CrashlyticsReport.Session.Device getDevice() {
        return this.f756i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public Long getEndedAt() {
        return this.f752d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public ImmutableList<CrashlyticsReport.Session.Event> getEvents() {
        return this.f757j;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public String getGenerator() {
        return this.f749a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public int getGeneratorType() {
        return this.f758k;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public String getIdentifier() {
        return this.f750b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public CrashlyticsReport.Session.OperatingSystem getOs() {
        return this.f755h;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public long getStartedAt() {
        return this.f751c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public CrashlyticsReport.Session.User getUser() {
        return this.f754g;
    }

    public int hashCode() {
        int hashCode;
        int i6;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        long j6 = this.f751c;
        int hashCode5 = (((((this.f749a.hashCode() ^ 1000003) * 1000003) ^ this.f750b.hashCode()) * 1000003) ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003;
        Long l6 = this.f752d;
        int i7 = 0;
        if (l6 == null) {
            hashCode = 0;
        } else {
            hashCode = l6.hashCode();
        }
        int i8 = (hashCode5 ^ hashCode) * 1000003;
        if (this.e) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        int hashCode6 = (((i8 ^ i6) * 1000003) ^ this.f753f.hashCode()) * 1000003;
        CrashlyticsReport.Session.User user = this.f754g;
        if (user == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = user.hashCode();
        }
        int i9 = (hashCode6 ^ hashCode2) * 1000003;
        CrashlyticsReport.Session.OperatingSystem operatingSystem = this.f755h;
        if (operatingSystem == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = operatingSystem.hashCode();
        }
        int i10 = (i9 ^ hashCode3) * 1000003;
        CrashlyticsReport.Session.Device device = this.f756i;
        if (device == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = device.hashCode();
        }
        int i11 = (i10 ^ hashCode4) * 1000003;
        ImmutableList<CrashlyticsReport.Session.Event> immutableList = this.f757j;
        if (immutableList != null) {
            i7 = immutableList.hashCode();
        }
        return ((i11 ^ i7) * 1000003) ^ this.f758k;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public boolean isCrashed() {
        return this.e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    public CrashlyticsReport.Session.Builder toBuilder() {
        return new Builder(this);
    }

    public String toString() {
        StringBuilder c6 = b.c("Session{generator=");
        c6.append(this.f749a);
        c6.append(", identifier=");
        c6.append(this.f750b);
        c6.append(", startedAt=");
        c6.append(this.f751c);
        c6.append(", endedAt=");
        c6.append(this.f752d);
        c6.append(", crashed=");
        c6.append(this.e);
        c6.append(", app=");
        c6.append(this.f753f);
        c6.append(", user=");
        c6.append(this.f754g);
        c6.append(", os=");
        c6.append(this.f755h);
        c6.append(", device=");
        c6.append(this.f756i);
        c6.append(", events=");
        c6.append(this.f757j);
        c6.append(", generatorType=");
        c6.append(this.f758k);
        c6.append("}");
        return c6.toString();
    }
}
