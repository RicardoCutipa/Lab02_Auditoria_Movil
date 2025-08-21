package o;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.util.ProductionEnv;
import java.text.DecimalFormat;
/* loaded from: classes4.dex */
public class uf7 {
    public static String b;
    public static final a a = new a();
    public static String c = "";
    public static int d = 6060000;

    /* loaded from: classes4.dex */
    public static class a extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public DecimalFormat initialValue() {
            return e08.s("###,###");
        }

        public a() {
        }
    }

    public static String a(Context context) {
        if (TextUtils.isEmpty(c)) {
            c = q46.a(context);
        }
        return c;
    }

    public static String b(Context context, boolean z) {
        PackageInfo packageInfo;
        if (!TextUtils.isEmpty(b) && !"unknown".equals(b)) {
            return b;
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
        } catch (Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
            b = "unknown";
        }
        if (!PhoenixApplication.S(context)) {
            if (z) {
                return am.c(context);
            }
            return cj0.m(packageInfo);
        }
        b = cj0.m(packageInfo);
        return b;
    }

    public static boolean c(Context context, boolean z) {
        String b2 = b(context, z);
        if (!TextUtils.isEmpty(b2) && !TextUtils.equals(b2, "unknown")) {
            return !"be135353437d704f3a37e2b413d040a5ddff4f19".equalsIgnoreCase(b2);
        }
        return false;
    }

    public static String d(int i, Context context) {
        if (context == null) {
            context = PhoenixApplication.y();
        }
        return context.getString(i, context.getString(R.string.app_name));
    }
}
