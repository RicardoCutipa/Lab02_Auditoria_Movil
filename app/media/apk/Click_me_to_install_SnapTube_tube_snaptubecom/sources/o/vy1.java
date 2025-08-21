package o;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.sensorsdata.analytics.android.sdk.DySensorsInitHelper;
import com.sensorsdata.analytics.android.sdk.SAConfigOptions;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import com.sensorsdata.analytics.android.sdk.SensorsDataTrackEventCallBack;
import com.sensorsdata.analytics.android.sdk.advert.SAAdvertProtocolImpl;
import com.sensorsdata.analytics.android.sdk.core.SAModuleManager;
import com.sensorsdata.analytics.android.sdk.monitor.SensorsDataLifecycleMonitorManager;
import com.sensorsdata.analytics.android.sdk.util.SASpUtils;
import com.sensorsdata.analytics.android.sdk.visual.SAVisualProtocolImpl;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class vy1 extends x27 {
    public static final ga3 e = new a();
    public static volatile vy1 f;
    public ArrayList b;
    public ga3 c = e;
    public wy1 d = new wy1();

    /* loaded from: classes2.dex */
    public class a implements ga3 {
        @Override // o.ga3
        public boolean a(String str, JSONObject jSONObject) {
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public class b implements SensorsDataTrackEventCallBack {
        public b() {
        }

        @Override // com.sensorsdata.analytics.android.sdk.SensorsDataTrackEventCallBack
        public boolean onTrackEvent(String str, JSONObject jSONObject) {
            Iterator it2 = vy1.this.b.iterator();
            while (it2.hasNext()) {
                ((zg3) it2.next()).onTrackEvent(str, jSONObject);
            }
            return vy1.this.c.a(str, jSONObject);
        }
    }

    public static vy1 h() {
        if (f == null) {
            synchronized (vy1.class) {
                try {
                    if (f == null) {
                        f = new vy1();
                    }
                } finally {
                }
            }
        }
        return f;
    }

    public void f(zg3 zg3Var) {
        if (this.b == null) {
            this.b = new ArrayList();
        }
        this.b.add(zg3Var);
    }

    public void g(boolean z) {
        SensorsDataAPI.DebugMode debugMode;
        SensorsDataAPI b2 = b();
        if (b2 != null) {
            if (z) {
                debugMode = SensorsDataAPI.DebugMode.DEBUG_ONLY;
            } else {
                debugMode = SensorsDataAPI.DebugMode.DEBUG_OFF;
            }
            b2.setDebugMode(debugMode);
            return;
        }
        throw new IllegalStateException("请先调用 init() 方法完成初始化");
    }

    public void i(Application application, String str, String str2, boolean z) {
        j(application, str, str2, z, 3);
    }

    public void j(Application application, String str, String str2, boolean z, int i) {
        SAConfigOptions sAConfigOptions = new SAConfigOptions(str);
        sAConfigOptions.setRemoteConfigUrl(str2);
        sAConfigOptions.setAutoTrackEventType(i).enableLog(z);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SAAdvertProtocolImpl());
        arrayList.add(new SAVisualProtocolImpl());
        SAModuleManager.getInstance().registerModuleProtocols(arrayList);
        SensorsDataAPI.startWithConfigOptions(application, sAConfigOptions);
        SensorsDataAPI sharedInstance = SensorsDataAPI.sharedInstance(application);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(SensorsDataAPI.AutoTrackEventType.APP_START);
        arrayList2.add(SensorsDataAPI.AutoTrackEventType.APP_END);
        sharedInstance.enableAutoTrack(arrayList2);
        a(sharedInstance);
        k(application);
        DySensorsInitHelper.getInstance().notifyInit();
    }

    public final void k(Application application) {
        b().setTrackEventCallBack(new b());
    }

    public void m(Application application) {
        application.registerActivityLifecycleCallbacks(SensorsDataLifecycleMonitorManager.getInstance().getCallback());
        application.registerActivityLifecycleCallbacks(this.d);
    }

    public void n(final ma3 ma3Var) {
        SASpUtils.setSharedPreferencesProvider(new SASpUtils.ISharedPreferencesProvider() { // from class: o.uy1
            @Override // com.sensorsdata.analytics.android.sdk.util.SASpUtils.ISharedPreferencesProvider
            public final SharedPreferences createSharedPreferences(Context context, String str, int i) {
                SharedPreferences a2;
                a2 = ma3.this.a(context, str, i);
                return a2;
            }
        });
    }
}
