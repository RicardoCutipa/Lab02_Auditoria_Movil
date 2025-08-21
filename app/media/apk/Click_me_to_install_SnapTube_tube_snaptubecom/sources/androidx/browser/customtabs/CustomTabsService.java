package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.RestrictTo;
import androidx.browser.customtabs.CustomTabsService;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import java.util.NoSuchElementException;
import o.p32;
import o.q32;
import o.t93;
import o.u93;
import o.x91;
import o.xa7;
import o.zj;
/* loaded from: classes.dex */
public abstract class CustomTabsService extends Service {
    public final xa7 a = new xa7();
    public u93.a b = new a();

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* loaded from: classes.dex */
    public @interface FilePurpose {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Relation {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Result {
    }

    /* loaded from: classes.dex */
    public class a extends u93.a {
        public a() {
        }

        @Override // o.u93
        public boolean B(t93 t93Var, Uri uri, int i, Bundle bundle) {
            return CustomTabsService.this.g(new x91(t93Var, h0(bundle)), uri, i, bundle);
        }

        @Override // o.u93
        public boolean H(t93 t93Var, Bundle bundle) {
            return k0(t93Var, h0(bundle));
        }

        @Override // o.u93
        public boolean I(t93 t93Var, Bundle bundle) {
            return CustomTabsService.this.k(new x91(t93Var, h0(bundle)), bundle);
        }

        @Override // o.u93
        public boolean L(t93 t93Var, Bundle bundle) {
            return CustomTabsService.this.c(new x91(t93Var, h0(bundle)), bundle);
        }

        @Override // o.u93
        public boolean M(long j) {
            return CustomTabsService.this.m(j);
        }

        @Override // o.u93
        public boolean O(t93 t93Var, IBinder iBinder, Bundle bundle) {
            return CustomTabsService.this.j(new x91(t93Var, h0(bundle)), q32.a(iBinder), bundle);
        }

        @Override // o.u93
        public boolean W(t93 t93Var, int i, Uri uri, Bundle bundle) {
            return CustomTabsService.this.l(new x91(t93Var, h0(bundle)), i, uri, bundle);
        }

        public final PendingIntent h0(Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("android.support.customtabs.extra.SESSION_ID");
            bundle.remove("android.support.customtabs.extra.SESSION_ID");
            return pendingIntent;
        }

        @Override // o.u93
        public Bundle i(String str, Bundle bundle) {
            return CustomTabsService.this.b(str, bundle);
        }

        public final Uri i0(Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                return (Uri) zj.a(bundle, "target_origin", Uri.class);
            }
            return (Uri) bundle.getParcelable("target_origin");
        }

        @Override // o.u93
        public boolean j(t93 t93Var, Uri uri) {
            return CustomTabsService.this.i(new x91(t93Var, null), uri, null, new Bundle());
        }

        public final /* synthetic */ void j0(x91 x91Var) {
            CustomTabsService.this.a(x91Var);
        }

        public final boolean k0(t93 t93Var, PendingIntent pendingIntent) {
            final x91 x91Var = new x91(t93Var, pendingIntent);
            try {
                IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: o.r91
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() {
                        CustomTabsService.a.this.j0(x91Var);
                    }
                };
                synchronized (CustomTabsService.this.a) {
                    t93Var.asBinder().linkToDeath(deathRecipient, 0);
                    CustomTabsService.this.a.put(t93Var.asBinder(), deathRecipient);
                }
                return CustomTabsService.this.e(x91Var);
            } catch (RemoteException unused) {
                return false;
            }
        }

        @Override // o.u93
        public int m(t93 t93Var, String str, Bundle bundle) {
            return CustomTabsService.this.f(new x91(t93Var, h0(bundle)), str, bundle);
        }

        @Override // o.u93
        public boolean n(t93 t93Var, Uri uri, Bundle bundle) {
            return CustomTabsService.this.i(new x91(t93Var, h0(bundle)), uri, i0(bundle), bundle);
        }

        @Override // o.u93
        public boolean u(t93 t93Var) {
            return k0(t93Var, null);
        }

        @Override // o.u93
        public boolean z(t93 t93Var, Uri uri, Bundle bundle, List list) {
            return CustomTabsService.this.d(new x91(t93Var, h0(bundle)), uri, bundle, list);
        }
    }

    public boolean a(x91 x91Var) {
        try {
            synchronized (this.a) {
                IBinder a2 = x91Var.a();
                if (a2 == null) {
                    return false;
                }
                a2.unlinkToDeath((IBinder.DeathRecipient) this.a.get(a2), 0);
                this.a.remove(a2);
                return true;
            }
        } catch (NoSuchElementException unused) {
            return false;
        }
    }

    public abstract Bundle b(String str, Bundle bundle);

    public boolean c(x91 x91Var, Bundle bundle) {
        return false;
    }

    public abstract boolean d(x91 x91Var, Uri uri, Bundle bundle, List list);

    public abstract boolean e(x91 x91Var);

    public abstract int f(x91 x91Var, String str, Bundle bundle);

    public abstract boolean g(x91 x91Var, Uri uri, int i, Bundle bundle);

    public abstract boolean h(x91 x91Var, Uri uri);

    public boolean i(x91 x91Var, Uri uri, Uri uri2, Bundle bundle) {
        return h(x91Var, uri);
    }

    public boolean j(x91 x91Var, p32 p32Var, Bundle bundle) {
        return false;
    }

    public abstract boolean k(x91 x91Var, Bundle bundle);

    public abstract boolean l(x91 x91Var, int i, Uri uri, Bundle bundle);

    public abstract boolean m(long j);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.b;
    }
}
