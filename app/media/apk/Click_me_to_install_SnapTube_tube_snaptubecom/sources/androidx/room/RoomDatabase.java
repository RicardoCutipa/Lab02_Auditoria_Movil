package androidx.room;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.room.RoomDatabase;
import java.io.File;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import o.at;
import o.dj1;
import o.et7;
import o.gx;
import o.it7;
import o.j58;
import o.jt7;
import o.lt7;
import o.mt7;
import o.p78;
import o.qb7;
import o.rx;
import o.ts4;
import o.tv2;
import o.ug7;
import o.vo6;
import o.vx;
import o.yt2;
/* loaded from: classes.dex */
public abstract class RoomDatabase {
    private static final String DB_IMPL_SUFFIX = "_Impl";
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final int MAX_BIND_PARAMETER_CNT = 999;
    private boolean mAllowMainThreadQueries;
    @Nullable
    private gx mAutoCloser;
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Deprecated
    protected List<b> mCallbacks;
    @Deprecated
    protected volatile it7 mDatabase;
    private jt7 mOpenHelper;
    private Executor mQueryExecutor;
    private Executor mTransactionExecutor;
    boolean mWriteAheadLoggingEnabled;
    private final ReentrantReadWriteLock mCloseLock = new ReentrantReadWriteLock();
    private final ThreadLocal<Integer> mSuspendingTransactionId = new ThreadLocal<>();
    private final Map<String, Object> mBackingFieldMap = Collections.synchronizedMap(new HashMap());
    private final androidx.room.d mInvalidationTracker = createInvalidationTracker();
    private final Map<Class<?>, Object> mTypeConverters = new HashMap();
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected Map<Class<Object>, Object> mAutoMigrationSpecs = new HashMap();

    /* loaded from: classes.dex */
    public enum JournalMode {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        public static boolean a(ActivityManager activityManager) {
            return et7.b(activityManager);
        }

        public JournalMode resolve(Context context) {
            if (this != AUTOMATIC) {
                return this;
            }
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null && !a(activityManager)) {
                return WRITE_AHEAD_LOGGING;
            }
            return TRUNCATE;
        }
    }

    /* loaded from: classes.dex */
    public static class a {
        public final Class a;
        public final String b;
        public final Context c;
        public ArrayList d;
        public d e;
        public List f;
        public List g;
        public Executor h;
        public Executor i;
        public jt7.c j;
        public boolean k;
        public Intent m;

        /* renamed from: o  reason: collision with root package name */
        public boolean f59o;
        public TimeUnit q;
        public Set s;
        public Set t;
        public String u;
        public File v;
        public Callable w;
        public long p = -1;
        public JournalMode l = JournalMode.AUTOMATIC;
        public boolean n = true;
        public final c r = new c();

        public a(Context context, Class cls, String str) {
            this.c = context;
            this.a = cls;
            this.b = str;
        }

        public a a(b bVar) {
            if (this.d == null) {
                this.d = new ArrayList();
            }
            this.d.add(bVar);
            return this;
        }

        public a b(ts4... ts4VarArr) {
            if (this.t == null) {
                this.t = new HashSet();
            }
            for (ts4 ts4Var : ts4VarArr) {
                this.t.add(Integer.valueOf(ts4Var.a));
                this.t.add(Integer.valueOf(ts4Var.b));
            }
            this.r.b(ts4VarArr);
            return this;
        }

        public a c() {
            this.k = true;
            return this;
        }

        public RoomDatabase d() {
            Executor executor;
            int i;
            int i2;
            vo6 vo6Var;
            if (this.c != null) {
                if (this.a != null) {
                    Executor executor2 = this.h;
                    if (executor2 == null && this.i == null) {
                        Executor g = at.g();
                        this.i = g;
                        this.h = g;
                    } else if (executor2 != null && this.i == null) {
                        this.i = executor2;
                    } else if (executor2 == null && (executor = this.i) != null) {
                        this.h = executor;
                    }
                    Set<Integer> set = this.t;
                    if (set != null && this.s != null) {
                        for (Integer num : set) {
                            if (this.s.contains(num)) {
                                throw new IllegalArgumentException("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: " + num);
                            }
                        }
                    }
                    vx vxVar = this.j;
                    if (vxVar == null) {
                        vxVar = new yt2();
                    }
                    long j = this.p;
                    if (j > 0) {
                        if (this.b != null) {
                            vxVar = new vx(vxVar, new gx(j, this.q, this.i));
                        } else {
                            throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
                        }
                    }
                    String str = this.u;
                    if (str == null && this.v == null && this.w == null) {
                        vo6Var = vxVar;
                    } else if (this.b != null) {
                        int i3 = 0;
                        if (str == null) {
                            i = 0;
                        } else {
                            i = 1;
                        }
                        File file = this.v;
                        if (file == null) {
                            i2 = 0;
                        } else {
                            i2 = 1;
                        }
                        int i4 = i + i2;
                        Callable callable = this.w;
                        if (callable != null) {
                            i3 = 1;
                        }
                        if (i4 + i3 == 1) {
                            vo6Var = new vo6(str, file, callable, vxVar);
                        } else {
                            throw new IllegalArgumentException("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.");
                        }
                    } else {
                        throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                    }
                    Context context = this.c;
                    androidx.room.a aVar = new androidx.room.a(context, this.b, vo6Var, this.r, this.d, this.k, this.l.resolve(context), this.h, this.i, this.m, this.n, this.f59o, this.s, this.u, this.v, this.w, this.e, this.f, this.g);
                    RoomDatabase roomDatabase = (RoomDatabase) f.b(this.a, RoomDatabase.DB_IMPL_SUFFIX);
                    roomDatabase.init(aVar);
                    return roomDatabase;
                }
                throw new IllegalArgumentException("Must provide an abstract class that extends RoomDatabase");
            }
            throw new IllegalArgumentException("Cannot provide null context for the database.");
        }

        public a e() {
            this.n = false;
            this.f59o = true;
            return this;
        }

        public a f() {
            this.n = true;
            this.f59o = true;
            return this;
        }

        public a g(jt7.c cVar) {
            this.j = cVar;
            return this;
        }

        public a h(Executor executor) {
            this.h = executor;
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static class c {
        public HashMap a = new HashMap();

        public final void a(ts4 ts4Var) {
            int i = ts4Var.a;
            int i2 = ts4Var.b;
            TreeMap treeMap = (TreeMap) this.a.get(Integer.valueOf(i));
            if (treeMap == null) {
                treeMap = new TreeMap();
                this.a.put(Integer.valueOf(i), treeMap);
            }
            ts4 ts4Var2 = (ts4) treeMap.get(Integer.valueOf(i2));
            if (ts4Var2 != null) {
                Log.w("ROOM", "Overriding migration " + ts4Var2 + " with " + ts4Var);
            }
            treeMap.put(Integer.valueOf(i2), ts4Var);
        }

        public void b(ts4... ts4VarArr) {
            for (ts4 ts4Var : ts4VarArr) {
                a(ts4Var);
            }
        }

        public List c(int i, int i2) {
            boolean z;
            if (i == i2) {
                return Collections.emptyList();
            }
            if (i2 > i) {
                z = true;
            } else {
                z = false;
            }
            return d(new ArrayList(), z, i, i2);
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x0054, code lost:
            return r6;
         */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0016 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.util.List d(java.util.List r6, boolean r7, int r8, int r9) {
            /*
                r5 = this;
            L0:
                if (r7 == 0) goto L5
                if (r8 >= r9) goto L54
                goto L7
            L5:
                if (r8 <= r9) goto L54
            L7:
                java.util.HashMap r0 = r5.a
                java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
                java.lang.Object r0 = r0.get(r1)
                java.util.TreeMap r0 = (java.util.TreeMap) r0
                r1 = 0
                if (r0 != 0) goto L17
                return r1
            L17:
                if (r7 == 0) goto L1e
                java.util.NavigableSet r2 = r0.descendingKeySet()
                goto L22
            L1e:
                java.util.Set r2 = r0.keySet()
            L22:
                java.util.Iterator r2 = r2.iterator()
            L26:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto L4c
                java.lang.Object r3 = r2.next()
                java.lang.Integer r3 = (java.lang.Integer) r3
                int r4 = r3.intValue()
                if (r7 == 0) goto L3d
                if (r4 > r9) goto L26
                if (r4 <= r8) goto L26
                goto L41
            L3d:
                if (r4 < r9) goto L26
                if (r4 >= r8) goto L26
            L41:
                java.lang.Object r8 = r0.get(r3)
                o.ts4 r8 = (o.ts4) r8
                r6.add(r8)
                r8 = 1
                goto L4f
            L4c:
                r0 = 0
                r4 = r8
                r8 = 0
            L4f:
                if (r8 != 0) goto L52
                return r1
            L52:
                r8 = r4
                goto L0
            L54:
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.RoomDatabase.c.d(java.util.List, boolean, int, int):java.util.List");
        }

        public Map e() {
            return Collections.unmodifiableMap(this.a);
        }
    }

    public static boolean e() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return true;
        }
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void assertNotMainThread() {
        if (this.mAllowMainThreadQueries || !e()) {
            return;
        }
        throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void assertNotSuspendingTransaction() {
        if (!inTransaction() && this.mSuspendingTransactionId.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    @Deprecated
    public void beginTransaction() {
        assertNotMainThread();
        gx gxVar = this.mAutoCloser;
        if (gxVar == null) {
            c();
        } else {
            gxVar.c(new tv2() { // from class: o.rl6
                @Override // o.tv2
                public final Object apply(Object obj) {
                    Object f;
                    f = RoomDatabase.this.f((it7) obj);
                    return f;
                }
            });
        }
    }

    public final void c() {
        assertNotMainThread();
        it7 writableDatabase = this.mOpenHelper.getWritableDatabase();
        this.mInvalidationTracker.s(writableDatabase);
        if (writableDatabase.t0()) {
            writableDatabase.L();
        } else {
            writableDatabase.B();
        }
    }

    @WorkerThread
    public abstract void clearAllTables();

    public void close() {
        if (isOpen()) {
            ReentrantReadWriteLock.WriteLock writeLock = this.mCloseLock.writeLock();
            writeLock.lock();
            try {
                this.mInvalidationTracker.p();
                this.mOpenHelper.close();
            } finally {
                writeLock.unlock();
            }
        }
    }

    public mt7 compileStatement(@NonNull String str) {
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return this.mOpenHelper.getWritableDatabase().b0(str);
    }

    @NonNull
    public abstract androidx.room.d createInvalidationTracker();

    @NonNull
    public abstract jt7 createOpenHelper(androidx.room.a aVar);

    public final void d() {
        this.mOpenHelper.getWritableDatabase().P();
        if (!inTransaction()) {
            this.mInvalidationTracker.j();
        }
    }

    @Deprecated
    public void endTransaction() {
        gx gxVar = this.mAutoCloser;
        if (gxVar == null) {
            d();
        } else {
            gxVar.c(new tv2() { // from class: o.ql6
                @Override // o.tv2
                public final Object apply(Object obj) {
                    Object g;
                    g = RoomDatabase.this.g((it7) obj);
                    return g;
                }
            });
        }
    }

    public final /* synthetic */ Object f(it7 it7Var) {
        c();
        return null;
    }

    public final /* synthetic */ Object g(it7 it7Var) {
        d();
        return null;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public List<ts4> getAutoMigrations(@NonNull Map<Class<Object>, Object> map) {
        return Collections.emptyList();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Map<String, Object> getBackingFieldMap() {
        return this.mBackingFieldMap;
    }

    public Lock getCloseLock() {
        return this.mCloseLock.readLock();
    }

    @NonNull
    public androidx.room.d getInvalidationTracker() {
        return this.mInvalidationTracker;
    }

    @NonNull
    public jt7 getOpenHelper() {
        return this.mOpenHelper;
    }

    @NonNull
    public Executor getQueryExecutor() {
        return this.mQueryExecutor;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Set<Class<Object>> getRequiredAutoMigrationSpecs() {
        return Collections.emptySet();
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        return Collections.emptyMap();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public ThreadLocal<Integer> getSuspendingTransactionId() {
        return this.mSuspendingTransactionId;
    }

    @NonNull
    public Executor getTransactionExecutor() {
        return this.mTransactionExecutor;
    }

    @Nullable
    public <T> T getTypeConverter(@NonNull Class<T> cls) {
        return (T) this.mTypeConverters.get(cls);
    }

    public final Object h(Class cls, jt7 jt7Var) {
        if (cls.isInstance(jt7Var)) {
            return jt7Var;
        }
        if (jt7Var instanceof dj1) {
            return h(cls, ((dj1) jt7Var).getDelegate());
        }
        return null;
    }

    public boolean inTransaction() {
        return this.mOpenHelper.getWritableDatabase().m0();
    }

    @CallSuper
    public void init(@NonNull androidx.room.a aVar) {
        boolean z = false;
        this.mOpenHelper = createOpenHelper(aVar);
        Set<Class<Object>> requiredAutoMigrationSpecs = getRequiredAutoMigrationSpecs();
        BitSet bitSet = new BitSet();
        for (Class<Object> cls : requiredAutoMigrationSpecs) {
            int size = aVar.h.size() - 1;
            while (true) {
                if (size >= 0) {
                    if (cls.isAssignableFrom(aVar.h.get(size).getClass())) {
                        bitSet.set(size);
                        break;
                    }
                    size--;
                } else {
                    size = -1;
                    break;
                }
            }
            if (size >= 0) {
                Map<Class<Object>, Object> map = this.mAutoMigrationSpecs;
                j58.a(aVar.h.get(size));
                map.put(cls, null);
            } else {
                throw new IllegalArgumentException("A required auto migration spec (" + cls.getCanonicalName() + ") is missing in the database configuration.");
            }
        }
        for (int size2 = aVar.h.size() - 1; size2 >= 0; size2--) {
            if (!bitSet.get(size2)) {
                throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
            }
        }
        for (ts4 ts4Var : getAutoMigrations(this.mAutoMigrationSpecs)) {
            if (!aVar.d.e().containsKey(Integer.valueOf(ts4Var.a))) {
                aVar.d.b(ts4Var);
            }
        }
        j jVar = (j) h(j.class, this.mOpenHelper);
        if (jVar != null) {
            jVar.d(aVar);
        }
        rx rxVar = (rx) h(rx.class, this.mOpenHelper);
        if (rxVar != null) {
            gx a2 = rxVar.a();
            this.mAutoCloser = a2;
            this.mInvalidationTracker.m(a2);
        }
        if (aVar.j == JournalMode.WRITE_AHEAD_LOGGING) {
            z = true;
        }
        this.mOpenHelper.setWriteAheadLoggingEnabled(z);
        this.mCallbacks = aVar.e;
        this.mQueryExecutor = aVar.k;
        this.mTransactionExecutor = new p78(aVar.l);
        this.mAllowMainThreadQueries = aVar.i;
        this.mWriteAheadLoggingEnabled = z;
        Intent intent = aVar.n;
        if (intent != null) {
            this.mInvalidationTracker.n(aVar.b, aVar.c, intent);
        }
        Map<Class<?>, List<Class<?>>> requiredTypeConverters = getRequiredTypeConverters();
        BitSet bitSet2 = new BitSet();
        for (Map.Entry<Class<?>, List<Class<?>>> entry : requiredTypeConverters.entrySet()) {
            Class<?> key = entry.getKey();
            for (Class<?> cls2 : entry.getValue()) {
                int size3 = aVar.g.size() - 1;
                while (true) {
                    if (size3 >= 0) {
                        if (cls2.isAssignableFrom(aVar.g.get(size3).getClass())) {
                            bitSet2.set(size3);
                            break;
                        }
                        size3--;
                    } else {
                        size3 = -1;
                        break;
                    }
                }
                if (size3 >= 0) {
                    this.mTypeConverters.put(cls2, aVar.g.get(size3));
                } else {
                    throw new IllegalArgumentException("A required type converter (" + cls2 + ") for " + key.getCanonicalName() + " is missing in the database configuration.");
                }
            }
        }
        for (int size4 = aVar.g.size() - 1; size4 >= 0; size4--) {
            if (!bitSet2.get(size4)) {
                throw new IllegalArgumentException("Unexpected type converter " + aVar.g.get(size4) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
            }
        }
    }

    public void internalInitInvalidationTracker(@NonNull it7 it7Var) {
        this.mInvalidationTracker.g(it7Var);
    }

    public boolean isOpen() {
        gx gxVar = this.mAutoCloser;
        if (gxVar != null) {
            return gxVar.g();
        }
        it7 it7Var = this.mDatabase;
        if (it7Var != null && it7Var.isOpen()) {
            return true;
        }
        return false;
    }

    @NonNull
    public Cursor query(@NonNull String str, @Nullable Object[] objArr) {
        return this.mOpenHelper.getWritableDatabase().M(new qb7(str, objArr));
    }

    public void runInTransaction(@NonNull Runnable runnable) {
        beginTransaction();
        try {
            runnable.run();
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    @Deprecated
    public void setTransactionSuccessful() {
        this.mOpenHelper.getWritableDatabase().J();
    }

    @NonNull
    public Cursor query(@NonNull lt7 lt7Var) {
        return query(lt7Var, (CancellationSignal) null);
    }

    @NonNull
    public Cursor query(@NonNull lt7 lt7Var, @Nullable CancellationSignal cancellationSignal) {
        assertNotMainThread();
        assertNotSuspendingTransaction();
        if (cancellationSignal != null) {
            return this.mOpenHelper.getWritableDatabase().a0(lt7Var, cancellationSignal);
        }
        return this.mOpenHelper.getWritableDatabase().M(lt7Var);
    }

    public <V> V runInTransaction(@NonNull Callable<V> callable) {
        beginTransaction();
        try {
            try {
                V call = callable.call();
                setTransactionSuccessful();
                return call;
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e2) {
                ug7.a(e2);
                endTransaction();
                return null;
            }
        } finally {
            endTransaction();
        }
    }

    /* loaded from: classes.dex */
    public static abstract class b {
        public void a(it7 it7Var) {
        }

        public void b(it7 it7Var) {
        }

        public void c(it7 it7Var) {
        }
    }

    /* loaded from: classes.dex */
    public static abstract class d {
        public void a(it7 it7Var) {
        }
    }
}
