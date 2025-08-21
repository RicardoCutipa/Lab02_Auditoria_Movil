package o;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.mbridge.msdk.MBridgeConstans;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
/* loaded from: classes2.dex */
public class a71 {
    public static final Map e;
    public static final String f;
    public final Context a;
    public final hi3 b;
    public final tn c;
    public final nm7 d;

    static {
        HashMap hashMap = new HashMap();
        e = hashMap;
        hashMap.put("armeabi", 5);
        hashMap.put("armeabi-v7a", 6);
        hashMap.put("arm64-v8a", 9);
        hashMap.put("x86", 0);
        hashMap.put("x86_64", 1);
        f = String.format(Locale.US, "Crashlytics Android SDK/%s", "18.2.10");
    }

    public a71(Context context, hi3 hi3Var, tn tnVar, nm7 nm7Var) {
        this.a = context;
        this.b = hi3Var;
        this.c = tnVar;
        this.d = nm7Var;
    }

    public static int e() {
        Integer num;
        String str = Build.CPU_ABI;
        if (TextUtils.isEmpty(str) || (num = (Integer) e.get(str.toLowerCase(Locale.US))) == null) {
            return 7;
        }
        return num.intValue();
    }

    public final CrashlyticsReport.b a() {
        return CrashlyticsReport.b().h("18.2.10").d(this.c.a).e(this.b.a()).b(this.c.e).c(this.c.f).g(4);
    }

    public CrashlyticsReport.e.d b(CrashlyticsReport.a aVar) {
        int i = this.a.getResources().getConfiguration().orientation;
        return CrashlyticsReport.e.d.a().f("anr").e(aVar.h()).b(h(i, aVar)).c(j(i)).a();
    }

    public CrashlyticsReport.e.d c(Throwable th, Thread thread, String str, long j, int i, int i2, boolean z) {
        int i3 = this.a.getResources().getConfiguration().orientation;
        return CrashlyticsReport.e.d.a().f(str).e(j).b(i(i3, new o98(th, this.d), thread, i, i2, z)).c(j(i3)).a();
    }

    public CrashlyticsReport d(String str, long j) {
        return a().i(r(str, j)).a();
    }

    public final CrashlyticsReport.e.d.a.b.AbstractC0249a f() {
        return CrashlyticsReport.e.d.a.b.AbstractC0249a.a().b(0L).d(0L).c(this.c.d).e(this.c.b).a();
    }

    public final xk3 g() {
        return xk3.b(f());
    }

    public final CrashlyticsReport.e.d.a h(int i, CrashlyticsReport.a aVar) {
        boolean z;
        if (aVar.b() != 100) {
            z = true;
        } else {
            z = false;
        }
        return CrashlyticsReport.e.d.a.a().b(Boolean.valueOf(z)).f(i).d(m(aVar)).a();
    }

    public final CrashlyticsReport.e.d.a i(int i, o98 o98Var, Thread thread, int i2, int i3, boolean z) {
        Boolean bool;
        boolean z2;
        ActivityManager.RunningAppProcessInfo j = CommonUtils.j(this.c.d, this.a);
        if (j != null) {
            if (j.importance != 100) {
                z2 = true;
            } else {
                z2 = false;
            }
            bool = Boolean.valueOf(z2);
        } else {
            bool = null;
        }
        return CrashlyticsReport.e.d.a.a().b(bool).f(i).d(n(o98Var, thread, i2, i3, z)).a();
    }

    public final CrashlyticsReport.e.d.c j(int i) {
        Double d;
        j90 a = j90.a(this.a);
        Float b = a.b();
        if (b != null) {
            d = Double.valueOf(b.doubleValue());
        } else {
            d = null;
        }
        int c = a.c();
        boolean o2 = CommonUtils.o(this.a);
        long s = CommonUtils.s() - CommonUtils.a(this.a);
        return CrashlyticsReport.e.d.c.a().b(d).c(c).f(o2).e(i).g(s).d(CommonUtils.b(Environment.getDataDirectory().getPath())).a();
    }

    public final CrashlyticsReport.e.d.a.b.c k(o98 o98Var, int i, int i2) {
        return l(o98Var, i, i2, 0);
    }

    public final CrashlyticsReport.e.d.a.b.c l(o98 o98Var, int i, int i2, int i3) {
        String str = o98Var.b;
        String str2 = o98Var.a;
        StackTraceElement[] stackTraceElementArr = o98Var.c;
        int i4 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        o98 o98Var2 = o98Var.d;
        if (i3 >= i2) {
            o98 o98Var3 = o98Var2;
            while (o98Var3 != null) {
                o98Var3 = o98Var3.d;
                i4++;
            }
        }
        CrashlyticsReport.e.d.a.b.c.AbstractC0252a d = CrashlyticsReport.e.d.a.b.c.a().f(str).e(str2).c(xk3.a(p(stackTraceElementArr, i))).d(i4);
        if (o98Var2 != null && i4 == 0) {
            d.b(l(o98Var2, i, i2, i3 + 1));
        }
        return d.a();
    }

    public final CrashlyticsReport.e.d.a.b m(CrashlyticsReport.a aVar) {
        return CrashlyticsReport.e.d.a.b.a().b(aVar).e(u()).c(g()).a();
    }

    public final CrashlyticsReport.e.d.a.b n(o98 o98Var, Thread thread, int i, int i2, boolean z) {
        return CrashlyticsReport.e.d.a.b.a().f(x(o98Var, thread, i, z)).d(k(o98Var, i, i2)).e(u()).c(g()).a();
    }

    public final CrashlyticsReport.e.d.a.b.AbstractC0255e.AbstractC0257b o(StackTraceElement stackTraceElement, CrashlyticsReport.e.d.a.b.AbstractC0255e.AbstractC0257b.AbstractC0258a abstractC0258a) {
        long j;
        long j2 = 0;
        if (stackTraceElement.isNativeMethod()) {
            j = Math.max(stackTraceElement.getLineNumber(), 0L);
        } else {
            j = 0;
        }
        String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
        String fileName = stackTraceElement.getFileName();
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            j2 = stackTraceElement.getLineNumber();
        }
        return abstractC0258a.e(j).f(str).b(fileName).d(j2).a();
    }

    public final xk3 p(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            arrayList.add(o(stackTraceElement, CrashlyticsReport.e.d.a.b.AbstractC0255e.AbstractC0257b.a().c(i)));
        }
        return xk3.a(arrayList);
    }

    public final CrashlyticsReport.e.a q() {
        return CrashlyticsReport.e.a.a().e(this.b.f()).g(this.c.e).d(this.c.f).f(this.b.a()).b(this.c.g.d()).c(this.c.g.e()).a();
    }

    public final CrashlyticsReport.e r(String str, long j) {
        return CrashlyticsReport.e.a().l(j).i(str).g(f).b(q()).k(t()).d(s()).h(3).a();
    }

    public final CrashlyticsReport.e.c s() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        int e2 = e();
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long s = CommonUtils.s();
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        boolean y = CommonUtils.y(this.a);
        int m = CommonUtils.m(this.a);
        String str = Build.MANUFACTURER;
        return CrashlyticsReport.e.c.a().b(e2).f(Build.MODEL).c(availableProcessors).h(s).d(blockCount).i(y).j(m).e(str).g(Build.PRODUCT).a();
    }

    public final CrashlyticsReport.e.AbstractC0260e t() {
        return CrashlyticsReport.e.AbstractC0260e.a().d(3).e(Build.VERSION.RELEASE).b(Build.VERSION.CODENAME).c(CommonUtils.z(this.a)).a();
    }

    public final CrashlyticsReport.e.d.a.b.AbstractC0253d u() {
        return CrashlyticsReport.e.d.a.b.AbstractC0253d.a().d(MBridgeConstans.ENDCARD_URL_TYPE_PL).c(MBridgeConstans.ENDCARD_URL_TYPE_PL).b(0L).a();
    }

    public final CrashlyticsReport.e.d.a.b.AbstractC0255e v(Thread thread, StackTraceElement[] stackTraceElementArr) {
        return w(thread, stackTraceElementArr, 0);
    }

    public final CrashlyticsReport.e.d.a.b.AbstractC0255e w(Thread thread, StackTraceElement[] stackTraceElementArr, int i) {
        return CrashlyticsReport.e.d.a.b.AbstractC0255e.a().d(thread.getName()).c(i).b(xk3.a(p(stackTraceElementArr, i))).a();
    }

    public final xk3 x(o98 o98Var, Thread thread, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(w(thread, o98Var.c, i));
        if (z) {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread key = entry.getKey();
                if (!key.equals(thread)) {
                    arrayList.add(v(key, this.d.a(entry.getValue())));
                }
            }
        }
        return xk3.a(arrayList);
    }
}
