package com.snaptube.premium.utils;

import android.text.TextUtils;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.dataadapter.youtube.BaseYoutubeDataAdapter;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.snaptube.mixed_list.util.VideoSource;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.taskManager.M4a2Mp3Task;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import o.bo6;
import o.bw2;
import o.hb9;
import o.og8;
import o.ql5;
import o.zn0;
/* loaded from: classes4.dex */
public abstract class BatchDownloadUtil {
    public static final HashSet a = new HashSet<String>() { // from class: com.snaptube.premium.utils.BatchDownloadUtil.1
        {
            add("mp3_70k");
            add("mp3_160k");
            add("mp3_320k");
        }
    };
    public static final Comparator b = new a();

    /* loaded from: classes4.dex */
    public class a implements Comparator {
        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(Format format, Format format2) {
            return Integer.signum(format.getQuality() - format2.getQuality());
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[VideoSource.values().length];
            b = iArr;
            try {
                iArr[VideoSource.VIMEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[VideoSource.FACEBOOK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[VideoSource.INSTAGRAM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[VideoSource.MUSICALLY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[VideoSource.YOUTUBE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[YoutubeCodec.values().length];
            a = iArr2;
            try {
                iArr2[YoutubeCodec.MP3_50K.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[YoutubeCodec.MP3_70K.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[YoutubeCodec.MP3_128K.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[YoutubeCodec.MP3_256K.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[YoutubeCodec.MP3_MOCK_256K_WITH_WEBM_160.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[YoutubeCodec.MP3_MOCK_320K_WITH_M4A_256.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[YoutubeCodec.MP3_MOCK_320K_WITH_WEBM_256.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[YoutubeCodec.MP3_MOCK_320K_WITH_WEBM_160.ordinal()] = 8;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[YoutubeCodec.M4A_128K.ordinal()] = 9;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[YoutubeCodec.MP3_160K.ordinal()] = 10;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    public static Format a(VideoSource videoSource, Format format) {
        List<Format> f;
        Format format2 = null;
        if (videoSource != null && videoSource != VideoSource.UNKNOWN && format != null) {
            if (format.isAudio()) {
                f = c(videoSource, 0.0f);
            } else {
                f = f(videoSource, 0.0f);
            }
            Format format3 = null;
            int i = Integer.MAX_VALUE;
            int i2 = Integer.MAX_VALUE;
            for (Format format4 : f) {
                int abs = Math.abs(format.getQuality() - format4.getQuality());
                if (abs < i) {
                    format3 = format4;
                    i = abs;
                }
                if (abs < i2 && TextUtils.equals(format.getMime(), format4.getMime())) {
                    format2 = format4;
                    i2 = abs;
                }
            }
            if (format2 == null) {
                format2 = format3;
            }
            if (format2 != null) {
                format2.setSize(format.getSize());
            }
        }
        return format2;
    }

    public static Format b(String str, Format format) {
        return a(VideoSource.parseSource(str), format);
    }

    public static List c(VideoSource videoSource, float f) {
        LinkedList linkedList = new LinkedList();
        if (b.b[videoSource.ordinal()] == 5) {
            long j = 0.94f * f * 1048576.0f;
            linkedList.add(new Format.Builder(YoutubeCodec.M4A_128K).g(j).d("m4a").a());
            if (!Config.Z2()) {
                linkedList.add(new Format.Builder(YoutubeCodec.M4A_256K).g(f * 1.9f * 1048576.0f).d("m4a").a());
            }
            if (M4a2Mp3Task.isSupported()) {
                linkedList.add(new Format.Builder(YoutubeCodec.MP3_128K).g(j).d("mp3").a());
                if (!Config.Z2()) {
                    linkedList.add(new Format.Builder(YoutubeCodec.MP3_256K).g(f * 1.9f * 1048576.0f).d("mp3").a());
                }
            }
        }
        return linkedList;
    }

    public static List d(float f) {
        Set p = Config.p();
        LinkedList linkedList = new LinkedList();
        if (p.contains("mp3_70k")) {
            linkedList.add(new Format.Builder(YoutubeCodec.MP3_70K).g(0.52f * f * 1048576.0f).d("mp3").a());
        }
        long j = 0.94f * f * 1048576.0f;
        linkedList.add(new Format.Builder(YoutubeCodec.MP3_128K).g(j).d("mp3").a());
        linkedList.add(new Format.Builder(YoutubeCodec.M4A_128K).g(j).d("m4a").h("140").a());
        if (p.contains("mp3_160k")) {
            linkedList.add(new Format.Builder(YoutubeCodec.MP3_160K).g(1.2f * f * 1048576.0f).d("mp3").a());
        }
        if (p.contains("mp3_320k")) {
            linkedList.add(new Format.Builder(YoutubeCodec.MP3_MOCK_320K_WITH_WEBM_160).g(f * 2.4f * 1048576.0f).d("mp3").a());
        }
        return linkedList;
    }

    public static List e(float f) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(new Format.Builder(YoutubeCodec.GP3_240P).g(1.6f * f * 1048576.0f).d(DownloadInfo.EXT_MP4).h("_youtube_hd_240p").a());
        linkedList.add(new Format.Builder(YoutubeCodec.MP4_360P).g(5.1f * f * 1048576.0f).d(DownloadInfo.EXT_MP4).a());
        linkedList.add(new Format.Builder(YoutubeCodec.MP4_480P).g(6.6f * f * 1048576.0f).d(DownloadInfo.EXT_MP4).h("_youtube_hd_480p").a());
        linkedList.add(new Format.Builder(YoutubeCodec.MP4_720P).g(15.5f * f * 1048576.0f).d(DownloadInfo.EXT_MP4).a());
        linkedList.add(new Format.Builder(YoutubeCodec.MP4_1080P).g(f * 23.0f * 1048576.0f).d(DownloadInfo.EXT_MP4).a());
        return linkedList;
    }

    public static List f(VideoSource videoSource, float f) {
        LinkedList linkedList = new LinkedList();
        int i = b.b[videoSource.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            linkedList.add(new Format.Builder(YoutubeCodec.GP3_144P).g(0.6f * f * 1048576.0f).d(DownloadInfo.EXT_MP4).a());
                            linkedList.add(new Format.Builder(YoutubeCodec.GP3_240P).g(1.6f * f * 1048576.0f).d(DownloadInfo.EXT_MP4).a());
                            linkedList.add(new Format.Builder(YoutubeCodec.MP4_360P).g(5.1f * f * 1048576.0f).d(DownloadInfo.EXT_MP4).a());
                            linkedList.add(new Format.Builder(YoutubeCodec.MP4_480P).g(6.6f * f * 1048576.0f).d(DownloadInfo.EXT_MP4).a());
                            linkedList.add(new Format.Builder(YoutubeCodec.MP4_720P).g(15.5f * f * 1048576.0f).d(DownloadInfo.EXT_MP4).a());
                            linkedList.add(new Format.Builder(YoutubeCodec.MP4_720P_60FPS).g(19.0f * f * 1048576.0f).d(DownloadInfo.EXT_MP4).a());
                            linkedList.add(new Format.Builder(YoutubeCodec.MP4_1080P).g(23.0f * f * 1048576.0f).d(DownloadInfo.EXT_MP4).a());
                            linkedList.add(new Format.Builder(YoutubeCodec.MP4_1080P_60FPS).g(f * 36.7f * 1048576.0f).d(DownloadInfo.EXT_MP4).a());
                        }
                    } else {
                        linkedList.add(new Format.Builder(YoutubeCodec.MP4_540P_MUSICALLY).g(f * 6.6f * 1048576.0f).d(DownloadInfo.EXT_MP4).a());
                    }
                } else {
                    linkedList.add(new Format.Builder(YoutubeCodec.MP4_480P_INS).g(f * 6.6f * 1048576.0f).d(DownloadInfo.EXT_MP4).a());
                }
            } else {
                linkedList.add(new Format.Builder(YoutubeCodec.MP4_400P_FACEBOOK).g(f * 5.1f * 1048576.0f).d(DownloadInfo.EXT_MP4).a());
            }
        } else {
            linkedList.add(new Format.Builder(YoutubeCodec.MP4_360P_VIMEO).g(5.1f * f * 1048576.0f).d(DownloadInfo.EXT_MP4).a());
            linkedList.add(new Format.Builder(YoutubeCodec.MP4_540P_VIMEO).g(10.9f * f * 1048576.0f).d(DownloadInfo.EXT_MP4).a());
            linkedList.add(new Format.Builder(YoutubeCodec.MP4_720P_VIMEO).g(15.5f * f * 1048576.0f).d(DownloadInfo.EXT_MP4).a());
            linkedList.add(new Format.Builder(YoutubeCodec.MP4_1080P_VIMEO).g(f * 23.0f * 1048576.0f).d(DownloadInfo.EXT_MP4).a());
        }
        return linkedList;
    }

    public static List g(float f) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(new Format.Builder(YoutubeCodec.MP3_50K).g(0.37f * f * 1048576.0f).d("mp3").a());
        linkedList.add(new Format.Builder(YoutubeCodec.MP3_70K).g(0.52f * f * 1048576.0f).d("mp3").a());
        long j = 0.94f * f * 1048576.0f;
        linkedList.add(new Format.Builder(YoutubeCodec.MP3_128K).g(j).d("mp3").a());
        linkedList.add(new Format.Builder(YoutubeCodec.M4A_128K).g(j).d("m4a").h("140").a());
        linkedList.add(new Format.Builder(YoutubeCodec.MP3_160K).g(1.2f * f * 1048576.0f).d("mp3").a());
        linkedList.add(new Format.Builder(YoutubeCodec.MP3_MOCK_320K_WITH_WEBM_160).g(f * 2.4f * 1048576.0f).d("mp3").a());
        return linkedList;
    }

    public static long h(YoutubeCodec youtubeCodec, float f) {
        float f2 = 0.94f;
        switch (b.a[youtubeCodec.ordinal()]) {
            case 1:
                f2 = 0.37f;
                break;
            case 2:
                f2 = 0.52f;
                break;
            case 3:
            case 9:
                break;
            case 4:
            case 5:
                f2 = 1.9f;
                break;
            case 6:
            case 7:
            case 8:
                f2 = 2.4f;
                break;
            case 10:
                f2 = 1.2f;
                break;
            default:
                f2 = 0.0f;
                break;
        }
        return f * f2 * 1048576.0f;
    }

    public static void i(List list, Format format, String str, String str2, String str3, String str4) {
        float size = list.size();
        bw2.k(format.getTag());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ql5 ql5Var = (ql5) it2.next();
            VideoInfo videoInfo = (VideoInfo) ql5Var.a;
            Format format2 = (Format) ql5Var.b;
            ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
            reportPropertyBuilder.setEventName("Task").setAction("batch_choose_format").setProperty("format_tag", bw2.k(format2.getTag())).setProperty("file_extension", format2.getExt()).setProperty("file_type", zn0.a.a(format2)).setProperty("content_url", videoInfo.getSource()).setProperty("content_id", hb9.k(videoInfo.getSource())).setProperty(IntentUtil.DURATION, Long.valueOf(videoInfo.getDurationInSecond())).setProperty("title", videoInfo.getTitle()).setProperty("scenes", str4).setProperty("task_amount", Float.valueOf(size)).setProperty("position_source", str).setProperty(BaseYoutubeDataAdapter.YTB_PLAYLIST, str2).setProperty("list_url", str3).setProperty(SiteExtractLog.INFO_HOST, og8.j(videoInfo.getSource()));
            bo6.K().g(reportPropertyBuilder);
        }
    }

    public static List j(List list) {
        LinkedList linkedList = new LinkedList();
        if (list != null && !list.isEmpty()) {
            HashSet hashSet = new HashSet();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Format format = (Format) it2.next();
                if (!hashSet.contains(format.getAlias())) {
                    hashSet.add(format.getAlias());
                    linkedList.add(format);
                }
            }
        }
        return linkedList;
    }

    public static List k(List list, boolean z) {
        String str;
        if (list != null && !list.isEmpty()) {
            list = j(list);
            Collections.sort(list, b);
            Format format = new Format();
            if (z) {
                str = "category_audio";
            } else {
                str = "category_video";
            }
            format.setTag(str);
            list.add(0, format);
        }
        return list;
    }
}
