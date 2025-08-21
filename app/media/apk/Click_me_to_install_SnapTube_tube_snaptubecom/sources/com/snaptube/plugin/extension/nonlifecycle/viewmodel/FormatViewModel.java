package com.snaptube.plugin.extension.nonlifecycle.viewmodel;

import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.extractor.pluginlib.models.Format;
import o.aq2;
import o.c61;
import o.cr3;
import o.nn1;
import o.tu2;
import o.vu2;
import o.zd0;
/* loaded from: classes3.dex */
public abstract class FormatViewModel extends aq2 {
    public Format b;
    public String c;
    public boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatViewModel(Format format, String str, boolean z) {
        super(1);
        cr3.f(format, SnaptubeAdModel.KEY_FORMAT);
        cr3.f(str, "name");
        this.b = format;
        this.c = str;
        this.d = z;
    }

    public final Format b() {
        return this.b;
    }

    public final String c() {
        return this.c;
    }

    public abstract String d();

    public final void e(c61 c61Var, tu2 tu2Var, vu2 vu2Var) {
        cr3.f(c61Var, "scope");
        cr3.f(tu2Var, "ioExecute");
        cr3.f(vu2Var, "mainExecute");
        zd0.d(c61Var, nn1.b(), null, new FormatViewModel$launchInScope$1(tu2Var, vu2Var, null), 2, null);
    }

    public final void f(Format format) {
        cr3.f(format, "<set-?>");
        this.b = format;
    }

    public final void g(String str) {
        cr3.f(str, "<set-?>");
        this.c = str;
    }

    public final void h(boolean z) {
        this.d = z;
    }
}
