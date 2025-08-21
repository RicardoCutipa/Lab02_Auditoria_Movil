package s0;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.ListIterator;
import java.util.Set;
import o0.a;
import s0.i;
/* compiled from: SQLiteEventStore.java */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements i.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4342a;

    /* renamed from: b  reason: collision with root package name */
    public final i f4343b;

    /* renamed from: c  reason: collision with root package name */
    public final o0.j f4344c;

    public /* synthetic */ g(i iVar, o0.j jVar, int i6) {
        this.f4342a = i6;
        this.f4343b = iVar;
        this.f4344c = jVar;
    }

    @Override // s0.i.a
    public final Object apply(Object obj) {
        switch (this.f4342a) {
            case 0:
                i iVar = this.f4343b;
                o0.j jVar = this.f4344c;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                l0.b bVar = i.e;
                iVar.getClass();
                ArrayList arrayList = new ArrayList();
                Long u5 = i.u(sQLiteDatabase, jVar);
                if (u5 != null) {
                    i.H(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{u5.toString()}, null, null, null, String.valueOf(iVar.f4350d.c())), new q0.b(iVar, arrayList, jVar));
                }
                HashMap hashMap = new HashMap();
                StringBuilder sb = new StringBuilder("event_id IN (");
                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                    sb.append(((e) arrayList.get(i6)).b());
                    if (i6 < arrayList.size() - 1) {
                        sb.append(',');
                    }
                }
                sb.append(')');
                i.H(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null), new h(0, hashMap));
                ListIterator listIterator = arrayList.listIterator();
                while (listIterator.hasNext()) {
                    e eVar = (e) listIterator.next();
                    if (hashMap.containsKey(Long.valueOf(eVar.b()))) {
                        a.C0047a i7 = eVar.a().i();
                        for (i.b bVar2 : (Set) hashMap.get(Long.valueOf(eVar.b()))) {
                            i7.a(bVar2.f4351a, bVar2.f4352b);
                        }
                        listIterator.set(new b(eVar.b(), eVar.c(), i7.b()));
                    }
                }
                return arrayList;
            default:
                i iVar2 = this.f4343b;
                o0.j jVar2 = this.f4344c;
                l0.b bVar3 = i.e;
                iVar2.getClass();
                Long u6 = i.u((SQLiteDatabase) obj, jVar2);
                if (u6 == null) {
                    return Boolean.FALSE;
                }
                Cursor rawQuery = iVar2.m().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{u6.toString()});
                try {
                    return Boolean.valueOf(rawQuery.moveToNext());
                } finally {
                    rawQuery.close();
                }
        }
    }
}
