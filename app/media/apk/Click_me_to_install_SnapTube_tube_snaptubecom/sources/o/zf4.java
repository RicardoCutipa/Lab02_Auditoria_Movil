package o;

import com.wandoujia.m3u8download.M3u8DownloadException;
import com.wandoujia.m3u8download.model.Key;
import com.wandoujia.m3u8download.model.MasterPlaylist;
import com.wandoujia.m3u8download.model.MediaPlaylist;
import com.wandoujia.m3u8download.model.MediaSegment;
import com.wandoujia.m3u8download.model.Playlist;
import com.wandoujia.m3u8download.model.VariantStream;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import o.n17;
/* loaded from: classes4.dex */
public class zf4 implements Callable, n17.a {
    public ExecutorService a;
    public final String b;
    public final String c;
    public yf4 f;
    public Future g;
    public volatile boolean h;
    public long i;
    public long j;
    public volatile long l;
    public volatile long m;
    public MediaPlaylist n;

    /* renamed from: o  reason: collision with root package name */
    public int f691o;
    public volatile long p;
    public List d = new ArrayList();
    public List e = new ArrayList();
    public final int k = 10;
    public int q = 4;
    public volatile int r = 0;
    public boolean s = true;
    public final Runnable t = new b();

    /* loaded from: classes4.dex */
    public class a implements Comparator {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(VariantStream variantStream, VariantStream variantStream2) {
            return variantStream.getBandwidth() - variantStream2.getBandwidth();
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Thread.sleep(zf4.this.r);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            zf4.this.u();
        }
    }

    public zf4(String str, String str2) {
        this.b = str;
        this.c = str2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
        r8.write(r0, 0, r7 - r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A(com.wandoujia.m3u8download.model.MediaSegment r7, java.io.OutputStream r8) {
        /*
            r6 = this;
            java.lang.String r0 = r6.o()
            com.wandoujia.m3u8download.model.MediaPlaylist r1 = r6.n
            java.lang.String r2 = r7.getUri()
            java.lang.String r1 = r1.getResUrl(r2)
            java.lang.String r1 = o.ag4.h(r1)
            java.lang.String r0 = o.ag4.m(r0, r1)
            java.io.File r1 = new java.io.File
            r1.<init>(r0)
            boolean r0 = r1.exists()
            if (r0 == 0) goto L71
            boolean r0 = r1.isFile()
            if (r0 == 0) goto L71
            r0 = 0
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L68
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L68
            byte[] r0 = o.ag4.e()     // Catch: java.lang.Throwable -> L40
            int r1 = r7.getRangeStart()     // Catch: java.lang.Throwable -> L40
            if (r1 <= 0) goto L44
            int r1 = r7.getRangeStart()     // Catch: java.lang.Throwable -> L40
            long r3 = (long) r1     // Catch: java.lang.Throwable -> L40
            r2.skip(r3)     // Catch: java.lang.Throwable -> L40
            goto L44
        L40:
            r7 = move-exception
            r8 = r0
            r0 = r2
            goto L6a
        L44:
            int r7 = r7.getRangeLength()     // Catch: java.lang.Throwable -> L40
            r1 = 0
            r3 = 0
        L4a:
            int r4 = r2.read(r0)     // Catch: java.lang.Throwable -> L40
            r5 = -1
            if (r4 == r5) goto L61
            if (r7 <= 0) goto L5c
            int r5 = r3 + r4
            if (r5 <= r7) goto L5c
            int r7 = r7 - r3
            r8.write(r0, r1, r7)     // Catch: java.lang.Throwable -> L40
            goto L61
        L5c:
            r8.write(r0, r1, r4)     // Catch: java.lang.Throwable -> L40
            int r3 = r3 + r4
            goto L4a
        L61:
            o.ag4.a(r2)
            o.ag4.p(r0)
            return
        L68:
            r7 = move-exception
            r8 = r0
        L6a:
            o.ag4.a(r0)
            o.ag4.p(r8)
            throw r7
        L71:
            com.wandoujia.m3u8download.M3u8DownloadException r7 = new com.wandoujia.m3u8download.M3u8DownloadException
            r8 = 6
            java.lang.String r0 = "merge fail:ts file invalid"
            r7.<init>(r8, r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: o.zf4.A(com.wandoujia.m3u8download.model.MediaSegment, java.io.OutputStream):void");
    }

    public void B(boolean z) {
        this.s = z;
    }

    public void C(int i) {
        this.q = i;
    }

    public void D(ExecutorService executorService) {
        this.a = executorService;
    }

    public void E(yf4 yf4Var) {
        this.f = yf4Var;
    }

    public void F() {
        synchronized (this) {
            try {
                if (this.g == null) {
                    this.g = this.a.submit(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void G() {
        synchronized (this) {
            try {
                Future future = this.g;
                if (future != null) {
                    future.cancel(true);
                }
                for (n17 n17Var : this.e) {
                    n17Var.o();
                }
                this.h = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        w();
    }

    @Override // o.n17.a
    public void a(n17 n17Var, int i, int i2, int i3) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.p >= 200) {
            synchronized (this) {
                this.p = currentTimeMillis;
            }
            u();
        } else if (currentTimeMillis <= this.p) {
        } else {
            int i4 = (int) (currentTimeMillis - this.p);
            synchronized (this) {
                this.r = 200 - i4;
                this.a.submit(this.t);
                this.p += 200;
            }
        }
    }

    @Override // o.n17.a
    public void b(n17 n17Var) {
        boolean isEmpty;
        String z;
        ag4.n("task:", n17Var.g() + "", "finished");
        synchronized (this) {
            this.e.remove(n17Var);
            isEmpty = this.e.isEmpty();
        }
        if (isEmpty) {
            try {
                if (this.s) {
                    ag4.n("all finished, merge segments");
                    r();
                    z = null;
                } else {
                    ag4.n("all finished, readSegmentInfoTofile");
                    z = z();
                }
                synchronized (this) {
                    this.l = this.i;
                }
                ag4.n("task success");
                u();
                t(z);
            } catch (M3u8DownloadException e) {
                c(n17Var, e);
            }
        }
    }

    @Override // o.n17.a
    public void c(n17 n17Var, M3u8DownloadException m3u8DownloadException) {
        synchronized (this) {
            try {
                if (this.h) {
                    return;
                }
                for (n17 n17Var2 : this.e) {
                    n17Var2.o();
                }
                s(m3u8DownloadException);
                this.h = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        try {
            synchronized (this) {
                if (this.h) {
                    return "";
                }
                v();
                m();
                l(this.n);
                return "";
            }
        } catch (M3u8DownloadException e) {
            s(e);
            return "";
        } catch (Exception e2) {
            s(new M3u8DownloadException(e2));
            return "";
        }
    }

    public final boolean f(int i) {
        long j = this.j;
        if (j <= 0) {
            return false;
        }
        int i2 = (int) ((i / ((float) j)) * 10.0f);
        if (i2 < 1) {
            i2 = 1;
        }
        long j2 = i2;
        if (j2 == this.m) {
            return false;
        }
        this.m = j2;
        return true;
    }

    public final boolean g() {
        boolean z;
        synchronized (this) {
            try {
                z = true;
                this.f691o++;
                if (this.h || this.f691o > 2) {
                    z = false;
                }
            } finally {
            }
        }
        return z;
    }

    public final byte[] h(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr3);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, ivParameterSpec);
        return cipher.doFinal(bArr);
    }

    public final void i(MediaSegment mediaSegment, OutputStream outputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        A(mediaSegment, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Key key = mediaSegment.getKey();
        String m = ag4.m(o(), ag4.h(this.n.getResUrl(key.getUri())));
        String q = ag4.q(m);
        if (q != null && q.length() != 0) {
            String iv = key.getIv();
            if (iv == null || iv.length() == 0) {
                iv = q(this.n.getMediaSegmentSequence(mediaSegment));
            }
            outputStream.write(h(byteArray, q.getBytes("utf-8"), iv.getBytes("utf-8")));
            return;
        }
        ag4.c(m);
        throw new M3u8DownloadException(2, "key file is invalid");
    }

    public void j() {
        ag4.b(o());
    }

    public final String k(String str) {
        if (str != null) {
            try {
                if (!str.isEmpty()) {
                    String h = ag4.h(str);
                    if (h != null) {
                        String m = ag4.m(o(), h);
                        if (ag4.j(m)) {
                            return m;
                        }
                        ag4.n("download:", str);
                        v63.a(str, m);
                        if (ag4.f(m) > 0) {
                            return m;
                        }
                        ag4.c(m);
                        throw new M3u8DownloadException(2, "file length invalid");
                    }
                    throw new M3u8DownloadException(1, "getSaveName error, url:" + str);
                }
            } catch (Exception e) {
                if (e instanceof M3u8DownloadException) {
                    throw ((M3u8DownloadException) e);
                }
                throw new M3u8DownloadException(e);
            }
        }
        throw new M3u8DownloadException(3, "url is empty");
    }

    public final void l(MediaPlaylist mediaPlaylist) {
        long j;
        int i;
        int i2;
        int i3;
        if (mediaPlaylist.isVod()) {
            String o2 = o();
            if (o2 != null && !o2.isEmpty()) {
                this.n = mediaPlaylist;
                this.j = mediaPlaylist.getMediaSegments().size();
                this.i = n17.a((int) (j + 10));
                x();
                int size = mediaPlaylist.getMediaSegments().size();
                int i4 = size / this.q;
                if (i4 == 0) {
                    i = 1;
                } else {
                    i = i4;
                }
                in2 in2Var = new in2();
                int i5 = 0;
                while (true) {
                    int i6 = this.q;
                    if (i5 < i6 && (i2 = i5 * i) < size) {
                        if (i5 == i6 - 1) {
                            i3 = size - 1;
                        } else {
                            i3 = (i2 + i) - 1;
                        }
                        int min = Math.min(size - 1, i3);
                        synchronized (this) {
                            try {
                                if (!this.h) {
                                    n17 n17Var = new n17(i5, o2, i2, min, mediaPlaylist);
                                    this.d.add(n17Var);
                                    this.e.add(n17Var);
                                    n17Var.l(this.a);
                                    n17Var.m(in2Var);
                                    n17Var.k(this);
                                    n17Var.n();
                                } else {
                                    return;
                                }
                            } finally {
                            }
                        }
                        i5++;
                    } else {
                        return;
                    }
                }
            } else {
                throw new M3u8DownloadException(1, "getTsDir fail:" + this.c);
            }
        } else {
            throw new M3u8DownloadException(4, "Not support m3u8 live stream");
        }
    }

    public final void m() {
        try {
            y(this.b, k(this.b));
        } catch (Exception e) {
            if (g()) {
                m();
                return;
            }
            throw e;
        }
    }

    public int n() {
        return 10;
    }

    public String o() {
        String str = this.c;
        if (str != null && str.endsWith(".download")) {
            String str2 = this.c;
            return ag4.i(str2.substring(0, str2.lastIndexOf(46)));
        }
        return ag4.i(this.c);
    }

    public final String p(MediaSegment mediaSegment) {
        return ag4.m(o(), ag4.h(this.n.getResUrl(mediaSegment.getUri())));
    }

    public final String q(int i) {
        String binaryString = Integer.toBinaryString(i);
        StringBuilder sb = new StringBuilder();
        int length = 16 - binaryString.length();
        for (int i2 = 0; i2 < length; i2++) {
            sb.append('0');
        }
        sb.append(binaryString);
        return sb.toString();
    }

    public final void r() {
        MediaPlaylist mediaPlaylist = this.n;
        if (mediaPlaylist != null && mediaPlaylist.getMediaSegments() != null && !this.n.getMediaSegments().isEmpty()) {
            String str = this.c + ".tmp";
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(str);
                    for (int i = 0; i < this.n.getMediaSegments().size(); i++) {
                        try {
                            MediaSegment mediaSegment = this.n.getMediaSegments().get(i);
                            Key key = mediaSegment.getKey();
                            if (key != null && !"NONE".equals(key.getMethod())) {
                                i(mediaSegment, fileOutputStream2);
                            } else {
                                A(mediaSegment, fileOutputStream2);
                                if (f(i)) {
                                    u();
                                }
                            }
                        } catch (M3u8DownloadException e) {
                            throw e;
                        } catch (Exception e2) {
                            e = e2;
                            throw new M3u8DownloadException(e);
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream = fileOutputStream2;
                            ag4.a(fileOutputStream);
                            throw th;
                        }
                    }
                    ag4.r(str, this.c);
                    if (ag4.f(this.c) > 0) {
                        j();
                        ag4.a(fileOutputStream2);
                        return;
                    }
                    ag4.c(str);
                    ag4.c(this.c);
                    throw new M3u8DownloadException(6, "rename fail");
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (M3u8DownloadException e3) {
            } catch (Exception e4) {
                e = e4;
            }
        } else {
            throw new M3u8DownloadException(0, "Playlist invalid");
        }
    }

    public final void s(M3u8DownloadException m3u8DownloadException) {
        if (this.h) {
            ag4.n("Task stoped");
            return;
        }
        m3u8DownloadException.printStackTrace();
        yf4 yf4Var = this.f;
        if (yf4Var != null) {
            yf4Var.f(this.b, m3u8DownloadException);
        }
    }

    public final void t(String str) {
        yf4 yf4Var = this.f;
        if (yf4Var != null) {
            yf4Var.b(this.b, str);
        }
    }

    public final void u() {
        ag4.n("notifyProgress");
        synchronized (this) {
            try {
                if (!this.h && this.l < this.i) {
                    long j = 0;
                    long j2 = 0;
                    for (n17 n17Var : this.d) {
                        j += n17Var.d();
                        if (j2 <= 0) {
                            j2 = n17Var.e();
                        }
                    }
                    this.l = j;
                    this.f.d(this.b, this.i, this.l + this.m, j2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void v() {
        yf4 yf4Var = this.f;
        if (yf4Var != null) {
            yf4Var.a(this.b);
        }
    }

    public final void w() {
        yf4 yf4Var = this.f;
        if (yf4Var != null) {
            yf4Var.c(this.b);
        }
    }

    public final void x() {
        yf4 yf4Var = this.f;
        if (yf4Var != null) {
            yf4Var.e(this.b, this.i);
        }
    }

    public final void y(String str, String str2) {
        try {
            synchronized (this) {
                if (this.h) {
                    return;
                }
                Playlist e = hw5.e(str2);
                if (e instanceof MasterPlaylist) {
                    MasterPlaylist masterPlaylist = (MasterPlaylist) e;
                    if (masterPlaylist.getVariantStreams() != null && !masterPlaylist.getVariantStreams().isEmpty()) {
                        masterPlaylist.setUrl(str);
                        List<VariantStream> variantStreams = masterPlaylist.getVariantStreams();
                        Collections.sort(variantStreams, new a());
                        String resUrl = masterPlaylist.getResUrl(variantStreams.get(variantStreams.size() / 2).getUri());
                        synchronized (this) {
                            try {
                                if (this.h) {
                                    return;
                                }
                                y(resUrl, k(resUrl));
                                return;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    ag4.c(str2);
                    throw new M3u8DownloadException(2, "Master Playlist file invalid");
                }
                MediaPlaylist mediaPlaylist = (MediaPlaylist) e;
                if (mediaPlaylist != null && mediaPlaylist.getMediaSegments() != null && !mediaPlaylist.getMediaSegments().isEmpty()) {
                    mediaPlaylist.setUrl(str);
                    this.n = mediaPlaylist;
                    return;
                }
                ag4.c(str2);
                throw new M3u8DownloadException(2, "Media Playlist fail invalid");
            }
        } catch (Exception e2) {
            ag4.c(str2);
            throw e2;
        }
    }

    public final String z() {
        BufferedWriter bufferedWriter;
        List<MediaSegment> mediaSegments = this.n.getMediaSegments();
        BufferedWriter bufferedWriter2 = null;
        if (mediaSegments == null || mediaSegments.isEmpty()) {
            return null;
        }
        File file = new File(o(), "ts_list.txt");
        try {
            try {
                bufferedWriter = new BufferedWriter(new FileWriter(file));
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            for (MediaSegment mediaSegment : mediaSegments) {
                String p = p(mediaSegment);
                if (p != null && new File(p).exists()) {
                    bufferedWriter.write("file '" + p.replace("'", "'\\''") + "'");
                    bufferedWriter.newLine();
                }
            }
            ag4.a(bufferedWriter);
            return file.getAbsolutePath();
        } catch (IOException e2) {
            e = e2;
            bufferedWriter2 = bufferedWriter;
            throw new M3u8DownloadException(e);
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            ag4.a(bufferedWriter2);
            throw th;
        }
    }
}
