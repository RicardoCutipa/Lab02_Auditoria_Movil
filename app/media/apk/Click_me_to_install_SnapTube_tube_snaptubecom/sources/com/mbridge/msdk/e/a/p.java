package com.mbridge.msdk.e.a;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.e.a.aa;
import com.mbridge.msdk.e.a.b;
import com.mbridge.msdk.e.a.r;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.Map;
/* loaded from: classes2.dex */
public abstract class p<T> implements Comparable<p<T>> {
    private d a;
    private String b;
    private s c;
    private final aa.a d;
    private int e;
    private final String f;
    private final int g;
    private final int h;
    private final Object i;
    private r.a j;
    private Integer k;
    private q l;
    private boolean m;
    private boolean n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f284o;
    private boolean p;
    private boolean q;
    private v r;
    private b.a s;
    private a t;

    /* loaded from: classes2.dex */
    public interface a {
        void a(p<?> pVar);

        void a(p<?> pVar, r<?> rVar);
    }

    /* loaded from: classes2.dex */
    public enum b {
        LOW,
        NORMAL,
        HIGH,
        IMMEDIATE
    }

    public p(int i, String str) {
        this(i, str, 0);
    }

    public abstract r<T> a(m mVar);

    public Map<String, String> a() {
        return null;
    }

    public abstract void a(T t);

    public final void b(int i) {
        q qVar = this.l;
        if (qVar != null) {
            qVar.a(this, i);
        }
    }

    public final void c(String str) {
        q qVar = this.l;
        if (qVar != null) {
            qVar.b(this);
        }
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object obj) {
        p pVar = (p) obj;
        b e = e();
        b e2 = pVar.e();
        if (e == e2) {
            return this.k.intValue() - pVar.k.intValue();
        }
        return e2.ordinal() - e.ordinal();
    }

    public Map<String, String> d() {
        return Collections.emptyMap();
    }

    public b e() {
        return b.NORMAL;
    }

    public final int f() {
        return this.g;
    }

    public final int g() {
        return this.e;
    }

    public final int h() {
        return this.h;
    }

    public final String i() {
        return this.f;
    }

    public final String j() {
        if (!TextUtils.isEmpty(this.b)) {
            return this.b;
        }
        if (this.a == null) {
            this.a = new com.mbridge.msdk.e.a.a.d();
        }
        String a2 = this.a.a(this);
        this.b = a2;
        return a2;
    }

    public final s k() {
        return this.c;
    }

    public final b.a l() {
        return this.s;
    }

    public final boolean m() {
        boolean z;
        synchronized (this.i) {
            z = this.n;
        }
        return z;
    }

    public final String n() {
        return "application/x-www-form-urlencoded; charset=UTF-8";
    }

    public final byte[] o() {
        Map<String, String> a2 = a();
        if (a2 != null && a2.size() > 0) {
            return a(a2, "UTF-8");
        }
        return null;
    }

    public final boolean p() {
        return this.m;
    }

    public final boolean q() {
        return this.p;
    }

    public final boolean r() {
        return this.q;
    }

    public final int s() {
        return b().a();
    }

    public final void t() {
        synchronized (this.i) {
            this.f284o = true;
        }
    }

    public String toString() {
        String str;
        String str2 = "0x" + Integer.toHexString(this.h);
        StringBuilder sb = new StringBuilder();
        if (m()) {
            str = "[X] ";
        } else {
            str = "[ ] ";
        }
        sb.append(str);
        sb.append(this.f);
        sb.append(" ");
        sb.append(str2);
        sb.append(" ");
        sb.append(e());
        sb.append(" ");
        sb.append(this.k);
        return sb.toString();
    }

    public final boolean u() {
        boolean z;
        synchronized (this.i) {
            z = this.f284o;
        }
        return z;
    }

    public final void v() {
        a aVar;
        synchronized (this.i) {
            aVar = this.t;
        }
        if (aVar != null) {
            aVar.a(this);
        }
    }

    public p(int i, String str, int i2) {
        Uri parse;
        String host;
        this.d = null;
        this.i = new Object();
        int i3 = 0;
        this.m = false;
        this.n = false;
        this.f284o = false;
        this.p = false;
        this.q = false;
        this.s = null;
        this.e = i;
        this.f = str;
        this.g = i2;
        this.r = new f();
        if (!TextUtils.isEmpty(str) && (parse = Uri.parse(str)) != null && (host = parse.getHost()) != null) {
            i3 = host.hashCode();
        }
        this.h = i3;
    }

    public final void a(r.a aVar) {
        this.j = aVar;
    }

    public final void a(int i) {
        this.e = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final p<?> b(boolean z) {
        this.p = z;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final p<?> c(int i) {
        this.k = Integer.valueOf(i);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final p<?> a(q qVar) {
        this.l = qVar;
        return this;
    }

    public v b() {
        return this.r;
    }

    public void c() {
        synchronized (this.i) {
            this.n = true;
            this.j = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final p<?> a(b.a aVar) {
        this.s = aVar;
        return this;
    }

    public final void b(z zVar) {
        r.a aVar;
        synchronized (this.i) {
            aVar = this.j;
        }
        if (aVar != null) {
            aVar.a(zVar);
        }
    }

    private byte[] a(Map<String, String> map, String str) {
        StringBuilder sb = new StringBuilder();
        try {
            int i = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                i++;
                if (entry.getKey() != null) {
                    sb.append(URLEncoder.encode(entry.getKey(), str));
                    sb.append('=');
                    sb.append(URLEncoder.encode(entry.getValue() == null ? "" : entry.getValue(), str));
                    if (i <= map.size() - 1) {
                        sb.append('&');
                    }
                }
            }
            return sb.toString().getBytes(str);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Encoding not supported: " + str, e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final p<?> c(boolean z) {
        this.q = z;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final p<?> a(boolean z) {
        this.m = z;
        return this;
    }

    public final void a(a aVar) {
        synchronized (this.i) {
            this.t = aVar;
        }
    }

    public final void a(r<?> rVar) {
        a aVar;
        synchronized (this.i) {
            aVar = this.t;
        }
        if (aVar != null) {
            aVar.a(this, rVar);
        }
    }
}
