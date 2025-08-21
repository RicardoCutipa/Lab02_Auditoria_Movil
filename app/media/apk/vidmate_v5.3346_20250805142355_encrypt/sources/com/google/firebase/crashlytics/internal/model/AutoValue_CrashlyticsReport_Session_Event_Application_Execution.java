package com.google.firebase.crashlytics.internal.model;

import c.b;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import k3.e;
/* loaded from: classes.dex */
final class AutoValue_CrashlyticsReport_Session_Event_Application_Execution extends CrashlyticsReport.Session.Event.Application.Execution {

    /* renamed from: a  reason: collision with root package name */
    public final ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.Thread> f811a;

    /* renamed from: b  reason: collision with root package name */
    public final CrashlyticsReport.Session.Event.Application.Execution.Exception f812b;

    /* renamed from: c  reason: collision with root package name */
    public final CrashlyticsReport.Session.Event.Application.Execution.Signal f813c;

    /* renamed from: d  reason: collision with root package name */
    public final ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.BinaryImage> f814d;

    /* loaded from: classes.dex */
    public static final class Builder extends CrashlyticsReport.Session.Event.Application.Execution.Builder {

        /* renamed from: a  reason: collision with root package name */
        public ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.Thread> f815a;

        /* renamed from: b  reason: collision with root package name */
        public CrashlyticsReport.Session.Event.Application.Execution.Exception f816b;

        /* renamed from: c  reason: collision with root package name */
        public CrashlyticsReport.Session.Event.Application.Execution.Signal f817c;

        /* renamed from: d  reason: collision with root package name */
        public ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.BinaryImage> f818d;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder
        public CrashlyticsReport.Session.Event.Application.Execution build() {
            String str;
            if (this.f815a == null) {
                str = " threads";
            } else {
                str = "";
            }
            if (this.f816b == null) {
                str = e.e(str, " exception");
            }
            if (this.f817c == null) {
                str = e.e(str, " signal");
            }
            if (this.f818d == null) {
                str = e.e(str, " binaries");
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session_Event_Application_Execution(this.f815a, this.f816b, this.f817c, this.f818d);
            }
            throw new IllegalStateException(e.e("Missing required properties:", str));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Builder setBinaries(ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.BinaryImage> immutableList) {
            if (immutableList != null) {
                this.f818d = immutableList;
                return this;
            }
            throw new NullPointerException("Null binaries");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Builder setException(CrashlyticsReport.Session.Event.Application.Execution.Exception exception) {
            if (exception != null) {
                this.f816b = exception;
                return this;
            }
            throw new NullPointerException("Null exception");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Builder setSignal(CrashlyticsReport.Session.Event.Application.Execution.Signal signal) {
            if (signal != null) {
                this.f817c = signal;
                return this;
            }
            throw new NullPointerException("Null signal");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Builder setThreads(ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.Thread> immutableList) {
            if (immutableList != null) {
                this.f815a = immutableList;
                return this;
            }
            throw new NullPointerException("Null threads");
        }
    }

    public AutoValue_CrashlyticsReport_Session_Event_Application_Execution() {
        throw null;
    }

    public AutoValue_CrashlyticsReport_Session_Event_Application_Execution(ImmutableList immutableList, CrashlyticsReport.Session.Event.Application.Execution.Exception exception, CrashlyticsReport.Session.Event.Application.Execution.Signal signal, ImmutableList immutableList2) {
        this.f811a = immutableList;
        this.f812b = exception;
        this.f813c = signal;
        this.f814d = immutableList2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event.Application.Execution)) {
            return false;
        }
        CrashlyticsReport.Session.Event.Application.Execution execution = (CrashlyticsReport.Session.Event.Application.Execution) obj;
        if (this.f811a.equals(execution.getThreads()) && this.f812b.equals(execution.getException()) && this.f813c.equals(execution.getSignal()) && this.f814d.equals(execution.getBinaries())) {
            return true;
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution
    public ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.BinaryImage> getBinaries() {
        return this.f814d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution
    public CrashlyticsReport.Session.Event.Application.Execution.Exception getException() {
        return this.f812b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution
    public CrashlyticsReport.Session.Event.Application.Execution.Signal getSignal() {
        return this.f813c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution
    public ImmutableList<CrashlyticsReport.Session.Event.Application.Execution.Thread> getThreads() {
        return this.f811a;
    }

    public int hashCode() {
        return ((((((this.f811a.hashCode() ^ 1000003) * 1000003) ^ this.f812b.hashCode()) * 1000003) ^ this.f813c.hashCode()) * 1000003) ^ this.f814d.hashCode();
    }

    public String toString() {
        StringBuilder c6 = b.c("Execution{threads=");
        c6.append(this.f811a);
        c6.append(", exception=");
        c6.append(this.f812b);
        c6.append(", signal=");
        c6.append(this.f813c);
        c6.append(", binaries=");
        c6.append(this.f814d);
        c6.append("}");
        return c6.toString();
    }
}
