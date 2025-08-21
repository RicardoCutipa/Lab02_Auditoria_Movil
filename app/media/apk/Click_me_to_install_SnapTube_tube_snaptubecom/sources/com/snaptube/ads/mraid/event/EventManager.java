package com.snaptube.ads.mraid.event;

import android.content.Context;
import android.view.View;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.snaptube.ads.mraid.PlayableHybrid;
import com.snaptube.ads.mraid.data.ErrorEventData;
import com.snaptube.ads.mraid.download.H5ApkDownloadInfo;
import com.snaptube.extractor.pluginlib.common.QuickDownloadConfigProvider;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.b;
import o.cr3;
import o.i14;
import o.nf1;
import o.tu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 E2\u00020\u0001:\u0001EB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010-R\u001b\u00102\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010&\u001a\u0004\b%\u00101R\u001b\u00105\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010&\u001a\u0004\b+\u00104R\u001b\u00109\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u0010&\u001a\u0004\b7\u00108R\u001b\u0010=\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010&\u001a\u0004\b;\u0010<R\u001b\u0010A\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010&\u001a\u0004\b?\u0010@R\u001b\u0010D\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010&\u001a\u0004\b0\u0010C¨\u0006F"}, d2 = {"Lcom/snaptube/ads/mraid/event/EventManager;", "Lcom/snaptube/ads/mraid/event/IMraidEvent;", "<init>", "()V", "Lcom/snaptube/ads/mraid/PlayableHybrid;", "playableHybrid", "Lo/dd8;", "registerEvent", "(Lcom/snaptube/ads/mraid/PlayableHybrid;)V", "unregisterEvent", "onReady", "", "width", "height", "onSizeChange", "(II)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onExposureChange", "(Landroid/view/View;)V", "", RemoteConfigConstants$ResponseFieldKey.STATE, "onStateChange", "(Ljava/lang/String;)V", "Lcom/snaptube/ads/mraid/download/H5ApkDownloadInfo;", "h5ApkDownloadInfo", "onDownload", "(Lcom/snaptube/ads/mraid/download/H5ApkDownloadInfo;)V", "pkgName", "status", "onInstall", "(Ljava/lang/String;I)V", "action", "errMsg", "onError", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/snaptube/ads/mraid/event/ReadyEvent;", "a", "Lo/i14;", f.c, "()Lcom/snaptube/ads/mraid/event/ReadyEvent;", "readyEvent", "Lcom/snaptube/ads/mraid/event/ExposureChangeEvent;", "b", "d", "()Lcom/snaptube/ads/mraid/event/ExposureChangeEvent;", "exposureChangeEvent", "Lcom/snaptube/ads/mraid/event/AudioVolumeChangeEvent;", c.a, "()Lcom/snaptube/ads/mraid/event/AudioVolumeChangeEvent;", "audioVolumeChangeEvent", "Lcom/snaptube/ads/mraid/event/DownloadEvent;", "()Lcom/snaptube/ads/mraid/event/DownloadEvent;", "downloadEvent", "Lcom/snaptube/ads/mraid/event/InstallEvent;", "e", "()Lcom/snaptube/ads/mraid/event/InstallEvent;", "installEvent", "Lcom/snaptube/ads/mraid/event/SizeChangeEvent;", "g", "()Lcom/snaptube/ads/mraid/event/SizeChangeEvent;", "sizeChangeEvent", "Lcom/snaptube/ads/mraid/event/StateChangeEvent;", h.a, "()Lcom/snaptube/ads/mraid/event/StateChangeEvent;", "stateChangeEvent", "Lcom/snaptube/ads/mraid/event/ErrorEvent;", "()Lcom/snaptube/ads/mraid/event/ErrorEvent;", "errorEvent", "Companion", "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class EventManager implements IMraidEvent {
    @NotNull
    public static final Companion Companion = new Companion(null);
    public static final i14 i = b.a(LazyThreadSafetyMode.SYNCHRONIZED, new tu2() { // from class: com.snaptube.ads.mraid.event.EventManager$Companion$instance$2
        @Override // o.tu2
        @NotNull
        public final EventManager invoke() {
            return new EventManager(null);
        }
    });
    public final i14 a;
    public final i14 b;
    public final i14 c;
    public final i14 d;
    public final i14 e;
    public final i14 f;
    public final i14 g;
    public final i14 h;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/snaptube/ads/mraid/event/EventManager$Companion;", "", "<init>", "()V", "Lcom/snaptube/ads/mraid/event/EventManager;", "instance$delegate", "Lo/i14;", QuickDownloadConfigProvider.METHOD_GET_INSTANCE, "()Lcom/snaptube/ads/mraid/event/EventManager;", "instance", "ads_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes3.dex */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final EventManager getInstance() {
            return (EventManager) EventManager.i.getValue();
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    public /* synthetic */ EventManager(nf1 nf1Var) {
        this();
    }

    public final AudioVolumeChangeEvent a() {
        return (AudioVolumeChangeEvent) this.c.getValue();
    }

    public final DownloadEvent b() {
        return (DownloadEvent) this.d.getValue();
    }

    public final ErrorEvent c() {
        return (ErrorEvent) this.h.getValue();
    }

    public final ExposureChangeEvent d() {
        return (ExposureChangeEvent) this.b.getValue();
    }

    public final InstallEvent e() {
        return (InstallEvent) this.e.getValue();
    }

    public final ReadyEvent f() {
        return (ReadyEvent) this.a.getValue();
    }

    public final SizeChangeEvent g() {
        return (SizeChangeEvent) this.f.getValue();
    }

    public final StateChangeEvent h() {
        return (StateChangeEvent) this.g.getValue();
    }

    @Override // com.snaptube.ads.mraid.event.IMraidEvent
    public void onDownload(@NotNull H5ApkDownloadInfo h5ApkDownloadInfo) {
        cr3.f(h5ApkDownloadInfo, "h5ApkDownloadInfo");
        b().onDownloadEvent(h5ApkDownloadInfo);
    }

    @Override // com.snaptube.ads.mraid.event.IMraidEvent
    public void onError(@NotNull String str, @NotNull String str2) {
        cr3.f(str, "action");
        cr3.f(str2, "errMsg");
        c().onErrorEvent(new ErrorEventData(str, str2));
    }

    @Override // com.snaptube.ads.mraid.event.IMraidEvent
    public void onExposureChange(@NotNull View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        d().onExposureChangeEvent(view);
    }

    @Override // com.snaptube.ads.mraid.event.IMraidEvent
    public void onInstall(@NotNull String str, int i2) {
        cr3.f(str, "pkgName");
        e().onInstallStatusChange(str, i2);
    }

    @Override // com.snaptube.ads.mraid.event.IMraidEvent
    public void onReady() {
        f().onReady();
    }

    @Override // com.snaptube.ads.mraid.event.IMraidEvent
    public void onSizeChange(int i2, int i3) {
        g().onSizeChanged(i2, i3);
    }

    @Override // com.snaptube.ads.mraid.event.IMraidEvent
    public void onStateChange(@NotNull String str) {
        cr3.f(str, RemoteConfigConstants$ResponseFieldKey.STATE);
        h().onStateChange(str);
    }

    public final void registerEvent(@NotNull PlayableHybrid playableHybrid) {
        cr3.f(playableHybrid, "playableHybrid");
        playableHybrid.registerEvent(f());
        playableHybrid.registerEvent(d());
        playableHybrid.registerEvent(a());
        playableHybrid.registerEvent(b());
        playableHybrid.registerEvent(e());
        playableHybrid.registerEvent(g());
        playableHybrid.registerEvent(h());
        playableHybrid.registerEvent(c());
        Context context = playableHybrid.getWebView().getContext();
        cr3.e(context, "playableHybrid.webView.context");
        playableHybrid.registerEvent(new ShakeItOffEvent(context));
    }

    public final void unregisterEvent(@Nullable PlayableHybrid playableHybrid) {
    }

    public EventManager() {
        this.a = b.b(new tu2() { // from class: com.snaptube.ads.mraid.event.EventManager$readyEvent$2
            @Override // o.tu2
            @NotNull
            public final ReadyEvent invoke() {
                return new ReadyEvent();
            }
        });
        this.b = b.b(new tu2() { // from class: com.snaptube.ads.mraid.event.EventManager$exposureChangeEvent$2
            @Override // o.tu2
            @NotNull
            public final ExposureChangeEvent invoke() {
                return new ExposureChangeEvent();
            }
        });
        this.c = b.b(new tu2() { // from class: com.snaptube.ads.mraid.event.EventManager$audioVolumeChangeEvent$2
            @Override // o.tu2
            @NotNull
            public final AudioVolumeChangeEvent invoke() {
                return new AudioVolumeChangeEvent();
            }
        });
        this.d = b.b(new tu2() { // from class: com.snaptube.ads.mraid.event.EventManager$downloadEvent$2
            @Override // o.tu2
            @NotNull
            public final DownloadEvent invoke() {
                return new DownloadEvent();
            }
        });
        this.e = b.b(new tu2() { // from class: com.snaptube.ads.mraid.event.EventManager$installEvent$2
            @Override // o.tu2
            @NotNull
            public final InstallEvent invoke() {
                return new InstallEvent();
            }
        });
        this.f = b.b(new tu2() { // from class: com.snaptube.ads.mraid.event.EventManager$sizeChangeEvent$2
            @Override // o.tu2
            @NotNull
            public final SizeChangeEvent invoke() {
                return new SizeChangeEvent();
            }
        });
        this.g = b.b(new tu2() { // from class: com.snaptube.ads.mraid.event.EventManager$stateChangeEvent$2
            @Override // o.tu2
            @NotNull
            public final StateChangeEvent invoke() {
                return new StateChangeEvent();
            }
        });
        this.h = b.b(new tu2() { // from class: com.snaptube.ads.mraid.event.EventManager$errorEvent$2
            @Override // o.tu2
            @NotNull
            public final ErrorEvent invoke() {
                return new ErrorEvent();
            }
        });
    }
}
