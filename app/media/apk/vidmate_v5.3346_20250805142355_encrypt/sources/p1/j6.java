package p1;

import android.os.Bundle;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import java.io.IOException;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class j6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3662a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final String f3663b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3664c;

    /* renamed from: d  reason: collision with root package name */
    public final String f3665d;
    public final Object e;

    /* renamed from: f  reason: collision with root package name */
    public final Parcelable f3666f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f3667g;

    public j6(j2.f0 f0Var, String str, String str2, String str3, Bundle bundle, s1.i iVar) {
        this.e = f0Var;
        this.f3663b = str;
        this.f3664c = str2;
        this.f3665d = str3;
        this.f3666f = bundle;
        this.f3667g = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        e3 e3Var;
        switch (this.f3662a) {
            case 0:
                synchronized (((AtomicReference) this.e)) {
                    try {
                        obj = this.f3667g;
                        e3Var = ((c6) obj).e;
                    } catch (RemoteException e) {
                        ((c6) this.f3667g).k().f3767g.d("(legacy) Failed to get conditional properties; remote exception", m3.x(this.f3663b), this.f3664c, e);
                        ((AtomicReference) this.e).set(Collections.emptyList());
                        ((AtomicReference) this.e).notify();
                    }
                    if (e3Var == null) {
                        ((c6) obj).k().f3767g.d("(legacy) Failed to get conditional properties; not connected to service", m3.x(this.f3663b), this.f3664c, this.f3665d);
                        ((AtomicReference) this.e).set(Collections.emptyList());
                        ((AtomicReference) this.e).notify();
                        return;
                    }
                    if (TextUtils.isEmpty(this.f3663b)) {
                        ((AtomicReference) this.e).set(e3Var.n(this.f3664c, this.f3665d, (e7) this.f3666f));
                    } else {
                        ((AtomicReference) this.e).set(e3Var.C(this.f3663b, this.f3664c, this.f3665d));
                    }
                    ((c6) this.f3667g).H();
                    ((AtomicReference) this.e).notify();
                    return;
                }
            default:
                j2.f0 f0Var = (j2.f0) this.e;
                String str = this.f3663b;
                String str2 = this.f3664c;
                String str3 = this.f3665d;
                Bundle bundle = (Bundle) this.f3666f;
                s1.i iVar = (s1.i) this.f3667g;
                f0Var.getClass();
                try {
                    f0Var.c(str, str2, str3, bundle);
                    iVar.a(f0Var.f2017c.a(bundle));
                    return;
                } catch (IOException e6) {
                    iVar.f4360a.r(e6);
                    return;
                }
        }
    }

    public j6(c6 c6Var, AtomicReference atomicReference, String str, String str2, String str3, e7 e7Var) {
        this.f3667g = c6Var;
        this.e = atomicReference;
        this.f3663b = str;
        this.f3664c = str2;
        this.f3665d = str3;
        this.f3666f = e7Var;
    }
}
