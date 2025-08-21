package s0;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import j2.g0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import t0.b;
/* compiled from: SQLiteEventStore.java */
/* loaded from: classes.dex */
public final class i implements c, t0.b {
    public static final l0.b e = new l0.b("proto");

    /* renamed from: a  reason: collision with root package name */
    public final n f4347a;

    /* renamed from: b  reason: collision with root package name */
    public final u0.a f4348b;

    /* renamed from: c  reason: collision with root package name */
    public final u0.a f4349c;

    /* renamed from: d  reason: collision with root package name */
    public final d f4350d;

    /* compiled from: SQLiteEventStore.java */
    /* loaded from: classes.dex */
    public interface a<T, U> {
        U apply(T t6);
    }

    /* compiled from: SQLiteEventStore.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final String f4351a;

        /* renamed from: b  reason: collision with root package name */
        public final String f4352b;

        public b(String str, String str2) {
            this.f4351a = str;
            this.f4352b = str2;
        }
    }

    public i(u0.a aVar, u0.a aVar2, d dVar, n nVar) {
        this.f4347a = nVar;
        this.f4348b = aVar;
        this.f4349c = aVar2;
        this.f4350d = dVar;
    }

    public static String G(Iterable<e> iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator<e> it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(it.next().b());
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static <T> T H(Cursor cursor, a<Cursor, T> aVar) {
        try {
            return aVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public static Long u(SQLiteDatabase sQLiteDatabase, o0.j jVar) {
        Long valueOf;
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(jVar.b(), String.valueOf(v0.a.a(jVar.d()))));
        if (jVar.c() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(jVar.c(), 0));
        }
        Cursor query = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            if (!query.moveToNext()) {
                valueOf = null;
            } else {
                valueOf = Long.valueOf(query.getLong(0));
            }
            return valueOf;
        } finally {
            query.close();
        }
    }

    public final <T> T F(a<SQLiteDatabase, T> aVar) {
        SQLiteDatabase m6 = m();
        m6.beginTransaction();
        try {
            T apply = aVar.apply(m6);
            m6.setTransactionSuccessful();
            return apply;
        } finally {
            m6.endTransaction();
        }
    }

    @Override // t0.b
    public final <T> T a(b.a<T> aVar) {
        SQLiteDatabase m6 = m();
        long a6 = this.f4349c.a();
        while (true) {
            try {
                m6.beginTransaction();
                try {
                    T b6 = aVar.b();
                    m6.setTransactionSuccessful();
                    return b6;
                } finally {
                    m6.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e6) {
                if (this.f4349c.a() < this.f4350d.a() + a6) {
                    SystemClock.sleep(50L);
                } else {
                    throw new t0.a("Timed out while trying to acquire the lock.", e6);
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f4347a.close();
    }

    @Override // s0.c
    public final int e() {
        long a6 = this.f4348b.a() - this.f4350d.b();
        SQLiteDatabase m6 = m();
        m6.beginTransaction();
        try {
            Integer valueOf = Integer.valueOf(m6.delete("events", "timestamp_ms < ?", new String[]{String.valueOf(a6)}));
            m6.setTransactionSuccessful();
            m6.endTransaction();
            return valueOf.intValue();
        } catch (Throwable th) {
            m6.endTransaction();
            throw th;
        }
    }

    @Override // s0.c
    public final Iterable<e> f(o0.j jVar) {
        return (Iterable) F(new g(this, jVar, 0));
    }

    @Override // s0.c
    public final void h(Iterable<e> iterable) {
        if (!iterable.iterator().hasNext()) {
            return;
        }
        StringBuilder c6 = c.b.c("DELETE FROM events WHERE _id in ");
        c6.append(G(iterable));
        m().compileStatement(c6.toString()).execute();
    }

    @Override // s0.c
    public final boolean i(o0.j jVar) {
        return ((Boolean) F(new g(this, jVar, 1))).booleanValue();
    }

    public final SQLiteDatabase m() {
        n nVar = this.f4347a;
        nVar.getClass();
        long a6 = this.f4349c.a();
        while (true) {
            try {
                return nVar.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e6) {
                if (this.f4349c.a() < this.f4350d.a() + a6) {
                    SystemClock.sleep(50L);
                } else {
                    throw new t0.a("Timed out while trying to open db.", e6);
                }
            }
        }
    }

    @Override // s0.c
    public final List o() {
        SQLiteDatabase m6 = m();
        m6.beginTransaction();
        try {
            List list = (List) H(m6.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), g0.e);
            m6.setTransactionSuccessful();
            return list;
        } finally {
            m6.endTransaction();
        }
    }

    @Override // s0.c
    public final void t(long j6, o0.j jVar) {
        F(new f(j6, jVar));
    }

    @Override // s0.c
    public final long v(o0.j jVar) {
        Long l6;
        Cursor rawQuery = m().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{jVar.b(), String.valueOf(v0.a.a(jVar.d()))});
        try {
            if (rawQuery.moveToNext()) {
                l6 = Long.valueOf(rawQuery.getLong(0));
            } else {
                l6 = 0L;
            }
            rawQuery.close();
            return l6.longValue();
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    @Override // s0.c
    public final s0.b w(o0.j jVar, o0.g gVar) {
        jVar.d();
        gVar.g();
        jVar.b();
        long longValue = ((Long) F(new q0.b(this, jVar, gVar, 2))).longValue();
        if (longValue < 1) {
            return null;
        }
        return new s0.b(longValue, jVar, gVar);
    }

    @Override // s0.c
    public final void x(Iterable<e> iterable) {
        if (!iterable.iterator().hasNext()) {
            return;
        }
        StringBuilder c6 = c.b.c("UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ");
        c6.append(G(iterable));
        F(new h(2, c6.toString()));
    }
}
