package com.snaptube.plugin.extension.nonlifecycle.root;

import android.os.Bundle;
import androidx.lifecycle.LiveData;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.extractor.pluginlib.common.ExtractException;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatViewModel;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.wandoujia.base.utils.RxBus;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.cn0;
import o.cr3;
import o.cz4;
import o.dd8;
import o.eb6;
import o.fn0;
import o.gb2;
import o.gb9;
import o.hb9;
import o.ib2;
import o.ig1;
import o.j24;
import o.jb9;
import o.jg1;
import o.k24;
import o.kg8;
import o.nf1;
import o.o24;
import o.o54;
import o.qr7;
import o.vu0;
import o.vu2;
import o.w18;
import o.w3;
import o.xp2;
import o.yh;
import o.zd0;
import o.zf8;
import o.zr7;
import rx.c;
/* loaded from: classes3.dex */
public final class ChooseFormatViewModel extends o24 {
    public static final a u = new a(null);
    public static final List v = vu0.m(new Format.Builder(YoutubeCodec.MP3_50K).d("mp3").a(), new Format.Builder(YoutubeCodec.MP3_70K).d("mp3").a(), new Format.Builder(YoutubeCodec.MP3_128K).d("m4a").a(), new Format.Builder(YoutubeCodec.M4A_128K).d("mp3").h("140").a(), new Format.Builder(YoutubeCodec.MP3_160K).d("mp3").a(), new Format.Builder(YoutubeCodec.MP3_MOCK_320K_WITH_WEBM_160).d("mp3").a(), new Format.Builder(YoutubeCodec.MP4_144P_MUX).d(DownloadInfo.EXT_MP4).a(), new Format.Builder(YoutubeCodec.GP3_240P).d(DownloadInfo.EXT_MP4).h("_youtube_hd_240p").a(), new Format.Builder(YoutubeCodec.MP4_360P).d(DownloadInfo.EXT_MP4).a(), new Format.Builder(YoutubeCodec.MP4_480P).d(DownloadInfo.EXT_MP4).h("_youtube_hd_480p").a(), new Format.Builder(YoutubeCodec.MP4_720P).d(DownloadInfo.EXT_MP4).a(), new Format.Builder(YoutubeCodec.MP4_1080P).d(DownloadInfo.EXT_MP4).a());
    public final ChooseFormatFragment d;
    public String e;
    public final String f;
    public final String g;
    public final Long h;
    public final String i;
    public final String j;
    public cz4 k;
    public LiveData l;
    public cz4 m;
    public final cz4 n;

    /* renamed from: o */
    public kg8.b f401o;
    public qr7 p;
    public Throwable q;
    public List r;
    public final fn0 s;
    public final zf8 t;

    /* loaded from: classes3.dex */
    public static final class JSControlDelegate implements zf8 {
        public final String a;
        public final fn0 b;
        public qr7 c;

        public JSControlDelegate(String str, fn0 fn0Var) {
            cr3.f(fn0Var, "chooseFormatDelegate");
            this.a = str;
            this.b = fn0Var;
        }

        public static final void g(vu2 vu2Var, Object obj) {
            cr3.f(vu2Var, "$tmp0");
            vu2Var.invoke(obj);
        }

        @Override // o.zf8
        public void a() {
            VideoInfo b;
            String str = this.a;
            if (str != null) {
                ExtractResult b2 = ib2.b.b(str);
                if (b2 != null && b2.j() != null) {
                    b = b2.j();
                    this.b.f(b.getSource());
                    this.b.h(b);
                    this.b.e(b);
                    this.b.c(o54.c.b);
                } else {
                    f();
                    b = ChooseFormatViewModel.u.b(this.a, this.b);
                    this.b.c(o54.c.b);
                }
                this.b.a(b);
            }
        }

        @Override // o.zf8
        public void b() {
        }

        public final String e() {
            return this.a;
        }

        public final void f() {
            c W = RxBus.d().c(1221).W(yh.c());
            final vu2 vu2Var = new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatViewModel$JSControlDelegate$registerExtractCompletedCallback$1
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((RxBus.d) obj);
                    return dd8.a;
                }

                public final void invoke(RxBus.d dVar) {
                    fn0 fn0Var;
                    fn0 fn0Var2;
                    fn0Var = ChooseFormatViewModel.JSControlDelegate.this.b;
                    fn0Var.f((String) dVar.d);
                    String e = ChooseFormatViewModel.JSControlDelegate.this.e();
                    if (e != null) {
                        fn0Var2 = ChooseFormatViewModel.JSControlDelegate.this.b;
                        ExtractResult b = ib2.b.b(e);
                        fn0Var2.e(b != null ? b.j() : null);
                    }
                }
            };
            this.c = W.r0(new w3() { // from class: o.ao0
                @Override // o.w3
                public final void call(Object obj) {
                    ChooseFormatViewModel.JSControlDelegate.g(vu2.this, obj);
                }
            });
        }

        @Override // o.zf8
        public void onDestroyView() {
            qr7 qr7Var = this.c;
            if (qr7Var != null && !qr7Var.isUnsubscribed()) {
                qr7 qr7Var2 = this.c;
                if (qr7Var2 != null) {
                    qr7Var2.unsubscribe();
                }
                this.c = null;
            }
        }
    }

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final VideoInfo b(String str, fn0 fn0Var) {
            long j;
            if (str == null) {
                return null;
            }
            VideoInfo videoInfo = new VideoInfo();
            videoInfo.setTitle(fn0Var.i());
            videoInfo.setSource(str);
            videoInfo.setFormats(fn0Var.g(str), false);
            videoInfo.setThumbnailUrl(fn0Var.d());
            Long j2 = fn0Var.j();
            if (j2 != null) {
                j = j2.longValue();
            } else {
                j = 0;
            }
            videoInfo.setDurationInSecond(j);
            return videoInfo;
        }

        public final String c(String str) {
            if (str != null) {
                switch (str.hashCode()) {
                    case -1796141364:
                        if (str.equals("clip_internal")) {
                            return "clip_internal";
                        }
                        break;
                    case -624841646:
                        if (str.equals("home_instagram")) {
                            return "home_instagram";
                        }
                        break;
                    case -216608678:
                        if (str.equals("home_tiktok")) {
                            return "home_tiktok";
                        }
                        break;
                    case 446235516:
                        if (str.equals("outside_clipboard")) {
                            return "outside_clipboard";
                        }
                        break;
                    case 498311838:
                        if (str.equals("homesearch_clipboard")) {
                            return "homesearch_clipboard";
                        }
                        break;
                    case 614588966:
                        if (str.equals("home_facebook")) {
                            return "home_facebook";
                        }
                        break;
                    case 2040824374:
                        if (str.equals("home_clipboard")) {
                            return "home_clipboard";
                        }
                        break;
                }
            }
            return "download_async";
        }

        public final List d() {
            return ChooseFormatViewModel.v;
        }

        public final boolean e(String str) {
            if (!cr3.a("clip_internal", str) && !cr3.a("clip_internal_playlist", str) && !cr3.a("home_tiktok", str) && !cr3.a("home_instagram", str) && !cr3.a("home_facebook", str) && !cr3.a("home_clipboard", str) && !cr3.a("outside_clipboard", str) && !cr3.a("homesearch_clipboard", str) && !cr3.a("clipboard-prompt", str) && !cr3.a("home_paste_facebook_link", str) && !cr3.a("home_paste_instagram_link", str) && !cr3.a("home_paste_tiktok_link", str) && !cr3.a("home_paste_youtube_link", str)) {
                return false;
            }
            return true;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public static final class b implements zf8 {
        public final String a;
        public final fn0 b;

        public b(String str, fn0 fn0Var) {
            cr3.f(fn0Var, "chooseFormatDelegate");
            this.a = str;
            this.b = fn0Var;
        }

        @Override // o.zf8
        public void a() {
            VideoInfo b;
            o54 o54Var;
            String str = this.a;
            if (str != null) {
                ExtractResult b2 = ib2.b.b(str);
                if (b2 != null && b2.j() != null) {
                    b = b2.j();
                    this.b.h(b);
                    this.b.e(b);
                    this.b.c(o54.c.b);
                } else {
                    this.b.b();
                    b = ChooseFormatViewModel.u.b(this.a, this.b);
                    fn0 fn0Var = this.b;
                    if (eb6.a.f(this.a)) {
                        o54Var = o54.f.b;
                    } else {
                        o54Var = o54.c.b;
                    }
                    fn0Var.c(o54Var);
                }
                this.b.a(b);
            }
        }

        @Override // o.zf8
        public void b() {
            this.b.b();
        }

        @Override // o.zf8
        public void onDestroyView() {
        }
    }

    public ChooseFormatViewModel(ChooseFormatFragment chooseFormatFragment) {
        Object obj;
        String str;
        String str2;
        String str3;
        String str4;
        Long l;
        zf8 bVar;
        Bundle arguments;
        List n;
        List c;
        List o2;
        Map i;
        cr3.f(chooseFormatFragment, "chooseFormatFragment");
        this.d = chooseFormatFragment;
        Bundle arguments2 = chooseFormatFragment.getArguments();
        if (arguments2 != null && (i = cn0.i(arguments2)) != null) {
            obj = i.get("start_download_page_from");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        this.j = str;
        Bundle arguments3 = chooseFormatFragment.getArguments();
        if (arguments3 != null && (o2 = cn0.o(arguments3)) != null) {
            str2 = (String) CollectionsKt___CollectionsKt.b0(o2, 0);
        } else {
            str2 = null;
        }
        this.e = str2;
        Bundle arguments4 = chooseFormatFragment.getArguments();
        if (arguments4 != null && (c = cn0.c(arguments4)) != null) {
            str3 = (String) CollectionsKt___CollectionsKt.b0(c, 0);
        } else {
            str3 = null;
        }
        this.f = str3;
        Bundle arguments5 = chooseFormatFragment.getArguments();
        if (arguments5 != null && (n = cn0.n(arguments5)) != null) {
            str4 = (String) CollectionsKt___CollectionsKt.b0(n, 0);
        } else {
            str4 = null;
        }
        this.g = str4;
        Bundle arguments6 = chooseFormatFragment.getArguments();
        if (arguments6 != null) {
            l = cn0.f(arguments6);
        } else {
            l = null;
        }
        this.h = l;
        Bundle arguments7 = chooseFormatFragment.getArguments();
        this.i = arguments7 != null ? cn0.d(arguments7) : null;
        cz4 cz4Var = new cz4();
        this.k = cz4Var;
        this.l = cz4Var;
        this.m = new cz4();
        this.n = new cz4(o54.c.b);
        this.r = v;
        ChooseFormatViewModel$chooseFormatDelegate$1 chooseFormatViewModel$chooseFormatDelegate$1 = new ChooseFormatViewModel$chooseFormatDelegate$1(this);
        this.s = chooseFormatViewModel$chooseFormatDelegate$1;
        if (chooseFormatFragment.getArguments() != null && ((arguments = chooseFormatFragment.getArguments()) == null || !cn0.q(arguments))) {
            bVar = new JSControlDelegate(this.e, chooseFormatViewModel$chooseFormatDelegate$1);
        } else {
            bVar = new b(this.e, chooseFormatViewModel$chooseFormatDelegate$1);
        }
        this.t = bVar;
    }

    public static /* synthetic */ void T(ChooseFormatViewModel chooseFormatViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        chooseFormatViewModel.S(z);
    }

    public final String A(String str) {
        cr3.f(str, "default");
        String h = w18.h(this.q, str);
        if (h != null) {
            return h;
        }
        return str;
    }

    public final cz4 B() {
        return this.m;
    }

    public final o54 C(VideoInfo videoInfo) {
        List<Format> formats;
        if (videoInfo != null && (formats = videoInfo.getFormats()) != null && !formats.isEmpty()) {
            return o54.c.b;
        }
        Throwable th = this.q;
        if (th != null && N(th)) {
            return o54.e.b;
        }
        return o54.a.a(this.q);
    }

    public final String D() {
        return this.j;
    }

    public final List E() {
        return this.r;
    }

    public final String F() {
        return this.e;
    }

    public final LiveData G() {
        return this.l;
    }

    public final void H(VideoInfo videoInfo) {
        if (!u(videoInfo) && cr3.a(this.m.f(), o54.d.b)) {
            this.m.m(C(videoInfo));
        }
        if (videoInfo != null) {
            videoInfo.setAllFormatsLoaded(true);
            this.k.p(videoInfo);
            this.m.m(o54.c.b);
            this.f401o = xp2.a.F(videoInfo, this.f401o, this.k);
        }
    }

    public final boolean I() {
        return u.e(this.i);
    }

    public final boolean J(VideoInfo videoInfo) {
        List<Format> formats;
        if (jb9.g(videoInfo.getSource()) && (formats = videoInfo.getFormats()) != null) {
            for (Format format : formats) {
                if (hb9.n(format.getDownloadUrl())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean K(String str) {
        Throwable th;
        if (jb9.g(str) && (th = this.q) != null && gb2.a.d(th)) {
            return true;
        }
        return false;
    }

    public final boolean L(String str) {
        String str2;
        Throwable th = this.q;
        if (th != null) {
            str2 = th.getMessage();
        } else {
            str2 = null;
        }
        if (jb9.g(str) && (gb2.k(str2) || gb2.m(str2) || gb2.l(str2))) {
            return true;
        }
        return false;
    }

    public final boolean M(String str) {
        String str2;
        Throwable th = this.q;
        if (th != null) {
            str2 = th.getMessage();
        } else {
            str2 = null;
        }
        if (jb9.g(str) && gb2.g(str2)) {
            return true;
        }
        return false;
    }

    public final boolean N(Throwable th) {
        return gb2.g(th.getMessage());
    }

    public final void O(String str) {
        zd0.d(k24.a(this.d), null, null, new ChooseFormatViewModel$parseYoutubePlaylist$1(str, this, null), 3, null);
    }

    public final void P() {
        if (gb9.j(this.e)) {
            O(this.e);
        } else {
            this.t.b();
        }
    }

    public final void Q(List list) {
        cr3.f(list, "<set-?>");
        this.r = list;
    }

    public final void R(String str) {
        this.e = str;
    }

    public final void S(boolean z) {
        if (z) {
            this.m.m(o54.d.b);
        } else {
            this.m.p(o54.d.b);
        }
    }

    public final void U(String str) {
        cr3.f(str, SnapAdConstants.VALUE_FEATURE_LOCATION);
        VideoInfo data = this.s.getData();
        if (data == null) {
            data = u.b(this.e, this.s);
        }
        if (data != null) {
            List<Format> formats = data.getFormats();
            if (formats == null || formats.isEmpty()) {
                List g = this.s.g(str);
                if (!g.isEmpty()) {
                    data.setFormats(g, false);
                    this.m.p(o54.c.b);
                    this.s.a(data);
                }
            }
        }
    }

    public final void V(o54 o54Var) {
        this.n.m(o54Var);
    }

    @Override // o.o24
    public void c() {
        zr7.a(this.p);
    }

    @Override // o.o24
    public void d() {
        this.t.onDestroyView();
    }

    @Override // o.o24
    public void f() {
        super.f();
        cz4 cz4Var = this.k;
        cz4Var.p(cz4Var.f());
    }

    @Override // o.o24
    public void g() {
        if (gb9.j(this.e)) {
            O(this.e);
        } else {
            this.t.a();
        }
    }

    public final boolean u(VideoInfo videoInfo) {
        List<Format> formats;
        if (videoInfo != null && (formats = videoInfo.getFormats()) != null && (!formats.isEmpty()) && !J(videoInfo)) {
            return true;
        }
        return false;
    }

    public final void v() {
        if (a() == 2) {
            this.d.getLifecycle().a(new jg1() { // from class: com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatViewModel$dismiss$1
                @Override // o.jg1
                public /* synthetic */ void F(j24 j24Var) {
                    ig1.c(this, j24Var);
                }

                @Override // o.jg1
                public void M(j24 j24Var) {
                    cr3.f(j24Var, "owner");
                    ChooseFormatViewModel.this.y().C2(true);
                    ChooseFormatViewModel.this.y().getLifecycle().d(this);
                }

                @Override // o.jg1
                public /* synthetic */ void onDestroy(j24 j24Var) {
                    ig1.b(this, j24Var);
                }

                @Override // o.jg1
                public /* synthetic */ void onStart(j24 j24Var) {
                    ig1.e(this, j24Var);
                }

                @Override // o.jg1
                public /* synthetic */ void onStop(j24 j24Var) {
                    ig1.f(this, j24Var);
                }

                @Override // o.jg1
                public /* synthetic */ void u(j24 j24Var) {
                    ig1.a(this, j24Var);
                }
            });
        } else {
            this.d.M2();
        }
    }

    public final void w() {
        this.d.dismissAllowingStateLoss();
    }

    public final void x() {
        this.d.M2();
    }

    public final ChooseFormatFragment y() {
        return this.d;
    }

    public final ExtractException z() {
        Throwable th = this.q;
        if (th instanceof ExtractException) {
            return (ExtractException) th;
        }
        return null;
    }
}
