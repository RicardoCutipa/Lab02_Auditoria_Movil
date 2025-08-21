package o;

import android.os.Bundle;
import android.support.v4.media.session.MediaSessionCompat;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.snaptube.exoplayer.impl.AspectRatio;
import com.snaptube.exoplayer.impl.BasePlayerView;
/* loaded from: classes3.dex */
public interface ps5 {

    /* loaded from: classes3.dex */
    public interface a {
        void a(ExoPlaybackException exoPlaybackException);

        void c(int i);

        void onCompletion();

        void onRenderedFirstFrame();
    }

    boolean a();

    boolean b();

    void c(AspectRatio aspectRatio);

    void d(BasePlayerView basePlayerView);

    float e();

    AspectRatio f();

    void g(MediaSessionCompat.QueueItem queueItem, boolean z, long j, Bundle bundle, boolean z2, boolean z3, boolean z4);

    long getCurrentPosition();

    long getDuration();

    int getState();

    void h(int i);

    void i(long j);

    boolean isConnected();

    boolean isCurrentWindowSeekable();

    void j(int i);

    void k(a aVar);

    void l(float f);

    void onDestroy();

    void pause();

    void stop(boolean z);
}
