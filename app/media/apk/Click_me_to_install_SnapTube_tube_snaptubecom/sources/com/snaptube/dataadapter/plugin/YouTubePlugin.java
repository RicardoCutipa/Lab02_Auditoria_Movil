package com.snaptube.dataadapter.plugin;

import android.util.Log;
import com.snaptube.dataadapter.TraceContext;
import com.snaptube.dataadapter.exceptions.YouTubeDataAdapterException;
import com.snaptube.dataadapter.plugin.YouTubeDataAdapterProxy;
import com.snaptube.dataadapter.plugin.login.IYTWebViewSignInPlugin;
import com.snaptube.dataadapter.plugin.login.YTWebViewSignInPluginImpl;
import com.snaptube.dataadapter.youtube.GsonFactory;
import com.snaptube.dataadapter.youtube.SessionStore;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import o.ee5;
import o.ef0;
import o.n69;
import o.nx5;
/* loaded from: classes3.dex */
public class YouTubePlugin {
    private static final String CACHE_DIR = "okhttp";
    private static final long CACHE_SIZE = 20971520;
    private static final int K = 1024;
    public static final String METHOD_CRATE = "create";
    public static final String METHOD_GET_ERROR_MSG = "getAdapterErrMsg";
    private static final String TAG = "YouTubePlugin";
    public static final String YOUTUBE_FIRST_PAGE_CACHE = "youtube_first_page_cache_pb_v3";

    public static Object create(Object obj, String str) {
        ee5 c;
        if (obj != null && (obj instanceof ee5)) {
            c = (ee5) obj;
        } else {
            ee5.a aVar = new ee5.a();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            c = aVar.S(20L, timeUnit).e(20L, timeUnit).m0(20L, timeUnit).c();
        }
        SessionStore build = SessionStore.builder().cookieJar(new YouTubeCookieJar(c.n())).build();
        File cacheDir = nx5.a().getCacheDir();
        ee5 c2 = c.y().d(new ef0(new File(new File(cacheDir, "youtube_user_" + str), CACHE_DIR), CACHE_SIZE)).c();
        interceptForbiddenCountry();
        return YouTubeDataAdapterProxy.Factory.create(c2, build);
    }

    public static IYTWebViewSignInPlugin createWebViewSignInPlugin() {
        return new YTWebViewSignInPluginImpl();
    }

    private static void deleteHomeContentCache() {
        try {
            File file = new File(nx5.a().getFilesDir(), YOUTUBE_FIRST_PAGE_CACHE);
            if (file.exists() && file.canWrite()) {
                file.delete();
            }
        } catch (Exception unused) {
            Log.e(TAG, "ignore this, delete home cache fail");
        }
    }

    public static String getAdapterErrMsg(Throwable th) {
        List<TraceContext.TraceItem> list;
        String str = null;
        if (th instanceof YouTubeDataAdapterException) {
            list = ((YouTubeDataAdapterException) th).getTraceItems();
        } else {
            if (th instanceof InvocationTargetException) {
                Throwable cause = ((InvocationTargetException) th).getCause();
                if (cause instanceof YouTubeDataAdapterException) {
                    list = ((YouTubeDataAdapterException) cause).getTraceItems();
                }
            }
            list = null;
        }
        try {
            str = GsonFactory.getGson().x(list);
        } catch (Throwable unused) {
        }
        if (str != null && str.length() > 1024) {
            return str.substring(0, 1024);
        }
        return str;
    }

    private static void interceptForbiddenCountry() {
        if (n69.e(nx5.a())) {
            return;
        }
        deleteHomeContentCache();
    }
}
