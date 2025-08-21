package com.snaptube.plugin.extension.nonlifecycle.viewmodel;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.format.DateUtils;
import com.mbridge.msdk.c.h;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.ads_log_v2.AdImpressionSceneTrack;
import com.snaptube.ads_log_v2.AdLogV2Action;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.ads_log_v2.b;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.player_guide.f;
import com.snaptube.plugin.extension.ins.view.DownloadButton;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.RewardLoader;
import com.snaptube.premium.app.PhoenixApplication;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.base.config.GlobalConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.request.model.AdLogDataFromAdModel;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import net.pubnative.mediation.utils.NewUserProtectionUtils;
import o.c61;
import o.ca8;
import o.cn0;
import o.cr3;
import o.dd8;
import o.di4;
import o.dr3;
import o.du2;
import o.ee0;
import o.en7;
import o.eu2;
import o.fb1;
import o.hz4;
import o.i14;
import o.ig1;
import o.io2;
import o.j24;
import o.jg1;
import o.jo2;
import o.jv2;
import o.k24;
import o.lv2;
import o.m03;
import o.nf1;
import o.o7;
import o.qp1;
import o.rp1;
import o.t9;
import o.tb6;
import o.tu2;
import o.uc;
import o.vb;
import o.vl5;
import o.vu2;
import o.y9;
import o.z06;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 c2\u00020\u0001:\u0003%*.B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J;\u0010!\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001c2\u0014\u0010 \u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0004\u0012\u00020\f0\u001e¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\f¢\u0006\u0004\b#\u0010$R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001b\u00102\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001b\u00107\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010/\u001a\u0004\b5\u00106R\u001b\u0010;\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u0010/\u001a\u0004\b9\u0010:R\u001d\u0010A\u001a\b\u0012\u0004\u0012\u00020-0<8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\"\u0010I\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\u000f0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010>R\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00020-0L8\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR(\u0010X\u001a\u00020\b*\u00020R2\u0006\u0010S\u001a\u00020\b8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u0014\u0010\\\u001a\u00020Y8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[R\u0016\u0010^\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b]\u0010(R\u0014\u0010b\u001a\u00020_8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b`\u0010a¨\u0006d"}, d2 = {"Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/ChooseFormatAdRewardViewModel;", "Lo/jg1;", "Landroid/os/Bundle;", SnapAdConstants.KEY_PARAMS, "<init>", "(Landroid/os/Bundle;)V", "", "code", "", "startMils", "Lnet/pubnative/mediation/request/model/PubnativeAdModel;", "adModel", "Lo/dd8;", "g0", "(IJLnet/pubnative/mediation/request/model/PubnativeAdModel;)V", "Lo/uc;", "W", "()Lo/uc;", DbParams.KEY_CHANNEL_RESULT, "f0", "(Lo/uc;)V", "Lo/j24;", "owner", "u", "(Lo/j24;)V", "Landroid/content/Context;", "context", "lifecycleOwner", "Lcom/snaptube/plugin/extension/ins/view/DownloadButton$Status;", "status", "Lkotlin/Function1;", "Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/RewardLoader$RewardedResult;", "onPass", "t", "(Landroid/content/Context;Lo/j24;Lcom/snaptube/plugin/extension/ins/view/DownloadButton$Status;Lo/vu2;)V", "b0", "()V", "a", "Landroid/os/Bundle;", "S", "()Landroid/os/Bundle;", "", "b", "Ljava/lang/String;", "keyLastExecutionGuideRewardTime", "", com.snaptube.player_guide.c.a, "Lo/i14;", "X", "()Z", "shouldGuideReward", "Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/RewardLoader;", "d", "T", "()Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/RewardLoader;", "rewardLoader", "e", "V", "()I", "rewardTime", "Lo/hz4;", f.c, "Lo/hz4;", "d0", "()Lo/hz4;", "isAdRewardLoading", "Lo/o7;", "g", "Lo/o7;", "getAdCache", "()Lo/o7;", "setAdCache", "(Lo/o7;)V", "adCache", h.a, "_adValidResul", "Lo/io2;", "i", "Lo/io2;", "e0", "()Lo/io2;", "isNeedAdReward", "Landroid/content/SharedPreferences;", "value", "N", "(Landroid/content/SharedPreferences;)J", "h0", "(Landroid/content/SharedPreferences;J)V", "lastGuideExecutionDate", "Lcom/snaptube/player_guide/PlayerGuideAdPos;", "C", "()Lcom/snaptube/player_guide/PlayerGuideAdPos;", "guideAdPos", "Z", "showFrequencyBundle", "Lcom/snaptube/ads/base/AdsPos;", SnapAdConstants.KEY_Y, "()Lcom/snaptube/ads/base/AdsPos;", AdFbPostKey.AD_POS, "j", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nChooseFormatAdRewardViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChooseFormatAdRewardViewModel.kt\ncom/snaptube/plugin/extension/nonlifecycle/viewmodel/ChooseFormatAdRewardViewModel\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 SharedPreferencesKtx.kt\ncom/snaptube/premium/utils/SharedPreferencesKtxKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,306:1\n47#2:307\n49#2:311\n50#3:308\n55#3:310\n106#4:309\n8#5,4:312\n1#6:316\n*S KotlinDebug\n*F\n+ 1 ChooseFormatAdRewardViewModel.kt\ncom/snaptube/plugin/extension/nonlifecycle/viewmodel/ChooseFormatAdRewardViewModel\n*L\n107#1:307\n107#1:311\n107#1:308\n107#1:310\n107#1:309\n59#1:312,4\n*E\n"})
/* loaded from: classes3.dex */
public final class ChooseFormatAdRewardViewModel implements jg1 {
    public static final a j = new a(null);
    public final Bundle a;
    public final String b;
    public final i14 c;
    public final i14 d;
    public final i14 e;
    public final hz4 f;
    @Inject
    public o7 g;
    public final hz4 h;
    public final io2 i;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public static /* synthetic */ void j(a aVar, Bundle bundle, AdsPos adsPos, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                bundle = null;
            }
            if ((i & 4) != 0) {
                str = "panel";
            }
            aVar.i(bundle, adsPos, str);
        }

        public final Bundle c(Bundle bundle, boolean z) {
            cr3.f(bundle, "<this>");
            vl5.a(bundle, t9.a.a(), z);
            bundle.putString("frequency_host", cn0.h(bundle));
            return bundle;
        }

        public final void d() {
            j(this, null, AdsPos.BATCH_DOWNLOAD_REWARD, null, 5, null);
        }

        public final void e() {
            j(this, null, AdsPos.DOWNLOAD_OUTSIDE_REWARD, "copy_link", 1, null);
        }

        public final AdsPos f(Bundle bundle) {
            if (cr3.a(cn0.p(bundle), Boolean.TRUE)) {
                return AdsPos.BATCH_DOWNLOAD_REWARD;
            }
            return AdsPos.DOWNLOAD_OUTSIDE_REWARD;
        }

        public final boolean g(Bundle bundle) {
            String str;
            if (bundle != null) {
                str = cn0.j(bundle);
            } else {
                str = null;
            }
            return z06.a(str);
        }

        public final uc h(Bundle bundle) {
            boolean z;
            String str;
            if (NewUserProtectionUtils.isInNewUserProtection()) {
                return new uc.b("new user protection", "");
            }
            if (bundle != null) {
                z = cr3.a(cn0.p(bundle), Boolean.TRUE);
            } else {
                z = false;
            }
            if (z) {
                return uc.c.d;
            }
            if (g(bundle)) {
                return uc.c.d;
            }
            if (bundle != null) {
                str = cn0.j(bundle);
            } else {
                str = null;
            }
            return new uc.b("in exclude position source", str);
        }

        public final void i(Bundle bundle, AdsPos adsPos, String str) {
            Bundle bundle2;
            vb c;
            cr3.f(adsPos, "adsPos");
            cr3.f(str, "scene");
            if (uc.c.a(h(bundle)) || bundle == null) {
                eu2 eu2Var = eu2.a;
                String pos = adsPos.pos();
                cr3.e(pos, "adsPos.pos()");
                if (bundle != null) {
                    bundle2 = c(bundle, true);
                } else {
                    bundle2 = null;
                }
                if (eu2Var.e(pos, bundle2)) {
                    rp1 rp1Var = rp1.a;
                    if (bundle == null) {
                        bundle = ee0.a(ca8.a("report_extras", di4.e(ca8.a("position_source", "action_send"))));
                    }
                    int c2 = tb6.c(rp1Var.a(bundle), 0);
                    vb.a aVar = vb.e;
                    String pos2 = adsPos.pos();
                    cr3.e(pos2, "adsPos.pos()");
                    if (c2 > 0) {
                        c = aVar.a(pos2);
                    } else {
                        c = vb.a.c(aVar, pos2, 0.0f, 2, null);
                    }
                    ((com.snaptube.premium.app.a) fb1.a(PhoenixApplication.y())).F0().c(c.a("ad_request_scene", str).a("available_download_count", Integer.valueOf(c2)));
                }
            }
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        void N(ChooseFormatAdRewardViewModel chooseFormatAdRewardViewModel);
    }

    /* loaded from: classes3.dex */
    public static final class c implements du2 {
        @Override // o.du2
        public Bundle a(String str, Bundle bundle) {
            return du2.a.a(this, str, bundle);
        }

        @Override // o.du2
        public uc b(String str, Bundle bundle) {
            cr3.f(str, AdFbPostKey.AD_POS);
            int a = rp1.a.a(bundle);
            if (a <= 0) {
                return uc.c.d;
            }
            return new uc.b("in download count interval", String.valueOf(a));
        }

        @Override // o.du2
        public uc c(String str, Bundle bundle) {
            cr3.f(str, AdFbPostKey.AD_POS);
            return uc.c.d;
        }
    }

    /* loaded from: classes3.dex */
    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[DownloadButton.Status.values().length];
            try {
                iArr[DownloadButton.Status.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DownloadButton.Status.RETRY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    static {
        eu2 eu2Var = eu2.a;
        String pos = AdsPos.BATCH_DOWNLOAD_REWARD.pos();
        cr3.e(pos, "BATCH_DOWNLOAD_REWARD.pos()");
        eu2Var.k(pos, new c());
        String pos2 = AdsPos.DOWNLOAD_OUTSIDE_REWARD.pos();
        cr3.e(pos2, "DOWNLOAD_OUTSIDE_REWARD.pos()");
        eu2Var.k(pos2, new c());
    }

    public ChooseFormatAdRewardViewModel(Bundle bundle) {
        int i;
        this.a = bundle;
        String pos = y().pos();
        this.b = pos + "_last_execution_guide_reward_time";
        this.c = kotlin.b.b(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewModel$shouldGuideReward$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                PlayerGuideAdPos C;
                long N;
                IPlayerGuide b0 = m03.b0();
                C = ChooseFormatAdRewardViewModel.this.C();
                boolean b2 = b0.b(C);
                boolean z = false;
                if (!b2 && t9.a.a()) {
                    ChooseFormatAdRewardViewModel chooseFormatAdRewardViewModel = ChooseFormatAdRewardViewModel.this;
                    SharedPreferences genericSharedPrefs = GlobalConfig.getGenericSharedPrefs();
                    cr3.e(genericSharedPrefs, "getGenericSharedPrefs()");
                    N = chooseFormatAdRewardViewModel.N(genericSharedPrefs);
                    if (!DateUtils.isToday(N)) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            }
        });
        this.d = kotlin.b.b(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewModel$rewardLoader$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final RewardLoader invoke() {
                boolean X;
                AdsPos y;
                AdsPos y2;
                Bundle Z;
                PlayerGuideAdPos C;
                X = ChooseFormatAdRewardViewModel.this.X();
                if (X) {
                    C = ChooseFormatAdRewardViewModel.this.C();
                    return new GuideRewardLoader(C);
                }
                y = ChooseFormatAdRewardViewModel.this.y();
                String pos2 = y.pos();
                cr3.e(pos2, "adPos.pos()");
                eu2 eu2Var = eu2.a;
                y2 = ChooseFormatAdRewardViewModel.this.y();
                String pos3 = y2.pos();
                cr3.e(pos3, "adPos.pos()");
                Z = ChooseFormatAdRewardViewModel.this.Z();
                return new AdRewardLoader(pos2, eu2Var.a(pos3, Z));
            }
        });
        this.e = kotlin.b.b(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewModel$rewardTime$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Integer invoke() {
                ChooseFormatAdRewardViewModel.this.X();
                return 2;
            }
        });
        this.f = T().c();
        final hz4 a2 = en7.a(W());
        this.h = a2;
        this.i = new io2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewModel$special$$inlined$map$1

            /* renamed from: com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewModel$special$$inlined$map$1$2  reason: invalid class name */
            /* loaded from: classes3.dex */
            public static final class AnonymousClass2 implements jo2 {
                public final /* synthetic */ jo2 a;

                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @DebugMetadata(c = "com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewModel$special$$inlined$map$1$2", f = "ChooseFormatAdRewardViewModel.kt", i = {}, l = {Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "emit", n = {}, s = {})
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
                /* renamed from: com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewModel$special$$inlined$map$1$2$1  reason: invalid class name */
                /* loaded from: classes3.dex */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(jo2 jo2Var) {
                    this.a = jo2Var;
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
                @Override // o.jo2
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewModel$special$$inlined$map$1$2$1 r0 = (com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewModel$special$$inlined$map$1$2$1 r0 = new com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewModel$special$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = o.dr3.f()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.c.b(r6)
                        goto L4b
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.c.b(r6)
                        o.jo2 r6 = r4.a
                        o.uc r5 = (o.uc) r5
                        o.uc$a r2 = o.uc.c
                        boolean r5 = r2.a(r5)
                        java.lang.Boolean r5 = o.nc0.a(r5)
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L4b
                        return r1
                    L4b:
                        o.dd8 r5 = o.dd8.a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewModel$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // o.io2
            public Object collect(jo2 jo2Var, Continuation continuation) {
                Object collect = io2.this.collect(new AnonymousClass2(jo2Var), continuation);
                if (collect == dr3.f()) {
                    return collect;
                }
                return dd8.a;
            }
        };
        qp1.a aVar = qp1.a;
        if (X()) {
            i = 1;
        } else {
            i = 3;
        }
        aVar.c(i);
        if (bundle != null) {
            j.c(bundle, !X());
        }
        ((b) fb1.a(PhoenixApplication.y())).N(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AdsPos y() {
        return j.f(this.a);
    }

    public final PlayerGuideAdPos C() {
        boolean z;
        PlayerGuideAdPos playerGuideAdPos;
        String str;
        Bundle bundle = this.a;
        if (bundle != null) {
            z = cr3.a(cn0.p(bundle), Boolean.TRUE);
        } else {
            z = false;
        }
        if (z) {
            playerGuideAdPos = PlayerGuideAdPos.AD_POS_BATCH_DOWNLOAD_REWARD;
            str = "AD_POS_BATCH_DOWNLOAD_REWARD";
        } else {
            playerGuideAdPos = PlayerGuideAdPos.AD_POS_DOWNLOAD_OUTSIDE_REWARD;
            str = "AD_POS_DOWNLOAD_OUTSIDE_REWARD";
        }
        cr3.e(playerGuideAdPos, str);
        return playerGuideAdPos;
    }

    @Override // o.jg1
    public /* synthetic */ void F(j24 j24Var) {
        ig1.c(this, j24Var);
    }

    @Override // o.jg1
    public /* synthetic */ void M(j24 j24Var) {
        ig1.d(this, j24Var);
    }

    public final long N(SharedPreferences sharedPreferences) {
        return sharedPreferences.getLong(this.b, 0L);
    }

    public final Bundle S() {
        return this.a;
    }

    public final RewardLoader T() {
        return (RewardLoader) this.d.getValue();
    }

    public final int V() {
        return ((Number) this.e.getValue()).intValue();
    }

    public final uc W() {
        return y9.a(j.h(this.a), new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewModel$getRewardValidResult$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final uc invoke() {
                AdsPos y;
                Bundle Z;
                eu2 eu2Var = eu2.a;
                y = ChooseFormatAdRewardViewModel.this.y();
                String pos = y.pos();
                cr3.e(pos, "adPos.pos()");
                Z = ChooseFormatAdRewardViewModel.this.Z();
                return eu2Var.b(pos, Z);
            }
        });
    }

    public final boolean X() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    public final Bundle Z() {
        Bundle bundle = this.a;
        if (bundle != null) {
            return j.c(bundle, !X());
        }
        return null;
    }

    public final void b0() {
        f0(new uc.b("intercept", "interceptClick"));
    }

    public final hz4 d0() {
        return this.f;
    }

    public final io2 e0() {
        return this.i;
    }

    public final void f0(uc ucVar) {
        String pos;
        if (cr3.a(cn0.p(this.a), Boolean.TRUE) || j.g(this.a)) {
            if (X()) {
                pos = C().getName();
            } else {
                pos = y().pos();
            }
            AdImpressionSceneTrack adImpressionSceneTrack = AdImpressionSceneTrack.a;
            cr3.e(pos, AdFbPostKey.AD_POS);
            adImpressionSceneTrack.a(pos, ucVar);
        }
    }

    public final void g0(int i, long j2, PubnativeAdModel pubnativeAdModel) {
        AdLogV2Event.a b2 = AdLogV2Event.a.b(AdLogV2Action.USER_EARNED_REWARD);
        if (pubnativeAdModel != null) {
            b2.R(new AdLogDataFromAdModel(pubnativeAdModel));
        }
        com.snaptube.ads_log_v2.b.g().j(b2.k(y().pos()).x(kotlin.collections.d.j(ca8.a("strategy_type", rp1.a.b(this.a)), ca8.a(IntentUtil.DURATION, Long.valueOf(System.currentTimeMillis() - j2)), ca8.a("error_no", String.valueOf(i)))).a());
    }

    public final void h0(SharedPreferences sharedPreferences, long j2) {
        SharedPreferences.Editor edit = sharedPreferences.edit();
        cr3.e(edit, "editor");
        edit.putLong(this.b, j2);
        edit.apply();
    }

    @Override // o.jg1
    public /* synthetic */ void onDestroy(j24 j24Var) {
        ig1.b(this, j24Var);
    }

    @Override // o.jg1
    public /* synthetic */ void onStart(j24 j24Var) {
        ig1.e(this, j24Var);
    }

    @Override // o.jg1
    public /* synthetic */ void onStop(j24 j24Var) {
        ig1.f(this, j24Var);
    }

    public final void t(final Context context, final j24 j24Var, DownloadButton.Status status, final vu2 vu2Var) {
        cr3.f(context, "context");
        cr3.f(j24Var, "lifecycleOwner");
        cr3.f(status, "status");
        cr3.f(vu2Var, "onPass");
        tu2 tu2Var = new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewModel$checkReward$launchReward$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m129invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m129invoke() {
                boolean X;
                RewardLoader T;
                X = ChooseFormatAdRewardViewModel.this.X();
                if (X) {
                    ChooseFormatAdRewardViewModel chooseFormatAdRewardViewModel = ChooseFormatAdRewardViewModel.this;
                    SharedPreferences genericSharedPrefs = GlobalConfig.getGenericSharedPrefs();
                    cr3.e(genericSharedPrefs, "getGenericSharedPrefs()");
                    chooseFormatAdRewardViewModel.h0(genericSharedPrefs, System.currentTimeMillis());
                }
                final long currentTimeMillis = System.currentTimeMillis();
                T = ChooseFormatAdRewardViewModel.this.T();
                Context context2 = context;
                final j24 j24Var2 = j24Var;
                final ChooseFormatAdRewardViewModel chooseFormatAdRewardViewModel2 = ChooseFormatAdRewardViewModel.this;
                final vu2 vu2Var2 = vu2Var;
                T.d(context2, j24Var2, new lv2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewModel$checkReward$launchReward$1.1

                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
                    @DebugMetadata(c = "com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewModel$checkReward$launchReward$1$1$3", f = "ChooseFormatAdRewardViewModel.kt", i = {}, l = {184}, m = "invokeSuspend", n = {}, s = {})
                    /* renamed from: com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewModel$checkReward$launchReward$1$1$3  reason: invalid class name */
                    /* loaded from: classes3.dex */
                    public static final class AnonymousClass3 extends SuspendLambda implements jv2 {
                        int label;
                        final /* synthetic */ ChooseFormatAdRewardViewModel this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass3(ChooseFormatAdRewardViewModel chooseFormatAdRewardViewModel, Continuation<? super AnonymousClass3> continuation) {
                            super(2, continuation);
                            this.this$0 = chooseFormatAdRewardViewModel;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @NotNull
                        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                            return new AnonymousClass3(this.this$0, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @Nullable
                        public final Object invokeSuspend(@NotNull Object obj) {
                            hz4 hz4Var;
                            uc W;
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
                                hz4Var = this.this$0.h;
                                W = this.this$0.W();
                                this.label = 1;
                                if (hz4Var.emit(W, this) == f) {
                                    return f;
                                }
                            }
                            return dd8.a;
                        }

                        @Override // o.jv2
                        @Nullable
                        public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
                            return ((AnonymousClass3) create(c61Var, continuation)).invokeSuspend(dd8.a);
                        }
                    }

                    /* renamed from: com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewModel$checkReward$launchReward$1$1$a */
                    /* loaded from: classes3.dex */
                    public /* synthetic */ class a {
                        public static final /* synthetic */ int[] a;

                        static {
                            int[] iArr = new int[RewardLoader.RewardedResult.values().length];
                            try {
                                iArr[RewardLoader.RewardedResult.REWARDED.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[RewardLoader.RewardedResult.NO_FILL.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            try {
                                iArr[RewardLoader.RewardedResult.UNREWARDED.ordinal()] = 3;
                            } catch (NoSuchFieldError unused3) {
                            }
                            try {
                                iArr[RewardLoader.RewardedResult.UNKNOWN.ordinal()] = 4;
                            } catch (NoSuchFieldError unused4) {
                            }
                            a = iArr;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // o.lv2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((RewardLoader.RewardedResult) obj, ((Number) obj2).intValue(), (PubnativeAdModel) obj3);
                        return dd8.a;
                    }

                    public final void invoke(@NotNull RewardLoader.RewardedResult rewardedResult, int i, @Nullable PubnativeAdModel pubnativeAdModel) {
                        int V;
                        cr3.f(rewardedResult, DbParams.KEY_CHANNEL_RESULT);
                        int i2 = a.a[rewardedResult.ordinal()];
                        if (i2 == 1) {
                            rp1 rp1Var = rp1.a;
                            Bundle S = ChooseFormatAdRewardViewModel.this.S();
                            V = ChooseFormatAdRewardViewModel.this.V();
                            rp1Var.f(S, V);
                            vu2Var2.invoke(RewardLoader.RewardedResult.REWARDED);
                            ChooseFormatAdRewardViewModel.this.g0(i, currentTimeMillis, pubnativeAdModel);
                        } else if (i2 == 2) {
                            rp1.a.e(ChooseFormatAdRewardViewModel.this.S(), System.currentTimeMillis() - currentTimeMillis);
                            vu2Var2.invoke(RewardLoader.RewardedResult.NO_FILL);
                            ChooseFormatAdRewardViewModel.this.g0(i, currentTimeMillis, pubnativeAdModel);
                            ChooseFormatAdRewardViewModel.this.f0(new uc.b("no cache", "no_fill"));
                        } else if (i2 == 3) {
                            AdLogV2Event.a b2 = AdLogV2Event.a.b(AdLogV2Action.USER_GIVEUP_REWARD);
                            if (pubnativeAdModel != null) {
                                b2.R(new AdLogDataFromAdModel(pubnativeAdModel));
                            }
                            b.g().j(b2.a());
                        } else if (i2 == 4) {
                            rp1.a.e(ChooseFormatAdRewardViewModel.this.S(), System.currentTimeMillis() - currentTimeMillis);
                            vu2Var2.invoke(RewardLoader.RewardedResult.UNKNOWN);
                            ChooseFormatAdRewardViewModel.this.g0(i, currentTimeMillis, pubnativeAdModel);
                        }
                        zd0.d(k24.a(j24Var2), null, null, new AnonymousClass3(ChooseFormatAdRewardViewModel.this, null), 3, null);
                    }
                });
            }
        };
        int i = d.a[status.ordinal()];
        if (i == 1 || i == 2) {
            uc ucVar = (uc) this.h.getValue();
            if (uc.c.a(ucVar)) {
                tu2Var.invoke();
                return;
            }
            f0(ucVar);
            vu2Var.invoke(null);
        }
    }

    @Override // o.jg1
    public void u(j24 j24Var) {
        cr3.f(j24Var, "owner");
        ig1.a(this, j24Var);
        a.j(j, this.a, y(), null, 4, null);
        j24Var.getLifecycle().a(T());
    }
}
