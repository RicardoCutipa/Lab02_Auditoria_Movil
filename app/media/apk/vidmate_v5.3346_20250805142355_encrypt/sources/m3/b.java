package m3;

import android.text.TextUtils;
import j3.g;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.Executors;
/* compiled from: PluginDownloader.java */
/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public boolean f2501a;

    /* renamed from: b  reason: collision with root package name */
    public int f2502b;

    /* renamed from: c  reason: collision with root package name */
    public int f2503c;

    /* renamed from: d  reason: collision with root package name */
    public URL f2504d;
    public InputStream e;

    /* renamed from: f  reason: collision with root package name */
    public FileOutputStream f2505f;

    /* renamed from: g  reason: collision with root package name */
    public HttpURLConnection f2506g;

    /* renamed from: h  reason: collision with root package name */
    public long f2507h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f2508i;

    /* renamed from: j  reason: collision with root package name */
    public long f2509j;

    /* renamed from: k  reason: collision with root package name */
    public int f2510k;

    /* renamed from: l  reason: collision with root package name */
    public Exception f2511l;

    /* renamed from: m  reason: collision with root package name */
    public File f2512m;

    /* renamed from: n  reason: collision with root package name */
    public File f2513n;

    /* renamed from: o  reason: collision with root package name */
    public String f2514o;

    /* renamed from: p  reason: collision with root package name */
    public c f2515p;

    /* renamed from: q  reason: collision with root package name */
    public d3.b f2516q;

    public b(d3.b bVar, String str) {
        String str2 = bVar.e;
        this.f2501a = false;
        this.f2502b = 0;
        this.f2503c = 0;
        this.f2504d = null;
        this.f2506g = null;
        this.f2508i = false;
        this.f2509j = 0L;
        this.f2510k = -1;
        try {
            this.f2504d = new URL(str2);
            File file = new File(str);
            this.f2512m = file;
            file.delete();
            this.f2513n = new File(str + ".temp");
        } catch (Exception e) {
            e.printStackTrace();
        }
        Executors.newScheduledThreadPool(2);
        this.f2516q = bVar;
        this.f2514o = bVar.f1141f;
    }

    public final void a() {
        HttpURLConnection httpURLConnection = this.f2506g;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f2506g = null;
        try {
            InputStream inputStream = this.e;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            FileOutputStream fileOutputStream = this.f2505f;
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
        } catch (Exception e6) {
            e6.printStackTrace();
        }
        this.e = null;
        this.f2505f = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b() {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m3.b.b():void");
    }

    public final void c() {
        c cVar = this.f2515p;
        if (cVar != null) {
            cVar.a(e(), d(), this.f2516q);
        }
        this.f2501a = false;
        File file = this.f2512m;
        if (file != null && file.exists()) {
            f();
            return;
        }
        while (true) {
            try {
                this.f2505f = new FileOutputStream(this.f2513n, true);
                b();
            } catch (Exception e) {
                g(-9009, e, 1);
            }
            a();
            if (!this.f2501a) {
                long j6 = this.f2507h;
                if (j6 > 0 && j6 == this.f2513n.length()) {
                    this.f2513n.renameTo(this.f2512m);
                    f();
                    break;
                }
            } else {
                break;
            }
        }
        if (this.f2501a) {
            int i6 = this.f2510k;
            Exception exc = this.f2511l;
            c cVar2 = this.f2515p;
            if (cVar2 != null) {
                cVar2.b(e(), d(), this.f2516q, i6, exc);
            }
        }
    }

    public final String d() {
        File file = this.f2512m;
        if (file != null) {
            return file.getAbsolutePath();
        }
        return "";
    }

    final String e() {
        URL url = this.f2504d;
        if (url != null) {
            return url.toString();
        }
        return "";
    }

    public final void f() {
        if (TextUtils.isEmpty(this.f2514o)) {
            c cVar = this.f2515p;
            if (cVar != null) {
                cVar.d(e(), d(), this.f2516q);
                return;
            }
            return;
        }
        String c6 = g.c(new File(d()));
        if (this.f2514o.equalsIgnoreCase(c6)) {
            c cVar2 = this.f2515p;
            if (cVar2 != null) {
                cVar2.d(e(), d(), this.f2516q);
                return;
            }
            return;
        }
        l3.d.a(d());
        c cVar3 = this.f2515p;
        if (cVar3 != null) {
            String e = e();
            String d2 = d();
            d3.b bVar = this.f2516q;
            StringBuilder c7 = c.b.c("except=");
            c7.append(this.f2514o);
            c7.append(" real=");
            c7.append(c6);
            cVar3.b(e, d2, bVar, 0, new a(c7.toString()));
        }
    }

    public final void g(int i6, Exception exc, int i7) {
        this.f2510k = i6;
        this.f2511l = exc;
        int i8 = this.f2502b + 1;
        this.f2502b = i8;
        if (i8 > i7) {
            this.f2501a = true;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        c();
    }
}
