package com.snaptube.plugin.extension.nonlifecycle.viewmodel;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeBatchChooseFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.youtubemode.StartDownloadEvent;
import com.snaptube.plugin.extension.util.YoutubeFormatUtils;
import com.snaptube.premium.controller.DialogHelper;
import com.snaptube.premium.utils.LifecycleKtxKt;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.text.StringsKt__StringsKt;
import o.ab9;
import o.bb9;
import o.c61;
import o.cn0;
import o.cq1;
import o.cr3;
import o.dd8;
import o.er1;
import o.ib2;
import o.ma6;
import o.nf1;
import o.rp1;
import o.tu2;
import o.vp1;
import o.vu0;
import o.vu2;
import o.wn0;
import o.wr1;
import o.xh4;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class YoutubeBatchChooseFormatViewModel extends ab9 {
    public static final a m = new a(null);
    public final List g;
    public final List h;
    public final List i;
    public final bb9 j;
    public final int k;
    public boolean l;

    /* loaded from: classes3.dex */
    public static final class YoutubeBatchFormatViewModel extends YoutubeFormatViewModel {

        /* renamed from: o  reason: collision with root package name */
        public final List f404o;
        public final List p;
        public final List q;
        public boolean r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public YoutubeBatchFormatViewModel(List list, List list2, List list3, String str, int i, Integer num, Integer num2, Format format, int i2, boolean z) {
            super(str, i, num, num2, format, i2, z, null, 128, null);
            cr3.f(list, "sources");
            cr3.f(str, "downloadSource");
            cr3.f(format, SnaptubeAdModel.KEY_FORMAT);
            this.f404o = list;
            this.p = list2;
            this.q = list3;
        }

        public static final void S(final YoutubeBatchFormatViewModel youtubeBatchFormatViewModel, c61 c61Var, final Bundle bundle, final Context context, final vu2 vu2Var, final DialogInterface dialogInterface, int i) {
            cr3.f(youtubeBatchFormatViewModel, "this$0");
            cr3.f(c61Var, "$scope");
            cr3.f(bundle, "$bundle");
            cr3.f(context, "$context");
            cr3.f(vu2Var, "$onResult");
            youtubeBatchFormatViewModel.r = true;
            youtubeBatchFormatViewModel.e(c61Var, new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeBatchChooseFormatViewModel$YoutubeBatchFormatViewModel$onDownload$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // o.tu2
                @NotNull
                public final Boolean invoke() {
                    boolean O;
                    O = YoutubeBatchChooseFormatViewModel.YoutubeBatchFormatViewModel.this.O(bundle, context);
                    return Boolean.valueOf(O);
                }
            }, new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeBatchChooseFormatViewModel$YoutubeBatchFormatViewModel$onDownload$1$2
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
                    youtubeBatchFormatViewModel.r = false;
                }
            });
        }

        @Override // com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeFormatViewModel
        public void A(final Context context, final c61 c61Var, final Bundle bundle, final vu2 vu2Var) {
            cr3.f(context, "context");
            cr3.f(c61Var, "scope");
            cr3.f(bundle, "argument");
            cr3.f(vu2Var, "onResult");
            if (this.r) {
                return;
            }
            final Bundle a = cn0.a(bundle);
            if (R(this.f404o, b())) {
                DialogHelper.a.n(context, new DialogInterface.OnClickListener() { // from class: o.y89
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        YoutubeBatchChooseFormatViewModel.YoutubeBatchFormatViewModel.S(YoutubeBatchChooseFormatViewModel.YoutubeBatchFormatViewModel.this, c61Var, a, context, vu2Var, dialogInterface, i);
                    }
                });
                return;
            }
            this.r = true;
            e(c61Var, new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeBatchChooseFormatViewModel$YoutubeBatchFormatViewModel$onDownload$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // o.tu2
                @NotNull
                public final Boolean invoke() {
                    boolean O;
                    O = YoutubeBatchChooseFormatViewModel.YoutubeBatchFormatViewModel.this.O(bundle, context);
                    return Boolean.valueOf(O);
                }
            }, new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeBatchChooseFormatViewModel$YoutubeBatchFormatViewModel$onDownload$3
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
                    this.r = false;
                }
            });
        }

        public final boolean O(Bundle bundle, Context context) {
            Object obj;
            String str;
            VideoInfo videoInfo;
            Map e;
            Map map;
            wn0.a.i(this.f404o, b(), bundle, this.f404o.size());
            ArrayList arrayList = new ArrayList();
            ma6.g().e(this.f404o);
            Iterator it2 = this.f404o.iterator();
            int i = 0;
            while (true) {
                Map map2 = null;
                dd8 dd8Var = null;
                map2 = null;
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                int i2 = i + 1;
                if (i < 0) {
                    vu0.s();
                }
                String str2 = (String) next;
                ExtractResult b = ib2.b.b(str2);
                if (b != null) {
                    videoInfo = b.j();
                } else {
                    videoInfo = null;
                }
                if (videoInfo == null) {
                    videoInfo = new VideoInfo();
                    videoInfo.setSource(str2);
                    videoInfo.setThumbnailUrl(P(i));
                }
                wn0.a.h(videoInfo, b(), bundle);
                wr1.a f = er1.k().j(videoInfo).g(b()).f(cq1.a(Q(i), true, false, false, b()));
                if (bundle != null && (e = cn0.e(bundle)) != null) {
                    Object obj2 = e.get(wr1.b.k);
                    if (obj2 instanceof Map) {
                        map = (Map) obj2;
                    } else {
                        map = null;
                    }
                    if (map != null) {
                        YoutubeFormatUtils youtubeFormatUtils = YoutubeFormatUtils.a;
                        xh4.a(map, "status", youtubeFormatUtils.H());
                        xh4.a(map, "is_changed", youtubeFormatUtils.G(r()));
                        xh4.a(map, "trigger_tag", youtubeFormatUtils.I(v()));
                        dd8Var = dd8.a;
                    }
                    if (dd8Var == null) {
                        String str3 = wr1.b.k;
                        cr3.e(str3, "REPORT_DATA_MAP");
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        YoutubeFormatUtils youtubeFormatUtils2 = YoutubeFormatUtils.a;
                        xh4.a(linkedHashMap, "status", youtubeFormatUtils2.H());
                        xh4.a(linkedHashMap, "is_changed", youtubeFormatUtils2.G(r()));
                        xh4.a(linkedHashMap, "trigger_tag", youtubeFormatUtils2.I(v()));
                        dd8 dd8Var2 = dd8.a;
                        xh4.a(e, str3, linkedHashMap);
                    }
                    dd8 dd8Var3 = dd8.a;
                    map2 = e;
                }
                wr1 e2 = f.h(map2).e();
                cr3.e(e2, "getInstance().getDownloa…\n                .build()");
                arrayList.add(e2);
                i = i2;
            }
            if (er1.k().f(context, arrayList, x()) != this.f404o.size()) {
                return false;
            }
            ProductionEnv.d("YoutubeBatchChooseFormatViewModel", "Start downloading…");
            rp1.a.d(bundle);
            StartDownloadAdViewModel.y(bundle);
            vp1.g();
            Map i3 = cn0.i(bundle);
            if (i3 != null) {
                obj = i3.get("start_download_page_from");
            } else {
                obj = null;
            }
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            StartDownloadEvent startDownloadEvent = new StartDownloadEvent(LifecycleKtxKt.d(context), o(), str, y(), b(), bundle, false);
            ProductionEnv.d("StartDownload", "YoutubeBatchChooseFormatViewModel - " + startDownloadEvent);
            RxBus.d().g(1114, startDownloadEvent);
            return true;
        }

        public final String P(int i) {
            List list = this.q;
            if (list != null && i >= 0 && i <= list.size() - 1) {
                return (String) this.q.get(i);
            }
            return null;
        }

        public final String Q(int i) {
            List list = this.p;
            if (list == null || i < 0 || i > list.size() - 1) {
                return null;
            }
            return (String) this.p.get(i);
        }

        public final boolean R(List list, Format format) {
            if (list == null || list.isEmpty()) {
                return false;
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (er1.m((String) it2.next(), format)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeFormatViewModel, com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel
        public String d() {
            String d = super.d();
            if (!TextUtils.isEmpty(StringsKt__StringsKt.a1(d).toString())) {
                return "≈" + d;
            }
            return d;
        }

        @Override // com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeFormatViewModel
        public List o() {
            return this.f404o;
        }

        @Override // com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeFormatViewModel
        public VideoInfo q() {
            if (!this.f404o.isEmpty()) {
                VideoInfo videoInfo = new VideoInfo();
                videoInfo.setSource((String) this.f404o.get(0));
                return videoInfo;
            }
            return super.q();
        }

        @Override // com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeFormatViewModel
        public long x() {
            return b().getSize();
        }
    }

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YoutubeBatchChooseFormatViewModel(List list, List list2, List list3, long j, bb9 bb9Var, int i) {
        super(j);
        cr3.f(bb9Var, "updateListener");
        this.g = list;
        this.h = list2;
        this.i = list3;
        this.j = bb9Var;
        this.k = i;
    }

    public static /* synthetic */ List o(YoutubeBatchChooseFormatViewModel youtubeBatchChooseFormatViewModel, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return youtubeBatchChooseFormatViewModel.n(list, z);
    }

    @Override // o.o24
    public void f() {
        super.f();
        if (this.l) {
            boolean z = false;
            this.l = false;
            bb9 bb9Var = this.j;
            VideoInfo j = j();
            if (j != null) {
                z = j.isAllFormatsLoaded();
            }
            bb9Var.a(z);
        }
    }

    @Override // o.o24
    public void g() {
        List list = this.g;
        if (list != null && (!list.isEmpty())) {
            l(o(this, this.g, false, 2, null));
        }
        this.l = true;
    }

    @Override // o.ab9
    public List k() {
        List n;
        List list = this.g;
        if (list == null || (n = n(list, true)) == null) {
            return h();
        }
        return n;
    }

    public final List n(List list, boolean z) {
        float f;
        if (((float) i()) > 0.0f) {
            f = ((float) i()) / 60;
        } else {
            f = 0.0f;
        }
        if (this.k == 0) {
            return YoutubeFormatUtils.a.n(this.h, this.i, list, f, z);
        }
        return YoutubeFormatUtils.a.m(this.h, this.i, list, f);
    }
}
