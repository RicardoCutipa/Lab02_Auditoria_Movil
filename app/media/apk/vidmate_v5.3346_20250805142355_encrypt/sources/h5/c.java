package h5;

import g5.c0;
import g5.p;
import g5.q;
import g5.u;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.lang.reflect.Method;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import k3.e;
import q5.f;
import q5.g;
import q5.w;
/* compiled from: Util.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final byte[] f1847a;

    /* renamed from: b  reason: collision with root package name */
    public static final String[] f1848b = new String[0];

    /* renamed from: c  reason: collision with root package name */
    public static final c0 f1849c;

    /* renamed from: d  reason: collision with root package name */
    public static final g f1850d;
    public static final g e;

    /* renamed from: f  reason: collision with root package name */
    public static final g f1851f;

    /* renamed from: g  reason: collision with root package name */
    public static final g f1852g;

    /* renamed from: h  reason: collision with root package name */
    public static final g f1853h;

    /* renamed from: i  reason: collision with root package name */
    public static final Charset f1854i;

    /* renamed from: j  reason: collision with root package name */
    public static final Charset f1855j;

    /* renamed from: k  reason: collision with root package name */
    public static final Charset f1856k;

    /* renamed from: l  reason: collision with root package name */
    public static final Charset f1857l;

    /* renamed from: m  reason: collision with root package name */
    public static final Charset f1858m;

    /* renamed from: n  reason: collision with root package name */
    public static final TimeZone f1859n;

    /* renamed from: o  reason: collision with root package name */
    public static final a f1860o;

    /* renamed from: p  reason: collision with root package name */
    public static final Method f1861p;

    /* renamed from: q  reason: collision with root package name */
    public static final Pattern f1862q;

    /* compiled from: Util.java */
    /* loaded from: classes.dex */
    public class a implements Comparator<String> {
        @Override // java.util.Comparator
        public final int compare(String str, String str2) {
            return str.compareTo(str2);
        }
    }

    static {
        byte[] bArr = new byte[0];
        f1847a = bArr;
        q5.d dVar = new q5.d();
        dVar.m3write(bArr, 0, 0);
        long j6 = 0;
        Method method = null;
        f1849c = new c0(j6, dVar);
        if ((j6 | j6) >= 0 && j6 <= j6 && j6 - j6 >= j6) {
            f1850d = g.g("efbbbf");
            e = g.g("feff");
            f1851f = g.g("fffe");
            f1852g = g.g("0000ffff");
            f1853h = g.g("ffff0000");
            f1854i = Charset.forName("UTF-8");
            Charset.forName("ISO-8859-1");
            f1855j = Charset.forName("UTF-16BE");
            f1856k = Charset.forName("UTF-16LE");
            f1857l = Charset.forName("UTF-32BE");
            f1858m = Charset.forName("UTF-32LE");
            f1859n = TimeZone.getTimeZone("GMT");
            f1860o = new a();
            try {
                method = Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class);
            } catch (Exception unused) {
            }
            f1861p = method;
            f1862q = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
            return;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public static AssertionError a(String str, Exception exc) {
        AssertionError assertionError = new AssertionError(str);
        try {
            assertionError.initCause(exc);
        } catch (IllegalStateException unused) {
        }
        return assertionError;
    }

    public static Charset b(f fVar, Charset charset) {
        g gVar = f1850d;
        if (fVar.D(gVar)) {
            fVar.skip(gVar.f4142a.length);
            return f1854i;
        }
        g gVar2 = e;
        if (fVar.D(gVar2)) {
            fVar.skip(gVar2.f4142a.length);
            return f1855j;
        }
        g gVar3 = f1851f;
        if (fVar.D(gVar3)) {
            fVar.skip(gVar3.f4142a.length);
            return f1856k;
        }
        g gVar4 = f1852g;
        if (fVar.D(gVar4)) {
            fVar.skip(gVar4.f4142a.length);
            return f1857l;
        }
        g gVar5 = f1853h;
        if (fVar.D(gVar5)) {
            fVar.skip(gVar5.f4142a.length);
            return f1858m;
        }
        return charset;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d1, code lost:
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String c(java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h5.c.c(java.lang.String):java.lang.String");
    }

    public static void d(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e6) {
                throw e6;
            } catch (Exception unused) {
            }
        }
    }

    public static void e(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e6) {
                if (!p(e6)) {
                    throw e6;
                }
            } catch (RuntimeException e7) {
                throw e7;
            } catch (Exception unused) {
            }
        }
    }

    public static int f(char c6) {
        if (c6 < '0' || c6 > '9') {
            char c7 = 'a';
            if (c6 < 'a' || c6 > 'f') {
                c7 = 'A';
                if (c6 < 'A' || c6 > 'F') {
                    return -1;
                }
            }
            return (c6 - c7) + 10;
        }
        return c6 - '0';
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x00d7, code lost:
        if (r7 == 16) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00da, code lost:
        if (r8 != (-1)) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00dc, code lost:
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00dd, code lost:
        r1 = r7 - r8;
        java.lang.System.arraycopy(r3, r8, r3, 16 - r1, r1);
        java.util.Arrays.fill(r3, r8, (16 - r7) + r8, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00ef, code lost:
        return java.net.InetAddress.getByAddress(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00f5, code lost:
        throw new java.lang.AssertionError();
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a6  */
    @javax.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.net.InetAddress g(java.lang.String r16, int r17, int r18) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h5.c.g(java.lang.String, int, int):java.net.InetAddress");
    }

    public static int h(String str, int i6, int i7, char c6) {
        while (i6 < i7) {
            if (str.charAt(i6) == c6) {
                return i6;
            }
            i6++;
        }
        return i7;
    }

    public static int i(String str, int i6, int i7, String str2) {
        while (i6 < i7) {
            if (str2.indexOf(str.charAt(i6)) != -1) {
                return i6;
            }
            i6++;
        }
        return i7;
    }

    public static boolean j(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static String k(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static String l(q qVar, boolean z5) {
        String str;
        if (qVar.f1665d.contains(":")) {
            str = e.f(c.b.c("["), qVar.f1665d, "]");
        } else {
            str = qVar.f1665d;
        }
        if (z5 || qVar.e != q.c(qVar.f1662a)) {
            return str + ":" + qVar.e;
        }
        return str;
    }

    public static <T> List<T> m(List<T> list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    public static <T> List<T> n(T... tArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) tArr.clone()));
    }

    public static String[] o(Comparator<? super String> comparator, String[] strArr, String[] strArr2) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    break;
                } else if (comparator.compare(str, strArr2[i6]) == 0) {
                    arrayList.add(str);
                    break;
                } else {
                    i6++;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static boolean p(AssertionError assertionError) {
        if (assertionError.getCause() != null && assertionError.getMessage() != null && assertionError.getMessage().contains("getsockname failed")) {
            return true;
        }
        return false;
    }

    public static boolean q(Comparator<String> comparator, String[] strArr, String[] strArr2) {
        if (strArr != null && strArr2 != null && strArr.length != 0 && strArr2.length != 0) {
            for (String str : strArr) {
                for (String str2 : strArr2) {
                    if (comparator.compare(str, str2) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean r(w wVar, int i6, TimeUnit timeUnit) {
        long j6;
        long nanoTime = System.nanoTime();
        if (wVar.c().e()) {
            j6 = wVar.c().c() - nanoTime;
        } else {
            j6 = Long.MAX_VALUE;
        }
        wVar.c().d(Math.min(j6, timeUnit.toNanos(i6)) + nanoTime);
        try {
            q5.d dVar = new q5.d();
            while (wVar.p(dVar, 8192L) != -1) {
                dVar.m();
            }
            if (j6 == Long.MAX_VALUE) {
                wVar.c().a();
            } else {
                wVar.c().d(nanoTime + j6);
            }
            return true;
        } catch (InterruptedIOException unused) {
            if (j6 == Long.MAX_VALUE) {
                wVar.c().a();
            } else {
                wVar.c().d(nanoTime + j6);
            }
            return false;
        } catch (Throwable th) {
            if (j6 == Long.MAX_VALUE) {
                wVar.c().a();
            } else {
                wVar.c().d(nanoTime + j6);
            }
            throw th;
        }
    }

    public static int s(String str, int i6, int i7) {
        while (i6 < i7) {
            char charAt = str.charAt(i6);
            if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                return i6;
            }
            i6++;
        }
        return i7;
    }

    public static int t(String str, int i6, int i7) {
        for (int i8 = i7 - 1; i8 >= i6; i8--) {
            char charAt = str.charAt(i8);
            if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                return i8 + 1;
            }
        }
        return i6;
    }

    public static p u(ArrayList arrayList) {
        p.a aVar = new p.a();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m5.b bVar = (m5.b) it.next();
            u.a aVar2 = h5.a.f1845a;
            String r6 = bVar.f2523a.r();
            String r7 = bVar.f2524b.r();
            aVar2.getClass();
            aVar.a(r6, r7);
        }
        return new p(aVar);
    }

    public static String v(String str, int i6, int i7) {
        int s6 = s(str, i6, i7);
        return str.substring(s6, t(str, s6, i7));
    }
}
