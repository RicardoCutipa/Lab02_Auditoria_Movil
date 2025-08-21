package com.snaptube.premium.controller;

import android.app.Dialog;
import android.content.DialogInterface;
import androidx.fragment.app.Fragment;
import com.snaptube.premium.controller.BaseSpaceTipDialogHelper;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import o.cr3;
import o.dd8;
import o.it3;
import o.jb1;
import o.k24;
import o.l31;
import o.nf1;
import o.ou6;
import o.vc5;
import o.vu2;
import o.xh;
import o.zd0;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public class BaseSpaceTipDialogHelper {
    public static final a e = new a(null);
    public final Fragment a;
    public it3 b;
    public Dialog c;
    public boolean d;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public BaseSpaceTipDialogHelper(Fragment fragment) {
        cr3.f(fragment, "fragment");
        this.a = fragment;
    }

    public static final void n(BaseSpaceTipDialogHelper baseSpaceTipDialogHelper, DialogInterface dialogInterface) {
        cr3.f(baseSpaceTipDialogHelper, "this$0");
        baseSpaceTipDialogHelper.c = null;
    }

    public static final void r(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void s(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public void C(String str) {
        it3 it3Var = this.b;
        if (it3Var != null) {
            it3.a.a(it3Var, null, 1, null);
        }
        zd0.d(k24.a(this.a), null, null, new BaseSpaceTipDialogHelper$tryShowSpaceNotEnoughDialog$1(this, str, null), 3, null);
    }

    public final it3 g() {
        return this.b;
    }

    public final Dialog h() {
        return this.c;
    }

    public void i(long j, String str) {
        if (this.c == null) {
            Dialog h = DialogHelper.a.h(this.a.getContext(), j, str);
            this.c = h;
            if (h != null) {
                h.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o.e70
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        BaseSpaceTipDialogHelper.n(BaseSpaceTipDialogHelper.this, dialogInterface);
                    }
                });
            }
        }
        Dialog dialog = this.c;
        if (dialog != null) {
            dialog.show();
        }
    }

    public final void o(final vu2 vu2Var) {
        cr3.f(vu2Var, "complete");
        if (this.d) {
            return;
        }
        this.d = true;
        vc5 s = jb1.s(GlobalConfig.getAppContext()).k().B(ou6.c()).s(xh.c());
        final vu2 vu2Var2 = new vu2() { // from class: com.snaptube.premium.controller.BaseSpaceTipDialogHelper$requestJunkInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).longValue());
                return dd8.a;
            }

            public final void invoke(long j) {
                ProductionEnv.debugLog("BaseSpaceTipDialogHelper", "requestJunkInfo " + j);
                BaseSpaceTipDialogHelper.this.d = false;
                vu2Var.invoke(Long.valueOf(j));
            }
        };
        l31 l31Var = new l31() { // from class: o.c70
            @Override // o.l31
            public final void accept(Object obj) {
                BaseSpaceTipDialogHelper.r(vu2.this, obj);
            }
        };
        final vu2 vu2Var3 = new vu2() { // from class: com.snaptube.premium.controller.BaseSpaceTipDialogHelper$requestJunkInfo$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return dd8.a;
            }

            public final void invoke(@Nullable Throwable th) {
                BaseSpaceTipDialogHelper.this.d = false;
                ProductionEnv.logException("BaseSpaceTipDialogHelper", th);
            }
        };
        s.x(l31Var, new l31() { // from class: o.d70
            @Override // o.l31
            public final void accept(Object obj) {
                BaseSpaceTipDialogHelper.s(vu2.this, obj);
            }
        });
    }

    public final void t(it3 it3Var) {
        this.b = it3Var;
    }

    public final void y(Dialog dialog) {
        this.c = dialog;
    }
}
