package o;

import android.text.TextUtils;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.common.ExtractException;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.premium.extractor.ktx.ExtractResultKt;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.List;
import o.ma2;
/* loaded from: classes4.dex */
public class kb2 implements ma2 {
    @Override // o.ma2
    public ExtractResult a(ma2.a aVar) {
        ExtractResult d;
        xa2 request = aVar.request();
        final PageContext a = request.a();
        boolean c = request.c();
        final pd3 b = request.b();
        if (!c && (d = d(a, a.j())) != null) {
            d.j().setExtractFrom(VideoInfo.ExtractFrom.CACHE);
            return d;
        } else if (z35.B(GlobalConfig.getAppContext())) {
            request.e(new pd3() { // from class: o.jb2
                @Override // o.pd3
                public final void a(ExtractResult extractResult) {
                    kb2.this.f(a, b, extractResult);
                }
            });
            ExtractResult a2 = aVar.a(request);
            if (h(a, a2)) {
                if (gb2.c(a.j())) {
                    return ExtractResultKt.a(a2);
                }
                return a2;
            }
            return null;
        } else {
            throw new ExtractException(3, "network is not connected");
        }
    }

    public final void c(PageContext pageContext, VideoInfo videoInfo) {
        if (TextUtils.isEmpty(videoInfo.getSource())) {
            videoInfo.setSource(pageContext.j());
        }
        if (TextUtils.isEmpty(videoInfo.getTitle())) {
            videoInfo.setTitle(pageContext.i("title"));
        }
        if (TextUtils.isEmpty(videoInfo.getThumbnailUrl())) {
            videoInfo.setThumbnailUrl(pageContext.i("thumbnail_url"));
        }
        if (videoInfo.getDurationInSecond() == 0 && pageContext.e(IntentUtil.DURATION) != null) {
            videoInfo.setDurationInSecond(lc5.e(pageContext.i(IntentUtil.DURATION)));
        }
    }

    public final ExtractResult d(PageContext pageContext, String str) {
        ib2 ib2Var = ib2.b;
        ExtractResult b = ib2Var.b(str);
        if (b == null) {
            return null;
        }
        if (!VideoInfo.isVideoInfoValid(b.j())) {
            ProductionEnv.w("ExtractorCacheIntercept", "invalid video info is cached");
            ib2Var.f(str);
            return null;
        } else if (!g(pageContext, b)) {
            return null;
        } else {
            return b;
        }
    }

    public final boolean e(PageContext pageContext, VideoInfo videoInfo) {
        if (pageContext == null || videoInfo == null || !videoInfo.isValid()) {
            return true;
        }
        List<Format> formats = videoInfo.getFormats();
        if (ru0.c(formats)) {
            return true;
        }
        for (Format format : formats) {
            if (format != null) {
                long expireTime = format.getExpireTime();
                if (expireTime > 0 && (expireTime - 60) * 1000 <= System.currentTimeMillis()) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    public final /* synthetic */ void f(PageContext pageContext, pd3 pd3Var, ExtractResult extractResult) {
        if (h(pageContext, extractResult) && pd3Var != null) {
            pd3Var.a(extractResult);
        }
    }

    public final boolean g(PageContext pageContext, ExtractResult extractResult) {
        VideoInfo j = extractResult.j();
        if (j == null) {
            return false;
        }
        return !e(pageContext, j);
    }

    public final boolean h(PageContext pageContext, ExtractResult extractResult) {
        VideoInfo videoInfo;
        String j = pageContext.j();
        if (TextUtils.isEmpty(j)) {
            return false;
        }
        if (extractResult != null) {
            videoInfo = extractResult.j();
        } else {
            videoInfo = null;
        }
        if (videoInfo == null) {
            return false;
        }
        c(pageContext, videoInfo);
        if (!VideoInfo.isVideoInfoValid(videoInfo)) {
            return false;
        }
        if (videoInfo.getExtractFrom() != VideoInfo.ExtractFrom.NETWORK && videoInfo.getExtractFrom() != VideoInfo.ExtractFrom.ADDON) {
            return false;
        }
        ib2.b.d(j, extractResult);
        return true;
    }
}
