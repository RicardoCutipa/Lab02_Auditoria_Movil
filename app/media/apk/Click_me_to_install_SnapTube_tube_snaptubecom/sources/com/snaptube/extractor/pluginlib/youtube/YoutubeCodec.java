package com.snaptube.extractor.pluginlib.youtube;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.recyclerview.widget.k;
import com.google.android.gms.common.moduleinstall.ModuleInstallStatusCodes;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o.mc5;
import org.mozilla.javascript.Token;
@Keep
/* loaded from: classes3.dex */
public enum YoutubeCodec {
    MP3_50K(249, "webm_youtube_webm_mp3_50k", "audio/mp3", "MP3 50K", false, 1, 1, 50),
    OPUS_50K(249, null, MimeTypes.AUDIO_WEBM, "WEBM 50K", false, 1, 2, 50),
    MP3_70K(k.e.DEFAULT_SWIPE_ANIMATION_DURATION, "webm_youtube_webm_mp3_70k", "audio/mp3", "MP3 70K", false, 2, 1, 70),
    OPUS_70K(k.e.DEFAULT_SWIPE_ANIMATION_DURATION, null, MimeTypes.AUDIO_WEBM, "WEBM 70K", false, 2, 2, 70),
    MP3_128K(140, "_youtube_mp3_128k", "audio/mp3", "MP3 128K", false, 3, 1, 128),
    M4A_128K(140, null, "audio/m4a", "M4A 128K", false, 3, 2, 128),
    MP4_128K_MOCK(171, "webm_youtube_webm_mp3_128k", "audio/mp3", "MP3 128K", false, 3, 3, 128),
    VORBIS_128K(171, null, MimeTypes.AUDIO_WEBM, "WEBM 128K", false, 3, 4, 128),
    MP3_160K(251, "webm_youtube_webm_mp3_160k", "audio/mp3", "MP3 160K", false, 4, 1, 160),
    OPUS_160K(251, null, MimeTypes.AUDIO_WEBM, "WEBM 160K", false, 4, 2, 160),
    MP3_256K(Token.SETELEM_OP, "_youtube_mp3_256k", "audio/mp3", "MP3 256K", false, 5, 1, 256),
    M4A_256K(Token.SETELEM_OP, null, "audio/m4a", "M4A 256K", false, 5, 2, 256),
    MP3_256K_MOCK(172, "webm_youtube_webm_mp3_256k", "audio/mp3", "MP3 256K", false, 5, 3, 256),
    VORBIS_256K(172, null, MimeTypes.AUDIO_WEBM, "256K WEBM", false, 5, 4, 256),
    MP3_MOCK_256K_WITH_WEBM_160(251, "webm_youtube_webm_mp3_mock_256_160k", "audio/mp3", "MP3 256K", false, 5, 6, 256),
    MP3_MOCK_320K_WITH_M4A_256(Token.SETELEM_OP, "_youtube_mp3_mock_320_256k", "audio/mp3", "MP3 320K", false, 6, 1, 320),
    MP3_MOCK_320K_WITH_WEBM_256(172, "webm_youtube_webm_mp3_mock_320_256k", "audio/mp3", "MP3 320K", false, 6, 2, 320),
    MP3_MOCK_320K_WITH_WEBM_160(251, "webm_youtube_webm_mp3_mock_320_160k", "audio/mp3", "MP3 320K", false, 6, 3, 320),
    GP3_144P(17, null, MimeTypes.VIDEO_MP4, "144P", false, 9, 1, 200),
    MP4_144P_MUX(160, "_youtube_hd_144p", MimeTypes.VIDEO_MP4, "144P", true, 9, 2, 200),
    M4V_144P_VIDEO_278_MUX(278, "_youtube_webm_144P", MimeTypes.VIDEO_WEBM, "144P", true, 9, 3, 200),
    M4V_144P_VIDEO_394_MUX(394, "_youtube_hd_144p", MimeTypes.VIDEO_MP4, "144P", true, 9, 4, 200),
    M4V_144P_VIDEO_ONLY(160, null, MimeTypes.VIDEO_MP4, "144P", true, 9, 5, 200),
    M4V_144P_VIDEO_278(278, null, MimeTypes.VIDEO_WEBM, "144P", true, 9, 6, 200),
    M4V_144P_VIDEO_394(394, null, MimeTypes.VIDEO_MP4, "144P", true, 9, 7, 200),
    GP3_180P(1800, null, MimeTypes.VIDEO_MP4, "180P", false, 10, 1, k.e.DEFAULT_SWIPE_ANIMATION_DURATION),
    GP3_240P(36, null, MimeTypes.VIDEO_MP4, "240P", false, 11, 1, 300),
    MP4_240P_MUX(133, "_youtube_hd_240p", MimeTypes.VIDEO_MP4, "240P", true, 11, 2, 300),
    M4V_240P_VIDEO_242_MUX(242, "_youtube_webm_240P", MimeTypes.VIDEO_WEBM, "240P", true, 11, 3, 300),
    M4V_240P_VIDEO_395_MUX(395, "_youtube_hd_240p", MimeTypes.VIDEO_MP4, "240P", true, 11, 4, 300),
    M4V_240P_VIDEO_ONLY(133, null, MimeTypes.VIDEO_MP4, "240P", true, 11, 5, 300),
    M4V_240P_VIDEO_242(242, null, MimeTypes.VIDEO_WEBM, "240P", true, 11, 6, 300),
    M4V_240P_VIDEO_395(395, null, MimeTypes.VIDEO_MP4, "240P", true, 11, 7, 300),
    MP4_360P(18, null, MimeTypes.VIDEO_MP4, "360P", false, 12, 1, 750),
    MP4_360P_MUX(134, "_youtube_hd_360p", MimeTypes.VIDEO_MP4, "360P", true, 12, 2, 750),
    M4V_360P_VIDEO_243_MUX(243, "_youtube_webm_360P", MimeTypes.VIDEO_WEBM, "360P", true, 12, 3, 750),
    M4V_360P_VIDEO_ONLY(134, null, MimeTypes.VIDEO_MP4, "360P", true, 12, 4, 750),
    M4V_360P_VIDEO_243(243, null, MimeTypes.VIDEO_WEBM, "360P", true, 12, 5, 750),
    M4V_360P_VIDEO_396(396, null, MimeTypes.VIDEO_MP4, "360P", true, 12, 6, 750),
    MP4_480P(43, null, MimeTypes.VIDEO_MP4, "480P", false, 13, 1, 1000),
    MP4_480P_MUX(135, "_youtube_hd_480p", MimeTypes.VIDEO_MP4, "480P", true, 13, 2, 1000),
    MP4_480P_MUX_212(Sdk.SDKError.Reason.PLACEMENT_SLEEP_VALUE, "_youtube_hd_480p", MimeTypes.VIDEO_MP4, "480P", true, 13, 3, 1000),
    M4V_480P_VIDEO_ONLY_244_MUX(244, "_youtube_webm_480P", MimeTypes.VIDEO_WEBM, "480P", true, 13, 4, 1000),
    M4V_480P_VIDEO_ONLY_397_MUX(397, "_youtube_hd_480p", MimeTypes.VIDEO_MP4, "480P", true, 13, 5, 1000),
    M4V_480P_VIDEO_ONLY(135, null, MimeTypes.VIDEO_MP4, "480P", true, 13, 6, 1000),
    M4V_480P_VIDEO_ONLY_212(Sdk.SDKError.Reason.PLACEMENT_SLEEP_VALUE, null, MimeTypes.VIDEO_MP4, "480P", true, 13, 7, 1000),
    M4V_480P_VIDEO_ONLY_244(244, null, MimeTypes.VIDEO_WEBM, "480P", true, 13, 8, 1000),
    M4V_480P_VIDEO_ONLY_397(397, null, MimeTypes.VIDEO_MP4, "480P", true, 13, 9, 1000),
    MP4_720P(22, null, MimeTypes.VIDEO_MP4, "720P HD", false, 14, 1, DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS),
    MP4_720P_MUX(136, "_youtube_hd_720p", MimeTypes.VIDEO_MP4, "720P HD", true, 14, 2, DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS),
    MP4_720P_HD_MUX(247, "_youtube_webm_720P", MimeTypes.VIDEO_WEBM, "720P HD", true, 15, 3, 3500),
    M4V_720P_VIDEO_ONLY_398_MUX(398, "_youtube_hd_720p", MimeTypes.VIDEO_MP4, "720P HD", true, 15, 4, 3500),
    M4V_720P_VIDEO_ONLY(136, null, MimeTypes.VIDEO_MP4, "720P HD", true, 14, 5, DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS),
    MP4_720P_HD(247, null, MimeTypes.VIDEO_WEBM, "720P HD", true, 15, 6, 3500),
    MP4_720P_HD_MP4(398, null, MimeTypes.VIDEO_MP4, "720P HD", true, 15, 7, 3500),
    MP4_720P_60FPS(298, "_youtube_hd_720p60fps", MimeTypes.VIDEO_MP4, "720P 60FPS", true, 15, 1, 3500),
    M4V_720P_60FPS_VIDEO_ONLY(298, null, "video/m4v", "720P 60FPS", true, 15, 2, 3500),
    WEBM_720P_60FPS_MUX(Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE, "_youtube_webm_720p60fps", MimeTypes.VIDEO_WEBM, "720P 60FPS", true, 15, 3, 3500),
    WEBM_720P_60FPS_VIDEO_ONLY(Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE, null, MimeTypes.VIDEO_WEBM, "720P 60FPS", true, 15, 4, 3500),
    MP4_1080P(137, "_youtube_hd_1080p", MimeTypes.VIDEO_MP4, "1080P HD", true, 16, 1, 4000),
    MP4_1080P_MUXED(37, null, MimeTypes.VIDEO_MP4, "1080P HD", false, 16, 2, 4000),
    M4V_1080P_VIDEO_ONLY(137, null, "video/m4v", "1080P HD", true, 16, 3, 4000),
    MP4_1080P_MUX(248, "_youtube_webm_1080p", MimeTypes.VIDEO_WEBM, "1080P HD", true, 16, 4, 4000),
    WEBM_1080P_VIDEO_ONLY(248, null, MimeTypes.VIDEO_WEBM, "1080P HD", true, 16, 5, 4000),
    MP4_1080P_VIDEO_399_MUX(399, "_youtube_hd_1080p", MimeTypes.VIDEO_MP4, "1080P HD", true, 16, 6, 4000),
    MP4_1080P_VIDEO_399(399, null, MimeTypes.VIDEO_MP4, "1080P HD", true, 16, 7, 4000),
    MP4_1080P_60FPS(299, "_youtube_hd_1080p60fps", MimeTypes.VIDEO_MP4, "1080P 60FPS", true, 17, 109, 7500),
    M4V_1080P_60FPS_VIDEO_ONLY(299, null, "video/m4v", "1080P 60FPS", true, 17, 2, 7500),
    MP4_1080P_60FPS_MUX(303, "_youtube_webm_1080p60fps", MimeTypes.VIDEO_WEBM, "1080P 60FPS", true, 17, 3, 7500),
    WEBM_1080P_60FPS_VIDEO_ONLY(303, null, MimeTypes.VIDEO_WEBM, "1080P 60FPS", true, 17, 4, 7500),
    MP4_2K(264, "_youtube_hd_2k", MimeTypes.VIDEO_MP4, "2K HD", true, 200, 1, 10000),
    M4V_2K_VIDEO_ONLY(264, null, "video/m4v", "2K HD", true, 200, 2, 10000),
    MP4_2K_MUX(271, "_youtube_webm_2k", MimeTypes.VIDEO_WEBM, "2K HD", true, 200, 3, 10000),
    WEBM_2K_VIDEO_ONLY(271, null, MimeTypes.VIDEO_WEBM, "2K HD", true, 200, 4, 10000),
    MP4_2K_60FPS_MUX(308, "_youtube_webm_2k60fps", MimeTypes.VIDEO_WEBM, "2K 60FPS", true, 201, 1, 18000),
    WEBM_2K_60FPS_VIDEO_ONLY(308, null, MimeTypes.VIDEO_WEBM, "2K 60FPS", true, 201, 2, 18000),
    MP4_4K(266, null, MimeTypes.VIDEO_MP4, "4K HD", true, 400, 1, 25000),
    M4V_4K_VIDEO_ONLY(266, null, "video/m4v", "4K HD", true, 400, 2, 25000),
    MP4_4K_MUX(Sdk.SDKError.Reason.EVALUATE_JAVASCRIPT_FAILED_VALUE, "_youtube_webm_4k", MimeTypes.VIDEO_WEBM, "4K HD", true, 400, 3, 25000),
    WEBM_4K_VIDEO_ONLY(Sdk.SDKError.Reason.EVALUATE_JAVASCRIPT_FAILED_VALUE, null, MimeTypes.VIDEO_WEBM, "4K HD", true, 400, 4, 25000),
    MP4_4K_60FPS_MUX(Sdk.SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE, "_youtube_webm_4k60fps", MimeTypes.VIDEO_WEBM, "4K 60FPS", true, 401, 1, ModuleInstallStatusCodes.UNKNOWN_MODULE),
    WEBM_4K_60FPS_VIDEO_ONLY(Sdk.SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE, null, MimeTypes.VIDEO_WEBM, "4K 60FPS", true, 401, 2, ModuleInstallStatusCodes.UNKNOWN_MODULE),
    MP4_8K(571, "_youtube_hd_8K", MimeTypes.VIDEO_MP4, "8K HD", true, 800, 1, DefaultLoadControl.DEFAULT_MAX_BUFFER_MS),
    MP4_8K_VIDEO_ONLY(571, null, MimeTypes.VIDEO_MP4, "8K HD", true, 800, 2, DefaultLoadControl.DEFAULT_MAX_BUFFER_MS),
    MP4_8K_60FPS(702, "_youtube_hd_8K", MimeTypes.VIDEO_MP4, "8K HD", true, 800, 3, DefaultLoadControl.DEFAULT_MAX_BUFFER_MS),
    MP4_8K_60FPS_VIDEO_ONLY(702, null, MimeTypes.VIDEO_MP4, "8K HD", true, 800, 4, DefaultLoadControl.DEFAULT_MAX_BUFFER_MS),
    MP4_8K_VIDEO_MUX(272, "_youtube_webm_8k", MimeTypes.VIDEO_WEBM, "8K HD", true, 800, 5, DefaultLoadControl.DEFAULT_MAX_BUFFER_MS),
    WEBM_8K_VIDEO_ONLY(272, null, MimeTypes.VIDEO_WEBM, "8K HD", true, 800, 6, DefaultLoadControl.DEFAULT_MAX_BUFFER_MS),
    MP4_360P_VIMEO(8001, "360P - MP4", MimeTypes.VIDEO_MP4, "360P", false, 13, 1, 750),
    MP4_540P_VIMEO(8002, "540P - MP4", MimeTypes.VIDEO_MP4, "540P", false, 14, 1, 1500),
    MP4_720P_VIMEO(8003, "720P - MP4", MimeTypes.VIDEO_MP4, "720P HD", false, 15, 1, DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS),
    MP4_1080P_VIMEO(8004, "1080P - MP4", MimeTypes.VIDEO_MP4, "1080P HD", false, 16, 1, 4000),
    MP4_480P_INS(9043, "480P - MP4", MimeTypes.VIDEO_MP4, "480P", false, 13, 1, Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE),
    MP4_540P_MUSICALLY(Sdk.SDKError.Reason.AD_LOAD_TOO_FREQUENTLY_VALUE, "540P - MP4", MimeTypes.VIDEO_MP4, "540P", false, 14, 1, Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE),
    MP4_400P_FACEBOOK(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, DownloadInfo.ALIAS_MP4, MimeTypes.VIDEO_MP4, DownloadInfo.ALIAS_MP4, false, 12, 1, 750),
    MP3_128K_MOBIUSPACE(Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE, null, "audio/mp3", "MP3 128K", false, 3, 1, 128),
    MP4_576P_MOBIUSPACE(Sdk.SDKError.Reason.AD_INTERNAL_INTEGRATION_ERROR_VALUE, null, MimeTypes.VIDEO_MP4, "576P", false, 13, 128, 450),
    HLS_144P_30FPS(91, null, MimeTypes.VIDEO_MP4, "144P", false, 9, 1, 200),
    HLS_240P_30FPS(92, null, MimeTypes.VIDEO_MP4, "240P", false, 11, 1, 300),
    HLS_360P_30FPS(93, null, MimeTypes.VIDEO_MP4, "360P", false, 12, 1, 750),
    HLS_480P_30FPS(94, null, MimeTypes.VIDEO_MP4, "480P", false, 13, 1, 1000),
    HLS_720P_30FPS(95, null, MimeTypes.VIDEO_MP4, "720P", false, 14, 1, DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS),
    HLS_720P_60FPS(300, null, MimeTypes.VIDEO_MP4, "720P", false, 14, 2, DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS),
    HLS_1080P_30FPS(96, null, MimeTypes.VIDEO_MP4, "1080P", false, 16, 1, 4000),
    HLS_1080P_60FPS(Sdk.SDKError.Reason.MRAID_ERROR_VALUE, null, MimeTypes.VIDEO_MP4, "1080P", false, 16, 2, 4000),
    MP3_MOCK_128K_WITH_MP4(40001, null, "audio/mp3", "MP3 128K", false, 3, 5, 128),
    M4A_MOCK_WITH_MP4(40002, null, "audio/m4a", "M4A 128K", false, 3, 6, 128);
    
    public static final int AUTO_QUALITY_ID = Integer.MAX_VALUE;
    private static final int DEFAULT_MP3_BITRATE = 128;
    public static final int MP3_BITRATE_128 = 128;
    public static final int MP3_BITRATE_160 = 160;
    public static final int MP3_BITRATE_256 = 256;
    public static final int MP3_BITRATE_320 = 320;
    public static final a[] MP3_BITRATE_MOCK_CODEC_HOLDER;
    private static final YoutubeCodec[][] MP3_MOCK_256K_CODEC;
    private static final YoutubeCodec[][] MP3_MOCK_320K_CODEC;
    public static final int MP3_MOCK_INDEX = 0;
    public static final int MP3_ORIGIN_INDEX = 1;
    private static final Pattern QUALITY_PATTERN;
    private static final YoutubeCodec[] UMP_SUPPORTED_CODEC;
    private final String alias;
    private final int codecId;
    private final String mime;
    private final String mockTag;
    private final boolean needNativeMux;
    private final int originTag;
    private final int qualityId;
    private final int recommendBitrate;

    /* loaded from: classes3.dex */
    public static class a {
        public final int a;
        public final YoutubeCodec[][] b;

        public a(int i, YoutubeCodec[][] youtubeCodecArr) {
            this.a = i;
            this.b = youtubeCodecArr;
        }
    }

    static {
        YoutubeCodec youtubeCodec;
        YoutubeCodec youtubeCodec2;
        YoutubeCodec youtubeCodec3;
        YoutubeCodec youtubeCodec4;
        YoutubeCodec youtubeCodec5;
        YoutubeCodec youtubeCodec6;
        YoutubeCodec youtubeCodec7;
        YoutubeCodec youtubeCodec8;
        YoutubeCodec youtubeCodec9;
        YoutubeCodec youtubeCodec10;
        YoutubeCodec youtubeCodec11;
        YoutubeCodec youtubeCodec12;
        YoutubeCodec youtubeCodec13;
        YoutubeCodec youtubeCodec14;
        YoutubeCodec youtubeCodec15;
        YoutubeCodec youtubeCodec16;
        YoutubeCodec youtubeCodec17 = MP3_160K;
        YoutubeCodec[][] youtubeCodecArr = {new YoutubeCodec[]{youtubeCodec7, youtubeCodec17}};
        MP3_MOCK_256K_CODEC = youtubeCodecArr;
        YoutubeCodec[][] youtubeCodecArr2 = {new YoutubeCodec[]{youtubeCodec8, youtubeCodec4}, new YoutubeCodec[]{youtubeCodec9, youtubeCodec5}, new YoutubeCodec[]{youtubeCodec10, youtubeCodec17}};
        MP3_MOCK_320K_CODEC = youtubeCodecArr2;
        UMP_SUPPORTED_CODEC = new YoutubeCodec[]{youtubeCodec, youtubeCodec2, youtubeCodec3, youtubeCodec6, youtubeCodec11, youtubeCodec12, youtubeCodec13, youtubeCodec14, youtubeCodec15, youtubeCodec16};
        MP3_BITRATE_MOCK_CODEC_HOLDER = new a[]{new a(256, youtubeCodecArr), new a(320, youtubeCodecArr2)};
        QUALITY_PATTERN = Pattern.compile("^([0-9]+).*");
    }

    YoutubeCodec(int i, String str, String str2, String str3, boolean z, int i2, int i3, int i4) {
        this.originTag = i;
        this.mockTag = str;
        this.mime = str2;
        this.alias = str3;
        this.qualityId = i2;
        this.codecId = i3;
        this.needNativeMux = z;
        this.recommendBitrate = i4;
    }

    public static YoutubeCodec getBitrateMockCodecByOriginTag(String str, int i) {
        try {
            int intValue = Integer.valueOf(str).intValue();
            for (a aVar : MP3_BITRATE_MOCK_CODEC_HOLDER) {
                for (YoutubeCodec[] youtubeCodecArr : aVar.b) {
                    YoutubeCodec youtubeCodec = youtubeCodecArr[0];
                    if (youtubeCodec.originTag == intValue && youtubeCodec.mockTag != null && i == youtubeCodec.recommendBitrate) {
                        return youtubeCodec;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private static String getFormat(YoutubeCodec youtubeCodec) {
        String trim = youtubeCodec.mime.trim();
        if (TextUtils.isEmpty(trim)) {
            return "";
        }
        int indexOf = trim.indexOf("/");
        if (indexOf < 0) {
            return trim;
        }
        int i = indexOf + 1;
        if (i == trim.length()) {
            return trim.substring(0, indexOf);
        }
        return trim.substring(i);
    }

    public static String getFormatAndRateStrByTag(String str) {
        YoutubeCodec queryCodec = queryCodec(str);
        if (queryCodec == null) {
            return "";
        }
        if (queryCodec.isAudio()) {
            return queryCodec.getAlias().toUpperCase();
        }
        return String.format(Locale.US, "%s %s", getFormat(queryCodec), queryCodec.getAlias().trim().replaceAll("\\s", "_")).toUpperCase();
    }

    public static YoutubeCodec getMockCodec(String str) {
        YoutubeCodec[] values;
        try {
            int intValue = Integer.valueOf(str).intValue();
            for (YoutubeCodec youtubeCodec : values()) {
                if (youtubeCodec.originTag == intValue && youtubeCodec.mockTag != null) {
                    return youtubeCodec;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static int getMp3Bitrate(String str) {
        return getMp3Bitrate(str, 128);
    }

    public static YoutubeCodec getOriginCodec(String str) {
        int i;
        YoutubeCodec[] values;
        YoutubeCodec[] values2 = values();
        int length = values2.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                YoutubeCodec youtubeCodec = values2[i2];
                if (TextUtils.equals(str, youtubeCodec.mockTag)) {
                    i = youtubeCodec.originTag;
                    break;
                }
                i2++;
            } else {
                i = -1;
                break;
            }
        }
        if (i < 0) {
            return null;
        }
        for (YoutubeCodec youtubeCodec2 : values()) {
            if (i == youtubeCodec2.originTag && youtubeCodec2.mockTag == null) {
                return youtubeCodec2;
            }
        }
        return null;
    }

    public static boolean isBitrateMockMp3Tag(String str) {
        if (str != null && str.contains("_mp3_mock_")) {
            return true;
        }
        return false;
    }

    private static boolean isCodecWebMAudio(YoutubeCodec youtubeCodec) {
        if (youtubeCodec != null && TextUtils.equals(youtubeCodec.getMime(), MimeTypes.AUDIO_WEBM)) {
            return true;
        }
        return false;
    }

    private static boolean isCodecWebMVideo(YoutubeCodec youtubeCodec) {
        if (youtubeCodec != null && TextUtils.equals(youtubeCodec.getMime(), MimeTypes.VIDEO_WEBM)) {
            return true;
        }
        return false;
    }

    public static boolean isM4aTag(String str) {
        if (!TextUtils.equals(M4A_128K.getTag(), str) && !TextUtils.equals(M4A_256K.getTag(), str)) {
            return false;
        }
        return true;
    }

    public static boolean isMock256Mp3Tag(String str) {
        if (str != null && str.contains("mock_256_")) {
            return true;
        }
        return false;
    }

    public static boolean isMock320Mp3Tag(String str) {
        if (str != null && str.contains("mock_320_")) {
            return true;
        }
        return false;
    }

    public static boolean isMp3Tag(String str) {
        if (str != null && str.startsWith("_youtube_mp3_")) {
            return true;
        }
        return false;
    }

    public static boolean isVideoAbove4k(String str) {
        if (!TextUtils.isEmpty(str) && (str.toUpperCase().startsWith("4K") || str.toUpperCase().startsWith("8K"))) {
            return true;
        }
        return false;
    }

    public static boolean isWebM2Mp3Tag(String str) {
        if (str != null && str.startsWith("webm_youtube_webm_mp3_")) {
            return true;
        }
        return false;
    }

    public static boolean isWebMAudio(String str) {
        if (isCodecWebMAudio(queryCodec(str))) {
            return true;
        }
        return isCodecWebMAudio(getOriginCodec(str));
    }

    public static boolean isWebMMedia(Format format) {
        if (format == null) {
            return false;
        }
        if (format.isAudio()) {
            return isWebMAudio(format.getTag());
        }
        if (!format.isVideo()) {
            return false;
        }
        return isWebMVideo(format.getTag());
    }

    public static boolean isWebMVideo(String str) {
        if (isCodecWebMVideo(queryCodec(str))) {
            return true;
        }
        return isCodecWebMVideo(getOriginCodec(str));
    }

    public static boolean isYoutubeHDTag(String str) {
        if (str != null && str.startsWith("_youtube_hd_")) {
            return true;
        }
        return false;
    }

    public static boolean isYoutubeWebMTag(String str) {
        if (str != null && str.startsWith("_youtube_webm_")) {
            return true;
        }
        return false;
    }

    public static YoutubeCodec queryCodec(String str) {
        YoutubeCodec[] values;
        for (YoutubeCodec youtubeCodec : values()) {
            if (TextUtils.equals(str, youtubeCodec.getTag())) {
                return youtubeCodec;
            }
        }
        return null;
    }

    public String getAlias() {
        return this.alias;
    }

    public int getCodecId() {
        return this.codecId;
    }

    public String getMime() {
        return this.mime;
    }

    public int getOriginTag() {
        return this.originTag;
    }

    public int getQualityId() {
        return this.qualityId;
    }

    public int getRecommendBitrate() {
        return this.recommendBitrate;
    }

    public String getTag() {
        String str = this.mockTag;
        if (str != null) {
            return str;
        }
        return String.valueOf(this.originTag);
    }

    public int getUmpQuality() {
        Matcher matcher = QUALITY_PATTERN.matcher(this.alias);
        if (matcher.find()) {
            int a2 = mc5.a(matcher.group(1));
            if (a2 > 100) {
                return a2;
            }
            if (a2 == 2) {
                return 1440;
            }
            if (a2 == 4) {
                return 2160;
            }
            if (a2 == 8) {
                return 2880;
            }
            return 0;
        }
        return 0;
    }

    public boolean isAudio() {
        return this.mime.startsWith(MimeTypes.BASE_TYPE_AUDIO);
    }

    public boolean isNeedNativeMux() {
        return this.needNativeMux;
    }

    public boolean isUmpSupport() {
        for (YoutubeCodec youtubeCodec : UMP_SUPPORTED_CODEC) {
            if (this.originTag == youtubeCodec.originTag) {
                return true;
            }
        }
        return false;
    }

    public static int getMp3Bitrate(String str, int i) {
        YoutubeCodec[] values;
        for (YoutubeCodec youtubeCodec : values()) {
            if (TextUtils.equals(str, youtubeCodec.getAlias())) {
                return youtubeCodec.recommendBitrate;
            }
        }
        return i;
    }
}
