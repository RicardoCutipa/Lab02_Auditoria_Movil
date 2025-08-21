package o;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
/* loaded from: classes4.dex */
public class n24 {
    public static void a(Context context, i24 i24Var) {
        if (context != null && i24Var != null) {
            Activity i = vv7.i(context);
            if (i instanceof AppCompatActivity) {
                ((AppCompatActivity) i).getLifecycle().a(i24Var);
            }
        }
    }

    public static void b(Context context, i24 i24Var) {
        if (context != null && i24Var != null) {
            Activity i = vv7.i(context);
            if (i instanceof AppCompatActivity) {
                ((AppCompatActivity) i).getLifecycle().d(i24Var);
            }
        }
    }
}
