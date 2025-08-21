package p1;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class k4<V> extends FutureTask<V> implements Comparable<k4<V>> {

    /* renamed from: a  reason: collision with root package name */
    public final long f3679a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f3680b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3681c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ j4 f3682d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(j4 j4Var, Callable callable, boolean z5) {
        super(callable);
        this.f3682d = j4Var;
        long andIncrement = j4.f3651l.getAndIncrement();
        this.f3679a = andIncrement;
        this.f3681c = "Task exception on worker thread";
        this.f3680b = z5;
        if (andIncrement == Long.MAX_VALUE) {
            j4Var.k().f3767g.b("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        k4 k4Var = (k4) obj;
        boolean z5 = this.f3680b;
        if (z5 != k4Var.f3680b) {
            if (!z5) {
                return 1;
            }
            return -1;
        }
        long j6 = this.f3679a;
        long j7 = k4Var.f3679a;
        if (j6 < j7) {
            return -1;
        }
        if (j6 > j7) {
            return 1;
        }
        this.f3682d.k().f3768h.a(Long.valueOf(this.f3679a), "Two tasks share the same index. index");
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th) {
        this.f3682d.k().f3767g.a(th, this.f3681c);
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(j4 j4Var, Runnable runnable, String str) {
        super(runnable, null);
        this.f3682d = j4Var;
        long andIncrement = j4.f3651l.getAndIncrement();
        this.f3679a = andIncrement;
        this.f3681c = str;
        this.f3680b = false;
        if (andIncrement == Long.MAX_VALUE) {
            j4Var.k().f3767g.b("Tasks index overflow");
        }
    }
}
