package androidx.work.impl;

import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.room.f;
import androidx.work.impl.a;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import o.f59;
import o.g26;
import o.g59;
import o.i59;
import o.it7;
import o.j26;
import o.j59;
import o.jt7;
import o.lk1;
import o.ok1;
import o.p59;
import o.q59;
import o.t49;
import o.t59;
import o.u59;
import o.x59;
import o.xu7;
import o.yt2;
import o.yu7;
@TypeConverters({androidx.work.b.class, x59.class})
@Database(entities = {lk1.class, p59.class, t59.class, xu7.class, f59.class, i59.class, g26.class}, version = 12)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public abstract class WorkDatabase extends RoomDatabase {
    public static final long a = TimeUnit.DAYS.toMillis(1);

    /* loaded from: classes.dex */
    public class a implements jt7.c {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // o.jt7.c
        public jt7 a(jt7.b bVar) {
            jt7.b.a a = jt7.b.a(this.a);
            a.c(bVar.b).b(bVar.c).d(true);
            return new yt2().a(a.a());
        }
    }

    /* loaded from: classes.dex */
    public class b extends RoomDatabase.b {
        @Override // androidx.room.RoomDatabase.b
        public void c(it7 it7Var) {
            super.c(it7Var);
            it7Var.B();
            try {
                it7Var.G(WorkDatabase.m());
                it7Var.J();
            } finally {
                it7Var.P();
            }
        }
    }

    public static WorkDatabase i(Context context, Executor executor, boolean z) {
        RoomDatabase.a a2;
        if (z) {
            a2 = f.c(context, WorkDatabase.class).c();
        } else {
            a2 = f.a(context, WorkDatabase.class, t49.d());
            a2.g(new a(context));
        }
        return (WorkDatabase) a2.h(executor).a(k()).b(androidx.work.impl.a.a).b(new a.h(context, 2, 3)).b(androidx.work.impl.a.b).b(androidx.work.impl.a.c).b(new a.h(context, 5, 6)).b(androidx.work.impl.a.d).b(androidx.work.impl.a.e).b(androidx.work.impl.a.f).b(new a.i(context)).b(new a.h(context, 10, 11)).b(androidx.work.impl.a.g).e().d();
    }

    public static RoomDatabase.b k() {
        return new b();
    }

    public static long l() {
        return System.currentTimeMillis() - a;
    }

    public static String m() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (period_start_time + minimum_retention_duration) < " + l() + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }

    public abstract ok1 j();

    public abstract j26 n();

    public abstract yu7 o();

    public abstract g59 p();

    public abstract j59 q();

    public abstract q59 r();

    public abstract u59 s();
}
