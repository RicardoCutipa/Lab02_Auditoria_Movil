package com.snaptube.premium.views.playback;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.snaptube.premium.R;
import com.snaptube.premium.views.RotatableImageView;
import com.snaptube.util.ProductionEnv;
import java.lang.ref.WeakReference;
import o.xu5;
import o.yl4;
/* loaded from: classes4.dex */
public class FloatArtworkView extends RelativeLayout {
    public static final String e = "FloatArtworkView";
    public FragmentActivity a;
    public RotatableImageView b;
    public boolean c;
    public final MediaControllerCompat.Callback d;

    /* loaded from: classes4.dex */
    public class a extends MediaControllerCompat.Callback {
        public a() {
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.Callback
        public void onMetadataChanged(MediaMetadataCompat mediaMetadataCompat) {
            if (mediaMetadataCompat != null) {
                FloatArtworkView.this.f(mediaMetadataCompat);
            }
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.Callback
        public void onPlaybackStateChanged(PlaybackStateCompat playbackStateCompat) {
            FloatArtworkView.this.g(playbackStateCompat);
        }
    }

    public FloatArtworkView(Context context) {
        super(context);
        this.c = true;
        this.d = new a();
        c(context);
    }

    private FragmentActivity getBaseActivity() {
        return this.a;
    }

    public final void c(Context context) {
        this.a = (FragmentActivity) context;
        LayoutInflater.from(context).inflate(R.layout.float_artwork_view, (ViewGroup) this, true);
        this.b = (RotatableImageView) findViewById(R.id.artwork);
    }

    public void d() {
        RotatableImageView rotatableImageView;
        if (this.c && (rotatableImageView = this.b) != null && rotatableImageView.d()) {
            ProductionEnv.d(e, "startArtworkRotation");
        }
    }

    public void e() {
        RotatableImageView rotatableImageView = this.b;
        if (rotatableImageView != null && rotatableImageView.e()) {
            ProductionEnv.d(e, "stopArtworkRotation");
        }
    }

    public final void f(MediaMetadataCompat mediaMetadataCompat) {
        MediaDescriptionCompat t = yl4.t(mediaMetadataCompat);
        if (t == null) {
            return;
        }
        if (this.a == null) {
            ProductionEnv.w(e, "updateMetadata called when getActivity null,this should not happen if the callback was properly unregistered. Ignoring.");
            return;
        }
        Bitmap iconBitmap = t.getIconBitmap();
        if (iconBitmap != null && !iconBitmap.isRecycled()) {
            this.b.setImageBitmap(iconBitmap);
            return;
        }
        Uri iconUri = t.getIconUri();
        if (iconUri != null) {
            xu5.b(new WeakReference(this.b), iconUri.toString());
        } else {
            this.b.setImageResource(R.drawable.img_default_artwork_small);
        }
    }

    public final void g(PlaybackStateCompat playbackStateCompat) {
        String str = e;
        ProductionEnv.v(str, "updatePlaybackState " + playbackStateCompat);
        if (this.a == null) {
            ProductionEnv.w(str, "updatePlaybackState called when getActivity null,this should not happen if the callback was properly unregistered. Ignoring.");
        } else if (playbackStateCompat == null) {
        } else {
            int state = playbackStateCompat.getState();
            if (state != 0) {
                if (state != 1 && state != 2) {
                    if (state != 3) {
                        if (state != 6 && state != 7) {
                            return;
                        }
                    } else {
                        d();
                        return;
                    }
                }
                e();
                return;
            }
            e();
            xu5.c(this.b);
        }
    }

    public FloatArtworkView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = true;
        this.d = new a();
        c(context);
    }

    public FloatArtworkView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = true;
        this.d = new a();
        c(context);
    }
}
