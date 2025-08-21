package o;

import android.content.Context;
import android.content.pm.PackageInfo;
/* loaded from: classes2.dex */
public class tn {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final jl1 g;

    public tn(String str, String str2, String str3, String str4, String str5, String str6, jl1 jl1Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = jl1Var;
    }

    public static tn a(Context context, hi3 hi3Var, String str, String str2, jl1 jl1Var) {
        String packageName = context.getPackageName();
        String g = hi3Var.g();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String num = Integer.toString(packageInfo.versionCode);
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = "0.0";
        }
        return new tn(str, str2, g, packageName, num, str3, jl1Var);
    }
}
