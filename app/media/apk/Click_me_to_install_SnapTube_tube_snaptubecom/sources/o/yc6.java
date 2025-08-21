package o;

import android.view.View;
import coil.size.ViewSizeResolver;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.coroutines.Continuation;
/* loaded from: classes.dex */
public final class yc6 implements ViewSizeResolver {
    public final View c;
    public final boolean d;

    public yc6(View view, boolean z) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        this.c = view;
        this.d = z;
    }

    @Override // coil.size.ViewSizeResolver
    public boolean a() {
        return this.d;
    }

    @Override // o.td7
    public Object b(Continuation continuation) {
        return ViewSizeResolver.DefaultImpls.h(this, continuation);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof yc6) {
            yc6 yc6Var = (yc6) obj;
            if (cr3.a(getView(), yc6Var.getView()) && a() == yc6Var.a()) {
                return true;
            }
        }
        return false;
    }

    @Override // coil.size.ViewSizeResolver
    public View getView() {
        return this.c;
    }

    public int hashCode() {
        return (getView().hashCode() * 31) + b54.a(a());
    }

    public String toString() {
        return "RealViewSizeResolver(view=" + getView() + ", subtractPadding=" + a() + ')';
    }
}
