package okhttp3.internal.cache;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import o.ae2;
import o.ai2;
import o.bi7;
import o.bu0;
import o.cr3;
import o.cr5;
import o.dd8;
import o.fq2;
import o.ix7;
import o.nf1;
import o.se5;
import o.si8;
import o.td0;
import o.ty7;
import o.ud0;
import o.vu2;
import o.wq7;
import o.yy7;
import o.zc7;
import okhttp3.internal.cache.DiskLruCache;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class DiskLruCache implements Closeable, Flushable {
    public final ai2 a;
    public final File b;
    public final int c;
    public final int d;
    public long e;
    public final File f;
    public final File g;
    public final File h;
    public long i;
    public td0 j;
    public final LinkedHashMap k;
    public int l;
    public boolean m;
    public boolean n;

    /* renamed from: o */
    public boolean f696o;
    public boolean p;
    public boolean q;
    public boolean r;
    public long s;
    public final ty7 t;
    public final d u;
    public static final a v = new a(null);
    public static final String w = "journal";
    public static final String x = "journal.tmp";
    public static final String y = "journal.bkp";
    public static final String z = "libcore.io.DiskLruCache";
    public static final String A = "1";
    public static final long B = -1;
    public static final Regex C = new Regex("[a-z0-9_-]{1,120}");
    public static final String D = "CLEAN";
    public static final String E = "DIRTY";
    public static final String F = "REMOVE";
    public static final String G = "READ";

    /* loaded from: classes5.dex */
    public final class Editor {
        public final b a;
        public final boolean[] b;
        public boolean c;
        public final /* synthetic */ DiskLruCache d;

        public Editor(DiskLruCache diskLruCache, b bVar) {
            boolean[] zArr;
            cr3.f(diskLruCache, "this$0");
            cr3.f(bVar, "entry");
            this.d = diskLruCache;
            this.a = bVar;
            if (bVar.g()) {
                zArr = null;
            } else {
                zArr = new boolean[diskLruCache.Y()];
            }
            this.b = zArr;
        }

        public final void a() {
            DiskLruCache diskLruCache = this.d;
            synchronized (diskLruCache) {
                try {
                    if (!this.c) {
                        if (cr3.a(d().b(), this)) {
                            diskLruCache.o(this, false);
                        }
                        this.c = true;
                        dd8 dd8Var = dd8.a;
                    } else {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void b() {
            DiskLruCache diskLruCache = this.d;
            synchronized (diskLruCache) {
                try {
                    if (!this.c) {
                        if (cr3.a(d().b(), this)) {
                            diskLruCache.o(this, true);
                        }
                        this.c = true;
                        dd8 dd8Var = dd8.a;
                    } else {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void c() {
            if (cr3.a(this.a.b(), this)) {
                if (this.d.n) {
                    this.d.o(this, false);
                } else {
                    this.a.q(true);
                }
            }
        }

        public final b d() {
            return this.a;
        }

        public final boolean[] e() {
            return this.b;
        }

        public final zc7 f(int i) {
            final DiskLruCache diskLruCache = this.d;
            synchronized (diskLruCache) {
                if (!this.c) {
                    if (!cr3.a(d().b(), this)) {
                        return se5.b();
                    }
                    if (!d().g()) {
                        boolean[] e = e();
                        cr3.c(e);
                        e[i] = true;
                    }
                    try {
                        return new ae2(diskLruCache.y().sink((File) d().c().get(i)), new vu2() { // from class: okhttp3.internal.cache.DiskLruCache$Editor$newSink$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // o.vu2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((IOException) obj);
                                return dd8.a;
                            }

                            public final void invoke(@NotNull IOException iOException) {
                                cr3.f(iOException, "it");
                                DiskLruCache diskLruCache2 = DiskLruCache.this;
                                DiskLruCache.Editor editor = this;
                                synchronized (diskLruCache2) {
                                    editor.c();
                                    dd8 dd8Var = dd8.a;
                                }
                            }
                        });
                    } catch (FileNotFoundException unused) {
                        return se5.b();
                    }
                }
                throw new IllegalStateException("Check failed.".toString());
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    public final class b {
        public final String a;
        public final long[] b;
        public final List c;
        public final List d;
        public boolean e;
        public boolean f;
        public Editor g;
        public int h;
        public long i;
        public final /* synthetic */ DiskLruCache j;

        /* loaded from: classes5.dex */
        public static final class a extends fq2 {
            public boolean a;
            public final /* synthetic */ bi7 b;
            public final /* synthetic */ DiskLruCache c;
            public final /* synthetic */ b d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(bi7 bi7Var, DiskLruCache diskLruCache, b bVar) {
                super(bi7Var);
                this.b = bi7Var;
                this.c = diskLruCache;
                this.d = bVar;
            }

            @Override // o.fq2, o.bi7, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                super.close();
                if (!this.a) {
                    this.a = true;
                    DiskLruCache diskLruCache = this.c;
                    b bVar = this.d;
                    synchronized (diskLruCache) {
                        try {
                            bVar.n(bVar.f() - 1);
                            if (bVar.f() == 0 && bVar.i()) {
                                diskLruCache.r0(bVar);
                            }
                            dd8 dd8Var = dd8.a;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        }

        public b(DiskLruCache diskLruCache, String str) {
            cr3.f(diskLruCache, "this$0");
            cr3.f(str, "key");
            this.j = diskLruCache;
            this.a = str;
            this.b = new long[diskLruCache.Y()];
            this.c = new ArrayList();
            this.d = new ArrayList();
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            int Y = diskLruCache.Y();
            for (int i = 0; i < Y; i++) {
                sb.append(i);
                this.c.add(new File(this.j.x(), sb.toString()));
                sb.append(".tmp");
                this.d.add(new File(this.j.x(), sb.toString()));
                sb.setLength(length);
            }
        }

        public final List a() {
            return this.c;
        }

        public final Editor b() {
            return this.g;
        }

        public final List c() {
            return this.d;
        }

        public final String d() {
            return this.a;
        }

        public final long[] e() {
            return this.b;
        }

        public final int f() {
            return this.h;
        }

        public final boolean g() {
            return this.e;
        }

        public final long h() {
            return this.i;
        }

        public final boolean i() {
            return this.f;
        }

        public final Void j(List list) {
            throw new IOException(cr3.o("unexpected journal line: ", list));
        }

        public final bi7 k(int i) {
            bi7 source = this.j.y().source((File) this.c.get(i));
            if (this.j.n) {
                return source;
            }
            this.h++;
            return new a(source, this.j, this);
        }

        public final void l(Editor editor) {
            this.g = editor;
        }

        public final void m(List list) {
            cr3.f(list, "strings");
            if (list.size() == this.j.Y()) {
                try {
                    int size = list.size();
                    int i = 0;
                    while (i < size) {
                        int i2 = i + 1;
                        this.b[i] = Long.parseLong((String) list.get(i));
                        i = i2;
                    }
                    return;
                } catch (NumberFormatException unused) {
                    j(list);
                    throw new KotlinNothingValueException();
                }
            }
            j(list);
            throw new KotlinNothingValueException();
        }

        public final void n(int i) {
            this.h = i;
        }

        public final void o(boolean z) {
            this.e = z;
        }

        public final void p(long j) {
            this.i = j;
        }

        public final void q(boolean z) {
            this.f = z;
        }

        public final c r() {
            DiskLruCache diskLruCache = this.j;
            if (si8.h && !Thread.holdsLock(diskLruCache)) {
                throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + diskLruCache);
            } else if (!this.e) {
                return null;
            } else {
                if (!this.j.n && (this.g != null || this.f)) {
                    return null;
                }
                ArrayList<bi7> arrayList = new ArrayList();
                long[] jArr = (long[]) this.b.clone();
                try {
                    int Y = this.j.Y();
                    for (int i = 0; i < Y; i++) {
                        arrayList.add(k(i));
                    }
                    return new c(this.j, this.a, this.i, arrayList, jArr);
                } catch (FileNotFoundException unused) {
                    for (bi7 bi7Var : arrayList) {
                        si8.m(bi7Var);
                    }
                    try {
                        this.j.r0(this);
                    } catch (IOException unused2) {
                    }
                    return null;
                }
            }
        }

        public final void s(td0 td0Var) {
            cr3.f(td0Var, "writer");
            long[] jArr = this.b;
            int length = jArr.length;
            int i = 0;
            while (i < length) {
                long j = jArr[i];
                i++;
                td0Var.writeByte(32).writeDecimalLong(j);
            }
        }
    }

    /* loaded from: classes5.dex */
    public final class c implements Closeable {
        public final String a;
        public final long b;
        public final List c;
        public final long[] d;
        public final /* synthetic */ DiskLruCache e;

        public c(DiskLruCache diskLruCache, String str, long j, List list, long[] jArr) {
            cr3.f(diskLruCache, "this$0");
            cr3.f(str, "key");
            cr3.f(list, "sources");
            cr3.f(jArr, "lengths");
            this.e = diskLruCache;
            this.a = str;
            this.b = j;
            this.c = list;
            this.d = jArr;
        }

        public final Editor a() {
            return this.e.t(this.a, this.b);
        }

        public final bi7 b(int i) {
            return (bi7) this.c.get(i);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (bi7 bi7Var : this.c) {
                si8.m(bi7Var);
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class d extends ix7 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(str, false, 2, null);
            DiskLruCache.this = r3;
        }

        @Override // o.ix7
        public long f() {
            DiskLruCache diskLruCache = DiskLruCache.this;
            synchronized (diskLruCache) {
                if (!diskLruCache.f696o || diskLruCache.w()) {
                    return -1L;
                }
                try {
                    diskLruCache.x0();
                } catch (IOException unused) {
                    diskLruCache.q = true;
                }
                try {
                    if (diskLruCache.d0()) {
                        diskLruCache.o0();
                        diskLruCache.l = 0;
                    }
                } catch (IOException unused2) {
                    diskLruCache.r = true;
                    diskLruCache.j = se5.c(se5.b());
                }
                return -1L;
            }
        }
    }

    public DiskLruCache(ai2 ai2Var, File file, int i, int i2, long j, yy7 yy7Var) {
        cr3.f(ai2Var, "fileSystem");
        cr3.f(file, "directory");
        cr3.f(yy7Var, "taskRunner");
        this.a = ai2Var;
        this.b = file;
        this.c = i;
        this.d = i2;
        this.e = j;
        this.k = new LinkedHashMap(0, 0.75f, true);
        this.t = yy7Var.i();
        this.u = new d(cr3.o(si8.i, " Cache"));
        if (j > 0) {
            if (i2 > 0) {
                this.f = new File(file, w);
                this.g = new File(file, x);
                this.h = new File(file, y);
                return;
            }
            throw new IllegalArgumentException("valueCount <= 0".toString());
        }
        throw new IllegalArgumentException("maxSize <= 0".toString());
    }

    public static /* synthetic */ Editor u(DiskLruCache diskLruCache, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = B;
        }
        return diskLruCache.t(str, j);
    }

    public final LinkedHashMap U() {
        return this.k;
    }

    public final int Y() {
        return this.d;
    }

    public final synchronized void Z() {
        try {
            if (si8.h && !Thread.holdsLock(this)) {
                throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + this);
            }
            if (this.f696o) {
                return;
            }
            if (this.a.exists(this.h)) {
                if (this.a.exists(this.f)) {
                    this.a.delete(this.h);
                } else {
                    this.a.rename(this.h, this.f);
                }
            }
            this.n = si8.F(this.a, this.h);
            if (this.a.exists(this.f)) {
                try {
                    l0();
                    g0();
                    this.f696o = true;
                    return;
                } catch (IOException e) {
                    cr5 g = cr5.a.g();
                    g.k("DiskLruCache " + this.b + " is corrupt: " + ((Object) e.getMessage()) + ", removing", 5, e);
                    r();
                    this.p = false;
                }
            }
            o0();
            this.f696o = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        Editor b2;
        try {
            if (this.f696o && !this.p) {
                Collection values = this.k.values();
                cr3.e(values, "lruEntries.values");
                int i = 0;
                Object[] array = values.toArray(new b[0]);
                if (array != null) {
                    b[] bVarArr = (b[]) array;
                    int length = bVarArr.length;
                    while (i < length) {
                        b bVar = bVarArr[i];
                        i++;
                        if (bVar.b() != null && (b2 = bVar.b()) != null) {
                            b2.c();
                        }
                    }
                    x0();
                    td0 td0Var = this.j;
                    cr3.c(td0Var);
                    td0Var.close();
                    this.j = null;
                    this.p = true;
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            this.p = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean d0() {
        int i = this.l;
        if (i >= 2000 && i >= this.k.size()) {
            return true;
        }
        return false;
    }

    public final td0 e0() {
        return se5.c(new ae2(this.a.appendingSink(this.f), new vu2() { // from class: okhttp3.internal.cache.DiskLruCache$newJournalWriter$faultHidingSink$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((IOException) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull IOException iOException) {
                cr3.f(iOException, "it");
                DiskLruCache diskLruCache = DiskLruCache.this;
                if (!si8.h || Thread.holdsLock(diskLruCache)) {
                    DiskLruCache.this.m = true;
                    return;
                }
                throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + diskLruCache);
            }
        }));
    }

    @Override // java.io.Flushable
    public synchronized void flush() {
        if (!this.f696o) {
            return;
        }
        m();
        x0();
        td0 td0Var = this.j;
        cr3.c(td0Var);
        td0Var.flush();
    }

    public final void g0() {
        this.a.delete(this.g);
        Iterator it2 = this.k.values().iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            cr3.e(next, "i.next()");
            b bVar = (b) next;
            int i = 0;
            if (bVar.b() == null) {
                int i2 = this.d;
                while (i < i2) {
                    this.i += bVar.e()[i];
                    i++;
                }
            } else {
                bVar.l(null);
                int i3 = this.d;
                while (i < i3) {
                    this.a.delete((File) bVar.a().get(i));
                    this.a.delete((File) bVar.c().get(i));
                    i++;
                }
                it2.remove();
            }
        }
    }

    public final void l0() {
        ud0 d2 = se5.d(this.a.source(this.f));
        try {
            String readUtf8LineStrict = d2.readUtf8LineStrict();
            String readUtf8LineStrict2 = d2.readUtf8LineStrict();
            String readUtf8LineStrict3 = d2.readUtf8LineStrict();
            String readUtf8LineStrict4 = d2.readUtf8LineStrict();
            String readUtf8LineStrict5 = d2.readUtf8LineStrict();
            if (cr3.a(z, readUtf8LineStrict) && cr3.a(A, readUtf8LineStrict2) && cr3.a(String.valueOf(this.c), readUtf8LineStrict3) && cr3.a(String.valueOf(Y()), readUtf8LineStrict4) && readUtf8LineStrict5.length() <= 0) {
                int i = 0;
                while (true) {
                    try {
                        n0(d2.readUtf8LineStrict());
                        i++;
                    } catch (EOFException unused) {
                        this.l = i - U().size();
                        if (!d2.exhausted()) {
                            o0();
                        } else {
                            this.j = e0();
                        }
                        dd8 dd8Var = dd8.a;
                        bu0.a(d2, null);
                        return;
                    }
                }
            } else {
                throw new IOException("unexpected journal header: [" + readUtf8LineStrict + ", " + readUtf8LineStrict2 + ", " + readUtf8LineStrict4 + ", " + readUtf8LineStrict5 + ']');
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                bu0.a(d2, th);
                throw th2;
            }
        }
    }

    public final synchronized void m() {
        if (!(!this.p)) {
            throw new IllegalStateException("cache is closed".toString());
        }
    }

    public final void n0(String str) {
        String substring;
        int b0 = StringsKt__StringsKt.b0(str, ' ', 0, false, 6, null);
        if (b0 != -1) {
            int i = b0 + 1;
            int b02 = StringsKt__StringsKt.b0(str, ' ', i, false, 4, null);
            if (b02 == -1) {
                substring = str.substring(i);
                cr3.e(substring, "this as java.lang.String).substring(startIndex)");
                String str2 = F;
                if (b0 == str2.length() && wq7.M(str, str2, false, 2, null)) {
                    this.k.remove(substring);
                    return;
                }
            } else {
                substring = str.substring(i, b02);
                cr3.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            b bVar = (b) this.k.get(substring);
            if (bVar == null) {
                bVar = new b(this, substring);
                this.k.put(substring, bVar);
            }
            if (b02 != -1) {
                String str3 = D;
                if (b0 == str3.length() && wq7.M(str, str3, false, 2, null)) {
                    String substring2 = str.substring(b02 + 1);
                    cr3.e(substring2, "this as java.lang.String).substring(startIndex)");
                    List B0 = StringsKt__StringsKt.B0(substring2, new char[]{' '}, false, 0, 6, null);
                    bVar.o(true);
                    bVar.l(null);
                    bVar.m(B0);
                    return;
                }
            }
            if (b02 == -1) {
                String str4 = E;
                if (b0 == str4.length() && wq7.M(str, str4, false, 2, null)) {
                    bVar.l(new Editor(this, bVar));
                    return;
                }
            }
            if (b02 == -1) {
                String str5 = G;
                if (b0 == str5.length() && wq7.M(str, str5, false, 2, null)) {
                    return;
                }
            }
            throw new IOException(cr3.o("unexpected journal line: ", str));
        }
        throw new IOException(cr3.o("unexpected journal line: ", str));
    }

    public final synchronized void o(Editor editor, boolean z2) {
        cr3.f(editor, "editor");
        b d2 = editor.d();
        if (cr3.a(d2.b(), editor)) {
            int i = 0;
            if (z2 && !d2.g()) {
                int i2 = this.d;
                int i3 = 0;
                while (i3 < i2) {
                    int i4 = i3 + 1;
                    boolean[] e = editor.e();
                    cr3.c(e);
                    if (e[i3]) {
                        if (!this.a.exists((File) d2.c().get(i3))) {
                            editor.a();
                            return;
                        }
                        i3 = i4;
                    } else {
                        editor.a();
                        throw new IllegalStateException(cr3.o("Newly created entry didn't create value for index ", Integer.valueOf(i3)));
                    }
                }
            }
            int i5 = this.d;
            while (i < i5) {
                int i6 = i + 1;
                File file = (File) d2.c().get(i);
                if (z2 && !d2.i()) {
                    if (this.a.exists(file)) {
                        File file2 = (File) d2.a().get(i);
                        this.a.rename(file, file2);
                        long j = d2.e()[i];
                        long size = this.a.size(file2);
                        d2.e()[i] = size;
                        this.i = (this.i - j) + size;
                    }
                } else {
                    this.a.delete(file);
                }
                i = i6;
            }
            d2.l(null);
            if (d2.i()) {
                r0(d2);
                return;
            }
            this.l++;
            td0 td0Var = this.j;
            cr3.c(td0Var);
            if (!d2.g() && !z2) {
                U().remove(d2.d());
                td0Var.writeUtf8(F).writeByte(32);
                td0Var.writeUtf8(d2.d());
                td0Var.writeByte(10);
                td0Var.flush();
                if (this.i <= this.e || d0()) {
                    ty7.j(this.t, this.u, 0L, 2, null);
                }
                return;
            }
            d2.o(true);
            td0Var.writeUtf8(D).writeByte(32);
            td0Var.writeUtf8(d2.d());
            d2.s(td0Var);
            td0Var.writeByte(10);
            if (z2) {
                long j2 = this.s;
                this.s = 1 + j2;
                d2.p(j2);
            }
            td0Var.flush();
            if (this.i <= this.e) {
            }
            ty7.j(this.t, this.u, 0L, 2, null);
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final synchronized void o0() {
        try {
            td0 td0Var = this.j;
            if (td0Var != null) {
                td0Var.close();
            }
            td0 c2 = se5.c(this.a.sink(this.g));
            c2.writeUtf8(z).writeByte(10);
            c2.writeUtf8(A).writeByte(10);
            c2.writeDecimalLong(this.c).writeByte(10);
            c2.writeDecimalLong(Y()).writeByte(10);
            c2.writeByte(10);
            for (b bVar : U().values()) {
                if (bVar.b() != null) {
                    c2.writeUtf8(E).writeByte(32);
                    c2.writeUtf8(bVar.d());
                    c2.writeByte(10);
                } else {
                    c2.writeUtf8(D).writeByte(32);
                    c2.writeUtf8(bVar.d());
                    bVar.s(c2);
                    c2.writeByte(10);
                }
            }
            dd8 dd8Var = dd8.a;
            bu0.a(c2, null);
            if (this.a.exists(this.f)) {
                this.a.rename(this.f, this.h);
            }
            this.a.rename(this.g, this.f);
            this.a.delete(this.h);
            this.j = e0();
            this.m = false;
            this.r = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean q0(String str) {
        cr3.f(str, "key");
        Z();
        m();
        y0(str);
        b bVar = (b) this.k.get(str);
        if (bVar == null) {
            return false;
        }
        boolean r0 = r0(bVar);
        if (r0 && this.i <= this.e) {
            this.q = false;
        }
        return r0;
    }

    public final void r() {
        close();
        this.a.deleteContents(this.b);
    }

    public final boolean r0(b bVar) {
        td0 td0Var;
        cr3.f(bVar, "entry");
        if (!this.n) {
            if (bVar.f() > 0 && (td0Var = this.j) != null) {
                td0Var.writeUtf8(E);
                td0Var.writeByte(32);
                td0Var.writeUtf8(bVar.d());
                td0Var.writeByte(10);
                td0Var.flush();
            }
            if (bVar.f() > 0 || bVar.b() != null) {
                bVar.q(true);
                return true;
            }
        }
        Editor b2 = bVar.b();
        if (b2 != null) {
            b2.c();
        }
        int i = this.d;
        for (int i2 = 0; i2 < i; i2++) {
            this.a.delete((File) bVar.a().get(i2));
            this.i -= bVar.e()[i2];
            bVar.e()[i2] = 0;
        }
        this.l++;
        td0 td0Var2 = this.j;
        if (td0Var2 != null) {
            td0Var2.writeUtf8(F);
            td0Var2.writeByte(32);
            td0Var2.writeUtf8(bVar.d());
            td0Var2.writeByte(10);
        }
        this.k.remove(bVar.d());
        if (d0()) {
            ty7.j(this.t, this.u, 0L, 2, null);
        }
        return true;
    }

    public final synchronized Editor t(String str, long j) {
        Editor b2;
        cr3.f(str, "key");
        Z();
        m();
        y0(str);
        b bVar = (b) this.k.get(str);
        if (j != B && (bVar == null || bVar.h() != j)) {
            return null;
        }
        if (bVar == null) {
            b2 = null;
        } else {
            b2 = bVar.b();
        }
        if (b2 != null) {
            return null;
        }
        if (bVar != null && bVar.f() != 0) {
            return null;
        }
        if (!this.q && !this.r) {
            td0 td0Var = this.j;
            cr3.c(td0Var);
            td0Var.writeUtf8(E).writeByte(32).writeUtf8(str).writeByte(10);
            td0Var.flush();
            if (this.m) {
                return null;
            }
            if (bVar == null) {
                bVar = new b(this, str);
                this.k.put(str, bVar);
            }
            Editor editor = new Editor(this, bVar);
            bVar.l(editor);
            return editor;
        }
        ty7.j(this.t, this.u, 0L, 2, null);
        return null;
    }

    public final synchronized c v(String str) {
        cr3.f(str, "key");
        Z();
        m();
        y0(str);
        b bVar = (b) this.k.get(str);
        if (bVar == null) {
            return null;
        }
        c r = bVar.r();
        if (r == null) {
            return null;
        }
        this.l++;
        td0 td0Var = this.j;
        cr3.c(td0Var);
        td0Var.writeUtf8(G).writeByte(32).writeUtf8(str).writeByte(10);
        if (d0()) {
            ty7.j(this.t, this.u, 0L, 2, null);
        }
        return r;
    }

    public final boolean w() {
        return this.p;
    }

    public final boolean w0() {
        for (b bVar : this.k.values()) {
            if (!bVar.i()) {
                cr3.e(bVar, "toEvict");
                r0(bVar);
                return true;
            }
        }
        return false;
    }

    public final File x() {
        return this.b;
    }

    public final void x0() {
        while (this.i > this.e) {
            if (!w0()) {
                return;
            }
        }
        this.q = false;
    }

    public final ai2 y() {
        return this.a;
    }

    public final void y0(String str) {
        if (C.matches(str)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + str + '\"').toString());
    }
}
