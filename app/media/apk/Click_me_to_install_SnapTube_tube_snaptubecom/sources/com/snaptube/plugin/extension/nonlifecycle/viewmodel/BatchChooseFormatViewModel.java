package com.snaptube.plugin.extension.nonlifecycle.viewmodel;

import android.content.Context;
import android.os.Bundle;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.BatchChooseFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.youtubemode.StartDownloadEvent;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.utils.BatchDownloadUtil;
import com.snaptube.premium.utils.LifecycleKtxKt;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import o.c61;
import o.cn0;
import o.cq1;
import o.cr3;
import o.dd8;
import o.er1;
import o.i38;
import o.ib2;
import o.k80;
import o.ma6;
import o.nf1;
import o.tu2;
import o.vp1;
import o.vu0;
import o.vu2;
import o.wn0;
import o.wr1;
import o.wu0;
import o.xp2;
import o.zp7;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class BatchChooseFormatViewModel extends SingleContentUIViewModel {
    public static final a s = new a(null);
    public final List m;
    public final List n;

    /* renamed from: o  reason: collision with root package name */
    public final List f402o;
    public final k80 p;
    public boolean q;
    public boolean r;

    /* loaded from: classes3.dex */
    public final class BatchFormatViewModel extends SingleFormatViewModel {
        public final List l;
        public final /* synthetic */ BatchChooseFormatViewModel m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BatchFormatViewModel(BatchChooseFormatViewModel batchChooseFormatViewModel, List list, Format format, String str) {
            super("", format, str, "", false, true, false, null, PsExtractor.AUDIO_STREAM, null);
            cr3.f(list, "sources");
            cr3.f(format, SnaptubeAdModel.KEY_FORMAT);
            cr3.f(str, "name");
            this.m = batchChooseFormatViewModel;
            this.l = list;
        }

        public final boolean F(Context context, Bundle bundle) {
            Object obj;
            String str;
            wn0.a.i(this.l, b(), bundle, this.l.size());
            ArrayList arrayList = new ArrayList();
            ma6.g().e(this.l);
            List list = this.l;
            BatchChooseFormatViewModel batchChooseFormatViewModel = this.m;
            Iterator it2 = list.iterator();
            int i = 0;
            while (true) {
                VideoInfo videoInfo = null;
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
                }
                if (videoInfo == null) {
                    videoInfo = new VideoInfo();
                    videoInfo.setSource(str2);
                    videoInfo.setThumbnailUrl(batchChooseFormatViewModel.A(i));
                }
                wn0.a.h(videoInfo, b(), bundle);
                wr1 e = er1.k().j(videoInfo).g(b()).f(cq1.a(batchChooseFormatViewModel.B(i), true, false, false, b())).h(cn0.e(bundle)).e();
                cr3.e(e, "getInstance().getDownloa…Map)\n            .build()");
                arrayList.add(e);
                i = i2;
            }
            if (er1.k().f(context, arrayList, t()) != this.l.size()) {
                return false;
            }
            ProductionEnv.d("BatchChooseFormatViewModel", "Start downloading…");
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
            xp2.H(bundle);
            StartDownloadEvent startDownloadEvent = new StartDownloadEvent(LifecycleKtxKt.d(context), n(), str, u(), b(), bundle, false);
            ProductionEnv.d("StartDownload", "BatchChooseFormatViewModel - " + startDownloadEvent);
            RxBus.d().g(1114, startDownloadEvent);
            return true;
        }

        @Override // com.snaptube.plugin.extension.nonlifecycle.viewmodel.SingleFormatViewModel, com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel
        public String d() {
            String d = super.d();
            return "≈" + d;
        }

        @Override // com.snaptube.plugin.extension.nonlifecycle.viewmodel.SingleFormatViewModel
        public List n() {
            return this.l;
        }

        @Override // com.snaptube.plugin.extension.nonlifecycle.viewmodel.SingleFormatViewModel
        public long t() {
            return b().getSize();
        }

        @Override // com.snaptube.plugin.extension.nonlifecycle.viewmodel.SingleFormatViewModel
        public void w(final Context context, c61 c61Var, Bundle bundle, final vu2 vu2Var) {
            cr3.f(context, "context");
            cr3.f(c61Var, "scope");
            cr3.f(bundle, "argument");
            cr3.f(vu2Var, "onResult");
            if (!this.m.r) {
                this.m.r = true;
                final Bundle a = cn0.a(bundle);
                tu2 tu2Var = new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.BatchChooseFormatViewModel$BatchFormatViewModel$onDownload$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // o.tu2
                    @NotNull
                    public final Boolean invoke() {
                        boolean F;
                        F = BatchChooseFormatViewModel.BatchFormatViewModel.this.F(context, a);
                        return Boolean.valueOf(F);
                    }
                };
                final BatchChooseFormatViewModel batchChooseFormatViewModel = this.m;
                e(c61Var, tu2Var, new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.BatchChooseFormatViewModel$BatchFormatViewModel$onDownload$2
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
                        batchChooseFormatViewModel.r = false;
                    }
                });
            }
        }
    }

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final List a(float f) {
            ArrayList arrayList = new ArrayList();
            List d = BatchDownloadUtil.d(f);
            cr3.e(d, "getBatchDownloadAudioFormats(totalMins)");
            arrayList.addAll(d);
            List e = BatchDownloadUtil.e(f);
            cr3.e(e, "getBatchDownloadVideoFormats(totalMins)");
            arrayList.addAll(e);
            return arrayList;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BatchChooseFormatViewModel(ChooseFormatViewModel chooseFormatViewModel, List list, List list2, List list3, Long l, k80 k80Var) {
        super(chooseFormatViewModel, l);
        cr3.f(k80Var, "updateListener");
        this.m = list;
        this.n = list2;
        this.f402o = list3;
        this.p = k80Var;
    }

    public final String A(int i) {
        if (j() != null && i >= 0) {
            List j = j();
            cr3.c(j);
            if (i <= j.size() - 1) {
                List j2 = j();
                cr3.c(j2);
                return (String) j2.get(i);
            }
            return null;
        }
        return null;
    }

    public final String B(int i) {
        List list = this.f402o;
        if (list == null || i < 0 || i > list.size() - 1) {
            return null;
        }
        return (String) this.f402o.get(i);
    }

    @Override // o.o24
    public void f() {
        super.f();
        if (this.q) {
            this.q = false;
            this.p.c();
        }
    }

    @Override // o.o24
    public void g() {
        String str;
        long j;
        List list;
        if (m() != null && (list = this.m) != null && (!list.isEmpty())) {
            a aVar = s;
            float f = 0.0f;
            if (((float) m().longValue()) > 0.0f) {
                f = ((float) m().longValue()) / 60;
            }
            List<Format> a2 = aVar.a(f);
            ArrayList arrayList = new ArrayList(wu0.t(a2, 10));
            for (Format format : a2) {
                List list2 = this.m;
                String alias = format.getAlias();
                cr3.e(alias, "it.alias");
                arrayList.add(new BatchFormatViewModel(this, list2, format, alias));
            }
            t(h(arrayList));
        }
        List list3 = this.m;
        if (list3 != null) {
            zp7 zp7Var = zp7.a;
            String quantityString = PhoenixApplication.y().getResources().getQuantityString(R.plurals.count_video_selected, list3.size(), Integer.valueOf(list3.size()));
            cr3.e(quantityString, "getAppContext().resource…\n          size\n        )");
            str = String.format(quantityString, Arrays.copyOf(new Object[0], 0));
            cr3.e(str, "format(...)");
        } else {
            str = "";
        }
        v(str);
        r(this.n);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Long m = m();
        if (m != null) {
            j = m.longValue();
        } else {
            j = 0;
        }
        s(i38.a(timeUnit.toMillis(j)));
        this.q = true;
    }

    @Override // com.snaptube.plugin.extension.nonlifecycle.viewmodel.SingleContentUIViewModel
    public boolean o() {
        return false;
    }

    @Override // com.snaptube.plugin.extension.nonlifecycle.viewmodel.SingleContentUIViewModel
    public List q() {
        return k();
    }
}
