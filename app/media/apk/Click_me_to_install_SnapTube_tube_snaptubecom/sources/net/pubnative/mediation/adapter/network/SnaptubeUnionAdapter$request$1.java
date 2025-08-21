package net.pubnative.mediation.adapter.network;

import android.content.Context;
import com.snaptube.ads.mintegral.MintegralSdk;
import com.snaptube.util.ProductionEnv;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.ib8;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "net.pubnative.mediation.adapter.network.SnaptubeUnionAdapter$request$1", f = "SnaptubeUnionAdapter.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class SnaptubeUnionAdapter$request$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ Context $context;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SnaptubeUnionAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnaptubeUnionAdapter$request$1(SnaptubeUnionAdapter snaptubeUnionAdapter, Context context, Continuation<? super SnaptubeUnionAdapter$request$1> continuation) {
        super(2, continuation);
        this.this$0 = snaptubeUnionAdapter;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        SnaptubeUnionAdapter$request$1 snaptubeUnionAdapter$request$1 = new SnaptubeUnionAdapter$request$1(this.this$0, this.$context, continuation);
        snaptubeUnionAdapter$request$1.L$0 = obj;
        return snaptubeUnionAdapter$request$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object m508constructorimpl;
        String str;
        String str2;
        long biddingTokenTimeoutMs;
        Object fillVungleBiddingParam;
        Object f = dr3.f();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                c.b(obj);
                c61 c61Var = (c61) this.L$0;
                Map<String, String> extras = this.this$0.getExtras();
                cr3.e(extras, "extras");
                extras.put(SnaptubeNetworkAdapter.DEVICE_WIDTH, String.valueOf(ib8.d(this.$context)));
                Map<String, String> extras2 = this.this$0.getExtras();
                cr3.e(extras2, "extras");
                extras2.put(SnaptubeNetworkAdapter.DEVICE_HEIGHT, String.valueOf(ib8.c(this.$context)));
                Map<String, String> extras3 = this.this$0.getExtras();
                cr3.e(extras3, "extras");
                str = this.this$0.MTG_SDK_VERSION;
                MintegralSdk mintegralSdk = MintegralSdk.a;
                extras3.put(str, mintegralSdk.g());
                SnaptubeUnionAdapter snaptubeUnionAdapter = this.this$0;
                Context context = this.$context;
                Result.a aVar = Result.Companion;
                Map<String, String> extras4 = snaptubeUnionAdapter.getExtras();
                cr3.e(extras4, "extras");
                str2 = snaptubeUnionAdapter.MTG_BUYER_ID;
                extras4.put(str2, mintegralSdk.e());
                biddingTokenTimeoutMs = snaptubeUnionAdapter.getBiddingTokenTimeoutMs();
                this.label = 1;
                fillVungleBiddingParam = snaptubeUnionAdapter.fillVungleBiddingParam(context, biddingTokenTimeoutMs, this);
                if (fillVungleBiddingParam == f) {
                    return f;
                }
            }
            m508constructorimpl = Result.m508constructorimpl(dd8.a);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(c.a(th));
        }
        SnaptubeUnionAdapter snaptubeUnionAdapter2 = this.this$0;
        Throwable m511exceptionOrNullimpl = Result.m511exceptionOrNullimpl(m508constructorimpl);
        if (m511exceptionOrNullimpl != null) {
            ProductionEnv.logException(snaptubeUnionAdapter2.getPlacementAlias(), m511exceptionOrNullimpl);
        }
        super/*net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter*/.request(this.$context);
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((SnaptubeUnionAdapter$request$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
