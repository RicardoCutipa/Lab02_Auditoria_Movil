package h0;

import androidx.work.WorkerParameters;
/* compiled from: StartWorkRunnable.java */
/* loaded from: classes.dex */
public final class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public y.j f1793a;

    /* renamed from: b  reason: collision with root package name */
    public String f1794b;

    /* renamed from: c  reason: collision with root package name */
    public WorkerParameters.a f1795c;

    public j(y.j jVar, String str, WorkerParameters.a aVar) {
        this.f1793a = jVar;
        this.f1794b = str;
        this.f1795c = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1793a.f4718f.f(this.f1794b, this.f1795c);
    }
}
