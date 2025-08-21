package com.snaptube.video.videoextractor.impl.google;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import o.bd7;
import o.h08;
import org.mozilla.javascript.Token;
/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum ITAG_22 uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:444)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:391)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:320)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:258)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes4.dex */
public final class GoogleDriveCodec implements bd7 {
    private static final /* synthetic */ GoogleDriveCodec[] $VALUES;
    public static final GoogleDriveCodec ITAG_17;
    public static final GoogleDriveCodec ITAG_18;
    public static final GoogleDriveCodec ITAG_22;
    public static final GoogleDriveCodec ITAG_34;
    public static final GoogleDriveCodec ITAG_35;
    public static final GoogleDriveCodec ITAG_37;
    public static final GoogleDriveCodec ITAG_38;
    public static final GoogleDriveCodec ITAG_43;
    public static final GoogleDriveCodec ITAG_44;
    public static final GoogleDriveCodec ITAG_45;
    public static final GoogleDriveCodec ITAG_46;
    public static final GoogleDriveCodec ITAG_5;
    public static final GoogleDriveCodec ITAG_59;
    public static final GoogleDriveCodec ITAG_6;
    public static final GoogleDriveCodec ITAG_78;
    private final String aCodec;
    private final Integer abr;
    private final String ext;
    private final Integer height;
    private final int id;
    private final String vCodec;
    private final Integer width;

    static {
        GoogleDriveCodec googleDriveCodec = new GoogleDriveCodec("ITAG_5", 0, 5, "flv", 400, 240, "mp3", 64, "h263");
        ITAG_5 = googleDriveCodec;
        GoogleDriveCodec googleDriveCodec2 = new GoogleDriveCodec("ITAG_6", 1, 6, "flv", 450, 270, "mp3", 64, "h263");
        ITAG_6 = googleDriveCodec2;
        GoogleDriveCodec googleDriveCodec3 = new GoogleDriveCodec("ITAG_17", 2, 17, "3gp", 176, Integer.valueOf((int) Token.DOTDOT), "aac", 24, "mp4v");
        ITAG_17 = googleDriveCodec3;
        GoogleDriveCodec googleDriveCodec4 = new GoogleDriveCodec("ITAG_18", 3, 18, DownloadInfo.EXT_MP4, 640, 360, "aac", 96, "h264");
        ITAG_18 = googleDriveCodec4;
        Integer valueOf = Integer.valueOf((int) PsExtractor.AUDIO_STREAM);
        GoogleDriveCodec googleDriveCodec5 = new GoogleDriveCodec("ITAG_22", 4, 22, DownloadInfo.EXT_MP4, 1280, 720, "aac", valueOf, "h264");
        ITAG_22 = googleDriveCodec5;
        GoogleDriveCodec googleDriveCodec6 = new GoogleDriveCodec("ITAG_34", 5, 34, "flv", 640, 360, "aac", 128, "h264");
        ITAG_34 = googleDriveCodec6;
        GoogleDriveCodec googleDriveCodec7 = new GoogleDriveCodec("ITAG_35", 6, 35, "flv", 854, 480, "aac", 128, "h264");
        ITAG_35 = googleDriveCodec7;
        GoogleDriveCodec googleDriveCodec8 = new GoogleDriveCodec("ITAG_37", 7, 37, DownloadInfo.EXT_MP4, 1920, 1080, "aac", valueOf, "h264");
        ITAG_37 = googleDriveCodec8;
        GoogleDriveCodec googleDriveCodec9 = new GoogleDriveCodec("ITAG_38", 8, 38, DownloadInfo.EXT_MP4, 4096, 3072, "aac", valueOf, "h264");
        ITAG_38 = googleDriveCodec9;
        GoogleDriveCodec googleDriveCodec10 = new GoogleDriveCodec("ITAG_43", 9, 43, "webm", 640, 360, "vorbis", 128, "vp8");
        ITAG_43 = googleDriveCodec10;
        GoogleDriveCodec googleDriveCodec11 = new GoogleDriveCodec("ITAG_44", 10, 44, "webm", 854, 480, "vorbis", 128, "vp8");
        ITAG_44 = googleDriveCodec11;
        GoogleDriveCodec googleDriveCodec12 = new GoogleDriveCodec("ITAG_45", 11, 45, "webm", 1280, 720, "vorbis", valueOf, "vp8");
        ITAG_45 = googleDriveCodec12;
        GoogleDriveCodec googleDriveCodec13 = new GoogleDriveCodec("ITAG_46", 12, 46, "webm", 1920, 1080, "vorbis", valueOf, "vp8");
        ITAG_46 = googleDriveCodec13;
        GoogleDriveCodec googleDriveCodec14 = new GoogleDriveCodec("ITAG_59", 13, 59, DownloadInfo.EXT_MP4, 854, 480, "aac", 128, "h264");
        ITAG_59 = googleDriveCodec14;
        GoogleDriveCodec googleDriveCodec15 = new GoogleDriveCodec("ITAG_78", 14, 78, DownloadInfo.EXT_MP4, 854, 480, "aac", 128, "h264");
        ITAG_78 = googleDriveCodec15;
        $VALUES = new GoogleDriveCodec[]{googleDriveCodec, googleDriveCodec2, googleDriveCodec3, googleDriveCodec4, googleDriveCodec5, googleDriveCodec6, googleDriveCodec7, googleDriveCodec8, googleDriveCodec9, googleDriveCodec10, googleDriveCodec11, googleDriveCodec12, googleDriveCodec13, googleDriveCodec14, googleDriveCodec15};
    }

    private GoogleDriveCodec(String str, int i, int i2, String str2, Integer num, Integer num2, String str3, Integer num3, String str4) {
        this.id = i2;
        this.ext = str2;
        this.width = num;
        this.height = num2;
        this.aCodec = str3;
        this.abr = num3;
        this.vCodec = str4;
    }

    public static GoogleDriveCodec fromId(String str) {
        GoogleDriveCodec[] values;
        for (GoogleDriveCodec googleDriveCodec : values()) {
            if (h08.a(String.valueOf(googleDriveCodec.id), str)) {
                return googleDriveCodec;
            }
        }
        return null;
    }

    public static GoogleDriveCodec valueOf(String str) {
        return (GoogleDriveCodec) Enum.valueOf(GoogleDriveCodec.class, str);
    }

    public static GoogleDriveCodec[] values() {
        return (GoogleDriveCodec[]) $VALUES.clone();
    }

    public String getACodec() {
        return this.aCodec;
    }

    public Integer getAbr() {
        return this.abr;
    }

    @Override // o.bd7
    public String getAlias() {
        return this.height + "P";
    }

    public String getExt() {
        return this.ext;
    }

    public Integer getHeight() {
        return this.height;
    }

    @Override // o.bd7
    public int getId() {
        return this.id;
    }

    @Override // o.bd7
    public String getMime() {
        return "video/" + this.ext;
    }

    @Override // o.bd7
    public String getTag() {
        return "itag_" + this.id;
    }

    public String getVCodec() {
        return this.vCodec;
    }

    public Integer getWidth() {
        return this.width;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i;
        int i2;
        String str;
        Integer valueOf = Integer.valueOf(this.id);
        String str2 = this.ext;
        Integer num = this.width;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        Integer valueOf2 = Integer.valueOf(i);
        Integer num2 = this.height;
        if (num2 != null) {
            i2 = num2.intValue();
        } else {
            i2 = 0;
        }
        Integer valueOf3 = Integer.valueOf(i2);
        String str3 = this.aCodec;
        if (this.abr != null) {
            str = this.abr + "kbps";
        } else {
            str = "N/A";
        }
        return String.format("itag=%d, ext=%s, %dx%d, acodec=%s, abr=%s, vcodec=%s", valueOf, str2, valueOf2, valueOf3, str3, str, this.vCodec);
    }
}
