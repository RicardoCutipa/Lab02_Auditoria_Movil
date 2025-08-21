package com.snaptube.premium.marketActivitySupport.api;

import kotlin.Deprecated;
import kotlin.Metadata;
import o.cr3;
import o.ee5;
import o.q18;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava.RxJavaCallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\r8\u0002X\u0083T¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u0012\u0004\b\u0010\u0010\u0003R\u001a\u0010\u0011\u001a\u00020\r8\u0006X\u0087T¢\u0006\f\n\u0004\b\u0011\u0010\u000f\u0012\u0004\b\u0012\u0010\u0003¨\u0006\u0013"}, d2 = {"Lcom/snaptube/premium/marketActivitySupport/api/SupportMarketActivityNetWorkHelper;", "", "<init>", "()V", "Lo/ee5;", "okHttpClient", "Lcom/snaptube/premium/marketActivitySupport/api/ActivitySupportApiService;", "getActivityApiService", "(Lo/ee5;)Lcom/snaptube/premium/marketActivitySupport/api/ActivitySupportApiService;", "", "RESPONSE_CODE_SUCCESS", "I", "RESPONSE_TODAY_SWITCH_OPEN", "", "BASE_HOST", "Ljava/lang/String;", "getBASE_HOST$annotations", "DEFAULT_ACTIVITY_URL", "getDEFAULT_ACTIVITY_URL$annotations", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class SupportMarketActivityNetWorkHelper {
    @NotNull
    private static final String BASE_HOST = "https://and.getsnap.link/";
    @NotNull
    public static final String DEFAULT_ACTIVITY_URL = "https://mp.getsnap.link/esoct?needFullScreen=true";
    @NotNull
    public static final SupportMarketActivityNetWorkHelper INSTANCE = new SupportMarketActivityNetWorkHelper();
    public static final int RESPONSE_CODE_SUCCESS = 0;
    public static final int RESPONSE_TODAY_SWITCH_OPEN = 2;

    private SupportMarketActivityNetWorkHelper() {
    }

    @Deprecated(message = "废弃")
    private static /* synthetic */ void getBASE_HOST$annotations() {
    }

    @Deprecated(message = "废弃")
    public static /* synthetic */ void getDEFAULT_ACTIVITY_URL$annotations() {
    }

    @NotNull
    public final ActivitySupportApiService getActivityApiService(@NotNull ee5 ee5Var) {
        cr3.f(ee5Var, "okHttpClient");
        Object create = new Retrofit.Builder().client(ee5Var).baseUrl(BASE_HOST).addCallAdapterFactory(RxJavaCallAdapterFactory.createWithScheduler(q18.c)).addConverterFactory(GsonConverterFactory.create()).build().create(ActivitySupportApiService.class);
        cr3.e(create, "Builder()\n        .clien…rtApiService::class.java)");
        return (ActivitySupportApiService) create;
    }
}
