package com.snaptube.plugin.extension.nonlifecycle.viewmodel;

import com.snaptube.extractor.pluginlib.common.ExtractException;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.youtubemode.FormatWrap;
import com.snaptube.premium.R;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.cr3;
import o.cz4;
import o.fn0;
import o.gb2;
import o.jb9;
import o.kg8;
import o.nf1;
import o.o24;
import o.qr7;
import o.vu0;
import o.w18;
import o.xp2;
import o.zf8;
import o.zr7;
/* loaded from: classes3.dex */
public final class YoutubeChooseFormatViewModel extends o24 {
    public static final a p = new a(null);
    public static final List q;
    public static final List r;
    public static final List s;
    public static final List t;
    public static final List u;
    public static final List v;
    public static final List w;
    public String d;
    public final String e;
    public final String f;
    public final Long g;
    public final String h;
    public ExtractException i;
    public kg8.b j;
    public Throwable k;
    public qr7 l;
    public final fn0 m;
    public final zf8 n;

    /* renamed from: o  reason: collision with root package name */
    public cz4 f405o;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final List a() {
            return YoutubeChooseFormatViewModel.s;
        }

        public final List b() {
            return YoutubeChooseFormatViewModel.w;
        }

        public final List c() {
            return YoutubeChooseFormatViewModel.u;
        }

        public final List d() {
            return YoutubeChooseFormatViewModel.t;
        }

        public final List e() {
            return YoutubeChooseFormatViewModel.q;
        }

        public final List f() {
            return YoutubeChooseFormatViewModel.v;
        }

        public final List g() {
            return YoutubeChooseFormatViewModel.r;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    static {
        YoutubeCodec youtubeCodec = YoutubeCodec.M4A_128K;
        Format a2 = new Format.Builder(youtubeCodec).d("m4a").a();
        cr3.e(a2, "Builder(YoutubeCodec.M4A…8K).setExt(\"m4a\").build()");
        Integer valueOf = Integer.valueOf((int) R.string.music_fast_128k_description);
        FormatWrap formatWrap = new FormatWrap(a2, youtubeCodec, null, valueOf, 985661.44f);
        YoutubeCodec youtubeCodec2 = YoutubeCodec.MP3_160K;
        Format a3 = new Format.Builder(youtubeCodec2).d("mp3").a();
        cr3.e(a3, "Builder(YoutubeCodec.MP3…0K).setExt(\"mp3\").build()");
        Integer valueOf2 = Integer.valueOf((int) R.string.music_classic_160k_description);
        List m = vu0.m(formatWrap, new FormatWrap(a3, youtubeCodec2, null, valueOf2, 1258291.2f));
        q = m;
        YoutubeCodec youtubeCodec3 = YoutubeCodec.MP4_360P_MUX;
        Format a4 = new Format.Builder(youtubeCodec3).d(DownloadInfo.EXT_MP4).a();
        cr3.e(a4, "Builder(YoutubeCodec.MP4…UX).setExt(\"mp4\").build()");
        Integer valueOf3 = Integer.valueOf((int) R.string.video_360p_description);
        FormatWrap formatWrap2 = new FormatWrap(a4, youtubeCodec3, null, valueOf3, 5347737.5f);
        YoutubeCodec youtubeCodec4 = YoutubeCodec.MP4_720P_MUX;
        Format a5 = new Format.Builder(youtubeCodec4).d(DownloadInfo.EXT_MP4).a();
        cr3.e(a5, "Builder(YoutubeCodec.MP4…UX).setExt(\"mp4\").build()");
        Integer valueOf4 = Integer.valueOf((int) R.string.video_720p_description);
        List m2 = vu0.m(formatWrap2, new FormatWrap(a5, youtubeCodec4, null, valueOf4, 1.6252928E7f));
        r = m2;
        Format a6 = new Format.Builder(youtubeCodec).d("m4a").a();
        cr3.e(a6, "Builder(YoutubeCodec.M4A…8K).setExt(\"m4a\").build()");
        FormatWrap formatWrap3 = new FormatWrap(a6, youtubeCodec, null, valueOf, 985661.44f);
        YoutubeCodec youtubeCodec5 = YoutubeCodec.MP3_70K;
        Format a7 = new Format.Builder(youtubeCodec5).d("mp3").a();
        cr3.e(a7, "Builder(YoutubeCodec.MP3…0K).setExt(\"mp3\").build()");
        FormatWrap formatWrap4 = new FormatWrap(a7, youtubeCodec5, Integer.valueOf((int) R.string.music_fast_70k_label), valueOf2, 545259.5f);
        YoutubeCodec youtubeCodec6 = YoutubeCodec.MP3_128K;
        Format a8 = new Format.Builder(youtubeCodec6).d("mp3").a();
        cr3.e(a8, "Builder(YoutubeCodec.MP3…8K).setExt(\"mp3\").build()");
        FormatWrap formatWrap5 = new FormatWrap(a8, youtubeCodec6, null, valueOf2, 985661.44f);
        Format a9 = new Format.Builder(youtubeCodec2).d("mp3").a();
        cr3.e(a9, "Builder(YoutubeCodec.MP3…0K).setExt(\"mp3\").build()");
        FormatWrap formatWrap6 = new FormatWrap(a9, youtubeCodec2, null, valueOf2, 1258291.2f);
        YoutubeCodec youtubeCodec7 = YoutubeCodec.MP3_MOCK_320K_WITH_WEBM_160;
        Format a10 = new Format.Builder(youtubeCodec7).d("mp3").a();
        cr3.e(a10, "Builder(YoutubeCodec.MP3…60).setExt(\"mp3\").build()");
        List m3 = vu0.m(formatWrap3, formatWrap4, formatWrap5, formatWrap6, new FormatWrap(a10, youtubeCodec7, Integer.valueOf((int) R.string.music_classic_320k_label), Integer.valueOf((int) R.string.music_classic_320k_description), 2516582.5f));
        s = m3;
        YoutubeCodec youtubeCodec8 = YoutubeCodec.MP4_144P_MUX;
        Format a11 = new Format.Builder(youtubeCodec8).d(DownloadInfo.EXT_MP4).a();
        cr3.e(a11, "Builder(YoutubeCodec.MP4…UX).setExt(\"mp4\").build()");
        FormatWrap formatWrap7 = new FormatWrap(a11, youtubeCodec8, Integer.valueOf((int) R.string.video_144p_label), Integer.valueOf((int) R.string.video_144p_description), 629145.6f);
        YoutubeCodec youtubeCodec9 = YoutubeCodec.MP4_240P_MUX;
        Format a12 = new Format.Builder(youtubeCodec9).d(DownloadInfo.EXT_MP4).h("_youtube_hd_240p").a();
        cr3.e(a12, "Builder(YoutubeCodec.MP4…240p\")\n          .build()");
        FormatWrap formatWrap8 = new FormatWrap(a12, youtubeCodec9, null, Integer.valueOf((int) R.string.video_240p_description), 1677721.6f);
        Format a13 = new Format.Builder(youtubeCodec3).d(DownloadInfo.EXT_MP4).a();
        cr3.e(a13, "Builder(YoutubeCodec.MP4…UX).setExt(\"mp4\").build()");
        FormatWrap formatWrap9 = new FormatWrap(a13, youtubeCodec3, null, valueOf3, 5347737.5f);
        YoutubeCodec youtubeCodec10 = YoutubeCodec.MP4_480P_MUX;
        Format a14 = new Format.Builder(youtubeCodec10).d(DownloadInfo.EXT_MP4).h("_youtube_hd_480p").a();
        cr3.e(a14, "Builder(YoutubeCodec.MP4…480p\")\n          .build()");
        FormatWrap formatWrap10 = new FormatWrap(a14, youtubeCodec10, null, Integer.valueOf((int) R.string.video_480p_description), 6920601.5f);
        Format a15 = new Format.Builder(youtubeCodec4).d(DownloadInfo.EXT_MP4).a();
        cr3.e(a15, "Builder(YoutubeCodec.MP4…UX).setExt(\"mp4\").build()");
        List m4 = vu0.m(formatWrap7, formatWrap8, formatWrap9, formatWrap10, new FormatWrap(a15, youtubeCodec4, null, valueOf4, 1.6252928E7f));
        t = m4;
        YoutubeCodec youtubeCodec11 = YoutubeCodec.MP4_1080P;
        Format a16 = new Format.Builder(youtubeCodec11).d(DownloadInfo.EXT_MP4).a();
        cr3.e(a16, "Builder(YoutubeCodec.MP4…0P).setExt(\"mp4\").build()");
        FormatWrap formatWrap11 = new FormatWrap(a16, youtubeCodec11, null, Integer.valueOf((int) R.string.video_1080p_description), 2.4117248E7f);
        YoutubeCodec youtubeCodec12 = YoutubeCodec.MP4_2K;
        Format a17 = new Format.Builder(youtubeCodec12).d(DownloadInfo.EXT_MP4).a();
        cr3.e(a17, "Builder(YoutubeCodec.MP4_2K).setExt(\"mp4\").build()");
        Integer valueOf5 = Integer.valueOf((int) R.string.video_2K_description);
        FormatWrap formatWrap12 = new FormatWrap(a17, youtubeCodec12, null, valueOf5, 5.24288E7f);
        YoutubeCodec youtubeCodec13 = YoutubeCodec.MP4_2K_60FPS_MUX;
        Format a18 = new Format.Builder(youtubeCodec13).d(DownloadInfo.EXT_MP4).a();
        cr3.e(a18, "Builder(YoutubeCodec.MP4…UX).setExt(\"mp4\").build()");
        FormatWrap formatWrap13 = new FormatWrap(a18, youtubeCodec13, null, valueOf5, 9.4896128E7f);
        YoutubeCodec youtubeCodec14 = YoutubeCodec.MP4_4K;
        Format a19 = new Format.Builder(youtubeCodec14).d(DownloadInfo.EXT_MP4).a();
        cr3.e(a19, "Builder(YoutubeCodec.MP4_4K).setExt(\"mp4\").build()");
        Integer valueOf6 = Integer.valueOf((int) R.string.video_4K_description);
        FormatWrap formatWrap14 = new FormatWrap(a19, youtubeCodec14, null, valueOf6, 1.2845056E8f);
        YoutubeCodec youtubeCodec15 = YoutubeCodec.MP4_4K_60FPS_MUX;
        Format a20 = new Format.Builder(youtubeCodec15).d(DownloadInfo.EXT_MP4).a();
        cr3.e(a20, "Builder(YoutubeCodec.MP4…UX).setExt(\"mp4\").build()");
        FormatWrap formatWrap15 = new FormatWrap(a20, youtubeCodec15, null, valueOf6, 2.36349024E8f);
        YoutubeCodec youtubeCodec16 = YoutubeCodec.MP4_8K;
        Format a21 = new Format.Builder(youtubeCodec16).d(DownloadInfo.EXT_MP4).a();
        cr3.e(a21, "Builder(YoutubeCodec.MP4_8K).setExt(\"mp4\").build()");
        FormatWrap formatWrap16 = new FormatWrap(a21, youtubeCodec16, null, valueOf6, 4.718592E8f);
        YoutubeCodec youtubeCodec17 = YoutubeCodec.MP4_8K_60FPS;
        Format a22 = new Format.Builder(youtubeCodec17).d(DownloadInfo.EXT_MP4).a();
        cr3.e(a22, "Builder(YoutubeCodec.MP4…PS).setExt(\"mp4\").build()");
        u = vu0.m(formatWrap11, formatWrap12, formatWrap13, formatWrap14, formatWrap15, formatWrap16, new FormatWrap(a22, youtubeCodec17, null, valueOf6, 4.718592E8f));
        v = CollectionsKt___CollectionsKt.r0(m, m2);
        w = CollectionsKt___CollectionsKt.r0(m3, m4);
    }

    public YoutubeChooseFormatViewModel(String str, String str2, String str3, Long l, String str4, ExtractException extractException) {
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = l;
        this.h = str4;
        this.i = extractException;
        YoutubeChooseFormatViewModel$chooseFormatDelegate$1 youtubeChooseFormatViewModel$chooseFormatDelegate$1 = new YoutubeChooseFormatViewModel$chooseFormatDelegate$1(this);
        this.m = youtubeChooseFormatViewModel$chooseFormatDelegate$1;
        this.n = new ChooseFormatViewModel.b(this.d, youtubeChooseFormatViewModel$chooseFormatDelegate$1);
        this.f405o = new cz4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(VideoInfo videoInfo) {
        if (videoInfo != null) {
            videoInfo.setAllFormatsLoaded(true);
            this.f405o.m(videoInfo);
            this.j = xp2.a.F(videoInfo, this.j, this.f405o);
        }
    }

    public final cz4 A() {
        return this.f405o;
    }

    public final boolean C(String str) {
        Throwable th;
        if (jb9.g(str) && (th = this.k) != null && gb2.a.d(th)) {
            return true;
        }
        return false;
    }

    public final boolean D(String str) {
        ExtractException extractException;
        String str2;
        ExtractException extractException2 = this.i;
        if (extractException2 == null || (str2 = extractException2.getMessage()) == null) {
            Throwable th = this.k;
            if (th instanceof ExtractException) {
                extractException = (ExtractException) th;
            } else {
                extractException = null;
            }
            if (extractException != null) {
                str2 = extractException.getMessage();
            } else {
                str2 = null;
            }
        }
        if (jb9.g(str) && (gb2.k(str2) || gb2.m(str2) || gb2.l(str2))) {
            return true;
        }
        return false;
    }

    public final boolean E(String str) {
        ExtractException extractException;
        String str2;
        ExtractException extractException2 = this.i;
        if (extractException2 == null || (str2 = extractException2.getMessage()) == null) {
            Throwable th = this.k;
            if (th instanceof ExtractException) {
                extractException = (ExtractException) th;
            } else {
                extractException = null;
            }
            if (extractException != null) {
                str2 = extractException.getMessage();
            } else {
                str2 = null;
            }
        }
        if (jb9.g(str) && gb2.g(str2)) {
            return true;
        }
        return false;
    }

    public final void F(ExtractException extractException) {
        this.i = extractException;
    }

    public final void G(String str) {
        this.d = str;
    }

    @Override // o.o24
    public void c() {
        zr7.a(this.l);
    }

    @Override // o.o24
    public void d() {
        this.n.onDestroyView();
    }

    @Override // o.o24
    public void g() {
        this.n.a();
    }

    public final String y(String str) {
        cr3.f(str, "default");
        Throwable th = this.i;
        if (th == null) {
            th = this.k;
        }
        String h = w18.h(th, str);
        if (h != null) {
            return h;
        }
        return str;
    }

    public final String z() {
        return this.d;
    }
}
