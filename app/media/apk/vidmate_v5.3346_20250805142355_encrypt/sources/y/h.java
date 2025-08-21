package y;

import androidx.work.impl.WorkDatabase;
import p.h;
/* compiled from: WorkDatabase.java */
/* loaded from: classes.dex */
public final class h extends h.b {
    @Override // p.h.b
    public final void a(t.a aVar) {
        aVar.a();
        try {
            int i6 = WorkDatabase.f227k;
            aVar.u("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (period_start_time + minimum_retention_duration) < " + (System.currentTimeMillis() - WorkDatabase.f226j) + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
            aVar.H();
        } finally {
            aVar.m();
        }
    }
}
