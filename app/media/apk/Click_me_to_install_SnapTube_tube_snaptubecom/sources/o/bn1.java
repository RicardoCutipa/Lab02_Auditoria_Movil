package o;

import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
/* loaded from: classes2.dex */
public final class bn1 implements Closeable {

    /* renamed from: o  reason: collision with root package name */
    public static final Pattern f533o = Pattern.compile("[a-z0-9_-]{1,64}");
    public static final OutputStream p = new b();
    public final File a;
    public final File b;
    public final File c;
    public final File d;
    public final int e;
    public long f;
    public final int g;
    public Writer i;
    public int k;
    public long h = 0;
    public final LinkedHashMap j = new LinkedHashMap(0, 0.75f, true);
    public long l = 0;
    public final ThreadPoolExecutor m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());
    public final Callable n = new a();

    /* loaded from: classes2.dex */
    public class a implements Callable {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            synchronized (bn1.this) {
                try {
                    if (bn1.this.i != null) {
                        bn1.this.n0();
                        if (bn1.this.y()) {
                            bn1.this.e0();
                            bn1.this.k = 0;
                        }
                        return null;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public final class c {
        public final d a;
        public final boolean[] b;
        public boolean c;
        public boolean d;

        /* loaded from: classes2.dex */
        public class a extends FilterOutputStream {
            public /* synthetic */ a(c cVar, OutputStream outputStream, a aVar) {
                this(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    c.this.c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    c.this.c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i) {
                try {
                    ((FilterOutputStream) this).out.write(i);
                } catch (IOException unused) {
                    c.this.c = true;
                }
            }

            public a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i, i2);
                } catch (IOException unused) {
                    c.this.c = true;
                }
            }
        }

        public /* synthetic */ c(bn1 bn1Var, d dVar, a aVar) {
            this(dVar);
        }

        public void a() {
            bn1.this.r(this, false);
        }

        public void e() {
            if (this.c) {
                bn1.this.r(this, false);
                bn1.this.g0(this.a.a);
            } else {
                bn1.this.r(this, true);
            }
            this.d = true;
        }

        public OutputStream f(int i) {
            FileOutputStream fileOutputStream;
            a aVar;
            synchronized (bn1.this) {
                try {
                    if (this.a.d == this) {
                        if (!this.a.c) {
                            this.b[i] = true;
                        }
                        File k = this.a.k(i);
                        try {
                            fileOutputStream = new FileOutputStream(k);
                        } catch (FileNotFoundException unused) {
                            bn1.this.a.mkdirs();
                            try {
                                fileOutputStream = new FileOutputStream(k);
                            } catch (FileNotFoundException unused2) {
                                return bn1.p;
                            }
                        }
                        aVar = new a(this, fileOutputStream, null);
                    } else {
                        throw new IllegalStateException();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return aVar;
        }

        public c(d dVar) {
            this.a = dVar;
            this.b = dVar.c ? null : new boolean[bn1.this.g];
        }
    }

    /* loaded from: classes2.dex */
    public final class d {
        public final String a;
        public final long[] b;
        public boolean c;
        public c d;
        public long e;

        public /* synthetic */ d(bn1 bn1Var, String str, a aVar) {
            this(str);
        }

        public File j(int i) {
            File file = bn1.this.a;
            return new File(file, this.a + "." + i);
        }

        public File k(int i) {
            File file = bn1.this.a;
            return new File(file, this.a + "." + i + ".tmp");
        }

        public String l() {
            long[] jArr;
            StringBuilder sb = new StringBuilder();
            for (long j : this.b) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        public final IOException m(String[] strArr) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public final void n(String[] strArr) {
            if (strArr.length == bn1.this.g) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        this.b[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        throw m(strArr);
                    }
                }
                return;
            }
            throw m(strArr);
        }

        public d(String str) {
            this.a = str;
            this.b = new long[bn1.this.g];
        }
    }

    /* loaded from: classes2.dex */
    public final class e implements Closeable {
        public final String a;
        public final long b;
        public final InputStream[] c;
        public final long[] d;

        public /* synthetic */ e(bn1 bn1Var, String str, long j, InputStream[] inputStreamArr, long[] jArr, a aVar) {
            this(str, j, inputStreamArr, jArr);
        }

        public InputStream a(int i) {
            return this.c[i];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InputStream inputStream : this.c) {
                pi8.a(inputStream);
            }
        }

        public e(String str, long j, InputStream[] inputStreamArr, long[] jArr) {
            this.a = str;
            this.b = j;
            this.c = inputStreamArr;
            this.d = jArr;
        }
    }

    public bn1(File file, int i, int i2, long j) {
        this.a = file;
        this.e = i;
        this.b = new File(file, "journal");
        this.c = new File(file, "journal.tmp");
        this.d = new File(file, "journal.bkp");
        this.g = i2;
        this.f = j;
    }

    public static bn1 U(File file, int i, int i2, long j) {
        if (j > 0) {
            if (i2 > 0) {
                File file2 = new File(file, "journal.bkp");
                if (file2.exists()) {
                    File file3 = new File(file, "journal");
                    if (file3.exists()) {
                        file2.delete();
                    } else {
                        l0(file2, file3, false);
                    }
                }
                bn1 bn1Var = new bn1(file, i, i2, j);
                if (bn1Var.b.exists()) {
                    try {
                        bn1Var.Z();
                        bn1Var.Y();
                        bn1Var.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(bn1Var.b, true), pi8.a));
                        return bn1Var;
                    } catch (IOException e2) {
                        PrintStream printStream = System.out;
                        printStream.println("DiskLruCache " + file + " is corrupt: " + e2.getMessage() + ", removing");
                        bn1Var.t();
                    }
                }
                file.mkdirs();
                bn1 bn1Var2 = new bn1(file, i, i2, j);
                bn1Var2.e0();
                return bn1Var2;
            }
            throw new IllegalArgumentException("valueCount <= 0");
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public static void l0(File file, File file2, boolean z) {
        if (z) {
            u(file2);
        }
        if (file.renameTo(file2)) {
            return;
        }
        throw new IOException();
    }

    public static void u(File file) {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public final void Y() {
        u(this.c);
        Iterator it2 = this.j.values().iterator();
        while (it2.hasNext()) {
            d dVar = (d) it2.next();
            int i = 0;
            if (dVar.d != null) {
                dVar.d = null;
                while (i < this.g) {
                    u(dVar.j(i));
                    u(dVar.k(i));
                    i++;
                }
                it2.remove();
            } else {
                while (i < this.g) {
                    this.h += dVar.b[i];
                    i++;
                }
            }
        }
    }

    public final void Z() {
        xp7 xp7Var = new xp7(new FileInputStream(this.b), pi8.a);
        try {
            String c2 = xp7Var.c();
            String c3 = xp7Var.c();
            String c4 = xp7Var.c();
            String c5 = xp7Var.c();
            String c6 = xp7Var.c();
            if ("libcore.io.DiskLruCache".equals(c2) && "1".equals(c3) && Integer.toString(this.e).equals(c4) && Integer.toString(this.g).equals(c5) && "".equals(c6)) {
                int i = 0;
                while (true) {
                    try {
                        d0(xp7Var.c());
                        i++;
                    } catch (EOFException unused) {
                        this.k = i - this.j.size();
                        pi8.a(xp7Var);
                        return;
                    }
                }
            } else {
                throw new IOException("unexpected journal header: [" + c2 + ", " + c3 + ", " + c5 + ", " + c6 + "]");
            }
        } catch (Throwable th) {
            pi8.a(xp7Var);
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.i == null) {
                return;
            }
            Iterator it2 = new ArrayList(this.j.values()).iterator();
            while (it2.hasNext()) {
                d dVar = (d) it2.next();
                if (dVar.d != null) {
                    dVar.d.a();
                }
            }
            n0();
            this.i.close();
            this.i = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void d0(String str) {
        String substring;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i = indexOf + 1;
            int indexOf2 = str.indexOf(32, i);
            if (indexOf2 == -1) {
                substring = str.substring(i);
                if (indexOf == 6 && str.startsWith("REMOVE")) {
                    this.j.remove(substring);
                    return;
                }
            } else {
                substring = str.substring(i, indexOf2);
            }
            d dVar = (d) this.j.get(substring);
            if (dVar == null) {
                dVar = new d(this, substring, null);
                this.j.put(substring, dVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(" ");
                dVar.c = true;
                dVar.d = null;
                dVar.n(split);
                return;
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                dVar.d = new c(this, dVar, null);
                return;
            } else if (indexOf2 == -1 && indexOf == 4 && str.startsWith("READ")) {
                return;
            } else {
                throw new IOException("unexpected journal line: " + str);
            }
        }
        throw new IOException("unexpected journal line: " + str);
    }

    public final synchronized void e0() {
        try {
            Writer writer = this.i;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.c), pi8.a));
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.e));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.g));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (d dVar : this.j.values()) {
                if (dVar.d != null) {
                    bufferedWriter.write("DIRTY " + dVar.a + '\n');
                } else {
                    bufferedWriter.write("CLEAN " + dVar.a + dVar.l() + '\n');
                }
            }
            bufferedWriter.close();
            if (this.b.exists()) {
                l0(this.b, this.d, true);
            }
            l0(this.c, this.b, false);
            this.d.delete();
            this.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), pi8.a));
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean g0(String str) {
        try {
            o();
            o0(str);
            d dVar = (d) this.j.get(str);
            if (dVar != null && dVar.d == null) {
                for (int i = 0; i < this.g; i++) {
                    File j = dVar.j(i);
                    if (j.exists() && !j.delete()) {
                        throw new IOException("failed to delete " + j);
                    }
                    this.h -= dVar.b[i];
                    dVar.b[i] = 0;
                }
                this.k++;
                this.i.append((CharSequence) ("REMOVE " + str + '\n'));
                this.j.remove(str);
                if (y()) {
                    this.m.submit(this.n);
                }
                return true;
            }
            return false;
        } finally {
        }
    }

    public final void n0() {
        while (this.h > this.f) {
            g0((String) ((Map.Entry) this.j.entrySet().iterator().next()).getKey());
        }
    }

    public final void o() {
        if (this.i != null) {
            return;
        }
        throw new IllegalStateException("cache is closed");
    }

    public final void o0(String str) {
        if (f533o.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + str + "\"");
    }

    public final synchronized void r(c cVar, boolean z) {
        d dVar = cVar.a;
        if (dVar.d == cVar) {
            if (z && !dVar.c) {
                for (int i = 0; i < this.g; i++) {
                    if (cVar.b[i]) {
                        if (!dVar.k(i).exists()) {
                            cVar.a();
                            return;
                        }
                    } else {
                        cVar.a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    }
                }
            }
            for (int i2 = 0; i2 < this.g; i2++) {
                File k = dVar.k(i2);
                if (z) {
                    if (k.exists()) {
                        File j = dVar.j(i2);
                        k.renameTo(j);
                        long j2 = dVar.b[i2];
                        long length = j.length();
                        dVar.b[i2] = length;
                        this.h = (this.h - j2) + length;
                    }
                } else {
                    u(k);
                }
            }
            this.k++;
            dVar.d = null;
            if (dVar.c | z) {
                dVar.c = true;
                this.i.write("CLEAN " + dVar.a + dVar.l() + '\n');
                if (z) {
                    long j3 = this.l;
                    this.l = 1 + j3;
                    dVar.e = j3;
                }
            } else {
                this.j.remove(dVar.a);
                this.i.write("REMOVE " + dVar.a + '\n');
            }
            this.i.flush();
            if (this.h > this.f || y()) {
                this.m.submit(this.n);
            }
            return;
        }
        throw new IllegalStateException();
    }

    public void t() {
        close();
        pi8.b(this.a);
    }

    public c v(String str) {
        return w(str, -1L);
    }

    public final synchronized c w(String str, long j) {
        o();
        o0(str);
        d dVar = (d) this.j.get(str);
        if (j != -1 && (dVar == null || dVar.e != j)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, null);
            this.j.put(str, dVar);
        } else if (dVar.d != null) {
            return null;
        }
        c cVar = new c(this, dVar, null);
        dVar.d = cVar;
        Writer writer = this.i;
        writer.write("DIRTY " + str + '\n');
        this.i.flush();
        return cVar;
    }

    public synchronized e x(String str) {
        InputStream inputStream;
        o();
        o0(str);
        d dVar = (d) this.j.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.c) {
            return null;
        }
        InputStream[] inputStreamArr = new InputStream[this.g];
        for (int i = 0; i < this.g; i++) {
            try {
                inputStreamArr[i] = new FileInputStream(dVar.j(i));
            } catch (FileNotFoundException unused) {
                for (int i2 = 0; i2 < this.g && (inputStream = inputStreamArr[i2]) != null; i2++) {
                    pi8.a(inputStream);
                }
                return null;
            }
        }
        this.k++;
        this.i.append((CharSequence) ("READ " + str + '\n'));
        if (y()) {
            this.m.submit(this.n);
        }
        return new e(this, str, dVar.e, inputStreamArr, dVar.b, null);
    }

    public final boolean y() {
        int i = this.k;
        if (i >= 2000 && i >= this.j.size()) {
            return true;
        }
        return false;
    }

    /* loaded from: classes2.dex */
    public static class b extends OutputStream {
        @Override // java.io.OutputStream
        public void write(int i) {
        }
    }
}
