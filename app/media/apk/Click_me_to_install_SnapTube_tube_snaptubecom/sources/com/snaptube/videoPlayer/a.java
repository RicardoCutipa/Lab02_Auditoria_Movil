package com.snaptube.videoPlayer;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.fragment.app.FragmentActivity;
import com.snaptube.exoplayer.impl.AspectRatio;
import com.snaptube.exoplayer.impl.BasePlayerView;
import com.snaptube.premium.localplay.LocalPlayerController;
import com.snaptube.premium.service.PlayerService;
import com.snaptube.premium.service.playback.PlayerType;
/* loaded from: classes4.dex */
public final class a implements ServiceConnection {
    public PlayerService.b a;
    public final Context b;
    public final InterfaceC0467a c;

    /* renamed from: com.snaptube.videoPlayer.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public interface InterfaceC0467a {
        void a(MediaControllerCompat mediaControllerCompat);

        void h();
    }

    public a(Context context, InterfaceC0467a interfaceC0467a) {
        this.b = context;
        this.c = interfaceC0467a;
    }

    public void a() {
        PlayerService.b bVar = this.a;
        if (bVar != null) {
            LocalPlayerController i = bVar.a().i();
            i.o0();
            i.p0();
        }
    }

    public void h(Context context) {
        if (!m()) {
            context.bindService(new Intent(context, PlayerService.class), this, 1);
        }
    }

    public void j(Context context) {
        if (m()) {
            context.unbindService(this);
            this.a = null;
            InterfaceC0467a interfaceC0467a = this.c;
            if (interfaceC0467a != null) {
                interfaceC0467a.h();
            }
        }
    }

    public AspectRatio k() {
        PlayerService.b bVar = this.a;
        if (bVar != null) {
            return bVar.a().l().f();
        }
        return null;
    }

    public final MediaControllerCompat l(MediaSessionCompat.Token token) {
        MediaControllerCompat mediaControllerCompat;
        Context context = this.b;
        if (context != null && (context instanceof FragmentActivity)) {
            mediaControllerCompat = MediaControllerCompat.getMediaController((FragmentActivity) context);
        } else {
            mediaControllerCompat = null;
        }
        if (mediaControllerCompat != null && mediaControllerCompat.getSessionToken() == token) {
            return mediaControllerCompat;
        }
        if (token != null) {
            return new MediaControllerCompat(this.b, token);
        }
        return mediaControllerCompat;
    }

    public boolean m() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public void n(AspectRatio aspectRatio) {
        PlayerService.b bVar = this.a;
        if (bVar != null) {
            bVar.a().l().c(aspectRatio);
        }
    }

    public void o(BasePlayerView basePlayerView) {
        PlayerService.b bVar = this.a;
        if (bVar != null) {
            bVar.a().l().d(basePlayerView);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (!(iBinder instanceof PlayerService.b)) {
            return;
        }
        PlayerService.b bVar = (PlayerService.b) iBinder;
        this.a = bVar;
        MediaControllerCompat l = l(bVar.a().n(PlayerType.LOCAL));
        InterfaceC0467a interfaceC0467a = this.c;
        if (interfaceC0467a != null) {
            interfaceC0467a.a(l);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        boolean z;
        if (this.a != null && this.c != null) {
            z = true;
        } else {
            z = false;
        }
        this.a = null;
        if (z) {
            this.c.h();
        }
    }
}
