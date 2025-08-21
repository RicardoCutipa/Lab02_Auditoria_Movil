package com.mbridge.msdk.foundation.same.net;

import com.mbridge.msdk.foundation.tools.ad;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.GZIPInputStream;
/* loaded from: classes3.dex */
public abstract class i<T> implements Comparable<i<T>> {
    private static final String c = "i";
    protected ConcurrentHashMap<String, String> a;
    protected e<T> b;
    private final int d;
    private final String e;
    private final boolean f;
    private boolean g;
    private j h;
    private l i;
    private Integer j;
    private int k;

    public i(int i, String str, e<T> eVar) {
        this.a = new ConcurrentHashMap<>();
        this.g = false;
        this.k = 2;
        this.e = str;
        this.d = i;
        this.b = eVar;
        this.f = false;
        this.i = new b();
    }

    public abstract k<T> a(com.mbridge.msdk.foundation.same.net.f.c cVar);

    public final void a() {
        this.g = true;
    }

    public int b() {
        return this.k;
    }

    public final void c() {
        e<T> eVar = this.b;
        if (eVar != null) {
            eVar.onCancel();
        }
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object obj) {
        i iVar = (i) obj;
        int b = b();
        int b2 = iVar.b();
        if (b == b2) {
            return this.j.intValue() - iVar.j.intValue();
        }
        return b2 - b;
    }

    public final void d() {
        e<T> eVar = this.b;
        if (eVar != null) {
            eVar.onFinish();
        }
    }

    public final void e() {
        e<T> eVar = this.b;
        if (eVar != null) {
            eVar.onNetworking();
        }
    }

    public final void f() {
        e<T> eVar = this.b;
        if (eVar != null) {
            eVar.onPreExecute();
        }
    }

    public final void g() {
        e<T> eVar = this.b;
        if (eVar != null) {
            eVar.onRetry();
        }
    }

    public byte[] h() {
        return null;
    }

    public final int i() {
        try {
            return this.i.f();
        } catch (Exception unused) {
            return 0;
        }
    }

    public final int j() {
        try {
            return this.i.c();
        } catch (Exception unused) {
            return 10;
        }
    }

    public final Map<String, String> k() {
        return this.a;
    }

    public final int l() {
        return this.d;
    }

    public final int m() {
        try {
            return this.i.d();
        } catch (Exception unused) {
            return 10;
        }
    }

    public final l n() {
        return this.i;
    }

    public final int o() {
        try {
            return this.i.a();
        } catch (Exception unused) {
            return 10;
        }
    }

    public final int p() {
        try {
            return this.i.e();
        } catch (Exception unused) {
            return 10;
        }
    }

    public final boolean q() {
        return this.g;
    }

    public final void r() {
        a("Charset", "UTF-8");
        if (this.f) {
            a("Connection", "keep-alive");
        } else {
            a("Connection", "close");
        }
    }

    public final String s() {
        return this.e;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.g) {
            str = "[X] ";
        } else {
            str = "[ ] ";
        }
        sb.append(str);
        sb.append(this.e);
        sb.append(" ");
        sb.append(b());
        sb.append(" ");
        sb.append(this.j);
        return sb.toString();
    }

    public final void a(int i) {
        if (i < 1 || i > 4) {
            return;
        }
        this.k = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final i<?> b(int i) {
        this.j = Integer.valueOf(i);
        return this;
    }

    public final void a(long j, long j2) {
        e<T> eVar = this.b;
        if (eVar != null) {
            eVar.onProgressChange(j, j2);
        }
    }

    public final void a(com.mbridge.msdk.foundation.same.net.b.a aVar) {
        e<T> eVar = this.b;
        if (eVar != null) {
            eVar.onError(aVar);
        }
    }

    public final void a(k<T> kVar) {
        e<T> eVar = this.b;
        if (eVar != null) {
            eVar.onSuccess(kVar);
        }
    }

    public final void a(String str) {
        j jVar = this.h;
        if (jVar != null) {
            jVar.b(this);
        }
    }

    public i(int i, String str, e<T> eVar, boolean z) {
        this.a = new ConcurrentHashMap<>();
        this.g = false;
        this.k = 2;
        this.e = str;
        this.d = i;
        this.b = eVar;
        this.f = z;
        this.i = new b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final i<?> a(l lVar) {
        this.i = lVar;
        return this;
    }

    public byte[] a(com.mbridge.msdk.foundation.same.net.f.b bVar, c cVar) throws IOException, com.mbridge.msdk.foundation.same.net.b.a {
        if (bVar.a() != null) {
            return a(bVar);
        }
        return new byte[0];
    }

    private byte[] a(com.mbridge.msdk.foundation.same.net.f.b bVar) throws IOException, com.mbridge.msdk.foundation.same.net.b.a {
        ByteArrayOutputStream byteArrayOutputStream;
        InputStream inputStream;
        InputStream inputStream2 = null;
        try {
            InputStream a = bVar.a();
            try {
                if (com.mbridge.msdk.foundation.same.net.g.b.b(bVar.b()) && !(a instanceof GZIPInputStream)) {
                    a = new GZIPInputStream(a);
                }
                if (a != null) {
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int read = a.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            byteArrayOutputStream2.write(bArr, 0, read);
                        }
                        byte[] byteArray = byteArrayOutputStream2.toByteArray();
                        try {
                            a.close();
                            byteArrayOutputStream2.close();
                        } catch (IOException e) {
                            ad.b(c, e.getMessage());
                        }
                        return byteArray;
                    } catch (Throwable th) {
                        inputStream = a;
                        byteArrayOutputStream = byteArrayOutputStream2;
                        th = th;
                        inputStream2 = inputStream;
                        if (inputStream2 != null) {
                            try {
                                inputStream2.close();
                            } catch (IOException e2) {
                                ad.b(c, e2.getMessage());
                                throw th;
                            }
                        }
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        throw th;
                    }
                }
                throw new com.mbridge.msdk.foundation.same.net.b.a(7, null);
            } catch (Throwable th2) {
                th = th2;
                inputStream = a;
                byteArrayOutputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
    }

    public i(int i, String str) {
        this.a = new ConcurrentHashMap<>();
        this.b = null;
        this.g = false;
        this.k = 2;
        this.e = str;
        this.d = i;
        this.f = false;
        this.i = new b();
    }

    public final void a(e<T> eVar) {
        this.b = eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final i<?> a(j jVar) {
        this.h = jVar;
        return this;
    }

    public final void a(String str, String str2) {
        this.a.remove(str);
        this.a.put(str, str2);
    }
}
