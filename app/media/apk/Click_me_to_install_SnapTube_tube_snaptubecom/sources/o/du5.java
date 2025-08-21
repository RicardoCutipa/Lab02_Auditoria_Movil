package o;

import android.os.Build;
import com.mobiuspace.framework.launchconductor.Policy;
import com.phoenix.utils.ThreadPool;
import com.snaptube.premium.app.PhoenixApplication;
import kotlin.text.StringsKt__StringsKt;
import o.jh4;
/* loaded from: classes4.dex */
public final class du5 implements jh4 {
    public static final void c(j10 j10Var) {
        j10Var.M0();
    }

    public final void b() {
        final j10 j10Var = (j10) fb1.a(PhoenixApplication.y());
        if (Build.VERSION.SDK_INT <= 22) {
            String str = Build.MANUFACTURER;
            cr3.e(str, "MANUFACTURER");
            if (StringsKt__StringsKt.P(str, "SAMSUNG", true)) {
                j10Var.M0();
                return;
            }
        }
        ThreadPool.a(new Runnable() { // from class: o.cu5
            @Override // java.lang.Runnable
            public final void run() {
                du5.c(j10.this);
            }
        });
    }

    @Override // java.lang.Runnable
    public void run() {
        b();
    }

    @Override // o.vg3
    public String tag() {
        return "PlayerGuideInitTask";
    }

    @Override // o.vg3
    public Policy x() {
        return jh4.a.a(this);
    }
}
