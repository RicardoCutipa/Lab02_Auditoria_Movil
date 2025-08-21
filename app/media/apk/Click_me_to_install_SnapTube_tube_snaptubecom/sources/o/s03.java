package o;

import android.content.Context;
import com.snaptube.player_guide.resAction.ApkResAction;
import com.snaptube.player_guide.strategy.model.AppRes;
import com.snaptube.premium.NavigationManager;
import java.util.Map;
/* loaded from: classes3.dex */
public final class s03 extends com.snaptube.player_guide.resAction.d {
    public final AppRes i;
    public final boolean j;
    public final ApkResAction k;
    public final com.snaptube.player_guide.resAction.c l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s03(AppRes appRes, Map map, boolean z) {
        super(appRes, map, z);
        cr3.f(appRes, "appRes");
        this.i = appRes;
        this.j = z;
        this.k = new ApkResAction(appRes, map, z);
        this.l = new com.snaptube.player_guide.resAction.c(appRes, map, z);
    }

    @Override // com.snaptube.player_guide.resAction.d
    public boolean k() {
        if (this.i.getGuideTask() != null) {
            return true;
        }
        return false;
    }

    @Override // com.snaptube.player_guide.resAction.d
    public boolean l(Context context) {
        cr3.f(context, "context");
        if (super.l(context)) {
            return true;
        }
        if (this.j) {
            if (this.l.k() && this.l.l(context)) {
                return true;
            }
            if (this.k.k()) {
                return this.k.d(context);
            }
            return false;
        }
        NavigationManager.w0(context, m03.i(this.i.getGuideTask().q), true, null);
        return false;
    }
}
