package o;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.util.List;
/* loaded from: classes5.dex */
public abstract class rs {
    public static final List a = vu0.m("2201117TG", "2201117TL", "2201117SG");

    public static final float a(long j) {
        return (((float) j) * 1.0f) / ((float) ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
    }

    public static final String b(String str) {
        try {
            s20 s20Var = s20.a;
            PackageManager packageManager = s20Var.a().getPackageManager();
            cr3.c(str);
            return packageManager.getPackageInfo(str, 129).applicationInfo.loadLabel(c(s20Var.a())).toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static final PackageManager c(Context context) {
        cr3.f(context, "context");
        PackageManager packageManager = context.getPackageManager();
        cr3.e(packageManager, "context.packageManager");
        return packageManager;
    }

    public static final boolean d() {
        if (Build.VERSION.SDK_INT >= 26) {
            return true;
        }
        return false;
    }

    public static final boolean e() {
        if (Build.VERSION.SDK_INT >= 30) {
            return true;
        }
        return false;
    }

    public static final boolean f() {
        return a.contains(Build.MODEL);
    }
}
