package o;

import android.content.Context;
import com.snaptube.ad.guardian.GuardianManager;
import o.cv4;
/* loaded from: classes2.dex */
public final class sw1 implements cv4 {
    public final Context a;

    public sw1(Context context) {
        cr3.f(context, "mContext");
        this.a = context;
    }

    @Override // o.cv4
    /* renamed from: c */
    public cv4.a b(ko koVar, int i, int i2, pj5 pj5Var) {
        cr3.f(koVar, GuardianManager.MODEL);
        cr3.f(pj5Var, "options");
        return new cv4.a(new tc5(koVar.b()), new mw1(this.a, koVar));
    }

    @Override // o.cv4
    /* renamed from: d */
    public boolean a(ko koVar) {
        cr3.f(koVar, GuardianManager.MODEL);
        return true;
    }
}
