package s0;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.text.format.DateUtils;
import com.google.firebase.remoteconfig.internal.a;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import s0.i;
import s1.u;
/* compiled from: SQLiteEventStore.java */
/* loaded from: classes.dex */
public final /* synthetic */ class f implements i.a, s1.a {

    /* renamed from: a  reason: collision with root package name */
    public final long f4340a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4341b;

    public /* synthetic */ f(long j6, o0.j jVar) {
        this.f4340a = j6;
        this.f4341b = jVar;
    }

    public /* synthetic */ f(com.google.firebase.remoteconfig.internal.a aVar) {
        this.f4341b = aVar;
        this.f4340a = 0L;
    }

    @Override // s0.i.a
    public final Object apply(Object obj) {
        long j6 = this.f4340a;
        o0.j jVar = (o0.j) this.f4341b;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        l0.b bVar = i.e;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j6));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{jVar.b(), String.valueOf(v0.a.a(jVar.d()))}) < 1) {
            contentValues.put("backend_name", jVar.b());
            contentValues.put("priority", Integer.valueOf(v0.a.a(jVar.d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    @Override // s1.a
    public final Object then(s1.h hVar) {
        s1.h h6;
        boolean before;
        com.google.firebase.remoteconfig.internal.a aVar = (com.google.firebase.remoteconfig.internal.a) this.f4341b;
        long j6 = this.f4340a;
        int[] iArr = com.google.firebase.remoteconfig.internal.a.f1014j;
        aVar.getClass();
        Date date = new Date(System.currentTimeMillis());
        Date date2 = null;
        if (hVar.n()) {
            com.google.firebase.remoteconfig.internal.b bVar = aVar.f1020g;
            bVar.getClass();
            Date date3 = new Date(bVar.f1026a.getLong("last_fetch_time_in_millis", -1L));
            if (date3.equals(com.google.firebase.remoteconfig.internal.b.f1025d)) {
                before = false;
            } else {
                before = date.before(new Date(TimeUnit.SECONDS.toMillis(j6) + date3.getTime()));
            }
            if (before) {
                return s1.k.e(new a.C0014a(2, null, null));
            }
        }
        Date date4 = aVar.f1020g.a().f1030b;
        if (date.before(date4)) {
            date2 = date4;
        }
        if (date2 != null) {
            String format = String.format("Fetch is throttled. Please wait before calling fetch again: %s", DateUtils.formatElapsedTime(TimeUnit.MILLISECONDS.toSeconds(date2.getTime() - date.getTime())));
            date2.getTime();
            h6 = s1.k.d(new t2.d(format));
        } else {
            u id = aVar.f1015a.getId();
            u a6 = aVar.f1015a.a();
            h6 = s1.k.g(id, a6).h(aVar.f1017c, new e0.g(aVar, id, a6, date));
        }
        return h6.h(aVar.f1017c, new s.a(aVar, date));
    }
}
