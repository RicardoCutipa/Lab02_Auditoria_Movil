package o;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.snaptube.premium.base.ui.R$style;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public abstract class y41 {
    public static final c51 a(Context context, int i) {
        cr3.f(context, "<this>");
        c51 c51Var = new c51(context, i);
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.uiMode = (configuration.uiMode & (-49)) | 32;
        c51Var.a(configuration);
        return c51Var;
    }

    public static /* synthetic */ c51 b(Context context, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = R$style.DayNight;
        }
        return a(context, i);
    }

    public static final ColorDrawable c(Context context, int i) {
        cr3.f(context, "<this>");
        return new ColorDrawable(ContextCompat.getColor(context, i));
    }

    public static final int d(Context context, int i) {
        cr3.f(context, "<this>");
        return ContextCompat.getColor(context, i);
    }

    public static final Drawable e(Context context, int i) {
        cr3.f(context, "<this>");
        return ln.b(context, i);
    }

    public static final void f(Context context, Intent intent) {
        cr3.f(context, "<this>");
        if (intent == null) {
            return;
        }
        try {
            if (context.getPackageManager().resolveActivity(intent, 0) == null) {
                ProductionEnv.w("ContextExt", "can not found activity");
            } else {
                context.startActivity(intent);
            }
        } catch (Exception e) {
            ProductionEnv.errorLog("ContextExt", e);
        }
    }
}
