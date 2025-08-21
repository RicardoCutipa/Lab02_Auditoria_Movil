package com.snaptube.premium.dialog.coordinator.element;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import com.snaptube.base.ktx.ObservableKt;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewModel;
import com.snaptube.premium.dialog.coordinator.IPopElement;
import com.snaptube.premium.utils.CopyLinkDownloadUtils;
import com.wandoujia.base.utils.RxBus;
import dagger.Lazy;
import o.cr3;
import o.dd7;
import o.dd8;
import o.f60;
import o.gb9;
import o.pn0;
import o.qr7;
import o.te3;
import o.tt0;
import o.um6;
import o.uu0;
import o.vu2;
import o.vv7;
import org.jetbrains.annotations.NotNull;
import rx.c;
/* loaded from: classes4.dex */
public final class CopyLinkPopElement extends f60 implements te3 {
    public final Lazy k;
    public String l;
    public qr7 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CopyLinkPopElement(AppCompatActivity appCompatActivity, Lazy lazy) {
        super(appCompatActivity);
        cr3.f(appCompatActivity, "activity");
        this.k = lazy;
    }

    @Override // o.f60
    public boolean T(ViewGroup viewGroup, View view) {
        String str;
        if (!vv7.U(this.a) || (str = this.l) == null || str.length() == 0 || !Z(this.l)) {
            return false;
        }
        CopyLinkDownloadUtils.a.j(this.l);
        X();
        return true;
    }

    @Override // o.f60
    public boolean V() {
        return true;
    }

    public final void X() {
        c c = RxBus.d().c(1193);
        cr3.e(c, "getInstance()\n          …SE_FORMAT_DIALOG_DISMISS)");
        this.m = ObservableKt.i(c, new vu2() { // from class: com.snaptube.premium.dialog.coordinator.element.CopyLinkPopElement$subscribeChooseFormatDismiss$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull RxBus.d dVar) {
                cr3.f(dVar, NotificationCompat.CATEGORY_EVENT);
                if (dVar.a == 1193) {
                    CopyLinkPopElement.this.h();
                }
            }
        });
    }

    public final boolean Z(String str) {
        String str2;
        if (str == null || !dd7.a(str)) {
            return false;
        }
        ChooseFormatAdRewardViewModel.j.e();
        if (pn0.d(this.a.getSupportFragmentManager())) {
            return false;
        }
        if (gb9.j(str)) {
            str2 = "clip_internal_playlist";
        } else {
            str2 = "clip_internal";
        }
        new pn0.a().c(new pn0.c().e(str).m(str2)).f(uu0.d(str), true, this.a);
        return true;
    }

    @Override // com.snaptube.premium.dialog.coordinator.IPopElement
    public int c() {
        return 1;
    }

    @Override // o.f60, com.snaptube.premium.dialog.coordinator.IPopElement
    public boolean f(IPopElement iPopElement) {
        return false;
    }

    @Override // o.f60
    public void h() {
        super.h();
        qr7 qr7Var = this.m;
        if (qr7Var != null) {
            um6.a(qr7Var);
        }
    }

    @Override // o.f60
    public boolean o() {
        return true;
    }

    @Override // o.f60
    public boolean s() {
        CopyLinkDownloadUtils copyLinkDownloadUtils = CopyLinkDownloadUtils.a;
        String i = copyLinkDownloadUtils.i(tt0.b());
        this.l = i;
        return copyLinkDownloadUtils.b(i, CopyLinkDownloadUtils.Position.APP_START_MONITOR);
    }

    @Override // o.f60
    public boolean t() {
        return true;
    }
}
