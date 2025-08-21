package o;

import android.text.TextUtils;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import o.di6;
/* loaded from: classes4.dex */
public class q73 {
    public static void a(ee5 ee5Var, String str, kg0 kg0Var) {
        if (ee5Var != null && !TextUtils.isEmpty(str)) {
            FirebasePerfOkHttpClient.enqueue(ee5Var.y().c().a(new di6.a().s(str).d().b()), kg0Var);
        }
    }
}
