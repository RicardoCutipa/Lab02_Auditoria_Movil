package com.snaptube.premium.playback.detail;

import androidx.fragment.app.FragmentActivity;
import com.snaptube.premium.playback.feed.PlaybackHolderFragment;
import kotlin.Metadata;
import o.cr3;
import o.sa3;
import o.ta3;
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u000f8\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/snaptube/premium/playback/detail/FeedVideoDetailPlaybackHolderFragment;", "Lcom/snaptube/premium/playback/feed/PlaybackHolderFragment;", "<init>", "()V", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lo/sa3;", "P2", "(Landroidx/fragment/app/FragmentActivity;)Lo/sa3;", "", "width", "height", "Lo/dd8;", "a", "(II)V", "", "j", "Z", "L2", "()Z", "setActivityStatusBarVisibility", "(Z)V", "activityStatusBarVisibility", "Lo/ta3;", "T2", "()Lo/ta3;", "mDetailPlaybackController", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class FeedVideoDetailPlaybackHolderFragment extends PlaybackHolderFragment {
    public boolean j;

    @Override // com.snaptube.premium.playback.feed.PlaybackHolderFragment
    public boolean L2() {
        return this.j;
    }

    @Override // com.snaptube.premium.playback.feed.PlaybackHolderFragment
    public sa3 P2(FragmentActivity fragmentActivity) {
        cr3.f(fragmentActivity, "activity");
        return new FeedVideoDetailPlaybackControllerImpl(fragmentActivity);
    }

    public final ta3 T2() {
        sa3 M2 = M2();
        if (M2 instanceof ta3) {
            return (ta3) M2;
        }
        return null;
    }

    @Override // com.snaptube.premium.playback.feed.PlaybackHolderFragment, o.ce3
    public void a(int i, int i2) {
        ta3 T2 = T2();
        if (T2 != null && T2.V()) {
            Q2(1);
        }
    }
}
