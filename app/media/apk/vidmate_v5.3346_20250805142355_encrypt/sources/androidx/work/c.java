package androidx.work;
/* compiled from: Worker.java */
/* loaded from: classes.dex */
public final class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Worker f225a;

    public c(Worker worker) {
        this.f225a = worker;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f225a.f208f.i(this.f225a.g());
        } catch (Throwable th) {
            this.f225a.f208f.j(th);
        }
    }
}
