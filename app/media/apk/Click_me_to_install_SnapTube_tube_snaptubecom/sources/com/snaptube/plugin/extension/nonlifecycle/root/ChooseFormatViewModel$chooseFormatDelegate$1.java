package com.snaptube.plugin.extension.nonlifecycle.root;

import android.os.Bundle;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatViewModel$chooseFormatDelegate$1;
import java.util.List;
import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
import o.cn0;
import o.cr3;
import o.cz4;
import o.dd8;
import o.eb6;
import o.fn0;
import o.kg8;
import o.o54;
import o.qr7;
import o.vu2;
import o.w18;
import o.w3;
import o.xp2;
import o.zr7;
import rx.c;
/* loaded from: classes3.dex */
public final class ChooseFormatViewModel$chooseFormatDelegate$1 implements fn0 {
    public final /* synthetic */ ChooseFormatViewModel a;

    public ChooseFormatViewModel$chooseFormatDelegate$1(ChooseFormatViewModel chooseFormatViewModel) {
        this.a = chooseFormatViewModel;
    }

    public static final void m(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void n(ChooseFormatViewModel chooseFormatViewModel, ChooseFormatViewModel$chooseFormatDelegate$1 chooseFormatViewModel$chooseFormatDelegate$1, Throwable th) {
        cr3.f(chooseFormatViewModel, "this$0");
        cr3.f(chooseFormatViewModel$chooseFormatDelegate$1, "this$1");
        chooseFormatViewModel.q = w18.f(th);
        chooseFormatViewModel$chooseFormatDelegate$1.e(null);
    }

    @Override // o.fn0
    public void a(VideoInfo videoInfo) {
        cz4 cz4Var;
        cz4Var = this.a.k;
        cz4Var.p(videoInfo);
    }

    @Override // o.fn0
    public void b() {
        boolean z;
        qr7 qr7Var;
        String str;
        Bundle arguments = this.a.y().getArguments();
        if (arguments != null) {
            z = cr3.a(cn0.p(arguments), Boolean.TRUE);
        } else {
            z = false;
        }
        if (!z) {
            this.a.q = null;
            qr7Var = this.a.p;
            zr7.a(qr7Var);
            ChooseFormatViewModel chooseFormatViewModel = this.a;
            String F = chooseFormatViewModel.F();
            ChooseFormatViewModel.a aVar = ChooseFormatViewModel.u;
            str = this.a.i;
            c f = xp2.f(F, aVar.c(str));
            final vu2 vu2Var = new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatViewModel$chooseFormatDelegate$1$extract$1
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((VideoInfo) obj);
                    return dd8.a;
                }

                public final void invoke(VideoInfo videoInfo) {
                    ChooseFormatViewModel$chooseFormatDelegate$1.this.e(videoInfo);
                }
            };
            w3 w3Var = new w3() { // from class: o.bo0
                @Override // o.w3
                public final void call(Object obj) {
                    ChooseFormatViewModel$chooseFormatDelegate$1.m(vu2.this, obj);
                }
            };
            final ChooseFormatViewModel chooseFormatViewModel2 = this.a;
            chooseFormatViewModel.p = f.s0(w3Var, new w3() { // from class: o.co0
                @Override // o.w3
                public final void call(Object obj) {
                    ChooseFormatViewModel$chooseFormatDelegate$1.n(ChooseFormatViewModel.this, this, (Throwable) obj);
                }
            });
        }
    }

    @Override // o.fn0
    public void c(o54 o54Var) {
        cr3.f(o54Var, SnaptubeNetworkAdapter.MODE);
        this.a.V(o54Var);
    }

    @Override // o.fn0
    public String d() {
        String str;
        str = this.a.f;
        return str;
    }

    @Override // o.fn0
    public void e(VideoInfo videoInfo) {
        this.a.H(videoInfo);
    }

    @Override // o.fn0
    public void f(String str) {
        this.a.R(str);
    }

    @Override // o.fn0
    public List g(String str) {
        cr3.f(str, "url");
        this.a.Q(eb6.a.b(str));
        return this.a.E();
    }

    @Override // o.fn0
    public VideoInfo getData() {
        return (VideoInfo) this.a.G().f();
    }

    @Override // o.fn0
    public void h(VideoInfo videoInfo) {
        kg8.b bVar;
        kg8.b bVar2;
        cz4 cz4Var;
        ChooseFormatViewModel chooseFormatViewModel = this.a;
        if (videoInfo != null) {
            xp2 xp2Var = xp2.a;
            bVar2 = chooseFormatViewModel.f401o;
            cz4Var = chooseFormatViewModel.k;
            bVar = xp2Var.F(videoInfo, bVar2, cz4Var);
        } else {
            bVar = null;
        }
        chooseFormatViewModel.f401o = bVar;
    }

    @Override // o.fn0
    public String i() {
        String str;
        str = this.a.g;
        return str;
    }

    @Override // o.fn0
    public Long j() {
        Long l;
        l = this.a.h;
        return l;
    }
}
