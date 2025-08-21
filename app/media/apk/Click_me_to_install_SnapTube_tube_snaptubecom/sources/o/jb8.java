package o;

import android.content.Context;
/* loaded from: classes5.dex */
public class jb8 {
    public static int a(Context context, int i) {
        int round = Math.round(context.getResources().getDisplayMetrics().widthPixels / i);
        if (round == 0) {
            return 1;
        }
        return round;
    }
}
