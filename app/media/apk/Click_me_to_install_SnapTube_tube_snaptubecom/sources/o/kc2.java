package o;

import android.content.Context;
import android.text.TextUtils;
import com.snaptube.premium.ffmpegkit.FFmpegKitConfig;
import com.snaptube.premium.ffmpegkit.Level;
import java.util.Map;
import java.util.concurrent.Executor;
/* loaded from: classes3.dex */
public class kc2 {
    public static String d;
    public final Context a;
    public lc2 b;
    public long c = Long.MAX_VALUE;

    public kc2(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        ea4.a(qi8.a(applicationContext));
        FFmpegKitConfig.k(Level.AV_LOG_ERROR);
    }

    public static String a(String[] strArr) {
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            sb.append(str);
            sb.append(" ");
        }
        return sb.toString().trim();
    }

    public static void f(String str) {
        d = str;
    }

    public void b(Executor executor, Map map, String[] strArr, nc2 nc2Var) {
        lc2 lc2Var = this.b;
        if (lc2Var != null && !lc2Var.h()) {
            if (nc2Var != null) {
                nc2Var.b("destory process ");
            }
            this.b.e();
        }
        if (strArr.length != 0) {
            String a = a(strArr);
            if (nc2Var != null && !TextUtils.isEmpty(a)) {
                lc2 lc2Var2 = new lc2(a, nc2Var);
                this.b = lc2Var2;
                if (executor == null) {
                    lc2Var2.execute(new Void[0]);
                    return;
                } else {
                    lc2Var2.executeOnExecutor(executor, new Void[0]);
                    return;
                }
            }
            throw new IllegalArgumentException("shell command cannot be empty");
        }
        throw new IllegalArgumentException("shell command cannot be empty");
    }

    public void c(Executor executor, String[] strArr, nc2 nc2Var) {
        b(executor, null, strArr, nc2Var);
    }

    public void d(String[] strArr, nc2 nc2Var) {
        b(null, null, strArr, nc2Var);
    }

    public void e() {
        lc2 lc2Var = this.b;
        if (lc2Var != null) {
            lc2Var.e();
        }
    }
}
