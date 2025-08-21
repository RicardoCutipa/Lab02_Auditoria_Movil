package p;

import androidx.work.impl.WorkDatabase_Impl;
import s.c;
/* compiled from: RoomOpenHelper.java */
/* loaded from: classes.dex */
public final class j extends c.a {

    /* renamed from: b  reason: collision with root package name */
    public p.a f3384b;

    /* renamed from: c  reason: collision with root package name */
    public final a f3385c;

    /* compiled from: RoomOpenHelper.java */
    /* loaded from: classes.dex */
    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f3386a = 12;

        public abstract void a(t.a aVar);

        public abstract b b(t.a aVar);
    }

    /* compiled from: RoomOpenHelper.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f3387a;

        /* renamed from: b  reason: collision with root package name */
        public final String f3388b;

        public b(String str, boolean z5) {
            this.f3387a = z5;
            this.f3388b = str;
        }
    }

    public j(p.a aVar, WorkDatabase_Impl.a aVar2) {
        super(aVar2.f3386a);
        this.f3384b = aVar;
        this.f3385c = aVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x007a, code lost:
        r0 = r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x018d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0076 A[EDGE_INSN: B:91:0x0076->B:37:0x0076 ?: BREAK  , SYNTHETIC] */
    @Override // s.c.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(t.a r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p.j.b(t.a, int, int):void");
    }

    public final void c(t.a aVar) {
        aVar.u("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        aVar.u("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c103703e120ae8cc73c9248622f3cd1e')");
    }
}
