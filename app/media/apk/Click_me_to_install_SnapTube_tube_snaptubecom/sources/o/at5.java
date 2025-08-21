package o;

import android.content.Context;
import com.snaptube.dataadapter.youtube.BaseYoutubeDataAdapter;
import com.snaptube.exoplayer.impl.ThirdPartyVideo;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Map;
/* loaded from: classes3.dex */
public abstract class at5 {
    public static final nf3 b(nf3 nf3Var, tr5 tr5Var) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Integer num;
        Map b;
        cr3.f(nf3Var, "<this>");
        cr3.f(tr5Var, "playInfoProperties");
        int k = tr5Var.k();
        if (k != 0) {
            if (k != 1) {
                if (k != 2) {
                    if (k != 3) {
                        str = "UNKNOWN";
                    } else {
                        str = "AUTO_REPLAY";
                    }
                } else {
                    str = "SCROLL_PLAY";
                }
            } else {
                str = "MANUAL_PLAY";
            }
        } else {
            str = "AUTO_PLAY";
        }
        nf3Var.setProperty("prebuffered_size", Long.valueOf(tr5Var.o()));
        nf3Var.setProperty("is_url_preresolved", Boolean.valueOf(tr5Var.i()));
        nf3Var.setProperty("has_buffered_target_size", Boolean.valueOf(tr5Var.f()));
        nf3Var.setProperty("content_length", Long.valueOf(tr5Var.b()));
        nf3Var.setProperty("play_mode", str);
        nf3Var.setProperty("player_style", String.valueOf(tr5Var.r()));
        d(nf3Var, "preload_quality", tr5Var.p());
        d(nf3Var, "format_url", tr5Var.m());
        VideoInfo.ExtractFrom e = tr5Var.e();
        Integer num2 = null;
        if (e != null) {
            str2 = e.toString();
        } else {
            str2 = null;
        }
        d(nf3Var, "format_from", str2);
        zo8 zo8Var = zo8.a;
        VideoDetailInfo v = tr5Var.v();
        if (v != null) {
            str3 = v.R;
        } else {
            str3 = null;
        }
        nf3Var.setProperty("video_collection_style", zo8Var.f(str3));
        VideoDetailInfo v2 = tr5Var.v();
        if (v2 != null) {
            str4 = v2.R;
        } else {
            str4 = null;
        }
        d(nf3Var, BaseYoutubeDataAdapter.YTB_PLAYLIST_ID, zo8Var.g(str4));
        VideoDetailInfo v3 = tr5Var.v();
        if (v3 != null) {
            str5 = v3.S;
        } else {
            str5 = null;
        }
        d(nf3Var, BaseYoutubeDataAdapter.YTB_PLAYLIST, str5);
        VideoDetailInfo v4 = tr5Var.v();
        if (v4 != null) {
            str6 = v4.P;
        } else {
            str6 = null;
        }
        d(nf3Var, "query", str6);
        VideoDetailInfo v5 = tr5Var.v();
        if (v5 != null) {
            str7 = v5.Q;
        } else {
            str7 = null;
        }
        d(nf3Var, "query_from", str7);
        VideoDetailInfo v6 = tr5Var.v();
        if (v6 != null) {
            num = Integer.valueOf(v6.w);
        } else {
            num = null;
        }
        nf3Var.setProperty("width", num);
        VideoDetailInfo v7 = tr5Var.v();
        if (v7 != null) {
            num2 = Integer.valueOf(v7.x);
        }
        nf3Var.setProperty("height", num2);
        nf3Var.setProperty("play_session_id", Integer.valueOf(tr5Var.l()));
        VideoDetailInfo v8 = tr5Var.v();
        if (v8 != null && (b = v8.b()) != null) {
            for (Map.Entry entry : b.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    nf3Var.setProperty((String) entry.getKey(), entry.getValue());
                }
            }
        }
        return nf3Var;
    }

    public static final nf3 c(nf3 nf3Var, VideoDetailInfo videoDetailInfo) {
        cr3.f(nf3Var, "<this>");
        if (videoDetailInfo == null) {
            return nf3Var;
        }
        nf3Var.setProperty("content_id", videoDetailInfo.b);
        nf3Var.setProperty("snap_list_id", videoDetailInfo.c);
        nf3Var.setProperty("creator_id", videoDetailInfo.f);
        nf3Var.setProperty("category", videoDetailInfo.i);
        nf3Var.setProperty("editor", videoDetailInfo.k);
        nf3Var.setProperty("content_url", videoDetailInfo.n);
        nf3Var.setProperty("server_tag", videoDetailInfo.h);
        nf3Var.setProperty("title", videoDetailInfo.l);
        nf3Var.setProperty("refer_url", videoDetailInfo.O);
        nf3Var.setProperty("query", videoDetailInfo.P);
        nf3Var.setProperty("query_from", videoDetailInfo.Q);
        nf3Var.setProperty("card_pos", videoDetailInfo.T);
        nf3Var.setProperty("from_tag", videoDetailInfo.s);
        zo8 zo8Var = zo8.a;
        nf3Var.setProperty("position_source", zo8Var.b(videoDetailInfo.g));
        nf3Var.setProperty("video_collection_style", zo8Var.f(videoDetailInfo.R));
        nf3Var.setProperty(BaseYoutubeDataAdapter.YTB_PLAYLIST_ID, zo8Var.g(videoDetailInfo.R));
        nf3Var.setProperty(BaseYoutubeDataAdapter.YTB_PLAYLIST, zo8Var.g(videoDetailInfo.S));
        nf3Var.setProperty("scene", videoDetailInfo.V);
        ThirdPartyVideo thirdPartyVideo = videoDetailInfo.X;
        if (thirdPartyVideo != null) {
            nf3Var.setProperty("content_source", thirdPartyVideo.getAppName());
            Context appContext = GlobalConfig.getAppContext();
            cr3.e(appContext, "getAppContext()");
            nf3Var.setProperty("guide_app_installed", Boolean.valueOf(ej2.a(appContext, thirdPartyVideo.getPackageName())));
        }
        Map b = videoDetailInfo.b();
        if (b != null) {
            for (Map.Entry entry : b.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    nf3Var.setProperty((String) entry.getKey(), entry.getValue());
                }
            }
        }
        nf3Var.addAllProperties(videoDetailInfo.r);
        String action = nf3Var.getAction();
        Object obj = nf3Var.getPropertyMap().get("position_source");
        ProductionEnv.debugLog("VideoPlayLogger", "action = " + action + ", pos = " + obj);
        return nf3Var;
    }

    public static final nf3 d(nf3 nf3Var, String str, String str2) {
        cr3.f(nf3Var, "<this>");
        cr3.f(str, "key");
        if (str2 != null && (!wq7.A(str2))) {
            nf3Var.setProperty(str, str2);
        }
        return nf3Var;
    }

    public static final tr5 e(VideoPlayInfo videoPlayInfo) {
        return new tr5(videoPlayInfo.playMode, videoPlayInfo.prebufferedSize, videoPlayInfo.hasPreresolvedUrl, videoPlayInfo.hasBufferedTargetSize, videoPlayInfo.contentLength, videoPlayInfo.screenMode, videoPlayInfo.preloadQuality, videoPlayInfo.downloadUrl, videoPlayInfo.playUrl, videoPlayInfo.formatFrom, videoPlayInfo.videoDetailInfo, videoPlayInfo.playSessionId, videoPlayInfo.videoUrl, videoPlayInfo.pos, videoPlayInfo.bufferDuration, videoPlayInfo.isDownloadingWhenStart, videoPlayInfo.quality, videoPlayInfo.durationFromPrepareTilReady, videoPlayInfo.seekTimes, videoPlayInfo.hasLogStart, videoPlayInfo.seekBarTotalDragBackwardDuration, videoPlayInfo.seekBarTotalDragForwardDuration, videoPlayInfo.getEventStack(), videoPlayInfo.hasPlayedTime, videoPlayInfo.playPosition, videoPlayInfo.networkSpeedEstimate);
    }
}
