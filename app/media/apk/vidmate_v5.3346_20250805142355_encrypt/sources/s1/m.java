package s1;

import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-tasks@@17.0.2 */
/* loaded from: classes.dex */
public final class m<TResult, TContinuationResult> implements b, d, e<TContinuationResult>, r<TResult> {

    /* renamed from: a  reason: collision with root package name */
    public final Executor f4376a;

    /* renamed from: b  reason: collision with root package name */
    public final a<TResult, h<TContinuationResult>> f4377b;

    /* renamed from: c  reason: collision with root package name */
    public final u<TContinuationResult> f4378c;

    public m(Executor executor, a<TResult, h<TContinuationResult>> aVar, u<TContinuationResult> uVar) {
        this.f4376a = executor;
        this.f4377b = aVar;
        this.f4378c = uVar;
    }

    @Override // s1.r
    public final void a(h<TResult> hVar) {
        this.f4376a.execute(new z0.k(7, this, hVar));
    }

    @Override // s1.b
    public final void b() {
        this.f4378c.q();
    }

    @Override // s1.d
    public final void c(Exception exc) {
        this.f4378c.r(exc);
    }

    @Override // s1.e
    public final void d(TContinuationResult tcontinuationresult) {
        this.f4378c.s(tcontinuationresult);
    }
}
