package o;

import android.net.Uri;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.wandoujia.base.config.GlobalConfig;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;
import o.ma2;
/* loaded from: classes4.dex */
public final class z36 implements ma2 {
    @Override // o.ma2
    public ExtractResult a(ma2.a aVar) {
        Object obj;
        String str;
        PageContext a;
        cr3.f(aVar, "chain");
        xa2 request = aVar.request();
        ExtractResult a2 = aVar.a(request);
        String str2 = null;
        if (request != null && (a = request.a()) != null) {
            obj = a.e("EXTRACT_POS");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (GlobalConfig.isRewriteVideoUrlEnabled() && str != null && str.length() != 0) {
            PageContext a3 = request.a();
            if (a3 != null) {
                str2 = a3.j();
            }
            if (b(str2)) {
                VideoInfo j = a2.j();
                cr3.e(j, "result.videoInfo");
                d(j, str);
                cr3.e(a2, DbParams.KEY_CHANNEL_RESULT);
                return a2;
            }
        }
        cr3.e(a2, DbParams.KEY_CHANNEL_RESULT);
        return a2;
    }

    public final boolean b(String str) {
        String g = og8.g(str);
        if (g != null && g.length() != 0) {
            for (String str2 : GlobalConfig.getPrivateVideoHosts()) {
                cr3.e(g, SiteExtractLog.INFO_HOST);
                cr3.e(str2, "item");
                if (StringsKt__StringsKt.R(g, str2, false, 2, null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void c(Format format, String str) {
        if (format == null) {
            return;
        }
        Uri n = og8.n(Uri.parse(format.getDownloadUrl()), "extract_pos");
        cr3.e(n, "removeQueryParameter(Uri…wnloadUrl), EXTRACT_TYPE)");
        format.setDownloadUrl(n.buildUpon().appendQueryParameter("extract_pos", str).toString());
    }

    public final void d(VideoInfo videoInfo, String str) {
        List<Format> formats = videoInfo.getFormats();
        if (formats != null) {
            for (Format format : formats) {
                c(format, str);
            }
        }
    }
}
