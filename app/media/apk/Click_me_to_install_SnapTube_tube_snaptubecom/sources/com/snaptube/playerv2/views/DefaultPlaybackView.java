package com.snaptube.playerv2.views;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.ui.AspectRatioFrameLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.player_guide.f;
import com.snaptube.playerv2.player.WebViewPlayerImpl;
import com.snaptube.playerv2.views.DefaultPlaybackView;
import com.snaptube.playerv2.views.PlaybackControlView;
import com.snaptube.playerv2.views.PlaybackView;
import com.snaptube.premium.R;
import com.snaptube.premium.R$styleable;
import com.snaptube.premium.playback.window.WindowPlaybackService;
import com.snaptube.premium.utils.ImmersiveUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.ev8;
import o.ie3;
import o.nf1;
import o.q18;
import o.qh3;
import o.vv7;
import o.yw1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 U2\u00020\u0001:\u0003I4NB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u0017J\u000f\u0010\u001b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u0017J\u000f\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u0017J\u000f\u0010\u001d\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u0017J\u000f\u0010\u001e\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u0017J\u0015\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u0013¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\"\u0010\u0017J\u000f\u0010#\u001a\u00020\tH\u0014¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0011\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u001f\u00102\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u00132\u0006\u00101\u001a\u00020\u0013H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u000eH\u0016¢\u0006\u0004\b4\u0010\u0017J\u000f\u00105\u001a\u00020\u000eH\u0016¢\u0006\u0004\b5\u0010\u0017J\u000f\u00107\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u000eH\u0016¢\u0006\u0004\b9\u0010\u0017J\u0017\u0010<\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u000eH\u0016¢\u0006\u0004\b>\u0010\u0017J\u001f\u0010A\u001a\u00020\u000e2\u0006\u0010?\u001a\u00020\u00132\u0006\u0010@\u001a\u00020\tH\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020\u000e2\u0006\u0010C\u001a\u00020\u0013H\u0016¢\u0006\u0004\bD\u0010!J\u0017\u0010F\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020\u0013H\u0014¢\u0006\u0004\bF\u0010!J\u001f\u0010I\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020\t2\u0006\u0010H\u001a\u00020\tH\u0016¢\u0006\u0004\bI\u0010JJ\u001b\u0010N\u001a\u00020\u000e2\n\u0010M\u001a\u00060Kj\u0002`LH\u0016¢\u0006\u0004\bN\u0010OJ\u001f\u0010S\u001a\u00020\u000e2\u0006\u0010Q\u001a\u00020P2\u0006\u0010R\u001a\u00020PH\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u000e2\u0006\u0010C\u001a\u00020\u0013H\u0016¢\u0006\u0004\bU\u0010!J'\u0010W\u001a\u00020\u000e2\u0006\u0010Q\u001a\u00020P2\u0006\u0010R\u001a\u00020P2\u0006\u0010V\u001a\u00020\u0013H\u0016¢\u0006\u0004\bW\u0010XJ!\u0010\\\u001a\u00020\u000e2\b\u0010Z\u001a\u0004\u0018\u00010Y2\u0006\u0010[\u001a\u00020YH\u0016¢\u0006\u0004\b\\\u0010]R\u0018\u0010`\u001a\u0004\u0018\u00010^8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\bI\u0010_R\u0018\u0010c\u001a\u0004\u0018\u00010a8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b4\u0010bR\u0018\u0010f\u001a\u0004\u0018\u00010d8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\bN\u0010eR\u0018\u0010j\u001a\u0004\u0018\u00010g8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\"\u0010q\u001a\u00020k8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b5\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\"\u0010x\u001a\u00020r8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\\\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\"\u0010\u007f\u001a\u00020y8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\bA\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R)\u0010\u0086\u0001\u001a\u00030\u0080\u00018\u0000@\u0000X\u0080.¢\u0006\u0017\n\u0005\bS\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R+\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0005\b.\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R*\u0010\u0093\u0001\u001a\u0004\u0018\u00010:8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0005\b\u0092\u0001\u0010=R\u0019\u0010\u0096\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0019\u0010\u0098\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0095\u0001R\u0019\u0010\u009a\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u0095\u0001R\u0019\u0010\u009c\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0095\u0001R&\u0010\u009d\u0001\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b>\u0010\u0095\u0001\u001a\u0005\b\u009d\u0001\u0010\u0015\"\u0005\b\u009e\u0001\u0010!R\u0018\u0010 \u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009f\u0001\u0010\u001cR\u0019\u0010¢\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010\u0095\u0001R\u0018\u0010¤\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b£\u0001\u0010\u001cR\u0018\u0010¨\u0001\u001a\u00030¥\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u0017\u0010©\u0001\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010\u001bR\u0018\u0010«\u0001\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bª\u0001\u0010\u001b¨\u0006¬\u0001"}, d2 = {"Lcom/snaptube/playerv2/views/DefaultPlaybackView;", "Lcom/snaptube/playerv2/views/PlaybackView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lo/dd8;", "z", "(Landroid/view/View;)V", "set", "A", "", "B", "()Z", "H", "()V", "G", "w", SnapAdConstants.KEY_X, "J", "I", SnapAdConstants.KEY_Y, "K", "enable", "setPlayControlEnable", "(Z)V", "E", "getComponentViewRes", "()I", "Lcom/snaptube/playerv2/views/PlaybackView$a;", "callback", "setCallback", "(Lcom/snaptube/playerv2/views/PlaybackView$a;)V", "Lcom/snaptube/playerv2/views/c;", "getControlView", "()Lcom/snaptube/playerv2/views/c;", "Lcom/snaptube/exoplayer/impl/VideoDetailInfo;", "video", "i", "(Lcom/snaptube/exoplayer/impl/VideoDetailInfo;)V", "verticalEnabled", "horizontalEnabled", "setGestureDetectorEnabled", "(ZZ)V", "b", "e", "Landroid/view/ViewGroup;", "getContainerView", "()Landroid/view/ViewGroup;", "C", "Lo/qh3;", "presenter", "t", "(Lo/qh3;)V", o.a, "playWhenReady", RemoteConfigConstants$ResponseFieldKey.STATE, "g", "(ZI)V", "visible", "W", "isVisible", "F", "width", "height", "a", "(II)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "error", com.snaptube.player_guide.c.a, "(Ljava/lang/Exception;)V", "", "position", IntentUtil.DURATION, h.a, "(JJ)V", "v", "animate", "b0", "(JJZ)V", "Lo/ie3;", "oldQuality", "newQuality", f.c, "(Lo/ie3;Lo/ie3;)V", "Lcom/snaptube/playerv2/views/PlaybackControlView;", "Lcom/snaptube/playerv2/views/PlaybackControlView;", "mPlaybackControlView", "Lcom/snaptube/playerv2/views/PlaybackGestureDetectorView;", "Lcom/snaptube/playerv2/views/PlaybackGestureDetectorView;", "mGestureDetectorView", "Lcom/snaptube/playerv2/views/PlaybackTinyControlView;", "Lcom/snaptube/playerv2/views/PlaybackTinyControlView;", "mTinyControlView", "Landroid/widget/TextView;", "d", "Landroid/widget/TextView;", "mViewExtractFrom", "Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;", "Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;", "getMPlaybackContainer$snaptube_classicNormalRelease", "()Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;", "setMPlaybackContainer$snaptube_classicNormalRelease", "(Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;)V", "mPlaybackContainer", "Lcom/snaptube/playerv2/views/PlaybackErrorOverlayView;", "Lcom/snaptube/playerv2/views/PlaybackErrorOverlayView;", "getMPlaybackErrorOverlay$snaptube_classicNormalRelease", "()Lcom/snaptube/playerv2/views/PlaybackErrorOverlayView;", "setMPlaybackErrorOverlay$snaptube_classicNormalRelease", "(Lcom/snaptube/playerv2/views/PlaybackErrorOverlayView;)V", "mPlaybackErrorOverlay", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "getMViewCover$snaptube_classicNormalRelease", "()Landroid/widget/ImageView;", "setMViewCover$snaptube_classicNormalRelease", "(Landroid/widget/ImageView;)V", "mViewCover", "Landroid/widget/FrameLayout;", "Landroid/widget/FrameLayout;", "getMLoadingWrapper$snaptube_classicNormalRelease", "()Landroid/widget/FrameLayout;", "setMLoadingWrapper$snaptube_classicNormalRelease", "(Landroid/widget/FrameLayout;)V", "mLoadingWrapper", "Landroid/widget/ProgressBar;", "Landroid/widget/ProgressBar;", "getMLoadingProgressBar", "()Landroid/widget/ProgressBar;", "setMLoadingProgressBar", "(Landroid/widget/ProgressBar;)V", "mLoadingProgressBar", "j", "Lo/qh3;", "getMVideoPresenter", "()Lo/qh3;", "setMVideoPresenter", "mVideoPresenter", CampaignEx.JSON_KEY_AD_K, "Z", "playControlEnable", "l", "isGestureTracking", "m", "isAdjustedViewVisible", "n", "isWaitingCoverEnabled", "isHolderAttachedToWindow", "setHolderAttachedToWindow", TtmlNode.TAG_P, "currentControlViewVisibility", "q", "mPlayWhenReady", CampaignEx.JSON_KEY_AD_R, "mState", "Ljava/lang/Runnable;", "s", "Ljava/lang/Runnable;", "mShowLoadingRunnable", "mCurrentPosition", "u", "mDuration", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SuppressLint({"SetTextI18n"})
@SourceDebugExtension({"SMAP\nDefaultPlaybackView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultPlaybackView.kt\ncom/snaptube/playerv2/views/DefaultPlaybackView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,462:1\n262#2,2:463\n262#2,2:465\n262#2,2:467\n260#2:469\n262#2,2:470\n262#2,2:472\n260#2:474\n262#2,2:475\n*S KotlinDebug\n*F\n+ 1 DefaultPlaybackView.kt\ncom/snaptube/playerv2/views/DefaultPlaybackView\n*L\n132#1:463,2\n214#1:465,2\n262#1:467,2\n285#1:469\n292#1:470,2\n299#1:472,2\n312#1:474\n346#1:475,2\n*E\n"})
/* loaded from: classes3.dex */
public class DefaultPlaybackView extends PlaybackView {
    public static final b v = new b(null);
    public static boolean w;
    public PlaybackControlView a;
    public PlaybackGestureDetectorView b;
    public PlaybackTinyControlView c;
    public TextView d;
    public AspectRatioFrameLayout e;
    public PlaybackErrorOverlayView f;
    public ImageView g;
    public FrameLayout h;
    public ProgressBar i;
    public qh3 j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f393o;
    public int p;
    public boolean q;
    public int r;
    public final Runnable s;
    public long t;
    public long u;

    /* loaded from: classes3.dex */
    public final class a implements PlaybackView.a {
        public final PlaybackView.a a;
        public final /* synthetic */ DefaultPlaybackView b;

        public a(DefaultPlaybackView defaultPlaybackView, PlaybackView.a aVar) {
            cr3.f(aVar, "callback");
            this.b = defaultPlaybackView;
            this.a = aVar;
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void a() {
            this.a.a();
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public boolean b() {
            if (this.a.b()) {
                return true;
            }
            PlaybackControlView playbackControlView = this.b.a;
            if (playbackControlView != null && playbackControlView.c()) {
                PlaybackControlView playbackControlView2 = this.b.a;
                if (playbackControlView2 != null) {
                    playbackControlView2.a();
                }
            } else {
                PlaybackControlView playbackControlView3 = this.b.a;
                if (playbackControlView3 != null) {
                    playbackControlView3.h();
                }
            }
            return true;
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public void c(int i) {
            this.a.c(i);
            if (i == 0) {
                this.b.m = true;
                this.b.getMLoadingWrapper$snaptube_classicNormalRelease().setVisibility(8);
                PlaybackControlView playbackControlView = this.b.a;
                if (playbackControlView != null) {
                    playbackControlView.b();
                }
            } else if (i == 8) {
                this.b.m = false;
                this.b.getMLoadingWrapper$snaptube_classicNormalRelease().setVisibility(0);
                this.b.K();
            }
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void d(long j) {
            this.a.d(j);
            PlaybackGestureDetectorView playbackGestureDetectorView = this.b.b;
            if (playbackGestureDetectorView != null) {
                playbackGestureDetectorView.setProgress(j);
            }
        }

        @Override // com.snaptube.playerv2.views.PlaybackErrorOverlayView.a
        public boolean e() {
            return this.a.e();
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public void f(long j) {
            this.a.f(j);
            this.b.l = true;
            DefaultPlaybackView defaultPlaybackView = this.b;
            PlaybackControlView playbackControlView = defaultPlaybackView.a;
            if (playbackControlView != null) {
                playbackControlView.d(j, defaultPlaybackView.u);
            }
            PlaybackControlView playbackControlView2 = this.b.a;
            if (playbackControlView2 != null) {
                playbackControlView2.h();
            }
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void g() {
            this.a.g();
        }

        @Override // com.snaptube.playerv2.views.PlaybackErrorOverlayView.a
        public boolean h() {
            return this.a.h();
        }

        @Override // com.snaptube.playerv2.views.PlaybackTinyControlView.a
        public void i() {
            this.a.i();
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void j() {
            this.a.j();
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void k() {
            this.a.k();
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void l(long j) {
            this.a.l(j);
            qh3 mVideoPresenter = this.b.getMVideoPresenter();
            if (mVideoPresenter != null) {
                mVideoPresenter.c(j, true);
            }
            PlaybackGestureDetectorView playbackGestureDetectorView = this.b.b;
            if (playbackGestureDetectorView != null) {
                playbackGestureDetectorView.v();
            }
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void m(PlaybackControlView.ComponentType componentType) {
            cr3.f(componentType, "type");
            this.a.m(componentType);
            this.b.H();
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public void n(long j) {
            this.a.n(j);
            this.b.l = false;
            qh3 mVideoPresenter = this.b.getMVideoPresenter();
            if (mVideoPresenter != null) {
                mVideoPresenter.c(j, true);
            }
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public void o() {
            this.a.o();
            if (this.b.q) {
                this.a.a();
            } else {
                this.a.j();
            }
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void p() {
            this.a.p();
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void q() {
            this.a.q();
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void r() {
            this.a.r();
            PlaybackGestureDetectorView playbackGestureDetectorView = this.b.b;
            if (playbackGestureDetectorView != null) {
                playbackGestureDetectorView.u();
            }
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void s() {
            this.a.s();
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void t(int i) {
            this.b.p = i;
            this.a.t(i);
            if (i != 0) {
                if ((i == 4 || i == 8) && this.b.u > ImmersiveUtils.a.c()) {
                    this.b.v(true);
                    return;
                }
                return;
            }
            if (!DefaultPlaybackView.w) {
                WindowPlaybackService.a aVar = WindowPlaybackService.e;
                Context context = this.b.getContext();
                cr3.e(context, "context");
                aVar.b(context);
            }
            DefaultPlaybackView.w = true;
            this.b.v(false);
        }
    }

    /* loaded from: classes3.dex */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public static final class c implements PlaybackView.a {
        public static final c a = new c();

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void a() {
            PlaybackView.a.C0387a.g(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public boolean b() {
            return PlaybackView.a.C0387a.d(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public void c(int i) {
            PlaybackView.a.C0387a.c(this, i);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void d(long j) {
            PlaybackView.a.C0387a.q(this, j);
        }

        @Override // com.snaptube.playerv2.views.PlaybackErrorOverlayView.a
        public boolean e() {
            return PlaybackView.a.C0387a.a(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public void f(long j) {
            PlaybackView.a.C0387a.p(this, j);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void g() {
            PlaybackView.a.C0387a.l(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackErrorOverlayView.a
        public boolean h() {
            return PlaybackView.a.C0387a.b(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackTinyControlView.a
        public void i() {
            PlaybackView.a.C0387a.k(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void j() {
            PlaybackView.a.C0387a.h(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void k() {
            PlaybackView.a.C0387a.e(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void l(long j) {
            PlaybackView.a.C0387a.t(this, j);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void m(PlaybackControlView.ComponentType componentType) {
            PlaybackView.a.C0387a.m(this, componentType);
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public void n(long j) {
            PlaybackView.a.C0387a.s(this, j);
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public void o() {
            PlaybackView.a.C0387a.o(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void p() {
            PlaybackView.a.C0387a.j(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void q() {
            PlaybackView.a.C0387a.f(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void r() {
            PlaybackView.a.C0387a.r(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void s() {
            PlaybackView.a.C0387a.i(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void t(int i) {
            PlaybackView.a.C0387a.n(this, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultPlaybackView(@NotNull Context context) {
        super(context, null);
        cr3.f(context, "context");
        this.k = true;
        this.n = true;
        this.p = -1;
        this.r = 1;
        this.s = new Runnable() { // from class: o.nh1
            @Override // java.lang.Runnable
            public final void run() {
                DefaultPlaybackView.D(DefaultPlaybackView.this);
            }
        };
        A(context, null);
    }

    private final void A(Context context, AttributeSet attributeSet) {
        int i;
        LayoutInflater.from(context).inflate(getComponentViewRes(), this);
        z(this);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.DefaultPlaybackView);
        cr3.e(obtainStyledAttributes, "context.obtainStyledAttr…able.DefaultPlaybackView)");
        try {
            this.n = obtainStyledAttributes.getBoolean(1, true);
            ImageView mViewCover$snaptube_classicNormalRelease = getMViewCover$snaptube_classicNormalRelease();
            if (this.n) {
                i = 0;
            } else {
                i = 8;
            }
            mViewCover$snaptube_classicNormalRelease.setVisibility(i);
            LayoutInflater.from(context).inflate(obtainStyledAttributes.getResourceId(0, R.layout.view_playback_loading), getMLoadingWrapper$snaptube_classicNormalRelease());
            this.i = (ProgressBar) getMLoadingWrapper$snaptube_classicNormalRelease().findViewById(R.id.loading_progress_bar);
            obtainStyledAttributes.recycle();
            setCallback(new a(this, c.a));
            E();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    private final boolean B() {
        PlaybackControlView.ComponentType componentType;
        com.snaptube.playerv2.views.c controlView = getControlView();
        if (controlView != null) {
            componentType = controlView.a();
        } else {
            componentType = null;
        }
        if (componentType == PlaybackControlView.ComponentType.LANDSCAPE) {
            return true;
        }
        return false;
    }

    public static final void D(DefaultPlaybackView defaultPlaybackView) {
        cr3.f(defaultPlaybackView, "this$0");
        defaultPlaybackView.J();
    }

    private final void G() {
        Activity i = vv7.i(getContext());
        if (i == null) {
            return;
        }
        ev8.d(i.getWindow().getDecorView());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H() {
        if (B()) {
            G();
        } else {
            w();
        }
    }

    private final void I() {
        ProgressBar progressBar = this.i;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        F(true);
        PlaybackControlView playbackControlView = this.a;
        if (playbackControlView != null) {
            playbackControlView.b();
        }
    }

    private final void J() {
        if ((!(this.j instanceof WebViewPlayerImpl) || getMViewCover$snaptube_classicNormalRelease().getVisibility() == 0) && !getMPlaybackErrorOverlay$snaptube_classicNormalRelease().isShown() && this.f393o) {
            I();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K() {
        PlaybackControlView playbackControlView;
        ProgressBar progressBar;
        if (this.m) {
            return;
        }
        if ((getMLoadingWrapper$snaptube_classicNormalRelease().getVisibility() != 0 || (progressBar = this.i) == null || progressBar.getVisibility() != 0) && (playbackControlView = this.a) != null) {
            playbackControlView.i();
        }
    }

    private final void w() {
        Activity i = vv7.i(getContext());
        if (i == null) {
            return;
        }
        ev8.a(i.getWindow().getDecorView());
    }

    private final void x() {
        Handler handler = q18.a;
        handler.removeCallbacks(this.s);
        handler.postDelayed(this.s, 1000L);
    }

    private final void y() {
        q18.a.removeCallbacks(this.s);
        ProgressBar progressBar = this.i;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        F(false);
        K();
    }

    private final void z(View view) {
        this.a = (PlaybackControlView) view.findViewById(R.id.playback_control);
        this.b = (PlaybackGestureDetectorView) view.findViewById(R.id.playback_gesture_detector);
        this.c = (PlaybackTinyControlView) view.findViewById(R.id.playback_tiny_progress);
        this.d = (TextView) view.findViewById(R.id.tv_extract_from);
        View findViewById = view.findViewById(R.id.player_container);
        cr3.e(findViewById, "view.findViewById(R.id.player_container)");
        setMPlaybackContainer$snaptube_classicNormalRelease((AspectRatioFrameLayout) findViewById);
        View findViewById2 = view.findViewById(R.id.playback_error_overlay);
        cr3.e(findViewById2, "view.findViewById(R.id.playback_error_overlay)");
        setMPlaybackErrorOverlay$snaptube_classicNormalRelease((PlaybackErrorOverlayView) findViewById2);
        View findViewById3 = view.findViewById(R.id.waiting_background);
        cr3.e(findViewById3, "view.findViewById(R.id.waiting_background)");
        setMViewCover$snaptube_classicNormalRelease((ImageView) findViewById3);
        View findViewById4 = view.findViewById(R.id.loading_wrapper);
        cr3.e(findViewById4, "view.findViewById(R.id.loading_wrapper)");
        setMLoadingWrapper$snaptube_classicNormalRelease((FrameLayout) findViewById4);
    }

    @Override // o.me3
    public void C() {
        PlaybackControlView playbackControlView = this.a;
        if (playbackControlView != null) {
            playbackControlView.a();
        }
        H();
    }

    public void E() {
    }

    public void F(boolean z) {
    }

    @Override // com.snaptube.playerv2.views.b
    public void W(boolean z) {
    }

    @Override // o.me3
    public void a(int i, int i2) {
        PlaybackControlView.ComponentType componentType;
        boolean z;
        com.snaptube.playerv2.views.a settings;
        ViewGroup.LayoutParams layoutParams = getMPlaybackContainer$snaptube_classicNormalRelease().getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        getMPlaybackContainer$snaptube_classicNormalRelease().setAspectRatio(i / i2);
        PlaybackControlView playbackControlView = this.a;
        if (playbackControlView != null) {
            playbackControlView.g(i, i2);
        }
        PlaybackControlView playbackControlView2 = this.a;
        if (playbackControlView2 != null && (settings = playbackControlView2.getSettings()) != null) {
            componentType = settings.a();
        } else {
            componentType = null;
        }
        PlaybackTinyControlView playbackTinyControlView = this.c;
        if (playbackTinyControlView != null) {
            if (i <= i2 && (componentType == PlaybackControlView.ComponentType.FEED_V2 || componentType == PlaybackControlView.ComponentType.FEED)) {
                z = true;
            } else {
                z = false;
            }
            playbackTinyControlView.setPortraitZoomEnabled(z);
        }
    }

    @Override // com.snaptube.playerv2.views.PlaybackView
    public void b() {
        PlaybackControlView playbackControlView = this.a;
        if (playbackControlView != null) {
            playbackControlView.a();
        }
    }

    @Override // com.snaptube.playerv2.views.b
    public void b0(long j, long j2, boolean z) {
        this.t = j;
        this.u = j2;
        if (this.p == 0) {
            v(false);
        } else if (j2 > ImmersiveUtils.a.c()) {
            v(true);
        } else {
            v(false);
        }
        if (!this.l) {
            PlaybackControlView playbackControlView = this.a;
            if (playbackControlView != null) {
                playbackControlView.d(j, j2);
            }
            PlaybackTinyControlView playbackTinyControlView = this.c;
            if (playbackTinyControlView != null) {
                playbackTinyControlView.e(j, j2);
            }
        }
    }

    @Override // o.me3
    public void c(Exception exc) {
        cr3.f(exc, "error");
        getMPlaybackErrorOverlay$snaptube_classicNormalRelease().h(exc);
        getMPlaybackErrorOverlay$snaptube_classicNormalRelease().i();
        y();
    }

    @Override // com.snaptube.playerv2.views.PlaybackView
    public void e() {
        PlaybackControlView playbackControlView = this.a;
        if (playbackControlView != null) {
            playbackControlView.h();
        }
    }

    @Override // com.snaptube.playerv2.views.PlaybackView, o.me3
    public void f(ie3 ie3Var, ie3 ie3Var2) {
        cr3.f(ie3Var2, "newQuality");
        PlaybackControlView playbackControlView = this.a;
        if (playbackControlView != null) {
            playbackControlView.e(ie3Var2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    @Override // o.me3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void g(boolean r5, int r6) {
        /*
            r4 = this;
            r4.q = r5
            r4.r = r6
            r0 = 1
            r1 = 0
            if (r6 == r0) goto L2e
            r0 = 2
            if (r6 == r0) goto L2a
            r0 = 3
            if (r6 == r0) goto L1a
            r0 = 10001(0x2711, float:1.4014E-41)
            if (r6 == r0) goto L2e
            r0 = 10003(0x2713, float:1.4017E-41)
            if (r6 == r0) goto L2e
            r4.y()
            goto L58
        L1a:
            android.widget.ImageView r0 = r4.getMViewCover$snaptube_classicNormalRelease()
            r2 = 8
            r0.setVisibility(r2)
            r4.setBackground(r1)
            r4.y()
            goto L58
        L2a:
            r4.x()
            goto L58
        L2e:
            r4.x()
            android.widget.TextView r0 = r4.d
            if (r0 != 0) goto L36
            goto L58
        L36:
            o.qh3 r2 = r4.j
            if (r2 == 0) goto L44
            com.snaptube.extractor.pluginlib.models.VideoInfo$ExtractFrom r2 = r2.d()
            if (r2 == 0) goto L44
            java.lang.String r1 = r2.toString()
        L44:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "from "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.setText(r1)
        L58:
            com.snaptube.playerv2.views.PlaybackControlView r0 = r4.a
            if (r0 == 0) goto L5f
            r0.f(r5, r6)
        L5f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.playerv2.views.DefaultPlaybackView.g(boolean, int):void");
    }

    public int getComponentViewRes() {
        return R.layout.playback_view_components;
    }

    @Override // com.snaptube.playerv2.views.PlaybackView, com.snaptube.playerv2.views.b
    @NotNull
    public ViewGroup getContainerView() {
        return getMPlaybackContainer$snaptube_classicNormalRelease();
    }

    @Override // com.snaptube.playerv2.views.PlaybackView
    @Nullable
    public com.snaptube.playerv2.views.c getControlView() {
        com.snaptube.playerv2.views.a aVar;
        PlaybackControlView playbackControlView = this.a;
        if (playbackControlView != null) {
            aVar = playbackControlView.getSettings();
        } else {
            aVar = null;
        }
        return (com.snaptube.playerv2.views.c) aVar;
    }

    @Nullable
    public final ProgressBar getMLoadingProgressBar() {
        return this.i;
    }

    @NotNull
    public final FrameLayout getMLoadingWrapper$snaptube_classicNormalRelease() {
        FrameLayout frameLayout = this.h;
        if (frameLayout != null) {
            return frameLayout;
        }
        cr3.w("mLoadingWrapper");
        return null;
    }

    @NotNull
    public final AspectRatioFrameLayout getMPlaybackContainer$snaptube_classicNormalRelease() {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.e;
        if (aspectRatioFrameLayout != null) {
            return aspectRatioFrameLayout;
        }
        cr3.w("mPlaybackContainer");
        return null;
    }

    @NotNull
    public final PlaybackErrorOverlayView getMPlaybackErrorOverlay$snaptube_classicNormalRelease() {
        PlaybackErrorOverlayView playbackErrorOverlayView = this.f;
        if (playbackErrorOverlayView != null) {
            return playbackErrorOverlayView;
        }
        cr3.w("mPlaybackErrorOverlay");
        return null;
    }

    @Nullable
    public final qh3 getMVideoPresenter() {
        return this.j;
    }

    @NotNull
    public final ImageView getMViewCover$snaptube_classicNormalRelease() {
        ImageView imageView = this.g;
        if (imageView != null) {
            return imageView;
        }
        cr3.w("mViewCover");
        return null;
    }

    @Override // o.me3
    public void h(long j, long j2) {
        b0(j, j2, true);
    }

    @Override // com.snaptube.playerv2.views.PlaybackView
    public void i(VideoDetailInfo videoDetailInfo) {
        cr3.f(videoDetailInfo, "video");
        if (this.n) {
            com.bumptech.glide.a.w(this).y(videoDetailInfo.q).Y0(yw1.j()).H0(getMViewCover$snaptube_classicNormalRelease());
        }
        PlaybackControlView playbackControlView = this.a;
        if (playbackControlView != null) {
            playbackControlView.j(videoDetailInfo);
        }
    }

    @Override // o.me3
    public void o() {
        this.j = null;
        PlaybackControlView playbackControlView = this.a;
        if (playbackControlView != null) {
            playbackControlView.setVideoPresenter(null);
        }
        int i = 0;
        this.l = false;
        this.m = false;
        getMPlaybackErrorOverlay$snaptube_classicNormalRelease().d();
        PlaybackControlView playbackControlView2 = this.a;
        if (playbackControlView2 != null) {
            playbackControlView2.a();
        }
        ImageView mViewCover$snaptube_classicNormalRelease = getMViewCover$snaptube_classicNormalRelease();
        if (!this.n) {
            i = 8;
        }
        mViewCover$snaptube_classicNormalRelease.setVisibility(i);
        y();
        q18.a.removeCallbacks(this.s);
    }

    @Override // com.snaptube.playerv2.views.PlaybackView
    public void setCallback(@NotNull PlaybackView.a aVar) {
        cr3.f(aVar, "callback");
        a aVar2 = new a(this, aVar);
        PlaybackControlView playbackControlView = this.a;
        if (playbackControlView != null) {
            playbackControlView.setControlViewListener(aVar2);
        }
        PlaybackGestureDetectorView playbackGestureDetectorView = this.b;
        if (playbackGestureDetectorView != null) {
            playbackGestureDetectorView.setDetectorViewListener(aVar2);
        }
        getMPlaybackErrorOverlay$snaptube_classicNormalRelease().setErrorOverlayListener(aVar2);
        PlaybackTinyControlView playbackTinyControlView = this.c;
        if (playbackTinyControlView != null) {
            playbackTinyControlView.setListener(aVar2);
        }
    }

    @Override // com.snaptube.playerv2.views.PlaybackView
    public void setGestureDetectorEnabled(boolean z, boolean z2) {
        PlaybackGestureDetectorView playbackGestureDetectorView = this.b;
        if (playbackGestureDetectorView != null) {
            playbackGestureDetectorView.setVerticalGestureEnabled(z);
        }
        PlaybackGestureDetectorView playbackGestureDetectorView2 = this.b;
        if (playbackGestureDetectorView2 != null) {
            playbackGestureDetectorView2.setHorizontalGestureEnabled(z2);
        }
    }

    public final void setHolderAttachedToWindow(boolean z) {
        this.f393o = z;
    }

    public final void setMLoadingProgressBar(@Nullable ProgressBar progressBar) {
        this.i = progressBar;
    }

    public final void setMLoadingWrapper$snaptube_classicNormalRelease(@NotNull FrameLayout frameLayout) {
        cr3.f(frameLayout, "<set-?>");
        this.h = frameLayout;
    }

    public final void setMPlaybackContainer$snaptube_classicNormalRelease(@NotNull AspectRatioFrameLayout aspectRatioFrameLayout) {
        cr3.f(aspectRatioFrameLayout, "<set-?>");
        this.e = aspectRatioFrameLayout;
    }

    public final void setMPlaybackErrorOverlay$snaptube_classicNormalRelease(@NotNull PlaybackErrorOverlayView playbackErrorOverlayView) {
        cr3.f(playbackErrorOverlayView, "<set-?>");
        this.f = playbackErrorOverlayView;
    }

    public final void setMVideoPresenter(@Nullable qh3 qh3Var) {
        this.j = qh3Var;
    }

    public final void setMViewCover$snaptube_classicNormalRelease(@NotNull ImageView imageView) {
        cr3.f(imageView, "<set-?>");
        this.g = imageView;
    }

    public final void setPlayControlEnable(boolean z) {
        PlaybackControlView playbackControlView;
        this.k = z;
        PlaybackGestureDetectorView playbackGestureDetectorView = this.b;
        if (playbackGestureDetectorView != null) {
            playbackGestureDetectorView.setGestureEnable(z);
        }
        if (z) {
            playbackControlView = (PlaybackControlView) findViewById(R.id.playback_control);
        } else {
            playbackControlView = null;
        }
        this.a = playbackControlView;
    }

    @Override // com.snaptube.playerv2.views.b
    public void t(qh3 qh3Var) {
        String str;
        VideoInfo.ExtractFrom d;
        cr3.f(qh3Var, "presenter");
        this.j = qh3Var;
        PlaybackControlView playbackControlView = this.a;
        if (playbackControlView != null) {
            playbackControlView.setVideoPresenter(qh3Var);
        }
        PlaybackGestureDetectorView playbackGestureDetectorView = this.b;
        if (playbackGestureDetectorView != null) {
            playbackGestureDetectorView.setVideoPresenter(qh3Var);
        }
        TextView textView = this.d;
        if (textView != null) {
            qh3 qh3Var2 = this.j;
            if (qh3Var2 != null && (d = qh3Var2.d()) != null) {
                str = d.toString();
            } else {
                str = null;
            }
            textView.setText("from " + str);
        }
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
    }

    public void v(boolean z) {
        int i;
        PlaybackTinyControlView playbackTinyControlView = this.c;
        if (playbackTinyControlView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            playbackTinyControlView.setVisibility(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultPlaybackView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        this.k = true;
        this.n = true;
        this.p = -1;
        this.r = 1;
        this.s = new Runnable() { // from class: o.nh1
            @Override // java.lang.Runnable
            public final void run() {
                DefaultPlaybackView.D(DefaultPlaybackView.this);
            }
        };
        A(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultPlaybackView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
        this.k = true;
        this.n = true;
        this.p = -1;
        this.r = 1;
        this.s = new Runnable() { // from class: o.nh1
            @Override // java.lang.Runnable
            public final void run() {
                DefaultPlaybackView.D(DefaultPlaybackView.this);
            }
        };
        A(context, attributeSet);
    }
}
