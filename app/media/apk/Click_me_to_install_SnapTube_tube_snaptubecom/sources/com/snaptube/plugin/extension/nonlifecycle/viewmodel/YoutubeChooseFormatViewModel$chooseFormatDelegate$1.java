package com.snaptube.plugin.extension.nonlifecycle.viewmodel;

import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeChooseFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeChooseFormatViewModel$chooseFormatDelegate$1;
import com.snaptube.plugin.extension.nonlifecycle.youtubemode.FormatWrap;
import java.util.ArrayList;
import java.util.List;
import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
import o.cr3;
import o.dd8;
import o.fn0;
import o.kg8;
import o.o54;
import o.qr7;
import o.vu2;
import o.w18;
import o.w3;
import o.wu0;
import o.xp2;
import o.zr7;
import rx.c;
/* loaded from: classes3.dex */
public final class YoutubeChooseFormatViewModel$chooseFormatDelegate$1 implements fn0 {
    public final /* synthetic */ YoutubeChooseFormatViewModel a;

    public YoutubeChooseFormatViewModel$chooseFormatDelegate$1(YoutubeChooseFormatViewModel youtubeChooseFormatViewModel) {
        this.a = youtubeChooseFormatViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void n(YoutubeChooseFormatViewModel youtubeChooseFormatViewModel, YoutubeChooseFormatViewModel$chooseFormatDelegate$1 youtubeChooseFormatViewModel$chooseFormatDelegate$1, Throwable th) {
        cr3.f(youtubeChooseFormatViewModel, "this$0");
        cr3.f(youtubeChooseFormatViewModel$chooseFormatDelegate$1, "this$1");
        youtubeChooseFormatViewModel.k = w18.f(th);
        youtubeChooseFormatViewModel$chooseFormatDelegate$1.e(null);
    }

    @Override // o.fn0
    public void a(VideoInfo videoInfo) {
        this.a.A().p(videoInfo);
    }

    @Override // o.fn0
    public void b() {
        qr7 qr7Var;
        String str;
        this.a.k = null;
        qr7Var = this.a.l;
        zr7.a(qr7Var);
        YoutubeChooseFormatViewModel youtubeChooseFormatViewModel = this.a;
        String z = youtubeChooseFormatViewModel.z();
        ChooseFormatViewModel.a aVar = ChooseFormatViewModel.u;
        str = this.a.h;
        c f = xp2.f(z, aVar.c(str));
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeChooseFormatViewModel$chooseFormatDelegate$1$extract$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((VideoInfo) obj);
                return dd8.a;
            }

            public final void invoke(VideoInfo videoInfo) {
                YoutubeChooseFormatViewModel$chooseFormatDelegate$1.this.e(videoInfo);
            }
        };
        w3 w3Var = new w3() { // from class: o.a99
            @Override // o.w3
            public final void call(Object obj) {
                YoutubeChooseFormatViewModel$chooseFormatDelegate$1.m(vu2.this, obj);
            }
        };
        final YoutubeChooseFormatViewModel youtubeChooseFormatViewModel2 = this.a;
        youtubeChooseFormatViewModel.l = f.s0(w3Var, new w3() { // from class: o.b99
            @Override // o.w3
            public final void call(Object obj) {
                YoutubeChooseFormatViewModel$chooseFormatDelegate$1.n(YoutubeChooseFormatViewModel.this, this, (Throwable) obj);
            }
        });
    }

    @Override // o.fn0
    public void c(o54 o54Var) {
        cr3.f(o54Var, SnaptubeNetworkAdapter.MODE);
    }

    @Override // o.fn0
    public String d() {
        String str;
        str = this.a.e;
        return str;
    }

    @Override // o.fn0
    public void e(VideoInfo videoInfo) {
        this.a.B(videoInfo);
    }

    @Override // o.fn0
    public void f(String str) {
        this.a.G(str);
    }

    @Override // o.fn0
    public List g(String str) {
        cr3.f(str, "url");
        List<FormatWrap> b = YoutubeChooseFormatViewModel.p.b();
        ArrayList arrayList = new ArrayList(wu0.t(b, 10));
        for (FormatWrap formatWrap : b) {
            arrayList.add(formatWrap.getFormat());
        }
        return arrayList;
    }

    @Override // o.fn0
    public VideoInfo getData() {
        return (VideoInfo) this.a.A().f();
    }

    @Override // o.fn0
    public void h(VideoInfo videoInfo) {
        kg8.b bVar;
        kg8.b bVar2;
        YoutubeChooseFormatViewModel youtubeChooseFormatViewModel = this.a;
        if (videoInfo != null) {
            xp2 xp2Var = xp2.a;
            bVar2 = youtubeChooseFormatViewModel.j;
            bVar = xp2Var.F(videoInfo, bVar2, youtubeChooseFormatViewModel.A());
        } else {
            bVar = null;
        }
        youtubeChooseFormatViewModel.j = bVar;
    }

    @Override // o.fn0
    public String i() {
        String str;
        str = this.a.f;
        return str;
    }

    @Override // o.fn0
    public Long j() {
        Long l;
        l = this.a.g;
        return l;
    }
}
