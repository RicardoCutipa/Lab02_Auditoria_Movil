package androidx.lifecycle;

import android.os.Handler;
import androidx.lifecycle.e;
/* compiled from: ServiceLifecycleDispatcher.java */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    public final h f188a;

    /* renamed from: b  reason: collision with root package name */
    public final Handler f189b = new Handler();

    /* renamed from: c  reason: collision with root package name */
    public a f190c;

    /* compiled from: ServiceLifecycleDispatcher.java */
    /* loaded from: classes.dex */
    public static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final h f191a;

        /* renamed from: b  reason: collision with root package name */
        public final e.b f192b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f193c = false;

        public a(h hVar, e.b bVar) {
            this.f191a = hVar;
            this.f192b = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!this.f193c) {
                this.f191a.b(this.f192b);
                this.f193c = true;
            }
        }
    }

    public m(g gVar) {
        this.f188a = new h(gVar);
    }

    public final void a(e.b bVar) {
        a aVar = this.f190c;
        if (aVar != null) {
            aVar.run();
        }
        a aVar2 = new a(this.f188a, bVar);
        this.f190c = aVar2;
        this.f189b.postAtFrontOfQueue(aVar2);
    }
}
