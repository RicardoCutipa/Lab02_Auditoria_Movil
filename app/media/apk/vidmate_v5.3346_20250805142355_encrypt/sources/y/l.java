package y;

import android.annotation.SuppressLint;
import androidx.work.ListenableWorker;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
/* compiled from: WorkerWrapper.java */
/* loaded from: classes.dex */
public final class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i0.c f4725a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f4726b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ m f4727c;

    public l(m mVar, i0.c cVar, String str) {
        this.f4727c = mVar;
        this.f4725a = cVar;
        this.f4726b = str;
    }

    @Override // java.lang.Runnable
    @SuppressLint({"SyntheticAccessor"})
    public final void run() {
        try {
            try {
                ListenableWorker.a aVar = (ListenableWorker.a) this.f4725a.get();
                if (aVar == null) {
                    x.h a6 = x.h.a();
                    int i6 = m.f4728s;
                    String.format("%s returned a null result. Treating it as a failure.", this.f4727c.f4732d.f1453c);
                    a6.getClass();
                } else {
                    x.h a7 = x.h.a();
                    int i7 = m.f4728s;
                    String.format("%s returned a %s result.", this.f4727c.f4732d.f1453c, aVar);
                    a7.getClass();
                    this.f4727c.f4734g = aVar;
                }
            } catch (InterruptedException | ExecutionException unused) {
                x.h a8 = x.h.a();
                int i8 = m.f4728s;
                String.format("%s failed because it threw an exception/error", this.f4726b);
                a8.getClass();
            } catch (CancellationException unused2) {
                x.h a9 = x.h.a();
                int i9 = m.f4728s;
                String.format("%s was cancelled", this.f4726b);
                a9.getClass();
            }
        } finally {
            this.f4727c.c();
        }
    }
}
