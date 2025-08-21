package f;

import android.app.Notification;
import android.os.Bundle;
/* compiled from: NotificationCompat.java */
/* loaded from: classes.dex */
public final class g extends i {

    /* renamed from: b  reason: collision with root package name */
    public CharSequence f1255b;

    /* compiled from: NotificationCompat.java */
    /* loaded from: classes.dex */
    public static class a {
        public static Notification.BigTextStyle a(Notification.BigTextStyle bigTextStyle, CharSequence charSequence) {
            return bigTextStyle.bigText(charSequence);
        }

        public static Notification.BigTextStyle b(Notification.Builder builder) {
            return new Notification.BigTextStyle(builder);
        }

        public static Notification.BigTextStyle c(Notification.BigTextStyle bigTextStyle, CharSequence charSequence) {
            return bigTextStyle.setBigContentTitle(charSequence);
        }

        public static Notification.BigTextStyle d(Notification.BigTextStyle bigTextStyle, CharSequence charSequence) {
            return bigTextStyle.setSummaryText(charSequence);
        }
    }

    @Override // f.i
    public final void a(Bundle bundle) {
        super.a(bundle);
    }

    @Override // f.i
    public final void b(j jVar) {
        a.a(a.c(a.b(jVar.f1277b), null), this.f1255b);
    }

    @Override // f.i
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigTextStyle";
    }
}
