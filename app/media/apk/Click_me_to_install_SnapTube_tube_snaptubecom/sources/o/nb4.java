package o;

import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import java.lang.reflect.Method;
import java.util.Map;
/* loaded from: classes3.dex */
public class nb4 {
    public Object a;
    public Method b;
    public boolean c;
    public ThreadLocal d;

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ SiteExtractLog b;

        public a(String str, SiteExtractLog siteExtractLog) {
            this.a = str;
            this.b = siteExtractLog;
        }

        @Override // java.lang.Runnable
        public void run() {
            nb4.this.e(this.a, this.b.getExtractInfo());
        }
    }

    /* loaded from: classes3.dex */
    public static class b {
        public static nb4 a = new nb4(null);
    }

    public /* synthetic */ nb4(a aVar) {
        this();
    }

    public static nb4 d() {
        return b.a;
    }

    public void b(String str, String str2) {
        if (!zw5.a(ax5.a())) {
            return;
        }
        g();
        if (f()) {
            SiteExtractLog siteExtractLog = (SiteExtractLog) this.d.get();
            if (siteExtractLog == null) {
                siteExtractLog = new SiteExtractLog();
                this.d.set(siteExtractLog);
            }
            siteExtractLog.putInfo(str, str2);
        }
    }

    public void c(String str) {
        SiteExtractLog siteExtractLog;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        g();
        if (f() && (siteExtractLog = (SiteExtractLog) this.d.get()) != null) {
            this.d.set(null);
            db2.a(new a(str, siteExtractLog));
        }
    }

    public final void e(String str, Map map) {
        Object obj;
        Method method = this.b;
        if (method != null && (obj = this.a) != null) {
            try {
                method.invoke(obj, str, map);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public final boolean f() {
        if (this.a != null && this.b != null) {
            return true;
        }
        return false;
    }

    public final void g() {
        if (this.c) {
            return;
        }
        try {
            Class<?> loadClass = ax5.a().getClassLoader().loadClass("com.phoenix.slog.SnapTubeLogger");
            Method declaredMethod = loadClass.getDeclaredMethod("sLogTracker", null);
            declaredMethod.setAccessible(true);
            this.a = declaredMethod.invoke(null, null);
            this.b = loadClass.getDeclaredMethod("logExtractUrlFail", String.class, Map.class);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.c = true;
    }

    public nb4() {
        this.c = false;
        this.d = new ThreadLocal();
    }
}
