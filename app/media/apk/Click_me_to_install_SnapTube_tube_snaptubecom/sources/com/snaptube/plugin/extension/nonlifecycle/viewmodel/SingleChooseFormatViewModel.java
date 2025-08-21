package com.snaptube.plugin.extension.nonlifecycle.viewmodel;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.plugin.extension.nonlifecycle.BaseSingleContentUIFragment;
import com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.SingleChooseFormatViewModel;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.aq2;
import o.cc7;
import o.cr3;
import o.dd2;
import o.dd8;
import o.er1;
import o.h28;
import o.i38;
import o.jv2;
import o.mv2;
import o.nf1;
import o.rd5;
import o.sp2;
import o.uu0;
import o.uv2;
import o.vu0;
import o.vu2;
import o.wn3;
import o.xc7;
import o.xp2;
import o.zu0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes3.dex */
public final class SingleChooseFormatViewModel extends SingleContentUIViewModel {
    public static final a r = new a(null);
    public final BaseSingleContentUIFragment m;
    public String n;

    /* renamed from: o  reason: collision with root package name */
    public final xc7 f403o;
    public VideoInfo p;
    public boolean q;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public static final class b implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public b(vu2 vu2Var) {
            cr3.f(vu2Var, "function");
            this.a = vu2Var;
        }

        @Override // o.uv2
        public final mv2 a() {
            return this.a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof rd5) && (obj instanceof uv2)) {
                return cr3.a(a(), ((uv2) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }

        @Override // o.rd5
        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleChooseFormatViewModel(BaseSingleContentUIFragment baseSingleContentUIFragment, ChooseFormatViewModel chooseFormatViewModel, String str, Long l, xc7 xc7Var) {
        super(chooseFormatViewModel, l);
        cr3.f(baseSingleContentUIFragment, "fragment");
        cr3.f(xc7Var, "updateListener");
        this.m = baseSingleContentUIFragment;
        this.n = str;
        this.f403o = xc7Var;
    }

    public static final int F(jv2 jv2Var, Object obj, Object obj2) {
        cr3.f(jv2Var, "$tmp0");
        return ((Number) jv2Var.invoke(obj, obj2)).intValue();
    }

    public final List A(List list, List list2, String str) {
        Object obj;
        int i = 0;
        for (Object obj2 : CollectionsKt___CollectionsKt.U(list)) {
            int i2 = i + 1;
            if (i < 0) {
                vu0.s();
            }
            aq2 aq2Var = (aq2) obj2;
            boolean z = true;
            if (aq2Var.a() == 1) {
                cr3.d(aq2Var, "null cannot be cast to non-null type com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel");
                FormatViewModel formatViewModel = (FormatViewModel) aq2Var;
                Format b2 = formatViewModel.b();
                Iterator it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        obj = it2.next();
                        Format format = (Format) obj;
                        if (TextUtils.equals(format.getTag(), b2.getTag()) && TextUtils.equals(format.getAlias(), b2.getAlias())) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                Format format2 = (Format) obj;
                if (format2 == null && wn3.f(str)) {
                    format2 = wn3.c(list2, b2.getTag());
                }
                if (format2 == null && dd2.i(str)) {
                    format2 = dd2.c(list2, b2.getTag());
                }
                if (format2 != null) {
                    formatViewModel.f(format2);
                    if (aq2Var instanceof SingleFormatViewModel) {
                        ((SingleFormatViewModel) aq2Var).D();
                    }
                }
                if (format2 == null) {
                    z = false;
                }
                formatViewModel.h(z);
            }
            i = i2;
        }
        return list;
    }

    public final void B(VideoInfo videoInfo) {
        this.n = videoInfo.getSource();
        this.p = sp2.e(videoInfo);
        t(E());
        v(G());
        r(C());
        s(D());
        this.f403o.a(videoInfo.isAllFormatsLoaded());
        z();
    }

    public final List C() {
        VideoInfo videoInfo = this.p;
        if (videoInfo != null) {
            String b2 = h28.b(videoInfo);
            if (b2 == null) {
                b2 = "";
            }
            return uu0.d(b2);
        }
        return null;
    }

    public final String D() {
        VideoInfo videoInfo = this.p;
        if (videoInfo != null) {
            return i38.a(videoInfo.getDurationInSecond() * i38.c);
        }
        return null;
    }

    public final List E() {
        List g;
        List p;
        final VideoInfo videoInfo = this.p;
        if (videoInfo == null) {
            return null;
        }
        boolean z = false;
        if (!videoInfo.isAllFormatsLoaded() && this.m.k3() && (p = cc7.a.p(this.n)) != null && !p.isEmpty()) {
            videoInfo.setFormats(p, false);
        }
        List k = k();
        if (k != null && !k.isEmpty() && (this.m.k3() || !videoInfo.isAllFormatsLoaded())) {
            List<aq2> k2 = k();
            cr3.c(k2);
            List<Format> formats = videoInfo.getFormats();
            cr3.e(formats, "it.formats");
            A(k2, sp2.c(formats, videoInfo.getDurationInSecond(), this.n), this.n);
            String n = n();
            if (n != null && n.length() != 0) {
                for (aq2 aq2Var : k2) {
                    if (!(aq2Var instanceof SingleFormatViewModel)) {
                        aq2Var = null;
                    }
                    SingleFormatViewModel singleFormatViewModel = (SingleFormatViewModel) aq2Var;
                    if (singleFormatViewModel != null) {
                        String n2 = n();
                        cr3.c(n2);
                        singleFormatViewModel.B(n2);
                        singleFormatViewModel.C(videoInfo);
                    }
                }
            }
            return k2;
        }
        List<Format> formats2 = videoInfo.getFormats();
        cr3.e(formats2, "formats");
        final SingleChooseFormatViewModel$videoInfoToFormatViewModels$1$viewModelList$1$1 singleChooseFormatViewModel$videoInfoToFormatViewModels$1$viewModelList$1$1 = new jv2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.SingleChooseFormatViewModel$videoInfoToFormatViewModels$1$viewModelList$1$1
            @Override // o.jv2
            @NotNull
            public final Integer invoke(Format format, Format format2) {
                return Integer.valueOf(xp2.a.d(format, format2));
            }
        };
        zu0.w(formats2, new Comparator() { // from class: o.bc7
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int F;
                F = SingleChooseFormatViewModel.F(jv2.this, obj, obj2);
                return F;
            }
        });
        Pair I = xp2.a.I(this.m.i3(), sp2.d(videoInfo, this.n, new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.SingleChooseFormatViewModel$videoInfoToFormatViewModels$1$viewModelList$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            @NotNull
            public final FormatViewModel invoke(@NotNull Format format) {
                cr3.f(format, SnaptubeAdModel.KEY_FORMAT);
                String source = VideoInfo.this.getSource();
                String str = source == null ? "" : source;
                String alias = format.getAlias();
                String str2 = alias == null ? "" : alias;
                String title = videoInfo.getTitle();
                return new SingleFormatViewModel(str, format, str2, title == null ? "" : title, this.p(), true, false, VideoInfo.this);
            }
        }), videoInfo.isAllFormatsLoaded());
        u((((List) I.getFirst()).size() != ((List) I.getSecond()).size() || cc7.a.j(this.n)) ? true : true);
        if (this.m.k3()) {
            g = cc7.a.f(this.m.i3(), (List) I.getFirst(), true);
        } else {
            g = cc7.g(cc7.a, this.m.i3(), (List) I.getSecond(), false, 4, null);
        }
        return g;
    }

    public final String G() {
        VideoInfo videoInfo = this.p;
        if (videoInfo != null) {
            if (p()) {
                n();
            }
            return videoInfo.getTitle();
        }
        return null;
    }

    @Override // o.o24
    public void f() {
        super.f();
        if (this.q) {
            this.q = false;
            this.f403o.b();
        }
    }

    @Override // o.o24
    public void g() {
        LiveData G;
        super.g();
        ChooseFormatViewModel i = i();
        if (i != null && (G = i.G()) != null) {
            G.i(this.m.getViewLifecycleOwner(), new b(new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.SingleChooseFormatViewModel$onViewCreated$1
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((VideoInfo) obj);
                    return dd8.a;
                }

                public final void invoke(@Nullable VideoInfo videoInfo) {
                    if (videoInfo != null) {
                        SingleChooseFormatViewModel.this.B(videoInfo);
                    }
                }
            }));
        }
    }

    @Override // com.snaptube.plugin.extension.nonlifecycle.viewmodel.SingleContentUIViewModel
    public boolean o() {
        return true;
    }

    @Override // com.snaptube.plugin.extension.nonlifecycle.viewmodel.SingleContentUIViewModel
    public List q() {
        int i;
        boolean z;
        boolean z2;
        if (k() == null) {
            return k();
        }
        SingleFormatViewModel m = cc7.a.m(this.m.i3());
        if (m == null) {
            return k();
        }
        List k = k();
        int i2 = -1;
        if (k != null) {
            ListIterator listIterator = k.listIterator(k.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    aq2 aq2Var = (aq2) listIterator.previous();
                    if (aq2Var instanceof SingleFormatViewModel) {
                        z2 = TextUtils.equals(((SingleFormatViewModel) aq2Var).p(), m.p());
                        continue;
                    } else {
                        z2 = false;
                        continue;
                    }
                    if (z2) {
                        i = listIterator.nextIndex();
                        break;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            int i3 = 0;
            for (Object obj : k) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    vu0.s();
                }
                aq2 aq2Var2 = (aq2) obj;
                if (aq2Var2 instanceof SingleFormatViewModel) {
                    SingleFormatViewModel singleFormatViewModel = (SingleFormatViewModel) aq2Var2;
                    if (i == i3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    singleFormatViewModel.A(z);
                    if (i == -1 && singleFormatViewModel.r().h() == m.r().h()) {
                        i = i3;
                    }
                }
                i3 = i4;
            }
            i2 = i;
        }
        if (i2 >= 0) {
            List k2 = k();
            cr3.c(k2);
            if (i2 < k2.size()) {
                m.A(true);
                List k3 = k();
                cr3.c(k3);
                List M0 = CollectionsKt___CollectionsKt.M0(k3);
                M0.set(i2, m);
                return M0;
            }
        }
        return k();
    }

    public final BaseSingleContentUIFragment y() {
        return this.m;
    }

    public final void z() {
        er1.c(this.n).i(this.m, new b(new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.SingleChooseFormatViewModel$queryDownloadedTask$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Boolean) obj);
                return dd8.a;
            }

            public final void invoke(Boolean bool) {
                SingleChooseFormatViewModel.this.y().n3();
            }
        }));
    }
}
