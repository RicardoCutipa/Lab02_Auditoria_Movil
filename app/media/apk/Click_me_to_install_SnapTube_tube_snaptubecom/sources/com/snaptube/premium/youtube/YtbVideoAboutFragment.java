package com.snaptube.premium.youtube;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.base.ktx.ObservableKt;
import com.snaptube.dataadapter.model.Button;
import com.snaptube.dataadapter.model.SubscribeButton;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.mixed_list.dialog.BaseBottomSheetDialogFragment;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.base.ui.DrawableResizeTextView;
import com.snaptube.premium.log.video.VideoTracker;
import com.snaptube.premium.youtube.YtbVideoAboutFragment;
import com.snaptube.premium.youtube.b;
import com.snaptube.ui.SubscribeView;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import o.aa2;
import o.cr3;
import o.dc6;
import o.dd8;
import o.dq3;
import o.fe3;
import o.hi6;
import o.i14;
import o.ih3;
import o.it2;
import o.m08;
import o.mv2;
import o.nf1;
import o.qr7;
import o.rd5;
import o.ri0;
import o.rx3;
import o.tu2;
import o.uv2;
import o.v90;
import o.vc3;
import o.ve6;
import o.vu2;
import o.y41;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 t2\u00020\u0001:\u0001uB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00020\t*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u001f\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\u0006J\u0017\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"H\u0002¢\u0006\u0004\b$\u0010%J+\u0010,\u001a\u00020#2\u0006\u0010'\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\tH\u0017¢\u0006\u0004\b.\u0010\u0003J!\u00100\u001a\u00020\t2\u0006\u0010/\u001a\u00020#2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b2\u0010\u0012J\u0015\u00104\u001a\u00020\t2\u0006\u00103\u001a\u00020\u0004¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\tH\u0016¢\u0006\u0004\b6\u0010\u0003J\u000f\u00107\u001a\u00020\tH\u0016¢\u0006\u0004\b7\u0010\u0003J\u000f\u00108\u001a\u00020\u0007H\u0016¢\u0006\u0004\b8\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u001b\u0010A\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u00109R\u001d\u0010E\u001a\u0004\u0018\u00010\u00178FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bB\u0010?\u001a\u0004\bC\u0010DR\u001b\u0010H\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010?\u001a\u0004\bG\u00109R\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR$\u0010V\u001a\u0004\u0018\u00010O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010^\u001a\u0004\u0018\u00010W8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u0016\u0010a\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010d\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010`R\u0016\u0010h\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010`R\u001b\u0010n\u001a\u00020i8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\u0014\u0010q\u001a\u00020:8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bo\u0010pR\u0014\u0010s\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\br\u0010\u0006¨\u0006v"}, d2 = {"Lcom/snaptube/premium/youtube/YtbVideoAboutFragment;", "Lcom/snaptube/mixed_list/dialog/BaseBottomSheetDialogFragment;", "<init>", "()V", "", "T2", "()Z", "", "maxHeight", "Lo/dd8;", "r3", "(I)V", "h3", "U2", "n3", "Lcom/wandoujia/em/common/protomodel/Card;", "card", "d3", "(Lcom/wandoujia/em/common/protomodel/Card;)V", "Landroid/widget/TextView;", "enable", "e3", "(Landroid/widget/TextView;Z)V", "", "textWithUrls", "q3", "(Ljava/lang/String;)V", "Lcom/snaptube/dataadapter/model/SubscribeButton;", "subscribeButton", "subscribeCount", "creatorName", "s3", "(Lcom/snaptube/dataadapter/model/SubscribeButton;Ljava/lang/String;Ljava/lang/String;)V", "a3", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroid/view/View;", "c3", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onStart", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "p3", "added", "o3", "(Z)V", "onStop", "onDestroyView", "getTheme", "()I", "Lo/it2;", "d", "Lo/it2;", "_binding", "e", "Lo/dc6;", "W2", "dialogHeight", f.c, "Y2", "()Ljava/lang/String;", IntentUtil.KEY_SNAPTUBE_VIDEO_ID, "g", "l0", "holderId", "Lo/qr7;", h.a, "Lo/qr7;", "subscription", "i", "Lcom/wandoujia/em/common/protomodel/Card;", "Lo/vc3;", "j", "Lo/vc3;", "X2", "()Lo/vc3;", "f3", "(Lo/vc3;)V", "listActionListener", "Lo/fe3;", CampaignEx.JSON_KEY_AD_K, "Lo/fe3;", "getPlaybackMenuHandler", "()Lo/fe3;", "g3", "(Lo/fe3;)V", "playbackMenuHandler", "l", "Z", "shown", "m", "I", "lastBehaviorState", "n", "adjustHeight", o.a, "renderSuccess", "Lcom/snaptube/premium/youtube/b$b;", TtmlNode.TAG_P, "Lo/i14;", "Z2", "()Lcom/snaptube/premium/youtube/b$b;", "viewModel", "V2", "()Lo/it2;", "binding", "b3", "isYoutubeLogin", "q", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nYtbVideoAboutFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 YtbVideoAboutFragment.kt\ncom/snaptube/premium/youtube/YtbVideoAboutFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,371:1\n1#2:372\n329#3,4:373\n262#3,2:377\n262#3,2:379\n262#3,2:381\n262#3,2:383\n262#3,2:385\n262#3,2:387\n262#3,2:389\n262#3,2:391\n*S KotlinDebug\n*F\n+ 1 YtbVideoAboutFragment.kt\ncom/snaptube/premium/youtube/YtbVideoAboutFragment\n*L\n137#1:373,4\n214#1:377,2\n217#1:379,2\n237#1:381,2\n250#1:383,2\n251#1:385,2\n298#1:387,2\n302#1:389,2\n304#1:391,2\n*E\n"})
/* loaded from: classes4.dex */
public final class YtbVideoAboutFragment extends BaseBottomSheetDialogFragment {
    public it2 d;
    public final dc6 e;
    public final dc6 f;
    public final dc6 g;
    public qr7 h;
    public Card i;
    public vc3 j;
    public fe3 k;
    public boolean l;
    public int m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f485o;
    public final i14 p;
    public static final /* synthetic */ rx3[] r = {ve6.i(new PropertyReference1Impl(YtbVideoAboutFragment.class, "dialogHeight", "getDialogHeight()I", 0)), ve6.i(new PropertyReference1Impl(YtbVideoAboutFragment.class, IntentUtil.KEY_SNAPTUBE_VIDEO_ID, "getVideoId()Ljava/lang/String;", 0)), ve6.i(new PropertyReference1Impl(YtbVideoAboutFragment.class, "holderId", "getHolderId()I", 0))};
    public static final a q = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final YtbVideoAboutFragment a(String str, int i, int i2) {
            YtbVideoAboutFragment ytbVideoAboutFragment = new YtbVideoAboutFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("args_height", i);
            bundle.putString("args_video_id", str);
            bundle.putInt("args_holder_id", i2);
            ytbVideoAboutFragment.setArguments(bundle);
            return ytbVideoAboutFragment;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends BottomSheetBehavior.g {
        public final /* synthetic */ BottomSheetBehavior b;

        public b(BottomSheetBehavior bottomSheetBehavior) {
            this.b = bottomSheetBehavior;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void a(View view, float f) {
            cr3.f(view, "bottomSheet");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void b(View view, int i) {
            cr3.f(view, "bottomSheet");
            if (i == 3 && !YtbVideoAboutFragment.this.n) {
                this.b.A0(4);
                YtbVideoAboutFragment ytbVideoAboutFragment = YtbVideoAboutFragment.this;
                ytbVideoAboutFragment.n = ytbVideoAboutFragment.T2();
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class c implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public c(vu2 vu2Var) {
            cr3.f(vu2Var, "function");
            this.a = vu2Var;
        }

        @Override // o.uv2
        public final mv2 a() {
            return this.a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof rd5) && (obj instanceof uv2)) {
                return cr3.a(a(), ((uv2) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }

        @Override // o.rd5
        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    public YtbVideoAboutFragment() {
        v90 b2 = aa2.b(this, "args_height", null, 2, null);
        rx3[] rx3VarArr = r;
        this.e = b2.a(this, rx3VarArr[0]);
        this.f = aa2.b(this, "args_video_id", null, 2, null).a(this, rx3VarArr[1]);
        this.g = aa2.b(this, "args_holder_id", null, 2, null).a(this, rx3VarArr[2]);
        this.m = -1;
        this.p = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.youtube.YtbVideoAboutFragment$viewModel$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final b.C0449b invoke() {
                b.a aVar = b.a;
                FragmentActivity requireActivity = YtbVideoAboutFragment.this.requireActivity();
                cr3.e(requireActivity, "requireActivity()");
                return aVar.a(requireActivity);
            }
        });
    }

    public static final void i3(YtbVideoAboutFragment ytbVideoAboutFragment, View view) {
        cr3.f(ytbVideoAboutFragment, "this$0");
        vc3 vc3Var = ytbVideoAboutFragment.j;
        if (vc3Var != null) {
            vc3Var.g0(view.getContext(), ytbVideoAboutFragment.i, new Intent("phoenix.intent.action.SUBSCRIBE"));
        }
        ytbVideoAboutFragment.U2();
    }

    public static final void j3(YtbVideoAboutFragment ytbVideoAboutFragment, View view) {
        cr3.f(ytbVideoAboutFragment, "this$0");
        fe3 fe3Var = ytbVideoAboutFragment.k;
        if (fe3Var != null) {
            fe3Var.q0();
        }
        VideoTracker.o("youtube_like_video");
        ytbVideoAboutFragment.U2();
    }

    public static final void k3(YtbVideoAboutFragment ytbVideoAboutFragment, View view) {
        cr3.f(ytbVideoAboutFragment, "this$0");
        fe3 fe3Var = ytbVideoAboutFragment.k;
        if (fe3Var != null) {
            fe3Var.I();
        }
        ytbVideoAboutFragment.dismiss();
    }

    private final int l0() {
        return ((Number) this.g.a(this, r[2])).intValue();
    }

    public static final void l3(YtbVideoAboutFragment ytbVideoAboutFragment, View view) {
        cr3.f(ytbVideoAboutFragment, "this$0");
        fe3 fe3Var = ytbVideoAboutFragment.k;
        if (fe3Var != null) {
            fe3Var.p2();
        }
        VideoTracker.o("click_add_to_watch_later");
        ytbVideoAboutFragment.U2();
    }

    public static final void m3(YtbVideoAboutFragment ytbVideoAboutFragment, View view) {
        Intent b2;
        cr3.f(ytbVideoAboutFragment, "this$0");
        String h = ri0.h(ytbVideoAboutFragment.i, 20043);
        if (h != null && (b2 = dq3.b(h)) != null) {
            b2.putExtra("phoenix.intent.extra.IS_ACTIVITY_INTENT", true);
            vc3 vc3Var = ytbVideoAboutFragment.j;
            if (vc3Var != null) {
                vc3Var.g0(ytbVideoAboutFragment.requireContext(), ytbVideoAboutFragment.i, b2);
            }
        }
        ytbVideoAboutFragment.dismiss();
    }

    private final void n3() {
        rx.c g = RxBus.d().c(1069, 1070, 1263).g(RxBus.f);
        cr3.e(g, "getInstance()\n      .fil…s.OBSERVE_ON_MAIN_THREAD)");
        this.h = ObservableKt.i(g, new vu2() { // from class: com.snaptube.premium.youtube.YtbVideoAboutFragment$setupSubscription$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                Card card;
                if (dVar != null) {
                    Object obj = dVar.d;
                    if (obj instanceof Card) {
                        int i = dVar.a;
                        if (i == 1069 || i == 1070) {
                            cr3.d(obj, "null cannot be cast to non-null type com.wandoujia.em.common.protomodel.Card");
                            card = YtbVideoAboutFragment.this.i;
                            if (ri0.J((Card) obj, card)) {
                                Object obj2 = dVar.e;
                                if (obj2 instanceof Card) {
                                    cr3.e(obj2, "event.obj2");
                                    if (!(obj2 instanceof Card)) {
                                        obj2 = null;
                                    }
                                    Card card2 = (Card) obj2;
                                    if (card2 != null) {
                                        YtbVideoAboutFragment.this.p3(card2);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        });
        Z2().t(l0()).i(getViewLifecycleOwner(), new c(new vu2() { // from class: com.snaptube.premium.youtube.YtbVideoAboutFragment$setupSubscription$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Card) obj);
                return dd8.a;
            }

            public final void invoke(@Nullable Card card) {
                if (card != null) {
                    YtbVideoAboutFragment ytbVideoAboutFragment = YtbVideoAboutFragment.this;
                    ytbVideoAboutFragment.i = card;
                    ytbVideoAboutFragment.d3(card);
                }
            }
        }));
    }

    public final boolean T2() {
        int W2;
        if (this.d == null) {
            return false;
        }
        if (V2().j.getHeight() > (W2() - V2().j.getY()) - V2().f.getY()) {
            W2 = -1;
        } else {
            W2 = W2();
        }
        r3(W2);
        return this.f485o;
    }

    public final void U2() {
        if (!b3()) {
            dismiss();
        }
    }

    public final it2 V2() {
        it2 it2Var = this.d;
        cr3.c(it2Var);
        return it2Var;
    }

    public final int W2() {
        return ((Number) this.e.a(this, r[0])).intValue();
    }

    public final vc3 X2() {
        return this.j;
    }

    public final String Y2() {
        return (String) this.f.a(this, r[1]);
    }

    public final b.C0449b Z2() {
        return (b.C0449b) this.p.getValue();
    }

    public final boolean a3() {
        String Y2 = Y2();
        if (Y2 == null || !b3() || !com.snaptube.premium.share.f.G(Y2)) {
            return false;
        }
        return true;
    }

    public final boolean b3() {
        ih3 r2 = PhoenixApplication.B().b().r();
        if (r2 == null || !r2.d()) {
            return false;
        }
        return true;
    }

    public final BottomSheetBehavior c3() {
        View findViewById;
        Dialog dialog = getDialog();
        if (dialog != null && (findViewById = dialog.findViewById(R.id.design_bottom_sheet)) != null) {
            return BottomSheetBehavior.c0(findViewById);
        }
        return null;
    }

    public final void d3(Card card) {
        boolean z;
        int i;
        boolean z2;
        int i2;
        Boolean toggled;
        String h = ri0.h(card, 20023);
        int i3 = 0;
        if (h != null && h.length() != 0) {
            FrameLayout frameLayout = V2().c;
            cr3.e(frameLayout, "binding.flLoading");
            frameLayout.setVisibility(8);
            ((hi6) ((hi6) com.bumptech.glide.a.v(requireContext()).y(h).e0(R.drawable.svg_icon_default_avatar)).f()).H0(V2().e.b);
            String h2 = ri0.h(card, 20037);
            if (h2 != null) {
                q3(h2);
            }
            String h3 = ri0.h(card, Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE);
            if (h3 != null) {
                V2().m.setText(h3);
            }
            String h4 = ri0.h(card, 11);
            String h5 = ri0.h(card, 20036);
            TextView textView = V2().i;
            StringBuilder sb = new StringBuilder();
            if (h5 != null && h5.length() != 0) {
                sb.append(h5);
                sb.append("  ");
            }
            if (h4 != null && h4.length() != 0) {
                sb.append(h4);
            }
            String sb2 = sb.toString();
            cr3.e(sb2, "toString(...)");
            textView.setText(sb2);
            Button button = (Button) ri0.t(card, 20053, Button.class);
            DrawableResizeTextView drawableResizeTextView = V2().k;
            cr3.e(drawableResizeTextView, "binding.tvLike");
            if (button != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            drawableResizeTextView.setVisibility(i);
            DrawableResizeTextView drawableResizeTextView2 = V2().k;
            cr3.e(drawableResizeTextView2, "binding.tvLike");
            if (button == null || (toggled = button.getToggled()) == null || !toggled.booleanValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            e3(drawableResizeTextView2, z2);
            String h6 = ri0.h(card, 20024);
            String h7 = ri0.h(card, 20041);
            String h8 = ri0.h(card, 20042);
            V2().n.setText(h7);
            V2().e.d.setText(h8);
            V2().e.c.setText(h6);
            s3((SubscribeButton) ri0.t(card, 20055, SubscribeButton.class), h8, h6);
            DrawableResizeTextView drawableResizeTextView3 = V2().l;
            cr3.e(drawableResizeTextView3, "binding.tvShare");
            if (!TextUtils.isEmpty(h6)) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            drawableResizeTextView3.setVisibility(i2);
            DrawableResizeTextView drawableResizeTextView4 = V2().h;
            cr3.e(drawableResizeTextView4, "binding.tvAddWatchLater");
            if (!(!TextUtils.isEmpty(h6))) {
                i3 = 8;
            }
            drawableResizeTextView4.setVisibility(i3);
            o3(a3());
            this.f485o = true;
            return;
        }
        FrameLayout frameLayout2 = V2().c;
        cr3.e(frameLayout2, "binding.flLoading");
        frameLayout2.setVisibility(0);
    }

    public final void e3(TextView textView, boolean z) {
        textView.setEnabled(z);
        if (z) {
            Context requireContext = requireContext();
            cr3.e(requireContext, "requireContext()");
            textView.setTextColor(y41.d(requireContext, R.color.text_primary_color));
            textView.setText(R.string.like);
            m08.c(textView, R.color.text_primary_color);
            return;
        }
        Context requireContext2 = requireContext();
        cr3.e(requireContext2, "requireContext()");
        textView.setTextColor(y41.d(requireContext2, R.color.content_weak));
        textView.setText(R.string.liked);
        m08.c(textView, R.color.content_weak);
    }

    public final void f3(vc3 vc3Var) {
        this.j = vc3Var;
    }

    public final void g3(fe3 fe3Var) {
        this.k = fe3Var;
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.BottomSheetDialog;
    }

    public final void h3() {
        V2().e.e.setOnClickListener(new View.OnClickListener() { // from class: o.xc9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YtbVideoAboutFragment.i3(YtbVideoAboutFragment.this, view);
            }
        });
        V2().k.setOnClickListener(new View.OnClickListener() { // from class: o.yc9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YtbVideoAboutFragment.j3(YtbVideoAboutFragment.this, view);
            }
        });
        V2().l.setOnClickListener(new View.OnClickListener() { // from class: o.zc9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YtbVideoAboutFragment.k3(YtbVideoAboutFragment.this, view);
            }
        });
        V2().h.setOnClickListener(new View.OnClickListener() { // from class: o.ad9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YtbVideoAboutFragment.l3(YtbVideoAboutFragment.this, view);
            }
        });
        V2().e.b.setOnClickListener(new View.OnClickListener() { // from class: o.bd9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YtbVideoAboutFragment.m3(YtbVideoAboutFragment.this, view);
            }
        });
    }

    public final void o3(boolean z) {
        if (!FragmentKt.d(this)) {
            return;
        }
        DrawableResizeTextView drawableResizeTextView = V2().h;
        drawableResizeTextView.setEnabled(!z);
        if (z) {
            Context requireContext = requireContext();
            cr3.e(requireContext, "requireContext()");
            drawableResizeTextView.setTextColor(y41.d(requireContext, R.color.content_weak));
            drawableResizeTextView.setText(R.string.added_to_watch_later);
            cr3.e(drawableResizeTextView, "updateAddWatchLaterState$lambda$14");
            m08.c(drawableResizeTextView, R.color.content_weak);
            return;
        }
        Context requireContext2 = requireContext();
        cr3.e(requireContext2, "requireContext()");
        drawableResizeTextView.setTextColor(y41.d(requireContext2, R.color.text_primary_color));
        drawableResizeTextView.setText(R.string.add_to_watch_later);
        cr3.e(drawableResizeTextView, "updateAddWatchLaterState$lambda$14");
        m08.c(drawableResizeTextView, R.color.text_primary_color);
    }

    @Override // com.snaptube.mixed_list.dialog.BaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout;
        cr3.f(layoutInflater, "inflater");
        if (this.d == null) {
            this.d = it2.c(layoutInflater, viewGroup, false);
        }
        it2 it2Var = this.d;
        if (it2Var != null) {
            frameLayout = it2Var.b();
        } else {
            frameLayout = null;
        }
        cr3.c(frameLayout);
        return frameLayout;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        qr7 qr7Var = this.h;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
        this.d = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Dialog dialog;
        Window window;
        if (this.l && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(R.style.dialog_custom_style);
        }
        super.onStart();
        BottomSheetBehavior c3 = c3();
        if (c3 != null) {
            c3.w0(W2());
            int i = 3;
            if (this.m != 3) {
                i = 4;
            }
            c3.A0(i);
        }
        this.l = true;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        int i;
        BottomSheetBehavior c3 = c3();
        if (c3 != null) {
            i = c3.g0();
        } else {
            i = -1;
        }
        this.m = i;
        super.onStop();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        r3(W2());
        n3();
        Card card = this.i;
        if (card != null) {
            d3(card);
        }
        h3();
        BottomSheetBehavior c3 = c3();
        if (c3 != null) {
            c3.S(new b(c3));
        }
    }

    public final void p3(Card card) {
        cr3.f(card, "card");
        Z2().y(l0(), card);
    }

    public final void q3(String str) {
        TextView textView = V2().j;
        cr3.e(textView, "binding.tvDesc");
        m08.b(textView, str, new vu2() { // from class: com.snaptube.premium.youtube.YtbVideoAboutFragment$updateDescription$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull String str2) {
                cr3.f(str2, "it");
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(str2));
                vc3 X2 = YtbVideoAboutFragment.this.X2();
                if (X2 != null) {
                    X2.g0(YtbVideoAboutFragment.this.requireContext(), null, intent);
                }
                VideoTracker.o("click_youtube_video_info_url");
                YtbVideoAboutFragment.this.dismiss();
            }
        });
    }

    public final void r3(int i) {
        View findViewById;
        Dialog dialog = getDialog();
        if (dialog != null && (findViewById = dialog.findViewById(R.id.design_bottom_sheet)) != null) {
            ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
            if (layoutParams != null) {
                CoordinatorLayout.e eVar = (CoordinatorLayout.e) layoutParams;
                ((ViewGroup.MarginLayoutParams) eVar).height = i;
                findViewById.setLayoutParams(eVar);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        }
    }

    public final void s3(SubscribeButton subscribeButton, String str, String str2) {
        boolean z;
        int i;
        boolean z2;
        SubscribeView subscribeView = V2().e.e;
        cr3.e(subscribeView, "binding.sectionCreator.subscribeLayout");
        TextView textView = V2().e.d;
        cr3.e(textView, "binding.sectionCreator.subscribeCount");
        int i2 = 8;
        if (subscribeButton != null) {
            if (str == null || str.length() == 0) {
                if (subscribeButton.isSubscribed()) {
                    str = subscribeButton.getSubscriberCountWithSubscribeText();
                } else {
                    str = subscribeButton.getSubscriberCountText();
                }
            }
        } else if (b3()) {
            ConstraintLayout b2 = V2().e.b();
            cr3.e(b2, "binding.sectionCreator.root");
            b2.setVisibility(8);
            return;
        }
        boolean z3 = true;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        textView.setText(str);
        if (str2 != null && str2.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            i2 = 0;
        }
        subscribeView.setVisibility(i2);
        subscribeView.e((subscribeButton == null || !subscribeButton.isSubscribed()) ? false : false);
    }
}
