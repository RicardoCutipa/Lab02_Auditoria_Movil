package androidx.lifecycle;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import kotlin.Metadata;
import kotlin.Result;
import o.cr3;
import o.j24;
import o.jh0;
import o.tu2;
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/lifecycle/WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1", "Landroidx/lifecycle/g;", "Lo/j24;", "source", "Landroidx/lifecycle/Lifecycle$Event;", NotificationCompat.CATEGORY_EVENT, "Lo/dd8;", "onStateChanged", "(Lo/j24;Landroidx/lifecycle/Lifecycle$Event;)V", "lifecycle-runtime-ktx_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 implements g {
    public final /* synthetic */ Lifecycle.State a;
    public final /* synthetic */ Lifecycle b;
    public final /* synthetic */ jh0 c;
    public final /* synthetic */ tu2 d;

    @Override // androidx.lifecycle.g
    public void onStateChanged(j24 j24Var, Lifecycle.Event event) {
        Object m508constructorimpl;
        cr3.f(j24Var, "source");
        cr3.f(event, NotificationCompat.CATEGORY_EVENT);
        if (event == Lifecycle.Event.Companion.d(this.a)) {
            this.b.d(this);
            jh0 jh0Var = this.c;
            tu2 tu2Var = this.d;
            try {
                Result.a aVar = Result.Companion;
                m508constructorimpl = Result.m508constructorimpl(tu2Var.invoke());
            } catch (Throwable th) {
                Result.a aVar2 = Result.Companion;
                m508constructorimpl = Result.m508constructorimpl(kotlin.c.a(th));
            }
            jh0Var.resumeWith(m508constructorimpl);
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            this.b.d(this);
            jh0 jh0Var2 = this.c;
            Result.a aVar3 = Result.Companion;
            jh0Var2.resumeWith(Result.m508constructorimpl(kotlin.c.a(new LifecycleDestroyedException())));
        }
    }
}
