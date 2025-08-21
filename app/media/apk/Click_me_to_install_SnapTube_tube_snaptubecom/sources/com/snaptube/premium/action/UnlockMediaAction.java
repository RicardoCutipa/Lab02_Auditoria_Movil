package com.snaptube.premium.action;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.dayuwuxian.safebox.bean.MediaFile;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.R;
import com.snaptube.premium.action.UnlockMediaAction;
import com.snaptube.premium.vault.LockManager;
import o.am4;
import o.cr3;
import o.dd8;
import o.dl8;
import o.lq6;
import o.q48;
import o.sq5;
import o.vu0;
import o.vu2;
import o.w3;
import o.yh;
/* loaded from: classes3.dex */
public final class UnlockMediaAction extends a {
    public final Context c;
    public final String d;
    public MediaFile e;

    public UnlockMediaAction(Context context, String str) {
        cr3.f(context, "context");
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        this.c = context;
        this.d = str;
    }

    public static final void m(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void n(UnlockMediaAction unlockMediaAction, Throwable th) {
        cr3.f(unlockMediaAction, "this$0");
        lq6.g("unlock_failed", "vault", "single", vu0.f(unlockMediaAction.e));
        unlockMediaAction.e(th);
        sq5.a.f654o.a(unlockMediaAction.c).u(ContextCompat.getDrawable(unlockMediaAction.c, R.drawable.pic_failed)).F(unlockMediaAction.c.getString(R.string.vault_all_unlocks_failed)).B(unlockMediaAction.c.getString(R.string.ok)).b().show();
        dl8.e(th, unlockMediaAction.d, null, null, 12, null);
    }

    @Override // o.u3
    public void execute() {
        MediaFile b = am4.b(this.d);
        this.e = b;
        lq6.g("unlock_start", "vault", "single", vu0.f(b));
        rx.c W = LockManager.a.k0(this.d, "vault_add").W(yh.c());
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.action.UnlockMediaAction$execute$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Boolean) obj);
                return dd8.a;
            }

            public final void invoke(Boolean bool) {
                MediaFile mediaFile;
                a.h(UnlockMediaAction.this, null, 1, null);
                LockManager.a.R(false, vu0.f(UnlockMediaAction.this.p()));
                cr3.e(bool, "it");
                if (bool.booleanValue()) {
                    q48.e(UnlockMediaAction.this.o(), R.string.vault_unlock_sdcard_no_path);
                }
                mediaFile = UnlockMediaAction.this.e;
                lq6.g("unlock_succeed", "vault", "single", vu0.f(mediaFile));
            }
        };
        W.s0(new w3() { // from class: o.od8
            @Override // o.w3
            public final void call(Object obj) {
                UnlockMediaAction.m(vu2.this, obj);
            }
        }, new w3() { // from class: o.pd8
            @Override // o.w3
            public final void call(Object obj) {
                UnlockMediaAction.n(UnlockMediaAction.this, (Throwable) obj);
            }
        });
    }

    public final Context o() {
        return this.c;
    }

    public final String p() {
        return this.d;
    }
}
