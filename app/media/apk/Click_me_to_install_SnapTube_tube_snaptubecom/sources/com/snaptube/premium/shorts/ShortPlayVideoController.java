package com.snaptube.premium.shorts;

import androidx.fragment.app.FragmentActivity;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.playerv2.OnlinePlayerProvider;
import com.snaptube.premium.playback.detail.YoutubePlaybackTracker;
import com.snaptube.premium.playback.feed.FeedPlaybackControllerImpl;
import kotlin.Metadata;
import o.cr3;
import o.dt5;
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0014¢\u0006\u0004\b\r\u0010\u000bJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/snaptube/premium/shorts/ShortPlayVideoController;", "Lcom/snaptube/premium/playback/feed/FeedPlaybackControllerImpl;", "Lo/dt5;", "Lcom/snaptube/premium/shorts/ShortsPlayFragment;", "fragment", "Landroidx/fragment/app/FragmentActivity;", "activity", "<init>", "(Lcom/snaptube/premium/shorts/ShortsPlayFragment;Landroidx/fragment/app/FragmentActivity;)V", "Lo/dd8;", "onStop", "()V", "G0", "F0", "", "S", "()Ljava/lang/String;", "I", "Lcom/snaptube/premium/shorts/ShortsPlayFragment;", "getFragment", "()Lcom/snaptube/premium/shorts/ShortsPlayFragment;", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class ShortPlayVideoController extends FeedPlaybackControllerImpl implements dt5 {
    public final ShortsPlayFragment I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortPlayVideoController(ShortsPlayFragment shortsPlayFragment, FragmentActivity fragmentActivity) {
        super(fragmentActivity, false, 2, null);
        cr3.f(shortsPlayFragment, "fragment");
        cr3.f(fragmentActivity, "activity");
        this.I = shortsPlayFragment;
        t0().i(new YoutubePlaybackTracker(shortsPlayFragment, this));
    }

    @Override // com.snaptube.premium.playback.feed.FeedPlaybackControllerImpl
    public void F0() {
        super.F0();
        OnlinePlayerProvider.a.f();
    }

    @Override // com.snaptube.premium.playback.feed.FeedPlaybackControllerImpl
    public void G0() {
    }

    @Override // o.dt5
    public String S() {
        VideoPlayInfo u0 = u0();
        if (u0 != null) {
            return u0.videoUrl;
        }
        return null;
    }

    @Override // com.snaptube.premium.playback.feed.FeedPlaybackControllerImpl
    public void onStop() {
    }
}
