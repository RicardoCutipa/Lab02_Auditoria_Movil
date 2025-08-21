package com.snaptube.premium.selfupgrade.normal;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ktx.view.ViewKt;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.selfupgrade.BaseUpgradeActivity;
import com.snaptube.premium.selfupgrade.CheckSelfUpgradeManager;
import com.snaptube.premium.selfupgrade.a;
import com.snaptube.premium.selfupgrade.incremental_upgrade.UpgradeConfig;
import com.snaptube.premium.selfupgrade.incremental_upgrade.b;
import com.snaptube.premium.selfupgrade.normal.NormalUpdateActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.dd8;
import o.ke8;
import o.me8;
import o.nf1;
import o.rw0;
import o.vu2;
import o.wq7;
import o.zu8;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0001&B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\fJ\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u0019\u0010\u001e\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010\u0004R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/snaptube/premium/selfupgrade/normal/NormalUpdateActivity;", "Lcom/snaptube/premium/selfupgrade/BaseUpgradeActivity;", "Lo/rw0;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "", "h1", "()Ljava/lang/String;", "Landroidx/appcompat/widget/Toolbar;", "m1", "()Landroidx/appcompat/widget/Toolbar;", "Landroid/view/View;", "l1", "()Landroid/view/View;", "u1", "a1", "Lo/zu8;", "o1", "()Lo/zu8;", "i1", "t1", "y1", "onBackPressed", "", "args", "n", "(Ljava/lang/Object;)V", "d2", "Lo/me8;", "q", "Lo/me8;", "binding", CampaignEx.JSON_KEY_AD_R, "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nNormalUpdateActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NormalUpdateActivity.kt\ncom/snaptube/premium/selfupgrade/normal/NormalUpdateActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,147:1\n262#2,2:148\n*S KotlinDebug\n*F\n+ 1 NormalUpdateActivity.kt\ncom/snaptube/premium/selfupgrade/normal/NormalUpdateActivity\n*L\n77#1:148,2\n*E\n"})
/* loaded from: classes4.dex */
public final class NormalUpdateActivity extends BaseUpgradeActivity implements rw0 {
    public static final a r = new a(null);
    public me8 q;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(Context context, UpgradeConfig upgradeConfig, String str) {
            cr3.f(context, "context");
            cr3.f(upgradeConfig, "updateConfig");
            cr3.f(str, "from");
            NavigationManager.q1(context, new Intent(context, NormalUpdateActivity.class).putExtra("extra_update_config", upgradeConfig).putExtra("extra_update_from", str));
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final void b2(NormalUpdateActivity normalUpdateActivity, View view) {
        cr3.f(normalUpdateActivity, "this$0");
        normalUpdateActivity.d2();
        if (Config.p4()) {
            ke8.d(normalUpdateActivity, normalUpdateActivity.d1(), normalUpdateActivity.j1(), normalUpdateActivity);
        } else {
            normalUpdateActivity.a1();
        }
    }

    public static final void c2(NormalUpdateActivity normalUpdateActivity, View view) {
        cr3.f(normalUpdateActivity, "this$0");
        normalUpdateActivity.d2();
        normalUpdateActivity.x1();
    }

    @Override // com.snaptube.premium.selfupgrade.BaseUpgradeActivity
    public void a1() {
        finish();
    }

    public final void d2() {
        CheckSelfUpgradeManager.d0(d1().getVersion());
    }

    @Override // com.snaptube.premium.selfupgrade.BaseUpgradeActivity
    public String h1() {
        return "normal_upgrade";
    }

    @Override // com.snaptube.premium.selfupgrade.BaseUpgradeActivity
    public String i1() {
        String str;
        String e2 = Config.e2();
        if (e2 != null && !wq7.A(e2)) {
            str = "installText";
        } else {
            e2 = getString(R.string.update_now);
            str = "getString(com.wandoujia.base.R.string.update_now)";
        }
        cr3.e(e2, str);
        return e2;
    }

    @Override // com.snaptube.premium.selfupgrade.BaseUpgradeActivity
    public View l1() {
        me8 c = me8.c(getLayoutInflater());
        cr3.e(c, "inflate(layoutInflater)");
        this.q = c;
        if (c == null) {
            cr3.w("binding");
            c = null;
        }
        ConstraintLayout b = c.b();
        cr3.e(b, "binding.root");
        return b;
    }

    @Override // com.snaptube.premium.selfupgrade.BaseUpgradeActivity
    public Toolbar m1() {
        me8 me8Var = this.q;
        if (me8Var == null) {
            cr3.w("binding");
            me8Var = null;
        }
        return me8Var.e;
    }

    @Override // o.rw0
    public void n(Object obj) {
        a1();
    }

    @Override // com.snaptube.premium.selfupgrade.BaseUpgradeActivity
    public zu8 o1() {
        me8 me8Var = this.q;
        if (me8Var == null) {
            cr3.w("binding");
            me8Var = null;
        }
        zu8 zu8Var = me8Var.j;
        cr3.e(zu8Var, "binding.upgradeProgressLayout");
        return zu8Var;
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (Config.m3() && Config.p4()) {
            ke8.d(this, d1(), j1(), this);
        }
    }

    @Override // com.snaptube.premium.selfupgrade.BaseUpgradeActivity, com.snaptube.premium.activity.BaseSwipeBackActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.snaptube.premium.selfupgrade.BaseUpgradeActivity
    public void t1() {
        String string;
        me8 me8Var = this.q;
        if (me8Var == null) {
            cr3.w("binding");
            me8Var = null;
        }
        me8Var.f.setText(c1());
        me8Var.f.setMovementMethod(LinkMovementMethod.getInstance());
        String bigVersion = d1().getBigVersion();
        String f2 = Config.f2();
        TextView textView = me8Var.i;
        if (!TextUtils.isEmpty(f2)) {
            string = getString(R.string.upgrade_custom_title_version_format, f2, bigVersion);
        } else {
            string = getString(R.string.upgrade_default_title_version_format, bigVersion);
        }
        textView.setText(string);
        me8Var.j.e.setText(n1());
    }

    @Override // com.snaptube.premium.selfupgrade.BaseUpgradeActivity
    public void u1() {
        int i;
        t1();
        me8 me8Var = this.q;
        me8 me8Var2 = null;
        if (me8Var == null) {
            cr3.w("binding");
            me8Var = null;
        }
        FrameLayout frameLayout = me8Var.j.b;
        cr3.e(frameLayout, "binding.upgradeProgressLayout.flContainer");
        ViewKt.n(frameLayout, new vu2() { // from class: com.snaptube.premium.selfupgrade.normal.NormalUpdateActivity$initView$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((View) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull View view) {
                UpgradeConfig d1;
                String j1;
                cr3.f(view, "it");
                NormalUpdateActivity.this.d2();
                a.a.f(true);
                NormalUpdateActivity.this.D1();
                d1 = NormalUpdateActivity.this.d1();
                j1 = NormalUpdateActivity.this.j1();
                b.k(d1, "normal_update_dialog", true, j1, "upgrade_main_page");
            }
        });
        me8 me8Var3 = this.q;
        if (me8Var3 == null) {
            cr3.w("binding");
            me8Var3 = null;
        }
        me8Var3.g.setOnClickListener(new View.OnClickListener() { // from class: o.v55
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NormalUpdateActivity.b2(NormalUpdateActivity.this, view);
            }
        });
        me8 me8Var4 = this.q;
        if (me8Var4 == null) {
            cr3.w("binding");
            me8Var4 = null;
        }
        ImageView imageView = me8Var4.c;
        cr3.e(imageView, "binding.ivNormalFeedback");
        if (Config.A4()) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        me8 me8Var5 = this.q;
        if (me8Var5 == null) {
            cr3.w("binding");
        } else {
            me8Var2 = me8Var5;
        }
        me8Var2.c.setOnClickListener(new View.OnClickListener() { // from class: o.w55
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NormalUpdateActivity.c2(NormalUpdateActivity.this, view);
            }
        });
    }

    @Override // com.snaptube.premium.selfupgrade.BaseUpgradeActivity
    public void y1() {
        b.x(d1(), "normal_update_dialog", d1().isApkExist(), j1());
    }
}
