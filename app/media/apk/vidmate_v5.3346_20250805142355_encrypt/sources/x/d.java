package x;

import android.app.Notification;
/* compiled from: ForegroundInfo.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final int f4605a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4606b;

    /* renamed from: c  reason: collision with root package name */
    public final Notification f4607c;

    public d(int i6, int i7, Notification notification) {
        this.f4605a = i6;
        this.f4607c = notification;
        this.f4606b = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f4605a != dVar.f4605a || this.f4606b != dVar.f4606b) {
            return false;
        }
        return this.f4607c.equals(dVar.f4607c);
    }

    public final int hashCode() {
        return this.f4607c.hashCode() + (((this.f4605a * 31) + this.f4606b) * 31);
    }

    public final String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f4605a + ", mForegroundServiceType=" + this.f4606b + ", mNotification=" + this.f4607c + '}';
    }
}
