package o;

import android.util.Log;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.sites.resources.SiteInjectCode;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.DetailPageRules;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.DownloadPartInfo;
import com.snaptube.video.videoextractor.model.SiteSupportRules;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public abstract class jn8 implements fg3 {
    private static final String TAG = "VideoExtractorAdapter";
    private final iu3 jsExtractHelper;
    private final DetailPageRules.SiteRules rules = a();
    private final in8 videoExtractor;

    public jn8(SiteInjectCode siteInjectCode, in8 in8Var) {
        this.videoExtractor = in8Var;
        this.jsExtractHelper = new iu3(siteInjectCode);
    }

    public static int c(ExtractException extractException) {
        int errorCode = extractException.getErrorCode();
        if (errorCode < 0) {
            errorCode = 0;
        }
        if (extractException.getCause() != null && (extractException.getCause() instanceof IOException)) {
            return 14;
        }
        return errorCode;
    }

    public static VideoInfo convert(com.snaptube.video.videoextractor.model.VideoInfo videoInfo) {
        if (videoInfo == null) {
            return null;
        }
        VideoInfo videoInfo2 = new VideoInfo();
        videoInfo2.setTitle(videoInfo.getTitle());
        videoInfo2.setThumbnailUrl(videoInfo.getThumbnail());
        videoInfo2.setDurationInSecond(videoInfo.getDuration());
        videoInfo2.setMetaKey(videoInfo.getMetaKey());
        videoInfo2.setExtractorType(videoInfo.getExtractType());
        videoInfo2.setMultiMedia(videoInfo.isMultiMedia());
        videoInfo2.setSource(videoInfo.getSource());
        videoInfo2.setArtist(videoInfo.getArtist());
        if (videoInfo.getDownloadInfoList() != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < videoInfo.getDownloadInfoList().size(); i++) {
                Format convert = convert(videoInfo.getDownloadInfoList().get(i), i);
                if (convert != null) {
                    arrayList.add(convert);
                }
            }
            videoInfo2.setFormats(arrayList);
        }
        if (videoInfo.getSingleVideoAllDownloadInfoList() != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < videoInfo.getSingleVideoAllDownloadInfoList().size(); i2++) {
                Format convert2 = convert(videoInfo.getSingleVideoAllDownloadInfoList().get(i2), i2);
                if (convert2 != null) {
                    arrayList2.add(convert2);
                }
            }
            videoInfo2.setAllFormats(arrayList2);
        }
        return videoInfo2;
    }

    public final DetailPageRules.SiteRules a() {
        ArrayList arrayList = new ArrayList();
        in8 in8Var = this.videoExtractor;
        if (in8Var instanceof com.snaptube.video.videoextractor.impl.a) {
            arrayList.add(((com.snaptube.video.videoextractor.impl.a) in8Var).h());
        }
        return new DetailPageRules.SiteRules(lm1.d(arrayList.toString()), arrayList);
    }

    public final com.snaptube.video.videoextractor.model.VideoInfo b(URI uri, Map map) {
        return kn8.j().c(uri, map, this.videoExtractor);
    }

    @Override // o.fg3, o.oa3
    public ExtractResult extract(PageContext pageContext, pd3 pd3Var) throws Exception {
        String[] f;
        String str;
        HashMap hashMap = new HashMap();
        SiteExtractLog siteExtractLog = new SiteExtractLog();
        for (String str2 : pageContext.f()) {
            hashMap.put(str2, pageContext.e(str2));
            siteExtractLog.putInfo(str2, pageContext.e(str2));
        }
        hashMap.put("enable_js_video_multi_parse", Boolean.valueOf(gm3.d().g().l()));
        ExtractResult extractResult = new ExtractResult();
        extractResult.r(pageContext);
        try {
            siteExtractLog.putInfo("url", pageContext.j());
            extractResult.u(convert(b(new URI(pageContext.j()), hashMap)));
            return extractResult;
        } catch (ExtractException e) {
            la2 extractInfo = e.getExtractInfo();
            if (extractInfo != null && extractInfo.b() != null && (str = (String) extractInfo.b().get("body")) != null) {
                siteExtractLog.putInfo("body", str);
            }
            siteExtractLog.putInfo(SiteExtractLog.INFO_EXTRACT_MSG, Log.getStackTraceString(e));
            com.snaptube.extractor.pluginlib.common.ExtractException extractException = new com.snaptube.extractor.pluginlib.common.ExtractException(c(e), e.getMessage(), e);
            extractException.setSiteExtractLog(siteExtractLog);
            throw extractException;
        } catch (URISyntaxException e2) {
            siteExtractLog.putInfo(SiteExtractLog.INFO_EXTRACT_MSG, Log.getStackTraceString(e2));
            throw new com.snaptube.extractor.pluginlib.common.ExtractException(1, "wrong uri syntax", siteExtractLog);
        }
    }

    @Override // o.fg3, o.ku3
    public JSONObject getInjectionCode(String str) throws Exception {
        return this.jsExtractHelper.getInjectionCode(str);
    }

    @Override // o.fg3, o.oa3
    public boolean hostMatches(String str) {
        return hostMatches(str, this.rules);
    }

    @Override // o.fg3, o.ku3
    public boolean isJavaScriptControlled(String str) {
        return this.jsExtractHelper.isJavaScriptControlled(str);
    }

    @Override // o.fg3, o.oa3
    public boolean isUrlSupported(String str) {
        return isUrlSupported(str, this.rules, false);
    }

    @Override // o.oa3
    public /* synthetic */ WebResourceResponse shouldInterceptRequest(WebResourceRequest webResourceRequest) {
        return na3.a(this, webResourceRequest);
    }

    @Override // o.fg3, o.oa3
    public boolean test(String str) {
        if (hostMatches(str) && isUrlSupported(str)) {
            return true;
        }
        return false;
    }

    public static boolean hostMatches(String str, DetailPageRules.SiteRules siteRules) {
        try {
            String host = new URI(zb8.c(str)).getHost();
            if (host != null) {
                String lowerCase = host.toLowerCase();
                for (SiteSupportRules siteSupportRules : siteRules.getSiteList()) {
                    if (md7.b(lowerCase, siteSupportRules)) {
                        return true;
                    }
                }
            }
        } catch (URISyntaxException unused) {
        }
        return false;
    }

    public static boolean isUrlSupported(String str, DetailPageRules.SiteRules siteRules, boolean z) {
        URI uri;
        try {
            if (z) {
                uri = new URI(zb8.c(str));
            } else {
                uri = new URI(str);
            }
            for (SiteSupportRules siteSupportRules : siteRules.getSiteList()) {
                if (md7.c(uri, siteSupportRules)) {
                    return true;
                }
            }
        } catch (URISyntaxException unused) {
        }
        return false;
    }

    public static Format convert(DownloadInfo downloadInfo, int i) {
        List<DownloadPartInfo> partList;
        if (downloadInfo != null && (partList = downloadInfo.getPartList()) != null && !partList.isEmpty()) {
            DownloadPartInfo downloadPartInfo = partList.get(0);
            if (downloadPartInfo != null && downloadPartInfo.getUrlList().size() > 0) {
                Format format = new Format();
                format.setDownloadUrl(downloadPartInfo.getUrlList().get(0));
                format.setPlayUrl(downloadPartInfo.getUrlList().get(0));
                format.setHeaders(Format.convertHeaders(downloadPartInfo.getHeaders()));
                format.setTag(downloadInfo.getTag());
                format.setAlias(downloadInfo.getAlias());
                format.setSize(downloadInfo.getSize());
                format.setExt(downloadInfo.getFormatExt());
                format.setThumbnail(downloadInfo.getThumbnail());
                if (downloadInfo.getCodec() != null) {
                    format.setCodec(downloadInfo.getCodec().intValue());
                }
                format.setCodecStandard(downloadInfo.getCodecStandard());
                if (yw5.c("format_thumbnail") && yw5.d(format.getTag())) {
                    format.setThumbnail(yw5.a(format));
                    format.setTag(String.format("format:%d", Integer.valueOf(i)));
                }
                return format;
            }
            Log.e(TAG, "Invalid part");
        }
        return null;
    }
}
