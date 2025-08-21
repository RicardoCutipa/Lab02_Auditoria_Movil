package com.snaptube.plugin.extension.nonlifecycle.viewmodel;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.utils.MediaUtil;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.SingleFormatViewModel;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.controller.DialogHelper;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import java.util.List;
import java.util.Map;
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
import o.q99;
import o.tu2;
import o.uu0;
import o.vu2;
import o.wn0;
import o.wr1;
import o.xp2;
import o.z06;
import o.zp2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public class SingleFormatViewModel extends FormatViewModel {
    public final String e;
    public String f;
    public final boolean g;
    public boolean h;
    public VideoInfo i;
    public zp2 j;
    public boolean k;

    public /* synthetic */ SingleFormatViewModel(String str, Format format, String str2, String str3, boolean z, boolean z2, boolean z3, VideoInfo videoInfo, int i, nf1 nf1Var) {
        this(str, format, str2, str3, z, z2, (i & 64) != 0 ? false : z3, (i & 128) != 0 ? null : videoInfo);
    }

    public static final void x(final SingleFormatViewModel singleFormatViewModel, c61 c61Var, final Bundle bundle, final Context context, final vu2 vu2Var, final DialogInterface dialogInterface, int i) {
        cr3.f(singleFormatViewModel, "this$0");
        cr3.f(c61Var, "$scope");
        cr3.f(bundle, "$bundle");
        cr3.f(context, "$context");
        cr3.f(vu2Var, "$onResult");
        singleFormatViewModel.k = true;
        singleFormatViewModel.e(c61Var, new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.SingleFormatViewModel$onDownload$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                boolean y;
                y = SingleFormatViewModel.this.y(bundle, context, true);
                return Boolean.valueOf(y);
            }
        }, new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.SingleFormatViewModel$onDownload$1$2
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
                singleFormatViewModel.k = false;
            }
        });
    }

    public final void A(boolean z) {
        this.h = z;
    }

    public final void B(String str) {
        cr3.f(str, "<set-?>");
        this.f = str;
    }

    public final void C(VideoInfo videoInfo) {
        this.i = videoInfo;
    }

    public final void D() {
        z(xp2.a.y(b(), this.e));
    }

    @Override // com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel
    public String d() {
        long j;
        if (MediaUtil.l(b().getTag())) {
            VideoInfo videoInfo = this.i;
            if (videoInfo != null) {
                j = videoInfo.getDurationInSecond();
            } else {
                j = 0;
            }
            if (j > 0) {
                xp2 xp2Var = xp2.a;
                VideoInfo videoInfo2 = this.i;
                cr3.c(videoInfo2);
                return "≈" + e08.m(xp2Var.e(videoInfo2.getDurationInSecond()));
            }
        }
        if (!ag4.l(b().getDownloadUrl()) && t() > 0) {
            String m = e08.m(t());
            cr3.e(m, "formatSizeInfo(getSizeLong().toDouble())");
            return m;
        }
        return "";
    }

    public final String l() {
        return r().c();
    }

    public final String m() {
        return r().d();
    }

    public List n() {
        return uu0.d(this.e);
    }

    public final VideoInfo o() {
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

    public final String p() {
        String tag = b().getTag();
        String alias = b().getAlias();
        return tag + "_" + alias;
    }

    public final int q() {
        return r().b();
    }

    public final zp2 r() {
        zp2 zp2Var = this.j;
        if (zp2Var != null) {
            return zp2Var;
        }
        cr3.w("info");
        return null;
    }

    public final String s() {
        if (xp2.u(b()) && TextUtils.equals(c(), "video0")) {
            return DownloadInfo.ALIAS_MP4;
        }
        return r().g();
    }

    public long t() {
        List<Format> list;
        long size = b().getSize();
        VideoInfo videoInfo = this.i;
        if (videoInfo != null) {
            list = videoInfo.getFormats();
        } else {
            list = null;
        }
        if (list != null) {
            VideoInfo videoInfo2 = this.i;
            cr3.c(videoInfo2);
            return cq2.c(videoInfo2.getFormats(), b());
        }
        return size;
    }

    public final VideoInfo u() {
        return this.i;
    }

    public final boolean v() {
        return this.h;
    }

    public void w(final Context context, final c61 c61Var, final Bundle bundle, final vu2 vu2Var) {
        cr3.f(context, "context");
        cr3.f(c61Var, "scope");
        cr3.f(bundle, "argument");
        cr3.f(vu2Var, "onResult");
        if (this.k) {
            return;
        }
        final Bundle a = cn0.a(bundle);
        if (er1.m(this.e, b())) {
            DialogHelper.a.n(context, new DialogInterface.OnClickListener() { // from class: o.dc7
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    SingleFormatViewModel.x(SingleFormatViewModel.this, c61Var, a, context, vu2Var, dialogInterface, i);
                }
            });
            return;
        }
        this.k = true;
        e(c61Var, new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.SingleFormatViewModel$onDownload$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                boolean y;
                y = SingleFormatViewModel.this.y(bundle, context, false);
                return Boolean.valueOf(y);
            }
        }, new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.SingleFormatViewModel$onDownload$3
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
                this.k = false;
            }
        });
    }

    public final boolean y(Bundle bundle, Context context, boolean z) {
        Map map;
        Object obj;
        Map i;
        VideoInfo o2 = o();
        ma6.g().f(this.e);
        wn0.g(o2, b(), bundle);
        String u = q99.u(this.f, this.e);
        er1 k = er1.k();
        wr1.a f = er1.k().j(o2).g(b()).f(cq1.a(u, !this.g, z, false, b()));
        String str = null;
        if (bundle != null) {
            map = cn0.e(bundle);
        } else {
            map = null;
        }
        if (k.f(context, uu0.d(f.h(map).e()), t()) != 1) {
            return false;
        }
        if (bundle != null && (i = cn0.i(bundle)) != null) {
            obj = i.get("start_download_page_from");
        } else {
            obj = null;
        }
        xp2.H(bundle);
        if (bundle != null) {
            str = cn0.j(bundle);
        }
        if (!z06.a(str) && obj == null) {
            String string = PhoenixApplication.y().getString(R.string.new_toast_start_downloading);
            cr3.e(string, "getAppContext().getStrin…_toast_start_downloading)");
            q48.n(context, string, 1);
        }
        return true;
    }

    public final void z(zp2 zp2Var) {
        cr3.f(zp2Var, "<set-?>");
        this.j = zp2Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleFormatViewModel(String str, Format format, String str2, String str3, boolean z, boolean z2, boolean z3, VideoInfo videoInfo) {
        super(format, str2, z2);
        cr3.f(str, "downloadSource");
        cr3.f(format, SnaptubeAdModel.KEY_FORMAT);
        cr3.f(str2, "name");
        cr3.f(str3, "title");
        this.e = str;
        this.f = str3;
        this.g = z;
        this.h = z3;
        this.i = videoInfo;
        D();
    }
}
