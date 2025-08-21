package com.wandoujia.mtdownload;

import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.wandoujia.mtdownload.impl.StopRequestException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import o.di2;
import o.lb4;
/* loaded from: classes4.dex */
public class a implements Runnable {
    public Handler a;
    public final String b;
    public final long c;
    public InterfaceC0484a d;
    public final Thread e;
    public boolean f = false;
    public final lb4 g;

    /* renamed from: com.wandoujia.mtdownload.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public interface InterfaceC0484a {
        void a(int i);

        void b();

        void g(StopRequestException stopRequestException);
    }

    public a(Handler handler, String str, long j, InterfaceC0484a interfaceC0484a, lb4 lb4Var) {
        this.a = handler;
        this.b = str;
        this.c = j;
        this.d = interfaceC0484a;
        this.g = lb4Var;
        this.e = new Thread(this, "FileCreator-" + str.hashCode());
    }

    public final void e() {
        boolean z;
        RandomAccessFile randomAccessFile = null;
        try {
            File parentFile = new File(this.b).getParentFile();
            if (parentFile == null) {
                String M = di2.M(this.b);
                if (!TextUtils.isEmpty(M)) {
                    di2.S(new File(M));
                }
            } else {
                di2.S(parentFile);
            }
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(this.b, "rw");
            try {
                long length = randomAccessFile2.length();
                long j = this.c;
                if (length > j) {
                    randomAccessFile2.setLength(j);
                } else if (length != j) {
                    SystemClock.uptimeMillis();
                    int i = -1;
                    while (true) {
                        z = this.f;
                        if (!z) {
                            long j2 = length + 1;
                            if (j2 >= this.c) {
                                break;
                            }
                            randomAccessFile2.seek(length);
                            randomAccessFile2.writeByte(0);
                            int i2 = (int) ((j2 * 100.0d) / this.c);
                            if (i2 > i) {
                                m(i2);
                                i = i2;
                            }
                            length += 4194305;
                            Thread.sleep(5L);
                        } else {
                            break;
                        }
                    }
                    if (!z) {
                        randomAccessFile2.seek(this.c - 1);
                        randomAccessFile2.writeByte(0);
                        SystemClock.uptimeMillis();
                    } else {
                        throw new InterruptedException();
                    }
                }
                try {
                    randomAccessFile2.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } catch (Throwable th) {
                th = th;
                randomAccessFile = randomAccessFile2;
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
                di2.s(this.b);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public void f() {
        try {
            this.e.join();
        } catch (InterruptedException unused) {
        }
    }

    public final /* synthetic */ void g(StopRequestException stopRequestException) {
        InterfaceC0484a interfaceC0484a = this.d;
        if (interfaceC0484a != null) {
            interfaceC0484a.g(stopRequestException);
        }
    }

    public final /* synthetic */ void h() {
        InterfaceC0484a interfaceC0484a = this.d;
        if (interfaceC0484a != null) {
            interfaceC0484a.b();
        }
    }

    public final /* synthetic */ void i(int i) {
        InterfaceC0484a interfaceC0484a = this.d;
        if (interfaceC0484a != null) {
            interfaceC0484a.a(i);
        }
    }

    public final /* synthetic */ void j(InterfaceC0484a interfaceC0484a) {
        this.d = interfaceC0484a;
    }

    public void k(final StopRequestException stopRequestException) {
        this.a.post(new Runnable() { // from class: o.hh2
            @Override // java.lang.Runnable
            public final void run() {
                com.wandoujia.mtdownload.a.this.g(stopRequestException);
            }
        });
    }

    public void l() {
        this.a.post(new Runnable() { // from class: o.ih2
            @Override // java.lang.Runnable
            public final void run() {
                com.wandoujia.mtdownload.a.this.h();
            }
        });
    }

    public void m(final int i) {
        this.a.post(new Runnable() { // from class: o.gh2
            @Override // java.lang.Runnable
            public final void run() {
                com.wandoujia.mtdownload.a.this.i(i);
            }
        });
    }

    public void n(final InterfaceC0484a interfaceC0484a) {
        this.a.post(new Runnable() { // from class: o.jh2
            @Override // java.lang.Runnable
            public final void run() {
                com.wandoujia.mtdownload.a.this.j(interfaceC0484a);
            }
        });
    }

    public void o() {
        this.e.start();
    }

    public void p() {
        n(null);
        synchronized (this) {
            this.f = true;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f) {
            return;
        }
        try {
            e();
            l();
        } catch (Exception e) {
            if (this.g != null) {
                this.g.log("create/write blank file error | e=" + e + " | parentExist=" + new File(this.b).getParentFile().exists() + " | path=" + this.b);
            }
            if (e.toString().contains("ENOSPC")) {
                k(new StopRequestException(198, "failed to write blank file", e));
            } else {
                k(new StopRequestException(492, "failed to create blank file", e));
            }
        }
    }
}
