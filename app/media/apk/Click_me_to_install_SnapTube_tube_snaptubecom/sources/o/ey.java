package o;

import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
/* loaded from: classes4.dex */
public final class ey implements ie3 {
    public static final ey a = new ey();

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(ie3 ie3Var) {
        return 1;
    }

    @Override // o.ie3
    public boolean e(ie3 ie3Var) {
        if (this == ie3Var) {
            return true;
        }
        return false;
    }

    @Override // o.ie3
    public String getAlias() {
        String string = PhoenixApplication.B().getString(R.string.auto);
        cr3.e(string, "getInstance().getString(…oujia.base.R.string.auto)");
        return string;
    }

    @Override // o.ie3
    public int getQualityId() {
        return Integer.MAX_VALUE;
    }

    @Override // o.ie3
    public boolean z() {
        return false;
    }
}
