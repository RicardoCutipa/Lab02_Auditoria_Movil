package r0;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
/* compiled from: Uploader.java */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final j f4226a;

    /* renamed from: b  reason: collision with root package name */
    public final o0.j f4227b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4228c;

    /* renamed from: d  reason: collision with root package name */
    public final Runnable f4229d;

    public g(j jVar, o0.c cVar, int i6, Runnable runnable) {
        this.f4226a = jVar;
        this.f4227b = cVar;
        this.f4228c = i6;
        this.f4229d = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        j jVar = this.f4226a;
        o0.j jVar2 = this.f4227b;
        int i6 = this.f4228c;
        Runnable runnable = this.f4229d;
        try {
            try {
                t0.b bVar = jVar.f4242f;
                s0.c cVar = jVar.f4240c;
                cVar.getClass();
                bVar.a(new a2.b(5, cVar));
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) jVar.f4238a.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (!z5) {
                    jVar.f4242f.a(new i(jVar, jVar2, i6));
                } else {
                    jVar.a(jVar2, i6);
                }
            } catch (t0.a unused) {
                jVar.f4241d.a(jVar2, i6 + 1);
            }
        } finally {
            runnable.run();
        }
    }
}
