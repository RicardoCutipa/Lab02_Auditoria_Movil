package coil.memory;

import androidx.lifecycle.Lifecycle;
import com.snaptube.player_guide.c;
import kotlin.Metadata;
import o.cr3;
import o.it3;
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcoil/memory/BaseRequestDelegate;", "Lcoil/memory/RequestDelegate;", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "Lo/it3;", "job", "<init>", "(Landroidx/lifecycle/Lifecycle;Lo/it3;)V", "Lo/dd8;", "a", "()V", c.a, "Landroidx/lifecycle/Lifecycle;", "b", "Lo/it3;", "coil-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes.dex */
public final class BaseRequestDelegate extends RequestDelegate {
    public final Lifecycle a;
    public final it3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRequestDelegate(Lifecycle lifecycle, it3 it3Var) {
        super(null);
        cr3.f(lifecycle, "lifecycle");
        cr3.f(it3Var, "job");
        this.a = lifecycle;
        this.b = it3Var;
    }

    @Override // coil.memory.RequestDelegate
    public void a() {
        this.a.d(this);
    }

    @Override // coil.memory.RequestDelegate
    public void c() {
        it3.a.a(this.b, null, 1, null);
    }
}
