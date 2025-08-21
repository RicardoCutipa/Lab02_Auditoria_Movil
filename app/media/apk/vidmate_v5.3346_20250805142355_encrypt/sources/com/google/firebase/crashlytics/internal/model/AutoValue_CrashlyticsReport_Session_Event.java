package com.google.firebase.crashlytics.internal.model;

import c.b;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import k3.e;
/* loaded from: classes.dex */
final class AutoValue_CrashlyticsReport_Session_Event extends CrashlyticsReport.Session.Event {

    /* renamed from: a  reason: collision with root package name */
    public final long f795a;

    /* renamed from: b  reason: collision with root package name */
    public final String f796b;

    /* renamed from: c  reason: collision with root package name */
    public final CrashlyticsReport.Session.Event.Application f797c;

    /* renamed from: d  reason: collision with root package name */
    public final CrashlyticsReport.Session.Event.Device f798d;
    public final CrashlyticsReport.Session.Event.Log e;

    /* loaded from: classes.dex */
    public static final class Builder extends CrashlyticsReport.Session.Event.Builder {

        /* renamed from: a  reason: collision with root package name */
        public Long f799a;

        /* renamed from: b  reason: collision with root package name */
        public String f800b;

        /* renamed from: c  reason: collision with root package name */
        public CrashlyticsReport.Session.Event.Application f801c;

        /* renamed from: d  reason: collision with root package name */
        public CrashlyticsReport.Session.Event.Device f802d;
        public CrashlyticsReport.Session.Event.Log e;

        public Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        public CrashlyticsReport.Session.Event build() {
            String str;
            if (this.f799a == null) {
                str = " timestamp";
            } else {
                str = "";
            }
            if (this.f800b == null) {
                str = e.e(str, " type");
            }
            if (this.f801c == null) {
                str = e.e(str, " app");
            }
            if (this.f802d == null) {
                str = e.e(str, " device");
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session_Event(this.f799a.longValue(), this.f800b, this.f801c, this.f802d, this.e);
            }
            throw new IllegalStateException(e.e("Missing required properties:", str));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        public CrashlyticsReport.Session.Event.Builder setApp(CrashlyticsReport.Session.Event.Application application) {
            if (application != null) {
                this.f801c = application;
                return this;
            }
            throw new NullPointerException("Null app");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        public CrashlyticsReport.Session.Event.Builder setDevice(CrashlyticsReport.Session.Event.Device device) {
            if (device != null) {
                this.f802d = device;
                return this;
            }
            throw new NullPointerException("Null device");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        public CrashlyticsReport.Session.Event.Builder setLog(CrashlyticsReport.Session.Event.Log log) {
            this.e = log;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        public CrashlyticsReport.Session.Event.Builder setTimestamp(long j6) {
            this.f799a = Long.valueOf(j6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        public CrashlyticsReport.Session.Event.Builder setType(String str) {
            if (str != null) {
                this.f800b = str;
                return this;
            }
            throw new NullPointerException("Null type");
        }

        public Builder(CrashlyticsReport.Session.Event event) {
            this.f799a = Long.valueOf(event.getTimestamp());
            this.f800b = event.getType();
            this.f801c = event.getApp();
            this.f802d = event.getDevice();
            this.e = event.getLog();
        }
    }

    public AutoValue_CrashlyticsReport_Session_Event(long j6, String str, CrashlyticsReport.Session.Event.Application application, CrashlyticsReport.Session.Event.Device device, CrashlyticsReport.Session.Event.Log log) {
        this.f795a = j6;
        this.f796b = str;
        this.f797c = application;
        this.f798d = device;
        this.e = log;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event)) {
            return false;
        }
        CrashlyticsReport.Session.Event event = (CrashlyticsReport.Session.Event) obj;
        if (this.f795a == event.getTimestamp() && this.f796b.equals(event.getType()) && this.f797c.equals(event.getApp()) && this.f798d.equals(event.getDevice())) {
            CrashlyticsReport.Session.Event.Log log = this.e;
            if (log == null) {
                if (event.getLog() == null) {
                    return true;
                }
            } else if (log.equals(event.getLog())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    public CrashlyticsReport.Session.Event.Application getApp() {
        return this.f797c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    public CrashlyticsReport.Session.Event.Device getDevice() {
        return this.f798d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    public CrashlyticsReport.Session.Event.Log getLog() {
        return this.e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    public long getTimestamp() {
        return this.f795a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    public String getType() {
        return this.f796b;
    }

    public int hashCode() {
        int hashCode;
        long j6 = this.f795a;
        int hashCode2 = (((((((((int) (j6 ^ (j6 >>> 32))) ^ 1000003) * 1000003) ^ this.f796b.hashCode()) * 1000003) ^ this.f797c.hashCode()) * 1000003) ^ this.f798d.hashCode()) * 1000003;
        CrashlyticsReport.Session.Event.Log log = this.e;
        if (log == null) {
            hashCode = 0;
        } else {
            hashCode = log.hashCode();
        }
        return hashCode ^ hashCode2;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    public CrashlyticsReport.Session.Event.Builder toBuilder() {
        return new Builder(this);
    }

    public String toString() {
        StringBuilder c6 = b.c("Event{timestamp=");
        c6.append(this.f795a);
        c6.append(", type=");
        c6.append(this.f796b);
        c6.append(", app=");
        c6.append(this.f797c);
        c6.append(", device=");
        c6.append(this.f798d);
        c6.append(", log=");
        c6.append(this.e);
        c6.append("}");
        return c6.toString();
    }
}
