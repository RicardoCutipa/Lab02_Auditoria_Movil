package p1;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class k6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtomicReference f3687a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f3688b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f3689c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f3690d;
    public final /* synthetic */ boolean e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ e7 f3691f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ c6 f3692g;

    public k6(c6 c6Var, AtomicReference atomicReference, String str, String str2, String str3, boolean z5, e7 e7Var) {
        this.f3692g = c6Var;
        this.f3687a = atomicReference;
        this.f3688b = str;
        this.f3689c = str2;
        this.f3690d = str3;
        this.e = z5;
        this.f3691f = e7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c6 c6Var;
        e3 e3Var;
        synchronized (this.f3687a) {
            try {
                c6Var = this.f3692g;
                e3Var = c6Var.e;
            } catch (RemoteException e) {
                this.f3692g.k().f3767g.d("(legacy) Failed to get user properties; remote exception", m3.x(this.f3688b), this.f3689c, e);
                this.f3687a.set(Collections.emptyList());
                this.f3687a.notify();
            }
            if (e3Var == null) {
                c6Var.k().f3767g.d("(legacy) Failed to get user properties; not connected to service", m3.x(this.f3688b), this.f3689c, this.f3690d);
                this.f3687a.set(Collections.emptyList());
                this.f3687a.notify();
                return;
            }
            if (TextUtils.isEmpty(this.f3688b)) {
                this.f3687a.set(e3Var.y(this.f3689c, this.f3690d, this.e, this.f3691f));
            } else {
                this.f3687a.set(e3Var.l(this.f3688b, this.f3689c, this.f3690d, this.e));
            }
            this.f3692g.H();
            this.f3687a.notify();
        }
    }
}
