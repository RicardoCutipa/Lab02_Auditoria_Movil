package o;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.lang.ref.WeakReference;
import o.yg3;
/* loaded from: classes3.dex */
public final class ru8 extends v68 {
    public WeakReference s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ru8(yg3.a aVar) {
        super(aVar);
        cr3.f(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
    }

    public final WeakReference I() {
        WeakReference weakReference = this.s;
        if (weakReference != null) {
            return weakReference;
        }
        cr3.w("viewRef");
        return null;
    }

    public final boolean J() {
        if (this.s != null) {
            return true;
        }
        return false;
    }

    public final void K(WeakReference weakReference) {
        cr3.f(weakReference, "<set-?>");
        this.s = weakReference;
    }
}
