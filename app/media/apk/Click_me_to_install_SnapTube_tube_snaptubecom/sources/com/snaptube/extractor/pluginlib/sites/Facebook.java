package com.snaptube.extractor.pluginlib.sites;

import android.os.Build;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.sites.resources.SiteInjectCode;
import com.snaptube.video.videoextractor.impl.g;
import com.snaptube.video.videoextractor.net.HttpHeader;
import com.snaptube.video.videoextractor.net.HttpRequest;
import java.util.Arrays;
import java.util.List;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.ax5;
import o.gm3;
import o.h08;
import o.jn8;
import o.na3;
import o.pd3;
import o.su0;
import o.uz;
/* loaded from: classes3.dex */
public class Facebook extends jn8 {
    private static final int VERSION_CODE_726 = 72600000;
    private static Boolean supportCpuAbi;

    public Facebook() {
        super(SiteInjectCode.FACEBOOK, new g(getBackgroundWebExtractor()));
    }

    private void addZstdRequestParams(PageContext pageContext) {
        if (gm3.d().c().b() && supportCpuAbi()) {
            pageContext.n(HttpRequest.KEY_USE_HOST_APP_REQUEST, Boolean.TRUE);
            pageContext.n(HttpRequest.KEY_HTTP_PROTOCOL, HttpRequest.VALUE_HTTP_1_1);
            pageContext.n(HttpHeader.KEY_ACCEPT_ENCODING, "gzip,deflate,zstd");
        }
    }

    public static void buildVideoStandard(VideoInfo videoInfo) {
        StringBuilder sb = new StringBuilder();
        List<Format> allFormats = videoInfo.getAllFormats();
        if (su0.d(allFormats)) {
            allFormats = videoInfo.getFormats();
        }
        for (int i = 0; i < allFormats.size(); i++) {
            Format format = allFormats.get(i);
            String alias = format.getAlias();
            if (h08.b(alias)) {
                alias = format.getTag();
            }
            String codecStandard = format.getCodecStandard();
            sb.append(format.getMime());
            if (!h08.b(alias)) {
                sb.append("_");
                sb.append(alias);
            }
            if (!h08.b(codecStandard)) {
                sb.append("_");
                sb.append(codecStandard);
            }
            if (i < allFormats.size() - 1) {
                sb.append(RequestTimeModel.DELIMITER);
            }
        }
        videoInfo.putReportData("video_standard", sb.toString());
    }

    public static uz getBackgroundWebExtractor() {
        if (ax5.b() > VERSION_CODE_726) {
            return new uz();
        }
        return null;
    }

    private boolean supportCpuAbi() {
        boolean z;
        if (supportCpuAbi == null) {
            String arrays = Arrays.toString(Build.SUPPORTED_ABIS);
            if (!h08.b(arrays) && arrays.contains("arm64-v8a")) {
                z = true;
            } else {
                z = false;
            }
            supportCpuAbi = Boolean.valueOf(z);
        }
        return supportCpuAbi.booleanValue();
    }

    @Override // o.jn8, o.fg3, o.oa3
    public ExtractResult extract(PageContext pageContext, pd3 pd3Var) throws Exception {
        addZstdRequestParams(pageContext);
        ExtractResult extract = super.extract(pageContext, pd3Var);
        if (ExtractResult.l(extract)) {
            buildVideoStandard(extract.j());
        }
        return extract;
    }

    @Override // o.jn8, o.oa3
    public /* bridge */ /* synthetic */ WebResourceResponse shouldInterceptRequest(WebResourceRequest webResourceRequest) {
        return na3.a(this, webResourceRequest);
    }
}
