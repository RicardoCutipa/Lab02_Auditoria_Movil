package p;

import android.annotation.SuppressLint;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import c.c;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
/* compiled from: InvalidationTracker.java */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: j  reason: collision with root package name */
    public static final String[] f3349j = {"UPDATE", "DELETE", "INSERT"};

    /* renamed from: b  reason: collision with root package name */
    public final String[] f3351b;

    /* renamed from: c  reason: collision with root package name */
    public final h f3352c;

    /* renamed from: f  reason: collision with root package name */
    public volatile t.e f3354f;

    /* renamed from: g  reason: collision with root package name */
    public b f3355g;

    /* renamed from: d  reason: collision with root package name */
    public AtomicBoolean f3353d = new AtomicBoolean(false);
    public volatile boolean e = false;
    @SuppressLint({"RestrictedApi"})

    /* renamed from: h  reason: collision with root package name */
    public final c.c<c, d> f3356h = new c.c<>();

    /* renamed from: i  reason: collision with root package name */
    public a f3357i = new a();

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<String, Integer> f3350a = new HashMap<>();

    /* compiled from: InvalidationTracker.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        public final HashSet a() {
            HashSet hashSet = new HashSet();
            Cursor g6 = g.this.f3352c.g(new s.a("SELECT * FROM room_table_modification_log WHERE invalidated = 1;", (Date) null));
            while (g6.moveToNext()) {
                try {
                    hashSet.add(Integer.valueOf(g6.getInt(0)));
                } catch (Throwable th) {
                    g6.close();
                    throw th;
                }
            }
            g6.close();
            if (!hashSet.isEmpty()) {
                g.this.f3354f.H();
            }
            return hashSet;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ReentrantReadWriteLock.ReadLock readLock = g.this.f3352c.f3369h.readLock();
            HashSet hashSet = null;
            try {
                readLock.lock();
            } catch (SQLiteException | IllegalStateException unused) {
            } catch (Throwable th) {
                readLock.unlock();
                throw th;
            }
            if (!g.this.a()) {
                readLock.unlock();
            } else if (!g.this.f3353d.compareAndSet(true, false)) {
                readLock.unlock();
            } else if (((t.a) g.this.f3352c.f3365c.B()).f4423a.inTransaction()) {
                readLock.unlock();
            } else {
                h hVar = g.this.f3352c;
                if (hVar.f3367f) {
                    t.a aVar = (t.a) hVar.f3365c.B();
                    aVar.a();
                    hashSet = a();
                    aVar.H();
                    aVar.m();
                } else {
                    hashSet = a();
                }
                readLock.unlock();
                if (hashSet != null && !hashSet.isEmpty()) {
                    synchronized (g.this.f3356h) {
                        c.e eVar = (c.e) g.this.f3356h.iterator();
                        if (eVar.hasNext()) {
                            ((d) ((Map.Entry) eVar.next()).getValue()).getClass();
                            throw null;
                        }
                    }
                }
            }
        }
    }

    /* compiled from: InvalidationTracker.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final long[] f3359a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean[] f3360b;

        /* renamed from: c  reason: collision with root package name */
        public final int[] f3361c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f3362d;
        public boolean e;

        public b(int i6) {
            long[] jArr = new long[i6];
            this.f3359a = jArr;
            boolean[] zArr = new boolean[i6];
            this.f3360b = zArr;
            this.f3361c = new int[i6];
            Arrays.fill(jArr, 0L);
            Arrays.fill(zArr, false);
        }

        public final int[] a() {
            boolean z5;
            synchronized (this) {
                if (this.f3362d && !this.e) {
                    int length = this.f3359a.length;
                    int i6 = 0;
                    while (true) {
                        int i7 = 1;
                        if (i6 < length) {
                            if (this.f3359a[i6] > 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            boolean[] zArr = this.f3360b;
                            if (z5 != zArr[i6]) {
                                int[] iArr = this.f3361c;
                                if (!z5) {
                                    i7 = 2;
                                }
                                iArr[i6] = i7;
                            } else {
                                this.f3361c[i6] = 0;
                            }
                            zArr[i6] = z5;
                            i6++;
                        } else {
                            this.e = true;
                            this.f3362d = false;
                            return this.f3361c;
                        }
                    }
                }
                return null;
            }
        }
    }

    /* compiled from: InvalidationTracker.java */
    /* loaded from: classes.dex */
    public static abstract class c {
        public abstract void a(Set<String> set);
    }

    /* compiled from: InvalidationTracker.java */
    /* loaded from: classes.dex */
    public static class d {
    }

    public g(h hVar, HashMap hashMap, HashMap hashMap2, String... strArr) {
        this.f3352c = hVar;
        this.f3355g = new b(strArr.length);
        Collections.newSetFromMap(new IdentityHashMap());
        int length = strArr.length;
        this.f3351b = new String[length];
        for (int i6 = 0; i6 < length; i6++) {
            String str = strArr[i6];
            Locale locale = Locale.US;
            String lowerCase = str.toLowerCase(locale);
            this.f3350a.put(lowerCase, Integer.valueOf(i6));
            String str2 = (String) hashMap.get(strArr[i6]);
            if (str2 != null) {
                this.f3351b[i6] = str2.toLowerCase(locale);
            } else {
                this.f3351b[i6] = lowerCase;
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            Locale locale2 = Locale.US;
            String lowerCase2 = ((String) entry.getValue()).toLowerCase(locale2);
            if (this.f3350a.containsKey(lowerCase2)) {
                String lowerCase3 = ((String) entry.getKey()).toLowerCase(locale2);
                HashMap<String, Integer> hashMap3 = this.f3350a;
                hashMap3.put(lowerCase3, hashMap3.get(lowerCase2));
            }
        }
    }

    public final boolean a() {
        boolean z5;
        s.b bVar = this.f3352c.f3363a;
        if (bVar != null && ((t.a) bVar).f4423a.isOpen()) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5) {
            return false;
        }
        if (!this.e) {
            this.f3352c.f3365c.B();
        }
        if (this.e) {
            return true;
        }
        return false;
    }

    public final void b(s.b bVar, int i6) {
        t.a aVar = (t.a) bVar;
        aVar.u("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i6 + ", 0)");
        String str = this.f3351b[i6];
        StringBuilder sb = new StringBuilder();
        String[] strArr = f3349j;
        for (int i7 = 0; i7 < 3; i7++) {
            String str2 = strArr[i7];
            sb.setLength(0);
            sb.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
            sb.append("`");
            sb.append("room_table_modification_trigger_");
            sb.append(str);
            sb.append("_");
            sb.append(str2);
            sb.append("`");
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
            sb.append(i6);
            sb.append(" AND ");
            sb.append("invalidated");
            sb.append(" = 0");
            sb.append("; END");
            aVar.u(sb.toString());
        }
    }

    public final void c(s.b bVar) {
        t.a aVar = (t.a) bVar;
        if (aVar.f4423a.inTransaction()) {
            return;
        }
        while (true) {
            try {
                ReentrantReadWriteLock.ReadLock readLock = this.f3352c.f3369h.readLock();
                readLock.lock();
                int[] a6 = this.f3355g.a();
                if (a6 == null) {
                    readLock.unlock();
                    return;
                }
                int length = a6.length;
                aVar.a();
                for (int i6 = 0; i6 < length; i6++) {
                    int i7 = a6[i6];
                    if (i7 != 1) {
                        if (i7 == 2) {
                            String str = this.f3351b[i6];
                            StringBuilder sb = new StringBuilder();
                            String[] strArr = f3349j;
                            for (int i8 = 0; i8 < 3; i8++) {
                                String str2 = strArr[i8];
                                sb.setLength(0);
                                sb.append("DROP TRIGGER IF EXISTS ");
                                sb.append("`");
                                sb.append("room_table_modification_trigger_");
                                sb.append(str);
                                sb.append("_");
                                sb.append(str2);
                                sb.append("`");
                                aVar.u(sb.toString());
                            }
                        }
                    } else {
                        b(aVar, i6);
                    }
                }
                aVar.H();
                aVar.m();
                b bVar2 = this.f3355g;
                synchronized (bVar2) {
                    bVar2.e = false;
                }
                readLock.unlock();
            } catch (SQLiteException | IllegalStateException unused) {
                return;
            }
        }
    }
}
