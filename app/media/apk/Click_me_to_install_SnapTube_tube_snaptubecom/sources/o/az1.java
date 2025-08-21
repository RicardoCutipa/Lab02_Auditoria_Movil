package o;

import android.app.Application;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.lifecycle.LiveData;
import com.google.android.exoplayer2.j;
import com.google.android.exoplayer2.source.k;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.localplay.background.Background;
import com.snaptube.premium.localplay.background.DynamicBackgroundManager;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class az1 extends bi {
    public final Application b;
    public final com.google.android.exoplayer2.j c;
    public Bitmap d;
    public String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az1(@NotNull Application application) {
        super(application);
        cr3.f(application, "context");
        this.b = application;
        com.google.android.exoplayer2.j a = new j.a(application).a();
        cr3.e(a, "Builder(context).build()");
        this.c = a;
    }

    public final String C() {
        return this.e;
    }

    public final void N(String str) {
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        Background e = DynamicBackgroundManager.a.e(str);
        if (e == null) {
            return;
        }
        com.google.android.exoplayer2.source.g c = ht1.c(this.b, String.valueOf(e.getIndex()));
        if (c == null) {
            Application application = this.b;
            c = new k.a(new com.google.android.exoplayer2.upstream.c(application, ni8.e0(application, "DynamicBackgroundViewModel"))).createMediaSource(Uri.parse(e.getMp4Url()));
        }
        this.c.H0(c);
        this.c.setRepeatMode(1);
        this.c.setPlayWhenReady(true);
    }

    public final void S(Bitmap bitmap) {
        this.d = bitmap;
    }

    public final void T(String str) {
        this.e = str;
    }

    public final void V() {
        if (!this.c.getPlayWhenReady()) {
            this.c.setPlayWhenReady(true);
        }
    }

    public final void W() {
        if (this.c.getPlayWhenReady()) {
            this.c.setPlayWhenReady(false);
        }
    }

    @Override // o.gt8
    public void onCleared() {
        this.c.release();
        super.onCleared();
    }

    public final Long s(yb3 yb3Var) {
        Boolean bool;
        LiveData playbackState;
        PlaybackStateCompat playbackStateCompat;
        LiveData metadata;
        MediaMetadataCompat mediaMetadataCompat;
        MediaControllerCompat mediaController;
        Bundle extras;
        if (yb3Var != null && (mediaController = yb3Var.getMediaController()) != null && (extras = mediaController.getExtras()) != null) {
            bool = Boolean.valueOf(extras.getBoolean("IS_PLAYBACK_COMPLETED"));
        } else {
            bool = null;
        }
        if (cr3.a(bool, Boolean.TRUE)) {
            if (yb3Var == null || (metadata = yb3Var.getMetadata()) == null || (mediaMetadataCompat = (MediaMetadataCompat) metadata.f()) == null) {
                return null;
            }
            return Long.valueOf(yl4.f(mediaMetadataCompat));
        } else if (yb3Var == null || (playbackState = yb3Var.getPlaybackState()) == null || (playbackStateCompat = (PlaybackStateCompat) playbackState.f()) == null) {
            return null;
        } else {
            return Long.valueOf(playbackStateCompat.getPosition());
        }
    }

    public final com.google.android.exoplayer2.j t() {
        return this.c;
    }

    public final Bitmap y() {
        return this.d;
    }
}
