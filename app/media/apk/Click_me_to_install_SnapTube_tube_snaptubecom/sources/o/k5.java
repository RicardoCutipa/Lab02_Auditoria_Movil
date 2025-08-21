package o;

import android.content.Context;
import android.content.Intent;
import com.snaptube.mixed_list.util.FilterAppNameUtils;
import com.snaptube.player_guide.db.AdGuideDatabaseManager;
import com.snaptube.player_guide.strategy.model.AppRes;
import com.snaptube.premium.NavigationManager;
import java.util.Map;
/* loaded from: classes3.dex */
public final class k5 extends com.snaptube.player_guide.resAction.d {
    public final AppRes i;
    public final boolean j;
    public final AppRes.d k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(AppRes appRes, Map map, boolean z) {
        super(appRes, map, z);
        cr3.f(appRes, "appRes");
        this.i = appRes;
        this.j = z;
        this.k = appRes.getLaunch();
    }

    @Override // com.snaptube.player_guide.resAction.d
    public boolean l(Context context) {
        boolean z;
        String str;
        cr3.f(context, "context");
        if (g() == null) {
            p(az3.a.n(h()));
            dd8 dd8Var = dd8.a;
        }
        Intent g = g();
        if (g != null) {
            z = NavigationManager.q1(context, g);
        } else {
            z = false;
        }
        if (!z) {
            String str2 = this.i.getBaseInfo().a;
            AppRes.d dVar = this.k;
            if (dVar != null) {
                str = dVar.a;
            } else {
                str = null;
            }
            z = NavigationManager.x1(context, str2, null, null, null, str);
        }
        if (z) {
            AdGuideDatabaseManager adGuideDatabaseManager = AdGuideDatabaseManager.a;
            String str3 = this.i.getBaseInfo().a;
            cr3.e(str3, "appRes.baseInfo.packageName");
            adGuideDatabaseManager.b(str3);
            FilterAppNameUtils.a.s(this.i.getBaseInfo().d);
        }
        return z;
    }

    @Override // com.snaptube.player_guide.resAction.d
    public boolean n(Context context) {
        cr3.f(context, "context");
        if (this.i.getLaunch().f) {
            return super.n(context);
        }
        if (FilterAppNameUtils.q(this.i.getBaseInfo().d) && super.n(context)) {
            return true;
        }
        return false;
    }

    @Override // com.snaptube.player_guide.resAction.d
    public boolean q() {
        return false;
    }
}
