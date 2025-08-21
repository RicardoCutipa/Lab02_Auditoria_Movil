package com.wandoujia.mtdownload;

import android.os.Handler;
import com.wandoujia.mtdownload.impl.StopRequestException;
import java.util.Map;
import o.jg8;
/* loaded from: classes4.dex */
public class b implements Runnable {
    public Handler a;
    public String b;
    public Map c;
    public String d;
    public a e;
    public final Thread f;
    public boolean g = false;

    /* loaded from: classes4.dex */
    public interface a {
        void c(long j);

        void d(StopRequestException stopRequestException);
    }

    public b(Handler handler, String str, Map map, String str2, a aVar) {
        this.a = handler;
        this.b = str;
        this.c = map;
        this.d = str2;
        this.e = aVar;
        this.f = new Thread(this, "FileSizeDetector-" + str.hashCode());
    }

    public void d() {
        try {
            this.f.join();
        } catch (InterruptedException unused) {
        }
    }

    public final /* synthetic */ void e(StopRequestException stopRequestException) {
        a aVar = this.e;
        if (aVar != null) {
            aVar.d(stopRequestException);
        }
    }

    public final /* synthetic */ void f(long j) {
        a aVar = this.e;
        if (aVar != null) {
            aVar.c(j);
        }
    }

    public final /* synthetic */ void g(a aVar) {
        this.e = aVar;
    }

    public void h(final StopRequestException stopRequestException) {
        this.a.post(new Runnable() { // from class: o.wh2
            @Override // java.lang.Runnable
            public final void run() {
                com.wandoujia.mtdownload.b.this.e(stopRequestException);
            }
        });
    }

    public void i(final long j) {
        this.a.post(new Runnable() { // from class: o.xh2
            @Override // java.lang.Runnable
            public final void run() {
                com.wandoujia.mtdownload.b.this.f(j);
            }
        });
    }

    public void j(final a aVar) {
        this.a.post(new Runnable() { // from class: o.yh2
            @Override // java.lang.Runnable
            public final void run() {
                com.wandoujia.mtdownload.b.this.g(aVar);
            }
        });
    }

    public void k() {
        this.f.start();
    }

    public void l() {
        j(null);
        synchronized (this) {
            this.g = true;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.g) {
            return;
        }
        try {
            i(new jg8(this.b, this.c, this.d).f());
        } catch (StopRequestException e) {
            h(e);
        } catch (Exception e2) {
            h(new StopRequestException(491, e2));
        }
    }
}
