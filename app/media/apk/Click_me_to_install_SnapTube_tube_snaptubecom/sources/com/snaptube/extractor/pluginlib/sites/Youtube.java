package com.snaptube.extractor.pluginlib.sites;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.dataadapter.youtube.Constants;
import com.snaptube.extractor.pluginlib.common.ExtractException;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.models.YTServerAbrStream;
import com.snaptube.extractor.pluginlib.sites.resources.SiteInjectCode;
import com.snaptube.extractor.pluginlib.youtube.ClientConfig;
import com.snaptube.extractor.pluginlib.youtube.Parser;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import o.ad7;
import o.ax5;
import o.ba9;
import o.c99;
import o.ca9;
import o.cb9;
import o.ct1;
import o.d78;
import o.db9;
import o.ga2;
import o.gm3;
import o.hb9;
import o.n53;
import o.n69;
import o.nb4;
import o.nm4;
import o.om4;
import o.pa9;
import o.pd3;
import o.qf3;
import o.ra2;
import o.su0;
import o.v89;
import o.zw5;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class Youtube extends ad7 {
    public final Parser h;
    public final qf3 i;
    public final db9 j;

    /* loaded from: classes3.dex */
    public static class IgnoreException extends Exception {
        public IgnoreException(String str) {
            super(str);
        }
    }

    /* loaded from: classes3.dex */
    public static class YoutubeVideoInfo extends VideoInfo {
        public String a;
        public String b;
        public String c;
        public boolean d;

        private YoutubeVideoInfo() {
        }

        @Override // com.snaptube.extractor.pluginlib.models.VideoInfo
        /* renamed from: a */
        public YoutubeVideoInfo mo78clone() {
            return (YoutubeVideoInfo) super.mo78clone();
        }

        public /* synthetic */ YoutubeVideoInfo(a aVar) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ClientConfig.values().length];
            a = iArr;
            try {
                iArr[ClientConfig.YOUTUBEWEB_HTML_MOBILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ClientConfig.YOUTUBEWEB_HTML_PC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class b {
        public Throwable a;
        public long b;
        public String c;

        public b(Throwable th, long j, String str) {
            this.a = th;
            this.b = j;
            this.c = str;
        }

        public String a() {
            return this.c;
        }

        public Throwable b() {
            return this.a;
        }
    }

    public Youtube() {
        super(SiteInjectCode.YOUTUBE, null, null);
        Parser parser = new Parser();
        this.h = parser;
        db9 db9Var = new db9();
        this.j = db9Var;
        this.i = gm3.d().i();
        db9Var.a(new pa9(this, parser));
        db9Var.a(new c99(parser, this));
        db9Var.a(new cb9(parser, this));
    }

    public static void C(PageContext pageContext, ExtractResult extractResult, List list) {
        String str;
        if (su0.d(list)) {
            return;
        }
        if (extractResult != null) {
            str = "success|" + extractResult.j().getExtractorType();
        } else {
            str = "fail";
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            b bVar = (b) it2.next();
            d78.n(pageContext.j(), "youtube", bVar.c, bVar.b, pageContext.h(), bVar.a, str);
        }
        nb4.d().b("extract_result", str);
        nb4.d().c(pageContext.j());
    }

    public static void d(nm4 nm4Var, VideoInfo videoInfo) {
        int i;
        Format format;
        if (nm4Var.i == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int length = YoutubeCodec.MP3_BITRATE_MOCK_CODEC_HOLDER.length;
        boolean[] zArr = new boolean[length];
        Format[] formatArr = new Format[length];
        Iterator it2 = nm4Var.i.iterator();
        while (true) {
            i = 0;
            if (!it2.hasNext()) {
                break;
            }
            om4 om4Var = (om4) it2.next();
            Format b2 = hb9.b(om4Var);
            arrayList.add(b2);
            i(b2);
            k(b2);
            j(b2);
            Format l = l(om4Var);
            if (l != null) {
                arrayList.add(l);
            }
            while (true) {
                YoutubeCodec.a[] aVarArr = YoutubeCodec.MP3_BITRATE_MOCK_CODEC_HOLDER;
                if (i < aVarArr.length) {
                    YoutubeCodec.a aVar = aVarArr[i];
                    if (om4Var.a.getRecommendBitrate() == aVar.a) {
                        zArr[i] = true;
                    }
                    if (!zArr[i] && formatArr[i] == null) {
                        formatArr[i] = m(om4Var, YoutubeCodec.getBitrateMockCodecByOriginTag(om4Var.g(), aVar.a));
                    }
                    i++;
                }
            }
        }
        while (i < length) {
            if (!zArr[i] && (format = formatArr[i]) != null) {
                arrayList.add(format);
            }
            i++;
        }
        videoInfo.mergeFormats(q(videoInfo.getFormats(), arrayList));
        videoInfo.sortFormatsByOrder();
    }

    public static String e(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        return str + ";" + str2;
    }

    public static void h(List list) {
        int indexOf;
        if (list != null && !n69.e(ax5.a())) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Format format = (Format) it2.next();
                String downloadUrl = format.getDownloadUrl();
                if (downloadUrl != null && (indexOf = downloadUrl.indexOf("?")) > 0) {
                    format.setDownloadUrl(downloadUrl.substring(0, indexOf));
                }
            }
        }
    }

    public static boolean i(Format format) {
        YoutubeCodec mockCodec = YoutubeCodec.getMockCodec(format.getTag());
        if (mockCodec != null && YoutubeCodec.isYoutubeHDTag(mockCodec.getTag())) {
            hb9.a(mockCodec, format);
            return true;
        }
        return false;
    }

    public static boolean j(Format format) {
        YoutubeCodec mockCodec = YoutubeCodec.getMockCodec(format.getTag());
        if (mockCodec != null && YoutubeCodec.isWebM2Mp3Tag(mockCodec.getTag())) {
            hb9.a(mockCodec, format);
            return true;
        }
        return false;
    }

    public static boolean k(Format format) {
        YoutubeCodec mockCodec = YoutubeCodec.getMockCodec(format.getTag());
        if (mockCodec != null && YoutubeCodec.isYoutubeWebMTag(mockCodec.getTag())) {
            hb9.a(mockCodec, format);
            return true;
        }
        return false;
    }

    public static Format l(om4 om4Var) {
        YoutubeCodec mockCodec = YoutubeCodec.getMockCodec(om4Var.g());
        if (mockCodec != null && YoutubeCodec.isMp3Tag(mockCodec.getTag())) {
            Format b2 = hb9.b(om4Var);
            hb9.a(mockCodec, b2);
            return b2;
        }
        return null;
    }

    public static Format m(om4 om4Var, YoutubeCodec youtubeCodec) {
        if (youtubeCodec == null || !om4.d(youtubeCodec.getTag())) {
            return null;
        }
        Format b2 = hb9.b(om4Var);
        hb9.a(youtubeCodec, b2);
        return b2;
    }

    public static YoutubeVideoInfo n(nm4 nm4Var) {
        if (nm4Var == null || nm4Var.h) {
            return null;
        }
        YoutubeVideoInfo youtubeVideoInfo = new YoutubeVideoInfo(null);
        youtubeVideoInfo.a = nm4Var.b;
        youtubeVideoInfo.setTitle(nm4Var.c);
        youtubeVideoInfo.setThumbnailUrl(nm4Var.d);
        youtubeVideoInfo.setDurationInSecond(nm4Var.f);
        youtubeVideoInfo.setAlert(nm4Var.e);
        youtubeVideoInfo.b = nm4Var.j;
        youtubeVideoInfo.c = nm4Var.k;
        youtubeVideoInfo.setExtractorType(nm4Var.m);
        youtubeVideoInfo.setArtist(nm4Var.l);
        youtubeVideoInfo.d = nm4Var.g;
        youtubeVideoInfo.setSubtitles(nm4Var.n);
        youtubeVideoInfo.setPreviewFrames(nm4Var.f611o);
        youtubeVideoInfo.setReportData(nm4Var.p);
        youtubeVideoInfo.setThumbnails(nm4Var.q);
        YTServerAbrStream yTServerAbrStream = new YTServerAbrStream(nm4Var.s, nm4Var.r);
        if (yTServerAbrStream.b()) {
            youtubeVideoInfo.setYtServerAbrStream(yTServerAbrStream);
        }
        d78.c(youtubeVideoInfo, nm4Var);
        return youtubeVideoInfo;
    }

    public static List q(List list, List list2) {
        boolean z;
        boolean z2;
        Format format;
        if (list2 == null) {
            return list2;
        }
        Iterator it2 = list2.iterator();
        do {
            z = false;
            if (it2.hasNext()) {
                format = (Format) it2.next();
                if (TextUtils.equals(format.getTag(), YoutubeCodec.M4A_128K.getTag())) {
                    break;
                }
            } else {
                z2 = true;
                break;
            }
        } while (!TextUtils.equals(format.getTag(), YoutubeCodec.M4A_256K.getTag()));
        z2 = false;
        if (z2 && list != null) {
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                Format format2 = (Format) it3.next();
                if (!TextUtils.equals(format2.getTag(), YoutubeCodec.M4A_128K.getTag())) {
                    if (TextUtils.equals(format2.getTag(), YoutubeCodec.M4A_256K.getTag())) {
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        z = z2;
        if (z) {
            ArrayList arrayList = new ArrayList(list2.size());
            Iterator it4 = list2.iterator();
            while (it4.hasNext()) {
                Format format3 = (Format) it4.next();
                YoutubeCodec originCodec = YoutubeCodec.getOriginCodec(format3.getTag());
                if (!TextUtils.equals(MimeTypes.VIDEO_MP4, format3.getMime()) || originCodec == null || !originCodec.isNeedNativeMux()) {
                    arrayList.add(format3);
                }
            }
            return arrayList;
        }
        return list2;
    }

    public static void r(List list) {
        Iterator it2 = list.iterator();
        Format format = null;
        boolean z = false;
        while (it2.hasNext()) {
            Format format2 = (Format) it2.next();
            if (format2.getOriginTag() == YoutubeCodec.MP4_1080P_VIDEO_399.getOriginTag()) {
                format = format2;
            }
            if (format2.getOriginTag() == YoutubeCodec.MP4_1080P_60FPS.getOriginTag() || format2.getOriginTag() == YoutubeCodec.WEBM_1080P_60FPS_VIDEO_ONLY.getOriginTag()) {
                z = true;
            }
        }
        if (z && format != null) {
            format.setPlayable(false);
        }
    }

    public static String s(VideoInfo videoInfo) {
        if (videoInfo instanceof YoutubeVideoInfo) {
            YoutubeVideoInfo youtubeVideoInfo = (YoutubeVideoInfo) videoInfo;
            return "decipher:" + youtubeVideoInfo.d + ", playerUrl:" + youtubeVideoInfo.b;
        }
        return null;
    }

    public static boolean w(PageContext pageContext, ExtractResult extractResult) {
        return ct1.a(pageContext, extractResult).a();
    }

    public static boolean x(String str) {
        if (str != null && str.startsWith("EXTRACT_FROM_RETRY")) {
            return true;
        }
        return false;
    }

    public final boolean A(PageContext pageContext) {
        String i = pageContext.i("EXTRACT_POS");
        if (!TextUtils.equals(i, "download_retry") && !TextUtils.equals(i, "play_retry")) {
            return false;
        }
        return true;
    }

    public final void D(LinkedList linkedList, String str) {
        Set<ClientConfig> b2 = ra2.a().b(str);
        if (su0.d(b2)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (ClientConfig clientConfig : b2) {
            if (linkedList.contains(clientConfig)) {
                arrayList.add(clientConfig);
            }
        }
        if (su0.d(arrayList)) {
            return;
        }
        linkedList.removeAll(arrayList);
        linkedList.addAll(arrayList);
    }

    public final nm4 E(PageContext pageContext, String str) {
        if (zw5.b(ax5.a())) {
            return v89.a(str, pageContext.h());
        }
        throw new IgnoreException("YoutubeApi is disabled");
    }

    public final nm4 F(PageContext pageContext, String str, ClientConfig clientConfig) {
        String j = pageContext.j();
        pageContext.q(false);
        try {
            if (clientConfig != null) {
                int i = a.a[clientConfig.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        return this.h.parseByPlayerApi(pageContext, clientConfig, str);
                    }
                    return this.h.parseByPcPage(pageContext, j);
                }
                return this.h.parseByMobilePage(pageContext, str);
            }
            return this.h.parseByPcPage(pageContext, j);
        } catch (ExtractException e) {
            throw e;
        } catch (Exception e2) {
            throw new ExtractException(0, e2);
        }
    }

    public final YoutubeVideoInfo G(PageContext pageContext, boolean z, boolean z2) {
        nm4 F;
        String j = pageContext.j();
        String H = hb9.H(j);
        if (!TextUtils.isEmpty(H)) {
            String i = pageContext.i("extractor_type");
            if (TextUtils.equals(i, ClientConfig.YOUTUBEAPI.getExtractorType())) {
                F = E(pageContext, H);
            } else {
                F = F(pageContext, H, ClientConfig.getConfig(i));
            }
            if (F != null) {
                pageContext.n("sts", F.k);
                pageContext.n("playerUrl", F.j);
            }
            if (F != null) {
                F.a = j;
            }
            YoutubeVideoInfo n = n(F);
            if (n != null) {
                d(F, n);
                if (TextUtils.isEmpty(n.getExtractorType())) {
                    String e = e(i, "n_func:" + ga2.a().b());
                    String e2 = e(e, "js:" + ba9.e);
                    n.setExtractorType(e(e2, "potoken:" + pageContext.l()));
                }
                if (su0.d(n.getSubtitles())) {
                    n.setSubtitles(ga2.a().c());
                }
                if (!z2) {
                    for (Format format : n.getFormats()) {
                        YoutubeCodec queryCodec = YoutubeCodec.queryCodec(format.getTag());
                        if (queryCodec != null && queryCodec.isNeedNativeMux()) {
                            format.setPlayable(false);
                        }
                    }
                }
                for (Format format2 : n.getFormats()) {
                    if (YoutubeCodec.queryCodec(format2.getTag()) == YoutubeCodec.GP3_144P) {
                        format2.setPlayable(false);
                    }
                }
                r(n.getFormats());
                if (pageContext.d("is_remove_unplayable", true) && z) {
                    H(n.getFormats());
                }
                if (z) {
                    h(n.getFormats());
                }
            }
            return n;
        }
        throw new ExtractException(1, "can't parse videoId");
    }

    public final void H(List list) {
        if (list == null) {
            return;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (!((Format) it2.next()).isPlayable()) {
                it2.remove();
            }
        }
    }

    public final void I(List list, Throwable th) {
        if (list == null || list.isEmpty() || !(th instanceof ExtractException) || ((ExtractException) th).getErrorCode() != 102) {
            return;
        }
        c(list, Arrays.asList(ClientConfig.WEB_EMBEDDED, ClientConfig.TV_EMBEDDED));
    }

    public final void J(Throwable th) {
        if (th instanceof ExtractException) {
            ExtractException extractException = (ExtractException) th;
            if (extractException.getErrorCode() == 1) {
                throw extractException;
            }
        }
    }

    public final void c(List list, List list2) {
        if (!su0.d(list) && !su0.d(list2)) {
            Iterator it2 = list2.iterator();
            int i = 0;
            while (it2.hasNext()) {
                ClientConfig clientConfig = (ClientConfig) it2.next();
                if (list.contains(clientConfig)) {
                    list.remove(clientConfig);
                    list.add(Math.min(i, list.size()), clientConfig);
                    i++;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0113  */
    @Override // o.ad7, o.fg3, o.oa3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.snaptube.extractor.pluginlib.models.ExtractResult extract(final com.snaptube.extractor.pluginlib.models.PageContext r14, o.pd3 r15) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.extractor.pluginlib.sites.Youtube.extract(com.snaptube.extractor.pluginlib.models.PageContext, o.pd3):com.snaptube.extractor.pluginlib.models.ExtractResult");
    }

    public final LinkedList f(PageContext pageContext) {
        LinkedList linkedList = new LinkedList();
        Context a2 = ax5.a();
        boolean isLogin = this.h.isLogin();
        if (!isLogin) {
            linkedList.add(ClientConfig.MWEB);
        }
        linkedList.add(ClientConfig.TV_API);
        linkedList.add(ClientConfig.ANDROID_VR);
        linkedList.add(ClientConfig.REEL_API_ANDROID);
        linkedList.add(ClientConfig.YOUTUBEWEB_HTML_MOBILE);
        linkedList.add(ClientConfig.ONESIE_TV_API);
        linkedList.add(ClientConfig.WEB_EMBEDDED);
        linkedList.add(ClientConfig.IOS_API);
        if (zw5.b(a2)) {
            linkedList.add(ClientConfig.YOUTUBEAPI);
        }
        linkedList.add(ClientConfig.TV_EMBEDDED);
        linkedList.add(ClientConfig.WEB_MUSIC_API);
        if (isLogin) {
            linkedList.add(ClientConfig.ANDROID_MUSIC_API);
        }
        boolean A = A(pageContext);
        if (!A && n53.f() && !ca9.g().k()) {
            if (y(pageContext.j())) {
                c(linkedList, g());
            }
        } else {
            c(linkedList, u(linkedList));
        }
        if (A) {
            D(linkedList, pageContext.j());
        }
        return linkedList;
    }

    public final List g() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(ClientConfig.WEB_MUSIC_API);
        arrayList.add(ClientConfig.ANDROID_MUSIC_API);
        return arrayList;
    }

    @Override // o.ad7, o.fg3, o.ku3
    public JSONObject getInjectionCode(String str) throws Exception {
        return super.getInjectionCode(str);
    }

    @Override // o.ad7, o.fg3, o.oa3
    public boolean hostMatches(String str) {
        return hb9.B(str);
    }

    @Override // o.ad7, o.fg3, o.ku3
    public boolean isJavaScriptControlled(String str) {
        if (hb9.t(str) || !hb9.q(str)) {
            return false;
        }
        return true;
    }

    @Override // o.ad7, o.fg3, o.oa3
    public boolean isUrlSupported(String str) {
        if (!hb9.p(null)) {
            return false;
        }
        if (!hb9.t(str) && !hb9.q(str) && !this.j.c(str)) {
            return false;
        }
        return true;
    }

    public final ExtractResult o(PageContext pageContext, pd3 pd3Var) {
        Context context;
        ExtractResult extractResult = new ExtractResult();
        extractResult.r(pageContext);
        try {
            context = ax5.a();
            try {
                this.h.setAppContext(context);
            } catch (Throwable th) {
                th = th;
                th.printStackTrace();
                if (context == null) {
                }
                YoutubeVideoInfo G = G(pageContext, pageContext.c("from_player"), pageContext.c("is_play_mux_enabled"));
                extractResult.u(G);
                extractResult.n(t(G));
                return extractResult;
            }
        } catch (Throwable th2) {
            th = th2;
            context = null;
        }
        if (context == null && !zw5.d(context) && x(pageContext.h())) {
            Log.d("Youtube", String.format("extract failed: url=%s, from=%s, retry disabled", pageContext.j(), pageContext.h()));
            throw new ExtractException(16, "Failed: retry disabled. url = " + pageContext.j());
        }
        YoutubeVideoInfo G2 = G(pageContext, pageContext.c("from_player"), pageContext.c("is_play_mux_enabled"));
        extractResult.u(G2);
        extractResult.n(t(G2));
        return extractResult;
    }

    public final void p(ExtractResult extractResult, String str) {
        if (extractResult != null && extractResult.j() != null) {
            VideoInfo j = extractResult.j();
            if (TextUtils.isEmpty(j.getSource())) {
                j.setSource(str);
            }
        }
    }

    public final long t(VideoInfo videoInfo) {
        Format format;
        if (videoInfo == null || su0.d(videoInfo.getFormats()) || (format = videoInfo.getFormats().get(0)) == null) {
            return -1L;
        }
        long d = hb9.d(format.getDownloadUrl());
        if (d > 0) {
            return d * 1000;
        }
        return -1L;
    }

    public final List u(List list) {
        ArrayList arrayList = new ArrayList();
        if (n53.f()) {
            arrayList.add(ClientConfig.TV_API);
        }
        arrayList.addAll(v(list, 2));
        return arrayList;
    }

    public final List v(List list, int i) {
        ArrayList arrayList = new ArrayList(i);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ClientConfig clientConfig = (ClientConfig) it2.next();
            if (!clientConfig.requireJsPlayer()) {
                arrayList.add(clientConfig);
                if (arrayList.size() >= i) {
                    break;
                }
            }
        }
        return arrayList;
    }

    public final boolean y(String str) {
        if (!TextUtils.isEmpty(str) && str.contains(Constants.MUSIC_HOST)) {
            return true;
        }
        return false;
    }

    public final boolean z(Throwable th) {
        if (!(th instanceof ExtractException) || ((ExtractException) th).getErrorCode() != 27) {
            return false;
        }
        return true;
    }
}
