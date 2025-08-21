package com.google.firebase.crashlytics.internal.common;

import c.b;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import k3.e;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class AutoValue_CrashlyticsReportWithSessionId extends CrashlyticsReportWithSessionId {

    /* renamed from: a  reason: collision with root package name */
    public final CrashlyticsReport f494a;

    /* renamed from: b  reason: collision with root package name */
    public final String f495b;

    public AutoValue_CrashlyticsReportWithSessionId(CrashlyticsReport crashlyticsReport, String str) {
        if (crashlyticsReport != null) {
            this.f494a = crashlyticsReport;
            if (str != null) {
                this.f495b = str;
                return;
            }
            throw new NullPointerException("Null sessionId");
        }
        throw new NullPointerException("Null report");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReportWithSessionId)) {
            return false;
        }
        CrashlyticsReportWithSessionId crashlyticsReportWithSessionId = (CrashlyticsReportWithSessionId) obj;
        if (this.f494a.equals(crashlyticsReportWithSessionId.getReport()) && this.f495b.equals(crashlyticsReportWithSessionId.getSessionId())) {
            return true;
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId
    public CrashlyticsReport getReport() {
        return this.f494a;
    }

    @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId
    public String getSessionId() {
        return this.f495b;
    }

    public int hashCode() {
        return ((this.f494a.hashCode() ^ 1000003) * 1000003) ^ this.f495b.hashCode();
    }

    public String toString() {
        StringBuilder c6 = b.c("CrashlyticsReportWithSessionId{report=");
        c6.append(this.f494a);
        c6.append(", sessionId=");
        return e.f(c6, this.f495b, "}");
    }
}
