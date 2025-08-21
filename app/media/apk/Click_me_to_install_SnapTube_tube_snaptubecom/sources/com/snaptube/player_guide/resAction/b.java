package com.snaptube.player_guide.resAction;

import android.content.Context;
import com.snaptube.player_guide.strategy.model.AppRes;
import java.util.Map;
import o.bz2;
import o.cr3;
import o.nf1;
/* loaded from: classes3.dex */
public final class b extends d {
    public static final a k = new a(null);
    public final AppRes i;
    public final boolean j;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppRes appRes, Map map, boolean z) {
        super(appRes, map, z);
        cr3.f(appRes, "appRes");
        this.i = appRes;
        this.j = z;
    }

    @Override // com.snaptube.player_guide.resAction.d
    public boolean l(Context context) {
        cr3.f(context, "context");
        if (super.l(context)) {
            return true;
        }
        c cVar = new c(this.i, h(), this.j);
        if (cVar.k() && cVar.l(context)) {
            return true;
        }
        bz2 bz2Var = new bz2(this.i, h(), this.j);
        if (bz2Var.k()) {
            return bz2Var.l(context);
        }
        return false;
    }
}
