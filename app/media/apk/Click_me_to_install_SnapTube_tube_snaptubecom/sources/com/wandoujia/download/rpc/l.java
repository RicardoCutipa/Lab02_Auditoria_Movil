package com.wandoujia.download.rpc;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mobiuspace.youtube.ump.UmpException;
import com.mobiuspace.youtube.ump.proto.FormatId;
import com.mobiuspace.youtube.ump.proto.FormatInitializationMetadata;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.download.rpc.m;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import o.cm3;
import o.di2;
import o.jd3;
import o.tc8;
import o.vn4;
import o.x18;
/* loaded from: classes4.dex */
public class l implements Callable {
    public static final ExecutorService v = Executors.newSingleThreadExecutor();
    public final String a;
    public final ExecutorService b;
    public final String c;
    public final FormatId d;
    public final FormatId e;
    public final FormatId f;
    public c g;
    public Future h;
    public e i;
    public e j;
    public long k;
    public final String l;
    public final String m;
    public final int n;
    public final long q;
    public final String t;
    public String u;

    /* renamed from: o  reason: collision with root package name */
    public volatile boolean f508o = false;
    public m p = null;
    public long r = 0;
    public long s = 0;

    /* loaded from: classes4.dex */
    public class a implements m.b {
        public a() {
        }

        @Override // com.wandoujia.download.rpc.m.b
        public void a(FormatInitializationMetadata formatInitializationMetadata) {
            if (l.this.f.equals(formatInitializationMetadata.format_id) && l.this.k == 0) {
                l.this.k = formatInitializationMetadata.end_time_ms.intValue();
                l.this.u = formatInitializationMetadata.video_id;
            }
        }

        @Override // com.wandoujia.download.rpc.m.b
        public void b(List list) {
            try {
                l.this.x(list);
            } catch (IOException e) {
                throw new UmpException(-3, "transferData fail", e);
            }
        }

        @Override // com.wandoujia.download.rpc.m.b
        public void onFinish() {
            l.this.m();
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Runnable {
        public final /* synthetic */ long a;
        public final /* synthetic */ long b;
        public final /* synthetic */ long c;

        public b(long j, long j2, long j3) {
            this.a = j;
            this.b = j2;
            this.c = j3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!l.this.f508o && l.this.g != null) {
                l.this.g.e(this.a, -1L, this.b, this.c);
            }
        }
    }

    /* loaded from: classes4.dex */
    public interface c {
        void a(boolean z);

        void b(UmpException umpException);

        void e(long j, long j2, long j3, long j4);

        void onStart();
    }

    /* loaded from: classes4.dex */
    public static class d implements e {
        public final FileOutputStream a;
        public final long b;

        public d(FileOutputStream fileOutputStream, long j) {
            this.a = fileOutputStream;
            this.b = j;
        }

        @Override // com.wandoujia.download.rpc.l.e
        public long N() {
            return this.b;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.a.close();
        }

        @Override // com.wandoujia.download.rpc.l.e
        public void seek(long j) {
        }

        @Override // com.wandoujia.download.rpc.l.e
        public void write(byte[] bArr) {
            this.a.write(bArr);
        }
    }

    /* loaded from: classes4.dex */
    public interface e extends Closeable {
        long N();

        void seek(long j);

        void write(byte[] bArr);
    }

    /* loaded from: classes4.dex */
    public static class f implements e {
        public final RandomAccessFile a;
        public final long b;

        public f(RandomAccessFile randomAccessFile, long j) {
            this.a = randomAccessFile;
            this.b = j;
        }

        @Override // com.wandoujia.download.rpc.l.e
        public long N() {
            return this.b;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.a.close();
        }

        @Override // com.wandoujia.download.rpc.l.e
        public void seek(long j) {
            this.a.seek(j);
        }

        @Override // com.wandoujia.download.rpc.l.e
        public void write(byte[] bArr) {
            this.a.write(bArr);
        }
    }

    public l(String str, String str2, String str3, String str4, FormatId formatId, FormatId formatId2, String str5, long j, int i, ExecutorService executorService) {
        this.a = str;
        this.l = str2;
        this.m = str3;
        this.b = executorService;
        this.c = str4;
        this.d = formatId;
        this.e = formatId2;
        this.n = i;
        this.q = j;
        this.f = formatId == null ? formatId2 : formatId;
        this.t = str5;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        if (this.f508o) {
            return "";
        }
        r();
        try {
            try {
                m mVar = new m(this.a, this.c, this.d, this.e, this.t, this.n);
                this.p = mVar;
                mVar.I(this.q);
                this.p.n(new a());
            } catch (Exception e2) {
                n(e2);
                p(e2);
            }
            return null;
        } finally {
            jd3.b(this.i);
            jd3.b(this.j);
        }
    }

    public final void i() {
        di2.s(this.m);
        di2.s(this.l);
    }

    public final e j(String str) {
        File file = new File(str);
        File parentFile = file.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        try {
            if (file.length() > 0) {
                return new f(new RandomAccessFile(file, "rw"), file.length());
            }
            return new d(new FileOutputStream(file), 0L);
        } catch (FileNotFoundException e2) {
            throw new UmpException(-3, e2);
        }
    }

    public final e k(cm3 cm3Var) {
        if (cm3Var.b()) {
            return t();
        }
        return s();
    }

    public String l() {
        return this.u;
    }

    public final void m() {
        boolean z;
        boolean z2;
        File file = new File(this.m);
        File file2 = new File(this.l);
        e eVar = this.j;
        boolean z3 = false;
        if (eVar != null) {
            jd3.b(eVar);
            this.j = null;
            if (file.length() == this.s + 1) {
                z = true;
            } else {
                z = false;
            }
            tc8.h("download audio complete " + file.length() + " " + this.m);
        } else {
            z = true;
        }
        e eVar2 = this.i;
        if (eVar2 != null) {
            jd3.b(eVar2);
            this.i = null;
            if (file2.length() == this.r + 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            tc8.h("download video complete " + file2.length() + " " + this.l);
        } else {
            z2 = true;
        }
        if (z && z2) {
            z3 = true;
        }
        c cVar = this.g;
        if (cVar != null) {
            cVar.a(z3);
        }
    }

    public final void n(Exception exc) {
        if (!o(exc)) {
            i();
        }
    }

    public final boolean o(Exception exc) {
        Throwable a2 = x18.a(exc);
        if (a2 instanceof InterruptedIOException) {
            return true;
        }
        if ((a2 instanceof UmpException) && ((UmpException) a2).getErrorCode() == -7) {
            return true;
        }
        return false;
    }

    public final void p(Exception exc) {
        ProductionEnv.errorLog("ump-download", exc);
        c cVar = this.g;
        if (cVar != null) {
            if (exc instanceof UmpException) {
                cVar.b((UmpException) exc);
            } else {
                cVar.b(new UmpException(-100, exc));
            }
        }
    }

    public final void q(long j, long j2, long j3) {
        v.execute(new b(j, j2, j3));
    }

    public final void r() {
        c cVar = this.g;
        if (cVar != null) {
            cVar.onStart();
        }
    }

    public final e s() {
        if (this.j == null) {
            this.j = j(this.m);
        }
        return this.j;
    }

    public final e t() {
        if (this.i == null) {
            this.i = j(this.l);
        }
        return this.i;
    }

    public void u(c cVar) {
        this.g = cVar;
    }

    public void v() {
        if (this.h == null) {
            this.h = this.b.submit(this);
        }
    }

    public void w() {
        if (this.f508o) {
            return;
        }
        Future future = this.h;
        if (future != null) {
            future.cancel(true);
        }
        m mVar = this.p;
        if (mVar != null) {
            mVar.k();
        }
        this.f508o = true;
    }

    public final void x(List list) {
        String str;
        long j;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            cm3 cm3Var = (cm3) it2.next();
            e k = k(cm3Var);
            boolean b2 = cm3Var.b();
            List<vn4> a2 = cm3Var.a();
            if (!a2.isEmpty()) {
                for (vn4 vn4Var : a2) {
                    List<ByteBuffer> c2 = vn4Var.c();
                    if (c2.isEmpty()) {
                        tc8.h("seq " + vn4Var.f + " is empty");
                    } else {
                        long d2 = vn4Var.d();
                        long j2 = vn4Var.h;
                        if (d2 == j2) {
                            long j3 = (vn4Var.g + j2) - 1;
                            long N = k.N();
                            if (j3 < N) {
                                tc8.h("skip downloaded");
                            } else {
                                if (cm3Var.b()) {
                                    str = "video";
                                } else {
                                    str = MimeTypes.BASE_TYPE_AUDIO;
                                }
                                StringBuilder sb = new StringBuilder();
                                sb.append("write ");
                                sb.append(str);
                                sb.append(" seq ");
                                Iterator it3 = it2;
                                cm3 cm3Var2 = cm3Var;
                                sb.append(vn4Var.f);
                                sb.append(", [");
                                sb.append(vn4Var.g);
                                sb.append(", ");
                                sb.append(j3);
                                sb.append("]");
                                tc8.h(sb.toString());
                                if (N > 0 && vn4Var.g <= N) {
                                    tc8.h("resume download [" + vn4Var.g + ", " + j3 + "]");
                                    k.seek((long) vn4Var.g);
                                }
                                long j4 = vn4Var.g;
                                for (ByteBuffer byteBuffer : c2) {
                                    k.write(byteBuffer.array());
                                    if (this.f508o) {
                                        break;
                                    }
                                    long capacity = j4 + byteBuffer.capacity();
                                    if (b2) {
                                        j = this.s;
                                    } else {
                                        j = this.r;
                                    }
                                    cm3 cm3Var3 = cm3Var2;
                                    q(j + capacity, cm3Var3.g, cm3Var3.b);
                                    cm3Var2 = cm3Var3;
                                    j4 = capacity;
                                }
                                cm3Var = cm3Var2;
                                if (b2) {
                                    this.r = j3;
                                } else {
                                    this.s = j3;
                                }
                                it2 = it3;
                            }
                        } else {
                            throw new IOException(vn4Var.f + " data length is invalid, expect is " + vn4Var.h + ", but actual is " + d2);
                        }
                    }
                }
                continue;
            }
        }
    }
}
