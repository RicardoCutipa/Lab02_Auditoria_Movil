package com.snaptube.playerv2.views;

import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.player_guide.f;
import com.snaptube.playerv2.views.AdFeedPlaybackControlView;
import com.snaptube.playerv2.views.PlaybackControlView;
import com.snaptube.premium.R;
import kotlin.Metadata;
import o.cr3;
import o.e08;
import o.ie3;
import o.qh3;
import o.rc3;
import o.v56;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000¥\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001y\u0018\u00002\u00020\u0001:\u0001\u0017B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u0016J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010'\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u001aH\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\tH\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u001f\u00103\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\t2\u0006\u00102\u001a\u00020\tH\u0016¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\u000e2\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u000f\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b<\u0010\u0010J!\u0010=\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b=\u0010\bJ\u000f\u0010>\u001a\u00020\u000eH\u0002¢\u0006\u0004\b>\u0010\u0016J\u000f\u0010?\u001a\u00020\u000eH\u0002¢\u0006\u0004\b?\u0010\u0016J\u000f\u0010@\u001a\u00020\u000eH\u0002¢\u0006\u0004\b@\u0010\u0016R\"\u0010G\u001a\u00020A8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\u0018\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010J\u001a\u00020A8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\u0013\u0010B\u001a\u0004\bH\u0010D\"\u0004\bI\u0010FR\"\u0010Q\u001a\u00020K8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b'\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010X\u001a\u00020R8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b/\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010[\u001a\u00020R8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b+\u0010S\u001a\u0004\bY\u0010U\"\u0004\bZ\u0010WR\"\u0010b\u001a\u00020\\8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b3\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u0017\u0010g\u001a\u00020c8\u0006¢\u0006\f\n\u0004\b\u0015\u0010d\u001a\u0004\be\u0010fR\u0016\u0010i\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010hR\u0016\u0010j\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010hR\u0016\u0010m\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u001a\u0010q\u001a\u00060nR\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010t\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010v\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010hR\u0016\u0010x\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010hR\u0014\u0010{\u001a\u00020y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010zR\u0018\u0010}\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010|R\u0015\u0010\u0080\u0001\u001a\u00020~8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010\u007f¨\u0006\u0081\u0001"}, d2 = {"Lcom/snaptube/playerv2/views/AdFeedPlaybackControlView;", "Lcom/snaptube/playerv2/views/PlaybackControlView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "set", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lo/dd8;", SnapAdConstants.KEY_X, "(Landroid/view/View;)V", "w", "", com.snaptube.player_guide.c.a, "()Z", h.a, "()V", "a", "b", "i", "", "getTimeoutMills", "()J", "Lo/qh3;", "presenter", "setVideoPresenter", "(Lo/qh3;)V", "Lcom/snaptube/playerv2/views/PlaybackControlView$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setControlViewListener", "(Lcom/snaptube/playerv2/views/PlaybackControlView$b;)V", "position", IntentUtil.DURATION, "d", "(JJ)V", "playWhenReady", RemoteConfigConstants$ResponseFieldKey.STATE, f.c, "(ZI)V", "Lo/ie3;", Format.Fields.QUALITY, "e", "(Lo/ie3;)V", "width", "height", "g", "(II)V", "Lcom/snaptube/exoplayer/impl/VideoDetailInfo;", "video", "j", "(Lcom/snaptube/exoplayer/impl/VideoDetailInfo;)V", "Lcom/snaptube/playerv2/views/a;", "getSettings", "()Lcom/snaptube/playerv2/views/a;", CampaignEx.JSON_KEY_AD_R, "u", SnapAdConstants.KEY_Y, "q", TtmlNode.TAG_P, "Landroid/widget/TextView;", "Landroid/widget/TextView;", "getMViewTotalTime$snaptube_classicNormalRelease", "()Landroid/widget/TextView;", "setMViewTotalTime$snaptube_classicNormalRelease", "(Landroid/widget/TextView;)V", "mViewTotalTime", "getMViewCurrentTime$snaptube_classicNormalRelease", "setMViewCurrentTime$snaptube_classicNormalRelease", "mViewCurrentTime", "Landroid/widget/SeekBar;", "Landroid/widget/SeekBar;", "getMSeekBar$snaptube_classicNormalRelease", "()Landroid/widget/SeekBar;", "setMSeekBar$snaptube_classicNormalRelease", "(Landroid/widget/SeekBar;)V", "mSeekBar", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "getMBtnPlay$snaptube_classicNormalRelease", "()Landroid/widget/ImageView;", "setMBtnPlay$snaptube_classicNormalRelease", "(Landroid/widget/ImageView;)V", "mBtnPlay", "getMBtnPause$snaptube_classicNormalRelease", "setMBtnPause$snaptube_classicNormalRelease", "mBtnPause", "Landroid/view/ViewGroup;", "Landroid/view/ViewGroup;", "getMPlaybackBtnsContainer$snaptube_classicNormalRelease", "()Landroid/view/ViewGroup;", "setMPlaybackBtnsContainer$snaptube_classicNormalRelease", "(Landroid/view/ViewGroup;)V", "mPlaybackBtnsContainer", "Lcom/snaptube/playerv2/views/PlaybackControlView$ComponentType;", "Lcom/snaptube/playerv2/views/PlaybackControlView$ComponentType;", "getMComponentType", "()Lcom/snaptube/playerv2/views/PlaybackControlView$ComponentType;", "mComponentType", "J", "mDuration", "mCurrentPosition", CampaignEx.JSON_KEY_AD_K, "Z", "isDragging", "Lcom/snaptube/playerv2/views/AdFeedPlaybackControlView$a;", "l", "Lcom/snaptube/playerv2/views/AdFeedPlaybackControlView$a;", "mSettings", "m", "Lo/qh3;", "mVideoPresenter", "n", "showTimeoutMills", o.a, "hideAtMillis", "com/snaptube/playerv2/views/AdFeedPlaybackControlView$b", "Lcom/snaptube/playerv2/views/AdFeedPlaybackControlView$b;", "mOnSeekBarChangedListener", "Lcom/snaptube/playerv2/views/PlaybackControlView$b;", "mListener", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "mHideRunnable", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class AdFeedPlaybackControlView extends PlaybackControlView {
    public TextView b;
    public TextView c;
    public SeekBar d;
    public ImageView e;
    public ImageView f;
    public ViewGroup g;
    public final PlaybackControlView.ComponentType h;
    public long i;
    public long j;
    public boolean k;
    public a l;
    public qh3 m;
    public long n;

    /* renamed from: o  reason: collision with root package name */
    public long f391o;
    public final b p;
    public PlaybackControlView.b q;
    public final Runnable r;

    /* loaded from: classes3.dex */
    public final class a implements c {
        public PlaybackControlView.ComponentType a = PlaybackControlView.ComponentType.FEED;
        public rc3 b;

        public a() {
        }

        @Override // com.snaptube.playerv2.views.a
        public PlaybackControlView.ComponentType a() {
            return this.a;
        }

        @Override // com.snaptube.playerv2.views.a
        public void b(boolean z) {
        }

        @Override // com.snaptube.playerv2.views.a
        public void c(long j) {
            AdFeedPlaybackControlView.this.n = j;
        }

        @Override // com.snaptube.playerv2.views.a
        public void d(boolean z) {
        }

        @Override // com.snaptube.playerv2.views.a
        public void e(PlaybackControlView.ComponentType componentType) {
            cr3.f(componentType, "type");
            if (this.a == componentType) {
                return;
            }
            this.a = componentType;
            AdFeedPlaybackControlView.this.y();
        }

        @Override // com.snaptube.playerv2.views.c
        public void f(rc3 rc3Var) {
            this.b = rc3Var;
        }

        public final rc3 g() {
            return this.b;
        }
    }

    /* loaded from: classes3.dex */
    public static final class b implements SeekBar.OnSeekBarChangeListener {
        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            cr3.f(seekBar, "seekBar");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            cr3.f(seekBar, "seekBar");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdFeedPlaybackControlView(@NotNull Context context) {
        this(context, null);
        cr3.f(context, "context");
    }

    public static final void s(AdFeedPlaybackControlView adFeedPlaybackControlView, View view) {
        cr3.f(adFeedPlaybackControlView, "this$0");
        cr3.e(view, "v");
        adFeedPlaybackControlView.x(view);
    }

    public static final void t(AdFeedPlaybackControlView adFeedPlaybackControlView, View view) {
        cr3.f(adFeedPlaybackControlView, "this$0");
        cr3.e(view, "v");
        adFeedPlaybackControlView.w(view);
    }

    public static final void v(AdFeedPlaybackControlView adFeedPlaybackControlView) {
        cr3.f(adFeedPlaybackControlView, "this$0");
        adFeedPlaybackControlView.a();
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView
    public void a() {
        setVisibility(8);
        PlaybackControlView.b bVar = this.q;
        if (bVar != null) {
            bVar.t(8);
        }
        p();
        removeCallbacks(this.r);
        this.f391o = C.TIME_UNSET;
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView
    public void b() {
        getMPlaybackBtnsContainer$snaptube_classicNormalRelease().setVisibility(8);
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView
    public boolean c() {
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView
    public void d(long j, long j2) {
        long j3;
        this.i = j2;
        this.j = j;
        getMViewTotalTime$snaptube_classicNormalRelease().setText(e08.q(j2));
        if (!this.k) {
            getMViewCurrentTime$snaptube_classicNormalRelease().setText(e08.q(j));
            getMSeekBar$snaptube_classicNormalRelease().setProgress(v56.d(v56.a, j2, j, 0, 4, null));
        }
        SeekBar mSeekBar$snaptube_classicNormalRelease = getMSeekBar$snaptube_classicNormalRelease();
        v56 v56Var = v56.a;
        qh3 qh3Var = this.m;
        if (qh3Var != null) {
            j3 = qh3Var.getBufferedPosition();
        } else {
            j3 = 0;
        }
        mSeekBar$snaptube_classicNormalRelease.setSecondaryProgress(v56.d(v56Var, j2, j3, 0, 4, null));
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView
    public void e(ie3 ie3Var) {
        cr3.f(ie3Var, Format.Fields.QUALITY);
        p();
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView
    public void f(boolean z, int i) {
        if (i == 3) {
            if (z) {
                getMBtnPlay$snaptube_classicNormalRelease().setVisibility(8);
                getMBtnPause$snaptube_classicNormalRelease().setVisibility(0);
                return;
            }
            getMBtnPlay$snaptube_classicNormalRelease().setVisibility(0);
            getMBtnPause$snaptube_classicNormalRelease().setVisibility(8);
        }
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView
    public void g(int i, int i2) {
    }

    @NotNull
    public final ImageView getMBtnPause$snaptube_classicNormalRelease() {
        ImageView imageView = this.f;
        if (imageView != null) {
            return imageView;
        }
        cr3.w("mBtnPause");
        return null;
    }

    @NotNull
    public final ImageView getMBtnPlay$snaptube_classicNormalRelease() {
        ImageView imageView = this.e;
        if (imageView != null) {
            return imageView;
        }
        cr3.w("mBtnPlay");
        return null;
    }

    @NotNull
    public final PlaybackControlView.ComponentType getMComponentType() {
        return this.h;
    }

    @NotNull
    public final ViewGroup getMPlaybackBtnsContainer$snaptube_classicNormalRelease() {
        ViewGroup viewGroup = this.g;
        if (viewGroup != null) {
            return viewGroup;
        }
        cr3.w("mPlaybackBtnsContainer");
        return null;
    }

    @NotNull
    public final SeekBar getMSeekBar$snaptube_classicNormalRelease() {
        SeekBar seekBar = this.d;
        if (seekBar != null) {
            return seekBar;
        }
        cr3.w("mSeekBar");
        return null;
    }

    @NotNull
    public final TextView getMViewCurrentTime$snaptube_classicNormalRelease() {
        TextView textView = this.c;
        if (textView != null) {
            return textView;
        }
        cr3.w("mViewCurrentTime");
        return null;
    }

    @NotNull
    public final TextView getMViewTotalTime$snaptube_classicNormalRelease() {
        TextView textView = this.b;
        if (textView != null) {
            return textView;
        }
        cr3.w("mViewTotalTime");
        return null;
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView
    @NotNull
    public com.snaptube.playerv2.views.a getSettings() {
        return this.l;
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView
    public long getTimeoutMills() {
        return this.n;
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView
    public void h() {
        setVisibility(0);
        PlaybackControlView.b bVar = this.q;
        if (bVar != null) {
            bVar.t(0);
        }
        q();
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView
    public void i() {
        getMPlaybackBtnsContainer$snaptube_classicNormalRelease().setVisibility(0);
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView
    public void j(VideoDetailInfo videoDetailInfo) {
        cr3.f(videoDetailInfo, "video");
    }

    public final void p() {
        rc3 g = this.l.g();
        if (g != null) {
            g.j();
        }
    }

    public final void q() {
        removeCallbacks(this.r);
        if (this.n > 0) {
            long uptimeMillis = SystemClock.uptimeMillis();
            long j = this.n;
            this.f391o = uptimeMillis + j;
            postDelayed(this.r, j);
            return;
        }
        this.f391o = C.TIME_UNSET;
    }

    public final void r(View view) {
        View findViewById = view.findViewById(R.id.totalTime);
        cr3.e(findViewById, "view.findViewById(com.sn…e.premium.R.id.totalTime)");
        setMViewTotalTime$snaptube_classicNormalRelease((TextView) findViewById);
        View findViewById2 = view.findViewById(R.id.curTime);
        cr3.e(findViewById2, "view.findViewById(com.sn…ube.premium.R.id.curTime)");
        setMViewCurrentTime$snaptube_classicNormalRelease((TextView) findViewById2);
        View findViewById3 = view.findViewById(R.id.bar_play_process);
        cr3.e(findViewById3, "view.findViewById(com.sn…um.R.id.bar_play_process)");
        setMSeekBar$snaptube_classicNormalRelease((SeekBar) findViewById3);
        View findViewById4 = view.findViewById(R.id.iv_play);
        cr3.e(findViewById4, "view.findViewById(com.sn…ube.premium.R.id.iv_play)");
        setMBtnPlay$snaptube_classicNormalRelease((ImageView) findViewById4);
        View findViewById5 = view.findViewById(R.id.iv_pause);
        cr3.e(findViewById5, "view.findViewById(com.sn…be.premium.R.id.iv_pause)");
        setMBtnPause$snaptube_classicNormalRelease((ImageView) findViewById5);
        View findViewById6 = view.findViewById(R.id.playback_buttons_container);
        cr3.e(findViewById6, "view.findViewById(com.sn…ayback_buttons_container)");
        setMPlaybackBtnsContainer$snaptube_classicNormalRelease((ViewGroup) findViewById6);
        getMBtnPlay$snaptube_classicNormalRelease().setOnClickListener(new View.OnClickListener() { // from class: o.k8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AdFeedPlaybackControlView.s(AdFeedPlaybackControlView.this, view2);
            }
        });
        getMBtnPause$snaptube_classicNormalRelease().setOnClickListener(new View.OnClickListener() { // from class: o.l8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AdFeedPlaybackControlView.t(AdFeedPlaybackControlView.this, view2);
            }
        });
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView
    public void setControlViewListener(@NotNull PlaybackControlView.b bVar) {
        cr3.f(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.q = bVar;
    }

    public final void setMBtnPause$snaptube_classicNormalRelease(@NotNull ImageView imageView) {
        cr3.f(imageView, "<set-?>");
        this.f = imageView;
    }

    public final void setMBtnPlay$snaptube_classicNormalRelease(@NotNull ImageView imageView) {
        cr3.f(imageView, "<set-?>");
        this.e = imageView;
    }

    public final void setMPlaybackBtnsContainer$snaptube_classicNormalRelease(@NotNull ViewGroup viewGroup) {
        cr3.f(viewGroup, "<set-?>");
        this.g = viewGroup;
    }

    public final void setMSeekBar$snaptube_classicNormalRelease(@NotNull SeekBar seekBar) {
        cr3.f(seekBar, "<set-?>");
        this.d = seekBar;
    }

    public final void setMViewCurrentTime$snaptube_classicNormalRelease(@NotNull TextView textView) {
        cr3.f(textView, "<set-?>");
        this.c = textView;
    }

    public final void setMViewTotalTime$snaptube_classicNormalRelease(@NotNull TextView textView) {
        cr3.f(textView, "<set-?>");
        this.b = textView;
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView
    public void setVideoPresenter(@Nullable qh3 qh3Var) {
        this.m = qh3Var;
    }

    public final void u(Context context, AttributeSet attributeSet) {
        y();
    }

    public final void w(View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        PlaybackControlView.b bVar = this.q;
        if (bVar != null) {
            bVar.a();
        }
        q();
    }

    public final void x(View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        PlaybackControlView.b bVar = this.q;
        if (bVar != null) {
            bVar.j();
        }
        q();
    }

    public final void y() {
        removeAllViews();
        LayoutInflater.from(getContext()).inflate(R.layout.playback_control_view_feed_ad_components, this);
        r(this);
        getMSeekBar$snaptube_classicNormalRelease().setOnSeekBarChangeListener(this.p);
        getMSeekBar$snaptube_classicNormalRelease().setMax(1000);
        PlaybackControlView.b bVar = this.q;
        if (bVar != null) {
            bVar.m(this.h);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdFeedPlaybackControlView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        cr3.f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdFeedPlaybackControlView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
        this.h = PlaybackControlView.ComponentType.FEED_AD;
        this.l = new a();
        this.n = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        this.p = new b();
        this.r = new Runnable() { // from class: o.j8
            @Override // java.lang.Runnable
            public final void run() {
                AdFeedPlaybackControlView.v(AdFeedPlaybackControlView.this);
            }
        };
        u(context, attributeSet);
    }
}
