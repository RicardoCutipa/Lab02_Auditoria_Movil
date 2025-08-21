package com.snaptube.premium.home.social;

import com.snaptube.premium.home.social.SocialConfigHelper;
import com.snaptube.premium.home.social.SocialGuideAdActivity;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lcom/snaptube/premium/home/social/SocialConfigHelper$SocialGuide;", "<anonymous>", "(Lo/c61;)Lcom/snaptube/premium/home/social/SocialConfigHelper$SocialGuide;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.home.social.SocialGuideFragment$loadImageFromConfigure$1$siteData$1", f = "SocialGuideFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class SocialGuideFragment$loadImageFromConfigure$1$siteData$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ SocialGuideAdActivity.GuideModel $data;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialGuideFragment$loadImageFromConfigure$1$siteData$1(SocialGuideAdActivity.GuideModel guideModel, Continuation<? super SocialGuideFragment$loadImageFromConfigure$1$siteData$1> continuation) {
        super(2, continuation);
        this.$data = guideModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new SocialGuideFragment$loadImageFromConfigure$1$siteData$1(this.$data, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            return SocialConfigHelper.a.c().getSiteData().get(this.$data.getSiteName());
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super SocialConfigHelper.SocialGuide> continuation) {
        return ((SocialGuideFragment$loadImageFromConfigure$1$siteData$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
