package o;

import android.content.Context;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.uninstall.SurveyConfigData;
import com.snaptube.premium.uninstall.SurveyConfigItem;
import com.snaptube.util.ProductionEnv;
import java.util.Map;
/* loaded from: classes4.dex */
public final class as {
    public static final a c = new a(null);
    public final Context a;
    public SurveyConfigData b;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public as(Context context) {
        cr3.f(context, "context");
        this.a = context;
        o18.h(new Runnable() { // from class: o.zr
            @Override // java.lang.Runnable
            public final void run() {
                as.b(as.this);
            }
        });
    }

    public static final void b(as asVar) {
        cr3.f(asVar, "this$0");
        SurveyConfigData e = asVar.e();
        asVar.b = e;
        ProductionEnv.debugLog("AppUninstallSurveyConfig", "init config " + e);
    }

    public final SurveyConfigItem c(String str, String str2) {
        Map<String, Map<String, SurveyConfigItem>> configItems;
        Map<String, SurveyConfigItem> map;
        cr3.f(str, "packageName");
        cr3.f(str2, "language");
        SurveyConfigData surveyConfigData = this.b;
        if (surveyConfigData != null && (configItems = surveyConfigData.getConfigItems()) != null && (map = configItems.get(str)) != null) {
            return map.get(str2);
        }
        return null;
    }

    public final boolean d() {
        long j;
        long s0 = Config.s0();
        long currentTimeMillis = System.currentTimeMillis();
        SurveyConfigData surveyConfigData = this.b;
        if (surveyConfigData != null) {
            j = bs.a(surveyConfigData.getIntervalHours());
        } else {
            j = 0;
        }
        ProductionEnv.debugLog("AppUninstallSurveyConfig", "isIntervalValid lastShowTime: " + s0 + " currTime: " + currentTimeMillis + " interval:" + j);
        if (currentTimeMillis - s0 > j) {
            return true;
        }
        return false;
    }

    public final SurveyConfigData e() {
        try {
            return (SurveyConfigData) e03.a().k(Config.l1("key.app_uninstall_survey_config", null), SurveyConfigData.class);
        } catch (Exception e) {
            ProductionEnv.logException("ParseJsonException", e);
            return null;
        }
    }

    public final void f() {
        Config.e5(System.currentTimeMillis());
    }
}
