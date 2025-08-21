package o;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.dataadapter.youtube.BaseYoutubeDataAdapter;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.exoplayer.log.PlayLogAction;
import com.snaptube.exoplayer.log.PlayTimeCollector;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.utils.MediaUtil;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.system.ScreenStatusManager;
import com.snaptube.premium.utils.WindowPlayUtils;
import com.snaptube.util.ProductionEnv;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
/* loaded from: classes3.dex */
public class zt5 {
    public static int h;
    public static int i;
    @Inject
    zf3 a;
    @Inject
    ff3 b;
    public Context c;
    public pe3 d;
    public VideoPlayInfo e;
    public qr5 f;
    public final ScreenStatusManager.a g = new a();

    /* loaded from: classes3.dex */
    public class a implements ScreenStatusManager.a {
        public a() {
        }

        @Override // com.snaptube.premium.system.ScreenStatusManager.a
        public void a() {
            if (zt5.this.e != null) {
                zt5.this.e.getPlayTimeCollector().C(PlayTimeCollector.Status.SCREEN_ON);
            }
        }

        @Override // com.snaptube.premium.system.ScreenStatusManager.a
        public void b() {
            if (zt5.this.e != null) {
                zt5.this.e.getPlayTimeCollector().C(PlayTimeCollector.Status.SCREEN_OFF);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements w3 {
        public b() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Integer num) {
            ProductionEnv.debugLog("PlayerEventLogger", "logUnTrackInfo count: " + num);
        }
    }

    /* loaded from: classes3.dex */
    public class c implements w3 {
        public c() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
        }
    }

    /* loaded from: classes3.dex */
    public class d implements pu2 {
        public d() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public rx.c call(Boolean bool) {
            return zt5.this.F();
        }
    }

    /* loaded from: classes3.dex */
    public class e implements pu2 {
        public e() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public rx.c call(List list) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                zt5.this.O((VideoPlayInfo) it2.next());
            }
            return zt5.this.f.o();
        }
    }

    /* loaded from: classes3.dex */
    public class f implements w3 {
        public f() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Long l) {
            ProductionEnv.debugLog("PlayerEventLogger", "insertItemAsync result: " + l);
        }
    }

    /* loaded from: classes3.dex */
    public class g implements w3 {
        public g() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
        }
    }

    /* loaded from: classes3.dex */
    public interface h {
        void A0(zt5 zt5Var);
    }

    public zt5(Context context, pe3 pe3Var) {
        ((h) fb1.a(context.getApplicationContext())).A0(this);
        this.c = context;
        this.d = pe3Var;
        this.f = qr5.v(context);
    }

    public static void j(nf3 nf3Var, VideoDetailInfo videoDetailInfo) {
        if (videoDetailInfo == null) {
            return;
        }
        nf3 property = nf3Var.setProperty("content_id", videoDetailInfo.b).setProperty("snap_list_id", videoDetailInfo.c).setProperty("creator_id", videoDetailInfo.f).setProperty("category", videoDetailInfo.i).setProperty("editor", videoDetailInfo.k).setProperty("content_url", videoDetailInfo.n);
        zo8 zo8Var = zo8.a;
        property.setProperty("position_source", zo8Var.b(videoDetailInfo.g)).setProperty("server_tag", videoDetailInfo.h).setProperty("title", videoDetailInfo.l).setProperty("refer_url", videoDetailInfo.O).setProperty("query", videoDetailInfo.P).setProperty("query_from", videoDetailInfo.Q).setProperty("card_pos", videoDetailInfo.T).setProperty("video_collection_style", zo8Var.f(videoDetailInfo.R)).setProperty(BaseYoutubeDataAdapter.YTB_PLAYLIST_ID, zo8Var.g(videoDetailInfo.R)).setProperty(BaseYoutubeDataAdapter.YTB_PLAYLIST, videoDetailInfo.S).setProperty("width", Integer.valueOf(videoDetailInfo.w)).setProperty("height", Integer.valueOf(videoDetailInfo.x)).setProperty("video_standard", q(videoDetailInfo.w, videoDetailInfo.x)).addAllProperties(videoDetailInfo.r);
        if (videoDetailInfo.b() != null) {
            for (Map.Entry entry : videoDetailInfo.b().entrySet()) {
                nf3Var.setProperty((String) entry.getKey(), entry.getValue());
            }
        }
        ProductionEnv.debugLog("VideoPlayLogger", "action = " + nf3Var.getAction() + ", pos = " + nf3Var.getPropertyMap().get("position_source"));
    }

    public static String q(int i2, int i3) {
        if (i2 != 0 && i3 != 0) {
            float f2 = i2 / i3;
            if (f2 >= 1.7777778f) {
                return "≥16:9";
            }
            if (f2 < 1.7777778f && f2 > 0.75f) {
                return "3:4~16:9";
            }
            return "≤3:4";
        }
        return "";
    }

    public void A(boolean z, String str, String str2, boolean z2) {
        String str3;
        if (z) {
            str3 = "local_playback.play_video";
        } else {
            str3 = "local_playback.play_audio";
        }
        nf3 n = n(str3);
        zo8 zo8Var = zo8.a;
        nf3 property = n.setProperty("position_source", zo8Var.b(str2)).setProperty("player_info", "play_with_external_local_player").setProperty("local_player_package_name", str);
        property.setProperty("is_trigger_guide", Boolean.valueOf(z2));
        VideoPlayInfo videoPlayInfo = this.e;
        if (videoPlayInfo != null) {
            property.setProperty("video_collection_style", zo8Var.f(videoPlayInfo.videoUrl)).setProperty(BaseYoutubeDataAdapter.YTB_PLAYLIST_ID, zo8Var.g(this.e.videoUrl));
        }
        g(property);
        h(property);
        this.a.g(property);
        ProductionEnv.debugLog("VideoPlayLogger", "action = " + property.getAction() + ", pos = " + property.getPropertyMap().get("position_source"));
    }

    public void B() {
        if (this.e != null && t()) {
            z();
            this.e.hasLogEnd = true;
        }
    }

    public void C(long j) {
        VideoPlayInfo videoPlayInfo = this.e;
        if (videoPlayInfo != null && !videoPlayInfo.hasLogStart) {
            pe3 pe3Var = this.d;
            if (pe3Var instanceof zu5) {
                uu5.D(this.c);
            } else if (pe3Var.g()) {
                uu5.y(this.c);
            }
            VideoPlayInfo videoPlayInfo2 = this.e;
            videoPlayInfo2.hasLogStart = true;
            videoPlayInfo2.bufferDuration = l();
            if (t()) {
                y();
                return;
            }
            this.e.getPlayTimeCollector().C(PlayTimeCollector.Status.START);
            nf3 property = n(PlayLogAction.START.getActionString(this.e.isAudio())).setProperty("event_url", this.e.videoUrl).setProperty("is_sys_float_windows_play_auth", Boolean.valueOf(r())).setProperty("is_app_float_windows_play_auth", Boolean.valueOf(o()));
            VideoPlayInfo videoPlayInfo3 = this.e;
            nf3 property2 = property.setProperty("is_preload_quality_used", Boolean.valueOf(TextUtils.equals(videoPlayInfo3.quality, videoPlayInfo3.preloadQuality))).setProperty("buffer_duration_num", Long.valueOf(l())).setProperty("position_source", zo8.a.b(this.e.pos)).setProperty("is_downloading", Boolean.valueOf(this.e.isDownloadingWhenStart)).setProperty(GuardianManager.COUNT, Integer.valueOf(this.e.retryTime));
            VideoDetailInfo videoDetailInfo = this.e.videoDetailInfo;
            if (videoDetailInfo != null && videoDetailInfo.B0 != 0) {
                property2.setProperty("request_click_duration", Long.valueOf(SystemClock.elapsedRealtime() - this.e.videoDetailInfo.B0));
            }
            VideoDetailInfo videoDetailInfo2 = this.e.videoDetailInfo;
            if (videoDetailInfo2 != null) {
                property2.setProperty("query_from", videoDetailInfo2.Q);
            }
            ProductionEnv.debugLog("VideoPlayLogger", "action = " + property2.getAction() + ", pos = " + property2.getPropertyMap().get("position_source"));
            pe3 pe3Var2 = this.d;
            if (pe3Var2 instanceof zu5) {
                property2.setProperty("player_init_mode", String.valueOf(pe3Var2.r()));
            }
            j(property2, this.e.videoDetailInfo);
            if (j != -1) {
                property2.setProperty("elapsed", Long.valueOf(SystemClock.elapsedRealtime() - j));
            }
            this.a.g(property2);
            if (ProductionEnv.isLoggable()) {
                ProductionEnv.v("PreLoad", "start (" + this.e.videoUrl + "[" + this.e.quality + "]) cost [" + (SystemClock.elapsedRealtime() - this.e.startPlayTime) + "] ms");
            }
        }
    }

    public void D() {
        long j;
        VideoPlayInfo videoPlayInfo = this.e;
        if (videoPlayInfo != null && !videoPlayInfo.hasLogStop && !videoPlayInfo.hasLogError) {
            ProductionEnv.d("PlayerEventLogger", "BackgroundTime:(s) " + (((float) this.e.backgroundPlayedTime) / 1000.0f));
            this.e.hasLogStop = true;
            M(null, false);
            L();
            if (t()) {
                if (!this.e.hasLogEnd) {
                    z();
                    return;
                }
                return;
            }
            this.e.getPlayTimeCollector().C(PlayTimeCollector.Status.STOP);
            pe3 pe3Var = this.d;
            if (pe3Var != null) {
                j = Math.max(0L, pe3Var.getDuration());
            } else {
                j = 0;
            }
            nf3 property = n(PlayLogAction.STOP.getActionString(this.e.isAudio())).setProperty("is_sys_float_windows_play_auth", Boolean.valueOf(r())).setProperty("is_app_float_windows_play_auth", Boolean.valueOf(o())).setProperty("float_windows_play_duration", Long.valueOf(this.e.getWindowPlayDuration())).setProperty("front_duration", Long.valueOf(this.e.getFrontPlayDuration())).setProperty("background_played_time", Float.valueOf(((float) this.e.backgroundPlayedTime) / 1000.0f)).setProperty("background_duration", Long.valueOf(this.e.getAudioPlayDuration())).setProperty("event_url", this.e.videoUrl).setProperty("video_duration", Long.valueOf(j / 1000)).setProperty("seek_times", Integer.valueOf(this.e.seekTimes)).setProperty("played_time", Long.valueOf(this.e.hasPlayedTime / 1000)).setProperty("buffer_duration_num", Long.valueOf(this.e.bufferDuration)).setProperty("stay_duration_num", Long.valueOf(m())).setProperty("play_position", Long.valueOf(p(this.d, this.e) / 1000)).setProperty("has_start_video", Boolean.valueOf(this.e.hasLogStart)).setProperty("position_source", zo8.a.b(this.e.pos)).setProperty("position", 2).setProperty("is_have_captions_available", Boolean.valueOf(this.e.isCaptionAvailable())).setProperty("is_have_caption", Boolean.valueOf(this.e.isHadCaptionUsed())).setProperty(GuardianManager.COUNT, Integer.valueOf(this.e.retryTime));
            i(property);
            VideoDetailInfo videoDetailInfo = this.e.videoDetailInfo;
            if (videoDetailInfo != null && videoDetailInfo.B0 != 0) {
                property.setProperty("request_click_duration", Long.valueOf(SystemClock.elapsedRealtime() - this.e.videoDetailInfo.B0));
            }
            ProductionEnv.debugLog("VideoPlayLogger", "action = " + property.getAction() + ", pos = " + property.getPropertyMap().get("position_source"));
            pe3 pe3Var2 = this.d;
            if (pe3Var2 instanceof zu5) {
                property.setProperty("player_init_mode", String.valueOf(pe3Var2.r()));
            }
            this.e.updateReportInfoForEnd(property);
            j(property, this.e.videoDetailInfo);
            if (!TextUtils.isEmpty(this.e.getEventStack())) {
                property.setProperty(SiteExtractLog.INFO_EXCEPTION_STACK, this.e.getEventStack());
            }
            property.b(this.b.a(this.e.videoUrl));
            this.a.g(property);
            if (ProductionEnv.isLoggable()) {
                ProductionEnv.v("PlayerEventLogger", "blockInfo:" + this.e.getBlockInfo());
            }
        }
    }

    public void E() {
        if (this.d != null && this.e != null) {
            if (t()) {
                A(!this.e.isAudio(), "", this.e.getReportParams().getString("position_source"), false);
                return;
            }
            this.e.getPlayTimeCollector().C(PlayTimeCollector.Status.PLAY);
            if (this.d.g()) {
                h++;
                this.e.playerName = this.d.Q();
                s(this.e);
            }
            nf3 property = n(PlayLogAction.PLAY.getActionString(this.e.isAudio())).setProperty("event_url", this.e.videoUrl).setProperty("is_sys_float_windows_play_auth", Boolean.valueOf(r())).setProperty("is_app_float_windows_play_auth", Boolean.valueOf(o())).setProperty("video_guide_use", null).setProperty(GuardianManager.COUNT, Integer.valueOf(this.e.retryTime)).setProperty("setting_config", "music_background_playlist_bubble_auth:" + no5.f());
            VideoDetailInfo videoDetailInfo = this.e.videoDetailInfo;
            if (videoDetailInfo != null && videoDetailInfo.B0 != 0) {
                property.setProperty("request_click_duration", Long.valueOf(SystemClock.elapsedRealtime() - this.e.videoDetailInfo.B0));
            }
            VideoDetailInfo videoDetailInfo2 = this.e.videoDetailInfo;
            if (videoDetailInfo2 != null) {
                property.setProperty("query_from", videoDetailInfo2.Q);
            }
            if (this.e != null) {
                o18.i(new Runnable() { // from class: o.yt5
                    @Override // java.lang.Runnable
                    public final void run() {
                        zt5.this.v();
                    }
                });
                j(property, this.e.videoDetailInfo);
            }
            this.a.g(property);
        }
    }

    public final rx.c F() {
        return this.f.U().F(new e());
    }

    public void G(int i2, String str) {
        VideoPlayInfo videoPlayInfo = this.e;
        if (videoPlayInfo != null && !videoPlayInfo.hasLogStop && !t() && this.d != null) {
            this.e.hasLogError = true;
            M(str, true);
            this.e.getPlayTimeCollector().C(PlayTimeCollector.Status.ERROR);
            VideoPlayInfo videoPlayInfo2 = this.e;
            long j = videoPlayInfo2.hasPlayedTime;
            long currentPosition = this.d.getCurrentPosition();
            VideoPlayInfo videoPlayInfo3 = this.e;
            videoPlayInfo2.hasPlayedTime = j + (currentPosition - videoPlayInfo3.lastSoughtPosition);
            nf3 property = n(PlayLogAction.ERROR.getActionString(videoPlayInfo3.isAudio())).setProperty("event_url", this.e.videoUrl);
            if (str == null) {
                str = "";
            }
            nf3 property2 = property.setProperty("error", str).setProperty("error_no", String.valueOf(i2)).setProperty("is_background", Boolean.valueOf(ur5.d())).setProperty("background_played_time", Long.valueOf(this.e.backgroundPlayedTime / 1000)).setProperty("video_duration", Long.valueOf(this.d.getDuration() / 1000)).setProperty("playback_state", Integer.valueOf(this.d.getPlaybackState())).setProperty("play_position", Long.valueOf(p(this.d, this.e) / 1000)).setProperty("position_source", zo8.a.b(this.e.pos)).setProperty("played_time", Long.valueOf(this.e.hasPlayedTime / 1000)).setProperty(GuardianManager.COUNT, Integer.valueOf(this.e.retryTime));
            VideoDetailInfo videoDetailInfo = this.e.videoDetailInfo;
            if (videoDetailInfo != null && videoDetailInfo.B0 != 0) {
                property2.setProperty("request_click_duration", Long.valueOf(SystemClock.elapsedRealtime() - this.e.videoDetailInfo.B0));
            }
            if (!TextUtils.isEmpty(this.e.getEventStack())) {
                property2.setProperty(SiteExtractLog.INFO_EXCEPTION_STACK, this.e.getEventStack());
            }
            this.e.updateReportInfoForEnd(property2);
            j(property2, this.e.videoDetailInfo);
            this.a.g(property2);
        }
    }

    public void H(boolean z, int i2) {
        PlayTimeCollector.Status status;
        if (z && i2 == 3) {
            I();
        } else {
            J();
        }
        VideoPlayInfo videoPlayInfo = this.e;
        if (videoPlayInfo == null) {
            return;
        }
        if (i2 == 3) {
            if (z) {
                status = PlayTimeCollector.Status.RESUME;
            } else {
                status = PlayTimeCollector.Status.PAUSE;
            }
            videoPlayInfo.getPlayTimeCollector().C(status);
        } else if (i2 == 2) {
            videoPlayInfo.getPlayTimeCollector().C(PlayTimeCollector.Status.BUFFERING);
        } else {
            videoPlayInfo.getPlayTimeCollector().C(PlayTimeCollector.Status.NONE);
        }
    }

    public final void I() {
        VideoPlayInfo videoPlayInfo = this.e;
        if (videoPlayInfo != null) {
            videoPlayInfo.isPlaying = true;
            if (ur5.d()) {
                this.e.setBackgroundPlayedStartCalculateTimeWithCurrentTime();
            }
        }
    }

    public final void J() {
        L();
    }

    public final void L() {
        VideoPlayInfo videoPlayInfo = this.e;
        if (videoPlayInfo != null) {
            videoPlayInfo.isPlaying = false;
            if (ur5.d()) {
                this.e.updateBackgroundPlayTime();
            }
        }
    }

    public final void M(String str, boolean z) {
        pe3 pe3Var = this.d;
        if (pe3Var != null && pe3Var.g()) {
            int i2 = i + 1;
            i = i2;
            if (i2 != h) {
                String str2 = "hasError:" + z + " errorStr:" + str + " logPlayTimes:" + h + " logEndTimes:" + i + " videoPlayInfo:" + this.e;
                if (ProductionEnv.isLoggable()) {
                    ProductionEnv.v("PlayerEventLogger", "recordEndTimes:" + str2);
                }
                h = 0;
                i = 0;
            }
            this.f.Y(this.e).F(new d()).s0(new b(), new c());
        }
    }

    public void N(VideoPlayInfo videoPlayInfo) {
        if (videoPlayInfo == null) {
            VideoPlayInfo videoPlayInfo2 = this.e;
            if (videoPlayInfo2 != null) {
                ur5.g(videoPlayInfo2);
                ScreenStatusManager.d(this.g);
            }
        } else {
            ur5.b(videoPlayInfo);
            ScreenStatusManager.b(this.g);
        }
        this.e = videoPlayInfo;
    }

    public final void O(VideoPlayInfo videoPlayInfo) {
        if (!videoPlayInfo.hasLogStop && !videoPlayInfo.hasLogError && !t()) {
            videoPlayInfo.hasLogStop = true;
            nf3 property = new ReportPropertyBuilder().setEventName("VideoPlay").setProperty("action", PlayLogAction.STOP.getActionString(videoPlayInfo.isAudio())).setProperty("is_sys_float_windows_play_auth", Boolean.valueOf(r())).setProperty("is_app_float_windows_play_auth", Boolean.valueOf(o())).setProperty("player_style", String.valueOf(videoPlayInfo.screenMode)).setProperty("player_info", videoPlayInfo.playerName).setProperty("content_url", videoPlayInfo.videoUrl);
            zo8 zo8Var = zo8.a;
            nf3 property2 = property.setProperty("position_source", zo8Var.b(videoPlayInfo.pos)).setProperty("play_position", -2).setProperty("position", 1);
            VideoDetailInfo videoDetailInfo = videoPlayInfo.videoDetailInfo;
            if (videoDetailInfo != null) {
                property2.setProperty("refer_url", videoDetailInfo.O).setProperty("query", videoPlayInfo.videoDetailInfo.P).setProperty("query_from", videoPlayInfo.videoDetailInfo.Q).setProperty("video_collection_style", zo8Var.f(videoPlayInfo.videoDetailInfo.R)).setProperty(BaseYoutubeDataAdapter.YTB_PLAYLIST_ID, zo8Var.g(videoPlayInfo.videoDetailInfo.R)).setProperty(BaseYoutubeDataAdapter.YTB_PLAYLIST, videoPlayInfo.videoDetailInfo.S).setProperty("card_pos", videoPlayInfo.videoDetailInfo.T);
                if (videoPlayInfo.videoDetailInfo.b() != null) {
                    for (Map.Entry entry : videoPlayInfo.videoDetailInfo.b().entrySet()) {
                        property2.setProperty((String) entry.getKey(), entry.getValue());
                    }
                }
            }
            ProductionEnv.debugLog("VideoPlayLogger", "action = " + property2.getAction() + ", pos = " + property2.getPropertyMap().get("position_source"));
            this.a.g(property2);
            if (ProductionEnv.isLoggable()) {
                ProductionEnv.v("PlayerEventLogger", "logUnTrackVideo:" + property2.build());
            }
        }
    }

    public final nf3 f(String str) {
        nf3 action = ReportPropertyBuilder.e().setEventName("VideoPlay").setAction(str);
        g(action);
        h(action);
        return action;
    }

    public final void g(nf3 nf3Var) {
        String str;
        nf3Var.setProperty("is_installed_larkplayer", Boolean.valueOf(zo8.h(this.c)));
        VideoPlayInfo videoPlayInfo = this.e;
        if (videoPlayInfo != null) {
            if (!TextUtils.isEmpty(videoPlayInfo.downloadUrl)) {
                str = this.e.downloadUrl;
            } else {
                str = this.e.videoUrl;
            }
            nf3Var.setProperty("content_url", str);
            if (!TextUtils.isEmpty(this.e.pos)) {
                nf3Var.setProperty("position_source", this.e.pos);
            }
            nf3Var.setProperty("is_snaptube_downloaded", Boolean.valueOf(!TextUtils.isEmpty(this.e.downloadUrl)));
            nf3Var.setProperty("file_plan_project", zo8.d(this.e.getFilePath()));
            VideoDetailInfo videoDetailInfo = this.e.videoDetailInfo;
            if (videoDetailInfo != null) {
                nf3Var.setProperty("title", videoDetailInfo.l);
                nf3Var.setProperty("content_id", this.e.videoDetailInfo.b);
            }
        }
    }

    public final void h(nf3 nf3Var) {
        Bundle reportParams;
        VideoPlayInfo videoPlayInfo = this.e;
        if (videoPlayInfo != null && videoPlayInfo.getReportParams() != null && (reportParams = this.e.getReportParams()) != null) {
            for (String str : reportParams.keySet()) {
                nf3Var.setProperty(str, reportParams.get(str));
            }
        }
    }

    public final void i(nf3 nf3Var) {
        nf3Var.setProperty("lock_screen_played_time", Float.valueOf(((float) this.e.getPlayTimeCollector().f()) / 1000.0f)).setProperty("music_background_playlist_played_time", Float.valueOf(((float) this.e.getPlayTimeCollector().e()) / 1000.0f)).setProperty("app_background_played_time", Float.valueOf(((float) this.e.getPlayTimeCollector().c()) / 1000.0f)).setProperty("cache_elapsed", Float.valueOf(((float) this.e.getPlayTimeCollector().d()) / 1000.0f));
    }

    public final String k() {
        return String.valueOf(um1.a(SystemClock.elapsedRealtime() - this.e.startPlayTime));
    }

    public final long l() {
        return SystemClock.elapsedRealtime() - this.e.startPlayTime;
    }

    public final long m() {
        return (SystemClock.elapsedRealtime() - this.e.startPlayTime) / 1000;
    }

    public final nf3 n(String str) {
        String str2;
        String str3;
        nf3 action = new ReportPropertyBuilder().setEventName("VideoPlay").setAction(str);
        pe3 pe3Var = this.d;
        if (pe3Var != null) {
            action.setProperty("player_info", pe3Var.Q());
            action.setProperty("playback_quality", Integer.valueOf(this.d.V()));
        }
        VideoPlayInfo videoPlayInfo = this.e;
        if (videoPlayInfo != null) {
            zo8 zo8Var = zo8.a;
            action.setProperty("video_collection_style", zo8Var.f(videoPlayInfo.videoUrl)).setProperty(BaseYoutubeDataAdapter.YTB_PLAYLIST_ID, zo8Var.g(this.e.videoUrl));
            if (!TextUtils.isEmpty(this.e.quality)) {
                action.setProperty(Format.Fields.QUALITY, this.e.quality);
            }
            if (!TextUtils.isEmpty(this.e.preloadQuality)) {
                action.setProperty("preload_quality", this.e.preloadQuality);
            }
            if (hb9.o(this.e.videoUrl)) {
                str2 = "shorts_video";
            } else {
                str2 = "non_shorts_video";
            }
            action.setProperty("ytb_content_type", str2);
            action.setProperty("prebuffered_size", Long.valueOf(this.e.prebufferedSize));
            action.setProperty("is_url_preresolved", Boolean.valueOf(this.e.hasPreresolvedUrl));
            action.setProperty("has_buffered_target_size", Boolean.valueOf(this.e.hasBufferedTargetSize));
            action.setProperty("content_length", Long.valueOf(this.e.contentLength));
            if (this.e.playMode == 0) {
                str3 = "AUTO_PLAY";
            } else {
                str3 = "MANUAL_PLAY";
            }
            action.setProperty("play_mode", str3);
            action.setProperty("player_style", String.valueOf(this.e.screenMode));
        }
        return action;
    }

    public final boolean o() {
        try {
            int i2 = WindowPlayUtils.a;
            return ((Boolean) ze6.d(WindowPlayUtils.class, "getUserSwitch", new Object[0])).booleanValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public final long p(pe3 pe3Var, VideoPlayInfo videoPlayInfo) {
        long a2;
        VideoDetailInfo videoDetailInfo = videoPlayInfo.videoDetailInfo;
        if (videoDetailInfo == null) {
            a2 = pe3Var.getDuration();
        } else {
            a2 = videoDetailInfo.a();
        }
        if (pe3Var.getCurrentPosition() <= a2) {
            return pe3Var.getCurrentPosition();
        }
        return a2;
    }

    public final boolean r() {
        try {
            int i2 = WindowPlayUtils.a;
            return ((Boolean) ze6.d(WindowPlayUtils.class, "hasWindowPlayPermission", new Object[0])).booleanValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public final void s(VideoPlayInfo videoPlayInfo) {
        if (videoPlayInfo != null && videoPlayInfo.isAudio()) {
            return;
        }
        this.f.x(videoPlayInfo).s0(new f(), new g());
    }

    public boolean t() {
        String str;
        VideoPlayInfo videoPlayInfo = this.e;
        if (videoPlayInfo == null) {
            str = "";
        } else {
            str = videoPlayInfo.fileUrl;
        }
        if (str != null && (str.startsWith("/") || str.startsWith("content://"))) {
            return true;
        }
        return false;
    }

    public final boolean u(VideoPlayInfo videoPlayInfo, Context context) {
        String filePath = videoPlayInfo.getFilePath();
        if (filePath.startsWith("content://")) {
            return ws4.i(ws4.c(context.getContentResolver(), Uri.parse(filePath)));
        }
        return MediaUtil.n(di2.C(filePath));
    }

    public final /* synthetic */ void v() {
        VideoPlayInfo videoPlayInfo = this.e;
        if (videoPlayInfo != null) {
            this.b.b(videoPlayInfo.videoUrl);
        }
    }

    public void w(long j) {
        VideoPlayInfo videoPlayInfo = this.e;
        if (videoPlayInfo == null) {
            return;
        }
        nf3 property = n(PlayLogAction.FINISH_EXTRACT.getActionString(videoPlayInfo.isAudio())).setProperty("position_source", this.e.pos).setProperty("duration_str", k()).setProperty(GuardianManager.COUNT, Integer.valueOf(this.e.retryTime));
        VideoDetailInfo videoDetailInfo = this.e.videoDetailInfo;
        if (videoDetailInfo != null && videoDetailInfo.B0 != 0) {
            property.setProperty("request_click_duration", Long.valueOf(SystemClock.elapsedRealtime() - this.e.videoDetailInfo.B0));
        }
        if (j != -1) {
            property.setProperty("elapsed", Long.valueOf(SystemClock.elapsedRealtime() - j));
        }
        j(property, this.e.videoDetailInfo);
        this.a.g(property);
    }

    public void x(int i2, String str) {
        VideoPlayInfo videoPlayInfo = this.e;
        if (videoPlayInfo != null && !videoPlayInfo.hasLogStop) {
            videoPlayInfo.hasLogError = true;
            nf3 action = ReportPropertyBuilder.e().setEventName("VideoPlay").setAction("local_playback.error");
            if (str == null) {
                str = "";
            }
            nf3 property = action.setProperty("error", str).setProperty("error_no", String.valueOf(i2)).setProperty("background_played_time", Long.valueOf(this.e.backgroundPlayedTime / 1000)).setProperty("is_background", Boolean.valueOf(ur5.d()));
            g(property);
            h(property);
            property.reportEvent();
        }
    }

    public final void y() {
        String str;
        VideoPlayInfo videoPlayInfo = this.e;
        if (videoPlayInfo != null && this.c != null) {
            videoPlayInfo.getPlayTimeCollector().C(PlayTimeCollector.Status.START);
            if (u(this.e, this.c)) {
                str = "local_playback.video_start";
            } else {
                str = "local_playback.audio_start";
            }
            nf3 f2 = f(str);
            f2.reportEvent();
            ProductionEnv.debugLog("VideoPlayLogger", "action = " + f2.getAction());
        }
    }

    public final void z() {
        String str;
        VideoPlayInfo videoPlayInfo = this.e;
        if (videoPlayInfo != null) {
            videoPlayInfo.getPlayTimeCollector().C(PlayTimeCollector.Status.STOP);
            if (u(this.e, this.c)) {
                str = "local_playback.video_stop";
            } else {
                str = "local_playback.audio_stop";
            }
            nf3 f2 = f(str);
            f2.setProperty("background_played_time", Long.valueOf(this.e.backgroundPlayedTime / 1000)).setProperty("played_time", Long.valueOf(this.e.hasPlayedTime / 1000));
            i(f2);
            f2.reportEvent();
            ProductionEnv.debugLog("VideoPlayLogger", "action = " + f2.getAction());
        }
    }

    public void K() {
    }
}
