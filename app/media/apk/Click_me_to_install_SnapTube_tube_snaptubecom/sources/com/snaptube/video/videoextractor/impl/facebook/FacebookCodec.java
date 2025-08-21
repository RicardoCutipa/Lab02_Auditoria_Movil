package com.snaptube.video.videoextractor.impl.facebook;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import o.bd7;
import o.h08;
/* loaded from: classes4.dex */
public class FacebookCodec {

    /* loaded from: classes4.dex */
    public enum FBAudio implements bd7 {
        MP3(0, DownloadInfo.ALIAS_MP3, "fb_mp3", "audio/mp3"),
        M4a(1, "m4a", "fb_m4a", "audio/m4a"),
        Mp4(2, "m4a", "fb_mp4", MimeTypes.AUDIO_MP4),
        WebM(3, "webm", "fb_webm", MimeTypes.AUDIO_WEBM),
        MP4_TO_MP3(4, DownloadInfo.ALIAS_MP3, "fb_mp4_mp3", "audio/mp3"),
        VIDEO_TO_MP3(5, DownloadInfo.ALIAS_MP3, "fb_video_mp3", "audio/mp3"),
        VIDEO_TO_MP4(6, "m4a", "fb_video_mp4", MimeTypes.AUDIO_MP4);
        
        private final int Id;
        private final String alias;
        private final String mime;
        private final String tag;

        FBAudio(int i, String str, String str2, String str3) {
            this.Id = i;
            this.alias = str;
            this.tag = str2;
            this.mime = str3;
        }

        public static FBAudio getCodecByMime(String str) {
            FBAudio[] values;
            for (FBAudio fBAudio : values()) {
                if (fBAudio.mime.equals(str)) {
                    return fBAudio;
                }
            }
            return null;
        }

        @Override // o.bd7
        public String getAlias() {
            return this.alias;
        }

        @Override // o.bd7
        public int getId() {
            return this.Id;
        }

        @Override // o.bd7
        public String getMime() {
            return this.mime;
        }

        @Override // o.bd7
        public String getTag() {
            return this.tag;
        }
    }

    /* loaded from: classes4.dex */
    public enum FBVideo implements bd7 {
        FB_108P(0, "MP4(108P)", "fb_108p", MimeTypes.VIDEO_MP4, true),
        FB_144P(1, "MP4(144P)", "fb_144p", MimeTypes.VIDEO_MP4, true),
        FB_180P(2, "MP4(180P)", "fb_180p", MimeTypes.VIDEO_MP4, true),
        FB_240P(3, "MP4(240P)", "fb_240p", MimeTypes.VIDEO_MP4, true),
        FB_270P(4, "MP4(270P)", "fb_270p", MimeTypes.VIDEO_MP4, true),
        FB_360P(5, "MP4(360P)", "fb_360p", MimeTypes.VIDEO_MP4, true),
        FB_480P(6, "MP4(480P)", "fb_480p", MimeTypes.VIDEO_MP4, true),
        FB_540P(7, "MP4(540P)", "fb_540p", MimeTypes.VIDEO_MP4, true),
        FB_640P(8, "MP4(640P)", "fb_640p", MimeTypes.VIDEO_MP4, true),
        FB_720P(9, "MP4(720P)", "fb_720p", MimeTypes.VIDEO_MP4, true),
        FB_840P(10, "MP4(840P)", "fb_840p", MimeTypes.VIDEO_MP4, true),
        FB_960P(11, "MP4(960P)", "fb_960p", MimeTypes.VIDEO_MP4, true),
        FB_1080P(12, "MP4(1080P)", "fb_1080p", MimeTypes.VIDEO_MP4, true),
        FB_HD(13, "HD", "HD", MimeTypes.VIDEO_MP4, false),
        FB_SD(14, "SD", "SD", MimeTypes.VIDEO_MP4, false),
        FB_SD_480P(15, "480P SD", "fb_480P SD", MimeTypes.VIDEO_MP4, false),
        FB_HD_720P(16, "720P HD", "fb_720P HD", MimeTypes.VIDEO_MP4, false);
        
        private final String alias;
        private final int id;
        private final String mime;
        private final boolean needMixAudio;
        private final String tag;

        FBVideo(int i, String str, String str2, String str3, boolean z) {
            this.id = i;
            this.alias = str;
            this.tag = str2;
            this.mime = str3;
            this.needMixAudio = z;
        }

        public static FBVideo getByTag(String str) {
            FBVideo[] values;
            for (FBVideo fBVideo : values()) {
                if (fBVideo.tag.equals(str)) {
                    return fBVideo;
                }
            }
            return null;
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

    public static String a(String str) {
        if (h08.b(str)) {
            return str;
        }
        return str.replace(".mp4", ".aac").replace(".MP4", ".aac");
    }

    public static String b(String str) {
        if (!h08.b(str) && !str.startsWith("fb_")) {
            return "fb_" + str;
        }
        return str;
    }

    public static boolean c(String str) {
        if (h08.c(str) && str.contains("audio/")) {
            return true;
        }
        return false;
    }

    public static boolean d(String str) {
        for (FBAudio fBAudio : FBAudio.values()) {
            if (fBAudio.tag.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean e(String str) {
        if (str != null && str.startsWith("fb_") && !d(str)) {
            FBVideo byTag = FBVideo.getByTag(str);
            if (byTag != null) {
                return byTag.isNeedMixAudio();
            }
            return true;
        }
        return false;
    }

    public static boolean f(String str) {
        if (!h08.b(str) && str.startsWith("fb_")) {
            return true;
        }
        return false;
    }

    public static boolean g(String str) {
        if (h08.c(str) && str.contains("video/")) {
            return true;
        }
        return false;
    }
}
