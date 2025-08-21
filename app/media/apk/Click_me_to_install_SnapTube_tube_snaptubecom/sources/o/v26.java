package o;

import android.os.Build;
import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.premium.app.PhoenixApplication;
import o.sz;
/* loaded from: classes4.dex */
public final class v26 implements sz {
    @Override // java.lang.Runnable
    public void run() {
        if (Build.VERSION.SDK_INT >= 25) {
            h97.a.a().m();
        }
        PhoenixApplication.B().K().p();
    }

    @Override // o.vg3
    public String tag() {
        return "PreloadExploreDataTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
