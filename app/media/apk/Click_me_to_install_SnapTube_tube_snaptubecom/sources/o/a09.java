package o;

import android.app.Application;
import android.os.Build;
import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import o.sz;
/* loaded from: classes4.dex */
public final class a09 implements sz {
    public boolean a;

    public a09(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.a) {
                if (Build.VERSION.SDK_INT == 30 && pl6.n()) {
                    return;
                }
                zz8.b((Application) GlobalConfig.getAppContext());
            }
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging(e);
        }
    }

    @Override // o.vg3
    public String tag() {
        return "WebViewResourceSetTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
