package o;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.nio.charset.Charset;
/* loaded from: classes2.dex */
public class bd1 {
    public static final h71 c = new h71();
    public static final String d = e("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");
    public static final String e = e("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");
    public static final a88 f = new a88() { // from class: o.ad1
        @Override // o.a88
        public final Object apply(Object obj) {
            byte[] d2;
            d2 = bd1.d((CrashlyticsReport) obj);
            return d2;
        }
    };
    public final xh6 a;
    public final a88 b;

    public bd1(xh6 xh6Var, a88 a88Var) {
        this.a = xh6Var;
        this.b = a88Var;
    }

    public static bd1 b(Context context, x57 x57Var, hf5 hf5Var) {
        d98.f(context);
        q88 g = d98.c().g(new cf0(d, e));
        k32 b = k32.b("json");
        a88 a88Var = f;
        return new bd1(new xh6(g.a("FIREBASE_CRASHLYTICS_REPORT", CrashlyticsReport.class, b, a88Var), x57Var.b(), hf5Var), a88Var);
    }

    public static /* synthetic */ byte[] d(CrashlyticsReport crashlyticsReport) {
        return c.E(crashlyticsReport).getBytes(Charset.forName("UTF-8"));
    }

    public static String e(String str, String str2) {
        int length = str.length() - str2.length();
        if (length >= 0 && length <= 1) {
            StringBuilder sb = new StringBuilder(str.length() + str2.length());
            for (int i = 0; i < str.length(); i++) {
                sb.append(str.charAt(i));
                if (str2.length() > i) {
                    sb.append(str2.charAt(i));
                }
            }
            return sb.toString();
        }
        throw new IllegalArgumentException("Invalid input received");
    }

    public Task c(n71 n71Var, boolean z) {
        return this.a.h(n71Var, z).getTask();
    }
}
