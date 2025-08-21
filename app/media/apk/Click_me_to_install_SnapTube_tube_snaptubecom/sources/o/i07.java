package o;

import android.util.Log;
import com.snaptube.dataadapter.youtube.BaseYoutubeDataAdapter;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.premium.search.plugin.log.SearchException;
import com.snaptube.search.SearchResult;
/* loaded from: classes4.dex */
public class i07 {
    public static void a(String str, String str2, String str3, String str4, String str5, SearchException searchException) {
        Throwable c = u18.c(searchException);
        String stackTraceString = Log.getStackTraceString(c);
        new h78().f("AppError").e("ytb_video_search").g("error", searchException.getError().appendDetails(c.getMessage())).g("error_no", String.valueOf(yw6.b(searchException).getErrorCode())).g("query", str2).g("list_type", str3).g(BaseYoutubeDataAdapter.YTB_PLAYLIST, str4).g("list_url", str5).g("search_engine", str).g(SiteExtractLog.INFO_EXCEPTION_STACK, stackTraceString).g("error_json", searchException.getErrorJson()).g("is_load_more", Boolean.valueOf(searchException.isLoadMore())).g("error_type", yw6.c(stackTraceString)).g("signature", fa7.c()).d();
    }

    public static void b(String str, String str2, SearchResult searchResult, long j, int i, String str3, SearchException searchException) {
        String str4;
        boolean z;
        int failContentsEntityCount;
        boolean z2;
        String stackTraceString = Log.getStackTraceString(u18.c(searchException));
        if (searchException == null) {
            str4 = "";
        } else {
            str4 = yw6.c(stackTraceString);
        }
        h78 g = new h78().f("Search").e("ytb_video_search").g("query", str2);
        boolean z3 = true;
        if (searchResult != null && !searchResult.isResultEmpty()) {
            z = false;
        } else {
            z = true;
        }
        h78 g2 = g.g("arg1", Boolean.valueOf(z));
        if (searchResult == null) {
            failContentsEntityCount = 0;
        } else {
            failContentsEntityCount = searchResult.getFailContentsEntityCount();
        }
        h78 g3 = g2.g("arg2", Integer.valueOf(failContentsEntityCount)).g("search_engine", str).g("time_cost", Long.valueOf(j));
        if (searchException == null && searchResult != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        h78 g4 = g3.g("success", Boolean.valueOf(z2)).g("error_type", str4);
        if (i <= 1) {
            z3 = false;
        }
        h78 g5 = g4.g("is_load_more", Boolean.valueOf(z3)).g("page_num", Integer.valueOf(i));
        if (str3 == null) {
            str3 = "";
        }
        g5.g("from", str3).g("signature", fa7.c()).g(SiteExtractLog.INFO_EXCEPTION_STACK, stackTraceString).d();
    }

    public static void c(String str, String str2, String str3, SearchException searchException) {
        String message;
        Throwable c = u18.c(searchException);
        String stackTraceString = Log.getStackTraceString(c);
        String c2 = yw6.c(stackTraceString);
        h78 g = new h78().f("AppError").e("ytb_video_search").g("error", searchException.getError().appendDetails(c.getMessage())).g("error_no", String.valueOf(yw6.b(searchException).getErrorCode())).g("query", str2).g("list_type", str3).g("search_engine", str).g(SiteExtractLog.INFO_EXCEPTION_STACK, stackTraceString).g("error_json", searchException.getErrorJson());
        if (searchException.getCause() == null) {
            message = null;
        } else {
            message = searchException.getCause().getMessage();
        }
        g.g("cause", message).g("is_load_more", Boolean.valueOf(searchException.isLoadMore())).g("error_type", c2).g("signature", fa7.c()).d();
    }
}
