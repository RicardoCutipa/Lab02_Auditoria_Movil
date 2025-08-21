package com.snaptube.premium.action;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.dayuwuxian.safebox.bean.MediaFile;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.permission.a;
import com.snaptube.premium.R;
import com.snaptube.premium.action.LockMediaAction;
import java.util.concurrent.Callable;
import o.am4;
import o.cr3;
import o.di2;
import o.ib7;
import o.lo5;
import o.no5;
import o.pu6;
import o.sq5;
import o.vu2;
import o.w3;
import o.yh;
/* loaded from: classes3.dex */
public final class LockMediaAction extends com.snaptube.premium.action.a {
    public final Context c;
    public final String d;
    public final String e;
    public MediaFile f;

    /* loaded from: classes3.dex */
    public static final class a extends ib7 {
        public a() {
        }

        @Override // o.ib7
        public void d() {
            if (no5.g()) {
                LockMediaAction.this.r();
            }
        }
    }

    public LockMediaAction(Context context, String str, String str2) {
        cr3.f(context, "context");
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        cr3.f(str2, "source");
        this.c = context;
        this.d = str;
        this.e = str2;
    }

    public static final MediaFile s(LockMediaAction lockMediaAction) {
        cr3.f(lockMediaAction, "this$0");
        return am4.b(lockMediaAction.d);
    }

    public static final void t(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    @Override // o.u3
    public void execute() {
        if (no5.g()) {
            r();
            return;
        }
        com.snaptube.permission.a a2 = new a.C0382a().g(no5.e()).e(R.string.allow_files_access_to_use_vault).h(new a()).d(1).b(true).i("lock_into_vault").a();
        lo5 a3 = lo5.a();
        Context context = this.c;
        if (!(context instanceof AppCompatActivity)) {
            context = null;
        }
        a3.e((Activity) context, a2);
    }

    public final String p() {
        return this.d;
    }

    public final String q() {
        return this.e;
    }

    public final void r() {
        if (!di2.v(this.d)) {
            u();
            return;
        }
        rx.c W = rx.c.K(new Callable() { // from class: o.u94
            @Override // java.util.concurrent.Callable
            public final Object call() {
                MediaFile s;
                s = LockMediaAction.s(LockMediaAction.this);
                return s;
            }
        }).x0(pu6.d()).W(yh.c());
        final LockMediaAction$realLock$2 lockMediaAction$realLock$2 = new LockMediaAction$realLock$2(this);
        W.r0(new w3() { // from class: o.v94
            @Override // o.w3
            public final void call(Object obj) {
                LockMediaAction.t(vu2.this, obj);
            }
        });
    }

    public final void u() {
        sq5.a.f654o.a(this.c).t(R.drawable.pic_failed).E(R.string.vault_partial_failed_dialog_title).C(R.string.vault_lock_failed_not_exist).A(R.string.ok).b().show();
    }

    public final void v() {
        sq5.a.f654o.a(this.c).t(R.drawable.pic_failed).E(R.string.vault_all_locks_failed).A(R.string.ok).b().show();
    }
}
