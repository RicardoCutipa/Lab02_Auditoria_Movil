package androidx.room;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.lifecycle.LiveData;
import com.google.firebase.perf.FirebasePerformance;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import o.gr3;
import o.gx;
import o.it7;
import o.mt7;
import o.qb7;
import o.vq6;
/* loaded from: classes.dex */
public class d {

    /* renamed from: o  reason: collision with root package name */
    public static final String[] f61o = {"UPDATE", FirebasePerformance.HttpMethod.DELETE, "INSERT"};
    public final String[] b;
    public Map c;
    public final RoomDatabase e;
    public volatile mt7 h;
    public final b i;
    public final gr3 j;
    public androidx.room.e l;
    public gx d = null;
    public AtomicBoolean f = new AtomicBoolean(false);
    public volatile boolean g = false;
    public final vq6 k = new vq6();
    public final Object m = new Object();
    public Runnable n = new a();
    public final HashMap a = new HashMap();

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        public final Set a() {
            HashSet hashSet = new HashSet();
            Cursor query = d.this.e.query(new qb7("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"));
            while (query.moveToNext()) {
                try {
                    hashSet.add(Integer.valueOf(query.getInt(0)));
                } catch (Throwable th) {
                    query.close();
                    throw th;
                }
            }
            query.close();
            if (!hashSet.isEmpty()) {
                d.this.h.H();
            }
            return hashSet;
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0071, code lost:
            if (r0 != null) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0073, code lost:
            r0.b();
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0090, code lost:
            if (r0 == null) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0093, code lost:
            if (r1 == null) goto L52;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0099, code lost:
            if (r1.isEmpty() != false) goto L51;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x009b, code lost:
            r0 = r5.a.k;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x009f, code lost:
            monitor-enter(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00a0, code lost:
            r2 = r5.a.k.iterator();
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00ac, code lost:
            if (r2.hasNext() == false) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00ae, code lost:
            ((androidx.room.d.C0045d) ((java.util.Map.Entry) r2.next()).getValue()).a(r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x00be, code lost:
            r1 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00c0, code lost:
            monitor-exit(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x00c3, code lost:
            throw r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x00c4, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:?, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:70:?, code lost:
            return;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r5 = this;
                androidx.room.d r0 = androidx.room.d.this
                androidx.room.RoomDatabase r0 = r0.e
                java.util.concurrent.locks.Lock r0 = r0.getCloseLock()
                r0.lock()
                r1 = 0
                androidx.room.d r2 = androidx.room.d.this     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79 java.lang.IllegalStateException -> L7b
                boolean r2 = r2.f()     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79 java.lang.IllegalStateException -> L7b
                if (r2 != 0) goto L21
                r0.unlock()
                androidx.room.d r0 = androidx.room.d.this
                o.gx r0 = r0.d
                if (r0 == 0) goto L20
                r0.b()
            L20:
                return
            L21:
                androidx.room.d r2 = androidx.room.d.this     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79 java.lang.IllegalStateException -> L7b
                java.util.concurrent.atomic.AtomicBoolean r2 = r2.f     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79 java.lang.IllegalStateException -> L7b
                r3 = 1
                r4 = 0
                boolean r2 = r2.compareAndSet(r3, r4)     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79 java.lang.IllegalStateException -> L7b
                if (r2 != 0) goto L3a
                r0.unlock()
                androidx.room.d r0 = androidx.room.d.this
                o.gx r0 = r0.d
                if (r0 == 0) goto L39
                r0.b()
            L39:
                return
            L3a:
                androidx.room.d r2 = androidx.room.d.this     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79 java.lang.IllegalStateException -> L7b
                androidx.room.RoomDatabase r2 = r2.e     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79 java.lang.IllegalStateException -> L7b
                boolean r2 = r2.inTransaction()     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79 java.lang.IllegalStateException -> L7b
                if (r2 == 0) goto L51
                r0.unlock()
                androidx.room.d r0 = androidx.room.d.this
                o.gx r0 = r0.d
                if (r0 == 0) goto L50
                r0.b()
            L50:
                return
            L51:
                androidx.room.d r2 = androidx.room.d.this     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79 java.lang.IllegalStateException -> L7b
                androidx.room.RoomDatabase r2 = r2.e     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79 java.lang.IllegalStateException -> L7b
                o.jt7 r2 = r2.getOpenHelper()     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79 java.lang.IllegalStateException -> L7b
                o.it7 r2 = r2.getWritableDatabase()     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79 java.lang.IllegalStateException -> L7b
                r2.L()     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79 java.lang.IllegalStateException -> L7b
                java.util.Set r1 = r5.a()     // Catch: java.lang.Throwable -> L7d
                r2.J()     // Catch: java.lang.Throwable -> L7d
                r2.P()     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79 java.lang.IllegalStateException -> L7b
                r0.unlock()
                androidx.room.d r0 = androidx.room.d.this
                o.gx r0 = r0.d
                if (r0 == 0) goto L93
            L73:
                r0.b()
                goto L93
            L77:
                r1 = move-exception
                goto Lc5
            L79:
                r2 = move-exception
                goto L82
            L7b:
                r2 = move-exception
                goto L82
            L7d:
                r3 = move-exception
                r2.P()     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79 java.lang.IllegalStateException -> L7b
                throw r3     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79 java.lang.IllegalStateException -> L7b
            L82:
                java.lang.String r3 = "ROOM"
                java.lang.String r4 = "Cannot run invalidation tracker. Is the db closed?"
                android.util.Log.e(r3, r4, r2)     // Catch: java.lang.Throwable -> L77
                r0.unlock()
                androidx.room.d r0 = androidx.room.d.this
                o.gx r0 = r0.d
                if (r0 == 0) goto L93
                goto L73
            L93:
                if (r1 == 0) goto Lc4
                boolean r0 = r1.isEmpty()
                if (r0 != 0) goto Lc4
                androidx.room.d r0 = androidx.room.d.this
                o.vq6 r0 = r0.k
                monitor-enter(r0)
                androidx.room.d r2 = androidx.room.d.this     // Catch: java.lang.Throwable -> Lbe
                o.vq6 r2 = r2.k     // Catch: java.lang.Throwable -> Lbe
                java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> Lbe
            La8:
                boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> Lbe
                if (r3 == 0) goto Lc0
                java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> Lbe
                java.util.Map$Entry r3 = (java.util.Map.Entry) r3     // Catch: java.lang.Throwable -> Lbe
                java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Throwable -> Lbe
                androidx.room.d$d r3 = (androidx.room.d.C0045d) r3     // Catch: java.lang.Throwable -> Lbe
                r3.a(r1)     // Catch: java.lang.Throwable -> Lbe
                goto La8
            Lbe:
                r1 = move-exception
                goto Lc2
            Lc0:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lbe
                goto Lc4
            Lc2:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lbe
                throw r1
            Lc4:
                return
            Lc5:
                r0.unlock()
                androidx.room.d r0 = androidx.room.d.this
                o.gx r0 = r0.d
                if (r0 == 0) goto Ld1
                r0.b()
            Ld1:
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.d.a.run():void");
        }
    }

    /* loaded from: classes.dex */
    public static class b {
        public final long[] a;
        public final boolean[] b;
        public final int[] c;
        public boolean d;

        public b(int i) {
            long[] jArr = new long[i];
            this.a = jArr;
            boolean[] zArr = new boolean[i];
            this.b = zArr;
            this.c = new int[i];
            Arrays.fill(jArr, 0L);
            Arrays.fill(zArr, false);
        }

        public int[] a() {
            boolean z;
            synchronized (this) {
                try {
                    if (!this.d) {
                        return null;
                    }
                    int length = this.a.length;
                    for (int i = 0; i < length; i++) {
                        int i2 = 1;
                        if (this.a[i] > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        boolean[] zArr = this.b;
                        if (z != zArr[i]) {
                            int[] iArr = this.c;
                            if (!z) {
                                i2 = 2;
                            }
                            iArr[i] = i2;
                        } else {
                            this.c[i] = 0;
                        }
                        zArr[i] = z;
                    }
                    this.d = false;
                    return (int[]) this.c.clone();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public boolean b(int... iArr) {
            boolean z;
            synchronized (this) {
                try {
                    z = false;
                    for (int i : iArr) {
                        long[] jArr = this.a;
                        long j = jArr[i];
                        jArr[i] = 1 + j;
                        if (j == 0) {
                            z = true;
                            this.d = true;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z;
        }

        public boolean c(int... iArr) {
            boolean z;
            synchronized (this) {
                try {
                    z = false;
                    for (int i : iArr) {
                        long[] jArr = this.a;
                        long j = jArr[i];
                        jArr[i] = j - 1;
                        if (j == 1) {
                            z = true;
                            this.d = true;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z;
        }

        public void d() {
            synchronized (this) {
                Arrays.fill(this.b, false);
                this.d = true;
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class c {
        public final String[] a;

        public c(String[] strArr) {
            this.a = (String[]) Arrays.copyOf(strArr, strArr.length);
        }

        public boolean a() {
            return false;
        }

        public abstract void b(Set set);
    }

    /* renamed from: androidx.room.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0045d {
        public final int[] a;
        public final String[] b;
        public final c c;
        public final Set d;

        public C0045d(c cVar, int[] iArr, String[] strArr) {
            this.c = cVar;
            this.a = iArr;
            this.b = strArr;
            if (iArr.length == 1) {
                HashSet hashSet = new HashSet();
                hashSet.add(strArr[0]);
                this.d = Collections.unmodifiableSet(hashSet);
                return;
            }
            this.d = null;
        }

        public void a(Set set) {
            int length = this.a.length;
            Set set2 = null;
            for (int i = 0; i < length; i++) {
                if (set.contains(Integer.valueOf(this.a[i]))) {
                    if (length == 1) {
                        set2 = this.d;
                    } else {
                        if (set2 == null) {
                            set2 = new HashSet(length);
                        }
                        set2.add(this.b[i]);
                    }
                }
            }
            if (set2 != null) {
                this.c.b(set2);
            }
        }

        public void b(String[] strArr) {
            Set set = null;
            if (this.b.length == 1) {
                int length = strArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    } else if (strArr[i].equalsIgnoreCase(this.b[0])) {
                        set = this.d;
                        break;
                    } else {
                        i++;
                    }
                }
            } else {
                HashSet hashSet = new HashSet();
                for (String str : strArr) {
                    String[] strArr2 = this.b;
                    int length2 = strArr2.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length2) {
                            String str2 = strArr2[i2];
                            if (str2.equalsIgnoreCase(str)) {
                                hashSet.add(str2);
                                break;
                            }
                            i2++;
                        }
                    }
                }
                if (hashSet.size() > 0) {
                    set = hashSet;
                }
            }
            if (set != null) {
                this.c.b(set);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class e extends c {
        public final d b;
        public final WeakReference c;

        public e(d dVar, c cVar) {
            super(cVar.a);
            this.b = dVar;
            this.c = new WeakReference(cVar);
        }

        @Override // androidx.room.d.c
        public void b(Set set) {
            c cVar = (c) this.c.get();
            if (cVar == null) {
                this.b.k(this);
            } else {
                cVar.b(set);
            }
        }
    }

    public d(RoomDatabase roomDatabase, Map map, Map map2, String... strArr) {
        this.e = roomDatabase;
        this.i = new b(strArr.length);
        this.c = map2;
        this.j = new gr3(roomDatabase);
        int length = strArr.length;
        this.b = new String[length];
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            Locale locale = Locale.US;
            String lowerCase = str.toLowerCase(locale);
            this.a.put(lowerCase, Integer.valueOf(i));
            String str2 = (String) map.get(strArr[i]);
            if (str2 != null) {
                this.b[i] = str2.toLowerCase(locale);
            } else {
                this.b[i] = lowerCase;
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            Locale locale2 = Locale.US;
            String lowerCase2 = ((String) entry.getValue()).toLowerCase(locale2);
            if (this.a.containsKey(lowerCase2)) {
                String lowerCase3 = ((String) entry.getKey()).toLowerCase(locale2);
                HashMap hashMap = this.a;
                hashMap.put(lowerCase3, (Integer) hashMap.get(lowerCase2));
            }
        }
    }

    public static void c(StringBuilder sb, String str, String str2) {
        sb.append("`");
        sb.append("room_table_modification_trigger_");
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        sb.append("`");
    }

    public static void d(it7 it7Var) {
        if (it7Var.t0()) {
            it7Var.L();
        } else {
            it7Var.B();
        }
    }

    public void a(c cVar) {
        C0045d c0045d;
        String[] l = l(cVar.a);
        int[] iArr = new int[l.length];
        int length = l.length;
        for (int i = 0; i < length; i++) {
            Integer num = (Integer) this.a.get(l[i].toLowerCase(Locale.US));
            if (num != null) {
                iArr[i] = num.intValue();
            } else {
                throw new IllegalArgumentException("There is no table with name " + l[i]);
            }
        }
        C0045d c0045d2 = new C0045d(cVar, iArr, l);
        synchronized (this.k) {
            c0045d = (C0045d) this.k.f(cVar, c0045d2);
        }
        if (c0045d == null && this.i.b(iArr)) {
            r();
        }
    }

    public void b(c cVar) {
        a(new e(this, cVar));
    }

    public LiveData e(String[] strArr, boolean z, Callable callable) {
        return this.j.a(t(strArr), z, callable);
    }

    public boolean f() {
        if (!this.e.isOpen()) {
            return false;
        }
        if (!this.g) {
            this.e.getOpenHelper().getWritableDatabase();
        }
        if (!this.g) {
            Log.e("ROOM", "database is not initialized even though it is open");
            return false;
        }
        return true;
    }

    public void g(it7 it7Var) {
        synchronized (this) {
            try {
                if (this.g) {
                    Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                    return;
                }
                it7Var.G("PRAGMA temp_store = MEMORY;");
                it7Var.G("PRAGMA recursive_triggers='ON';");
                it7Var.G("CREATE TEMP TABLE room_table_modification_log(table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                s(it7Var);
                this.h = it7Var.b0("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1 ");
                this.g = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void h(String... strArr) {
        synchronized (this.k) {
            try {
                Iterator it2 = this.k.iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (!((c) entry.getKey()).a()) {
                        ((C0045d) entry.getValue()).b(strArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void i() {
        synchronized (this) {
            this.g = false;
            this.i.d();
        }
    }

    public void j() {
        if (this.f.compareAndSet(false, true)) {
            gx gxVar = this.d;
            if (gxVar != null) {
                gxVar.e();
            }
            this.e.getQueryExecutor().execute(this.n);
        }
    }

    public void k(c cVar) {
        C0045d c0045d;
        synchronized (this.k) {
            c0045d = (C0045d) this.k.g(cVar);
        }
        if (c0045d != null && this.i.c(c0045d.a)) {
            r();
        }
    }

    public final String[] l(String[] strArr) {
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (this.c.containsKey(lowerCase)) {
                hashSet.addAll((Collection) this.c.get(lowerCase));
            } else {
                hashSet.add(str);
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    public void m(gx gxVar) {
        this.d = gxVar;
        gxVar.h(new Runnable() { // from class: o.hr3
            @Override // java.lang.Runnable
            public final void run() {
                androidx.room.d.this.i();
            }
        });
    }

    public void n(Context context, String str, Intent intent) {
        this.l = new androidx.room.e(context, str, intent, this, this.e.getQueryExecutor());
    }

    public final void o(it7 it7Var, int i) {
        String[] strArr;
        it7Var.G("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i + ", 0)");
        String str = this.b[i];
        StringBuilder sb = new StringBuilder();
        for (String str2 : f61o) {
            sb.setLength(0);
            sb.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
            c(sb, str, str2);
            sb.append(" AFTER ");
            sb.append(str2);
            sb.append(" ON `");
            sb.append(str);
            sb.append("` BEGIN UPDATE ");
            sb.append("room_table_modification_log");
            sb.append(" SET ");
            sb.append("invalidated");
            sb.append(" = 1");
            sb.append(" WHERE ");
            sb.append("table_id");
            sb.append(" = ");
            sb.append(i);
            sb.append(" AND ");
            sb.append("invalidated");
            sb.append(" = 0");
            sb.append("; END");
            it7Var.G(sb.toString());
        }
    }

    public void p() {
        androidx.room.e eVar = this.l;
        if (eVar != null) {
            eVar.a();
            this.l = null;
        }
    }

    public final void q(it7 it7Var, int i) {
        String[] strArr;
        String str = this.b[i];
        StringBuilder sb = new StringBuilder();
        for (String str2 : f61o) {
            sb.setLength(0);
            sb.append("DROP TRIGGER IF EXISTS ");
            c(sb, str, str2);
            it7Var.G(sb.toString());
        }
    }

    public void r() {
        if (!this.e.isOpen()) {
            return;
        }
        s(this.e.getOpenHelper().getWritableDatabase());
    }

    public void s(it7 it7Var) {
        if (it7Var.m0()) {
            return;
        }
        try {
            Lock closeLock = this.e.getCloseLock();
            closeLock.lock();
            try {
                synchronized (this.m) {
                    int[] a2 = this.i.a();
                    if (a2 == null) {
                        return;
                    }
                    int length = a2.length;
                    d(it7Var);
                    for (int i = 0; i < length; i++) {
                        try {
                            int i2 = a2[i];
                            if (i2 != 1) {
                                if (i2 == 2) {
                                    q(it7Var, i);
                                }
                            } else {
                                o(it7Var, i);
                            }
                        } catch (Throwable th) {
                            it7Var.P();
                            throw th;
                        }
                    }
                    it7Var.J();
                    it7Var.P();
                }
            } finally {
                closeLock.unlock();
            }
        } catch (SQLiteException | IllegalStateException e2) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e2);
        }
    }

    public final String[] t(String[] strArr) {
        String[] l = l(strArr);
        for (String str : l) {
            if (!this.a.containsKey(str.toLowerCase(Locale.US))) {
                throw new IllegalArgumentException("There is no table with name " + str);
            }
        }
        return l;
    }
}
