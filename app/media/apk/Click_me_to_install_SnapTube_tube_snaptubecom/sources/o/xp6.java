package o;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.ads.mraid.SnapAdConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import o.cu7;
import o.ht0;
import o.x42;
/* loaded from: classes2.dex */
public class xp6 implements n52, cu7, ft0 {
    public static final k32 f = k32.b("proto");
    public final cv6 a;
    public final xt0 b;
    public final xt0 c;
    public final o52 d;
    public final a76 e;

    /* loaded from: classes2.dex */
    public interface b {
        Object apply(Object obj);
    }

    /* loaded from: classes2.dex */
    public static class c {
        public final String a;
        public final String b;

        public c(String str, String str2) {
            this.a = str;
            this.b = str2;
        }
    }

    /* loaded from: classes2.dex */
    public interface d {
        Object a();
    }

    public xp6(xt0 xt0Var, xt0 xt0Var2, o52 o52Var, cv6 cv6Var, a76 a76Var) {
        this.a = cv6Var;
        this.b = xt0Var;
        this.c = xt0Var2;
        this.d = o52Var;
        this.e = a76Var;
    }

    public static /* synthetic */ Object M0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    public static /* synthetic */ Object N0(Throwable th) {
        throw new SynchronizationException("Timed out while trying to acquire the lock.", th);
    }

    public static /* synthetic */ SQLiteDatabase O0(Throwable th) {
        throw new SynchronizationException("Timed out while trying to open db.", th);
    }

    public static /* synthetic */ Long P0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    public static /* synthetic */ j38 Q0(long j, Cursor cursor) {
        cursor.moveToNext();
        return j38.c().c(cursor.getLong(0)).b(j).a();
    }

    public static /* synthetic */ j38 R0(final long j, SQLiteDatabase sQLiteDatabase) {
        return (j38) r1(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new b() { // from class: o.op6
            @Override // o.xp6.b
            public final Object apply(Object obj) {
                j38 Q0;
                Q0 = xp6.Q0(j, (Cursor) obj);
                return Q0;
            }
        });
    }

    public static /* synthetic */ Long S0(Cursor cursor) {
        if (!cursor.moveToNext()) {
            return null;
        }
        return Long.valueOf(cursor.getLong(0));
    }

    public static /* synthetic */ List U0(SQLiteDatabase sQLiteDatabase) {
        return (List) r1(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new b() { // from class: o.up6
            @Override // o.xp6.b
            public final Object apply(Object obj) {
                List V0;
                V0 = xp6.V0((Cursor) obj);
                return V0;
            }
        });
    }

    public static /* synthetic */ List V0(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(p88.a().b(cursor.getString(1)).d(y36.b(cursor.getInt(2))).c(l1(cursor.getString(3))).a());
        }
        return arrayList;
    }

    public static /* synthetic */ Object a1(Map map, Cursor cursor) {
        while (cursor.moveToNext()) {
            long j = cursor.getLong(0);
            Set set = (Set) map.get(Long.valueOf(j));
            if (set == null) {
                set = new HashSet();
                map.put(Long.valueOf(j), set);
            }
            set.add(new c(cursor.getString(1), cursor.getString(2)));
        }
        return null;
    }

    public static /* synthetic */ byte[] c1(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            i += blob.length;
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr2 = (byte[]) arrayList.get(i3);
            System.arraycopy(bArr2, 0, bArr, i2, bArr2.length);
            i2 += bArr2.length;
        }
        return bArr;
    }

    public static /* synthetic */ Boolean f1(Cursor cursor) {
        boolean z;
        if (cursor.getCount() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Object g1(String str, LogEventDropped.Reason reason, long j, SQLiteDatabase sQLiteDatabase) {
        if (!((Boolean) r1(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(reason.getNumber())}), new b() { // from class: o.jp6
            @Override // o.xp6.b
            public final Object apply(Object obj) {
                Boolean f1;
                f1 = xp6.f1((Cursor) obj);
                return f1;
            }
        })).booleanValue()) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(reason.getNumber()));
            contentValues.put("events_dropped_count", Long.valueOf(j));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        } else {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(reason.getNumber())});
        }
        return null;
    }

    public static /* synthetic */ Object h1(long j, p88 p88Var, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{p88Var.b(), String.valueOf(y36.a(p88Var.d()))}) < 1) {
            contentValues.put("backend_name", p88Var.b());
            contentValues.put("priority", Integer.valueOf(y36.a(p88Var.d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    public static byte[] l1(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    public static k32 p1(String str) {
        if (str == null) {
            return f;
        }
        return k32.b(str);
    }

    public static String q1(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            sb.append(((qo5) it2.next()).c());
            if (it2.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object r1(Cursor cursor, b bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public long A0() {
        return D0() * E0();
    }

    public SQLiteDatabase B0() {
        final cv6 cv6Var = this.a;
        Objects.requireNonNull(cv6Var);
        return (SQLiteDatabase) o1(new d() { // from class: o.pp6
            @Override // o.xp6.d
            public final Object a() {
                return cv6.this.getWritableDatabase();
            }
        }, new b() { // from class: o.qp6
            @Override // o.xp6.b
            public final Object apply(Object obj) {
                SQLiteDatabase O0;
                O0 = xp6.O0((Throwable) obj);
                return O0;
            }
        });
    }

    @Override // o.n52
    public int C() {
        final long a2 = this.b.a() - this.d.c();
        return ((Integer) H0(new b() { // from class: o.tp6
            @Override // o.xp6.b
            public final Object apply(Object obj) {
                Integer L0;
                L0 = xp6.this.L0(a2, (SQLiteDatabase) obj);
                return L0;
            }
        })).intValue();
    }

    public final my2 C0() {
        return my2.b().b(cp7.c().b(A0()).c(o52.a.f()).a()).a();
    }

    @Override // o.n52
    public long D(p88 p88Var) {
        return ((Long) r1(B0().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{p88Var.b(), String.valueOf(y36.a(p88Var.d()))}), new b() { // from class: o.sp6
            @Override // o.xp6.b
            public final Object apply(Object obj) {
                Long P0;
                P0 = xp6.P0((Cursor) obj);
                return P0;
            }
        })).longValue();
    }

    public final long D0() {
        return B0().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    @Override // o.n52
    public void E(Iterable iterable) {
        if (!iterable.iterator().hasNext()) {
            return;
        }
        B0().compileStatement("DELETE FROM events WHERE _id in " + q1(iterable)).execute();
    }

    public final long E0() {
        return B0().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    public final j38 F0() {
        final long a2 = this.b.a();
        return (j38) H0(new b() { // from class: o.np6
            @Override // o.xp6.b
            public final Object apply(Object obj) {
                j38 R0;
                R0 = xp6.R0(a2, (SQLiteDatabase) obj);
                return R0;
            }
        });
    }

    public final Long G0(SQLiteDatabase sQLiteDatabase, p88 p88Var) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(p88Var.b(), String.valueOf(y36.a(p88Var.d()))));
        if (p88Var.c() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(p88Var.c(), 0));
        } else {
            sb.append(" and extras is null");
        }
        return (Long) r1(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new b() { // from class: o.ip6
            @Override // o.xp6.b
            public final Object apply(Object obj) {
                Long S0;
                S0 = xp6.S0((Cursor) obj);
                return S0;
            }
        });
    }

    public Object H0(b bVar) {
        SQLiteDatabase B0 = B0();
        B0.beginTransaction();
        try {
            Object apply = bVar.apply(B0);
            B0.setTransactionSuccessful();
            return apply;
        } finally {
            B0.endTransaction();
        }
    }

    @Override // o.n52
    public Iterable I() {
        return (Iterable) H0(new b() { // from class: o.rp6
            @Override // o.xp6.b
            public final Object apply(Object obj) {
                List U0;
                U0 = xp6.U0((SQLiteDatabase) obj);
                return U0;
            }
        });
    }

    public final boolean I0() {
        if (D0() * E0() >= this.d.f()) {
            return true;
        }
        return false;
    }

    public final List J0(List list, Map map) {
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            qo5 qo5Var = (qo5) listIterator.next();
            if (map.containsKey(Long.valueOf(qo5Var.c()))) {
                x42.a l = qo5Var.b().l();
                for (c cVar : (Set) map.get(Long.valueOf(qo5Var.c()))) {
                    l.c(cVar.a, cVar.b);
                }
                listIterator.set(qo5.a(qo5Var.c(), qo5Var.d(), l.d()));
            }
        }
        return list;
    }

    public final /* synthetic */ Object K0(Cursor cursor) {
        while (cursor.moveToNext()) {
            int i = cursor.getInt(0);
            d(i, LogEventDropped.Reason.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    public final /* synthetic */ Integer L0(long j, SQLiteDatabase sQLiteDatabase) {
        String[] strArr = {String.valueOf(j)};
        r1(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: o.cp6
            @Override // o.xp6.b
            public final Object apply(Object obj) {
                Object K0;
                K0 = xp6.this.K0((Cursor) obj);
                return K0;
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete(DbParams.TABLE_EVENTS, "timestamp_ms < ?", strArr));
    }

    @Override // o.n52
    public void R(Iterable iterable) {
        if (!iterable.iterator().hasNext()) {
            return;
        }
        final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + q1(iterable);
        H0(new b() { // from class: o.vp6
            @Override // o.xp6.b
            public final Object apply(Object obj) {
                Object e1;
                e1 = xp6.this.e1(str, r3, (SQLiteDatabase) obj);
                return e1;
            }
        });
    }

    @Override // o.n52
    public qo5 S(final p88 p88Var, final x42 x42Var) {
        pb4.c("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", p88Var.d(), x42Var.j(), p88Var.b());
        long longValue = ((Long) H0(new b() { // from class: o.xo6
            @Override // o.xp6.b
            public final Object apply(Object obj) {
                Long b1;
                b1 = xp6.this.b1(x42Var, p88Var, (SQLiteDatabase) obj);
                return b1;
            }
        })).longValue();
        if (longValue < 1) {
            return null;
        }
        return qo5.a(longValue, p88Var, x42Var);
    }

    public final /* synthetic */ Boolean T0(p88 p88Var, SQLiteDatabase sQLiteDatabase) {
        Long G0 = G0(sQLiteDatabase, p88Var);
        if (G0 == null) {
            return Boolean.FALSE;
        }
        return (Boolean) r1(B0().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{G0.toString()}), new b() { // from class: o.ep6
            @Override // o.xp6.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    @Override // o.n52
    public void V(final p88 p88Var, final long j) {
        H0(new b() { // from class: o.zo6
            @Override // o.xp6.b
            public final Object apply(Object obj) {
                Object h1;
                h1 = xp6.h1(j, p88Var, (SQLiteDatabase) obj);
                return h1;
            }
        });
    }

    public final /* synthetic */ List W0(p88 p88Var, SQLiteDatabase sQLiteDatabase) {
        Priority[] values;
        List j1 = j1(sQLiteDatabase, p88Var, this.d.d());
        for (Priority priority : Priority.values()) {
            if (priority != p88Var.d()) {
                int d2 = this.d.d() - j1.size();
                if (d2 <= 0) {
                    break;
                }
                j1.addAll(j1(sQLiteDatabase, p88Var.f(priority), d2));
            }
        }
        return J0(j1, k1(sQLiteDatabase, j1));
    }

    public final /* synthetic */ ht0 X0(Map map, ht0.a aVar, Cursor cursor) {
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            LogEventDropped.Reason x0 = x0(cursor.getInt(1));
            long j = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(LogEventDropped.c().c(x0).b(j).a());
        }
        m1(aVar, map);
        aVar.e(F0());
        aVar.d(C0());
        aVar.c((String) this.e.get());
        return aVar.b();
    }

    public final /* synthetic */ ht0 Y0(String str, final Map map, final ht0.a aVar, SQLiteDatabase sQLiteDatabase) {
        return (ht0) r1(sQLiteDatabase.rawQuery(str, new String[0]), new b() { // from class: o.lp6
            @Override // o.xp6.b
            public final Object apply(Object obj) {
                ht0 X0;
                X0 = xp6.this.X0(map, aVar, (Cursor) obj);
                return X0;
            }
        });
    }

    public final /* synthetic */ Object Z0(List list, p88 p88Var, Cursor cursor) {
        while (cursor.moveToNext()) {
            boolean z = false;
            long j = cursor.getLong(0);
            if (cursor.getInt(7) != 0) {
                z = true;
            }
            x42.a k = x42.a().j(cursor.getString(1)).i(cursor.getLong(2)).k(cursor.getLong(3));
            if (z) {
                k.h(new e32(p1(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                k.h(new e32(p1(cursor.getString(4)), n1(j)));
            }
            if (!cursor.isNull(6)) {
                k.g(Integer.valueOf(cursor.getInt(6)));
            }
            list.add(qo5.a(j, p88Var, k.d()));
        }
        return null;
    }

    @Override // o.cu7
    public Object a(cu7.a aVar) {
        SQLiteDatabase B0 = B0();
        y0(B0);
        try {
            Object execute = aVar.execute();
            B0.setTransactionSuccessful();
            return execute;
        } finally {
            B0.endTransaction();
        }
    }

    @Override // o.ft0
    public void b() {
        H0(new b() { // from class: o.ap6
            @Override // o.xp6.b
            public final Object apply(Object obj) {
                Object i1;
                i1 = xp6.this.i1((SQLiteDatabase) obj);
                return i1;
            }
        });
    }

    public final /* synthetic */ Long b1(x42 x42Var, p88 p88Var, SQLiteDatabase sQLiteDatabase) {
        boolean z;
        byte[] bArr;
        if (I0()) {
            d(1L, LogEventDropped.Reason.CACHE_FULL, x42Var.j());
            return -1L;
        }
        long z0 = z0(sQLiteDatabase, p88Var);
        int e = this.d.e();
        byte[] a2 = x42Var.e().a();
        if (a2.length <= e) {
            z = true;
        } else {
            z = false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(z0));
        contentValues.put("transport_name", x42Var.j());
        contentValues.put("timestamp_ms", Long.valueOf(x42Var.f()));
        contentValues.put("uptime_ms", Long.valueOf(x42Var.k()));
        contentValues.put("payload_encoding", x42Var.e().b().a());
        contentValues.put("code", x42Var.d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put(SnapAdConstants.VALUE_PLACEMENT_TYPE_BANNER, Boolean.valueOf(z));
        if (z) {
            bArr = a2;
        } else {
            bArr = new byte[0];
        }
        contentValues.put("payload", bArr);
        long insert = sQLiteDatabase.insert(DbParams.TABLE_EVENTS, null, contentValues);
        if (!z) {
            int ceil = (int) Math.ceil(a2.length / e);
            for (int i = 1; i <= ceil; i++) {
                byte[] copyOfRange = Arrays.copyOfRange(a2, (i - 1) * e, Math.min(i * e, a2.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(insert));
                contentValues2.put("sequence_num", Integer.valueOf(i));
                contentValues2.put("bytes", copyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry entry : x42Var.i().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(insert));
            contentValues3.put("name", (String) entry.getKey());
            contentValues3.put("value", (String) entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(insert);
    }

    @Override // o.ft0
    public ht0 c() {
        final ht0.a e = ht0.e();
        final HashMap hashMap = new HashMap();
        return (ht0) H0(new b() { // from class: o.dp6
            @Override // o.xp6.b
            public final Object apply(Object obj) {
                ht0 Y0;
                Y0 = xp6.this.Y0(r2, hashMap, e, (SQLiteDatabase) obj);
                return Y0;
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // o.ft0
    public void d(final long j, final LogEventDropped.Reason reason, final String str) {
        H0(new b() { // from class: o.bp6
            @Override // o.xp6.b
            public final Object apply(Object obj) {
                Object g1;
                g1 = xp6.g1(str, reason, j, (SQLiteDatabase) obj);
                return g1;
            }
        });
    }

    public final /* synthetic */ Object d1(Cursor cursor) {
        while (cursor.moveToNext()) {
            int i = cursor.getInt(0);
            d(i, LogEventDropped.Reason.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    public final /* synthetic */ Object e1(String str, String str2, SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement(str).execute();
        r1(sQLiteDatabase.rawQuery(str2, null), new b() { // from class: o.fp6
            @Override // o.xp6.b
            public final Object apply(Object obj) {
                Object d1;
                d1 = xp6.this.d1((Cursor) obj);
                return d1;
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    public final /* synthetic */ Object i1(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + this.b.a()).execute();
        return null;
    }

    public final List j1(SQLiteDatabase sQLiteDatabase, final p88 p88Var, int i) {
        final ArrayList arrayList = new ArrayList();
        Long G0 = G0(sQLiteDatabase, p88Var);
        if (G0 == null) {
            return arrayList;
        }
        r1(sQLiteDatabase.query(DbParams.TABLE_EVENTS, new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", SnapAdConstants.VALUE_PLACEMENT_TYPE_BANNER}, "context_id = ?", new String[]{G0.toString()}, null, null, null, String.valueOf(i)), new b() { // from class: o.gp6
            @Override // o.xp6.b
            public final Object apply(Object obj) {
                Object Z0;
                Z0 = xp6.this.Z0(arrayList, p88Var, (Cursor) obj);
                return Z0;
            }
        });
        return arrayList;
    }

    public final Map k1(SQLiteDatabase sQLiteDatabase, List list) {
        final HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < list.size(); i++) {
            sb.append(((qo5) list.get(i)).c());
            if (i < list.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        r1(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null), new b() { // from class: o.kp6
            @Override // o.xp6.b
            public final Object apply(Object obj) {
                Object a1;
                a1 = xp6.a1(hashMap, (Cursor) obj);
                return a1;
            }
        });
        return hashMap;
    }

    public final void m1(ht0.a aVar, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            aVar.a(wa4.c().c((String) entry.getKey()).b((List) entry.getValue()).a());
        }
    }

    public final byte[] n1(long j) {
        return (byte[]) r1(B0().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num"), new b() { // from class: o.mp6
            @Override // o.xp6.b
            public final Object apply(Object obj) {
                byte[] c1;
                c1 = xp6.c1((Cursor) obj);
                return c1;
            }
        });
    }

    public final Object o1(d dVar, b bVar) {
        long a2 = this.c.a();
        while (true) {
            try {
                return dVar.a();
            } catch (SQLiteDatabaseLockedException e) {
                if (this.c.a() >= this.d.b() + a2) {
                    return bVar.apply(e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // o.n52
    public Iterable u0(final p88 p88Var) {
        return (Iterable) H0(new b() { // from class: o.wp6
            @Override // o.xp6.b
            public final Object apply(Object obj) {
                List W0;
                W0 = xp6.this.W0(p88Var, (SQLiteDatabase) obj);
                return W0;
            }
        });
    }

    @Override // o.n52
    public boolean v0(final p88 p88Var) {
        return ((Boolean) H0(new b() { // from class: o.yo6
            @Override // o.xp6.b
            public final Object apply(Object obj) {
                Boolean T0;
                T0 = xp6.this.T0(p88Var, (SQLiteDatabase) obj);
                return T0;
            }
        })).booleanValue();
    }

    public final LogEventDropped.Reason x0(int i) {
        LogEventDropped.Reason reason = LogEventDropped.Reason.REASON_UNKNOWN;
        if (i == reason.getNumber()) {
            return reason;
        }
        LogEventDropped.Reason reason2 = LogEventDropped.Reason.MESSAGE_TOO_OLD;
        if (i == reason2.getNumber()) {
            return reason2;
        }
        LogEventDropped.Reason reason3 = LogEventDropped.Reason.CACHE_FULL;
        if (i == reason3.getNumber()) {
            return reason3;
        }
        LogEventDropped.Reason reason4 = LogEventDropped.Reason.PAYLOAD_TOO_BIG;
        if (i == reason4.getNumber()) {
            return reason4;
        }
        LogEventDropped.Reason reason5 = LogEventDropped.Reason.MAX_RETRIES_REACHED;
        if (i == reason5.getNumber()) {
            return reason5;
        }
        LogEventDropped.Reason reason6 = LogEventDropped.Reason.INVALID_PAYLOD;
        if (i == reason6.getNumber()) {
            return reason6;
        }
        LogEventDropped.Reason reason7 = LogEventDropped.Reason.SERVER_ERROR;
        if (i == reason7.getNumber()) {
            return reason7;
        }
        pb4.b("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i));
        return reason;
    }

    public final void y0(final SQLiteDatabase sQLiteDatabase) {
        o1(new d() { // from class: o.wo6
            @Override // o.xp6.d
            public final Object a() {
                Object M0;
                M0 = xp6.M0(sQLiteDatabase);
                return M0;
            }
        }, new b() { // from class: o.hp6
            @Override // o.xp6.b
            public final Object apply(Object obj) {
                Object N0;
                N0 = xp6.N0((Throwable) obj);
                return N0;
            }
        });
    }

    public final long z0(SQLiteDatabase sQLiteDatabase, p88 p88Var) {
        Long G0 = G0(sQLiteDatabase, p88Var);
        if (G0 != null) {
            return G0.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", p88Var.b());
        contentValues.put("priority", Integer.valueOf(y36.a(p88Var.d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (p88Var.c() != null) {
            contentValues.put("extras", Base64.encodeToString(p88Var.c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }
}
