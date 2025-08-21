package f;

import android.app.Notification;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;
/* compiled from: NotificationCompat.java */
/* loaded from: classes.dex */
public final class f extends i {

    /* renamed from: b  reason: collision with root package name */
    public IconCompat f1252b;

    /* renamed from: c  reason: collision with root package name */
    public IconCompat f1253c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1254d;

    /* compiled from: NotificationCompat.java */
    /* loaded from: classes.dex */
    public static class a {
        public static Notification.BigPictureStyle a(Notification.BigPictureStyle bigPictureStyle, Bitmap bitmap) {
            return bigPictureStyle.bigPicture(bitmap);
        }

        public static Notification.BigPictureStyle b(Notification.Builder builder) {
            return new Notification.BigPictureStyle(builder);
        }

        public static Notification.BigPictureStyle c(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
            return bigPictureStyle.setBigContentTitle(charSequence);
        }

        public static void d(Notification.BigPictureStyle bigPictureStyle, Bitmap bitmap) {
            bigPictureStyle.bigLargeIcon(bitmap);
        }
    }

    /* compiled from: NotificationCompat.java */
    /* loaded from: classes.dex */
    public static class b {
        public static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
            bigPictureStyle.bigLargeIcon(icon);
        }
    }

    /* compiled from: NotificationCompat.java */
    /* loaded from: classes.dex */
    public static class c {
        public static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
            bigPictureStyle.bigPicture(icon);
        }

        public static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
            bigPictureStyle.setContentDescription(charSequence);
        }

        public static void c(Notification.BigPictureStyle bigPictureStyle, boolean z5) {
            bigPictureStyle.showBigPictureWhenCollapsed(z5);
        }
    }

    @Override // f.i
    public final void b(j jVar) {
        int i6 = Build.VERSION.SDK_INT;
        Notification.BigPictureStyle c6 = a.c(a.b(jVar.f1277b), null);
        IconCompat iconCompat = this.f1252b;
        if (iconCompat != null) {
            if (i6 >= 31) {
                c.a(c6, iconCompat.g(jVar.f1276a));
            } else if (iconCompat.e() == 1) {
                c6 = a.a(c6, this.f1252b.c());
            }
        }
        if (this.f1254d) {
            IconCompat iconCompat2 = this.f1253c;
            if (iconCompat2 == null) {
                a.d(c6, null);
            } else if (i6 >= 23) {
                b.a(c6, iconCompat2.g(jVar.f1276a));
            } else if (iconCompat2.e() == 1) {
                a.d(c6, this.f1253c.c());
            } else {
                a.d(c6, null);
            }
        }
        if (i6 >= 31) {
            c.c(c6, false);
            c.b(c6, null);
        }
    }

    @Override // f.i
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}
