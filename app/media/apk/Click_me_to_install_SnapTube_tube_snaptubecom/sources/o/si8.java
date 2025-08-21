package o;

import android.support.v4.media.session.PlaybackStateCompat;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import o.a52;
import o.b23;
import o.fi6;
import o.hk6;
import o.qj5;
import okio.ByteString;
/* loaded from: classes5.dex */
public abstract class si8 {
    public static final byte[] a;
    public static final b23 b = b23.b.h(new String[0]);
    public static final hk6 c;
    public static final fi6 d;
    public static final qj5 e;
    public static final TimeZone f;
    public static final Regex g;
    public static final boolean h;
    public static final String i;

    static {
        byte[] bArr = new byte[0];
        a = bArr;
        c = hk6.b.i(hk6.Companion, bArr, null, 1, null);
        d = fi6.a.p(fi6.Companion, bArr, null, 0, 0, 7, null);
        qj5.a aVar = qj5.c;
        ByteString.a aVar2 = ByteString.Companion;
        e = aVar.d(aVar2.b("efbbbf"), aVar2.b("feff"), aVar2.b("fffe"), aVar2.b("0000ffff"), aVar2.b("ffff0000"));
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        cr3.c(timeZone);
        f = timeZone;
        g = new Regex("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        h = false;
        String name = ee5.class.getName();
        cr3.e(name, "OkHttpClient::class.java.name");
        i = StringsKt__StringsKt.t0(StringsKt__StringsKt.s0(name, "okhttp3."), "Client");
    }

    public static /* synthetic */ int A(String str, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = str.length();
        }
        return z(str, i2, i3);
    }

    public static final int B(String str, int i2, int i3) {
        cr3.f(str, "<this>");
        int i4 = i3 - 1;
        if (i2 <= i4) {
            while (true) {
                int i5 = i4 - 1;
                char charAt = str.charAt(i4);
                if (charAt == '\t' || charAt == '\n' || charAt == '\f' || charAt == '\r' || charAt == ' ') {
                    if (i4 == i2) {
                        break;
                    }
                    i4 = i5;
                } else {
                    return i4 + 1;
                }
            }
        }
        return i2;
    }

    public static /* synthetic */ int C(String str, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = str.length();
        }
        return B(str, i2, i3);
    }

    public static final int D(String str, int i2) {
        cr3.f(str, "<this>");
        int length = str.length();
        while (i2 < length) {
            int i3 = i2 + 1;
            char charAt = str.charAt(i2);
            if (charAt != ' ' && charAt != '\t') {
                return i2;
            }
            i2 = i3;
        }
        return str.length();
    }

    public static final String[] E(String[] strArr, String[] strArr2, Comparator comparator) {
        cr3.f(strArr, "<this>");
        cr3.f(strArr2, "other");
        cr3.f(comparator, "comparator");
        ArrayList arrayList = new ArrayList();
        int length = strArr.length;
        int i2 = 0;
        while (i2 < length) {
            String str = strArr[i2];
            i2++;
            int length2 = strArr2.length;
            int i3 = 0;
            while (true) {
                if (i3 < length2) {
                    String str2 = strArr2[i3];
                    i3++;
                    if (comparator.compare(str, str2) == 0) {
                        arrayList.add(str);
                        break;
                    }
                }
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    public static final boolean F(ai2 ai2Var, File file) {
        cr3.f(ai2Var, "<this>");
        cr3.f(file, "file");
        zc7 sink = ai2Var.sink(file);
        try {
            try {
                ai2Var.delete(file);
                bu0.a(sink, null);
                return true;
            } catch (IOException unused) {
                dd8 dd8Var = dd8.a;
                bu0.a(sink, null);
                ai2Var.delete(file);
                return false;
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                bu0.a(sink, th);
                throw th2;
            }
        }
    }

    public static final boolean G(Socket socket, ud0 ud0Var) {
        cr3.f(socket, "<this>");
        cr3.f(ud0Var, "source");
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                boolean z = !ud0Var.exhausted();
                socket.setSoTimeout(soTimeout);
                return z;
            } catch (Throwable th) {
                socket.setSoTimeout(soTimeout);
                throw th;
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public static final boolean H(String str) {
        cr3.f(str, "name");
        if (wq7.x(str, "Authorization", true) || wq7.x(str, HttpHeader.KEY_COOKIE, true) || wq7.x(str, "Proxy-Authorization", true) || wq7.x(str, HttpHeader.RESPONSE_KEY_COOKIE, true)) {
            return true;
        }
        return false;
    }

    public static final int I(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('a' <= c2 && c2 < 'g') {
            return c2 - 'W';
        }
        if ('A' <= c2 && c2 < 'G') {
            return c2 - '7';
        }
        return -1;
    }

    public static final Charset J(ud0 ud0Var, Charset charset) {
        cr3.f(ud0Var, "<this>");
        cr3.f(charset, "default");
        int e2 = ud0Var.e(e);
        if (e2 != -1) {
            if (e2 != 0) {
                if (e2 != 1) {
                    if (e2 != 2) {
                        if (e2 != 3) {
                            if (e2 == 4) {
                                return gl0.a.b();
                            }
                            throw new AssertionError();
                        }
                        return gl0.a.a();
                    }
                    Charset charset2 = StandardCharsets.UTF_16LE;
                    cr3.e(charset2, "UTF_16LE");
                    return charset2;
                }
                Charset charset3 = StandardCharsets.UTF_16BE;
                cr3.e(charset3, "UTF_16BE");
                return charset3;
            }
            Charset charset4 = StandardCharsets.UTF_8;
            cr3.e(charset4, "UTF_8");
            return charset4;
        }
        return charset;
    }

    public static final int K(ud0 ud0Var) {
        cr3.f(ud0Var, "<this>");
        return d(ud0Var.readByte(), 255) | (d(ud0Var.readByte(), 255) << 16) | (d(ud0Var.readByte(), 255) << 8);
    }

    public static final int L(qd0 qd0Var, byte b2) {
        cr3.f(qd0Var, "<this>");
        int i2 = 0;
        while (!qd0Var.exhausted() && qd0Var.m(0L) == b2) {
            i2++;
            qd0Var.readByte();
        }
        return i2;
    }

    public static final boolean M(bi7 bi7Var, int i2, TimeUnit timeUnit) {
        long j;
        cr3.f(bi7Var, "<this>");
        cr3.f(timeUnit, "timeUnit");
        long nanoTime = System.nanoTime();
        if (bi7Var.timeout().e()) {
            j = bi7Var.timeout().c() - nanoTime;
        } else {
            j = Long.MAX_VALUE;
        }
        bi7Var.timeout().d(Math.min(j, timeUnit.toNanos(i2)) + nanoTime);
        try {
            qd0 qd0Var = new qd0();
            while (bi7Var.read(qd0Var, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1) {
                qd0Var.a();
            }
            if (j == Long.MAX_VALUE) {
                bi7Var.timeout().a();
            } else {
                bi7Var.timeout().d(nanoTime + j);
            }
            return true;
        } catch (InterruptedIOException unused) {
            if (j == Long.MAX_VALUE) {
                bi7Var.timeout().a();
            } else {
                bi7Var.timeout().d(nanoTime + j);
            }
            return false;
        } catch (Throwable th) {
            if (j == Long.MAX_VALUE) {
                bi7Var.timeout().a();
            } else {
                bi7Var.timeout().d(nanoTime + j);
            }
            throw th;
        }
    }

    public static final ThreadFactory N(final String str, final boolean z) {
        cr3.f(str, "name");
        return new ThreadFactory() { // from class: o.ii8
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread O;
                O = si8.O(str, z, runnable);
                return O;
            }
        };
    }

    public static final Thread O(String str, boolean z, Runnable runnable) {
        cr3.f(str, "$name");
        return new Thread(runnable, str);
    }

    public static final List P(b23 b23Var) {
        cr3.f(b23Var, "<this>");
        pp3 p = tb6.p(0, b23Var.size());
        ArrayList arrayList = new ArrayList(wu0.t(p, 10));
        Iterator it2 = p.iterator();
        while (it2.hasNext()) {
            int a2 = ((lp3) it2).a();
            arrayList.add(new y13(b23Var.b(a2), b23Var.g(a2)));
        }
        return arrayList;
    }

    public static final b23 Q(List list) {
        cr3.f(list, "<this>");
        b23.a aVar = new b23.a();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            y13 y13Var = (y13) it2.next();
            aVar.d(y13Var.a().utf8(), y13Var.b().utf8());
        }
        return aVar.f();
    }

    public static final String R(int i2) {
        String hexString = Integer.toHexString(i2);
        cr3.e(hexString, "toHexString(this)");
        return hexString;
    }

    public static final String S(long j) {
        String hexString = Long.toHexString(j);
        cr3.e(hexString, "toHexString(this)");
        return hexString;
    }

    public static final String T(m73 m73Var, boolean z) {
        String i2;
        cr3.f(m73Var, "<this>");
        if (StringsKt__StringsKt.R(m73Var.i(), ":", false, 2, null)) {
            i2 = '[' + m73Var.i() + ']';
        } else {
            i2 = m73Var.i();
        }
        if (z || m73Var.o() != m73.k.c(m73Var.w())) {
            return i2 + ':' + m73Var.o();
        }
        return i2;
    }

    public static /* synthetic */ String U(m73 m73Var, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        return T(m73Var, z);
    }

    public static final List V(List list) {
        cr3.f(list, "<this>");
        List unmodifiableList = Collections.unmodifiableList(CollectionsKt___CollectionsKt.M0(list));
        cr3.e(unmodifiableList, "unmodifiableList(toMutableList())");
        return unmodifiableList;
    }

    public static final Map W(Map map) {
        cr3.f(map, "<this>");
        if (map.isEmpty()) {
            return kotlin.collections.d.g();
        }
        Map unmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(map));
        cr3.e(unmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
        return unmodifiableMap;
    }

    public static final long X(String str, long j) {
        cr3.f(str, "<this>");
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j;
        }
    }

    public static final int Y(String str, int i2) {
        Long valueOf;
        if (str == null) {
            valueOf = null;
        } else {
            try {
                valueOf = Long.valueOf(Long.parseLong(str));
            } catch (NumberFormatException unused) {
                return i2;
            }
        }
        if (valueOf == null) {
            return i2;
        }
        long longValue = valueOf.longValue();
        if (longValue > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (longValue < 0) {
            return 0;
        }
        return (int) longValue;
    }

    public static final String Z(String str, int i2, int i3) {
        cr3.f(str, "<this>");
        int z = z(str, i2, i3);
        String substring = str.substring(z, B(str, z, i3));
        cr3.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static /* synthetic */ String a0(String str, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = str.length();
        }
        return Z(str, i2, i3);
    }

    public static final Throwable b0(Exception exc, List list) {
        cr3.f(exc, "<this>");
        cr3.f(list, "suppressed");
        if (list.size() > 1) {
            System.out.println(list);
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            f62.a(exc, (Exception) it2.next());
        }
        return exc;
    }

    public static final void c(List list, Object obj) {
        cr3.f(list, "<this>");
        if (!list.contains(obj)) {
            list.add(obj);
        }
    }

    public static final void c0(td0 td0Var, int i2) {
        cr3.f(td0Var, "<this>");
        td0Var.writeByte((i2 >>> 16) & 255);
        td0Var.writeByte((i2 >>> 8) & 255);
        td0Var.writeByte(i2 & 255);
    }

    public static final int d(byte b2, int i2) {
        return b2 & i2;
    }

    public static final int e(short s, int i2) {
        return s & i2;
    }

    public static final long f(int i2, long j) {
        return i2 & j;
    }

    public static final a52.c g(final a52 a52Var) {
        cr3.f(a52Var, "<this>");
        return new a52.c() { // from class: o.hi8
            @Override // o.a52.c
            public final a52 a(ig0 ig0Var) {
                a52 h2;
                h2 = si8.h(a52.this, ig0Var);
                return h2;
            }
        };
    }

    public static final a52 h(a52 a52Var, ig0 ig0Var) {
        cr3.f(a52Var, "$this_asFactory");
        cr3.f(ig0Var, "it");
        return a52Var;
    }

    public static final boolean i(String str) {
        cr3.f(str, "<this>");
        return g.matches(str);
    }

    public static final boolean j(m73 m73Var, m73 m73Var2) {
        cr3.f(m73Var, "<this>");
        cr3.f(m73Var2, "other");
        if (cr3.a(m73Var.i(), m73Var2.i()) && m73Var.o() == m73Var2.o() && cr3.a(m73Var.w(), m73Var2.w())) {
            return true;
        }
        return false;
    }

    public static final int k(String str, long j, TimeUnit timeUnit) {
        cr3.f(str, "name");
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i2 >= 0) {
            if (timeUnit != null) {
                long millis = timeUnit.toMillis(j);
                if (millis <= 2147483647L) {
                    if (millis == 0 && i2 > 0) {
                        throw new IllegalArgumentException(cr3.o(str, " too small.").toString());
                    }
                    return (int) millis;
                }
                throw new IllegalArgumentException(cr3.o(str, " too large.").toString());
            }
            throw new IllegalStateException("unit == null".toString());
        }
        throw new IllegalStateException(cr3.o(str, " < 0").toString());
    }

    public static final void l(long j, long j2, long j3) {
        if ((j2 | j3) >= 0 && j2 <= j && j - j2 >= j3) {
            return;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public static final void m(Closeable closeable) {
        cr3.f(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public static final void n(Socket socket) {
        cr3.f(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e2) {
            throw e2;
        } catch (RuntimeException e3) {
            if (cr3.a(e3.getMessage(), "bio == null")) {
                return;
            }
            throw e3;
        } catch (Exception unused) {
        }
    }

    public static final String[] o(String[] strArr, String str) {
        cr3.f(strArr, "<this>");
        cr3.f(str, "value");
        Object[] copyOf = Arrays.copyOf(strArr, strArr.length + 1);
        cr3.e(copyOf, "copyOf(this, newSize)");
        String[] strArr2 = (String[]) copyOf;
        strArr2[ArraysKt___ArraysKt.A(strArr2)] = str;
        return strArr2;
    }

    public static final int p(String str, char c2, int i2, int i3) {
        cr3.f(str, "<this>");
        while (i2 < i3) {
            int i4 = i2 + 1;
            if (str.charAt(i2) == c2) {
                return i2;
            }
            i2 = i4;
        }
        return i3;
    }

    public static final int q(String str, String str2, int i2, int i3) {
        cr3.f(str, "<this>");
        cr3.f(str2, "delimiters");
        while (i2 < i3) {
            int i4 = i2 + 1;
            if (StringsKt__StringsKt.Q(str2, str.charAt(i2), false, 2, null)) {
                return i2;
            }
            i2 = i4;
        }
        return i3;
    }

    public static /* synthetic */ int r(String str, char c2, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = str.length();
        }
        return p(str, c2, i2, i3);
    }

    public static final boolean s(bi7 bi7Var, int i2, TimeUnit timeUnit) {
        cr3.f(bi7Var, "<this>");
        cr3.f(timeUnit, "timeUnit");
        try {
            return M(bi7Var, i2, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static final String t(String str, Object... objArr) {
        cr3.f(str, SnaptubeAdModel.KEY_FORMAT);
        cr3.f(objArr, "args");
        zp7 zp7Var = zp7.a;
        Locale locale = Locale.US;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        String format = String.format(locale, str, Arrays.copyOf(copyOf, copyOf.length));
        cr3.e(format, "format(locale, format, *args)");
        return format;
    }

    public static final boolean u(String[] strArr, String[] strArr2, Comparator comparator) {
        cr3.f(strArr, "<this>");
        cr3.f(comparator, "comparator");
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            int length = strArr.length;
            int i2 = 0;
            while (i2 < length) {
                String str = strArr[i2];
                i2++;
                Iterator a2 = jt.a(strArr2);
                while (a2.hasNext()) {
                    if (comparator.compare(str, (String) a2.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final long v(gk6 gk6Var) {
        cr3.f(gk6Var, "<this>");
        String a2 = gk6Var.t().a("Content-Length");
        if (a2 == null) {
            return -1L;
        }
        return X(a2, -1L);
    }

    public static final List w(Object... objArr) {
        cr3.f(objArr, "elements");
        Object[] objArr2 = (Object[]) objArr.clone();
        List unmodifiableList = Collections.unmodifiableList(vu0.m(Arrays.copyOf(objArr2, objArr2.length)));
        cr3.e(unmodifiableList, "unmodifiableList(listOf(*elements.clone()))");
        return unmodifiableList;
    }

    public static final int x(String[] strArr, String str, Comparator comparator) {
        cr3.f(strArr, "<this>");
        cr3.f(str, "value");
        cr3.f(comparator, "comparator");
        int length = strArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (comparator.compare(strArr[i2], str) == 0) {
                return i2;
            }
        }
        return -1;
    }

    public static final int y(String str) {
        cr3.f(str, "<this>");
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            char charAt = str.charAt(i2);
            if (cr3.h(charAt, 31) > 0 && cr3.h(charAt, 127) < 0) {
                i2 = i3;
            } else {
                return i2;
            }
        }
        return -1;
    }

    public static final int z(String str, int i2, int i3) {
        cr3.f(str, "<this>");
        while (i2 < i3) {
            int i4 = i2 + 1;
            char charAt = str.charAt(i2);
            if (charAt == '\t' || charAt == '\n' || charAt == '\f' || charAt == '\r' || charAt == ' ') {
                i2 = i4;
            } else {
                return i2;
            }
        }
        return i3;
    }
}
