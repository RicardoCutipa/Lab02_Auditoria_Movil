package coil.memory;

import com.snaptube.player_guide.c;
import kotlin.Metadata;
import o.cr3;
import o.ig1;
import o.j24;
import o.jg1;
import o.nf1;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\t\u0010\n\u0082\u0001\u0002\u000b\f¨\u0006\r"}, d2 = {"Lcoil/memory/RequestDelegate;", "Lo/jg1;", "<init>", "()V", "Lo/dd8;", "a", c.a, "Lo/j24;", "owner", "onDestroy", "(Lo/j24;)V", "Lcoil/memory/BaseRequestDelegate;", "Lcoil/memory/ViewTargetRequestDelegate;", "coil-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes.dex */
public abstract class RequestDelegate implements jg1 {
    private RequestDelegate() {
    }

    @Override // o.jg1
    public /* synthetic */ void F(j24 j24Var) {
        ig1.c(this, j24Var);
    }

    @Override // o.jg1
    public /* synthetic */ void M(j24 j24Var) {
        ig1.d(this, j24Var);
    }

    public void a() {
    }

    public void c() {
    }

    @Override // o.jg1
    public void onDestroy(j24 j24Var) {
        cr3.f(j24Var, "owner");
        c();
    }

    @Override // o.jg1
    public /* synthetic */ void onStart(j24 j24Var) {
        ig1.e(this, j24Var);
    }

    @Override // o.jg1
    public /* synthetic */ void onStop(j24 j24Var) {
        ig1.f(this, j24Var);
    }

    @Override // o.jg1
    public /* synthetic */ void u(j24 j24Var) {
        ig1.a(this, j24Var);
    }

    public /* synthetic */ RequestDelegate(nf1 nf1Var) {
        this();
    }
}
