package com.snaptube.premium.shorts.preload;

import com.bumptech.glide.a;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.mixed_list.fragment.MixedListFragment;
import com.snaptube.util.ProductionEnv;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.c61;
import o.d61;
import o.dd8;
import o.dr3;
import o.fb0;
import o.jv2;
import o.xe3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "", "<anonymous>", "(Lo/c61;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.shorts.preload.ShortsPreloadHelper$doPreload$2", f = "ShortsPreloadHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nShortsPreloadHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortsPreloadHelper.kt\ncom/snaptube/premium/shorts/preload/ShortsPreloadHelper$doPreload$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,93:1\n1#2:94\n*E\n"})
/* loaded from: classes4.dex */
public final class ShortsPreloadHelper$doPreload$2 extends SuspendLambda implements jv2 {
    final /* synthetic */ VideoDetailInfo $videoDetailInfo;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ShortsPreloadHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortsPreloadHelper$doPreload$2(VideoDetailInfo videoDetailInfo, ShortsPreloadHelper shortsPreloadHelper, Continuation<? super ShortsPreloadHelper$doPreload$2> continuation) {
        super(2, continuation);
        this.$videoDetailInfo = videoDetailInfo;
        this.this$0 = shortsPreloadHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        ShortsPreloadHelper$doPreload$2 shortsPreloadHelper$doPreload$2 = new ShortsPreloadHelper$doPreload$2(this.$videoDetailInfo, this.this$0, continuation);
        shortsPreloadHelper$doPreload$2.L$0 = obj;
        return shortsPreloadHelper$doPreload$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        xe3 xe3Var;
        WeakReference weakReference;
        fb0 M0;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            c61 c61Var = (c61) this.L$0;
            String str = this.$videoDetailInfo.n;
            ProductionEnv.d("ShortsPreloadHelper", "doPreload " + str);
            try {
                xe3Var = this.this$0.b;
                rx.c j2 = xe3Var.j2(this.$videoDetailInfo);
                if (j2 != null && (M0 = j2.M0()) != null) {
                    Void r0 = (Void) M0.b();
                }
                d61.f(c61Var);
                String str2 = this.$videoDetailInfo.q;
                if (str2 != null) {
                    weakReference = this.this$0.a;
                    MixedListFragment mixedListFragment = (MixedListFragment) weakReference.get();
                    if (mixedListFragment == null) {
                        return null;
                    }
                    return a.x(mixedListFragment).y(str2).T0();
                }
                return null;
            } catch (Exception e) {
                String str3 = this.$videoDetailInfo.n;
                String message = e.getMessage();
                ProductionEnv.errorLog("ShortsPreloadHelper", "doPreload error " + str3 + ", " + message);
                return dd8.a;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<Object> continuation) {
        return ((ShortsPreloadHelper$doPreload$2) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
