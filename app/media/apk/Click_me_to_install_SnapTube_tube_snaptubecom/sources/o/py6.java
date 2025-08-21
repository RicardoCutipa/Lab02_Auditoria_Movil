package o;

import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.search.plugin.log.SearchError;
import com.snaptube.premium.search.plugin.log.SearchException;
import retrofit2.HttpException;
/* loaded from: classes4.dex */
public final class py6 {
    public static final a b = new a(null);
    public long a;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(String str, String str2, String str3, boolean z, int i, int i2) {
            bo6.K().g(new ReportPropertyBuilder().setEventName("Search").setAction(str).setProperty("query", str3).setProperty("login_status", Boolean.valueOf(z)).setProperty("position_source", str2).setProperty("account_count", Integer.valueOf(i)).setProperty("other_count", Integer.valueOf(i2)));
        }

        public final void b(String str, String str2, String str3, SearchException searchException, String str4, String str5) {
            String str6;
            cr3.f(searchException, "e");
            Throwable c = u18.c(searchException);
            SearchError error = searchException.getError();
            String valueOf = String.valueOf(error.getErrorCode());
            Throwable cause = searchException.getCause();
            String str7 = null;
            if (cause != null) {
                str6 = cause.getMessage();
            } else {
                str6 = null;
            }
            if (c instanceof HttpException) {
                HttpException httpException = (HttpException) c;
                String valueOf2 = String.valueOf(httpException.code());
                str6 = httpException.message();
                valueOf = valueOf2;
            }
            if (c != null) {
                str7 = c.getMessage();
            }
            bo6.K().g(new ReportPropertyBuilder().setEventName("AppError").setAction(str2).setProperty("error", error.appendDetails(str7)).setProperty("error_no", valueOf).setProperty("query", str).setProperty("search_engine", str3).setProperty(SiteExtractLog.INFO_EXCEPTION_STACK, str5).setProperty("error_json", searchException.getErrorJson()).setProperty("cause", str6).setProperty("is_load_more", Boolean.valueOf(searchException.isLoadMore())).setProperty("error_type", str4));
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public final void a(String str, String str2, String str3, String str4, int i, int i2, String str5, boolean z) {
        boolean z2;
        cr3.f(str, "action");
        cr3.f(str2, "positionSource");
        cr3.f(str4, "searchEngineName");
        cr3.f(str5, "errorType");
        zf3 K = bo6.K();
        nf3 property = new ReportPropertyBuilder().setEventName("Search").setAction(str).setProperty("query", str3);
        boolean z3 = false;
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        nf3 property2 = property.setProperty("arg1", Boolean.valueOf(z2)).setProperty("arg2", Integer.valueOf(i)).setProperty("search_engine", str4).setProperty("time_cost", Long.valueOf(System.currentTimeMillis() - this.a)).setProperty("success", Boolean.valueOf(z)).setProperty("error_type", str5);
        if (i2 > 1) {
            z3 = true;
        }
        K.g(property2.setProperty("is_load_more", Boolean.valueOf(z3)).setProperty("page_num", Integer.valueOf(i2)).setProperty("position_source", str2));
    }

    public final void b() {
        this.a = System.currentTimeMillis();
    }
}
