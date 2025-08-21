package o;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import o.di6;
/* loaded from: classes3.dex */
public class x13 {
    public static String a(ee5 ee5Var, String str) {
        return String.valueOf(FirebasePerfOkHttpClient.execute(ee5Var.a(new di6.a().s(str).g().b())).Z().k());
    }

    public static String b(String str) {
        if (str == null) {
            return "";
        }
        String[] split = str.split("\\/");
        if (split.length < 2) {
            return "";
        }
        return split[split.length - 2].replace("zapee-", "");
    }

    public static String c(ee5 ee5Var, String str) {
        try {
            return b(a(ee5Var, str));
        } catch (Exception e) {
            e.printStackTrace();
            return "null";
        }
    }
}
