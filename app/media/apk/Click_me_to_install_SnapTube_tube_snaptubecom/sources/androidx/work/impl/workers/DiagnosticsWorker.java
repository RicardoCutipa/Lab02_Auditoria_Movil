package androidx.work.impl.workers;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.c59;
import o.g59;
import o.gb4;
import o.p59;
import o.q59;
import o.u59;
import o.xu7;
import o.yu7;
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class DiagnosticsWorker extends Worker {
    public static final String a = gb4.f("DiagnosticsWrkr");

    public DiagnosticsWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public static String a(p59 p59Var, String str, Integer num, String str2) {
        return String.format("\n%s\t %s\t %s\t %s\t %s\t %s\t", p59Var.a, p59Var.c, num, p59Var.b.name(), str, str2);
    }

    public static String c(g59 g59Var, u59 u59Var, yu7 yu7Var, List list) {
        String str;
        Integer num;
        StringBuilder sb = new StringBuilder();
        if (Build.VERSION.SDK_INT >= 23) {
            str = "Job Id";
        } else {
            str = "Alarm Id";
        }
        sb.append(String.format("\n Id \t Class Name\t %s\t State\t Unique Name\t Tags\t", str));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            p59 p59Var = (p59) it2.next();
            xu7 a2 = yu7Var.a(p59Var.a);
            if (a2 != null) {
                num = Integer.valueOf(a2.b);
            } else {
                num = null;
            }
            sb.append(a(p59Var, TextUtils.join(RequestTimeModel.DELIMITER, g59Var.a(p59Var.a)), num, TextUtils.join(RequestTimeModel.DELIMITER, u59Var.b(p59Var.a))));
        }
        return sb.toString();
    }

    @Override // androidx.work.Worker
    public ListenableWorker.a doWork() {
        WorkDatabase u = c59.q(getApplicationContext()).u();
        q59 r = u.r();
        g59 p = u.p();
        u59 s = u.s();
        yu7 o2 = u.o();
        List c = r.c(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        List p2 = r.p();
        List j = r.j(200);
        if (c != null && !c.isEmpty()) {
            gb4 c2 = gb4.c();
            String str = a;
            c2.d(str, "Recently completed work:\n\n", new Throwable[0]);
            gb4.c().d(str, c(p, s, o2, c), new Throwable[0]);
        }
        if (p2 != null && !p2.isEmpty()) {
            gb4 c3 = gb4.c();
            String str2 = a;
            c3.d(str2, "Running work:\n\n", new Throwable[0]);
            gb4.c().d(str2, c(p, s, o2, p2), new Throwable[0]);
        }
        if (j != null && !j.isEmpty()) {
            gb4 c4 = gb4.c();
            String str3 = a;
            c4.d(str3, "Enqueued work:\n\n", new Throwable[0]);
            gb4.c().d(str3, c(p, s, o2, j), new Throwable[0]);
        }
        return ListenableWorker.a.c();
    }
}
