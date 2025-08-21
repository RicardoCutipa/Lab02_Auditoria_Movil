package com.google.firebase.crashlytics.internal.model;

import c.b;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import k3.e;
/* loaded from: classes.dex */
final class AutoValue_CrashlyticsReport_Session_Event_Application extends CrashlyticsReport.Session.Event.Application {

    /* renamed from: a  reason: collision with root package name */
    public final CrashlyticsReport.Session.Event.Application.Execution f803a;

    /* renamed from: b  reason: collision with root package name */
    public final ImmutableList<CrashlyticsReport.CustomAttribute> f804b;

    /* renamed from: c  reason: collision with root package name */
    public final Boolean f805c;

    /* renamed from: d  reason: collision with root package name */
    public final int f806d;

    /* loaded from: classes.dex */
    public static final class Builder extends CrashlyticsReport.Session.Event.Application.Builder {

        /* renamed from: a  reason: collision with root package name */
        public CrashlyticsReport.Session.Event.Application.Execution f807a;

        /* renamed from: b  reason: collision with root package name */
        public ImmutableList<CrashlyticsReport.CustomAttribute> f808b;

        /* renamed from: c  reason: collision with root package name */
        public Boolean f809c;

        /* renamed from: d  reason: collision with root package name */
        public Integer f810d;

        public Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder
        public CrashlyticsReport.Session.Event.Application build() {
            String str;
            if (this.f807a == null) {
                str = " execution";
            } else {
                str = "";
            }
            if (this.f810d == null) {
                str = e.e(str, " uiOrientation");
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session_Event_Application(this.f807a, this.f808b, this.f809c, this.f810d.intValue());
            }
            throw new IllegalStateException(e.e("Missing required properties:", str));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder
        public CrashlyticsReport.Session.Event.Application.Builder setBackground(Boolean bool) {
            this.f809c = bool;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder
        public CrashlyticsReport.Session.Event.Application.Builder setCustomAttributes(ImmutableList<CrashlyticsReport.CustomAttribute> immutableList) {
            this.f808b = immutableList;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder
        public CrashlyticsReport.Session.Event.Application.Builder setExecution(CrashlyticsReport.Session.Event.Application.Execution execution) {
            if (execution != null) {
                this.f807a = execution;
                return this;
            }
            throw new NullPointerException("Null execution");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder
        public CrashlyticsReport.Session.Event.Application.Builder setUiOrientation(int i6) {
            this.f810d = Integer.valueOf(i6);
            return this;
        }

        public Builder(CrashlyticsReport.Session.Event.Application application) {
            this.f807a = application.getExecution();
            this.f808b = application.getCustomAttributes();
            this.f809c = application.getBackground();
            this.f810d = Integer.valueOf(application.getUiOrientation());
        }
    }

    public AutoValue_CrashlyticsReport_Session_Event_Application() {
        throw null;
    }

    public AutoValue_CrashlyticsReport_Session_Event_Application(CrashlyticsReport.Session.Event.Application.Execution execution, ImmutableList immutableList, Boolean bool, int i6) {
        this.f803a = execution;
        this.f804b = immutableList;
        this.f805c = bool;
        this.f806d = i6;
    }

    public boolean equals(Object obj) {
        ImmutableList<CrashlyticsReport.CustomAttribute> immutableList;
        Boolean bool;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event.Application)) {
            return false;
        }
        CrashlyticsReport.Session.Event.Application application = (CrashlyticsReport.Session.Event.Application) obj;
        if (this.f803a.equals(application.getExecution()) && ((immutableList = this.f804b) != null ? immutableList.equals(application.getCustomAttributes()) : application.getCustomAttributes() == null) && ((bool = this.f805c) != null ? bool.equals(application.getBackground()) : application.getBackground() == null) && this.f806d == application.getUiOrientation()) {
            return true;
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application
    public Boolean getBackground() {
        return this.f805c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application
    public ImmutableList<CrashlyticsReport.CustomAttribute> getCustomAttributes() {
        return this.f804b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application
    public CrashlyticsReport.Session.Event.Application.Execution getExecution() {
        return this.f803a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application
    public int getUiOrientation() {
        return this.f806d;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = (this.f803a.hashCode() ^ 1000003) * 1000003;
        ImmutableList<CrashlyticsReport.CustomAttribute> immutableList = this.f804b;
        int i6 = 0;
        if (immutableList == null) {
            hashCode = 0;
        } else {
            hashCode = immutableList.hashCode();
        }
        int i7 = (hashCode2 ^ hashCode) * 1000003;
        Boolean bool = this.f805c;
        if (bool != null) {
            i6 = bool.hashCode();
        }
        return ((i7 ^ i6) * 1000003) ^ this.f806d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application
    public CrashlyticsReport.Session.Event.Application.Builder toBuilder() {
        return new Builder(this);
    }

    public String toString() {
        StringBuilder c6 = b.c("Application{execution=");
        c6.append(this.f803a);
        c6.append(", customAttributes=");
        c6.append(this.f804b);
        c6.append(", background=");
        c6.append(this.f805c);
        c6.append(", uiOrientation=");
        c6.append(this.f806d);
        c6.append("}");
        return c6.toString();
    }
}
