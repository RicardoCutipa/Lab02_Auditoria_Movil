package com.wandoujia.download.rpc;

import android.content.Context;
import android.os.PowerManager;
import android.text.TextUtils;
import com.google.firebase.perf.network.FirebasePerfHttpClient;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.snaptube.util.ProductionEnv;
import com.snaptube.video.videoextractor.net.HttpHeader;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import com.wandoujia.download.listener.NetworkStatusStub;
import com.wandoujia.download.rpc.IBlockDownloadTask;
import com.wandoujia.download.utils.CrcCalculator;
import com.wandoujia.download.utils.StorageUtil;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import o.ab0;
import o.c76;
import o.di2;
import o.eg8;
import o.ih;
import o.ji2;
import o.lm3;
import o.ns1;
import o.vb6;
import o.vr1;
import o.z35;
import org.apache.http.Header;
import org.apache.http.HeaderIterator;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.conn.ConnectTimeoutException;
import org.apache.http.conn.params.ConnRouteParams;
/* loaded from: classes4.dex */
public class SingleThreadBlockDownloadTask implements IBlockDownloadTask {
    public final Context a;
    public final g b;
    public final NetworkStatusStub c;
    public lm3 d;
    public final Executor e;
    public final Runnable f = new b();
    public final c g;
    public long h;
    public final String i;
    public CrcCalculator j;
    public Map k;

    /* loaded from: classes4.dex */
    public enum NetworkType {
        NETWORK_OK,
        NETWORK_NO_CONNECTION,
        NETWORK_WAIT_WIFI_OR_USB
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[NetworkStatusStub.NetworkStatus.values().length];
            b = iArr;
            try {
                iArr[NetworkStatusStub.NetworkStatus.NETWORK_USB_CONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[NetworkStatusStub.NetworkStatus.NETWORK_WIFI_CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[NetworkStatusStub.NetworkStatus.NETWORK_MOBILE_CONNECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[NetworkStatusStub.NetworkStatus.NETWORK_NO_CONNECTION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[NetworkType.values().length];
            a = iArr2;
            try {
                iArr2[NetworkType.NETWORK_NO_CONNECTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[NetworkType.NETWORK_WAIT_WIFI_OR_USB.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[NetworkType.NETWORK_OK.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* loaded from: classes4.dex */
    public final class b implements Runnable {
        public Thread a;

        /* JADX WARN: Type inference failed for: r1v0, types: [long, android.os.PowerManager$WakeLock] */
        @Override // java.lang.Runnable
        public void run() {
            PowerManager.WakeLock wakeLock;
            IBlockDownloadTask.BlockStatus blockStatus;
            this.a = Thread.currentThread();
            c cVar = SingleThreadBlockDownloadTask.this.g;
            ?? currentTimeMillis = System.currentTimeMillis();
            cVar.m = currentTimeMillis;
            try {
                try {
                    synchronized (SingleThreadBlockDownloadTask.this.g.w) {
                        SingleThreadBlockDownloadTask.q(SingleThreadBlockDownloadTask.this.g);
                        SingleThreadBlockDownloadTask.this.g.x = Thread.currentThread();
                    }
                    wakeLock = ((PowerManager) SingleThreadBlockDownloadTask.this.a.getSystemService("power")).newWakeLock(1, "DOWNLOAD LIBRARY");
                    try {
                        wakeLock.acquire();
                        synchronized (SingleThreadBlockDownloadTask.this.g.u) {
                            SingleThreadBlockDownloadTask.q(SingleThreadBlockDownloadTask.this.g);
                            SingleThreadBlockDownloadTask.this.g.v = ih.f(SingleThreadBlockDownloadTask.u(SingleThreadBlockDownloadTask.this.b), SingleThreadBlockDownloadTask.this.a);
                        }
                        ConnRouteParams.setDefaultProxy(SingleThreadBlockDownloadTask.this.g.v.getParams(), c76.e(SingleThreadBlockDownloadTask.this.a, SingleThreadBlockDownloadTask.this.g.i));
                        while (true) {
                            try {
                                SingleThreadBlockDownloadTask singleThreadBlockDownloadTask = SingleThreadBlockDownloadTask.this;
                                singleThreadBlockDownloadTask.s(singleThreadBlockDownloadTask.g, SingleThreadBlockDownloadTask.this.g.v);
                                break;
                            } catch (RetryDownloadException e) {
                                e.printStackTrace();
                            }
                        }
                        blockStatus = IBlockDownloadTask.BlockStatus.SUCCESS;
                        try {
                            wakeLock.release();
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                        synchronized (SingleThreadBlockDownloadTask.this.g.u) {
                            try {
                                if (SingleThreadBlockDownloadTask.this.g.v != null) {
                                    SingleThreadBlockDownloadTask.this.g.v.e();
                                }
                            } finally {
                            }
                        }
                        synchronized (SingleThreadBlockDownloadTask.this.g.s) {
                            try {
                                if (SingleThreadBlockDownloadTask.this.g.t != null) {
                                    SingleThreadBlockDownloadTask.this.g.t.a();
                                }
                            } finally {
                            }
                        }
                    } catch (StopDownloadException e2) {
                        e = e2;
                        IBlockDownloadTask.BlockStatus blockStatus2 = e.blockStatus;
                        ab0.a(SingleThreadBlockDownloadTask.this.b, e);
                        if (wakeLock != null) {
                            try {
                                wakeLock.release();
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                            }
                        }
                        synchronized (SingleThreadBlockDownloadTask.this.g.u) {
                            try {
                                if (SingleThreadBlockDownloadTask.this.g.v != null) {
                                    SingleThreadBlockDownloadTask.this.g.v.e();
                                }
                            } finally {
                            }
                        }
                        synchronized (SingleThreadBlockDownloadTask.this.g.s) {
                            try {
                                if (SingleThreadBlockDownloadTask.this.g.t != null) {
                                    SingleThreadBlockDownloadTask.this.g.t.a();
                                }
                            } finally {
                            }
                        }
                        this.a = null;
                        blockStatus = blockStatus2;
                        SingleThreadBlockDownloadTask singleThreadBlockDownloadTask2 = SingleThreadBlockDownloadTask.this;
                        singleThreadBlockDownloadTask2.B(blockStatus, singleThreadBlockDownloadTask2.g);
                    } catch (Throwable th3) {
                        th = th3;
                        th.printStackTrace();
                        ab0.a(SingleThreadBlockDownloadTask.this.b, th);
                        if (SingleThreadBlockDownloadTask.this.g.f503o) {
                            blockStatus = null;
                        } else {
                            blockStatus = IBlockDownloadTask.BlockStatus.UNKNOWN_ERROR;
                        }
                        if (wakeLock != null) {
                            try {
                                wakeLock.release();
                            } catch (Throwable th4) {
                                th4.printStackTrace();
                            }
                        }
                        synchronized (SingleThreadBlockDownloadTask.this.g.u) {
                            try {
                                if (SingleThreadBlockDownloadTask.this.g.v != null) {
                                    SingleThreadBlockDownloadTask.this.g.v.e();
                                }
                            } finally {
                            }
                        }
                        synchronized (SingleThreadBlockDownloadTask.this.g.s) {
                            try {
                                if (SingleThreadBlockDownloadTask.this.g.t != null) {
                                    SingleThreadBlockDownloadTask.this.g.t.a();
                                }
                            } finally {
                            }
                        }
                        this.a = null;
                        SingleThreadBlockDownloadTask singleThreadBlockDownloadTask22 = SingleThreadBlockDownloadTask.this;
                        singleThreadBlockDownloadTask22.B(blockStatus, singleThreadBlockDownloadTask22.g);
                    }
                } catch (Throwable th5) {
                    if (currentTimeMillis != 0) {
                        try {
                            currentTimeMillis.release();
                        } catch (Throwable th6) {
                            th6.printStackTrace();
                        }
                    }
                    synchronized (SingleThreadBlockDownloadTask.this.g.u) {
                        try {
                            if (SingleThreadBlockDownloadTask.this.g.v != null) {
                                SingleThreadBlockDownloadTask.this.g.v.e();
                            }
                            synchronized (SingleThreadBlockDownloadTask.this.g.s) {
                                try {
                                    if (SingleThreadBlockDownloadTask.this.g.t != null) {
                                        SingleThreadBlockDownloadTask.this.g.t.a();
                                    }
                                    this.a = null;
                                    throw th5;
                                } finally {
                                }
                            }
                        } finally {
                        }
                    }
                }
            } catch (StopDownloadException e3) {
                e = e3;
                wakeLock = null;
            } catch (Throwable th7) {
                th = th7;
                wakeLock = null;
            }
            this.a = null;
            SingleThreadBlockDownloadTask singleThreadBlockDownloadTask222 = SingleThreadBlockDownloadTask.this;
            singleThreadBlockDownloadTask222.B(blockStatus, singleThreadBlockDownloadTask222.g);
        }

        public b() {
        }
    }

    /* loaded from: classes4.dex */
    public static final class c {
        public IBlockDownloadTask.BlockStatus a;
        public String b;
        public File c;
        public String d;
        public long e;
        public int f;
        public int g;
        public int h;
        public String i;
        public long j;
        public long k;
        public long l;
        public long m;
        public String n;

        /* renamed from: o  reason: collision with root package name */
        public volatile boolean f503o;
        public int p;
        public long q;
        public String r;
        public ji2 t;
        public ih v;
        public Thread x;
        public byte[] s = new byte[0];
        public byte[] u = new byte[0];
        public byte[] w = new byte[0];

        public c(g gVar) {
            this.d = SingleThreadBlockDownloadTask.E(gVar.j);
            this.i = eg8.a(gVar.b);
            this.b = gVar.c;
            this.j = gVar.a;
            long j = gVar.h;
            if (j > 0) {
                this.k = (j - gVar.g) + 1;
            }
        }
    }

    public SingleThreadBlockDownloadTask(Context context, g gVar, NetworkStatusStub networkStatusStub, Executor executor) {
        this.a = context;
        this.c = networkStatusStub;
        this.e = executor;
        this.b = gVar;
        this.g = new c(gVar);
        List list = gVar.q;
        if (list != null && list.size() > 0) {
            this.j = new CrcCalculator(gVar.q, gVar.a + gVar.g, gVar.r);
        }
        this.i = String.valueOf(System.currentTimeMillis());
    }

    public static String E(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String lowerCase = str.trim().toLowerCase(Locale.ENGLISH);
        int indexOf = lowerCase.indexOf(59);
        if (indexOf > 0) {
            return lowerCase.substring(0, indexOf);
        }
        return lowerCase;
    }

    public static void n(CrcCalculator crcCalculator, byte[] bArr, int i) {
        if (crcCalculator != null) {
            try {
                crcCalculator.a(bArr, i);
            } catch (CrcCalculator.CrcVerifiedException e) {
                e.printStackTrace();
                throw new StopDownloadException(IBlockDownloadTask.BlockStatus.CRC_VERIFY_ERROR, e.getMessage());
            }
        }
    }

    public static void o(c cVar) {
        try {
            TimeUnit.MILLISECONDS.sleep(500L);
        } catch (InterruptedException e) {
            e.printStackTrace();
            q(cVar);
        }
        if (StorageUtil.m()) {
            return;
        }
        throw new StopDownloadException(IBlockDownloadTask.BlockStatus.QUEUED_FOR_MEDIA, "external media not mounted while writing destination file");
    }

    public static void p(c cVar) {
        if (cVar.j - cVar.l > 409600) {
            if (cVar.c == null) {
                cVar.c = new File(cVar.b);
            }
            if (cVar.c.exists()) {
                cVar.l = cVar.j;
                return;
            }
            q(cVar);
            o(cVar);
            throw new StopDownloadException(IBlockDownloadTask.BlockStatus.FILE_NOT_FOUND, "download file has been deleted");
        }
    }

    public static void q(c cVar) {
        if (!cVar.f503o) {
            return;
        }
        throw new StopDownloadException("state is needToStop, let's stop");
    }

    public static String u(g gVar) {
        String str;
        if (gVar == null || (str = gVar.i) == null) {
            return DownloadConstants.b;
        }
        return str;
    }

    public final void A(c cVar, HttpResponse httpResponse) {
        ProductionEnv.v(NativeAdPresenter.DOWNLOAD, "got HTTP response code 503");
        int i = cVar.h;
        cVar.h = i + 1;
        if (i < 5) {
            Header firstHeader = httpResponse.getFirstHeader("Retry-After");
            if (firstHeader != null) {
                ProductionEnv.v(NativeAdPresenter.DOWNLOAD, "Retry-After :" + firstHeader.getValue());
                try {
                    cVar.e = Integer.parseInt(firstHeader.getValue()) * 1000;
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
                long j = cVar.e;
                if (j >= 100) {
                    if (j > AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS) {
                        cVar.e = AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS;
                    }
                } else {
                    cVar.e = 100L;
                }
            } else {
                cVar.e = 1000L;
            }
            try {
                Thread.sleep(cVar.e);
            } catch (InterruptedException unused) {
                q(cVar);
            }
            throw new RetryDownloadException("we get '503' response code, which means the server is unavailavle, sleep then retry.");
        }
        IBlockDownloadTask.BlockStatus blockStatus = IBlockDownloadTask.BlockStatus.HTTP_ERROR;
        throw new StopDownloadException(blockStatus, "http error " + httpResponse.getStatusLine().getStatusCode());
    }

    public final void B(IBlockDownloadTask.BlockStatus blockStatus, c cVar) {
        if (blockStatus != null && cVar.a != blockStatus && !cVar.f503o) {
            cVar.a = blockStatus;
            this.d.b(this.b.f, System.currentTimeMillis() - cVar.m);
            this.d.a(this, this.b.f, blockStatus);
        }
    }

    public final void C(c cVar, HttpResponse httpResponse) {
        Header firstHeader = httpResponse.getFirstHeader("Content-Disposition");
        if (firstHeader != null) {
            cVar.n = firstHeader.getValue();
        }
        if (cVar.d == null) {
            Header firstHeader2 = httpResponse.getFirstHeader("Content-Type");
            if (firstHeader2 != null) {
                cVar.d = E(firstHeader2.getValue());
            }
            vr1.b().d(this.b.l, cVar.d);
        }
        Header firstHeader3 = httpResponse.getFirstHeader(Command.HTTP_HEADER_ETAG);
        if (firstHeader3 != null && !TextUtils.isEmpty(firstHeader3.getValue())) {
            firstHeader3.getValue();
        }
        Header firstHeader4 = httpResponse.getFirstHeader("Content-Length");
        if (firstHeader4 != null && !TextUtils.isEmpty(firstHeader4.getValue())) {
            try {
                cVar.q = Long.parseLong(firstHeader4.getValue());
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
        long j = cVar.q;
        if (j >= 0 && cVar.k == 0) {
            cVar.k = j;
            g gVar = this.b;
            if (!gVar.p) {
                this.d.g(gVar.f, j);
            }
        }
    }

    public final void D() {
        c cVar = this.g;
        cVar.f = 0;
        cVar.m = System.currentTimeMillis();
    }

    public final void F(c cVar, InputStream inputStream) {
        int i;
        byte[] bArr = new byte[4096];
        while (true) {
            long currentTimeMillis = System.currentTimeMillis();
            try {
                i = inputStream.read(bArr);
            } catch (IOException e) {
                e.printStackTrace();
                q(cVar);
                x(cVar, e);
                i = 0;
            }
            long j = cVar.k;
            if (j > 0) {
                if (i == -1) {
                    if (cVar.j < j) {
                        q(cVar);
                        throw new RetryDownloadException("the state bytesRead is smaller than excepted!");
                    }
                    return;
                }
                long j2 = i;
                long j3 = cVar.j;
                if (j2 + j3 > j) {
                    I(cVar, bArr, (int) (j - j3));
                    return;
                }
                I(cVar, bArr, i);
                long j4 = this.b.s;
                if (j4 > 0) {
                    long currentTimeMillis2 = ((j2 * 1000) / j4) - (System.currentTimeMillis() - currentTimeMillis);
                    if (currentTimeMillis2 > 0) {
                        try {
                            Thread.sleep(currentTimeMillis2);
                        } catch (InterruptedException unused) {
                            q(cVar);
                        }
                    }
                }
            } else if (i == -1) {
                return;
            } else {
                I(cVar, bArr, i);
                ProductionEnv.d("SingleDownload", "bytesRead:" + i);
                long j5 = this.b.s;
                if (j5 > 0) {
                    long currentTimeMillis3 = ((i * 1000) / j5) - (System.currentTimeMillis() - currentTimeMillis);
                    if (currentTimeMillis3 > 0) {
                        try {
                            Thread.sleep(currentTimeMillis3);
                        } catch (InterruptedException unused2) {
                            q(cVar);
                        }
                    }
                }
            }
        }
    }

    public final void G(byte[] bArr, int i, c cVar) {
        if (cVar.f503o) {
            return;
        }
        long j = cVar.j + i;
        cVar.j = j;
        this.d.c(this.b.f, j, bArr, i, null, 0L);
    }

    public final boolean H() {
        g gVar = this.b;
        if (gVar.g + this.g.j <= 0 && !gVar.p) {
            return false;
        }
        return true;
    }

    public final void I(c cVar, byte[] bArr, int i) {
        n(this.j, bArr, i);
        J(cVar, bArr, i);
        p(cVar);
        vb6 a2 = ns1.a();
        if (a2 != null) {
            a2.a(i * 8);
        }
        G(bArr, i, cVar);
    }

    public final void J(c cVar, byte[] bArr, int i) {
        if (TextUtils.isEmpty(cVar.b)) {
            try {
                g gVar = this.b;
                cVar.b = this.d.f(this.b.f, StorageUtil.a(gVar.e, cVar.i, gVar.d, cVar.n, gVar.n, cVar.k, null));
            } catch (StorageUtil.GenerateSaveFileException e) {
                q(cVar);
                throw new StopDownloadException(IBlockDownloadTask.BlockStatus.QUEUED_FOR_MEDIA, e.getMessage(), e);
            }
        }
        try {
            synchronized (cVar.s) {
                q(cVar);
                if (cVar.t == null) {
                    ji2 ji2Var = new ji2(cVar.b);
                    cVar.t = ji2Var;
                    ji2Var.c(this.h);
                }
            }
            cVar.t.d(bArr, 0, i);
        } catch (IOException e2) {
            ProductionEnv.logException("WriteDataException", e2);
            v(cVar, e2);
        }
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public int c() {
        return this.g.p;
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public void d(g gVar, lm3 lm3Var) {
        this.d = lm3Var;
        B(IBlockDownloadTask.BlockStatus.PENDING, this.g);
        this.e.execute(this.f);
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public void f(Map map) {
        this.k = map;
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public IBlockDownloadTask.BlockStatus getStatus() {
        return this.g.a;
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public int l() {
        return this.b.f;
    }

    public final void m() {
        int i = a.a[t().ordinal()];
        if (i != 1 && i != 2) {
            return;
        }
        throw new StopDownloadException(IBlockDownloadTask.BlockStatus.QUEUED_FOR_WIFI_OR_USB, "Download can not be executed caused by no wifi or ReverseProxy");
    }

    public final HttpGet r(c cVar) {
        HttpGet httpGet = new HttpGet(cVar.i);
        Map map = this.k;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                for (String str : (List) entry.getValue()) {
                    httpGet.addHeader((String) entry.getKey(), str);
                }
            }
        }
        if (H()) {
            g gVar = this.b;
            long j = gVar.g + cVar.j;
            this.h = j;
            long j2 = gVar.h;
            if (j > j2) {
                httpGet.addHeader(Command.HTTP_HEADER_RANGE, "bytes=" + j + "-");
            } else {
                httpGet.addHeader(Command.HTTP_HEADER_RANGE, "bytes=" + j + "-" + j2);
            }
            if (cVar.i.contains("wdjcdn.com")) {
                httpGet.addHeader(HttpHeader.KEY_REFERER, "http://android.wdjcdn.com/");
            }
            HeaderIterator headerIterator = httpGet.headerIterator();
            StringBuilder sb = new StringBuilder();
            while (headerIterator.hasNext()) {
                Header nextHeader = headerIterator.nextHeader();
                sb.append(nextHeader.getName());
                sb.append(":");
                sb.append(nextHeader.getValue());
                sb.append(";");
            }
            cVar.r = sb.toString();
        }
        return httpGet;
    }

    public final void s(c cVar, ih ihVar) {
        if (!TextUtils.isEmpty(this.b.b)) {
            D();
            HttpGet r = r(cVar);
            m();
            try {
                try {
                    HttpResponse execute = FirebasePerfHttpClient.execute(ihVar, r);
                    w(cVar, execute);
                    C(cVar, execute);
                    InputStream content = execute.getEntity().getContent();
                    B(IBlockDownloadTask.BlockStatus.RUNNING, cVar);
                    F(cVar, content);
                } catch (IOException e) {
                    e.printStackTrace();
                    x(cVar, e);
                }
                return;
            } finally {
                r.abort();
            }
        }
        throw new StopDownloadException(IBlockDownloadTask.BlockStatus.URL_NULL_ERROR, "download url is null");
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public void stop() {
        if (this.g.f503o) {
            return;
        }
        this.g.f503o = true;
        synchronized (this.g.u) {
            try {
                ih ihVar = this.g.v;
                if (ihVar != null) {
                    ihVar.e();
                }
            } finally {
            }
        }
        synchronized (this.g.s) {
            try {
                ji2 ji2Var = this.g.t;
                if (ji2Var != null) {
                    ji2Var.a();
                }
            } finally {
            }
        }
        synchronized (this.g.w) {
            try {
                Thread thread = this.g.x;
                if (thread != null) {
                    thread.interrupt();
                    this.g.x = null;
                }
            } finally {
            }
        }
    }

    public final NetworkType t() {
        int i = a.b[this.c.a().ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            return NetworkType.NETWORK_NO_CONNECTION;
        }
        return NetworkType.NETWORK_OK;
    }

    public final void v(c cVar, IOException iOException) {
        q(cVar);
        long y = di2.y(StorageUtil.i(cVar.b).getAbsolutePath());
        g gVar = this.b;
        if (y < (gVar.h - (gVar.g + cVar.j)) + 1) {
            throw new StopDownloadException(IBlockDownloadTask.BlockStatus.INSUFFICIENT_STORAGE, "insufficient space while writing destination file", iOException);
        }
        o(cVar);
        throw new StopDownloadException(IBlockDownloadTask.BlockStatus.FILE_ERROR, iOException.getMessage(), iOException);
    }

    public final void w(c cVar, HttpResponse httpResponse) {
        int statusCode = httpResponse.getStatusLine().getStatusCode();
        cVar.p = statusCode;
        if (statusCode == 200 && !this.b.p) {
            File file = cVar.c;
            if (file != null && file.exists()) {
                di2.r(cVar.c);
                this.h = 0L;
            }
        } else if (statusCode != 206) {
            if (statusCode >= 500) {
                A(cVar, httpResponse);
            } else if (statusCode == 416) {
                z(cVar);
            } else if (statusCode != 301 && statusCode != 302 && statusCode != 303 && statusCode != 307) {
                IBlockDownloadTask.BlockStatus blockStatus = IBlockDownloadTask.BlockStatus.HTTP_ERROR;
                throw new StopDownloadException(blockStatus, "http error " + cVar.p);
            } else {
                y(cVar, httpResponse);
            }
        }
    }

    public final void x(c cVar, IOException iOException) {
        q(cVar);
        int i = a.a[t().ordinal()];
        if (i != 1 && i != 2) {
            if (!(iOException instanceof ConnectTimeoutException) && !(iOException instanceof SocketTimeoutException)) {
                int i2 = cVar.h;
                if (i2 < 5) {
                    int i3 = i2 + 1;
                    cVar.h = i3;
                    try {
                        TimeUnit.MILLISECONDS.sleep((1 << i3) * 500);
                    } catch (InterruptedException unused) {
                        q(cVar);
                    }
                    throw new RetryDownloadException("meet IO exception, we need retry", iOException);
                }
                throw new StopDownloadException(IBlockDownloadTask.BlockStatus.EXCEED_MAX_RETRY_TIMES, "While getting data, IOException has been happens, and retried times has reached MAX_RETRIES", iOException);
            } else if (!z35.z(this.a)) {
                throw new StopDownloadException(IBlockDownloadTask.BlockStatus.INTERNET_NO_ACCESS, "no network access", iOException);
            } else {
                throw new StopDownloadException(IBlockDownloadTask.BlockStatus.CONNECTION_TIMEOUT, "unable to connect server.", iOException);
            }
        }
        throw new StopDownloadException(IBlockDownloadTask.BlockStatus.QUEUED_FOR_WIFI_OR_USB, "WIFI is disconnected, can't getting data", iOException);
    }

    public final void y(c cVar, HttpResponse httpResponse) {
        int i = cVar.f;
        cVar.f = i + 1;
        if (i < 5) {
            Header firstHeader = httpResponse.getFirstHeader("Location");
            if (firstHeader != null && !TextUtils.isEmpty(firstHeader.getValue())) {
                String value = firstHeader.getValue();
                try {
                    value = new URL(new URL(cVar.i), value).toString();
                } catch (Throwable unused) {
                }
                cVar.i = eg8.a(value);
                throw new RetryDownloadException("we get '" + httpResponse.getStatusLine().getStatusCode() + "' response code, which need to redirect to " + cVar.i);
            }
            throw new StopDownloadException(IBlockDownloadTask.BlockStatus.RESOLVE_REDIRECT_URL_FAILED, "Redirect URI is null");
        }
        throw new StopDownloadException(IBlockDownloadTask.BlockStatus.TOO_MANY_REDIRECTS, "too many redirects");
    }

    public final void z(c cVar) {
        int i = cVar.g;
        cVar.g = i + 1;
        if (i >= 2) {
            IBlockDownloadTask.BlockStatus blockStatus = IBlockDownloadTask.BlockStatus.HTTP_ERROR;
            throw new StopDownloadException(blockStatus, "http error " + cVar.p);
        }
        cVar.j = 0L;
        throw new RetryDownloadException("we get '416' response code, which need to restart.");
    }

    /* loaded from: classes4.dex */
    public static class RetryDownloadException extends Exception {
        private RetryDownloadException(String str) {
            super(str);
        }

        private RetryDownloadException(String str, Throwable th) {
            super(str, th);
        }

        private RetryDownloadException(Throwable th) {
            super(th);
        }
    }

    /* loaded from: classes4.dex */
    public static final class StopDownloadException extends Exception {
        private final IBlockDownloadTask.BlockStatus blockStatus;

        private StopDownloadException(String str) {
            this((IBlockDownloadTask.BlockStatus) null, str);
        }

        private StopDownloadException(IBlockDownloadTask.BlockStatus blockStatus, String str) {
            this(blockStatus, str, (Throwable) null);
        }

        private StopDownloadException(IBlockDownloadTask.BlockStatus blockStatus, String str, Throwable th) {
            super(str, th);
            this.blockStatus = blockStatus;
        }
    }
}
