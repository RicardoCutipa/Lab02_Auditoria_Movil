package com.snaptube.premium.preview.video;

import android.app.Activity;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.lifecycle.LiveData;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.ktx.FlowKt;
import com.snaptube.permission.PermissionHelper;
import com.snaptube.permission.a;
import com.snaptube.player.speed.PlaySpeed;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import o.az3;
import o.cr3;
import o.cz4;
import o.dd8;
import o.dn7;
import o.en7;
import o.g87;
import o.gt8;
import o.gz4;
import o.hz4;
import o.i14;
import o.it8;
import o.lo5;
import o.m03;
import o.mo2;
import o.mv2;
import o.nf1;
import o.no5;
import o.rd5;
import o.si8;
import o.tu2;
import o.uv2;
import o.vu0;
import o.vu2;
import o.wu0;
import o.yb3;
import o.yl4;
import o.zd0;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public final class LocalPlaybackViewModel extends gt8 {
    public static final a t = new a(null);
    public final PlaybackStateCompat a;
    public final i14 b;
    public final cz4 c;
    public final LiveData d;
    public final cz4 e;
    public final LiveData f;
    public boolean g;
    public yb3 h;
    public final hz4 i;
    public final dn7 j;
    public final hz4 k;
    public final g87 l;
    public final hz4 m;
    public final dn7 n;

    /* renamed from: o */
    public final gz4 f458o;
    public final g87 p;
    public final gz4 q;
    public final g87 r;
    public final b s;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel$From;", "", "(Ljava/lang/String;I)V", "AUDIO", "VIDEO", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public enum From {
        AUDIO,
        VIDEO
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel$VideoMode;", "", "needConnectPlayer", "", "(Ljava/lang/String;IZ)V", "getNeedConnectPlayer", "()Z", "NORMAL", "FULLSCREEN_GUIDE", "AUDIO", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public enum VideoMode {
        NORMAL(true),
        FULLSCREEN_GUIDE(false),
        AUDIO(false);
        
        private final boolean needConnectPlayer;

        VideoMode(boolean z) {
            this.needConnectPlayer = z;
        }

        public final boolean getNeedConnectPlayer() {
            return this.needConnectPlayer;
        }
    }

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {
        public String a;
        public String b;

        public b() {
            this(null, null, 3, null);
        }

        public final String a() {
            return this.a;
        }

        public final String b() {
            return this.b;
        }

        public final void c(String str) {
            this.a = str;
        }

        public final void d(String str) {
            this.b = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                return cr3.a(this.a, bVar.a) && cr3.a(this.b, bVar.b);
            }
            return false;
        }

        public int hashCode() {
            String str = this.a;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.b;
            return hashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            String str = this.a;
            String str2 = this.b;
            return "GuideParams(triggerPos=" + str + ", triggerTag=" + str2 + ")";
        }

        public b(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        public /* synthetic */ b(String str, String str2, int i, nf1 nf1Var) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends lo5.a {
        public final /* synthetic */ tu2 a;

        public c(tu2 tu2Var) {
            this.a = tu2Var;
        }

        @Override // o.lo5.a, com.snaptube.permission.PermissionHelper.a
        public void b() {
            super.b();
            this.a.invoke();
        }
    }

    /* loaded from: classes4.dex */
    public static final class d implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public d(vu2 vu2Var) {
            cr3.f(vu2Var, "function");
            this.a = vu2Var;
        }

        @Override // o.uv2
        public final mv2 a() {
            return this.a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof rd5) && (obj instanceof uv2)) {
                return cr3.a(a(), ((uv2) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }

        @Override // o.rd5
        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    public LocalPlaybackViewModel() {
        PlaybackStateCompat build = new PlaybackStateCompat.Builder().setState(0, 0L, 1.0f).build();
        this.a = build;
        this.b = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.preview.video.LocalPlaybackViewModel$playerGuide$2
            @Override // o.tu2
            public final IPlayerGuide invoke() {
                return m03.b0();
            }
        });
        cz4 cz4Var = new cz4();
        this.c = cz4Var;
        this.d = cz4Var;
        cz4 cz4Var2 = new cz4();
        this.e = cz4Var2;
        this.f = cz4Var2;
        hz4 a2 = en7.a(null);
        this.i = a2;
        this.j = mo2.b(a2);
        cr3.e(build, "defaultPlaybackState");
        hz4 a3 = en7.a(build);
        this.k = a3;
        this.l = mo2.a(a3);
        hz4 a4 = en7.a(vu0.j());
        this.m = a4;
        this.n = mo2.b(a4);
        gz4 a5 = FlowKt.a();
        this.f458o = a5;
        this.p = mo2.a(a5);
        gz4 a6 = FlowKt.a();
        this.q = a6;
        this.r = mo2.a(a6);
        this.s = new b(null, null, 3, null);
    }

    public static /* synthetic */ void I0(LocalPlaybackViewModel localPlaybackViewModel, String str, String str2, From from, boolean z, boolean z2, long j, String str3, String str4, int i, Object obj) {
        boolean z3;
        long j2;
        if ((i & 16) != 0) {
            z3 = true;
        } else {
            z3 = z2;
        }
        if ((i & 32) != 0) {
            j2 = 0;
        } else {
            j2 = j;
        }
        localPlaybackViewModel.H0(str, str2, from, z, z3, j2, str3, str4);
    }

    public static /* synthetic */ void P0(LocalPlaybackViewModel localPlaybackViewModel, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        localPlaybackViewModel.O0(str, str2);
    }

    private final IPlayerGuide n0() {
        Object value = this.b.getValue();
        cr3.e(value, "<get-playerGuide>(...)");
        return (IPlayerGuide) value;
    }

    private final HashMap v0(String str, String str2, String str3) {
        HashMap hashMap = new HashMap();
        com.snaptube.premium.preview.log.b.a.a(hashMap, Z());
        hashMap.put("trigger_tag", str);
        hashMap.put("from", str2);
        hashMap.put("trigger_pos", str3);
        return hashMap;
    }

    public final boolean A0() {
        MediaControllerCompat mediaController;
        Bundle extras;
        yb3 yb3Var = this.h;
        if (yb3Var == null || (mediaController = yb3Var.getMediaController()) == null || (extras = mediaController.getExtras()) == null || !extras.getBoolean("IS_PLAYBACK_COMPLETED")) {
            return false;
        }
        return true;
    }

    public final void B0() {
        zd0.d(it8.a(this), null, null, new LocalPlaybackViewModel$notifyShowPlaylistGuide$1(this, null), 3, null);
    }

    public final void C0() {
        yb3 yb3Var = this.h;
        if (yb3Var == null) {
            return;
        }
        yb3Var.getMetadata().j(new d(new vu2() { // from class: com.snaptube.premium.preview.video.LocalPlaybackViewModel$observeState$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((MediaMetadataCompat) obj);
                return dd8.a;
            }

            public final void invoke(@Nullable MediaMetadataCompat mediaMetadataCompat) {
                hz4 hz4Var;
                hz4 hz4Var2;
                hz4 hz4Var3;
                List o0;
                hz4 hz4Var4;
                hz4Var = LocalPlaybackViewModel.this.i;
                if (hz4Var.getValue() != null) {
                    hz4Var4 = LocalPlaybackViewModel.this.i;
                    if (!cr3.a(hz4Var4.getValue(), mediaMetadataCompat != null ? yl4.d(mediaMetadataCompat) : null)) {
                        LocalPlaybackViewModel.this.B0();
                    }
                }
                LocalPlaybackViewModel.this.L0(mediaMetadataCompat != null ? yl4.q(mediaMetadataCompat) : false);
                hz4Var2 = LocalPlaybackViewModel.this.i;
                hz4Var2.setValue(mediaMetadataCompat != null ? yl4.d(mediaMetadataCompat) : null);
                if (mediaMetadataCompat == null || !LocalPlaybackViewModel.this.t0().isEmpty()) {
                    return;
                }
                ProductionEnv.d("VideoLocalPlay", "snapshot get in meta update");
                hz4Var3 = LocalPlaybackViewModel.this.m;
                o0 = LocalPlaybackViewModel.this.o0();
                hz4Var3.setValue(si8.V(o0));
            }
        }));
        yb3Var.getPlaybackState().j(new d(new vu2() { // from class: com.snaptube.premium.preview.video.LocalPlaybackViewModel$observeState$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((PlaybackStateCompat) obj);
                return dd8.a;
            }

            public final void invoke(@Nullable PlaybackStateCompat playbackStateCompat) {
                hz4 hz4Var;
                if (playbackStateCompat != null) {
                    hz4Var = LocalPlaybackViewModel.this.k;
                    hz4Var.setValue(playbackStateCompat);
                }
            }
        }));
        yb3Var.f().j(new d(new vu2() { // from class: com.snaptube.premium.preview.video.LocalPlaybackViewModel$observeState$3
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Boolean) obj);
                return dd8.a;
            }

            public final void invoke(Boolean bool) {
                List o0;
                hz4 hz4Var;
                gz4 gz4Var;
                ProductionEnv.d("VideoLocalPlay", "snapshot get in queue update");
                o0 = LocalPlaybackViewModel.this.o0();
                hz4Var = LocalPlaybackViewModel.this.m;
                hz4Var.setValue(si8.V(o0));
                if (LocalPlaybackViewModel.this.t0().size() > o0.size()) {
                    gz4Var = LocalPlaybackViewModel.this.f458o;
                    gz4Var.b(Boolean.TRUE);
                }
            }
        }));
    }

    public final void D0(From from) {
        cr3.f(from, "from");
        if (t0().isEmpty()) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("playQueue is empty!"));
            return;
        }
        if (y0()) {
            F0(i0());
        } else {
            yb3 yb3Var = this.h;
            if (yb3Var != null) {
                yb3Var.seekTo(0L);
            }
        }
        this.s.d("click_next");
    }

    public final void E0(From from) {
        cr3.f(from, "from");
        if (t0().isEmpty()) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("playQueue is empty!"));
            return;
        }
        if (z0()) {
            F0(q0());
        } else {
            yb3 yb3Var = this.h;
            if (yb3Var != null) {
                yb3Var.seekTo(0L);
            }
        }
        this.s.d("click_previous");
    }

    public final void F0(int i) {
        String mediaId = ((MediaDescriptionCompat) t0().get(i)).getMediaId();
        if (mediaId != null) {
            yb3 yb3Var = this.h;
            dd8 dd8Var = null;
            if (yb3Var != null) {
                yb3.a.a(yb3Var, mediaId, null, 2, null);
            }
            yb3 yb3Var2 = this.h;
            if (yb3Var2 != null) {
                yb3Var2.seekTo(0L);
                dd8Var = dd8.a;
            }
            if (dd8Var != null) {
                return;
            }
        }
        Uri mediaUri = ((MediaDescriptionCompat) t0().get(i)).getMediaUri();
        if (mediaUri != null) {
            yb3 yb3Var3 = this.h;
            if (yb3Var3 != null) {
                yb3Var3.c(mediaUri);
            }
            yb3 yb3Var4 = this.h;
            if (yb3Var4 != null) {
                yb3Var4.seekTo(0L);
                dd8 dd8Var2 = dd8.a;
            }
        }
    }

    public final void G0(String str, Bundle bundle) {
        cr3.f(str, "mediaId");
        cr3.f(bundle, "bundle");
        yb3 yb3Var = this.h;
        if (yb3Var != null) {
            yb3Var.d(str, bundle);
        }
    }

    public final void H0(String str, String str2, From from, boolean z, boolean z2, long j, String str3, String str4) {
        cr3.f(str, "mediaId");
        cr3.f(str2, "triggerTag");
        cr3.f(from, "guideFrom");
        if (z) {
            this.s.d(str2);
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("EXTRA_PLAY_WHEN_READY", z2);
        bundle.putLong("play_start_position", j);
        bundle.putString("position_source", str3);
        bundle.putString("from", str4);
        G0(str, bundle);
    }

    public final void J0() {
        this.m.setValue(si8.V(o0()));
    }

    public final void K0(Activity activity, tu2 tu2Var) {
        cr3.f(activity, "activity");
        cr3.f(tu2Var, "onResult");
        com.snaptube.permission.a a2 = new a.C0382a().g(no5.e()).c(0).d(1).b(true).i("local_play").a();
        cr3.e(a2, "Builder()\n      .setPerm…OCAL_PLAY)\n      .build()");
        PermissionHelper.a.i(activity, a2, new c(tu2Var));
    }

    public final void L0(boolean z) {
        this.g = z;
    }

    public final void M0(PlaySpeed playSpeed) {
        cr3.f(playSpeed, "playSpeed");
        yb3 yb3Var = this.h;
        if (yb3Var != null) {
            yb3Var.e(playSpeed);
        }
    }

    public final void N0(VideoMode videoMode) {
        cr3.f(videoMode, "playMode");
        this.c.p(videoMode);
    }

    public final void O0(String str, String str2) {
        if (str != null) {
            this.s.c(str);
        }
        if (str2 != null) {
            this.s.d(str2);
        }
    }

    public final void Q0(Bitmap bitmap) {
        this.e.p(bitmap);
    }

    public final void V(yb3 yb3Var) {
        cr3.f(yb3Var, "playController");
        this.h = yb3Var;
        C0();
    }

    public final void W() {
        this.m.setValue(vu0.j());
    }

    public final int X() {
        int i = 0;
        for (MediaDescriptionCompat mediaDescriptionCompat : t0()) {
            if (!cr3.a(yl4.c(mediaDescriptionCompat), this.i.getValue())) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    public final MediaMetadataCompat Z() {
        LiveData metadata;
        yb3 yb3Var = this.h;
        if (yb3Var != null && (metadata = yb3Var.getMetadata()) != null) {
            return (MediaMetadataCompat) metadata.f();
        }
        return null;
    }

    public final int b0() {
        return ((PlaybackStateCompat) this.k.getValue()).getState();
    }

    public final PlaybackStateCompat d0() {
        LiveData playbackState;
        yb3 yb3Var = this.h;
        if (yb3Var != null && (playbackState = yb3Var.getPlaybackState()) != null) {
            return (PlaybackStateCompat) playbackState.f();
        }
        return null;
    }

    public final String e0() {
        LiveData metadata;
        MediaMetadataCompat mediaMetadataCompat;
        yb3 yb3Var = this.h;
        if (yb3Var != null && (metadata = yb3Var.getMetadata()) != null && (mediaMetadataCompat = (MediaMetadataCompat) metadata.f()) != null) {
            return yl4.h(mediaMetadataCompat);
        }
        return null;
    }

    public final g87 f0() {
        return this.p;
    }

    public final b g0() {
        return this.s;
    }

    public final String h0() {
        return yl4.g((MediaDescriptionCompat) t0().get(i0()));
    }

    public final int i0() {
        Integer valueOf = Integer.valueOf(X() + 1);
        if (valueOf.intValue() >= t0().size()) {
            valueOf = null;
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    public final yb3 j0() {
        return this.h;
    }

    public final dn7 k0() {
        return this.j;
    }

    public final LiveData l0() {
        yb3 yb3Var = this.h;
        if (yb3Var != null) {
            return yb3Var.getPlaybackState();
        }
        return null;
    }

    public final g87 m0() {
        return this.l;
    }

    public final List o0() {
        MediaControllerCompat mediaController;
        List<MediaSessionCompat.QueueItem> queue;
        try {
            yb3 yb3Var = this.h;
            if (yb3Var != null && (mediaController = yb3Var.getMediaController()) != null && (queue = mediaController.getQueue()) != null) {
                ArrayList arrayList = new ArrayList(wu0.t(queue, 10));
                for (MediaSessionCompat.QueueItem queueItem : queue) {
                    arrayList.add(queueItem.getDescription());
                }
                return arrayList;
            }
            return vu0.j();
        } catch (BadParcelableException unused) {
            return vu0.j();
        } catch (DeadObjectException unused2) {
            return vu0.j();
        }
    }

    public final dn7 p0() {
        return this.n;
    }

    public final int q0() {
        Integer valueOf = Integer.valueOf(X() - 1);
        if (valueOf.intValue() < 0) {
            valueOf = null;
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return t0().size() - 1;
    }

    public final boolean r0() {
        return this.g;
    }

    public final g87 s0() {
        return this.r;
    }

    public final List t0() {
        return (List) this.m.getValue();
    }

    public final LiveData u0() {
        return this.f;
    }

    public final LiveData w0() {
        return this.d;
    }

    public final void x0(PlayerGuideAdPos playerGuideAdPos, String str, String str2, Map map) {
        String h;
        Long l;
        cr3.f(playerGuideAdPos, AdFbPostKey.AD_POS);
        ProductionEnv.d("LocalPlaybackViewModel", "gotoPlayListGuide");
        MediaMetadataCompat Z = Z();
        if (Z != null && (h = yl4.h(Z)) != null) {
            IPlayerGuide n0 = n0();
            az3.a aVar = az3.a;
            PlaybackStateCompat d0 = d0();
            if (d0 != null) {
                l = Long.valueOf(d0.getPosition());
            } else {
                l = null;
            }
            Map k = aVar.k(playerGuideAdPos, h, l);
            k.put(SnaptubeAdModel.KEY_HAS_CLICK_NOTIFIED, "true");
            dd8 dd8Var = dd8.a;
            HashMap v0 = v0(this.s.b(), str, str2);
            if (map != null) {
                v0.putAll(map);
            }
            n0.h(playerGuideAdPos, k, v0);
        }
    }

    public final boolean y0() {
        if (i0() != X()) {
            return true;
        }
        return false;
    }

    public final boolean z0() {
        if (q0() != X()) {
            return true;
        }
        return false;
    }
}
