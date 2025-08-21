package s1;

import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-tasks@@17.0.2 */
/* loaded from: classes.dex */
public final class l implements r, b, d, e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4372a;

    /* renamed from: b  reason: collision with root package name */
    public final Executor f4373b;

    /* renamed from: c  reason: collision with root package name */
    public final u f4374c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f4375d;

    public /* synthetic */ l(Executor executor, Object obj, u uVar, int i6) {
        this.f4372a = i6;
        this.f4373b = executor;
        this.f4375d = obj;
        this.f4374c = uVar;
    }

    @Override // s1.r
    public final void a(h hVar) {
        switch (this.f4372a) {
            case 0:
                this.f4373b.execute(new r0.e(this, hVar, 7));
                return;
            default:
                this.f4373b.execute(new z0.k(10, this, hVar));
                return;
        }
    }

    @Override // s1.b
    public final void b() {
        this.f4374c.q();
    }

    @Override // s1.d
    public final void c(Exception exc) {
        this.f4374c.r(exc);
    }

    @Override // s1.e
    public final void d(Object obj) {
        this.f4374c.s(obj);
    }
}
