package o;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import o.fa3;
/* loaded from: classes.dex */
public final class w91 {
    public final Object a = new Object();
    public final u93 b;
    public final t93 c;
    public final ComponentName d;
    public final PendingIntent e;

    /* loaded from: classes.dex */
    public class a extends fa3.a {
        public final Handler a = new Handler(Looper.getMainLooper());
        public final /* synthetic */ p32 b;

        public a(p32 p32Var) {
            this.b = p32Var;
        }

        @Override // o.fa3
        public void onGreatestScrollPercentageIncreased(final int i, final Bundle bundle) {
            Handler handler = this.a;
            final p32 p32Var = this.b;
            handler.post(new Runnable() { // from class: o.u91
                @Override // java.lang.Runnable
                public final void run() {
                    p32.this.onGreatestScrollPercentageIncreased(i, bundle);
                }
            });
        }

        @Override // o.fa3
        public void onSessionEnded(final boolean z, final Bundle bundle) {
            Handler handler = this.a;
            final p32 p32Var = this.b;
            handler.post(new Runnable() { // from class: o.t91
                @Override // java.lang.Runnable
                public final void run() {
                    p32.this.onSessionEnded(z, bundle);
                }
            });
        }

        @Override // o.fa3
        public void onVerticalScrollEvent(final boolean z, final Bundle bundle) {
            Handler handler = this.a;
            final p32 p32Var = this.b;
            handler.post(new Runnable() { // from class: o.v91
                @Override // java.lang.Runnable
                public final void run() {
                    p32.this.onVerticalScrollEvent(z, bundle);
                }
            });
        }
    }

    public w91(u93 u93Var, t93 t93Var, ComponentName componentName, PendingIntent pendingIntent) {
        this.b = u93Var;
        this.c = t93Var;
        this.d = componentName;
        this.e = pendingIntent;
    }

    public final void a(Bundle bundle) {
        PendingIntent pendingIntent = this.e;
        if (pendingIntent != null) {
            bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
        }
    }

    public final Bundle b(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        a(bundle2);
        return bundle2;
    }

    public final fa3.a c(p32 p32Var) {
        return new a(p32Var);
    }

    public IBinder d() {
        return this.c.asBinder();
    }

    public ComponentName e() {
        return this.d;
    }

    public PendingIntent f() {
        return this.e;
    }

    public boolean g(Bundle bundle) {
        try {
            return this.b.L(this.c, b(bundle));
        } catch (SecurityException e) {
            throw new UnsupportedOperationException("This method isn't supported by the Custom Tabs implementation.", e);
        }
    }

    public boolean h(p32 p32Var, Bundle bundle) {
        try {
            return this.b.O(this.c, c(p32Var).asBinder(), b(bundle));
        } catch (SecurityException e) {
            throw new UnsupportedOperationException("This method isn't supported by the Custom Tabs implementation.", e);
        }
    }
}
