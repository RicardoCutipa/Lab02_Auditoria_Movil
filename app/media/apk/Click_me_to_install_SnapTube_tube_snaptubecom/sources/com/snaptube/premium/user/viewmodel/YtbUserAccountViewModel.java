package com.snaptube.premium.user.viewmodel;

import androidx.lifecycle.LiveData;
import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.premium.app.PhoenixApplication;
import o.cr3;
import o.cz4;
import o.gt8;
import o.ih3;
import o.it8;
import o.nn1;
import o.zd0;
/* loaded from: classes4.dex */
public final class YtbUserAccountViewModel extends gt8 {
    public final String a = "YtbUserAccountViewModel";
    public final ih3 b = PhoenixApplication.B().b().r();
    public final IYouTubeDataAdapter c;
    public final cz4 d;
    public final LiveData e;
    public final cz4 f;
    public final LiveData g;
    public boolean h;

    public YtbUserAccountViewModel() {
        IYouTubeDataAdapter s = PhoenixApplication.B().b().s();
        cr3.e(s, "getInstance().userComponent.youtubeDataAdapter()");
        this.c = s;
        cz4 cz4Var = new cz4();
        this.d = cz4Var;
        this.e = cz4Var;
        cz4 cz4Var2 = new cz4();
        this.f = cz4Var2;
        this.g = cz4Var2;
    }

    public final void N() {
        if (this.b.d()) {
            zd0.d(it8.a(this), nn1.b(), null, new YtbUserAccountViewModel$fetchUserYoutubeAccount$1(this, null), 2, null);
        }
    }

    public final LiveData S() {
        return this.g;
    }

    public final LiveData T() {
        return this.e;
    }

    public final boolean V() {
        return this.h;
    }

    public final void W() {
        cz4 cz4Var = this.f;
        Integer num = (Integer) cz4Var.f();
        if (num == null) {
            num = 0;
        }
        cz4Var.p(Integer.valueOf(num.intValue() + 1));
    }

    public final void X(boolean z) {
        this.h = z;
    }
}
