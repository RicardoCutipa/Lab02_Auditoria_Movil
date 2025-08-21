package com.google.android.exoplayer2.upstream.cache;

import android.os.ConditionVariable;
import com.google.android.exoplayer2.upstream.cache.Cache;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Random;
import java.util.TreeSet;
import o.f41;
import o.g41;
import o.ga4;
import o.h41;
import o.id1;
import o.ju;
import o.kf0;
import o.lf0;
import o.rf0;
import o.vf0;
import o.wf0;
import o.za7;
/* loaded from: classes2.dex */
public final class e implements Cache {
    public static final HashSet l = new HashSet();
    public final File a;
    public final b b;
    public final wf0 c;
    public final lf0 d;
    public final HashMap e;
    public final Random f;
    public final boolean g;
    public long h;
    public long i;
    public boolean j;
    public Cache.CacheException k;

    /* loaded from: classes2.dex */
    public class a extends Thread {
        public final /* synthetic */ ConditionVariable a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, ConditionVariable conditionVariable) {
            super(str);
            this.a = conditionVariable;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (e.this) {
                this.a.open();
                e.this.k();
                e.this.b.onCacheInitialized();
            }
        }
    }

    public e(File file, b bVar) {
        this(file, bVar, (byte[]) null, false);
    }

    public static long i(File file) {
        long abs;
        long nextLong = new SecureRandom().nextLong();
        if (nextLong == Long.MIN_VALUE) {
            abs = 0;
        } else {
            abs = Math.abs(nextLong);
        }
        String l2 = Long.toString(abs, 16);
        File file2 = new File(file, l2 + ".uid");
        if (file2.createNewFile()) {
            return abs;
        }
        throw new IOException("Failed to create UID file: " + file2);
    }

    public static long m(File[] fileArr) {
        int length = fileArr.length;
        for (int i = 0; i < length; i++) {
            File file = fileArr[i];
            String name = file.getName();
            if (name.endsWith(".uid")) {
                try {
                    return r(name);
                } catch (NumberFormatException unused) {
                    ga4.c("SimpleCache", "Malformed UID file: " + file);
                    file.delete();
                }
            }
        }
        return -1L;
    }

    public static synchronized boolean n(File file) {
        boolean add;
        synchronized (e.class) {
            add = l.add(file.getAbsoluteFile());
        }
        return add;
    }

    public static long r(String str) {
        return Long.parseLong(str.substring(0, str.indexOf(46)), 16);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void a(rf0 rf0Var) {
        ju.g(!this.j);
        s(rf0Var);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void b(rf0 rf0Var) {
        ju.g(!this.j);
        vf0 g = this.c.g(rf0Var.a);
        ju.e(g);
        ju.g(g.h());
        g.k(false);
        this.c.p(g.b);
        notifyAll();
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void c(String str, h41 h41Var) {
        ju.g(!this.j);
        h();
        this.c.e(str, h41Var);
        try {
            this.c.s();
        } catch (IOException e) {
            throw new Cache.CacheException(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void d(File file, long j) {
        boolean z = false;
        ju.g(!this.j);
        if (!file.exists()) {
            return;
        }
        if (j == 0) {
            file.delete();
            return;
        }
        za7 za7Var = (za7) ju.e(za7.g(file, j, this.c));
        vf0 vf0Var = (vf0) ju.e(this.c.g(za7Var.a));
        ju.g(vf0Var.h());
        long a2 = f41.a(vf0Var.d());
        if (a2 != -1) {
            if (za7Var.b + za7Var.c <= a2) {
                z = true;
            }
            ju.g(z);
        }
        if (this.d != null) {
            try {
                this.d.h(file.getName(), za7Var.c, za7Var.f);
            } catch (IOException e) {
                throw new Cache.CacheException(e);
            }
        }
        g(za7Var);
        try {
            this.c.s();
            notifyAll();
        } catch (IOException e2) {
            throw new Cache.CacheException(e2);
        }
    }

    public final void g(za7 za7Var) {
        this.c.m(za7Var.a).a(za7Var);
        this.i += za7Var.c;
        o(za7Var);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized long getCachedLength(String str, long j, long j2) {
        long j3;
        ju.g(!this.j);
        vf0 g = this.c.g(str);
        if (g != null) {
            j3 = g.c(j, j2);
        } else {
            j3 = -j2;
        }
        return j3;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized NavigableSet getCachedSpans(String str) {
        TreeSet treeSet;
        try {
            ju.g(!this.j);
            vf0 g = this.c.g(str);
            if (g != null && !g.g()) {
                treeSet = new TreeSet((Collection) g.f());
            }
            treeSet = new TreeSet();
        } catch (Throwable th) {
            throw th;
        }
        return treeSet;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized g41 getContentMetadata(String str) {
        ju.g(!this.j);
        return this.c.j(str);
    }

    public synchronized void h() {
        Cache.CacheException cacheException = this.k;
        if (cacheException != null) {
            throw cacheException;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized boolean isCached(String str, long j, long j2) {
        boolean z;
        z = false;
        ju.g(!this.j);
        vf0 g = this.c.g(str);
        if (g != null) {
            if (g.c(j, j2) >= j2) {
                z = true;
            }
        }
        return z;
    }

    public final za7 j(String str, long j) {
        za7 e;
        vf0 g = this.c.g(str);
        if (g == null) {
            return za7.j(str, j);
        }
        while (true) {
            e = g.e(j);
            if (!e.d || e.e.length() == e.c) {
                break;
            }
            t();
        }
        return e;
    }

    public final void k() {
        if (!this.a.exists() && !this.a.mkdirs()) {
            String str = "Failed to create cache directory: " + this.a;
            ga4.c("SimpleCache", str);
            this.k = new Cache.CacheException(str);
            return;
        }
        File[] listFiles = this.a.listFiles();
        if (listFiles == null) {
            String str2 = "Failed to list cache directory files: " + this.a;
            ga4.c("SimpleCache", str2);
            this.k = new Cache.CacheException(str2);
            return;
        }
        long m = m(listFiles);
        this.h = m;
        if (m == -1) {
            try {
                this.h = i(this.a);
            } catch (IOException e) {
                String str3 = "Failed to create cache UID: " + this.a;
                ga4.d("SimpleCache", str3, e);
                this.k = new Cache.CacheException(str3, e);
                return;
            }
        }
        try {
            this.c.n(this.h);
            lf0 lf0Var = this.d;
            if (lf0Var != null) {
                lf0Var.e(this.h);
                Map b = this.d.b();
                l(this.a, true, listFiles, b);
                this.d.g(b.keySet());
            } else {
                l(this.a, true, listFiles, null);
            }
            this.c.r();
            try {
                this.c.s();
            } catch (IOException e2) {
                ga4.d("SimpleCache", "Storing index file failed", e2);
            }
        } catch (IOException e3) {
            String str4 = "Failed to initialize cache indices: " + this.a;
            ga4.d("SimpleCache", str4, e3);
            this.k = new Cache.CacheException(str4, e3);
        }
    }

    public final void l(File file, boolean z, File[] fileArr, Map map) {
        kf0 kf0Var;
        long j;
        long j2;
        if (fileArr != null && fileArr.length != 0) {
            for (File file2 : fileArr) {
                String name = file2.getName();
                if (z && name.indexOf(46) == -1) {
                    l(file2, false, file2.listFiles(), map);
                } else if (!z || (!wf0.o(name) && !name.endsWith(".uid"))) {
                    if (map != null) {
                        kf0Var = (kf0) map.remove(name);
                    } else {
                        kf0Var = null;
                    }
                    if (kf0Var != null) {
                        j2 = kf0Var.a;
                        j = kf0Var.b;
                    } else {
                        j = -9223372036854775807L;
                        j2 = -1;
                    }
                    za7 f = za7.f(file2, j2, j, this.c);
                    if (f != null) {
                        g(f);
                    } else {
                        file2.delete();
                    }
                }
            }
        } else if (!z) {
            file.delete();
        }
    }

    public final void o(za7 za7Var) {
        ArrayList arrayList = (ArrayList) this.e.get(za7Var.a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((Cache.a) arrayList.get(size)).c(this, za7Var);
            }
        }
        this.b.c(this, za7Var);
    }

    public final void p(rf0 rf0Var) {
        ArrayList arrayList = (ArrayList) this.e.get(rf0Var.a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((Cache.a) arrayList.get(size)).e(this, rf0Var);
            }
        }
        this.b.e(this, rf0Var);
    }

    public final void q(za7 za7Var, rf0 rf0Var) {
        ArrayList arrayList = (ArrayList) this.e.get(za7Var.a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((Cache.a) arrayList.get(size)).a(this, za7Var, rf0Var);
            }
        }
        this.b.a(this, za7Var, rf0Var);
    }

    public final void s(rf0 rf0Var) {
        vf0 g = this.c.g(rf0Var.a);
        if (g != null && g.i(rf0Var)) {
            this.i -= rf0Var.c;
            if (this.d != null) {
                String name = rf0Var.e.getName();
                try {
                    this.d.f(name);
                } catch (IOException unused) {
                    ga4.i("SimpleCache", "Failed to remove file index entry for: " + name);
                }
            }
            this.c.p(g.b);
            p(rf0Var);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized File startFile(String str, long j, long j2) {
        vf0 g;
        File file;
        try {
            ju.g(!this.j);
            h();
            g = this.c.g(str);
            ju.e(g);
            ju.g(g.h());
            if (!this.a.exists()) {
                this.a.mkdirs();
                t();
            }
            this.b.d(this, str, j, j2);
            file = new File(this.a, Integer.toString(this.f.nextInt(10)));
            if (!file.exists()) {
                file.mkdir();
            }
        } catch (Throwable th) {
            throw th;
        }
        return za7.k(file, g.a, j, System.currentTimeMillis());
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized rf0 startReadWrite(String str, long j) {
        rf0 startReadWriteNonBlocking;
        ju.g(!this.j);
        h();
        while (true) {
            startReadWriteNonBlocking = startReadWriteNonBlocking(str, j);
            if (startReadWriteNonBlocking == null) {
                wait();
            }
        }
        return startReadWriteNonBlocking;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized rf0 startReadWriteNonBlocking(String str, long j) {
        ju.g(!this.j);
        h();
        za7 j2 = j(str, j);
        if (j2.d) {
            return u(str, j2);
        }
        vf0 m = this.c.m(str);
        if (!m.h()) {
            m.k(true);
            return j2;
        }
        return null;
    }

    public final void t() {
        ArrayList arrayList = new ArrayList();
        for (vf0 vf0Var : this.c.h()) {
            Iterator it2 = vf0Var.f().iterator();
            while (it2.hasNext()) {
                rf0 rf0Var = (rf0) it2.next();
                if (rf0Var.e.length() != rf0Var.c) {
                    arrayList.add(rf0Var);
                }
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            s((rf0) arrayList.get(i));
        }
    }

    public final za7 u(String str, za7 za7Var) {
        boolean z;
        if (!this.g) {
            return za7Var;
        }
        String name = ((File) ju.e(za7Var.e)).getName();
        long j = za7Var.c;
        long currentTimeMillis = System.currentTimeMillis();
        lf0 lf0Var = this.d;
        if (lf0Var != null) {
            try {
                lf0Var.h(name, j, currentTimeMillis);
            } catch (IOException unused) {
                ga4.i("SimpleCache", "Failed to update index with new touch timestamp.");
            }
            z = false;
        } else {
            z = true;
        }
        za7 j2 = this.c.g(str).j(za7Var, currentTimeMillis, z);
        q(za7Var, j2);
        return j2;
    }

    public e(File file, b bVar, byte[] bArr, boolean z) {
        this(file, bVar, null, bArr, z, true);
    }

    public e(File file, b bVar, id1 id1Var) {
        this(file, bVar, id1Var, null, false, false);
    }

    public e(File file, b bVar, id1 id1Var, byte[] bArr, boolean z, boolean z2) {
        this(file, bVar, new wf0(id1Var, file, bArr, z, z2), (id1Var == null || z2) ? null : new lf0(id1Var));
    }

    public e(File file, b bVar, wf0 wf0Var, lf0 lf0Var) {
        if (n(file)) {
            this.a = file;
            this.b = bVar;
            this.c = wf0Var;
            this.d = lf0Var;
            this.e = new HashMap();
            this.f = new Random();
            this.g = bVar.b();
            this.h = -1L;
            ConditionVariable conditionVariable = new ConditionVariable();
            new a("SimpleCache.initialize()", conditionVariable).start();
            conditionVariable.block();
            return;
        }
        throw new IllegalStateException("Another SimpleCache instance uses the folder: " + file);
    }
}
