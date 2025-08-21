package o;

import androidx.lifecycle.LiveData;
import com.snaptube.premium.viewmodel.UiDarkConfig;
/* loaded from: classes4.dex */
public final class mc8 extends gt8 {
    public final cz4 a;
    public final LiveData b;

    public mc8() {
        cz4 cz4Var = new cz4();
        this.a = cz4Var;
        this.b = cz4Var;
    }

    public final LiveData s() {
        return this.b;
    }

    public final void t(UiDarkConfig uiDarkConfig) {
        cr3.f(uiDarkConfig, "isDark");
        if (!cr3.a(uiDarkConfig, this.a.f())) {
            this.a.p(uiDarkConfig);
        }
    }
}
