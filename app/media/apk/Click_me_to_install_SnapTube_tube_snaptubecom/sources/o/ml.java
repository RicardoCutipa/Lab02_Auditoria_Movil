package o;

import android.content.Context;
import com.snaptube.player_guide.resAction.WebResAction;
import com.snaptube.player_guide.strategy.model.AppRes;
import java.util.Map;
/* loaded from: classes3.dex */
public final class ml extends com.snaptube.player_guide.resAction.d {
    public final AppRes i;
    public final boolean j;
    public final WebResAction k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ml(AppRes appRes, Map map, boolean z) {
        super(appRes, map, z);
        cr3.f(appRes, "appRes");
        this.i = appRes;
        this.j = z;
        this.k = new WebResAction(appRes, map, z);
    }

    @Override // com.snaptube.player_guide.resAction.d
    public boolean k() {
        return this.k.k();
    }

    @Override // com.snaptube.player_guide.resAction.d
    public boolean l(Context context) {
        cr3.f(context, "context");
        if (super.l(context)) {
            return true;
        }
        com.snaptube.player_guide.resAction.c cVar = new com.snaptube.player_guide.resAction.c(this.i, h(), this.j);
        if (cVar.k() && cVar.l(context)) {
            return true;
        }
        if (this.k.k()) {
            return this.k.l(context);
        }
        bz2 bz2Var = new bz2(this.i, h(), this.j);
        if (bz2Var.k()) {
            return bz2Var.l(context);
        }
        return false;
    }
}
