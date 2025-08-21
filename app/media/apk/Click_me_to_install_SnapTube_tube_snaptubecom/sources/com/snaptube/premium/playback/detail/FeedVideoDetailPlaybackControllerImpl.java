package com.snaptube.premium.playback.detail;

import androidx.fragment.app.FragmentActivity;
import com.mbridge.msdk.foundation.same.report.o;
import com.snaptube.playerv2.views.PlaybackControlView;
import com.snaptube.playerv2.views.PlaybackView;
import com.snaptube.premium.log.video.VideoTracker;
import com.snaptube.premium.playback.detail.DeviceOrientationHelper;
import com.snaptube.premium.playback.feed.FeedPlaybackControllerImpl;
import com.snaptube.premium.utils.WindowPlayUtils;
import kotlin.Metadata;
import o.cr3;
import o.ic3;
import o.mh3;
import o.ta3;
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\tJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\tJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0014\u0010\rJ\u000f\u0010\u0015\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0015\u0010\rJ\u000f\u0010\u0016\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0016\u0010\rJ\u001f\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\rJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010\u0010R\u0016\u0010*\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010\u0010R\u0016\u0010,\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010\u0010¨\u0006-"}, d2 = {"Lcom/snaptube/premium/playback/detail/FeedVideoDetailPlaybackControllerImpl;", "Lcom/snaptube/premium/playback/feed/FeedPlaybackControllerImpl;", "Lo/ta3;", "Landroidx/fragment/app/FragmentActivity;", "activity", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", "", "f1", "()Z", "V", "Lo/dd8;", "X", "()V", "T", "N", "Z", "minimized", "n", "(Z)V", "I0", "onPause", "onStop", "", "width", "height", "a", "(II)V", o.a, "Lo/ic3;", "mediaContainer", "isFullscreen", "Lcom/snaptube/playerv2/views/PlaybackControlView$ComponentType;", "E0", "(Lo/ic3;Z)Lcom/snaptube/playerv2/views/PlaybackControlView$ComponentType;", "Lcom/snaptube/premium/playback/detail/DeviceOrientationHelper$DeviceOrientation;", "orientation", "s", "(Lcom/snaptube/premium/playback/detail/DeviceOrientationHelper$DeviceOrientation;)V", "I", "isVideoMinimize", "J", "isPortraitFullscreen", "K", "isImmersivePlaybackEnabled", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class FeedVideoDetailPlaybackControllerImpl extends FeedPlaybackControllerImpl implements ta3 {
    public boolean I;
    public boolean J;
    public boolean K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedVideoDetailPlaybackControllerImpl(FragmentActivity fragmentActivity) {
        super(fragmentActivity, false, 2, null);
        cr3.f(fragmentActivity, "activity");
    }

    @Override // com.snaptube.premium.playback.feed.FeedPlaybackControllerImpl
    public PlaybackControlView.ComponentType E0(ic3 ic3Var, boolean z) {
        cr3.f(ic3Var, "mediaContainer");
        if (!z && this.K) {
            return PlaybackControlView.ComponentType.IMMERSE;
        }
        return super.E0(ic3Var, z);
    }

    @Override // com.snaptube.premium.playback.feed.FeedPlaybackControllerImpl
    public void I0() {
        p();
    }

    @Override // o.nh3
    public boolean N() {
        return n0();
    }

    @Override // o.nh3
    public boolean T() {
        if (!WindowPlayUtils.i()) {
            return false;
        }
        p0();
        return false;
    }

    @Override // o.nh3
    public boolean V() {
        return A0();
    }

    @Override // o.nh3
    public void X() {
    }

    @Override // o.nh3
    public void Z() {
        PlaybackView r0 = r0();
        if (r0 != null) {
            r0.b();
        }
    }

    @Override // com.snaptube.premium.playback.feed.FeedPlaybackControllerImpl, o.me3
    public void a(int i, int i2) {
        p0();
        super.a(i, i2);
    }

    @Override // o.nh3
    public /* synthetic */ VideoTracker.PlayerStatus e() {
        return mh3.b(this);
    }

    public boolean f1() {
        return this.I;
    }

    @Override // o.nh3
    public void n(boolean z) {
        this.I = z;
        m(z);
        if (z) {
            Z();
        }
    }

    @Override // com.snaptube.premium.playback.feed.FeedPlaybackControllerImpl, o.me3
    public void o() {
        this.J = false;
        super.o();
    }

    @Override // com.snaptube.premium.playback.feed.FeedPlaybackControllerImpl
    public void onPause() {
        Y(false);
    }

    @Override // com.snaptube.premium.playback.feed.FeedPlaybackControllerImpl
    public void onStop() {
    }

    @Override // com.snaptube.premium.playback.feed.FeedPlaybackControllerImpl, com.snaptube.premium.playback.detail.DeviceOrientationHelper.a
    public void s(DeviceOrientationHelper.DeviceOrientation deviceOrientation) {
        cr3.f(deviceOrientation, "orientation");
        if (f1()) {
            return;
        }
        super.s(deviceOrientation);
    }

    @Override // o.nh3
    public /* synthetic */ long y(String str) {
        return mh3.a(this, str);
    }
}
