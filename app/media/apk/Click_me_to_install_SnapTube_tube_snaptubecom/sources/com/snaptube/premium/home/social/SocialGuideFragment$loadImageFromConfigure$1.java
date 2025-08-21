package com.snaptube.premium.home.social;

import android.widget.ImageView;
import com.snaptube.premium.home.social.SocialConfigHelper;
import com.snaptube.premium.home.social.SocialGuideAdActivity;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineDispatcher;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.js3;
import o.jv2;
import o.nc0;
import o.nn1;
import o.xd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.home.social.SocialGuideFragment$loadImageFromConfigure$1", f = "SocialGuideFragment.kt", i = {0}, l = {88}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes4.dex */
public final class SocialGuideFragment$loadImageFromConfigure$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ SocialGuideAdActivity.GuideModel $data;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SocialGuideFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialGuideFragment$loadImageFromConfigure$1(SocialGuideAdActivity.GuideModel guideModel, SocialGuideFragment socialGuideFragment, Continuation<? super SocialGuideFragment$loadImageFromConfigure$1> continuation) {
        super(2, continuation);
        this.$data = guideModel;
        this.this$0 = socialGuideFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        SocialGuideFragment$loadImageFromConfigure$1 socialGuideFragment$loadImageFromConfigure$1 = new SocialGuideFragment$loadImageFromConfigure$1(this.$data, this.this$0, continuation);
        socialGuideFragment$loadImageFromConfigure$1.L$0 = obj;
        return socialGuideFragment$loadImageFromConfigure$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object g;
        js3 D2;
        js3 D22;
        js3 D23;
        js3 D24;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                c61 c61Var = (c61) this.L$0;
                c.b(obj);
                g = obj;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            c.b(obj);
            CoroutineDispatcher b = nn1.b();
            SocialGuideFragment$loadImageFromConfigure$1$siteData$1 socialGuideFragment$loadImageFromConfigure$1$siteData$1 = new SocialGuideFragment$loadImageFromConfigure$1$siteData$1(this.$data, null);
            this.L$0 = (c61) this.L$0;
            this.label = 1;
            g = xd0.g(b, socialGuideFragment$loadImageFromConfigure$1$siteData$1, this);
            if (g == f) {
                return f;
            }
        }
        SocialConfigHelper.SocialGuide socialGuide = (SocialConfigHelper.SocialGuide) g;
        if (socialGuide == null) {
            SocialGuideFragment socialGuideFragment = this.this$0;
            SocialGuideAdActivity.GuideModel guideModel = this.$data;
            D23 = socialGuideFragment.D2();
            ImageView imageView = D23.b;
            cr3.e(imageView, "binding.ivGuide1");
            socialGuideFragment.O2(imageView, nc0.c(guideModel.getImg1()));
            D24 = socialGuideFragment.D2();
            ImageView imageView2 = D24.c;
            cr3.e(imageView2, "binding.ivGuide2");
            socialGuideFragment.O2(imageView2, nc0.c(guideModel.getImg2()));
            return dd8.a;
        }
        String img1 = socialGuide.getImg1();
        if (img1 != null) {
            SocialGuideFragment socialGuideFragment2 = this.this$0;
            SocialGuideAdActivity.GuideModel guideModel2 = this.$data;
            D22 = socialGuideFragment2.D2();
            ImageView imageView3 = D22.b;
            cr3.e(imageView3, "binding.ivGuide1");
            SocialGuideFragment.K2(socialGuideFragment2, img1, imageView3, guideModel2.getImg1(), 0L, 8, null);
        }
        String img2 = socialGuide.getImg2();
        if (img2 != null) {
            SocialGuideFragment socialGuideFragment3 = this.this$0;
            SocialGuideAdActivity.GuideModel guideModel3 = this.$data;
            D2 = socialGuideFragment3.D2();
            ImageView imageView4 = D2.c;
            cr3.e(imageView4, "binding.ivGuide2");
            SocialGuideFragment.K2(socialGuideFragment3, img2, imageView4, guideModel3.getImg2(), 0L, 8, null);
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((SocialGuideFragment$loadImageFromConfigure$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
