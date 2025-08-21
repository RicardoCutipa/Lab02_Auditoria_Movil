package androidx.browser.trusted;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.BitmapFactory;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import androidx.browser.trusted.a;
import androidx.core.app.NotificationManagerCompat;
import java.util.Locale;
import o.bh3;
import o.c65;
import o.j65;
import o.q98;
import o.s48;
/* loaded from: classes.dex */
public abstract class TrustedWebActivityService extends Service {
    public NotificationManager a;
    public int b = -1;
    public final bh3.a c = new a();

    /* loaded from: classes.dex */
    public class a extends bh3.a {
        public a() {
        }

        @Override // o.bh3
        public Bundle G() {
            f0();
            return new a.C0004a(TrustedWebActivityService.this.g()).a();
        }

        @Override // o.bh3
        public int R() {
            f0();
            return TrustedWebActivityService.this.i();
        }

        @Override // o.bh3
        public Bundle S(Bundle bundle) {
            f0();
            return new a.e(TrustedWebActivityService.this.d(a.c.a(bundle).a)).a();
        }

        @Override // o.bh3
        public void V(Bundle bundle) {
            f0();
            a.b a = a.b.a(bundle);
            TrustedWebActivityService.this.e(a.a, a.b);
        }

        public final void f0() {
            TrustedWebActivityService trustedWebActivityService = TrustedWebActivityService.this;
            int i = trustedWebActivityService.b;
            if (i != -1) {
                if (i == Binder.getCallingUid()) {
                    return;
                }
                throw new SecurityException("Caller is not verified as Trusted Web Activity provider.");
            }
            trustedWebActivityService.getPackageManager().getPackagesForUid(Binder.getCallingUid());
            TrustedWebActivityService.this.c();
            throw null;
        }

        @Override // o.bh3
        public Bundle k(String str, Bundle bundle, IBinder iBinder) {
            f0();
            return TrustedWebActivityService.this.f(str, bundle, q98.a(iBinder));
        }

        @Override // o.bh3
        public Bundle s() {
            f0();
            return TrustedWebActivityService.this.h();
        }

        @Override // o.bh3
        public Bundle x(Bundle bundle) {
            f0();
            a.d a = a.d.a(bundle);
            return new a.e(TrustedWebActivityService.this.j(a.a, a.b, a.c, a.d)).a();
        }
    }

    public static String a(String str) {
        return str.toLowerCase(Locale.ROOT).replace(' ', '_') + "_channel_id";
    }

    public final void b() {
        if (this.a != null) {
            return;
        }
        throw new IllegalStateException("TrustedWebActivityService has not been properly initialized. Did onCreate() call super.onCreate()?");
    }

    public abstract s48 c();

    public boolean d(String str) {
        b();
        if (!NotificationManagerCompat.from(this).areNotificationsEnabled()) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 26) {
            return true;
        }
        return j65.b(this.a, a(str));
    }

    public void e(String str, int i) {
        b();
        this.a.cancel(str, i);
    }

    public Bundle f(String str, Bundle bundle, q98 q98Var) {
        return null;
    }

    public Parcelable[] g() {
        b();
        if (Build.VERSION.SDK_INT >= 23) {
            return c65.a(this.a);
        }
        throw new IllegalStateException("onGetActiveNotifications cannot be called pre-M.");
    }

    public Bundle h() {
        int i = i();
        Bundle bundle = new Bundle();
        if (i == -1) {
            return bundle;
        }
        bundle.putParcelable("android.support.customtabs.trusted.SMALL_ICON_BITMAP", BitmapFactory.decodeResource(getResources(), i));
        return bundle;
    }

    public int i() {
        try {
            Bundle bundle = getPackageManager().getServiceInfo(new ComponentName(this, getClass()), 128).metaData;
            if (bundle == null) {
                return -1;
            }
            return bundle.getInt("android.support.customtabs.trusted.SMALL_ICON", -1);
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    public boolean j(String str, int i, Notification notification, String str2) {
        b();
        if (!NotificationManagerCompat.from(this).areNotificationsEnabled()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            String a2 = a(str2);
            notification = j65.a(this, this.a, notification, a2, str2);
            if (!j65.b(this.a, a2)) {
                return false;
            }
        }
        this.a.notify(str, i, notification);
        return true;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.c;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.a = (NotificationManager) getSystemService("notification");
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        this.b = -1;
        return super.onUnbind(intent);
    }
}
