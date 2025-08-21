package i3;

import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import com.nemo.vidmate.MyApplication;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import x2.c;
import y4.g;
/* compiled from: DaySampleStatisticsHost.kt */
/* loaded from: classes.dex */
public final class c implements x2.c {

    /* renamed from: b  reason: collision with root package name */
    public static String f1904b = "";

    /* renamed from: c  reason: collision with root package name */
    public static Handler f1905c;

    /* renamed from: d  reason: collision with root package name */
    public static HandlerThread f1906d;

    /* renamed from: f  reason: collision with root package name */
    public static final y2.a f1907f;

    /* renamed from: a  reason: collision with root package name */
    public static final c f1903a = new c();
    public static final q4.f e = c1.a.m(a.f1908a);

    /* compiled from: DaySampleStatisticsHost.kt */
    /* loaded from: classes.dex */
    public static final class a extends g implements x4.a<SharedPreferences> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f1908a = new a();

        public a() {
            super(0);
        }

        @Override // x4.a
        public final SharedPreferences invoke() {
            return MyApplication.f1031g.getSharedPreferences("host_day_sample_s", 0);
        }
    }

    static {
        HandlerThread handlerThread = new HandlerThread("h-DaySS");
        f1906d = handlerThread;
        handlerThread.start();
        HandlerThread handlerThread2 = f1906d;
        y4.f.c(handlerThread2);
        f1905c = new Handler(handlerThread2.getLooper());
        y2.a aVar = new y2.a(2);
        f1907f = aVar;
        d();
        Handler handler = f1905c;
        if (handler != null) {
            handler.postDelayed(aVar, 300000L);
        }
    }

    public static SharedPreferences c() {
        return (SharedPreferences) e.a();
    }

    public static void d() {
        String str;
        boolean z5;
        try {
            str = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
            y4.f.c(str);
        } catch (Exception e6) {
            e6.printStackTrace();
            str = "";
        }
        String str2 = f1904b;
        boolean z6 = false;
        if (str2.length() == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            str2 = c().getString("k_day", f1904b);
            if (str2 == null) {
                str2 = f1904b;
            }
            y4.f.c(str2);
        }
        f1904b = str2;
        if (str2.length() == 0) {
            z6 = true;
        }
        if (z6 || !y4.f.a(f1904b, str)) {
            StringBuilder c6 = c.b.c("DaySampleStatisticsHost, updateStorage, date: ");
            c6.append(f1904b);
            c6.append(", today: ");
            c6.append(str);
            y4.f.f(c6.toString(), "msg");
            f1904b = str;
            c().edit().putString("k_day", f1904b).apply();
        }
        SharedPreferences.Editor edit = c().edit();
        Map<String, ?> all = c().getAll();
        y4.f.e(all, "getAll(...)");
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (!y4.f.a(entry.getKey(), "k_day")) {
                String key = entry.getKey();
                y4.f.e(key, "<get-key>(...)");
                String str3 = f1904b;
                y4.f.f(str3, "suffix");
                if (!key.endsWith(str3)) {
                    edit.remove(entry.getKey());
                }
            }
        }
        edit.apply();
    }

    @Override // x2.c
    public final int a(w2.a aVar) {
        return c().getInt(c.a.a(this, "day", aVar, f1904b), 0);
    }

    @Override // x2.c
    public final void b(w2.a aVar) {
        c().edit().putInt(c.a.a(this, "day", aVar, f1904b), a(aVar) + 1).apply();
    }

    @Override // x2.c
    public final String name() {
        return "DaySampleStatisticsHost";
    }
}
