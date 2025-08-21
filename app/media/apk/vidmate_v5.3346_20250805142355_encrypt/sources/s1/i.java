package s1;
/* compiled from: com.google.android.gms:play-services-tasks@@17.0.2 */
/* loaded from: classes.dex */
public final class i<TResult> {

    /* renamed from: a  reason: collision with root package name */
    public final u<TResult> f4360a = new u<>();

    public final void a(TResult tresult) {
        this.f4360a.s(tresult);
    }

    public final void b(Exception exc) {
        u<TResult> uVar = this.f4360a;
        uVar.getClass();
        if (exc != null) {
            synchronized (uVar.f4394a) {
                if (!uVar.f4396c) {
                    uVar.f4396c = true;
                    uVar.f4398f = exc;
                    uVar.f4395b.a(uVar);
                    return;
                }
                return;
            }
        }
        throw new NullPointerException("Exception must not be null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(Object obj) {
        u<TResult> uVar = this.f4360a;
        synchronized (uVar.f4394a) {
            if (!uVar.f4396c) {
                uVar.f4396c = true;
                uVar.e = obj;
                uVar.f4395b.a(uVar);
            }
        }
    }
}
