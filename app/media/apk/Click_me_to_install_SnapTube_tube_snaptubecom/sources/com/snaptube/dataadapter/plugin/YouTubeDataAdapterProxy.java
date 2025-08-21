package com.snaptube.dataadapter.plugin;

import androidx.annotation.NonNull;
import com.snaptube.dataadapter.IBaseYouTubeDataAdapter;
import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.dataadapter.IYouTubeDataAdapterCompat;
import com.snaptube.dataadapter.TraceContext;
import com.snaptube.dataadapter.model.AdapterResult;
import com.snaptube.dataadapter.plugin.BaseYouTubeApiDataAdapter;
import com.snaptube.dataadapter.youtube.SessionStore;
import com.snaptube.dataadapter.youtube.YouTubeDataAdapter;
import com.snaptube.dataadapter.youtube.YouTubeDataAdapterCompat;
import com.snaptube.dataadapter.youtube.YoutubeDataEngineFactory;
import com.snaptube.dataadapter.youtube.deserializers.AllDeserializers;
import com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import o.b03;
import o.c03;
import o.ee5;
import o.jx0;
import o.n69;
import o.nx5;
import o.wv7;
/* loaded from: classes3.dex */
class YouTubeDataAdapterProxy extends TraceAndTrackProxy implements InvocationHandler {
    private static String ADAPTER_API = "adapterApi";
    private static String ADAPTER_WEB = "adapterWeb";
    private static int VERSION_5_0_0 = 5000000;
    private IBaseYouTubeDataAdapter mApiAdapter;
    private SessionStore mSession;
    private IBaseYouTubeDataAdapter mWebAdapter;

    /* loaded from: classes3.dex */
    public static class Factory {
        public static IBaseYouTubeDataAdapter create(ee5 ee5Var, @NonNull SessionStore sessionStore) {
            b03 b = AllDeserializers.register(new c03().d()).b();
            if (ee5Var == null) {
                ee5Var = new ee5.a().c();
            }
            ee5 c = ee5Var.y().g(sessionStore.getCookieJar()).b(new ForceRestrictModeInterceptor()).c();
            List<YoutubeDataEngine> createEngines = YoutubeDataEngineFactory.createEngines(c, sessionStore);
            YoutubeResponseChecker youtubeResponseChecker = new YoutubeResponseChecker();
            YoutubeDataEngine youtubeDataEngine = (YoutubeDataEngine) Proxy.newProxyInstance(Factory.class.getClassLoader(), new Class[]{YoutubeDataEngine.class}, new YouTubeDataEngineProxy(createEngines, youtubeResponseChecker));
            int c2 = wv7.c(nx5.a());
            if (c2 < YouTubeDataAdapterProxy.VERSION_5_0_0 && c2 > 0) {
                YouTubeDataAdapterCompat youTubeDataAdapterCompat = new YouTubeDataAdapterCompat(c, sessionStore, b, youtubeDataEngine);
                youtubeResponseChecker.setResponseParser(youTubeDataAdapterCompat.getYoutubeResponseParser());
                return (IYouTubeDataAdapterCompat) Proxy.newProxyInstance(Factory.class.getClassLoader(), new Class[]{IYouTubeDataAdapterCompat.class}, new YouTubeDataAdapterProxy(youTubeDataAdapterCompat, new BaseYouTubeApiDataAdapter.YouTubeApiDataAdapterCompat(), sessionStore));
            }
            YouTubeDataAdapter youTubeDataAdapter = new YouTubeDataAdapter(c, sessionStore, b, youtubeDataEngine);
            youtubeResponseChecker.setResponseParser(youTubeDataAdapter.getYoutubeResponseParser());
            return (IYouTubeDataAdapter) Proxy.newProxyInstance(Factory.class.getClassLoader(), new Class[]{IYouTubeDataAdapter.class}, new YouTubeDataAdapterProxy(youTubeDataAdapter, new BaseYouTubeApiDataAdapter.YouTubeApiDataAdapter(), sessionStore));
        }
    }

    public YouTubeDataAdapterProxy(IBaseYouTubeDataAdapter iBaseYouTubeDataAdapter, IBaseYouTubeDataAdapter iBaseYouTubeDataAdapter2, SessionStore sessionStore) {
        this.mWebAdapter = iBaseYouTubeDataAdapter;
        this.mApiAdapter = iBaseYouTubeDataAdapter2;
        this.mSession = sessionStore;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        jx0.a(method.getName());
        try {
            if (!n69.e(nx5.a()) && method.getReturnType() == AdapterResult.class) {
                AdapterResult create = AdapterResult.create(null);
                TraceContext.reset();
                return create;
            }
            TraceContext.reset();
            Object invokeWithTrack = invokeWithTrack(this.mWebAdapter, ADAPTER_WEB, method, objArr);
            TraceContext.reset();
            return invokeWithTrack;
        } catch (Throwable th) {
            try {
                if (!this.mSession.isYoutubeLogin()) {
                    Object invokeWithTrace = invokeWithTrace(this.mApiAdapter, ADAPTER_API, method, objArr, th);
                    TraceContext.reset();
                    return invokeWithTrace;
                }
                throw th;
            } catch (Throwable th2) {
                TraceContext.reset();
                throw th2;
            }
        }
    }
}
