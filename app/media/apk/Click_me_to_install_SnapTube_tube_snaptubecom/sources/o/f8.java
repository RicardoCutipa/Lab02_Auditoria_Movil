package o;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.snaptube.base.BaseApplication;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.signals.SignalManager;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.ThreadPool;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import o.di6;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class f8 {
    public static volatile f8 t;
    public CountDownLatch a;
    public Context b;
    public long d;
    public AtomicInteger e;
    public Map f;
    public Map g;
    public AtomicInteger h;
    public Map i;
    public Map j;
    public boolean k;
    public n83 r;
    public final int l = 1;
    public final int m = 2;
    public final int n = 3;

    /* renamed from: o  reason: collision with root package name */
    public final int f561o = 4;
    public final int p = 5;
    public final int q = 6;
    public Runnable s = new b();
    public Handler c = new Handler(Looper.getMainLooper());

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f8.this.D();
            SharedPreferences z = f8.this.z();
            f8 f8Var = f8.this;
            f8Var.d = f8Var.z().getLong("key.time_stamp", 0L);
            f8 f8Var2 = f8.this;
            if (!f8Var2.H(f8Var2.d, System.currentTimeMillis())) {
                f8.this.N();
                f8.this.O();
            } else {
                f8.this.e.set(z.getInt("key.total_request_count", 0));
                f8.this.h.set(z.getInt("key.total_impression_count", 0));
                try {
                    JSONObject jSONObject = new JSONObject(z.getString("key.request_count_pos", ""));
                    JSONObject jSONObject2 = new JSONObject(z.getString("key.request_count_type", ""));
                    JSONObject jSONObject3 = new JSONObject(z.getString("key.impression_count_pos", ""));
                    JSONObject jSONObject4 = new JSONObject(z.getString("key.impression_count_type", ""));
                    f8 f8Var3 = f8.this;
                    f8Var3.I(jSONObject, f8Var3.f);
                    f8 f8Var4 = f8.this;
                    f8Var4.I(jSONObject2, f8Var4.g);
                    f8 f8Var5 = f8.this;
                    f8Var5.I(jSONObject3, f8Var5.i);
                    f8 f8Var6 = f8.this;
                    f8Var6.I(jSONObject4, f8Var6.j);
                    ProductionEnv.debugLog("AdDirectLogHelper", "init data, request count by placement id: " + f8.this.f.toString());
                    ProductionEnv.debugLog("AdDirectLogHelper", "init data, request count by request type: " + f8.this.g.toString());
                    ProductionEnv.debugLog("AdDirectLogHelper", "init data, impression count by placement id: " + f8.this.i.toString());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            f8.this.a.countDown();
        }
    }

    /* loaded from: classes3.dex */
    public class b implements Runnable {

        /* loaded from: classes3.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    f8.this.z().edit().putLong("key.time_stamp", System.currentTimeMillis()).putInt("key.total_request_count", f8.this.e.get()).putInt("key.total_impression_count", f8.this.h.get()).putString("key.request_count_pos", new JSONObject(f8.this.f).toString()).putString("key.request_count_type", new JSONObject(f8.this.g).toString()).putString("key.impression_count_pos", new JSONObject(f8.this.i).toString()).putString("key.impression_count_type", new JSONObject(f8.this.j).toString()).commit();
                } catch (Exception e) {
                    ProductionEnv.throwExceptForDebugging("ToJsonException", e);
                }
            }
        }

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ThreadPool.a(new a());
        }
    }

    public f8(Context context) {
        this.b = context;
        C();
    }

    public static f8 y() {
        if (t == null) {
            synchronized (f8.class) {
                try {
                    if (t == null) {
                        t = new f8(BaseApplication.d());
                    }
                } finally {
                }
            }
        }
        return t;
    }

    public final String A(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (G(str)) {
            return "MoAdx";
        }
        if (!E(str)) {
            return null;
        }
        return "MoDirect";
    }

    public void B(n83 n83Var) {
        this.r = n83Var;
    }

    public final void C() {
        this.f = new ConcurrentHashMap();
        this.g = new ConcurrentHashMap();
        this.i = new ConcurrentHashMap();
        this.j = new ConcurrentHashMap();
        this.e = new AtomicInteger(0);
        this.h = new AtomicInteger(0);
        this.a = new CountDownLatch(1);
        ThreadPool.a(new a());
    }

    public void D() {
        boolean z;
        if (GlobalConfig.getFirstLaunchAppDay() == 0) {
            z = true;
        } else {
            z = false;
        }
        this.k = z;
    }

    public final boolean E(String str) {
        try {
            return str.matches(GlobalConfig.getAdxPlacementIdRegex(".*_adx$"));
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final boolean F(String str) {
        n83 n83Var = this.r;
        if (n83Var != null) {
            return n83Var.o(str);
        }
        return false;
    }

    public final boolean G(String str) {
        try {
            return str.matches(GlobalConfig.getDirectPlacementIdRegex(".*_dt$"));
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final boolean H(long j, long j2) {
        if (Math.abs(j - j2) < SignalManager.TWENTY_FOUR_HOURS_MILLIS && P(j) == P(j2)) {
            return true;
        }
        return false;
    }

    public final void I(JSONObject jSONObject, Map map) {
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            map.put(next, (Integer) jSONObject.opt(next));
        }
    }

    public final /* synthetic */ void J(Map map, String str) {
        try {
            gk6 execute = FirebasePerfOkHttpClient.execute(ke5.a(this.b).a(new di6.a().s(str).k(fi6.create(d03.h(map), x21.a)).b()));
            if (execute != null) {
                execute.close();
            }
        } catch (Exception unused) {
        }
    }

    public void K(final String str, final Map map) {
        if (!TextUtils.isEmpty(str) && map != null && map.size() != 0) {
            o18.h(new Runnable() { // from class: o.e8
                @Override // java.lang.Runnable
                public final void run() {
                    f8.this.J(map, str);
                }
            });
        }
    }

    public void L(String str, String str2, String str3) {
        int intValue;
        if (!G(str2)) {
            return;
        }
        q();
        if (!H(this.d, System.currentTimeMillis())) {
            N();
        }
        this.h.incrementAndGet();
        Integer num = (Integer) this.i.get(str2);
        int i = 1;
        if (num == null) {
            intValue = 1;
        } else {
            intValue = num.intValue() + 1;
        }
        this.i.put(str2, Integer.valueOf(intValue));
        Integer num2 = (Integer) this.j.get(str3);
        if (num2 != null) {
            i = 1 + num2.intValue();
        }
        this.j.put(str3, Integer.valueOf(i));
        O();
    }

    public void M(String str, String str2, String str3) {
        int intValue;
        if (!G(str)) {
            return;
        }
        q();
        if (!H(this.d, System.currentTimeMillis())) {
            N();
        }
        this.e.incrementAndGet();
        Integer num = (Integer) this.f.get(str);
        int i = 1;
        if (num == null) {
            intValue = 1;
        } else {
            intValue = num.intValue() + 1;
        }
        this.f.put(str, Integer.valueOf(intValue));
        Integer num2 = (Integer) this.g.get(str3);
        if (num2 != null) {
            i = 1 + num2.intValue();
        }
        this.g.put(str3, Integer.valueOf(i));
        O();
    }

    public final void N() {
        this.e.set(0);
        this.h.set(0);
        this.f.clear();
        this.g.clear();
        this.i.clear();
        this.j.clear();
        this.d = System.currentTimeMillis();
    }

    public final synchronized void O() {
        this.c.removeCallbacks(this.s);
        this.c.post(this.s);
    }

    public final long P(long j) {
        return (j + TimeZone.getDefault().getOffset(j)) / SignalManager.TWENTY_FOUR_HOURS_MILLIS;
    }

    public Map p(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        HashMap hashMap = new HashMap(32);
        hashMap.put("ad_request_direct_times", Integer.valueOf(v()));
        hashMap.put("ad_pos_request_direct_times", Integer.valueOf(w(str2)));
        hashMap.put("ad_type_request_direct_times", Integer.valueOf(x(str3)));
        hashMap.put("ad_exp_direct_times", Integer.valueOf(s()));
        hashMap.put("ad_pos_exp_direct_times", Integer.valueOf(t(str2)));
        hashMap.put("ad_type_exp_direct_times", Integer.valueOf(u(str3)));
        hashMap.put("client_request_time", Long.valueOf(System.currentTimeMillis()));
        hashMap.put("request_type", str3);
        hashMap.put("is_config_pre_request", Boolean.valueOf(F(str)));
        hashMap.put("waterfall_config_id", str5);
        hashMap.put("server_waterfall_config", str6);
        hashMap.put("is_first_day", Boolean.valueOf(this.k));
        String A = A(str2);
        if (!TextUtils.isEmpty(A)) {
            hashMap.put("ad_sub_provider", A);
        }
        if (!TextUtils.isEmpty(str7)) {
            hashMap.put("expired_client_fill_time", Integer.valueOf(lc5.c(str7)));
        }
        if (!TextUtils.isEmpty(str4)) {
            hashMap.put("layer_index", Integer.valueOf(lc5.c(str4)));
        }
        return hashMap;
    }

    public final void q() {
        try {
            this.a.await();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final int r(int i, String str, String str2) {
        Integer valueOf;
        q();
        if (H(this.d, System.currentTimeMillis())) {
            switch (i) {
                case 1:
                    valueOf = Integer.valueOf(this.e.get());
                    break;
                case 2:
                    if (!TextUtils.isEmpty(str)) {
                        valueOf = (Integer) this.f.get(str);
                        break;
                    }
                    valueOf = null;
                    break;
                case 3:
                    if (!TextUtils.isEmpty(str2)) {
                        valueOf = (Integer) this.g.get(str2);
                        break;
                    }
                    valueOf = null;
                    break;
                case 4:
                    valueOf = Integer.valueOf(this.h.get());
                    break;
                case 5:
                    if (!TextUtils.isEmpty(str)) {
                        valueOf = (Integer) this.i.get(str);
                        break;
                    }
                    valueOf = null;
                    break;
                case 6:
                    if (!TextUtils.isEmpty(str2)) {
                        valueOf = (Integer) this.j.get(str2);
                        break;
                    }
                    valueOf = null;
                    break;
                default:
                    throw new IllegalStateException("Unexpected value: " + i);
            }
            if (valueOf == null) {
                return 0;
            }
            return valueOf.intValue();
        }
        N();
        O();
        return 0;
    }

    public int s() {
        return r(4, null, null);
    }

    public int t(String str) {
        return r(5, str, null);
    }

    public int u(String str) {
        return r(6, null, str);
    }

    public int v() {
        return r(1, null, null);
    }

    public int w(String str) {
        return r(2, str, null);
    }

    public int x(String str) {
        return r(3, null, str);
    }

    public final SharedPreferences z() {
        return this.b.getSharedPreferences("pref.direct_ad_analysis", 0);
    }
}
