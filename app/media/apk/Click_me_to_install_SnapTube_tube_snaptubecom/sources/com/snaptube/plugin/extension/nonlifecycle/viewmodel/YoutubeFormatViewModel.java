package com.snaptube.plugin.extension.nonlifecycle.viewmodel;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.youtubemode.YoutubeFormatBean;
import com.snaptube.plugin.extension.util.YoutubeFormatUtils;
import com.snaptube.premium.R;
import com.snaptube.premium.controller.DialogHelper;
import com.snaptube.util.ProductionEnv;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.text.StringsKt__StringsKt;
import net.pubnative.library.request.PubnativeRequest;
import o.ag4;
import o.c61;
import o.cn0;
import o.cq1;
import o.cq2;
import o.cr3;
import o.dd8;
import o.e08;
import o.er1;
import o.ib2;
import o.ma6;
import o.nf1;
import o.q48;
import o.rp1;
import o.s99;
import o.sp2;
import o.tu2;
import o.uu0;
import o.vp1;
import o.vu2;
import o.wb1;
import o.wn0;
import o.wr1;
import o.xh4;
import o.xp2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public class YoutubeFormatViewModel extends FormatViewModel {
    public String e;
    public final int f;
    public final Integer g;
    public final Integer h;
    public final int i;
    public boolean j;
    public VideoInfo k;
    public final String l;
    public Integer m;
    public boolean n;

    public /* synthetic */ YoutubeFormatViewModel(String str, int i, Integer num, Integer num2, Format format, int i2, boolean z, VideoInfo videoInfo, int i3, nf1 nf1Var) {
        this(str, i, (i3 & 4) != 0 ? null : num, (i3 & 8) != 0 ? null : num2, format, i2, (i3 & 64) != 0 ? false : z, (i3 & 128) != 0 ? null : videoInfo);
    }

    public static final void B(final YoutubeFormatViewModel youtubeFormatViewModel, c61 c61Var, final Bundle bundle, final Context context, final vu2 vu2Var, final DialogInterface dialogInterface, int i) {
        cr3.f(youtubeFormatViewModel, "this$0");
        cr3.f(c61Var, "$scope");
        cr3.f(bundle, "$bundle");
        cr3.f(context, "$context");
        cr3.f(vu2Var, "$onResult");
        youtubeFormatViewModel.n = true;
        youtubeFormatViewModel.e(c61Var, new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeFormatViewModel$onDownload$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                boolean l;
                l = YoutubeFormatViewModel.this.l(bundle, context, true);
                return Boolean.valueOf(l);
            }
        }, new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeFormatViewModel$onDownload$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return dd8.a;
            }

            public final void invoke(boolean z) {
                vu2.this.invoke(Boolean.valueOf(z));
                dialogInterface.dismiss();
                youtubeFormatViewModel.n = false;
            }
        });
    }

    public void A(final Context context, final c61 c61Var, Bundle bundle, final vu2 vu2Var) {
        cr3.f(context, "context");
        cr3.f(c61Var, "scope");
        cr3.f(bundle, "argument");
        cr3.f(vu2Var, "onResult");
        if (this.n) {
            return;
        }
        final Bundle a = cn0.a(bundle);
        if (er1.m(this.e, b())) {
            DialogHelper.a.n(context, new DialogInterface.OnClickListener() { // from class: o.u99
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    YoutubeFormatViewModel.B(YoutubeFormatViewModel.this, c61Var, a, context, vu2Var, dialogInterface, i);
                }
            });
            return;
        }
        this.n = true;
        e(c61Var, new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeFormatViewModel$onDownload$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                boolean l;
                l = YoutubeFormatViewModel.this.l(a, context, false);
                return Boolean.valueOf(l);
            }
        }, new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeFormatViewModel$onDownload$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return dd8.a;
            }

            public final void invoke(boolean z) {
                vu2.this.invoke(Boolean.valueOf(z));
                this.n = false;
            }
        });
    }

    public final YoutubeCodec C() {
        String tag = b().getTag();
        cr3.e(tag, "format.tag");
        return sp2.j(tag);
    }

    public final void D(String str) {
        cr3.f(str, "<set-?>");
        this.e = str;
    }

    public final void E(Integer num) {
        this.m = num;
    }

    public final void F(boolean z) {
        this.j = z;
    }

    public final void G(VideoInfo videoInfo) {
        this.k = videoInfo;
    }

    public final void H(YoutubeFormatViewModel youtubeFormatViewModel) {
        if (youtubeFormatViewModel != null) {
            this.e = youtubeFormatViewModel.e;
            f(youtubeFormatViewModel.b());
            g(youtubeFormatViewModel.c());
            this.k = youtubeFormatViewModel.k;
        }
    }

    public final void I(YoutubeFormatBean youtubeFormatBean) {
        cr3.f(youtubeFormatBean, "formatBean");
        Format format = youtubeFormatBean.getFormat();
        if (format != null) {
            f(format);
        }
    }

    public final boolean J(VideoInfo videoInfo, Format format) {
        String source;
        if (format != null) {
            if (videoInfo != null && (source = videoInfo.getSource()) != null) {
                this.e = source;
            }
            this.k = videoInfo;
            f(format);
            return true;
        }
        return false;
    }

    public final void K(YoutubeFormatViewModel youtubeFormatViewModel) {
        if (youtubeFormatViewModel != null) {
            this.e = youtubeFormatViewModel.e;
            f(youtubeFormatViewModel.b());
            this.k = youtubeFormatViewModel.k;
        }
    }

    @Override // com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel
    public String d() {
        String str = this.l;
        long x = x();
        ProductionEnv.d(str, "getSize: " + x + " ");
        if (!ag4.l(b().getDownloadUrl()) && !wb1.c(b().getDownloadUrl())) {
            if (x() <= 0) {
                return " ";
            }
            String m = e08.m(x());
            cr3.e(m, "formatSizeInfo(getSizeLong().toDouble())");
            return m;
        }
        Format b = b();
        VideoInfo videoInfo = this.k;
        cr3.c(videoInfo);
        double b2 = s99.b(b, videoInfo.getDurationInSecond());
        if (b2 > 0.0d) {
            String m2 = e08.m(b2);
            return "≈" + m2;
        }
        return "";
    }

    public final boolean l(final Bundle bundle, Context context, boolean z) {
        Map e;
        VideoInfo q = q();
        ma6.g().f(this.e);
        wn0.g(q, b(), bundle);
        String m = m(q.getTitle(), this.e);
        er1 k = er1.k();
        wr1.a f = er1.k().j(q).g(b()).f(cq1.a(m, true, z, false, b()));
        Map map = null;
        if (bundle != null && (e = cn0.e(bundle)) != null) {
            Object obj = e.get(wr1.b.k);
            if (obj instanceof Map) {
                map = (Map) obj;
            }
            vu2 vu2Var = new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeFormatViewModel$doDownload$1$putExtra$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((Map) obj2);
                    return dd8.a;
                }

                public final void invoke(@NotNull Map<String, ? extends Object> map2) {
                    cr3.f(map2, "map");
                    YoutubeFormatViewModel youtubeFormatViewModel = YoutubeFormatViewModel.this;
                    Bundle bundle2 = bundle;
                    YoutubeFormatUtils youtubeFormatUtils = YoutubeFormatUtils.a;
                    xh4.a(map2, "status", youtubeFormatUtils.H());
                    xh4.a(map2, "is_changed", youtubeFormatUtils.G(youtubeFormatViewModel.r()));
                    xh4.a(map2, "trigger_tag", youtubeFormatUtils.I(youtubeFormatViewModel.v()));
                    rp1 rp1Var = rp1.a;
                    xh4.a(map2, "strategy_type", rp1Var.b(bundle2));
                    xh4.a(map2, "get_meta_count", Integer.valueOf(rp1Var.a(bundle2)));
                }
            };
            if (map == null) {
                map = new LinkedHashMap();
                String str = wr1.b.k;
                cr3.e(str, "REPORT_DATA_MAP");
                xh4.a(e, str, map);
            }
            vu2Var.invoke(map);
            dd8 dd8Var = dd8.a;
            map = e;
        }
        if (k.f(context, uu0.d(f.h(map).e()), x()) != 1) {
            return false;
        }
        ProductionEnv.d(this.l, "Start downloading…");
        q48.j(context, R.string.toast_start_downloading, PubnativeRequest.Parameters.TEST);
        rp1.a.d(bundle);
        StartDownloadAdViewModel.y(bundle);
        vp1.g();
        xp2.H(bundle);
        return true;
    }

    public final String m(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return p(str2);
        }
        return str;
    }

    public final String n() {
        return this.e;
    }

    public List o() {
        return uu0.d(this.e);
    }

    public final String p(String str) {
        String str2;
        if (str != null && str.length() > 0) {
            int c0 = StringsKt__StringsKt.c0(str, "?", 0, false, 6, null);
            if (c0 == -1) {
                c0 = StringsKt__StringsKt.c0(str, "#", 0, false, 6, null);
            }
            if (c0 == -1) {
                c0 = str.length();
            }
            str2 = str.substring(0, c0);
            cr3.e(str2, "substring(...)");
        } else {
            str2 = "";
        }
        return "Unconfirmed_download_" + str2;
    }

    public VideoInfo q() {
        VideoInfo videoInfo;
        ExtractResult b = ib2.b.b(this.e);
        if (b != null) {
            videoInfo = b.j();
        } else {
            videoInfo = null;
        }
        if (videoInfo == null) {
            VideoInfo videoInfo2 = new VideoInfo();
            videoInfo2.setSource(this.e);
            return videoInfo2;
        }
        return videoInfo;
    }

    public final String r() {
        String tag = b().getTag();
        cr3.e(tag, "format.tag");
        return tag;
    }

    public final int s() {
        return this.f;
    }

    public final Integer t() {
        return this.h;
    }

    public String toString() {
        String str = this.e;
        int i = this.f;
        Integer num = this.g;
        Integer num2 = this.h;
        int i2 = this.i;
        boolean z = this.j;
        VideoInfo videoInfo = this.k;
        String str2 = this.l;
        Integer num3 = this.m;
        return "YoutubeFormatViewModel(downloadSource='" + str + "', icon=" + i + ", label=" + num + ", info=" + num2 + ", qualityType=" + i2 + ", isSelected=" + z + ", videoInfo=" + videoInfo + ", TAG='" + str2 + "', pageType=" + num3 + ")";
    }

    public final Integer u() {
        return this.g;
    }

    public final Integer v() {
        return this.m;
    }

    public final int w() {
        return this.i;
    }

    public long x() {
        List<Format> list;
        long size = b().getSize();
        VideoInfo videoInfo = this.k;
        if (videoInfo != null) {
            list = videoInfo.getFormats();
        } else {
            list = null;
        }
        if (list != null) {
            VideoInfo videoInfo2 = this.k;
            cr3.c(videoInfo2);
            return cq2.c(videoInfo2.getFormats(), b());
        }
        return size;
    }

    public final VideoInfo y() {
        return this.k;
    }

    public final boolean z() {
        return this.j;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public YoutubeFormatViewModel(java.lang.String r4, int r5, java.lang.Integer r6, java.lang.Integer r7, com.snaptube.extractor.pluginlib.models.Format r8, int r9, boolean r10, com.snaptube.extractor.pluginlib.models.VideoInfo r11) {
        /*
            r3 = this;
            java.lang.String r0 = "downloadSource"
            o.cr3.f(r4, r0)
            java.lang.String r0 = "format"
            o.cr3.f(r8, r0)
            com.snaptube.plugin.extension.util.YoutubeFormatUtils r0 = com.snaptube.plugin.extension.util.YoutubeFormatUtils.a
            java.lang.String r1 = r8.getTag()
            java.lang.String r2 = "format.tag"
            o.cr3.e(r1, r2)
            java.lang.String r0 = r0.r(r1)
            r1 = 1
            r3.<init>(r8, r0, r1)
            r3.e = r4
            r3.f = r5
            r3.g = r6
            r3.h = r7
            r3.i = r9
            r3.j = r10
            r3.k = r11
            java.lang.String r4 = "YoutubeFormatViewModel"
            r3.l = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeFormatViewModel.<init>(java.lang.String, int, java.lang.Integer, java.lang.Integer, com.snaptube.extractor.pluginlib.models.Format, int, boolean, com.snaptube.extractor.pluginlib.models.VideoInfo):void");
    }
}
