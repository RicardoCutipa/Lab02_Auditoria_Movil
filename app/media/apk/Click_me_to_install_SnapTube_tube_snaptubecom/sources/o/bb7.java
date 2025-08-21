package o;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import java.util.ArrayDeque;
/* loaded from: classes2.dex */
public abstract class bb7 implements ke1 {
    public final Thread a;
    public final Object b = new Object();
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();
    public final DecoderInputBuffer[] e;
    public final yj5[] f;
    public int g;
    public int h;
    public DecoderInputBuffer i;
    public Exception j;
    public boolean k;
    public boolean l;
    public int m;

    /* loaded from: classes2.dex */
    public class a extends Thread {
        public a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            bb7.this.p();
        }
    }

    public bb7(DecoderInputBuffer[] decoderInputBufferArr, yj5[] yj5VarArr) {
        this.e = decoderInputBufferArr;
        this.g = decoderInputBufferArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = c();
        }
        this.f = yj5VarArr;
        this.h = yj5VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = d();
        }
        a aVar = new a();
        this.a = aVar;
        aVar.start();
    }

    public final boolean b() {
        if (!this.c.isEmpty() && this.h > 0) {
            return true;
        }
        return false;
    }

    public abstract DecoderInputBuffer c();

    public abstract yj5 d();

    public abstract Exception e(Throwable th);

    public abstract Exception f(DecoderInputBuffer decoderInputBuffer, yj5 yj5Var, boolean z);

    @Override // o.ke1
    public final void flush() {
        synchronized (this.b) {
            try {
                this.k = true;
                this.m = 0;
                DecoderInputBuffer decoderInputBuffer = this.i;
                if (decoderInputBuffer != null) {
                    m(decoderInputBuffer);
                    this.i = null;
                }
                while (!this.c.isEmpty()) {
                    m((DecoderInputBuffer) this.c.removeFirst());
                }
                while (!this.d.isEmpty()) {
                    ((yj5) this.d.removeFirst()).k();
                }
                this.j = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean g() {
        Exception e;
        synchronized (this.b) {
            while (!this.l && !b()) {
                try {
                    this.b.wait();
                } finally {
                }
            }
            if (this.l) {
                return false;
            }
            DecoderInputBuffer decoderInputBuffer = (DecoderInputBuffer) this.c.removeFirst();
            yj5[] yj5VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            yj5 yj5Var = yj5VarArr[i];
            boolean z = this.k;
            this.k = false;
            if (decoderInputBuffer.h()) {
                yj5Var.a(4);
            } else {
                if (decoderInputBuffer.g()) {
                    yj5Var.a(Integer.MIN_VALUE);
                }
                try {
                    e = f(decoderInputBuffer, yj5Var, z);
                } catch (OutOfMemoryError e2) {
                    e = e(e2);
                } catch (RuntimeException e3) {
                    e = e(e3);
                }
                if (e != null) {
                    synchronized (this.b) {
                        this.j = e;
                    }
                    return false;
                }
            }
            synchronized (this.b) {
                try {
                    if (this.k) {
                        yj5Var.k();
                    } else if (yj5Var.g()) {
                        this.m++;
                        yj5Var.k();
                    } else {
                        yj5Var.c = this.m;
                        this.m = 0;
                        this.d.addLast(yj5Var);
                    }
                    m(decoderInputBuffer);
                } finally {
                }
            }
            return true;
        }
    }

    @Override // o.ke1
    /* renamed from: h */
    public final DecoderInputBuffer dequeueInputBuffer() {
        boolean z;
        DecoderInputBuffer decoderInputBuffer;
        synchronized (this.b) {
            k();
            if (this.i == null) {
                z = true;
            } else {
                z = false;
            }
            ju.g(z);
            int i = this.g;
            if (i == 0) {
                decoderInputBuffer = null;
            } else {
                DecoderInputBuffer[] decoderInputBufferArr = this.e;
                int i2 = i - 1;
                this.g = i2;
                decoderInputBuffer = decoderInputBufferArr[i2];
            }
            this.i = decoderInputBuffer;
        }
        return decoderInputBuffer;
    }

    @Override // o.ke1
    /* renamed from: i */
    public final yj5 dequeueOutputBuffer() {
        synchronized (this.b) {
            try {
                k();
                if (this.d.isEmpty()) {
                    return null;
                }
                return (yj5) this.d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j() {
        if (b()) {
            this.b.notify();
        }
    }

    public final void k() {
        Exception exc = this.j;
        if (exc == null) {
            return;
        }
        throw exc;
    }

    @Override // o.ke1
    /* renamed from: l */
    public final void queueInputBuffer(DecoderInputBuffer decoderInputBuffer) {
        boolean z;
        synchronized (this.b) {
            k();
            if (decoderInputBuffer == this.i) {
                z = true;
            } else {
                z = false;
            }
            ju.a(z);
            this.c.addLast(decoderInputBuffer);
            j();
            this.i = null;
        }
    }

    public final void m(DecoderInputBuffer decoderInputBuffer) {
        decoderInputBuffer.b();
        DecoderInputBuffer[] decoderInputBufferArr = this.e;
        int i = this.g;
        this.g = i + 1;
        decoderInputBufferArr[i] = decoderInputBuffer;
    }

    public void n(yj5 yj5Var) {
        synchronized (this.b) {
            o(yj5Var);
            j();
        }
    }

    public final void o(yj5 yj5Var) {
        yj5Var.b();
        yj5[] yj5VarArr = this.f;
        int i = this.h;
        this.h = i + 1;
        yj5VarArr[i] = yj5Var;
    }

    public final void p() {
        do {
            try {
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        } while (g());
    }

    public final void q(int i) {
        boolean z;
        if (this.g == this.e.length) {
            z = true;
        } else {
            z = false;
        }
        ju.g(z);
        for (DecoderInputBuffer decoderInputBuffer : this.e) {
            decoderInputBuffer.l(i);
        }
    }

    @Override // o.ke1
    public void release() {
        synchronized (this.b) {
            this.l = true;
            this.b.notify();
        }
        try {
            this.a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
