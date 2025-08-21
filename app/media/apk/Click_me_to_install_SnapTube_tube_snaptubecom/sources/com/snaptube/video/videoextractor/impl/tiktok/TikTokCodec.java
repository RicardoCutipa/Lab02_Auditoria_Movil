package com.snaptube.video.videoextractor.impl.tiktok;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import o.bd7;
import o.kn8;
/* loaded from: classes4.dex */
public enum TikTokCodec implements bd7 {
    CLASSIC_JPG(0, "JPG", "jpg", "image/jpeg"),
    CLASSIC_MP3(1, DownloadInfo.ALIAS_MP3, "classic_mp3", MimeTypes.AUDIO_MPEG),
    CLASSIC_MP4(2, DownloadInfo.ALIAS_MP4, "classic_mp4", MimeTypes.VIDEO_MP4),
    CLASSIC_MP4_WM(3, DownloadInfo.ALIAS_MP4, "classic_mp4_wm", MimeTypes.VIDEO_MP4),
    CLASSIC_MP4_NO_WM(4, DownloadInfo.ALIAS_MP4, "classic_mp4_no_wm", MimeTypes.VIDEO_MP4),
    PHOTO_VIDEO(5, DownloadInfo.ALIAS_MP4, "photo_video", MimeTypes.VIDEO_MP4);
    
    private final String alias;
    private final int id;
    private final String mime;
    private final String tag;

    TikTokCodec(int i, String str, String str2, String str3) {
        this.id = i;
        this.alias = str;
        this.tag = str2;
        this.mime = str3;
    }

    public static TikTokCodec getVideoCodec(boolean z) {
        if (!kn8.j().d().k()) {
            return CLASSIC_MP4;
        }
        if (z) {
            return CLASSIC_MP4_NO_WM;
        }
        return CLASSIC_MP4_WM;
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
}
