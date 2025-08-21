package o;

import android.os.Bundle;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.plugin.extension.util.YoutubeFormatUtils;
import com.snaptube.premium.log.ReportPropertyBuilder;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
/* loaded from: classes3.dex */
public final class wn0 {
    public static final wn0 a = new wn0();

    public static final void g(VideoInfo videoInfo, Format format, Bundle bundle) {
        cr3.f(videoInfo, "videoInfo");
        cr3.f(format, SnaptubeAdModel.KEY_FORMAT);
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Task");
        reportPropertyBuilder.setAction("choose_format");
        wn0 wn0Var = a;
        wn0Var.c(reportPropertyBuilder, format);
        wn0Var.e(reportPropertyBuilder, videoInfo);
        wn0Var.b(reportPropertyBuilder, bundle);
        reportPropertyBuilder.reportEvent();
    }

    public static final void j(Bundle bundle, Integer num, Boolean bool, VideoInfo videoInfo, Format format) {
        boolean z;
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Task");
        reportPropertyBuilder.setAction("click_choose_format_button");
        wn0 wn0Var = a;
        wn0Var.b(reportPropertyBuilder, bundle);
        wn0Var.e(reportPropertyBuilder, videoInfo);
        wn0Var.c(reportPropertyBuilder, format);
        reportPropertyBuilder.setProperty("trigger_tag", YoutubeFormatUtils.a.I(num));
        if (bool != null) {
            z = bool.booleanValue();
        } else {
            z = false;
        }
        reportPropertyBuilder.setProperty("is_batch_download", Boolean.valueOf(z));
        reportPropertyBuilder.reportEvent();
    }

    public static final void k(String str, Bundle bundle, VideoInfo videoInfo, Boolean bool) {
        List list;
        boolean g;
        boolean z;
        if (bundle != null) {
            cn0.r(bundle, "get_meta_count", Integer.valueOf(rp1.a.a(bundle)));
        }
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Task");
        reportPropertyBuilder.setAction("show_format_choose_view_new");
        wn0 wn0Var = a;
        wn0Var.b(reportPropertyBuilder, bundle);
        wn0Var.d(reportPropertyBuilder, str);
        if (videoInfo != null) {
            list = videoInfo.getFormats();
        } else {
            list = null;
        }
        if (list == null) {
            list = eb6.a.b(str);
        } else {
            cr3.e(list, "videoInfo?.formats ?: Qu…getDefaultFormats(source)");
        }
        if (videoInfo != null) {
            g = videoInfo.isYoutube();
        } else {
            g = jb9.g(str);
        }
        th6.a(reportPropertyBuilder, list, g);
        if (bool != null) {
            z = bool.booleanValue();
        } else {
            z = false;
        }
        reportPropertyBuilder.setProperty("is_batch_download", Boolean.valueOf(z));
        reportPropertyBuilder.reportEvent();
    }

    public static final void l(Bundle bundle, long j, String str) {
        cr3.f(str, "error");
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Task");
        reportPropertyBuilder.setAction("format_choose_view_new_loading_fail");
        a.b(reportPropertyBuilder, bundle);
        reportPropertyBuilder.setProperty(IntentUtil.DURATION, Long.valueOf(j));
        reportPropertyBuilder.setProperty("error", str);
        reportPropertyBuilder.reportEvent();
    }

    public static final void m(Bundle bundle, String str) {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Task");
        reportPropertyBuilder.setAction("click_format_choose_view_new_loading_fail_page_retry");
        a.b(reportPropertyBuilder, bundle);
        reportPropertyBuilder.setProperty("error", str);
        reportPropertyBuilder.reportEvent();
    }

    public static final void n(Bundle bundle, Boolean bool) {
        boolean z;
        if (bundle != null) {
            cn0.r(bundle, "get_meta_count", Integer.valueOf(rp1.a.a(bundle)));
        }
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Task");
        reportPropertyBuilder.setAction("show_more_format_choose_view");
        reportPropertyBuilder.setProperty("status", YoutubeFormatUtils.a.H());
        if (bool != null) {
            z = bool.booleanValue();
        } else {
            z = false;
        }
        reportPropertyBuilder.setProperty("is_batch_download", Boolean.valueOf(z));
        a.b(reportPropertyBuilder, bundle);
        reportPropertyBuilder.reportEvent();
    }

    public static final void o(boolean z) {
        String str;
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Task");
        if (z) {
            str = "click_format_choose_remember_my_choice_on";
        } else {
            str = "click_format_choose_remember_my_choice_off";
        }
        reportPropertyBuilder.setAction(str);
        reportPropertyBuilder.setProperty("status", YoutubeFormatUtils.a.H());
        reportPropertyBuilder.reportEvent();
    }

    public static final void p(boolean z, Bundle bundle, int i) {
        String str;
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Task");
        if (z) {
            str = "click_format_choose_view_new_page_select_all";
        } else {
            str = "click_format_choose_view_new_page_deselect_all";
        }
        reportPropertyBuilder.setAction(str);
        a.b(reportPropertyBuilder, bundle);
        reportPropertyBuilder.setProperty("task_amount", Integer.valueOf(i));
        reportPropertyBuilder.reportEvent();
    }

    public static final void q(Bundle bundle) {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Task");
        reportPropertyBuilder.setAction("format_choose_view_new_loading");
        a.b(reportPropertyBuilder, bundle);
        reportPropertyBuilder.reportEvent();
    }

    public final void a(nf3 nf3Var, String str) {
        String str2;
        if (gb9.i(str)) {
            str2 = "shorts_video";
        } else {
            str2 = "non_shorts_video";
        }
        nf3Var.setProperty("ytb_content_type", str2);
    }

    public final ReportPropertyBuilder b(ReportPropertyBuilder reportPropertyBuilder, Bundle bundle) {
        List o2;
        Map k;
        Map q;
        Object obj;
        String l;
        Map k2;
        Map q2;
        String str;
        String str2 = null;
        if (bundle != null && (k2 = cn0.k(bundle)) != null && (q2 = kotlin.collections.d.q(k2)) != null) {
            for (Map.Entry entry : q2.entrySet()) {
                Object key = entry.getKey();
                if (key instanceof String) {
                    str = (String) key;
                } else {
                    str = null;
                }
                if (str != null) {
                    reportPropertyBuilder.setProperty(str, entry.getValue());
                }
            }
        }
        if (bundle != null && (l = cn0.l(bundle)) != null) {
            reportPropertyBuilder.addAllProperties(l);
        }
        if (bundle != null && (k = cn0.k(bundle)) != null && (q = kotlin.collections.d.q(k)) != null && (obj = q.get("content_url")) != null) {
            if (!(obj instanceof String)) {
                obj = null;
            }
            String str3 = (String) obj;
            if (str3 != null) {
                str2 = str3;
                if (str2 != null && str2.length() != 0) {
                    d(reportPropertyBuilder, str2);
                }
                return reportPropertyBuilder;
            }
        }
        if (bundle != null && (o2 = cn0.o(bundle)) != null) {
            str2 = (String) CollectionsKt___CollectionsKt.a0(o2);
        }
        if (str2 != null) {
            d(reportPropertyBuilder, str2);
        }
        return reportPropertyBuilder;
    }

    public final nf3 c(nf3 nf3Var, Format format) {
        cr3.f(nf3Var, "<this>");
        if (format == null) {
            return nf3Var;
        }
        nf3Var.setProperty("format_tag", format.getTag());
        nf3Var.setProperty("file_extension", format.getExt());
        nf3Var.setProperty("file_type", f(format));
        nf3Var.setProperty("file_size", Long.valueOf(format.getSize() / 1024));
        return nf3Var;
    }

    public final nf3 d(nf3 nf3Var, String str) {
        nf3Var.setProperty("content_url", str);
        nf3Var.setProperty(SiteExtractLog.INFO_HOST, og8.j(str));
        a(nf3Var, str);
        return nf3Var;
    }

    public final nf3 e(nf3 nf3Var, VideoInfo videoInfo) {
        cr3.f(nf3Var, "<this>");
        if (videoInfo == null) {
            return nf3Var;
        }
        nf3Var.setProperty("title", videoInfo.getTitle());
        d(nf3Var, videoInfo.getSource());
        th6.a(nf3Var, videoInfo.getFormats(), videoInfo.isYoutube());
        return nf3Var;
    }

    public final String f(Format format) {
        if (format == null) {
            return "UNKNOWN";
        }
        if (format.getMime() == null && format.getExt() == null) {
            return "UNKNOWN";
        }
        if (format.isAudio()) {
            return "AUDIO";
        }
        if (format.isVideo()) {
            return "VIDEO";
        }
        if (!format.isImage()) {
            return "UNKNOWN";
        }
        return "IMAGE";
    }

    public final void h(VideoInfo videoInfo, Format format, Bundle bundle) {
        cr3.f(videoInfo, "videoInfo");
        cr3.f(format, SnaptubeAdModel.KEY_FORMAT);
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Task");
        reportPropertyBuilder.setAction("batch_choose_format");
        wn0 wn0Var = a;
        wn0Var.c(reportPropertyBuilder, format);
        wn0Var.e(reportPropertyBuilder, videoInfo);
        wn0Var.d(reportPropertyBuilder, videoInfo.getSource());
        wn0Var.b(reportPropertyBuilder, bundle);
        reportPropertyBuilder.setProperty("is_batch_download", Boolean.TRUE);
        reportPropertyBuilder.reportEvent();
    }

    public final void i(List list, Format format, Bundle bundle, int i) {
        String str;
        cr3.f(list, "sources");
        cr3.f(format, SnaptubeAdModel.KEY_FORMAT);
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Task");
        reportPropertyBuilder.setAction("click_batch_choose_format_total");
        wn0 wn0Var = a;
        wn0Var.c(reportPropertyBuilder, format);
        wn0Var.b(reportPropertyBuilder, bundle);
        if (list.isEmpty()) {
            str = null;
        } else {
            str = (String) list.get(0);
        }
        wn0Var.d(reportPropertyBuilder, str);
        reportPropertyBuilder.setProperty("task_amount", Integer.valueOf(i));
        reportPropertyBuilder.reportEvent();
    }
}
