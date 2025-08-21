package o;

import android.content.Context;
import android.content.Intent;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
/* loaded from: classes2.dex */
public final class af7 {
    public static final a a = new a(null);

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public final Intent a(Context context, String str, String str2) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setPackage(GlobalConfig.getSnapCleanerPackageName(go3.d));
            intent.setFlags(268435456);
            intent.putExtra("app_start_pos", "st_guide");
            intent.putExtra("clean_from", str);
            intent.putExtra("fragment_name", str2);
            return intent;
        }

        public final void b(Context context, Intent intent) {
            if (context == null) {
                return;
            }
            try {
                if (intent.resolveActivity(context.getPackageManager()) == null) {
                    return;
                }
                context.startActivity(intent);
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging("StartActivityException", e);
            }
        }

        public void c(Context context, String str, String str2) {
            cr3.f(context, "context");
            b(context, a(context, str, str2));
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static void a(Context context, String str, String str2) {
        a.c(context, str, str2);
    }
}
