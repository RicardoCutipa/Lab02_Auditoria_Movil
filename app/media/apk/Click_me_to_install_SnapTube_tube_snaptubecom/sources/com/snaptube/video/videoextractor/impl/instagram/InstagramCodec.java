package com.snaptube.video.videoextractor.impl.instagram;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import o.bd7;
import o.h08;
/* loaded from: classes4.dex */
public enum InstagramCodec implements bd7 {
    CLASSIC_REEL_VIDEO(0, DownloadInfo.ALIAS_MP4, "classic_reel_video", MimeTypes.VIDEO_MP4, false),
    INS_144P(1, "144P", "ig_dash_144p", MimeTypes.VIDEO_MP4, true),
    INS_180P(2, "180P", "ig_dash_180p", MimeTypes.VIDEO_MP4, true),
    INS_240P(3, "240P", "ig_dash_240p", MimeTypes.VIDEO_MP4, true),
    INS_270P(4, "270P", "ig_dash_270p", MimeTypes.VIDEO_MP4, true),
    INS_360P(5, "360P", "ig_dash_360p", MimeTypes.VIDEO_MP4, true),
    INS_480P(6, "480P", "ig_dash_480p", MimeTypes.VIDEO_MP4, true),
    INS_540P(7, "540P", "ig_dash_540p", MimeTypes.VIDEO_MP4, true),
    INS_640P(8, "640P", "ig_dash_640p", MimeTypes.VIDEO_MP4, true),
    INS_720P(9, "720P", "ig_dash_720p", MimeTypes.VIDEO_MP4, true),
    INS_1080P(10, "1080P", "ig_dash_1080p", MimeTypes.VIDEO_MP4, true),
    CLASSIC_MP3(1000, DownloadInfo.ALIAS_MP3, "classic_mp3", "audio/mp3", false),
    VIDEO_TO_MP3(1001, DownloadInfo.ALIAS_MP3, "video_mp3", "audio/mp3", false),
    INS_M4A(1002, "m4a", "ig_dash_m4a", MimeTypes.AUDIO_MP4, false);
    
    public static final String MOCK_MP3_EXT = "mp3";
    private static final String REEL_VIDEO_EXT = "mp4";
    private final String alias;
    private final int id;
    private final String mime;
    private final boolean needMixAudio;
    private final String tag;

    InstagramCodec(int i, String str, String str2, String str3, boolean z) {
        this.id = i;
        this.alias = str;
        this.tag = str2;
        this.mime = str3;
        this.needMixAudio = z;
    }

    public static boolean isAudioMp3(String str) {
        if (!h08.b(str) && "audio/mp3".equals(str)) {
            return true;
        }
        return false;
    }

    public static boolean isAudioQuickDownloadFormat(String str) {
        if (!h08.b(str) && str.equals(CLASSIC_MP3.getTag())) {
            return true;
        }
        return false;
    }

    public static boolean isVideoExt(String str) {
        if (!h08.b(str) && "mp4".equals(str)) {
            return true;
        }
        return false;
    }

    public static boolean isVideoQuickDownloadFormat(String str) {
        if (!h08.b(str) && str.equals(CLASSIC_REEL_VIDEO.getTag())) {
            return true;
        }
        return false;
    }

    @Override // o.bd7
    public String getAlias() {
        return this.alias;
    }

    @Override // o.bd7
    public int getId() {
        return this.id;
    }

    @Override // o.bd7
    public String getMime() {
        return this.mime;
    }

    @Override // o.bd7
    public String getTag() {
        return this.tag;
    }

    public boolean isNeedMixAudio() {
        return this.needMixAudio;
    }
}
