package com.google.firebase.crashlytics.internal.model;

import c.b;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import k3.e;
/* loaded from: classes.dex */
final class AutoValue_CrashlyticsReport_Session_Device extends CrashlyticsReport.Session.Device {

    /* renamed from: a  reason: collision with root package name */
    public final int f779a;

    /* renamed from: b  reason: collision with root package name */
    public final String f780b;

    /* renamed from: c  reason: collision with root package name */
    public final int f781c;

    /* renamed from: d  reason: collision with root package name */
    public final long f782d;
    public final long e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f783f;

    /* renamed from: g  reason: collision with root package name */
    public final int f784g;

    /* renamed from: h  reason: collision with root package name */
    public final String f785h;

    /* renamed from: i  reason: collision with root package name */
    public final String f786i;

    /* loaded from: classes.dex */
    public static final class Builder extends CrashlyticsReport.Session.Device.Builder {

        /* renamed from: a  reason: collision with root package name */
        public Integer f787a;

        /* renamed from: b  reason: collision with root package name */
        public String f788b;

        /* renamed from: c  reason: collision with root package name */
        public Integer f789c;

        /* renamed from: d  reason: collision with root package name */
        public Long f790d;
        public Long e;

        /* renamed from: f  reason: collision with root package name */
        public Boolean f791f;

        /* renamed from: g  reason: collision with root package name */
        public Integer f792g;

        /* renamed from: h  reason: collision with root package name */
        public String f793h;

        /* renamed from: i  reason: collision with root package name */
        public String f794i;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device build() {
            String str;
            if (this.f787a == null) {
                str = " arch";
            } else {
                str = "";
            }
            if (this.f788b == null) {
                str = e.e(str, " model");
            }
            if (this.f789c == null) {
                str = e.e(str, " cores");
            }
            if (this.f790d == null) {
                str = e.e(str, " ram");
            }
            if (this.e == null) {
                str = e.e(str, " diskSpace");
            }
            if (this.f791f == null) {
                str = e.e(str, " simulator");
            }
            if (this.f792g == null) {
                str = e.e(str, " state");
            }
            if (this.f793h == null) {
                str = e.e(str, " manufacturer");
            }
            if (this.f794i == null) {
                str = e.e(str, " modelClass");
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session_Device(this.f787a.intValue(), this.f788b, this.f789c.intValue(), this.f790d.longValue(), this.e.longValue(), this.f791f.booleanValue(), this.f792g.intValue(), this.f793h, this.f794i);
            }
            throw new IllegalStateException(e.e("Missing required properties:", str));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device.Builder setArch(int i6) {
            this.f787a = Integer.valueOf(i6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device.Builder setCores(int i6) {
            this.f789c = Integer.valueOf(i6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device.Builder setDiskSpace(long j6) {
            this.e = Long.valueOf(j6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device.Builder setManufacturer(String str) {
            if (str != null) {
                this.f793h = str;
                return this;
            }
            throw new NullPointerException("Null manufacturer");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device.Builder setModel(String str) {
            if (str != null) {
                this.f788b = str;
                return this;
            }
            throw new NullPointerException("Null model");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device.Builder setModelClass(String str) {
            if (str != null) {
                this.f794i = str;
                return this;
            }
            throw new NullPointerException("Null modelClass");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device.Builder setRam(long j6) {
            this.f790d = Long.valueOf(j6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device.Builder setSimulator(boolean z5) {
            this.f791f = Boolean.valueOf(z5);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device.Builder
        public CrashlyticsReport.Session.Device.Builder setState(int i6) {
            this.f792g = Integer.valueOf(i6);
            return this;
        }
    }

    public AutoValue_CrashlyticsReport_Session_Device(int i6, String str, int i7, long j6, long j7, boolean z5, int i8, String str2, String str3) {
        this.f779a = i6;
        this.f780b = str;
        this.f781c = i7;
        this.f782d = j6;
        this.e = j7;
        this.f783f = z5;
        this.f784g = i8;
        this.f785h = str2;
        this.f786i = str3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Device)) {
            return false;
        }
        CrashlyticsReport.Session.Device device = (CrashlyticsReport.Session.Device) obj;
        if (this.f779a == device.getArch() && this.f780b.equals(device.getModel()) && this.f781c == device.getCores() && this.f782d == device.getRam() && this.e == device.getDiskSpace() && this.f783f == device.isSimulator() && this.f784g == device.getState() && this.f785h.equals(device.getManufacturer()) && this.f786i.equals(device.getModelClass())) {
            return true;
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    public int getArch() {
        return this.f779a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    public int getCores() {
        return this.f781c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    public long getDiskSpace() {
        return this.e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    public String getManufacturer() {
        return this.f785h;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    public String getModel() {
        return this.f780b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    public String getModelClass() {
        return this.f786i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    public long getRam() {
        return this.f782d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    public int getState() {
        return this.f784g;
    }

    public int hashCode() {
        int i6;
        long j6 = this.f782d;
        long j7 = this.e;
        int hashCode = (((((((((this.f779a ^ 1000003) * 1000003) ^ this.f780b.hashCode()) * 1000003) ^ this.f781c) * 1000003) ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003) ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003;
        if (this.f783f) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return ((((((hashCode ^ i6) * 1000003) ^ this.f784g) * 1000003) ^ this.f785h.hashCode()) * 1000003) ^ this.f786i.hashCode();
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Device
    public boolean isSimulator() {
        return this.f783f;
    }

    public String toString() {
        StringBuilder c6 = b.c("Device{arch=");
        c6.append(this.f779a);
        c6.append(", model=");
        c6.append(this.f780b);
        c6.append(", cores=");
        c6.append(this.f781c);
        c6.append(", ram=");
        c6.append(this.f782d);
        c6.append(", diskSpace=");
        c6.append(this.e);
        c6.append(", simulator=");
        c6.append(this.f783f);
        c6.append(", state=");
        c6.append(this.f784g);
        c6.append(", manufacturer=");
        c6.append(this.f785h);
        c6.append(", modelClass=");
        return e.f(c6, this.f786i, "}");
    }
}
