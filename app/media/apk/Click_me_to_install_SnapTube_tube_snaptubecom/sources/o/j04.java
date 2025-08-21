package o;

import android.content.Context;
import android.content.Intent;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.configs.Config;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public final class j04 {
    public static final j04 a = new j04();

    public static final void b(Context context) {
        cr3.f(context, "context");
        if (fm.a.f()) {
            c(context);
        }
    }

    public static final void c(final Context context) {
        cr3.f(context, "context");
        if (Config.x3()) {
            fm fmVar = fm.a;
            if (fmVar.h() != null) {
                try {
                    final Intent parseUri = Intent.parseUri(fmVar.h(), 1);
                    long g = fmVar.g();
                    if (g <= 0) {
                        NavigationManager.q1(context, parseUri);
                    } else {
                        q18.a.postDelayed(new Runnable() { // from class: o.i04
                            @Override // java.lang.Runnable
                            public final void run() {
                                j04.d(context, parseUri);
                            }
                        }, g);
                    }
                } catch (Exception e) {
                    ProductionEnv.throwExceptForDebugging(e);
                }
            }
        }
    }

    public static final void d(Context context, Intent intent) {
        cr3.f(context, "$context");
        NavigationManager.q1(context, intent);
    }
}
