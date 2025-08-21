package o;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.List;
import o.yg3;
/* loaded from: classes3.dex */
public final class a7 extends v68 {
    public final List s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7(yg3.a aVar, List list) {
        super(aVar);
        cr3.f(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        cr3.f(list, "trackActivities");
        this.s = list;
        s(true);
    }

    public final List I() {
        return this.s;
    }

    public final boolean J(Activity activity) {
        cr3.f(activity, "activity");
        return this.s.contains(activity.getClass());
    }
}
