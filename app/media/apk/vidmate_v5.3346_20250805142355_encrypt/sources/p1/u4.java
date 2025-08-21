package p1;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class u4 implements Callable<byte[]> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q4 f3966a;

    public u4(q4 q4Var, k kVar, String str) {
        this.f3966a = q4Var;
    }

    @Override // java.util.concurrent.Callable
    public final byte[] call() {
        this.f3966a.f3883a.I();
        v6 v6Var = this.f3966a.f3883a;
        v6.w(v6Var.f3993h);
        x5 x5Var = v6Var.f3993h;
        x5Var.n();
        ((m4) x5Var.f98b).getClass();
        throw new IllegalStateException("Unexpected call on client side");
    }
}
