package com.google.firebase.crashlytics.internal.model;

import c.b;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import k3.e;
/* loaded from: classes.dex */
final class AutoValue_CrashlyticsReport_Session_Event_Device extends CrashlyticsReport.Session.Event.Device {

    /* renamed from: a  reason: collision with root package name */
    public final Double f855a;

    /* renamed from: b  reason: collision with root package name */
    public final int f856b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f857c;

    /* renamed from: d  reason: collision with root package name */
    public final int f858d;
    public final long e;

    /* renamed from: f  reason: collision with root package name */
    public final long f859f;

    /* loaded from: classes.dex */
    public static final class Builder extends CrashlyticsReport.Session.Event.Device.Builder {

        /* renamed from: a  reason: collision with root package name */
        public Double f860a;

        /* renamed from: b  reason: collision with root package name */
        public Integer f861b;

        /* renamed from: c  reason: collision with root package name */
        public Boolean f862c;

        /* renamed from: d  reason: collision with root package name */
        public Integer f863d;
        public Long e;

        /* renamed from: f  reason: collision with root package name */
        public Long f864f;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        public CrashlyticsReport.Session.Event.Device build() {
            String str;
            if (this.f861b == null) {
                str = " batteryVelocity";
            } else {
                str = "";
            }
            if (this.f862c == null) {
                str = e.e(str, " proximityOn");
            }
            if (this.f863d == null) {
                str = e.e(str, " orientation");
            }
            if (this.e == null) {
                str = e.e(str, " ramUsed");
            }
            if (this.f864f == null) {
                str = e.e(str, " diskUsed");
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_Session_Event_Device(this.f860a, this.f861b.intValue(), this.f862c.booleanValue(), this.f863d.intValue(), this.e.longValue(), this.f864f.longValue());
            }
            throw new IllegalStateException(e.e("Missing required properties:", str));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        public CrashlyticsReport.Session.Event.Device.Builder setBatteryLevel(Double d2) {
            this.f860a = d2;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        public CrashlyticsReport.Session.Event.Device.Builder setBatteryVelocity(int i6) {
            this.f861b = Integer.valueOf(i6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        public CrashlyticsReport.Session.Event.Device.Builder setDiskUsed(long j6) {
            this.f864f = Long.valueOf(j6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        public CrashlyticsReport.Session.Event.Device.Builder setOrientation(int i6) {
            this.f863d = Integer.valueOf(i6);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        public CrashlyticsReport.Session.Event.Device.Builder setProximityOn(boolean z5) {
            this.f862c = Boolean.valueOf(z5);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device.Builder
        public CrashlyticsReport.Session.Event.Device.Builder setRamUsed(long j6) {
            this.e = Long.valueOf(j6);
            return this;
        }
    }

    public AutoValue_CrashlyticsReport_Session_Event_Device(Double d2, int i6, boolean z5, int i7, long j6, long j7) {
        this.f855a = d2;
        this.f856b = i6;
        this.f857c = z5;
        this.f858d = i7;
        this.e = j6;
        this.f859f = j7;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event.Device)) {
            return false;
        }
        CrashlyticsReport.Session.Event.Device device = (CrashlyticsReport.Session.Event.Device) obj;
        Double d2 = this.f855a;
        if (d2 != null ? d2.equals(device.getBatteryLevel()) : device.getBatteryLevel() == null) {
            if (this.f856b == device.getBatteryVelocity() && this.f857c == device.isProximityOn() && this.f858d == device.getOrientation() && this.e == device.getRamUsed() && this.f859f == device.getDiskUsed()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    public Double getBatteryLevel() {
        return this.f855a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    public int getBatteryVelocity() {
        return this.f856b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    public long getDiskUsed() {
        return this.f859f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    public int getOrientation() {
        return this.f858d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    public long getRamUsed() {
        return this.e;
    }

    public int hashCode() {
        int hashCode;
        int i6;
        Double d2 = this.f855a;
        if (d2 == null) {
            hashCode = 0;
        } else {
            hashCode = d2.hashCode();
        }
        int i7 = (((hashCode ^ 1000003) * 1000003) ^ this.f856b) * 1000003;
        if (this.f857c) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        long j6 = this.e;
        long j7 = this.f859f;
        return ((((((i7 ^ i6) * 1000003) ^ this.f858d) * 1000003) ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003) ^ ((int) (j7 ^ (j7 >>> 32)));
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Device
    public boolean isProximityOn() {
        return this.f857c;
    }

    public String toString() {
        StringBuilder c6 = b.c("Device{batteryLevel=");
        c6.append(this.f855a);
        c6.append(", batteryVelocity=");
        c6.append(this.f856b);
        c6.append(", proximityOn=");
        c6.append(this.f857c);
        c6.append(", orientation=");
        c6.append(this.f858d);
        c6.append(", ramUsed=");
        c6.append(this.e);
        c6.append(", diskUsed=");
        c6.append(this.f859f);
        c6.append("}");
        return c6.toString();
    }
}
