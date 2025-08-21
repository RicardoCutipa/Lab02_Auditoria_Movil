package o;

import android.content.Context;
import com.snaptube.premium.share.SharePopupFragment;
/* loaded from: classes4.dex */
public class gb6 extends v77 {
    public gb6(SharePopupFragment.ShareType shareType, uo1 uo1Var) {
        super(shareType, uo1Var.a, null);
        k(new y67(uo1Var.c, uo1Var.b));
    }

    public static boolean s(Context context, uo1 uo1Var) {
        if (!uo1Var.a.p()) {
            return false;
        }
        return ho3.k(context, uo1Var.c);
    }

    @Override // o.v77
    public boolean q() {
        f77 f77Var;
        y67 y67Var;
        if (this.a != SharePopupFragment.ShareType.TYPE_UNKNOWN && (f77Var = this.b) != null && f77Var.p() && (y67Var = this.c) != null && y67Var.g(true)) {
            return true;
        }
        return false;
    }

    @Override // o.v77
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
