package com.snaptube.premium.playback.detail;

import android.os.Handler;
import com.snaptube.premium.utils.WindowPlayUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.dd8;
import o.tu2;
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lo/dd8;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class VideoPlaybackFragment$minifyPlayer$request$1$onPermissionRequestFinished$1 extends Lambda implements tu2 {
    final /* synthetic */ boolean $isPlaying;
    final /* synthetic */ VideoPlaybackFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPlaybackFragment$minifyPlayer$request$1$onPermissionRequestFinished$1(VideoPlaybackFragment videoPlaybackFragment, boolean z) {
        super(0);
        this.this$0 = videoPlaybackFragment;
        this.$isPlaying = z;
    }

    public static final void b(VideoPlaybackFragment videoPlaybackFragment, boolean z) {
        VideoPlaybackController videoPlaybackController;
        cr3.f(videoPlaybackFragment, "this$0");
        if (WindowPlayUtils.h() && WindowPlayUtils.d()) {
            videoPlaybackFragment.a4();
            videoPlaybackFragment.A3();
            return;
        }
        if (z && (videoPlaybackController = videoPlaybackFragment.D) != null) {
            videoPlaybackController.U1();
        }
        videoPlaybackFragment.y3();
    }

    @Override // o.tu2
    public /* bridge */ /* synthetic */ Object invoke() {
        m163invoke();
        return dd8.a;
    }

    /* renamed from: invoke  reason: collision with other method in class */
    public final void m163invoke() {
        Handler O3;
        Runnable Q3;
        Handler O32;
        O3 = this.this$0.O3();
        Q3 = this.this$0.Q3();
        O3.removeCallbacks(Q3);
        O32 = this.this$0.O3();
        final VideoPlaybackFragment videoPlaybackFragment = this.this$0;
        final boolean z = this.$isPlaying;
        O32.postDelayed(new Runnable() { // from class: com.snaptube.premium.playback.detail.e
            @Override // java.lang.Runnable
            public final void run() {
                VideoPlaybackFragment$minifyPlayer$request$1$onPermissionRequestFinished$1.b(VideoPlaybackFragment.this, z);
            }
        }, 500L);
    }
}
