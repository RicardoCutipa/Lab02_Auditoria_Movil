package com.snaptube.premium.playback.detail;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.tu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/lang/Runnable;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class VideoPlaybackFragment$windowPermissionCheckTask$2 extends Lambda implements tu2 {
    final /* synthetic */ VideoPlaybackFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPlaybackFragment$windowPermissionCheckTask$2(VideoPlaybackFragment videoPlaybackFragment) {
        super(0);
        this.this$0 = videoPlaybackFragment;
    }

    public static final void b(VideoPlaybackFragment videoPlaybackFragment) {
        cr3.f(videoPlaybackFragment, "this$0");
        videoPlaybackFragment.p3(false);
    }

    @Override // o.tu2
    @NotNull
    public final Runnable invoke() {
        final VideoPlaybackFragment videoPlaybackFragment = this.this$0;
        return new Runnable() { // from class: com.snaptube.premium.playback.detail.f
            @Override // java.lang.Runnable
            public final void run() {
                VideoPlaybackFragment$windowPermissionCheckTask$2.b(VideoPlaybackFragment.this);
            }
        };
    }
}
