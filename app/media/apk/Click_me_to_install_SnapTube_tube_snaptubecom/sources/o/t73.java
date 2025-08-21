package o;

import android.text.TextUtils;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import o.di6;
/* loaded from: classes3.dex */
public class t73 {
    public static void a(ee5 ee5Var, String str, String str2, kg0 kg0Var) {
        if (ee5Var != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            FirebasePerfOkHttpClient.enqueue(ee5Var.y().c().a(new di6.a().s(str).k(fi6.create(x21.a, str2)).b()), kg0Var);
        }
    }
}
