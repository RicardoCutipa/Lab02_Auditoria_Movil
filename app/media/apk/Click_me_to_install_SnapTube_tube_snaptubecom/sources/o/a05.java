package o;

import android.content.Context;
import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.io.FileDescriptor;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
/* loaded from: classes.dex */
public class a05 extends b02 {
    public final MediaPlayer i;
    public final a j;
    public m02 k;
    public Surface l;
    public final Object m;
    public volatile boolean n;

    /* loaded from: classes.dex */
    public static class a implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnVideoSizeChangedListener {
        public final WeakReference a;

        public a(a05 a05Var) {
            this.a = new WeakReference(a05Var);
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
            try {
                a05 a05Var = (a05) this.a.get();
                if (a05Var != null) {
                    a05Var.l(i);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            try {
                a05 a05Var = (a05) this.a.get();
                if (a05Var != null) {
                    a05Var.r();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            try {
                a05 a05Var = (a05) this.a.get();
                if (a05Var == null) {
                    return false;
                }
                if (!a05Var.n(i, i2)) {
                    return false;
                }
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
            try {
                a05 a05Var = (a05) this.a.get();
                if (a05Var == null) {
                    return false;
                }
                if (!a05Var.p(i, i2)) {
                    return false;
                }
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            try {
                a05 a05Var = (a05) this.a.get();
                if (a05Var != null) {
                    a05Var.o();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            try {
                a05 a05Var = (a05) this.a.get();
                if (a05Var != null) {
                    a05Var.q();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
            try {
                a05 a05Var = (a05) this.a.get();
                if (a05Var != null) {
                    a05Var.m(i, i2, 1, 1);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public a05() {
        MediaPlayer mediaPlayer;
        Object obj = new Object();
        this.m = obj;
        synchronized (obj) {
            mediaPlayer = new MediaPlayer();
            this.i = mediaPlayer;
        }
        s(mediaPlayer);
        try {
            mediaPlayer.setAudioStreamType(3);
        } catch (Throwable unused) {
        }
        this.j = new a(this);
        u();
    }

    @Override // o.aj9
    public long AJB() {
        try {
            return this.i.getDuration();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    @Override // o.aj9
    public void EW(SurfaceHolder surfaceHolder) {
        synchronized (this.m) {
            try {
                if (!this.n && surfaceHolder != null && surfaceHolder.getSurface() != null && this.h) {
                    this.i.setDisplay(surfaceHolder);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // o.aj9
    public void NP(boolean z) {
        this.i.setScreenOnWhilePlaying(z);
    }

    @Override // o.aj9
    public int Wd() {
        MediaPlayer mediaPlayer = this.i;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // o.aj9
    public void YB() {
        synchronized (this.m) {
            try {
                if (!this.n) {
                    this.i.release();
                    this.n = true;
                    v();
                    t();
                    k();
                    u();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o.aj9
    public void Zd(boolean z) {
        MediaPlayer mediaPlayer = this.i;
        if (mediaPlayer == null) {
            return;
        }
        if (z) {
            mediaPlayer.setVolume(0.0f, 0.0f);
        } else {
            mediaPlayer.setVolume(1.0f, 1.0f);
        }
    }

    @Override // o.aj9
    public void b(FileDescriptor fileDescriptor) {
        this.i.setDataSource(fileDescriptor);
    }

    @Override // o.aj9
    public void bTk() {
        this.i.stop();
    }

    @Override // o.aj9
    public void dZO() {
        MediaPlayer mediaPlayer = this.i;
        if (mediaPlayer != null) {
            mediaPlayer.prepareAsync();
        }
    }

    @Override // o.aj9
    public int dms() {
        MediaPlayer mediaPlayer = this.i;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoWidth();
        }
        return 0;
    }

    public void finalize() {
        super.finalize();
        v();
    }

    @Override // o.aj9
    public void h(Surface surface) {
        v();
        this.l = surface;
        this.i.setSurface(surface);
    }

    @Override // o.aj9
    public void i(j05 j05Var) {
        PlaybackParams playbackParams;
        PlaybackParams speed;
        if (Build.VERSION.SDK_INT >= 23) {
            playbackParams = this.i.getPlaybackParams();
            speed = playbackParams.setSpeed(j05Var.a());
            this.i.setPlaybackParams(speed);
        }
    }

    @Override // o.aj9
    public void lc(boolean z) {
        this.i.setLooping(z);
    }

    @Override // o.aj9
    public void oA() {
        this.i.start();
    }

    @Override // o.aj9
    public void oIF() {
        this.i.pause();
    }

    public final void s(MediaPlayer mediaPlayer) {
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        try {
            Class<?> cls = Class.forName("android.media.MediaTimeProvider");
            Class<?> cls2 = Class.forName("android.media.SubtitleController");
            Class<?> cls3 = Class.forName("android.media.SubtitleController$Anchor");
            Object newInstance = cls2.getConstructor(Context.class, cls, Class.forName("android.media.SubtitleController$Listener")).newInstance(bj9.a(), null, null);
            Field declaredField = cls2.getDeclaredField("mHandler");
            declaredField.setAccessible(true);
            declaredField.set(newInstance, new Handler());
            declaredField.setAccessible(false);
            mediaPlayer.getClass().getMethod("setSubtitleAnchor", cls2, cls3).invoke(mediaPlayer, newInstance, null);
        } catch (Throwable unused) {
        }
    }

    @Override // o.aj9
    public long seu() {
        try {
            return this.i.getCurrentPosition();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public final void t() {
        m02 m02Var;
        if (Build.VERSION.SDK_INT >= 23 && (m02Var = this.k) != null) {
            try {
                m02Var.close();
            } catch (Throwable unused) {
            }
            this.k = null;
        }
    }

    public final void u() {
        this.i.setOnPreparedListener(this.j);
        this.i.setOnBufferingUpdateListener(this.j);
        this.i.setOnCompletionListener(this.j);
        this.i.setOnSeekCompleteListener(this.j);
        this.i.setOnVideoSizeChangedListener(this.j);
        this.i.setOnErrorListener(this.j);
        this.i.setOnInfoListener(this.j);
    }

    public final void v() {
        try {
            Surface surface = this.l;
            if (surface != null) {
                surface.release();
                this.l = null;
            }
        } catch (Throwable unused) {
        }
    }

    @Override // o.aj9
    public void ypP() {
        try {
            this.i.reset();
        } catch (Throwable unused) {
        }
        t();
        k();
        u();
    }

    @Override // o.aj9
    public void EW(String str) {
        Uri parse = Uri.parse(str);
        String scheme = parse.getScheme();
        if (!TextUtils.isEmpty(scheme) && scheme.equalsIgnoreCase("file")) {
            this.i.setDataSource(parse.getPath());
        } else {
            this.i.setDataSource(str);
        }
    }

    @Override // o.aj9
    public synchronized void EW(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar) {
        this.k = m02.b(bj9.a(), lcVar);
        xi9.b(lcVar);
        this.i.setDataSource(this.k);
    }

    @Override // o.aj9
    public void EW(long j, int i) {
        if (Build.VERSION.SDK_INT < 26) {
            this.i.seekTo((int) j);
        } else if (i == 0) {
            this.i.seekTo((int) j, 0);
        } else if (i == 1) {
            this.i.seekTo((int) j, 1);
        } else if (i == 2) {
            this.i.seekTo((int) j, 2);
        } else if (i == 3) {
            this.i.seekTo((int) j, 3);
        } else {
            this.i.seekTo((int) j);
        }
    }
}
