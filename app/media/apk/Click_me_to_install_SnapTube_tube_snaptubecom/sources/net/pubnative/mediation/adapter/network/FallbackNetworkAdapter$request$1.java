package net.pubnative.mediation.adapter.network;

import android.content.Context;
import com.snaptube.ads_log_v2.AdRequestType;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.c;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.adapter.PubnativeNetworkAdapter;
import net.pubnative.mediation.adapter.model.FallbackNativeAdModel;
import net.pubnative.mediation.adapter.network.FallbackNetworkAdapter;
import net.pubnative.mediation.exception.AdSingleRequestException;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.jv2;
import o.md2;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "net.pubnative.mediation.adapter.network.FallbackNetworkAdapter$request$1", f = "FallbackNetworkAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nFallbackNetworkAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FallbackNetworkAdapter.kt\nnet/pubnative/mediation/adapter/network/FallbackNetworkAdapter$request$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,241:1\n766#2:242\n857#2,2:243\n1855#2,2:245\n819#2:247\n847#2,2:248\n1#3:250\n*S KotlinDebug\n*F\n+ 1 FallbackNetworkAdapter.kt\nnet/pubnative/mediation/adapter/network/FallbackNetworkAdapter$request$1\n*L\n88#1:242\n88#1:243,2\n90#1:245,2\n93#1:247\n93#1:248,2\n*E\n"})
/* loaded from: classes5.dex */
public final class FallbackNetworkAdapter$request$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ Context $context;
    int label;
    final /* synthetic */ FallbackNetworkAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FallbackNetworkAdapter$request$1(FallbackNetworkAdapter fallbackNetworkAdapter, Context context, Continuation<? super FallbackNetworkAdapter$request$1> continuation) {
        super(2, continuation);
        this.this$0 = fallbackNetworkAdapter;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new FallbackNetworkAdapter$request$1(this.this$0, this.$context, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Map requestExtraMaps;
        FallbackNetworkAdapter.FallbackAdList availableAd;
        FallbackNetworkAdapter.FallbackAdList availableAd2;
        String str;
        AdSingleRequestException requestException;
        int thresholdToAllowRequest;
        CopyOnWriteArrayList waitingRenderAds;
        String str2;
        long j;
        CopyOnWriteArrayList waitingRenderAds2;
        FallbackNetworkAdapter.FallbackAdList availableAd3;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            FallbackNetworkAdapter fallbackNetworkAdapter = this.this$0;
            Context context = this.$context;
            requestExtraMaps = fallbackNetworkAdapter.getRequestExtraMaps();
            fallbackNetworkAdapter.logAdRequestEvent(context, requestExtraMaps);
            availableAd = this.this$0.getAvailableAd();
            ArrayList<md2> arrayList = new ArrayList();
            for (md2 md2Var : availableAd) {
                if (md2Var.b() <= System.currentTimeMillis()) {
                    arrayList.add(md2Var);
                }
            }
            FallbackNetworkAdapter fallbackNetworkAdapter2 = this.this$0;
            for (md2 md2Var2 : arrayList) {
                availableAd3 = fallbackNetworkAdapter2.getAvailableAd();
                availableAd3.remove((Object) md2Var2);
            }
            availableAd2 = this.this$0.getAvailableAd();
            ArrayList arrayList2 = new ArrayList();
            for (md2 md2Var3 : availableAd2) {
                waitingRenderAds2 = FallbackNetworkAdapterKt.getWaitingRenderAds();
                if (!waitingRenderAds2.contains(md2Var3.a().getAdGlobalId())) {
                    arrayList2.add(md2Var3);
                }
            }
            final FallbackNetworkAdapter fallbackNetworkAdapter3 = this.this$0;
            Context context2 = this.$context;
            str = fallbackNetworkAdapter3.TAG;
            ProductionEnv.d(str, "available fallback ad size = " + arrayList2.size());
            if (!(!arrayList2.isEmpty())) {
                requestException = fallbackNetworkAdapter3.getRequestException("no_fill", 6);
                fallbackNetworkAdapter3.invokeFailed(requestException);
            } else {
                md2 md2Var4 = (md2) CollectionsKt___CollectionsKt.X(arrayList2);
                waitingRenderAds = FallbackNetworkAdapterKt.getWaitingRenderAds();
                waitingRenderAds.add(md2Var4.a().getAdGlobalId());
                dd8 dd8Var = dd8.a;
                str2 = ((PubnativeNetworkAdapter) fallbackNetworkAdapter3).placementId;
                cr3.e(str2, "placementId");
                String placementAlias = fallbackNetworkAdapter3.getPlacementAlias();
                cr3.e(placementAlias, "placementAlias");
                j = ((PubnativeNetworkAdapter) fallbackNetworkAdapter3).mRequestTimestamp;
                int andIncrementFilledOrder = fallbackNetworkAdapter3.getAndIncrementFilledOrder();
                AdRequestType requestType = fallbackNetworkAdapter3.getRequestType();
                cr3.e(requestType, "getRequestType()");
                Map<String, Object> buildReportMap = fallbackNetworkAdapter3.buildReportMap();
                cr3.e(buildReportMap, "buildReportMap()");
                fallbackNetworkAdapter3.invokeLoaded(fallbackNetworkAdapter3.generateAdModel(md2Var4, str2, placementAlias, j, andIncrementFilledOrder, requestType, buildReportMap, new vu2() { // from class: net.pubnative.mediation.adapter.network.FallbackNetworkAdapter$request$1$4$2
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((FallbackNativeAdModel) obj2);
                        return dd8.a;
                    }

                    public final void invoke(@NotNull FallbackNativeAdModel fallbackNativeAdModel) {
                        cr3.f(fallbackNativeAdModel, "$this$generateAdModel");
                        final FallbackNetworkAdapter fallbackNetworkAdapter4 = FallbackNetworkAdapter.this;
                        fallbackNativeAdModel.onRendered(new vu2() { // from class: net.pubnative.mediation.adapter.network.FallbackNetworkAdapter$request$1$4$2.1
                            {
                                super(1);
                            }

                            @Override // o.vu2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((md2) obj2);
                                return dd8.a;
                            }

                            public final void invoke(@NotNull md2 md2Var5) {
                                CopyOnWriteArrayList waitingRenderAds3;
                                FallbackNetworkAdapter.FallbackAdList availableAd4;
                                cr3.f(md2Var5, "it");
                                waitingRenderAds3 = FallbackNetworkAdapterKt.getWaitingRenderAds();
                                waitingRenderAds3.remove(md2Var5.c());
                                availableAd4 = FallbackNetworkAdapter.this.getAvailableAd();
                                availableAd4.remove((Object) md2Var5);
                            }
                        });
                        fallbackNativeAdModel.onDestroy(new vu2() { // from class: net.pubnative.mediation.adapter.network.FallbackNetworkAdapter$request$1$4$2.2
                            @Override // o.vu2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((String) obj2);
                                return dd8.a;
                            }

                            public final void invoke(@NotNull String str3) {
                                CopyOnWriteArrayList waitingRenderAds3;
                                cr3.f(str3, "it");
                                waitingRenderAds3 = FallbackNetworkAdapterKt.getWaitingRenderAds();
                                waitingRenderAds3.remove(str3);
                            }
                        });
                    }
                }));
            }
            int size = arrayList2.size() - 1;
            thresholdToAllowRequest = fallbackNetworkAdapter3.getThresholdToAllowRequest();
            if (size <= thresholdToAllowRequest) {
                fallbackNetworkAdapter3.executeRequest(context2);
            }
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((FallbackNetworkAdapter$request$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
