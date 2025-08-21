package androidx.profileinstaller;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Map;
import java.util.TreeMap;
import o.j56;
import o.l32;
import o.tl1;
/* loaded from: classes.dex */
public abstract class c {
    public static final byte[] a = {112, 114, 111, 0};
    public static final byte[] b = {112, 114, 109, 0};

    public static void A(InputStream inputStream) {
        l32.h(inputStream);
        int j = l32.j(inputStream);
        if (j == 6 || j == 7) {
            return;
        }
        while (j > 0) {
            l32.j(inputStream);
            for (int j2 = l32.j(inputStream); j2 > 0; j2--) {
                l32.h(inputStream);
            }
            j--;
        }
    }

    public static boolean B(OutputStream outputStream, byte[] bArr, tl1[] tl1VarArr) {
        if (Arrays.equals(bArr, j56.a)) {
            N(outputStream, tl1VarArr);
            return true;
        } else if (Arrays.equals(bArr, j56.b)) {
            M(outputStream, tl1VarArr);
            return true;
        } else if (Arrays.equals(bArr, j56.d)) {
            K(outputStream, tl1VarArr);
            return true;
        } else if (Arrays.equals(bArr, j56.c)) {
            L(outputStream, tl1VarArr);
            return true;
        } else if (Arrays.equals(bArr, j56.e)) {
            J(outputStream, tl1VarArr);
            return true;
        } else {
            return false;
        }
    }

    public static void C(OutputStream outputStream, tl1 tl1Var) {
        int[] iArr = tl1Var.h;
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = iArr[i];
            l32.p(outputStream, i3 - i2);
            i++;
            i2 = i3;
        }
    }

    public static d D(tl1[] tl1VarArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            l32.p(byteArrayOutputStream, tl1VarArr.length);
            int i = 2;
            for (tl1 tl1Var : tl1VarArr) {
                l32.q(byteArrayOutputStream, tl1Var.c);
                l32.q(byteArrayOutputStream, tl1Var.d);
                l32.q(byteArrayOutputStream, tl1Var.g);
                String j = j(tl1Var.a, tl1Var.b, j56.a);
                int k = l32.k(j);
                l32.p(byteArrayOutputStream, k);
                i = i + 14 + k;
                l32.n(byteArrayOutputStream, j);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (i == byteArray.length) {
                d dVar = new d(FileSectionType.DEX_FILES, i, byteArray, false);
                byteArrayOutputStream.close();
                return dVar;
            }
            throw l32.c("Expected size " + i + ", does not match actual size " + byteArray.length);
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void E(OutputStream outputStream, byte[] bArr) {
        outputStream.write(a);
        outputStream.write(bArr);
    }

    public static void F(OutputStream outputStream, tl1 tl1Var) {
        I(outputStream, tl1Var);
        C(outputStream, tl1Var);
        H(outputStream, tl1Var);
    }

    public static void G(OutputStream outputStream, tl1 tl1Var, String str) {
        l32.p(outputStream, l32.k(str));
        l32.p(outputStream, tl1Var.e);
        l32.q(outputStream, tl1Var.f);
        l32.q(outputStream, tl1Var.c);
        l32.q(outputStream, tl1Var.g);
        l32.n(outputStream, str);
    }

    public static void H(OutputStream outputStream, tl1 tl1Var) {
        byte[] bArr = new byte[k(tl1Var.g)];
        for (Map.Entry entry : tl1Var.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                z(bArr, 2, intValue, tl1Var);
            }
            if ((intValue2 & 4) != 0) {
                z(bArr, 4, intValue, tl1Var);
            }
        }
        outputStream.write(bArr);
    }

    public static void I(OutputStream outputStream, tl1 tl1Var) {
        int i = 0;
        for (Map.Entry entry : tl1Var.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                l32.p(outputStream, intValue - i);
                l32.p(outputStream, 0);
                i = intValue;
            }
        }
    }

    public static void J(OutputStream outputStream, tl1[] tl1VarArr) {
        l32.p(outputStream, tl1VarArr.length);
        for (tl1 tl1Var : tl1VarArr) {
            String j = j(tl1Var.a, tl1Var.b, j56.e);
            l32.p(outputStream, l32.k(j));
            l32.p(outputStream, tl1Var.i.size());
            l32.p(outputStream, tl1Var.h.length);
            l32.q(outputStream, tl1Var.c);
            l32.n(outputStream, j);
            for (Integer num : tl1Var.i.keySet()) {
                l32.p(outputStream, num.intValue());
            }
            for (int i : tl1Var.h) {
                l32.p(outputStream, i);
            }
        }
    }

    public static void K(OutputStream outputStream, tl1[] tl1VarArr) {
        l32.r(outputStream, tl1VarArr.length);
        for (tl1 tl1Var : tl1VarArr) {
            String j = j(tl1Var.a, tl1Var.b, j56.d);
            l32.p(outputStream, l32.k(j));
            l32.p(outputStream, tl1Var.h.length);
            l32.q(outputStream, tl1Var.i.size() * 4);
            l32.q(outputStream, tl1Var.c);
            l32.n(outputStream, j);
            for (Integer num : tl1Var.i.keySet()) {
                l32.p(outputStream, num.intValue());
                l32.p(outputStream, 0);
            }
            for (int i : tl1Var.h) {
                l32.p(outputStream, i);
            }
        }
    }

    public static void L(OutputStream outputStream, tl1[] tl1VarArr) {
        byte[] b2 = b(tl1VarArr, j56.c);
        l32.r(outputStream, tl1VarArr.length);
        l32.m(outputStream, b2);
    }

    public static void M(OutputStream outputStream, tl1[] tl1VarArr) {
        byte[] b2 = b(tl1VarArr, j56.b);
        l32.r(outputStream, tl1VarArr.length);
        l32.m(outputStream, b2);
    }

    public static void N(OutputStream outputStream, tl1[] tl1VarArr) {
        O(outputStream, tl1VarArr);
    }

    public static void O(OutputStream outputStream, tl1[] tl1VarArr) {
        int length;
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        arrayList.add(D(tl1VarArr));
        arrayList.add(c(tl1VarArr));
        arrayList.add(d(tl1VarArr));
        long length2 = j56.a.length + a.length + 4 + (arrayList.size() * 16);
        l32.q(outputStream, arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            d dVar = (d) arrayList.get(i);
            l32.q(outputStream, dVar.a.getValue());
            l32.q(outputStream, length2);
            if (dVar.d) {
                byte[] bArr = dVar.c;
                byte[] b2 = l32.b(bArr);
                arrayList2.add(b2);
                l32.q(outputStream, b2.length);
                l32.q(outputStream, bArr.length);
                length = b2.length;
            } else {
                arrayList2.add(dVar.c);
                l32.q(outputStream, dVar.c.length);
                l32.q(outputStream, 0L);
                length = dVar.c.length;
            }
            length2 += length;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            outputStream.write((byte[]) arrayList2.get(i2));
        }
    }

    public static int a(tl1 tl1Var) {
        int i = 0;
        for (Map.Entry entry : tl1Var.i.entrySet()) {
            i |= ((Integer) entry.getValue()).intValue();
        }
        return i;
    }

    public static byte[] b(tl1[] tl1VarArr, byte[] bArr) {
        int i = 0;
        int i2 = 0;
        for (tl1 tl1Var : tl1VarArr) {
            i2 += l32.k(j(tl1Var.a, tl1Var.b, bArr)) + 16 + (tl1Var.e * 2) + tl1Var.f + k(tl1Var.g);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i2);
        if (Arrays.equals(bArr, j56.c)) {
            int length = tl1VarArr.length;
            while (i < length) {
                tl1 tl1Var2 = tl1VarArr[i];
                G(byteArrayOutputStream, tl1Var2, j(tl1Var2.a, tl1Var2.b, bArr));
                F(byteArrayOutputStream, tl1Var2);
                i++;
            }
        } else {
            for (tl1 tl1Var3 : tl1VarArr) {
                G(byteArrayOutputStream, tl1Var3, j(tl1Var3.a, tl1Var3.b, bArr));
            }
            int length2 = tl1VarArr.length;
            while (i < length2) {
                F(byteArrayOutputStream, tl1VarArr[i]);
                i++;
            }
        }
        if (byteArrayOutputStream.size() == i2) {
            return byteArrayOutputStream.toByteArray();
        }
        throw l32.c("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i2);
    }

    public static d c(tl1[] tl1VarArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        for (int i2 = 0; i2 < tl1VarArr.length; i2++) {
            try {
                tl1 tl1Var = tl1VarArr[i2];
                l32.p(byteArrayOutputStream, i2);
                l32.p(byteArrayOutputStream, tl1Var.e);
                i = i + 4 + (tl1Var.e * 2);
                C(byteArrayOutputStream, tl1Var);
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i == byteArray.length) {
            d dVar = new d(FileSectionType.CLASSES, i, byteArray, true);
            byteArrayOutputStream.close();
            return dVar;
        }
        throw l32.c("Expected size " + i + ", does not match actual size " + byteArray.length);
    }

    public static d d(tl1[] tl1VarArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        for (int i2 = 0; i2 < tl1VarArr.length; i2++) {
            try {
                tl1 tl1Var = tl1VarArr[i2];
                int a2 = a(tl1Var);
                byte[] e = e(tl1Var);
                byte[] f = f(tl1Var);
                l32.p(byteArrayOutputStream, i2);
                int length = e.length + 2 + f.length;
                l32.q(byteArrayOutputStream, length);
                l32.p(byteArrayOutputStream, a2);
                byteArrayOutputStream.write(e);
                byteArrayOutputStream.write(f);
                i = i + 6 + length;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i == byteArray.length) {
            d dVar = new d(FileSectionType.METHODS, i, byteArray, true);
            byteArrayOutputStream.close();
            return dVar;
        }
        throw l32.c("Expected size " + i + ", does not match actual size " + byteArray.length);
    }

    public static byte[] e(tl1 tl1Var) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            H(byteArrayOutputStream, tl1Var);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static byte[] f(tl1 tl1Var) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            I(byteArrayOutputStream, tl1Var);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static String g(String str, String str2) {
        if ("!".equals(str2)) {
            return str.replace(":", "!");
        }
        if (":".equals(str2)) {
            return str.replace("!", ":");
        }
        return str;
    }

    public static String h(String str) {
        int indexOf = str.indexOf("!");
        if (indexOf < 0) {
            indexOf = str.indexOf(":");
        }
        if (indexOf > 0) {
            return str.substring(indexOf + 1);
        }
        return str;
    }

    public static tl1 i(tl1[] tl1VarArr, String str) {
        if (tl1VarArr.length <= 0) {
            return null;
        }
        String h = h(str);
        for (int i = 0; i < tl1VarArr.length; i++) {
            if (tl1VarArr[i].b.equals(h)) {
                return tl1VarArr[i];
            }
        }
        return null;
    }

    public static String j(String str, String str2, byte[] bArr) {
        String a2 = j56.a(bArr);
        if (str.length() <= 0) {
            return g(str2, a2);
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (!str2.contains("!") && !str2.contains(":")) {
            if (str2.endsWith(".apk")) {
                return str2;
            }
            return str + j56.a(bArr) + str2;
        }
        return g(str2, a2);
    }

    public static int k(int i) {
        return y(i * 2) / 8;
    }

    public static int l(int i, int i2, int i3) {
        if (i != 1) {
            if (i != 2) {
                if (i == 4) {
                    return i2 + i3;
                }
                throw l32.c("Unexpected flag: " + i);
            }
            return i2;
        }
        throw l32.c("HOT methods are not stored in the bitmap");
    }

    public static int[] m(InputStream inputStream, int i) {
        int[] iArr = new int[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += l32.h(inputStream);
            iArr[i3] = i2;
        }
        return iArr;
    }

    public static int n(BitSet bitSet, int i, int i2) {
        int i3 = 2;
        if (!bitSet.get(l(2, i, i2))) {
            i3 = 0;
        }
        if (bitSet.get(l(4, i, i2))) {
            return i3 | 4;
        }
        return i3;
    }

    public static byte[] o(InputStream inputStream, byte[] bArr) {
        if (Arrays.equals(bArr, l32.d(inputStream, bArr.length))) {
            return l32.d(inputStream, j56.b.length);
        }
        throw l32.c("Invalid magic");
    }

    public static void p(InputStream inputStream, tl1 tl1Var) {
        int available = inputStream.available() - tl1Var.f;
        int i = 0;
        while (inputStream.available() > available) {
            i += l32.h(inputStream);
            tl1Var.i.put(Integer.valueOf(i), 1);
            for (int h = l32.h(inputStream); h > 0; h--) {
                A(inputStream);
            }
        }
        if (inputStream.available() == available) {
            return;
        }
        throw l32.c("Read too much data during profile line parse");
    }

    public static tl1[] q(InputStream inputStream, byte[] bArr, byte[] bArr2, tl1[] tl1VarArr) {
        if (Arrays.equals(bArr, j56.f)) {
            if (!Arrays.equals(j56.a, bArr2)) {
                return r(inputStream, bArr, tl1VarArr);
            }
            throw l32.c("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        } else if (Arrays.equals(bArr, j56.g)) {
            return t(inputStream, bArr2, tl1VarArr);
        } else {
            throw l32.c("Unsupported meta version");
        }
    }

    public static tl1[] r(InputStream inputStream, byte[] bArr, tl1[] tl1VarArr) {
        if (Arrays.equals(bArr, j56.f)) {
            int j = l32.j(inputStream);
            byte[] e = l32.e(inputStream, (int) l32.i(inputStream), (int) l32.i(inputStream));
            if (inputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(e);
                try {
                    tl1[] s = s(byteArrayInputStream, j, tl1VarArr);
                    byteArrayInputStream.close();
                    return s;
                } catch (Throwable th) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            throw l32.c("Content found after the end of file");
        }
        throw l32.c("Unsupported meta version");
    }

    public static tl1[] s(InputStream inputStream, int i, tl1[] tl1VarArr) {
        if (inputStream.available() == 0) {
            return new tl1[0];
        }
        if (i == tl1VarArr.length) {
            String[] strArr = new String[i];
            int[] iArr = new int[i];
            for (int i2 = 0; i2 < i; i2++) {
                int h = l32.h(inputStream);
                iArr[i2] = l32.h(inputStream);
                strArr[i2] = l32.f(inputStream, h);
            }
            for (int i3 = 0; i3 < i; i3++) {
                tl1 tl1Var = tl1VarArr[i3];
                if (tl1Var.b.equals(strArr[i3])) {
                    int i4 = iArr[i3];
                    tl1Var.e = i4;
                    tl1Var.h = m(inputStream, i4);
                } else {
                    throw l32.c("Order of dexfiles in metadata did not match baseline");
                }
            }
            return tl1VarArr;
        }
        throw l32.c("Mismatched number of dex files found in metadata");
    }

    public static tl1[] t(InputStream inputStream, byte[] bArr, tl1[] tl1VarArr) {
        int h = l32.h(inputStream);
        byte[] e = l32.e(inputStream, (int) l32.i(inputStream), (int) l32.i(inputStream));
        if (inputStream.read() <= 0) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(e);
            try {
                tl1[] u = u(byteArrayInputStream, bArr, h, tl1VarArr);
                byteArrayInputStream.close();
                return u;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        throw l32.c("Content found after the end of file");
    }

    public static tl1[] u(InputStream inputStream, byte[] bArr, int i, tl1[] tl1VarArr) {
        if (inputStream.available() == 0) {
            return new tl1[0];
        }
        if (i == tl1VarArr.length) {
            for (int i2 = 0; i2 < i; i2++) {
                l32.h(inputStream);
                String f = l32.f(inputStream, l32.h(inputStream));
                long i3 = l32.i(inputStream);
                int h = l32.h(inputStream);
                tl1 i4 = i(tl1VarArr, f);
                if (i4 != null) {
                    i4.d = i3;
                    int[] m = m(inputStream, h);
                    if (Arrays.equals(bArr, j56.e)) {
                        i4.e = h;
                        i4.h = m;
                    }
                } else {
                    throw l32.c("Missing profile key: " + f);
                }
            }
            return tl1VarArr;
        }
        throw l32.c("Mismatched number of dex files found in metadata");
    }

    public static void v(InputStream inputStream, tl1 tl1Var) {
        BitSet valueOf = BitSet.valueOf(l32.d(inputStream, l32.a(tl1Var.g * 2)));
        int i = 0;
        while (true) {
            int i2 = tl1Var.g;
            if (i < i2) {
                int n = n(valueOf, i, i2);
                if (n != 0) {
                    Integer num = (Integer) tl1Var.i.get(Integer.valueOf(i));
                    if (num == null) {
                        num = 0;
                    }
                    tl1Var.i.put(Integer.valueOf(i), Integer.valueOf(n | num.intValue()));
                }
                i++;
            } else {
                return;
            }
        }
    }

    public static tl1[] w(InputStream inputStream, byte[] bArr, String str) {
        if (Arrays.equals(bArr, j56.b)) {
            int j = l32.j(inputStream);
            byte[] e = l32.e(inputStream, (int) l32.i(inputStream), (int) l32.i(inputStream));
            if (inputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(e);
                try {
                    tl1[] x = x(byteArrayInputStream, str, j);
                    byteArrayInputStream.close();
                    return x;
                } catch (Throwable th) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            throw l32.c("Content found after the end of file");
        }
        throw l32.c("Unsupported version");
    }

    public static tl1[] x(InputStream inputStream, String str, int i) {
        if (inputStream.available() == 0) {
            return new tl1[0];
        }
        tl1[] tl1VarArr = new tl1[i];
        for (int i2 = 0; i2 < i; i2++) {
            int h = l32.h(inputStream);
            int h2 = l32.h(inputStream);
            long i3 = l32.i(inputStream);
            tl1VarArr[i2] = new tl1(str, l32.f(inputStream, h), l32.i(inputStream), 0L, h2, (int) i3, (int) l32.i(inputStream), new int[h2], new TreeMap());
        }
        for (int i4 = 0; i4 < i; i4++) {
            tl1 tl1Var = tl1VarArr[i4];
            p(inputStream, tl1Var);
            tl1Var.h = m(inputStream, tl1Var.e);
            v(inputStream, tl1Var);
        }
        return tl1VarArr;
    }

    public static int y(int i) {
        return (i + 7) & (-8);
    }

    public static void z(byte[] bArr, int i, int i2, tl1 tl1Var) {
        int l = l(i, i2, tl1Var.g);
        int i3 = l / 8;
        bArr[i3] = (byte) ((1 << (l % 8)) | bArr[i3]);
    }
}
