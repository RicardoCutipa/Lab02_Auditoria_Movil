package com.snaptube.premium.preview.audio;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads.nativead.AdView;
import com.snaptube.premium.R;
import com.snaptube.premium.utils.LifecycleKtxKt;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.j24;
import o.jv2;
import o.qr7;
import o.rb7;
import o.rq2;
import o.tu2;
import o.xe1;
import o.yi1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.preview.audio.AudioPreviewAdController$setupAd$2", f = "AudioPreviewAdController.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class AudioPreviewAdController$setupAd$2 extends SuspendLambda implements jv2 {
    final /* synthetic */ AdView $adView;
    final /* synthetic */ rq2 $root;
    int label;
    final /* synthetic */ AudioPreviewAdController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioPreviewAdController$setupAd$2(AdView adView, AudioPreviewAdController audioPreviewAdController, rq2 rq2Var, Continuation<? super AudioPreviewAdController$setupAd$2> continuation) {
        super(2, continuation);
        this.$adView = adView;
        this.this$0 = audioPreviewAdController;
        this.$root = rq2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AudioPreviewAdController$setupAd$2(this.$adView, this.this$0, this.$root, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Lifecycle lifecycle;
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
            this.label = 1;
            if (yi1.a(3000L, this) == f) {
                return f;
            }
        }
        final AdView adView = this.$adView;
        final AudioPreviewAdController audioPreviewAdController = this.this$0;
        final rq2 rq2Var = this.$root;
        tu2 tu2Var = new tu2() { // from class: com.snaptube.premium.preview.audio.AudioPreviewAdController$setupAd$2$realShowAd$1

            /* loaded from: classes4.dex */
            public static final class a extends xe1 {
                public final /* synthetic */ AudioPreviewAdController a;
                public final /* synthetic */ rq2 b;

                public a(AudioPreviewAdController audioPreviewAdController, rq2 rq2Var) {
                    this.a = audioPreviewAdController;
                    this.b = rq2Var;
                }

                @Override // o.xe1, o.aa
                public void onAdImpression(String str, String str2, String str3) {
                }

                @Override // o.xe1, o.aa
                public void onAdImpression(String str, String str2, String str3, PubnativeAdModel pubnativeAdModel) {
                    AdsPos adsPos;
                    cr3.f(pubnativeAdModel, "adData");
                    adsPos = this.a.b;
                    if (cr3.a(str, adsPos.pos())) {
                        this.a.t(this.b, str, str2, str3, pubnativeAdModel);
                    }
                }
            }

            /* loaded from: classes4.dex */
            public static final class b extends rb7 {
                public final /* synthetic */ AudioPreviewAdController a;
                public final /* synthetic */ rq2 b;

                public b(AudioPreviewAdController audioPreviewAdController, rq2 rq2Var) {
                    this.a = audioPreviewAdController;
                    this.b = rq2Var;
                }

                @Override // o.rb7
                /* renamed from: d */
                public void c(RxBus.d dVar) {
                    Object obj;
                    AdsPos adsPos;
                    String str = null;
                    if (dVar != null) {
                        obj = dVar.d;
                    } else {
                        obj = null;
                    }
                    if (obj instanceof String) {
                        str = (String) obj;
                    }
                    adsPos = this.a.b;
                    if (cr3.a(str, adsPos.pos())) {
                        this.a.r(this.b);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m166invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m166invoke() {
                AdsPos adsPos;
                qr7 qr7Var;
                qr7 qr7Var2;
                ProductionEnv.d("AudioPreviewAd", "real show ad");
                AdView adView2 = AdView.this;
                AudioPreviewAdController audioPreviewAdController2 = audioPreviewAdController;
                adView2.setAdListener(new a(audioPreviewAdController2, rq2Var));
                adView2.setAdMaxWidth(300);
                adView2.setAdRadius(12);
                adView2.setLayoutId(R.layout.audio_preview_ad);
                adsPos = audioPreviewAdController2.b;
                adView2.setPlacementAlias(adsPos.pos());
                int layoutId = adView2.getLayoutId();
                ProductionEnv.d("AudioPreviewAd", "layoutId: " + layoutId);
                adView2.o0();
                qr7Var = audioPreviewAdController.c;
                if (qr7Var != null) {
                    qr7Var2 = audioPreviewAdController.c;
                    cr3.c(qr7Var2);
                    if (!qr7Var2.isUnsubscribed()) {
                        return;
                    }
                }
                audioPreviewAdController.c = RxBus.d().c(1052).g(RxBus.f).v0(new b(audioPreviewAdController, rq2Var));
            }
        };
        j24 a = ViewTreeLifecycleOwner.a(this.$adView);
        if (a != null && (lifecycle = a.getLifecycle()) != null) {
            LifecycleKtxKt.b(lifecycle, tu2Var);
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((AudioPreviewAdController$setupAd$2) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
