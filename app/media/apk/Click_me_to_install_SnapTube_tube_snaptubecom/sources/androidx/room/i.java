package androidx.room;

import androidx.room.d;
import io.reactivex.BackpressureStrategy;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import o.iu6;
import o.kv2;
import o.lj4;
import o.oj4;
import o.oo2;
import o.ou6;
import o.po2;
import o.qo2;
import o.x3;
/* loaded from: classes.dex */
public class i {
    public static final Object a = new Object();

    /* loaded from: classes.dex */
    public class a implements qo2 {
        public final /* synthetic */ String[] a;
        public final /* synthetic */ RoomDatabase b;

        /* renamed from: androidx.room.i$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0048a extends d.c {
            public final /* synthetic */ po2 b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0048a(String[] strArr, po2 po2Var) {
                super(strArr);
                this.b = po2Var;
            }

            @Override // androidx.room.d.c
            public void b(Set set) {
                if (!this.b.isCancelled()) {
                    this.b.onNext(i.a);
                }
            }
        }

        /* loaded from: classes.dex */
        public class b implements x3 {
            public final /* synthetic */ d.c a;

            public b(d.c cVar) {
                this.a = cVar;
            }

            @Override // o.x3
            public void run() {
                a.this.b.getInvalidationTracker().k(this.a);
            }
        }

        public a(String[] strArr, RoomDatabase roomDatabase) {
            this.a = strArr;
            this.b = roomDatabase;
        }

        @Override // o.qo2
        public void a(po2 po2Var) {
            C0048a c0048a = new C0048a(this.a, po2Var);
            if (!po2Var.isCancelled()) {
                this.b.getInvalidationTracker().a(c0048a);
                po2Var.setDisposable(io.reactivex.disposables.a.c(new b(c0048a)));
            }
            if (!po2Var.isCancelled()) {
                po2Var.onNext(i.a);
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements kv2 {
        public final /* synthetic */ lj4 a;

        public b(lj4 lj4Var) {
            this.a = lj4Var;
        }

        @Override // o.kv2
        /* renamed from: a */
        public oj4 apply(Object obj) {
            return this.a;
        }
    }

    public static oo2 a(RoomDatabase roomDatabase, boolean z, String[] strArr, Callable callable) {
        iu6 b2 = ou6.b(c(roomDatabase, z));
        return b(roomDatabase, strArr).j(b2).l(b2).f(b2).d(new b(lj4.b(callable)));
    }

    public static oo2 b(RoomDatabase roomDatabase, String... strArr) {
        return oo2.c(new a(strArr, roomDatabase), BackpressureStrategy.LATEST);
    }

    public static Executor c(RoomDatabase roomDatabase, boolean z) {
        if (z) {
            return roomDatabase.getTransactionExecutor();
        }
        return roomDatabase.getQueryExecutor();
    }
}
