package com.snaptube.premium.hybrid.handler;

import android.app.Activity;
import com.dywx.hybrid.handler.base.BaseUrlHandler;
import com.snaptube.player_guide.f;
import com.snaptube.premium.app.d;
import kotlin.Metadata;
import o.cr3;
import o.fb1;
import o.ih3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0010\u001a\u00020\t8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/snaptube/premium/hybrid/handler/AccountHandler;", "Lcom/dywx/hybrid/handler/base/BaseUrlHandler;", "<init>", "()V", "Landroid/app/Activity;", "activity", "Lo/dd8;", "setActivity", "(Landroid/app/Activity;)V", "Lo/ih3;", f.c, "Lo/ih3;", "getMUserManager$snaptube_classicNormalRelease", "()Lo/ih3;", "setMUserManager$snaptube_classicNormalRelease", "(Lo/ih3;)V", "mUserManager", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class AccountHandler extends BaseUrlHandler {
    public ih3 f;

    @NotNull
    public final ih3 getMUserManager$snaptube_classicNormalRelease() {
        ih3 ih3Var = this.f;
        if (ih3Var != null) {
            return ih3Var;
        }
        cr3.w("mUserManager");
        return null;
    }

    @Override // com.dywx.hybrid.handler.base.BaseUrlHandler
    public void setActivity(@Nullable Activity activity) {
        super.setActivity(activity);
        ih3 r = ((d) fb1.c(activity)).r();
        cr3.e(r, "getUserScopeInjector<Use…>(activity).userManager()");
        setMUserManager$snaptube_classicNormalRelease(r);
    }

    public final void setMUserManager$snaptube_classicNormalRelease(@NotNull ih3 ih3Var) {
        cr3.f(ih3Var, "<set-?>");
        this.f = ih3Var;
    }
}
