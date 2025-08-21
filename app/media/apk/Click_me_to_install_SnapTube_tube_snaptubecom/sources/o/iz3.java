package o;

import android.content.Context;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Locale;
/* loaded from: classes3.dex */
public final class iz3 {
    public static final iz3 a = new iz3();

    /* loaded from: classes3.dex */
    public static final class a implements pb3 {
        @Override // o.pb3
        public void a(Locale locale, Throwable th) {
            cr3.f(locale, "locale");
            cr3.f(th, "e");
            iz3.a.d(locale, th);
            String language = locale.getLanguage();
            String country = locale.getCountry();
            ProductionEnv.throwExceptForDebugging("LangSwitch", new Throwable(language + "_" + country, th));
        }

        @Override // o.pb3
        public void b(Locale locale, long j, boolean z, boolean z2) {
            cr3.f(locale, "locale");
            iz3.a.e(locale, j, z, z2);
            String language = locale.getLanguage();
            String country = locale.getCountry();
            ProductionEnv.errorLog("LangPackageHelperWrapper", "parseLangXmlFinished--language=" + language + ", country=" + country + " xmlParseResult=" + z + ", costTime=" + j + ", isUnzip=" + z2);
        }
    }

    public static final void c() {
        Context appContext = GlobalConfig.getAppContext();
        String valueOf = String.valueOf(vv7.P(appContext));
        cr3.e(appContext, "appContext");
        hz3.f(appContext, a84.a(), valueOf, null, new a(), 8, null);
    }

    public final void d(Locale locale, Throwable th) {
        new ReportPropertyBuilder().setEventName("TimeStatistics").setAction("parse_lang_fail").setProperty(GuardianManager.LANG, locale.getLanguage()).setProperty("arg1", locale.getCountry()).setProperty("error", th.getMessage()).reportEvent();
    }

    public final void e(Locale locale, long j, boolean z, boolean z2) {
        new ReportPropertyBuilder().setEventName("TimeStatistics").setAction("parse_lang_ok").setProperty(GuardianManager.LANG, locale.getLanguage()).setProperty("arg1", locale.getCountry()).setProperty("time_cost", Long.valueOf(j)).setProperty("success", Boolean.valueOf(z)).setProperty("arg_bool", Boolean.valueOf(z2)).reportEvent();
    }
}
