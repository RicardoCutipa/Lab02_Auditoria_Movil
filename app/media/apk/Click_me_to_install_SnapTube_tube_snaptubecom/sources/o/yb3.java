package o;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.media.session.MediaControllerCompat;
import androidx.lifecycle.LiveData;
import com.snaptube.player.speed.PlaySpeed;
import com.snaptube.videoPlayer.a;
/* loaded from: classes4.dex */
public interface yb3 extends ServiceConnection, a.InterfaceC0467a {

    /* loaded from: classes4.dex */
    public static final class a {
        public static /* synthetic */ void a(yb3 yb3Var, String str, Bundle bundle, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    bundle = null;
                }
                yb3Var.d(str, bundle);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: playWithMediaId");
        }
    }

    LiveData b();

    void c(Uri uri);

    void d(String str, Bundle bundle);

    void e(PlaySpeed playSpeed);

    LiveData f();

    void g();

    MediaControllerCompat getMediaController();

    LiveData getMetadata();

    LiveData getPlaybackState();

    LiveData i();

    void pause();

    void play();

    void seekTo(long j);
}
