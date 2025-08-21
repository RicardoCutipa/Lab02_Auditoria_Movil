package com.google.firebase.crashlytics.internal.model;

import c.b;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import k3.e;
/* loaded from: classes.dex */
final class AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame extends CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame {

    /* renamed from: a  reason: collision with root package name */
    public final long f847a;

    /* renamed from: b  reason: collision with root package name */
    public final String f848b;

    /* renamed from: c  reason: collision with root package name */
    public final String f849c;

    /* renamed from: d  reason: collision with root package name */
    public final long f850d;
    public final int e;

    /* loaded from: classes.dex */
    public static final class Builder extends CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder {

        /* renamed from: a  reason: collision with root package name */
        public Long f851a;

        /* renamed from: b  reason: collision with root package name */
        public String f852b;

        /* renamed from: c  reason: collision with root package name */
        public String f853c;

        /* renamed from: d  reason: collision with root package name */
        public Long f854d;
        public Integer e;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame build() {
            String str;
            if (this.f851a == null) {
                str = " pc";
            } else {
                str = "";
            }
            if (this.f852b == null) {
                str = e.e(str, " symbol");
            }
            if (this.f854d == null) {
                str = e.e(str, " offset");
            }
            if (this.e == null) {
                str = e.e(str, " importance");
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame(this.f851a.longValue(), this.f852b, this.f853c, this.f854d.longValue(), this.e.intValue());
            }
            throw new IllegalStateException(e.e("Missing required properties:", str));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder setFile(String str) {
            this.f853c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder setImportance(int i6) {
            this.e = Integer.valueOf(i6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder setOffset(long j6) {
            this.f854d = Long.valueOf(j6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder setPc(long j6) {
            this.f851a = Long.valueOf(j6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder setSymbol(String str) {
            if (str != null) {
                this.f852b = str;
                return this;
            }
            throw new NullPointerException("Null symbol");
        }
    }

    public AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame(long j6, String str, String str2, long j7, int i6) {
        this.f847a = j6;
        this.f848b = str;
        this.f849c = str2;
        this.f850d = j7;
        this.e = i6;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame)) {
            return false;
        }
        CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame frame = (CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame) obj;
        if (this.f847a == frame.getPc() && this.f848b.equals(frame.getSymbol()) && ((str = this.f849c) != null ? str.equals(frame.getFile()) : frame.getFile() == null) && this.f850d == frame.getOffset() && this.e == frame.getImportance()) {
            return true;
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame
    public String getFile() {
        return this.f849c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame
    public int getImportance() {
        return this.e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame
    public long getOffset() {
        return this.f850d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame
    public long getPc() {
        return this.f847a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame
    public String getSymbol() {
        return this.f848b;
    }

    public int hashCode() {
        int hashCode;
        long j6 = this.f847a;
        int hashCode2 = (((((int) (j6 ^ (j6 >>> 32))) ^ 1000003) * 1000003) ^ this.f848b.hashCode()) * 1000003;
        String str = this.f849c;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        long j7 = this.f850d;
        return this.e ^ ((((hashCode2 ^ hashCode) * 1000003) ^ ((int) ((j7 >>> 32) ^ j7))) * 1000003);
    }

    public String toString() {
        StringBuilder c6 = b.c("Frame{pc=");
        c6.append(this.f847a);
        c6.append(", symbol=");
        c6.append(this.f848b);
        c6.append(", file=");
        c6.append(this.f849c);
        c6.append(", offset=");
        c6.append(this.f850d);
        c6.append(", importance=");
        c6.append(this.e);
        c6.append("}");
        return c6.toString();
    }
}
