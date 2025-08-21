package c3;

import android.os.Build;
/* compiled from: InterceptPkg.kt */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static String f397a;

    static {
        String str;
        if (Build.VERSION.SDK_INT <= 24) {
            str = "no_need_intercept";
        } else {
            str = "none";
        }
        f397a = str;
    }
}
