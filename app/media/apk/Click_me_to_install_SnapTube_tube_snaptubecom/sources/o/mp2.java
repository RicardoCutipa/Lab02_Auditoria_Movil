package o;

import android.app.Notification;
/* loaded from: classes.dex */
public final class mp2 {
    public final int a;
    public final int b;
    public final Notification c;

    public mp2(int i, Notification notification, int i2) {
        this.a = i;
        this.c = notification;
        this.b = i2;
    }

    public int a() {
        return this.b;
    }

    public Notification b() {
        return this.c;
    }

    public int c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mp2.class != obj.getClass()) {
            return false;
        }
        mp2 mp2Var = (mp2) obj;
        if (this.a != mp2Var.a || this.b != mp2Var.b) {
            return false;
        }
        return this.c.equals(mp2Var.c);
    }

    public int hashCode() {
        return (((this.a * 31) + this.b) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.a + ", mForegroundServiceType=" + this.b + ", mNotification=" + this.c + '}';
    }
}
