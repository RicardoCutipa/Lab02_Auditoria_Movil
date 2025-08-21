package o;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bykv.vk.openvk.EW.EW.NP.NP.Zd;
import com.bytedance.sdk.component.dZO.bTk;
import com.bytedance.sdk.component.dZO.dZO;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
/* loaded from: classes.dex */
public class ri9 extends xz1 {
    public final File a;
    public final LinkedHashMap b = new LinkedHashMap(0, 0.75f, true);
    public final ReentrantReadWriteLock c;
    public final ReentrantReadWriteLock.ReadLock d;
    public final ReentrantReadWriteLock.WriteLock e;
    public final Set f;
    public volatile long g;
    public volatile float h;
    public final g i;
    public final Runnable j;
    public final Handler k;

    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: o.ri9$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0560a extends dZO {
            public C0560a(String str, int i) {
                super(str, i);
            }

            @Override // java.lang.Runnable
            public void run() {
                ri9 ri9Var = ri9.this;
                ri9Var.l(ri9Var.g);
            }
        }

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            bTk.NP(new C0560a("cleanupCmd", 1));
        }
    }

    /* loaded from: classes.dex */
    public class b extends dZO {
        public b(String str, int i) {
            super(str, i);
        }

        @Override // java.lang.Runnable
        public void run() {
            ri9.this.k();
        }
    }

    /* loaded from: classes.dex */
    public class c implements Comparator {
        public final /* synthetic */ HashMap a;

        public c(HashMap hashMap) {
            this.a = hashMap;
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(File file, File file2) {
            int i = ((((Long) this.a.get(file)).longValue() - ((Long) this.a.get(file2)).longValue()) > 0L ? 1 : ((((Long) this.a.get(file)).longValue() - ((Long) this.a.get(file2)).longValue()) == 0L ? 0 : -1));
            if (i < 0) {
                return -1;
            }
            if (i > 0) {
                return 1;
            }
            return 0;
        }
    }

    /* loaded from: classes.dex */
    public class d extends dZO {
        public d(String str, int i) {
            super(str, i);
        }

        @Override // java.lang.Runnable
        public void run() {
            ri9.this.l(0L);
        }
    }

    /* loaded from: classes.dex */
    public class e extends dZO {
        public final /* synthetic */ HashSet a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, int i, HashSet hashSet) {
            super(str, i);
            this.a = hashSet;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it2 = this.a.iterator();
            while (it2.hasNext()) {
                try {
                    ((File) it2.next()).delete();
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public interface f {
        void EW(String str);

        void a(Set set);
    }

    public ri9(File file) {
        String str;
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.c = reentrantReadWriteLock;
        this.d = reentrantReadWriteLock.readLock();
        this.e = reentrantReadWriteLock.writeLock();
        this.f = Collections.newSetFromMap(new ConcurrentHashMap());
        this.g = 104857600L;
        this.h = 0.5f;
        this.i = new g(null);
        this.j = new a();
        this.k = new Handler(Looper.getMainLooper());
        if (file != null && file.exists() && file.isDirectory() && file.canRead() && file.canWrite()) {
            this.a = file;
            bTk.NP(new b("DiskLruCache", 5));
            return;
        }
        if (file == null) {
            str = " dir null";
        } else {
            str = "exists: " + file.exists() + ", isDirectory: " + file.isDirectory() + ", canRead: " + file.canRead() + ", canWrite: " + file.canWrite();
        }
        throw new IOException("dir error!  ".concat(String.valueOf(str)));
    }

    @Override // o.xz1
    public void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.i.a(str);
        }
    }

    @Override // o.xz1
    public void b(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.i.b(str);
        }
    }

    @Override // o.xz1
    public File c(String str) {
        if (this.d.tryLock()) {
            File file = (File) this.b.get(str);
            this.d.unlock();
            return file;
        }
        return null;
    }

    @Override // o.xz1
    public File d(String str) {
        this.d.lock();
        File file = (File) this.b.get(str);
        this.d.unlock();
        if (file != null) {
            return file;
        }
        File file2 = new File(this.a, str);
        this.e.lock();
        this.b.put(str, file2);
        this.e.unlock();
        for (f fVar : this.f) {
            fVar.EW(str);
        }
        n();
        return file2;
    }

    public final String f(File file) {
        return file.getName();
    }

    public void g() {
        Zd.o().n();
        Context a2 = tj9.a();
        if (a2 != null) {
            si9.d(a2).e(0);
        }
        this.k.removeCallbacks(this.j);
        bTk.NP(new d("clear", 1));
    }

    public void h(long j) {
        this.g = j;
        n();
    }

    public void i(f fVar) {
        if (fVar != null) {
            this.f.add(fVar);
        }
    }

    public final void k() {
        this.e.lock();
        try {
            File[] listFiles = this.a.listFiles();
            if (listFiles != null && listFiles.length > 0) {
                HashMap hashMap = new HashMap(listFiles.length);
                ArrayList arrayList = new ArrayList(listFiles.length);
                for (File file : listFiles) {
                    if (file.isFile()) {
                        arrayList.add(file);
                        hashMap.put(file, Long.valueOf(file.lastModified()));
                    }
                }
                Collections.sort(arrayList, new c(hashMap));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    File file2 = (File) it2.next();
                    this.b.put(f(file2), file2);
                }
            }
            this.e.unlock();
            n();
        } catch (Throwable th) {
            this.e.unlock();
            throw th;
        }
    }

    public final void l(long j) {
        HashSet hashSet;
        long j2;
        HashSet hashSet2 = new HashSet();
        this.e.lock();
        try {
            j2 = 0;
            for (Map.Entry entry : this.b.entrySet()) {
                j2 += ((File) entry.getValue()).length();
            }
        } catch (Throwable unused) {
            hashSet = null;
        }
        if (j2 <= j) {
            this.e.unlock();
            return;
        }
        long j3 = ((float) j) * this.h;
        hashSet = new HashSet();
        try {
            for (Map.Entry entry2 : this.b.entrySet()) {
                File file = (File) entry2.getValue();
                if (file != null && file.exists()) {
                    if (!this.i.c(f(file))) {
                        long length = file.length();
                        File file2 = new File(file.getAbsolutePath() + "-tmp");
                        if (file.renameTo(file2)) {
                            hashSet2.add(file2);
                            j2 -= length;
                            hashSet.add(entry2.getKey());
                        }
                    }
                } else {
                    hashSet.add(entry2.getKey());
                }
                if (j2 <= j3) {
                    break;
                }
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                this.b.remove((String) it2.next());
            }
        } catch (Throwable unused2) {
        }
        this.e.unlock();
        for (f fVar : this.f) {
            fVar.a(hashSet);
        }
        bTk.NP(new e("trimSize", 1, hashSet2));
    }

    public final void n() {
        this.k.removeCallbacks(this.j);
        this.k.postDelayed(this.j, 10000L);
    }

    /* loaded from: classes.dex */
    public static final class g {
        public final Map a;

        public g() {
            this.a = new HashMap();
        }

        public synchronized void a(String str) {
            if (!TextUtils.isEmpty(str)) {
                Integer num = (Integer) this.a.get(str);
                if (num == null) {
                    this.a.put(str, 1);
                    return;
                }
                this.a.put(str, Integer.valueOf(num.intValue() + 1));
            }
        }

        public synchronized void b(String str) {
            Integer num;
            if (!TextUtils.isEmpty(str) && (num = (Integer) this.a.get(str)) != null) {
                if (num.intValue() == 1) {
                    this.a.remove(str);
                    return;
                }
                this.a.put(str, Integer.valueOf(num.intValue() - 1));
            }
        }

        public synchronized boolean c(String str) {
            if (!TextUtils.isEmpty(str)) {
                return this.a.containsKey(str);
            }
            return false;
        }

        public /* synthetic */ g(a aVar) {
            this();
        }
    }
}
