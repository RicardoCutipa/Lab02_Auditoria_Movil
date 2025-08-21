package com.google.firebase.crashlytics.internal.model;

import c.b;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import k3.e;
/* loaded from: classes.dex */
final class AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception extends CrashlyticsReport.Session.Event.Application.Execution.Exception {

    /* renamed from: a  reason: collision with root package name */
    public final String f827a;

    /* renamed from: b  reason: collision with root package name */
    public final String f828b;

    /* renamed from: c  reason: collision with root package name */
    public final ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame> f829c;

    /* renamed from: d  reason: collision with root package name */
    public final CrashlyticsReport.Session.Event.Application.Execution.Exception f830d;
    public final int e;

    /* loaded from: classes.dex */
    public static final class Builder extends CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder {

        /* renamed from: a  reason: collision with root package name */
        public String f831a;

        /* renamed from: b  reason: collision with root package name */
        public String f832b;

        /* renamed from: c  reason: collision with root package name */
        public ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame> f833c;

        /* renamed from: d  reason: collision with root package name */
        public CrashlyticsReport.Session.Event.Application.Execution.Exception f834d;
        public Integer e;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Exception build() {
            String str;
            if (this.f831a == null) {
                str = " type";
            } else {
                str = "";
            }
            if (this.f833c == null) {
                str = e.e(str, " frames");
            }
            if (this.e == null) {
                str = e.e(str, " overflowCount");
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception(this.f831a, this.f832b, this.f833c, this.f834d, this.e.intValue());
            }
            throw new IllegalStateException(e.e("Missing required properties:", str));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder setCausedBy(CrashlyticsReport.Session.Event.Application.Execution.Exception exception) {
            this.f834d = exception;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder setFrames(ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame> immutableList) {
            if (immutableList != null) {
                this.f833c = immutableList;
                return this;
            }
            throw new NullPointerException("Null frames");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder setOverflowCount(int i6) {
            this.e = Integer.valueOf(i6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder setReason(String str) {
            this.f832b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder setType(String str) {
            if (str != null) {
                this.f831a = str;
                return this;
            }
            throw new NullPointerException("Null type");
        }
    }

    public AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception() {
        throw null;
    }

    public AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception(String str, String str2, ImmutableList immutableList, CrashlyticsReport.Session.Event.Application.Execution.Exception exception, int i6) {
        this.f827a = str;
        this.f828b = str2;
        this.f829c = immutableList;
        this.f830d = exception;
        this.e = i6;
    }

    public boolean equals(Object obj) {
        String str;
        CrashlyticsReport.Session.Event.Application.Execution.Exception exception;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event.Application.Execution.Exception)) {
            return false;
        }
        CrashlyticsReport.Session.Event.Application.Execution.Exception exception2 = (CrashlyticsReport.Session.Event.Application.Execution.Exception) obj;
        if (this.f827a.equals(exception2.getType()) && ((str = this.f828b) != null ? str.equals(exception2.getReason()) : exception2.getReason() == null) && this.f829c.equals(exception2.getFrames()) && ((exception = this.f830d) != null ? exception.equals(exception2.getCausedBy()) : exception2.getCausedBy() == null) && this.e == exception2.getOverflowCount()) {
            return true;
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception
    public CrashlyticsReport.Session.Event.Application.Execution.Exception getCausedBy() {
        return this.f830d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception
    public ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame> getFrames() {
        return this.f829c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception
    public int getOverflowCount() {
        return this.e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception
    public String getReason() {
        return this.f828b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception
    public String getType() {
        return this.f827a;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = (this.f827a.hashCode() ^ 1000003) * 1000003;
        String str = this.f828b;
        int i6 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int hashCode3 = (((hashCode2 ^ hashCode) * 1000003) ^ this.f829c.hashCode()) * 1000003;
        CrashlyticsReport.Session.Event.Application.Execution.Exception exception = this.f830d;
        if (exception != null) {
            i6 = exception.hashCode();
        }
        return ((hashCode3 ^ i6) * 1000003) ^ this.e;
    }

    public String toString() {
        StringBuilder c6 = b.c("Exception{type=");
        c6.append(this.f827a);
        c6.append(", reason=");
        c6.append(this.f828b);
        c6.append(", frames=");
        c6.append(this.f829c);
        c6.append(", causedBy=");
        c6.append(this.f830d);
        c6.append(", overflowCount=");
        c6.append(this.e);
        c6.append("}");
        return c6.toString();
    }
}
