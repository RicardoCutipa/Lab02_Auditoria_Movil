package o;

import android.app.ApplicationExitInfo;
import android.content.Context;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Executor;
/* loaded from: classes2.dex */
public class f57 {
    public final a71 a;
    public final m71 b;
    public final bd1 c;
    public final ma4 d;
    public final zg8 e;

    public f57(a71 a71Var, m71 m71Var, bd1 bd1Var, ma4 ma4Var, zg8 zg8Var) {
        this.a = a71Var;
        this.b = m71Var;
        this.c = bd1Var;
        this.d = ma4Var;
        this.e = zg8Var;
    }

    public static CrashlyticsReport.a e(ApplicationExitInfo applicationExitInfo) {
        String applicationExitInfo2;
        int importance;
        String processName;
        int reason;
        long timestamp;
        int pid;
        long pss;
        long rss;
        InputStream traceInputStream;
        String str = null;
        try {
            traceInputStream = applicationExitInfo.getTraceInputStream();
            if (traceInputStream != null) {
                str = f(traceInputStream);
            }
        } catch (IOException e) {
            jb4 f = jb4.f();
            StringBuilder sb = new StringBuilder();
            sb.append("Could not get input trace in application exit info: ");
            applicationExitInfo2 = applicationExitInfo.toString();
            sb.append(applicationExitInfo2);
            sb.append(" Error: ");
            sb.append(e);
            f.k(sb.toString());
        }
        CrashlyticsReport.a.AbstractC0246a a = CrashlyticsReport.a.a();
        importance = applicationExitInfo.getImportance();
        CrashlyticsReport.a.AbstractC0246a b = a.b(importance);
        processName = applicationExitInfo.getProcessName();
        CrashlyticsReport.a.AbstractC0246a d = b.d(processName);
        reason = applicationExitInfo.getReason();
        CrashlyticsReport.a.AbstractC0246a f2 = d.f(reason);
        timestamp = applicationExitInfo.getTimestamp();
        CrashlyticsReport.a.AbstractC0246a h = f2.h(timestamp);
        pid = applicationExitInfo.getPid();
        CrashlyticsReport.a.AbstractC0246a c = h.c(pid);
        pss = applicationExitInfo.getPss();
        CrashlyticsReport.a.AbstractC0246a e2 = c.e(pss);
        rss = applicationExitInfo.getRss();
        return e2.g(rss).i(str).a();
    }

    public static String f(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[FragmentTransaction.TRANSIT_EXIT_MASK];
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                return byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
            }
        }
    }

    public static f57 g(Context context, hi3 hi3Var, zh2 zh2Var, tn tnVar, ma4 ma4Var, zg8 zg8Var, nm7 nm7Var, x57 x57Var, hf5 hf5Var) {
        return new f57(new a71(context, hi3Var, tnVar, nm7Var), new m71(zh2Var, x57Var), bd1.b(context, x57Var, hf5Var), ma4Var, zg8Var);
    }

    public static List k(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(CrashlyticsReport.c.a().b((String) entry.getKey()).c((String) entry.getValue()).a());
        }
        Collections.sort(arrayList, new Comparator() { // from class: o.d57
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int m;
                m = f57.m((CrashlyticsReport.c) obj, (CrashlyticsReport.c) obj2);
                return m;
            }
        });
        return arrayList;
    }

    public static /* synthetic */ int m(CrashlyticsReport.c cVar, CrashlyticsReport.c cVar2) {
        return cVar.b().compareTo(cVar2.b());
    }

    public final CrashlyticsReport.e.d c(CrashlyticsReport.e.d dVar) {
        return d(dVar, this.d, this.e);
    }

    public final CrashlyticsReport.e.d d(CrashlyticsReport.e.d dVar, ma4 ma4Var, zg8 zg8Var) {
        CrashlyticsReport.e.d.b g = dVar.g();
        String c = ma4Var.c();
        if (c != null) {
            g.d(CrashlyticsReport.e.d.AbstractC0259d.a().b(c).a());
        } else {
            jb4.f().i("No log data to include with this event.");
        }
        List k = k(zg8Var.e());
        List k2 = k(zg8Var.f());
        if (!k.isEmpty() || !k2.isEmpty()) {
            g.b(dVar.b().g().c(xk3.a(k)).e(xk3.a(k2)).a());
        }
        return g.a();
    }

    public void h(String str, List list) {
        jb4.f().b("SessionReportingCoordinator#finalizeSessionWithNativeEvent");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            CrashlyticsReport.d.b a = ((j15) it2.next()).a();
            if (a != null) {
                arrayList.add(a);
            }
        }
        this.b.l(str, CrashlyticsReport.d.a().b(xk3.a(arrayList)).a());
    }

    public void i(long j, String str) {
        this.b.k(str, j);
    }

    public final ApplicationExitInfo j(String str, List list) {
        long timestamp;
        int reason;
        long q = this.b.q(str);
        for (Object obj : list) {
            ApplicationExitInfo a = hp2.a(obj);
            timestamp = a.getTimestamp();
            if (timestamp >= q) {
                reason = a.getReason();
                if (reason == 6) {
                    return a;
                }
            } else {
                return null;
            }
        }
        return null;
    }

    public boolean l() {
        return this.b.r();
    }

    public SortedSet n() {
        return this.b.p();
    }

    public void o(String str, long j) {
        this.b.z(this.a.d(str, j));
    }

    public final boolean p(Task task) {
        if (task.isSuccessful()) {
            n71 n71Var = (n71) task.getResult();
            jb4 f = jb4.f();
            f.b("Crashlytics report successfully enqueued to DataTransport: " + n71Var.d());
            File c = n71Var.c();
            if (c.delete()) {
                jb4 f2 = jb4.f();
                f2.b("Deleted report file: " + c.getPath());
                return true;
            }
            jb4 f3 = jb4.f();
            f3.k("Crashlytics could not delete report file: " + c.getPath());
            return true;
        }
        jb4.f().l("Crashlytics report could not be enqueued to DataTransport", task.getException());
        return false;
    }

    public final void q(Throwable th, Thread thread, String str, String str2, long j, boolean z) {
        this.b.y(c(this.a.c(th, thread, str2, j, 4, 8, z)), str, str2.equals(AppMeasurement.CRASH_ORIGIN));
    }

    public void r(Throwable th, Thread thread, String str, long j) {
        jb4 f = jb4.f();
        f.i("Persisting fatal event for session " + str);
        q(th, thread, str, AppMeasurement.CRASH_ORIGIN, j, true);
    }

    public void s(Throwable th, Thread thread, String str, long j) {
        jb4 f = jb4.f();
        f.i("Persisting non-fatal event for session " + str);
        q(th, thread, str, "error", j, false);
    }

    public void t(String str, List list, ma4 ma4Var, zg8 zg8Var) {
        ApplicationExitInfo j = j(str, list);
        if (j == null) {
            jb4 f = jb4.f();
            f.i("No relevant ApplicationExitInfo occurred during session: " + str);
            return;
        }
        CrashlyticsReport.e.d b = this.a.b(e(j));
        jb4 f2 = jb4.f();
        f2.b("Persisting anr for session " + str);
        this.b.y(d(b, ma4Var, zg8Var), str, true);
    }

    public void u() {
        this.b.i();
    }

    public Task v(Executor executor) {
        return w(executor, null);
    }

    public Task w(Executor executor, String str) {
        boolean z;
        List<n71> w = this.b.w();
        ArrayList arrayList = new ArrayList();
        for (n71 n71Var : w) {
            if (str == null || str.equals(n71Var.d())) {
                bd1 bd1Var = this.c;
                if (str != null) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(bd1Var.c(n71Var, z).continueWith(executor, new Continuation() { // from class: o.e57
                    @Override // com.google.android.gms.tasks.Continuation
                    public final Object then(Task task) {
                        boolean p;
                        p = f57.this.p(task);
                        return Boolean.valueOf(p);
                    }
                }));
            }
        }
        return Tasks.whenAll(arrayList);
    }
}
