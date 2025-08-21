package q0;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import com.google.firebase.iid.FirebaseInstanceId;
import j2.f0;
import j2.m;
import j2.q;
import j2.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import o0.a;
import o0.f;
import o0.g;
import o0.j;
import s0.i;
import s0.n;
import s1.h;
import s1.k;
import t0.b;
/* compiled from: DefaultScheduler.java */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements b.a, i.a, u3.b, s1.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4100a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4101b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f4102c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f4103d;

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, int i6) {
        this.f4100a = i6;
        this.f4102c = obj;
        this.f4101b = obj2;
        this.f4103d = obj3;
    }

    /* JADX WARN: Finally extract failed */
    @Override // s0.i.a
    public final Object apply(Object obj) {
        boolean z5;
        l0.b bVar;
        i iVar;
        String str;
        l0.b bVar2;
        boolean z6;
        long insert;
        boolean z7;
        byte[] bArr;
        int i6 = 0;
        int i7 = 1;
        String str2 = "bytes";
        switch (this.f4100a) {
            case 1:
                i iVar2 = (i) this.f4102c;
                List list = (List) this.f4103d;
                j jVar = (j) this.f4101b;
                Cursor cursor = (Cursor) obj;
                l0.b bVar3 = i.e;
                while (cursor.moveToNext()) {
                    long j6 = cursor.getLong(i6);
                    if (cursor.getInt(7) != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    a.C0047a c0047a = new a.C0047a();
                    c0047a.f3257f = new HashMap();
                    String string = cursor.getString(i7);
                    if (string != null) {
                        c0047a.f3253a = string;
                        c0047a.f3256d = Long.valueOf(cursor.getLong(2));
                        c0047a.e = Long.valueOf(cursor.getLong(3));
                        if (z5) {
                            String string2 = cursor.getString(4);
                            if (string2 == null) {
                                bVar2 = i.e;
                            } else {
                                bVar2 = new l0.b(string2);
                            }
                            c0047a.c(new f(bVar2, cursor.getBlob(5)));
                            iVar = iVar2;
                            str = str2;
                        } else {
                            String string3 = cursor.getString(4);
                            if (string3 == null) {
                                bVar = i.e;
                            } else {
                                bVar = new l0.b(string3);
                            }
                            String[] strArr = new String[i7];
                            strArr[i6] = String.valueOf(j6);
                            Cursor query = iVar2.m().query("event_payloads", new String[]{str2}, "event_id = ?", strArr, null, null, "sequence_num");
                            try {
                                ArrayList arrayList = new ArrayList();
                                int i8 = 0;
                                while (query.moveToNext()) {
                                    byte[] blob = query.getBlob(i6);
                                    arrayList.add(blob);
                                    i8 += blob.length;
                                }
                                byte[] bArr2 = new byte[i8];
                                iVar = iVar2;
                                int i9 = 0;
                                int i10 = 0;
                                while (i10 < arrayList.size()) {
                                    byte[] bArr3 = (byte[]) arrayList.get(i10);
                                    ArrayList arrayList2 = arrayList;
                                    String str3 = str2;
                                    System.arraycopy(bArr3, 0, bArr2, i9, bArr3.length);
                                    i9 += bArr3.length;
                                    i10++;
                                    arrayList = arrayList2;
                                    str2 = str3;
                                }
                                str = str2;
                                query.close();
                                c0047a.c(new f(bVar, bArr2));
                            } catch (Throwable th) {
                                query.close();
                                throw th;
                            }
                        }
                        if (!cursor.isNull(6)) {
                            c0047a.f3254b = Integer.valueOf(cursor.getInt(6));
                        }
                        list.add(new s0.b(j6, jVar, c0047a.b()));
                        iVar2 = iVar;
                        str2 = str;
                        i6 = 0;
                        i7 = 1;
                    } else {
                        throw new NullPointerException("Null transportName");
                    }
                }
                return null;
            default:
                i iVar3 = (i) this.f4102c;
                j jVar2 = (j) this.f4101b;
                g gVar = (g) this.f4103d;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                l0.b bVar4 = i.e;
                if (iVar3.m().compileStatement("PRAGMA page_size").simpleQueryForLong() * iVar3.m().compileStatement("PRAGMA page_count").simpleQueryForLong() >= iVar3.f4350d.e()) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6) {
                    return -1L;
                }
                Long u5 = i.u(sQLiteDatabase, jVar2);
                if (u5 != null) {
                    insert = u5.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", jVar2.b());
                    contentValues.put("priority", Integer.valueOf(v0.a.a(jVar2.d())));
                    contentValues.put("next_request_ms", (Integer) 0);
                    if (jVar2.c() != null) {
                        contentValues.put("extras", Base64.encodeToString(jVar2.c(), 0));
                    }
                    insert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int d2 = iVar3.f4350d.d();
                byte[] bArr4 = gVar.d().f3273b;
                if (bArr4.length <= d2) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(insert));
                contentValues2.put("transport_name", gVar.g());
                contentValues2.put("timestamp_ms", Long.valueOf(gVar.e()));
                contentValues2.put("uptime_ms", Long.valueOf(gVar.h()));
                contentValues2.put("payload_encoding", gVar.d().f3272a.f2240a);
                contentValues2.put("code", gVar.c());
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z7));
                if (z7) {
                    bArr = bArr4;
                } else {
                    bArr = new byte[0];
                }
                contentValues2.put("payload", bArr);
                long insert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z7) {
                    int ceil = (int) Math.ceil(bArr4.length / d2);
                    for (int i11 = 1; i11 <= ceil; i11++) {
                        byte[] copyOfRange = Arrays.copyOfRange(bArr4, (i11 - 1) * d2, Math.min(i11 * d2, bArr4.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(insert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i11));
                        contentValues3.put("bytes", copyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(gVar.b()).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(insert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(insert2);
        }
    }

    @Override // t0.b.a
    public final Object b() {
        c cVar = (c) this.f4102c;
        j jVar = (j) this.f4101b;
        cVar.f4108d.w(jVar, (g) this.f4103d);
        cVar.f4105a.a(jVar, 1);
        return null;
    }

    @Override // p4.a
    public final Object get() {
        return new n(((Integer) ((p4.a) this.f4103d).get()).intValue(), (Context) ((p4.a) this.f4102c).get(), (String) ((p4.a) this.f4101b).get());
    }

    @Override // s1.a
    public final Object then(h hVar) {
        q a6;
        h hVar2;
        FirebaseInstanceId firebaseInstanceId = (FirebaseInstanceId) this.f4102c;
        String str = (String) this.f4101b;
        String str2 = (String) this.f4103d;
        String j6 = firebaseInstanceId.j();
        r rVar = FirebaseInstanceId.f985j;
        String k6 = firebaseInstanceId.k();
        synchronized (rVar) {
            a6 = q.a(rVar.f2059a.getString(r.c(k6, str, str2), null));
        }
        if (!firebaseInstanceId.e(a6)) {
            return k.e(new j2.c(j6, a6.f2056a));
        }
        m mVar = firebaseInstanceId.e;
        synchronized (mVar) {
            Pair pair = new Pair(str, str2);
            hVar2 = (h) mVar.f2042b.get(pair);
            if (hVar2 != null) {
                Log.isLoggable("FirebaseInstanceId", 3);
            } else {
                Log.isLoggable("FirebaseInstanceId", 3);
                f0 f0Var = firebaseInstanceId.f991d;
                f0Var.getClass();
                hVar2 = f0Var.b(f0Var.a(j6, str, str2, new Bundle())).o(firebaseInstanceId.f988a, new e(firebaseInstanceId, str, str2, j6, 3)).h(mVar.f2041a, new p.f(8, mVar, pair));
                mVar.f2042b.put(pair, hVar2);
            }
        }
        return hVar2;
    }

    public b(i iVar, ArrayList arrayList, j jVar) {
        this.f4100a = 1;
        this.f4102c = iVar;
        this.f4103d = arrayList;
        this.f4101b = jVar;
    }
}
