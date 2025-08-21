package com.snaptube.premium.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.snaptube.premium.R;
import com.wandoujia.em.common.protomodel.Card;
import kotlin.Metadata;
import o.cr3;
import o.fb1;
import o.vc3;
import o.wc3;
import o.yv6;
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000e\u0010\u0004J\u0019\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\u0004R\"\u0010)\u001a\u00020\"8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/snaptube/premium/activity/BaseFragmentActivity;", "Lcom/snaptube/premium/activity/BaseSwipeBackActivity;", "Lo/vc3;", "<init>", "()V", "Lo/dd8;", "H0", "", "C0", "()I", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "G0", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "onResume", "Landroidx/fragment/app/Fragment;", "L0", "()Landroidx/fragment/app/Fragment;", "", "N0", "()Ljava/lang/String;", "Landroid/content/Context;", "context", "Lcom/wandoujia/em/common/protomodel/Card;", "card", "", "g0", "(Landroid/content/Context;Lcom/wandoujia/em/common/protomodel/Card;Landroid/content/Intent;)Z", "P0", "Lo/wc3;", com.mbridge.msdk.c.h.a, "Lo/wc3;", "E0", "()Lo/wc3;", "O0", "(Lo/wc3;)V", "mMixedListDelegate", "i", "Landroidx/fragment/app/Fragment;", "mFragment", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public abstract class BaseFragmentActivity extends BaseSwipeBackActivity implements vc3 {
    public wc3 h;
    public Fragment i;

    private final void H0() {
        setTitle(N0());
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity
    public int C0() {
        return R.layout.activity_fragment_container;
    }

    public final wc3 E0() {
        wc3 wc3Var = this.h;
        if (wc3Var != null) {
            return wc3Var;
        }
        cr3.w("mMixedListDelegate");
        return null;
    }

    public void G0() {
    }

    public abstract Fragment L0();

    public String N0() {
        return null;
    }

    public final void O0(wc3 wc3Var) {
        cr3.f(wc3Var, "<set-?>");
        this.h = wc3Var;
    }

    public final void P0() {
        Fragment findFragmentById = getSupportFragmentManager().findFragmentById(R.id.root_container);
        if (findFragmentById == null) {
            findFragmentById = L0();
            getSupportFragmentManager().beginTransaction().replace(R.id.root_container, findFragmentById, findFragmentById.getClass().getSimpleName()).commitAllowingStateLoss();
        }
        this.i = findFragmentById;
    }

    @Override // o.vc3
    public boolean g0(Context context, Card card, Intent intent) {
        cr3.f(context, "context");
        cr3.f(intent, "intent");
        return E0().g0(context, card, intent);
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        wc3 b = ((com.snaptube.premium.app.d) fb1.c(this)).b();
        cr3.e(b, "getUserScopeInjector<Use…this).mixedListDelegate()");
        O0(b);
        G0();
        P0();
        H0();
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        P0();
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        yv6 yv6Var;
        super.onResume();
        Fragment fragment = this.i;
        if (fragment instanceof yv6) {
            yv6Var = (yv6) fragment;
        } else {
            yv6Var = null;
        }
        if (yv6Var != null) {
            yv6Var.T0();
        }
    }
}
