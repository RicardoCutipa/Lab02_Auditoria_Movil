package o;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.snaptube.dataadapter.youtube.BaseYoutubeDataAdapter;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.search.plugin.log.SearchError;
import com.snaptube.premium.search.plugin.log.SearchException;
import javax.inject.Inject;
/* loaded from: classes4.dex */
public class sq8 {
    public static String b;
    @Inject
    gg3 a;

    /* loaded from: classes4.dex */
    public interface a {
        void f0(sq8 sq8Var);
    }

    public sq8(Context context) {
        ((a) fb1.a(context.getApplicationContext())).f0(this);
    }

    public static void a(String str) {
        new ReportPropertyBuilder().setEventName("Search").setAction(str).reportEvent();
    }

    public static void b(String str, String str2, String str3) {
        new ReportPropertyBuilder().setEventName("Search").setAction(str).setProperty("query", str2).setProperty(SiteExtractLog.INFO_HOST, og8.j(str2)).setProperty("from", str3).reportEvent();
    }

    public static void c() {
        bo6.K().g(new ReportPropertyBuilder().setEventName("Search").setAction("backup_youtube_webview").setProperty("position_source", "backup_youtube_webview"));
    }

    public static void e(String str, String str2, int i, long j, boolean z, String str3, boolean z2, int i2, String str4) {
        boolean z3;
        zf3 K = bo6.K();
        nf3 property = new ReportPropertyBuilder().setEventName("Search").setAction("youtube_search").setProperty("query", str);
        if (i == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        K.g(property.setProperty("arg1", Boolean.valueOf(z3)).setProperty("arg2", Integer.valueOf(i)).setProperty("search_engine", str2).setProperty("time_cost", Long.valueOf(j)).setProperty("success", Boolean.valueOf(z)).setProperty("error_type", str3).setProperty("is_load_more", Boolean.valueOf(z2)).setProperty("page_num", Integer.valueOf(i2)).setProperty("setting_config", b).setProperty("position_source", str4));
        b = null;
    }

    public static void i(String str, String str2, String str3) {
        bo6.K().g(new ReportPropertyBuilder().setEventName("YouTubeWebSearch").setAction(str).setProperty("query", str2).setProperty("url", str3));
    }

    public static void j(String str) {
        b = str;
    }

    public void d(String str, String str2, String str3, String str4, SearchError searchError, String str5, String str6, String str7, String str8, SearchException searchException) {
        bo6.K().g(new ReportPropertyBuilder().setEventName("AppError").setAction("youtube_search").setProperty("error", searchError.appendDetails(str5)).setProperty("error_no", String.valueOf(searchError.getErrorCode())).setProperty("query", str).setProperty("list_type", str2).setProperty(BaseYoutubeDataAdapter.YTB_PLAYLIST, str3).setProperty("list_url", str4).setProperty("search_engine", str7).setProperty(SiteExtractLog.INFO_EXCEPTION_STACK, str6).setProperty("error_json", str8));
        if (TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(str4)) {
                str = str4;
            } else {
                str = null;
            }
        }
        this.a.logSearchFail(str, str2, searchException);
    }

    public void f(String str, SearchError searchError, String str2, String str3, String str4, String str5, String str6) {
        g(str, searchError, str2, str3, str4, str5, str6, null, null, null);
    }

    public final void g(String str, SearchError searchError, String str2, String str3, String str4, String str5, String str6, String str7, SearchException searchException, String str8) {
        bo6.K().g(new ReportPropertyBuilder().setEventName("AppError").setAction("youtube_search").setProperty("error", searchError.appendDetails(str2)).setProperty("error_no", String.valueOf(searchError.getErrorCode())).setProperty("query", str).setProperty("list_type", str4).setProperty("search_engine", str5).setProperty(SiteExtractLog.INFO_EXCEPTION_STACK, str3).setProperty("error_json", str6).setProperty("cause", str7).setProperty("is_load_more", Boolean.valueOf(searchException.isLoadMore())).setProperty("error_type", str8));
        this.a.logSearchFail(str, str4, searchException);
    }

    public void h(String str, String str2, String str3, SearchException searchException, String str4) {
        String message;
        Throwable c = u18.c(searchException);
        SearchError error = searchException.getError();
        String message2 = c.getMessage();
        String stackTraceString = Log.getStackTraceString(c);
        String errorJson = searchException.getErrorJson();
        if (searchException.getCause() == null) {
            message = null;
        } else {
            message = searchException.getCause().getMessage();
        }
        g(str, error, message2, stackTraceString, str2, str3, errorJson, message, searchException, str4);
    }
}
