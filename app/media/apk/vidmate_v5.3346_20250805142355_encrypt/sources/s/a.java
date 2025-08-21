package s;

import java.lang.ref.ReferenceQueue;
import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;
import p1.t3;
import p1.v6;
import s1.h;
/* compiled from: SimpleSQLiteQuery.java */
/* loaded from: classes.dex */
public final class a implements d, t3, s1.a {

    /* renamed from: a  reason: collision with root package name */
    public final Object f4325a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4326b;

    public /* synthetic */ a(Object obj, Date date) {
        this.f4325a = obj;
        this.f4326b = date;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0154, code lost:
        r10 = r9.f3994i.m().f4020h;
        r9.f3994i.f3788n.getClass();
        r10.b(java.lang.System.currentTimeMillis());
     */
    @Override // p1.t3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.lang.String r9, int r10, java.lang.Throwable r11, byte[] r12, java.util.Map r13) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s.a.a(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
    }

    @Override // s.d
    public final String m() {
        return (String) this.f4325a;
    }

    @Override // s1.a
    public final Object then(h hVar) {
        com.google.firebase.remoteconfig.internal.a aVar = (com.google.firebase.remoteconfig.internal.a) this.f4325a;
        Date date = (Date) this.f4326b;
        int[] iArr = com.google.firebase.remoteconfig.internal.a.f1014j;
        aVar.getClass();
        if (hVar.n()) {
            com.google.firebase.remoteconfig.internal.b bVar = aVar.f1020g;
            synchronized (bVar.f1027b) {
                bVar.f1026a.edit().putInt("last_fetch_status", -1).putLong("last_fetch_time_in_millis", date.getTime()).apply();
            }
        } else {
            Exception i6 = hVar.i();
            if (i6 != null) {
                if (i6 instanceof t2.d) {
                    com.google.firebase.remoteconfig.internal.b bVar2 = aVar.f1020g;
                    synchronized (bVar2.f1027b) {
                        bVar2.f1026a.edit().putInt("last_fetch_status", 2).apply();
                    }
                } else {
                    com.google.firebase.remoteconfig.internal.b bVar3 = aVar.f1020g;
                    synchronized (bVar3.f1027b) {
                        bVar3.f1026a.edit().putInt("last_fetch_status", 1).apply();
                    }
                }
            }
        }
        return hVar;
    }

    @Override // s.d
    public final void u(t.d dVar) {
        long j6;
        Object[] objArr = (Object[]) this.f4326b;
        if (objArr != null) {
            int length = objArr.length;
            int i6 = 0;
            while (i6 < length) {
                Object obj = objArr[i6];
                i6++;
                if (obj == null) {
                    dVar.F(i6);
                } else if (obj instanceof byte[]) {
                    dVar.a((byte[]) obj, i6);
                } else if (obj instanceof Float) {
                    dVar.m(i6, ((Float) obj).floatValue());
                } else if (obj instanceof Double) {
                    dVar.m(i6, ((Double) obj).doubleValue());
                } else if (obj instanceof Long) {
                    dVar.u(i6, ((Long) obj).longValue());
                } else if (obj instanceof Integer) {
                    dVar.u(i6, ((Integer) obj).intValue());
                } else if (obj instanceof Short) {
                    dVar.u(i6, ((Short) obj).shortValue());
                } else if (obj instanceof Byte) {
                    dVar.u(i6, ((Byte) obj).byteValue());
                } else if (obj instanceof String) {
                    dVar.G(i6, (String) obj);
                } else if (obj instanceof Boolean) {
                    if (((Boolean) obj).booleanValue()) {
                        j6 = 1;
                    } else {
                        j6 = 0;
                    }
                    dVar.u(i6, j6);
                } else {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i6 + " Supported types: null, byte[], float, double, long, int, short, byte, string");
                }
            }
        }
    }

    public /* synthetic */ a() {
        this.f4325a = new ConcurrentHashMap(16, 0.75f, 10);
        this.f4326b = new ReferenceQueue();
    }

    public /* synthetic */ a(v6 v6Var, String str) {
        this.f4326b = v6Var;
        this.f4325a = str;
    }
}
