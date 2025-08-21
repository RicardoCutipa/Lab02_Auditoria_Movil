package com.snaptube.ad.mediation.repository;

import android.util.Log;
import com.snaptube.ad.mediation.repository.AdRepositoryServiceImpl;
import com.snaptube.base.ktx.AdFrequencyControlService;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import o.nc0;
import o.vb;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.ad.mediation.repository.AdRepositoryServiceImpl$getAd$5$1", f = "AdRepositoryServiceImpl.kt", i = {}, l = {44}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAdRepositoryServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdRepositoryServiceImpl.kt\ncom/snaptube/ad/mediation/repository/AdRepositoryServiceImpl$getAd$5$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,67:1\n1#2:68\n*E\n"})
/* loaded from: classes3.dex */
public final class AdRepositoryServiceImpl$getAd$5$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ vb $request;
    final /* synthetic */ AdRepositoryServiceImpl.b $this_apply;
    final /* synthetic */ long $timeout;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdRepositoryServiceImpl$getAd$5$1(vb vbVar, long j, AdRepositoryServiceImpl.b bVar, Continuation<? super AdRepositoryServiceImpl$getAd$5$1> continuation) {
        super(2, continuation);
        this.$request = vbVar;
        this.$timeout = j;
        this.$this_apply = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        AdRepositoryServiceImpl$getAd$5$1 adRepositoryServiceImpl$getAd$5$1 = new AdRepositoryServiceImpl$getAd$5$1(this.$request, this.$timeout, this.$this_apply, continuation);
        adRepositoryServiceImpl$getAd$5$1.L$0 = obj;
        return adRepositoryServiceImpl$getAd$5$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object m508constructorimpl;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            c.b(obj);
            c61 c61Var = (c61) this.L$0;
            vb vbVar = this.$request;
            try {
                Result.a aVar = Result.Companion;
                m508constructorimpl = Result.m508constructorimpl(nc0.a(AdFrequencyControlService.c(AdFrequencyControlService.f.a(), vbVar.d(), null, 2, null)));
            } catch (Throwable th) {
                Result.a aVar2 = Result.Companion;
                m508constructorimpl = Result.m508constructorimpl(c.a(th));
            }
            AdRepositoryServiceImpl.b bVar = this.$this_apply;
            if (Result.m511exceptionOrNullimpl(m508constructorimpl) != null) {
                bVar.m(null);
                return dd8.a;
            }
            AdRepositoryManager a = AdRepositoryManager.k.a(this.$request.b());
            vb vbVar2 = this.$request;
            long j = this.$timeout;
            this.label = 1;
            obj = a.k(vbVar2, j, this);
            if (obj == f) {
                return f;
            }
        }
        PubnativeAdModel pubnativeAdModel = (PubnativeAdModel) obj;
        if (pubnativeAdModel != null) {
            pubnativeAdModel.setRealAdPos(this.$request.d());
        }
        String d = this.$request.d();
        Log.d("AdRepositoryService", d + " async getAd = " + pubnativeAdModel);
        this.$this_apply.m(pubnativeAdModel);
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((AdRepositoryServiceImpl$getAd$5$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
