package com.snaptube.musicPlayer;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.ForegroundAppActivity;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.notification.STNotification;
import com.snaptube.premium.preview.audio.LocalMediaPreviewActivity;
import com.snaptube.premium.service.PlayerService;
import com.snaptube.premium.service.playback.PlayerType;
import com.snaptube.util.ProductionEnv;
import java.io.Serializable;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import o.ai;
import o.d88;
import o.gk3;
import o.k65;
import o.l47;
import o.l74;
import o.ln4;
import o.mn4;
import o.nn4;
import o.pl6;
import o.q18;
import o.u85;
import o.vc0;
import o.yl4;
import o.yn5;
import o.z35;
/* loaded from: classes3.dex */
public class MediaNotificationManager extends BroadcastReceiver {
    public static final String p = "MediaNotificationManager";
    public static PlayerType q;
    public final Service b;
    public final PlayerType c;
    public MediaSessionCompat.Token d;
    public MediaControllerCompat e;
    public MediaControllerCompat.TransportControls f;
    public PlaybackStateCompat g;
    public MediaMetadataCompat h;
    public final NotificationManagerCompat i;
    public SoftReference j;
    public volatile boolean l;
    public final k65 m;
    public Handler n;
    public String a = "media_notification";
    public volatile boolean k = false;

    /* renamed from: o  reason: collision with root package name */
    public final MediaControllerCompat.Callback f384o = new b();

    /* loaded from: classes3.dex */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 101) {
                MediaNotificationManager.this.J(null);
            } else if (i == 102) {
                Object obj = message.obj;
                if (obj instanceof e) {
                    e eVar = (e) obj;
                    if (MediaNotificationManager.this.A(eVar.a)) {
                        MediaNotificationManager.this.J(eVar.b);
                    }
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b extends MediaControllerCompat.Callback {
        public b() {
        }

        public final boolean a() {
            boolean z;
            if (MediaNotificationManager.this.e.getExtras() == null) {
                return false;
            }
            if (MediaNotificationManager.this.c == PlayerType.LOCAL) {
                z = true;
            } else {
                z = false;
            }
            Object obj = MediaNotificationManager.this.e.getExtras().get("IS_PLAYBACK_COMPLETED");
            if (!z || !(obj instanceof Boolean) || !((Boolean) obj).booleanValue()) {
                return false;
            }
            return true;
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.Callback
        public void onMetadataChanged(MediaMetadataCompat mediaMetadataCompat) {
            MediaNotificationManager.this.h = mediaMetadataCompat;
            MediaNotificationManager.this.D();
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.Callback
        public void onPlaybackStateChanged(PlaybackStateCompat playbackStateCompat) {
            boolean C = MediaNotificationManager.this.C(playbackStateCompat);
            MediaNotificationManager.this.g = playbackStateCompat;
            if (C) {
                String str = MediaNotificationManager.p;
                ProductionEnv.d(str, "Received new playback state" + playbackStateCompat.toString());
                if (playbackStateCompat.getState() != 0 && playbackStateCompat.getState() != 1) {
                    MediaNotificationManager.this.D();
                } else if (a()) {
                    MediaNotificationManager.this.K();
                }
                if (playbackStateCompat.getState() == 3 && MediaNotificationManager.this.h != null) {
                    String h = yl4.h(MediaNotificationManager.this.h);
                    if (!TextUtils.isEmpty(h)) {
                        l74.i().q(h);
                    }
                }
            }
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.Callback
        public void onSessionDestroyed() {
            super.onSessionDestroyed();
            ProductionEnv.d(MediaNotificationManager.p, "Session was destroyed, resetting to the new session token");
            MediaNotificationManager.this.N();
        }
    }

    /* loaded from: classes3.dex */
    public class c extends mn4 {
        public final /* synthetic */ Uri e;
        public final /* synthetic */ String f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Uri uri, String str2) {
            super(str);
            this.e = uri;
            this.f = str2;
        }

        @Override // o.ax7
        /* renamed from: a */
        public void i(Bitmap bitmap, d88 d88Var) {
            if (MediaNotificationManager.this.g == null) {
                return;
            }
            try {
                MediaNotificationManager.this.m.a(this.e.toString(), bitmap);
            } catch (Exception e) {
                ProductionEnv.logException("LruCacheException", e);
            }
            MediaNotificationManager.this.n.sendMessage(Message.obtain(MediaNotificationManager.this.n, 102, new e(this.f, bitmap)));
        }
    }

    /* loaded from: classes3.dex */
    public static /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PlayerType.values().length];
            a = iArr;
            try {
                iArr[PlayerType.LOCAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[PlayerType.ONLINE_AUDIO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[PlayerType.ONLINE_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[PlayerType.ONLINE_WINDOW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class e {
        public final String a;
        public final Bitmap b;

        public e(String str, Bitmap bitmap) {
            this.a = str;
            this.b = bitmap;
        }
    }

    public MediaNotificationManager(Service service, PlayerType playerType, k65 k65Var) {
        this.l = false;
        this.b = service;
        this.c = playerType;
        this.m = k65Var;
        N();
        HandlerThread handlerThread = new HandlerThread(this.a);
        handlerThread.start();
        this.n = new a(handlerThread.getLooper());
        this.i = NotificationManagerCompat.from(service);
        service.stopForeground(true);
        this.l = false;
        L();
    }

    public final boolean A(String str) {
        MediaDescriptionCompat t;
        Uri mediaUri;
        MediaMetadataCompat mediaMetadataCompat = this.h;
        if (mediaMetadataCompat == null || (t = yl4.t(mediaMetadataCompat)) == null || (mediaUri = t.getMediaUri()) == null) {
            return false;
        }
        return TextUtils.equals(str, mediaUri.toString());
    }

    public final boolean B(MediaMetadataCompat mediaMetadataCompat, PlaybackStateCompat playbackStateCompat) {
        Bundle extras = playbackStateCompat.getExtras();
        if (extras == null) {
            ProductionEnv.w(p, "isSameUri: PlaybackStateCompat not contain extras");
            return true;
        }
        String string = extras.getString(MediaMetadataCompat.METADATA_KEY_MEDIA_URI);
        if (TextUtils.isEmpty(string)) {
            ProductionEnv.w(p, "isSameUri: PlaybackStateCompat not contain media uri");
            return true;
        }
        MediaDescriptionCompat t = yl4.t(mediaMetadataCompat);
        if (t == null) {
            ProductionEnv.w(p, "isSameUri: MediaMetadataCompat not contain media uri");
            return true;
        }
        Uri mediaUri = t.getMediaUri();
        if (mediaUri == null) {
            ProductionEnv.w(p, "isSameUri: mediaDescription not contain media uri");
            return true;
        }
        return TextUtils.equals(string, mediaUri.toString());
    }

    public final boolean C(PlaybackStateCompat playbackStateCompat) {
        PlaybackStateCompat playbackStateCompat2 = this.g;
        if (playbackStateCompat2 == null || playbackStateCompat2.getState() != playbackStateCompat.getState() || playbackStateCompat2.getActions() != playbackStateCompat.getActions()) {
            return true;
        }
        return false;
    }

    public final void D() {
        if (this.n.hasMessages(101)) {
            ProductionEnv.d(p, "postStartOrUpdateNotification: remove exist message");
            this.n.removeMessages(101);
        }
        Handler handler = this.n;
        handler.sendMessage(Message.obtain(handler, 101));
    }

    public final void E(String str) {
        int i = d.a[this.c.ordinal()];
        if (i != 1) {
            if (i == 2 || i == 3 || i == 4) {
                nn4.c(str);
                return;
            }
            return;
        }
        nn4.b(str, this.e.getMetadata());
    }

    public final void F(NotificationCompat.e eVar) {
        String str = p;
        ProductionEnv.d(str, "updateNotificationPlaybackState. mPlaybackState=" + this.g);
        if (this.g != null && this.k) {
            eVar.E(false);
            return;
        }
        ProductionEnv.d(str, "updateNotificationPlaybackState. cancelling notification!");
        L();
    }

    public void G() {
        H();
    }

    public final void H() {
        if (Build.VERSION.SDK_INT == 26 && pl6.j()) {
            synchronized (this) {
                t();
            }
            return;
        }
        t();
    }

    public final void I(Bitmap bitmap) {
        boolean z;
        Notification s = s(bitmap);
        if (pl6.j() && s != null) {
            l47.a(this.b, 1221, s);
            com.snaptube.premium.notification.a.a.d(1221, s);
            return;
        }
        PlaybackStateCompat playbackStateCompat = this.g;
        if (playbackStateCompat != null && (playbackStateCompat.getState() == 3 || this.g.getState() == 6)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (s != null) {
                if (!this.l) {
                    l47.a(this.b, 1221, s);
                    this.l = true;
                }
                com.snaptube.premium.notification.a.a.d(1221, s);
                return;
            }
            return;
        }
        if (this.l) {
            this.b.stopForeground(false);
            this.l = false;
        }
        if (s != null) {
            com.snaptube.premium.notification.a.a.d(1221, s);
        }
    }

    public void J(Bitmap bitmap) {
        if (Build.VERSION.SDK_INT == 26 && pl6.j()) {
            synchronized (this) {
                I(bitmap);
            }
            return;
        }
        I(bitmap);
    }

    public void K() {
        if (!this.k) {
            return;
        }
        ProductionEnv.d(p, String.format("stopNotification: %s, last: %s", this.c, q));
        this.k = false;
        this.e.unregisterCallback(this.f384o);
        try {
            L();
            this.b.unregisterReceiver(this);
        } catch (IllegalArgumentException unused) {
        }
        this.b.stopForeground(true);
        this.l = false;
    }

    public final void L() {
        this.n.removeMessages(101);
        this.i.cancel(1221);
    }

    public final void M() {
        MediaDescriptionCompat t;
        Uri iconUri;
        Uri mediaUri;
        MediaMetadataCompat mediaMetadataCompat = this.h;
        if (mediaMetadataCompat == null || (t = yl4.t(mediaMetadataCompat)) == null || (iconUri = t.getIconUri()) == null || this.m == null || (mediaUri = t.getMediaUri()) == null) {
            return;
        }
        ln4.b(PhoenixApplication.y(), iconUri.toString(), new c(iconUri.toString(), iconUri, mediaUri.toString()));
    }

    public final void N() {
        MediaSessionCompat.Token token;
        Service service = this.b;
        if (service instanceof PlayerService) {
            token = ((PlayerService) service).n(this.c);
        } else {
            token = null;
        }
        MediaSessionCompat.Token token2 = this.d;
        if (token2 != null && token2.equals(token)) {
            return;
        }
        MediaControllerCompat mediaControllerCompat = this.e;
        if (mediaControllerCompat != null) {
            mediaControllerCompat.unregisterCallback(this.f384o);
        }
        this.d = token;
        if (token == null) {
            ProductionEnv.w(p, "mSessionToken is null");
            return;
        }
        MediaControllerCompat mediaControllerCompat2 = new MediaControllerCompat(this.b, token);
        this.e = mediaControllerCompat2;
        this.f = mediaControllerCompat2.getTransportControls();
        if (this.k) {
            this.e.registerCallback(this.f384o);
        }
    }

    public final void n(NotificationCompat.e eVar) {
        String string;
        PendingIntent p2;
        int i;
        if (this.g.getState() != 3 && this.g.getState() != 6) {
            string = this.b.getString(R.string.label_play);
            p2 = p("com.snaptube.premium.musicPlayer.play");
            i = R.drawable.ic_play_filled;
        } else {
            string = this.b.getString(R.string.label_pause);
            p2 = p("com.snaptube.premium.musicPlayer.pause");
            i = R.drawable.ic_pause_filled;
        }
        eVar.b(new NotificationCompat.Action(i, string, p2));
        String str = p;
        ProductionEnv.d(str, "updatePlayPauseAction " + string);
    }

    public final void o(Context context) {
        if (ai.d()) {
            return;
        }
        context.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Serializable serializableExtra = intent.getSerializableExtra("player_type");
        if ((serializableExtra instanceof PlayerType) && serializableExtra == this.c) {
            String action = intent.getAction();
            String str = p;
            ProductionEnv.d(str, "Received intent with action " + action);
            action.hashCode();
            char c2 = 65535;
            switch (action.hashCode()) {
                case -1411933564:
                    if (action.equals("com.snaptube.premium.musicPlayer.pause")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1192670292:
                    if (action.equals("com.snaptube.premium.musicPlayer.cancel")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 231492773:
                    if (action.equals("com.snaptube.premium.musicPlayer.next")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 231558374:
                    if (action.equals("com.snaptube.premium.musicPlayer.play")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 231564261:
                    if (action.equals("com.snaptube.premium.musicPlayer.prev")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 1324542498:
                    if (action.equals("com.snaptube.premium.musicPlayer.cancel_system")) {
                        c2 = 5;
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    if (this.g.getState() == 2) {
                        D();
                    }
                    this.f.pause();
                    E("click_pause");
                    return;
                case 1:
                case 5:
                    if (serializableExtra != PlayerType.LOCAL && serializableExtra != PlayerType.ONLINE_AUDIO) {
                        this.f.sendCustomAction("action_close", (Bundle) null);
                    } else {
                        this.f.stop();
                    }
                    E("close_music_notice_bar");
                    return;
                case 2:
                    if (serializableExtra != PlayerType.LOCAL && !z35.B(context)) {
                        NavigationManager.f(context);
                        o(context);
                    } else {
                        this.f.skipToNext();
                    }
                    E("click_next");
                    return;
                case 3:
                    if (this.g.getState() == 3 || this.g.getState() == 6) {
                        D();
                    }
                    this.f.play();
                    E("click_play");
                    return;
                case 4:
                    if (serializableExtra != PlayerType.LOCAL && !z35.B(context)) {
                        NavigationManager.f(context);
                        o(context);
                    } else {
                        this.f.skipToPrevious();
                    }
                    E("click_previous");
                    return;
                default:
                    ProductionEnv.w(str, "Unknown intent ignored. Action=" + action);
                    return;
            }
        }
    }

    public final PendingIntent p(String str) {
        Intent intent = new Intent(str).setPackage(this.b.getPackageName());
        intent.putExtra("player_type", this.c);
        return yn5.f(this.b, (this.c.getConfig().a() + str).hashCode(), intent, 268435456);
    }

    public final PendingIntent q(boolean z, boolean z2) {
        Class cls;
        String str;
        Service service = this.b;
        if (z) {
            cls = ForegroundAppActivity.class;
        } else {
            cls = LocalMediaPreviewActivity.class;
        }
        Intent intent = new Intent(service, cls);
        intent.setFlags(805306368);
        intent.putExtra("is_from_notification", true);
        intent.putExtra("play_type", this.c.name());
        if (!z) {
            intent.putExtra("EXTRA_MEDIA_TYPE", "TYPE_AUDIO");
        }
        if (z) {
            str = "notification_online_playback";
        } else {
            str = "notification_local_playback";
        }
        intent.putExtra("app_start_pos_new", str);
        intent.putExtra("extra_is_secret_media", z2);
        intent.putExtra("from", "offline_music_notification_bar");
        return yn5.d(this.b, this.c.getConfig().a(), intent, 268435456);
    }

    public final Notification r() {
        return s(null);
    }

    public final Notification s(Bitmap bitmap) {
        PlaybackStateCompat playbackStateCompat;
        boolean z;
        int i;
        boolean z2;
        CharSequence title;
        MediaMetadataCompat mediaMetadataCompat = this.h;
        if (mediaMetadataCompat == null || (playbackStateCompat = this.g) == null) {
            return null;
        }
        if (!B(mediaMetadataCompat, playbackStateCompat)) {
            ProductionEnv.d(p, "createNotification: meta & playback state not match, so ignore");
            return null;
        }
        q = this.c;
        NotificationCompat.e builderWithIcon = STNotification.DOWNLOAD_AND_PLAY.builderWithIcon();
        ArrayList arrayList = new ArrayList();
        Bundle extras = this.g.getExtras();
        if (extras != null && extras.getBoolean("is_online_play")) {
            z = true;
        } else {
            z = false;
        }
        boolean q2 = yl4.q(mediaMetadataCompat);
        if ((this.g.getActions() & 16) != 0) {
            builderWithIcon.a(R.drawable.ic_playlast_filled_notification, this.b.getString(R.string.label_previous), z(z, q2));
            arrayList.add(0);
            i = 1;
        } else {
            i = 0;
        }
        n(builderWithIcon);
        int i2 = i + 1;
        arrayList.add(Integer.valueOf(i));
        if ((this.g.getActions() & 32) != 0) {
            builderWithIcon.a(R.drawable.ic_playnext_filled_notification, this.b.getString(R.string.label_next), y(z, q2));
            arrayList.add(Integer.valueOf(i2));
            i2 = i + 2;
        }
        builderWithIcon.a(R.drawable.ic_close, "close", p("com.snaptube.premium.musicPlayer.cancel"));
        arrayList.add(Integer.valueOf(i2));
        for (PlaybackStateCompat.CustomAction customAction : this.g.getCustomActions()) {
            if (customAction.getExtras() != null && customAction.getExtras().getBoolean("need_show_in_notification_bar")) {
                builderWithIcon.a(customAction.getIcon(), customAction.getName(), p(customAction.getAction()));
            }
        }
        int[] iArr = new int[arrayList.size()];
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            iArr[i3] = ((Integer) arrayList.get(i3)).intValue();
        }
        MediaDescriptionCompat t = yl4.t(mediaMetadataCompat);
        Bitmap u = u(t);
        if (u == null && bitmap != null) {
            ProductionEnv.d(p, "createNotification: use loaded bitmap");
            u = bitmap;
        }
        if (u == null) {
            M();
        }
        if (this.g.getState() == 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        NotificationCompat.e n = builderWithIcon.M(1).n(q(z, q2));
        CharSequence charSequence = "";
        if (t == null) {
            title = "";
        } else {
            title = t.getTitle();
        }
        NotificationCompat.e p2 = n.p(title);
        if (t != null) {
            charSequence = t.getSubtitle();
        }
        p2.o(charSequence).x(u).B(z2).h(false).t(p("com.snaptube.premium.musicPlayer.cancel_system"));
        int i4 = Build.VERSION.SDK_INT;
        if ((i4 != 21 && i4 != 22) || (!Build.MANUFACTURER.toLowerCase().contains("huawei") && !Build.DEVICE.toLowerCase().contains("huawei") && !Build.BRAND.toLowerCase().contains("huawei") && !Build.MODEL.toLowerCase().contains("huawei"))) {
            builderWithIcon.I(new u85().j(iArr).i(this.d).k(true).h(p("com.snaptube.premium.musicPlayer.cancel_system")));
        }
        F(builderWithIcon);
        return builderWithIcon.c();
    }

    public final void t() {
        PlayerType playerType = q;
        if (playerType != this.c && playerType != null) {
            ((PlayerService) this.b).j(playerType).O();
        }
        if (this.k) {
            return;
        }
        this.h = this.e.getMetadata();
        this.g = this.e.getPlaybackState();
        Notification r = r();
        if (r == null) {
            return;
        }
        String str = p;
        ProductionEnv.d(str, "startNotification: " + this.c);
        this.e.registerCallback(this.f384o);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.snaptube.premium.musicPlayer.next");
        intentFilter.addAction("com.snaptube.premium.musicPlayer.pause");
        intentFilter.addAction("com.snaptube.premium.musicPlayer.play");
        intentFilter.addAction("com.snaptube.premium.musicPlayer.prev");
        intentFilter.addAction("com.snaptube.premium.musicPlayer.cancel");
        intentFilter.addAction("com.snaptube.premium.musicPlayer.cancel_system");
        vc0.a(this.b, this, intentFilter, 2);
        l47.a(this.b, 1221, r);
        this.l = true;
        this.k = true;
    }

    public final Bitmap u(MediaDescriptionCompat mediaDescriptionCompat) {
        Bitmap x = x(mediaDescriptionCompat);
        if (x == null) {
            x = v(mediaDescriptionCompat);
        }
        if (x != null) {
            x = gk3.a(x, 480, 480);
        }
        if (x != null) {
            try {
                String str = p;
                ProductionEnv.d(str, "getArtworkBitmap: use cache bitmap: " + x);
                return x.copy(x.getConfig(), true);
            } catch (IllegalStateException | OutOfMemoryError e2) {
                e2.printStackTrace();
            }
        }
        if (this.c == PlayerType.ONLINE_AUDIO) {
            return null;
        }
        ProductionEnv.d(p, "getArtworkBitmap: use default icon");
        return w();
    }

    public final Bitmap v(MediaDescriptionCompat mediaDescriptionCompat) {
        Uri iconUri;
        if (this.m == null || mediaDescriptionCompat == null || (iconUri = mediaDescriptionCompat.getIconUri()) == null) {
            return null;
        }
        Bitmap b2 = this.m.b(iconUri.toString());
        if (b2 != null) {
            return b2;
        }
        if (q18.b()) {
            return null;
        }
        return ln4.a(this.b, iconUri.toString());
    }

    public final Bitmap w() {
        Bitmap bitmap;
        SoftReference softReference = this.j;
        if (softReference != null) {
            bitmap = (Bitmap) softReference.get();
        } else {
            bitmap = null;
        }
        if (bitmap != null && !bitmap.isRecycled()) {
            return bitmap;
        }
        Bitmap decodeResource = BitmapFactory.decodeResource(this.b.getResources(), R.drawable.img_default_artwork_small);
        this.j = new SoftReference(decodeResource);
        return decodeResource;
    }

    public final Bitmap x(MediaDescriptionCompat mediaDescriptionCompat) {
        Bitmap iconBitmap;
        if (mediaDescriptionCompat == null || (iconBitmap = mediaDescriptionCompat.getIconBitmap()) == null || iconBitmap.isRecycled()) {
            return null;
        }
        return iconBitmap;
    }

    public final PendingIntent y(boolean z, boolean z2) {
        if (z) {
            return p("com.snaptube.premium.musicPlayer.next");
        }
        Intent intent = new Intent(this.b, LocalMediaPreviewActivity.class);
        intent.setFlags(805306368);
        intent.putExtra("is_from_notification", true);
        intent.putExtra("option_action", 1);
        intent.putExtra("from", "offline_music_notification_bar");
        intent.putExtra("EXTRA_MEDIA_TYPE", "TYPE_AUDIO");
        intent.putExtra("extra_is_secret_media", z2);
        intent.putExtra("trigger_pos", "click_notification_next");
        return yn5.d(this.b, 102, intent, 268435456);
    }

    public final PendingIntent z(boolean z, boolean z2) {
        if (z) {
            return p("com.snaptube.premium.musicPlayer.prev");
        }
        Intent intent = new Intent(this.b, LocalMediaPreviewActivity.class);
        intent.setFlags(805306368);
        intent.putExtra("is_from_notification", true);
        intent.putExtra("option_action", 2);
        intent.putExtra("EXTRA_MEDIA_TYPE", "TYPE_AUDIO");
        intent.putExtra("extra_is_secret_media", z2);
        intent.putExtra("from", "offline_music_notification_bar");
        intent.putExtra("trigger_pos", "click_notification_previous");
        return yn5.d(this.b, 103, intent, 268435456);
    }
}
