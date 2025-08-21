package o;

import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeBatchChooseFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.youtubemode.FormatWrap;
import com.snaptube.plugin.extension.nonlifecycle.youtubemode.YoutubeFormatBean;
import com.snaptube.plugin.extension.util.YoutubeFormatUtils;
import com.snaptube.premium.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes3.dex */
public abstract class sp2 {
    public static final Map a = new LinkedHashMap();
    public static final Map b = new LinkedHashMap();

    public static final YoutubeFormatBean a(FormatWrap formatWrap) {
        cr3.f(formatWrap, "formatWrap");
        String h = dq2.h(formatWrap);
        b.put(h, formatWrap);
        return (YoutubeFormatBean) f(a, h, new YoutubeFormatBean(dq2.t(formatWrap), dq2.h(formatWrap), dq2.f(formatWrap), formatWrap.getLabel(), formatWrap.getInfo(), formatWrap.getFormat(), formatWrap.getYoutubeCodec()));
    }

    public static final YoutubeFormatBean b(String str) {
        cr3.f(str, "formatTag");
        return a(i(str));
    }

    public static final List c(List list, long j, String str) {
        cr3.f(list, "source");
        ArrayList arrayList = new ArrayList();
        List a2 = wp2.a(list, j);
        cr3.e(a2, "filterAudio(source, durationInSecond)");
        arrayList.addAll(a2);
        List d = wp2.d(list, str);
        cr3.e(d, "filterVideo(source, url)");
        arrayList.addAll(d);
        List c = wp2.c(list);
        cr3.e(c, "filterImage(source)");
        arrayList.addAll(c);
        return arrayList;
    }

    public static final List d(VideoInfo videoInfo, String str, vu2 vu2Var) {
        cr3.f(videoInfo, "<this>");
        cr3.f(vu2Var, "transform");
        if (videoInfo.getFormats() == null) {
            return vu0.j();
        }
        List<Format> formats = videoInfo.getFormats();
        cr3.e(formats, "formats");
        List<Object> c = c(formats, videoInfo.getDurationInSecond(), str);
        ArrayList arrayList = new ArrayList(wu0.t(c, 10));
        for (Object obj : c) {
            arrayList.add(vu2Var.invoke(obj));
        }
        return arrayList;
    }

    public static final VideoInfo e(VideoInfo videoInfo) {
        cr3.f(videoInfo, "source");
        s99.h(videoInfo);
        return videoInfo;
    }

    public static final Object f(Map map, Object obj, Object obj2) {
        if (map.containsKey(obj)) {
            Object obj3 = map.get(obj);
            if (obj3 != null) {
                return obj3;
            }
            return obj2;
        }
        map.put(obj, obj2);
        return obj2;
    }

    public static final boolean g(Format format) {
        return YoutubeFormatUtils.a.C(format.getTag());
    }

    public static final Format h(YoutubeCodec youtubeCodec) {
        cr3.f(youtubeCodec, "youtubeCodec");
        Format a2 = new Format.Builder(youtubeCodec).d(dq2.b(youtubeCodec)).a();
        cr3.e(a2, "Builder(youtubeCodec).se…utubeCodec.ext()).build()");
        return a2;
    }

    public static final FormatWrap i(String str) {
        Integer num;
        cr3.f(str, "formatTag");
        FormatWrap formatWrap = (FormatWrap) b.get(k(str));
        YoutubeCodec j = j(str);
        if (formatWrap == null) {
            Format h = h(j);
            if (j.getRecommendBitrate() >= YoutubeCodec.MP4_1080P.getRecommendBitrate()) {
                num = Integer.valueOf((int) R.string.video_1080p_description);
            } else {
                num = null;
            }
            formatWrap = new FormatWrap(h, j, null, num, 0.0f);
        }
        return formatWrap;
    }

    public static final YoutubeCodec j(String str) {
        cr3.f(str, "formatTag");
        YoutubeCodec queryCodec = YoutubeCodec.queryCodec(str);
        if (queryCodec == null && (queryCodec = YoutubeCodec.getMockCodec(str)) == null) {
            queryCodec = YoutubeCodec.getOriginCodec(str);
        }
        if (queryCodec == null) {
            return YoutubeCodec.MP3_70K;
        }
        return queryCodec;
    }

    public static final String k(String str) {
        if (str != null) {
            return dq2.g(j(str));
        }
        return null;
    }

    public static final YoutubeBatchChooseFormatViewModel.YoutubeBatchFormatViewModel l(FormatWrap formatWrap, List list, List list2, List list3, float f) {
        cr3.f(formatWrap, "<this>");
        cr3.f(list3, "sources");
        YoutubeFormatBean a2 = a(formatWrap);
        int icon = a2.getIcon();
        Integer label = a2.getLabel();
        Integer info = a2.getInfo();
        Format format = formatWrap.getFormat();
        format.setSize(formatWrap.getBatchSize() * f);
        dd8 dd8Var = dd8.a;
        return new YoutubeBatchChooseFormatViewModel.YoutubeBatchFormatViewModel(list3, list, list2, "", icon, label, info, format, a2.getQualityType(), dq2.o(formatWrap));
    }

    public static final YoutubeFormatViewModel m(Format format, VideoInfo videoInfo) {
        String str;
        cr3.f(format, "<this>");
        String tag = format.getTag();
        cr3.e(tag, Format.Fields.TAG);
        YoutubeFormatBean b2 = b(tag);
        if (videoInfo != null) {
            str = videoInfo.getSource();
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        } else {
            cr3.e(str, "videoInfo?.source ?: \"\"");
        }
        return new YoutubeFormatViewModel(str, b2.getIcon(), b2.getLabel(), b2.getInfo(), format, b2.getQualityType(), g(format), videoInfo);
    }

    public static final YoutubeFormatViewModel n(FormatWrap formatWrap, VideoInfo videoInfo) {
        String str;
        cr3.f(formatWrap, "<this>");
        YoutubeFormatBean a2 = a(formatWrap);
        if (videoInfo != null) {
            str = videoInfo.getSource();
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        } else {
            cr3.e(str, "videoInfo?.source ?: \"\"");
        }
        return new YoutubeFormatViewModel(str, a2.getIcon(), a2.getLabel(), a2.getInfo(), formatWrap.getFormat(), a2.getQualityType(), dq2.o(formatWrap), videoInfo);
    }

    public static final YoutubeFormatViewModel o(YoutubeFormatBean youtubeFormatBean, String str) {
        cr3.f(youtubeFormatBean, "<this>");
        cr3.f(str, "formatTag");
        YoutubeCodec queryCodec = YoutubeCodec.queryCodec(str);
        if (queryCodec == null) {
            return null;
        }
        int icon = youtubeFormatBean.getIcon();
        Integer label = youtubeFormatBean.getLabel();
        Integer info = youtubeFormatBean.getInfo();
        Format a2 = new Format.Builder(queryCodec).a();
        cr3.e(a2, "Builder(youtubeCodec).build()");
        return new YoutubeFormatViewModel("", icon, label, info, a2, youtubeFormatBean.getQualityType(), true, null);
    }

    public static /* synthetic */ YoutubeFormatViewModel p(FormatWrap formatWrap, VideoInfo videoInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            videoInfo = null;
        }
        return n(formatWrap, videoInfo);
    }
}
