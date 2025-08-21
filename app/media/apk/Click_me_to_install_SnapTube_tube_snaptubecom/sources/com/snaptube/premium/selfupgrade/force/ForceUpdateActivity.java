package com.snaptube.premium.selfupgrade.force;

import android.content.Context;
import android.content.Intent;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ktx.view.ViewKt;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.selfupgrade.BaseUpgradeActivity;
import com.snaptube.premium.selfupgrade.a;
import com.snaptube.premium.selfupgrade.force.ForceUpdateActivity;
import com.snaptube.premium.selfupgrade.incremental_upgrade.UpgradeConfig;
import com.snaptube.premium.selfupgrade.incremental_upgrade.b;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.a6;
import o.cr3;
import o.dd8;
import o.nf1;
import o.q48;
import o.uf7;
import o.vu2;
import o.zu8;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \"2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\bJ\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0003R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/snaptube/premium/selfupgrade/force/ForceUpdateActivity;", "Lcom/snaptube/premium/selfupgrade/BaseUpgradeActivity;", "<init>", "()V", "Lo/dd8;", "u1", "", "h1", "()Ljava/lang/String;", "Landroidx/appcompat/widget/Toolbar;", "m1", "()Landroidx/appcompat/widget/Toolbar;", "Landroid/view/View;", "l1", "()Landroid/view/View;", "a1", "Lo/zu8;", "o1", "()Lo/zu8;", "i1", "t1", "y1", "onBackPressed", "Y1", "c2", "Z1", "", "q", "J", "lastClick", "Lo/a6;", CampaignEx.JSON_KEY_AD_R, "Lo/a6;", "binding", "s", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nForceUpdateActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ForceUpdateActivity.kt\ncom/snaptube/premium/selfupgrade/force/ForceUpdateActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,139:1\n262#2,2:140\n*S KotlinDebug\n*F\n+ 1 ForceUpdateActivity.kt\ncom/snaptube/premium/selfupgrade/force/ForceUpdateActivity\n*L\n57#1:140,2\n*E\n"})
/* loaded from: classes4.dex */
public final class ForceUpdateActivity extends BaseUpgradeActivity {
    public static final a s = new a(null);
    public static final long t = TimeUnit.SECONDS.toMillis(2);
    public long q = -1;
    public a6 r;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(Context context, UpgradeConfig upgradeConfig, String str) {
            cr3.f(context, "context");
            cr3.f(upgradeConfig, "updateConfig");
            cr3.f(str, "from");
            NavigationManager.q1(context, new Intent(context, ForceUpdateActivity.class).putExtra("extra_update_config", upgradeConfig).putExtra("extra_update_from", str));
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final void b2(ForceUpdateActivity forceUpdateActivity, View view) {
        cr3.f(forceUpdateActivity, "this$0");
        forceUpdateActivity.x1();
    }

    public final void Y1() {
        NavigationManager.h(this);
        finish();
    }

    public final void Z1() {
        AppForceUpdateHelper.a.h();
    }

    @Override // com.snaptube.premium.selfupgrade.BaseUpgradeActivity
    public void a1() {
        Y1();
    }

    public final void c2() {
        ReportPropertyBuilder.e().setEventName("$AppViewScreen").setProperty("$url", "/compulsory_upgrade").setProperty("signature", d1().getFullMd5()).setProperty("is_not_an_official_version", Boolean.valueOf(uf7.c(getApplicationContext(), true))).reportEvent();
    }

    @Override // com.snaptube.premium.selfupgrade.BaseUpgradeActivity
    public String h1() {
        return "compulsory_upgrade";
    }

    @Override // com.snaptube.premium.selfupgrade.BaseUpgradeActivity
    public String i1() {
        String string = getString(R.string.update);
        cr3.e(string, "getString(com.wandoujia.base.R.string.update)");
        return string;
    }

    @Override // com.snaptube.premium.selfupgrade.BaseUpgradeActivity
    public View l1() {
        a6 c = a6.c(getLayoutInflater());
        cr3.e(c, "inflate(layoutInflater)");
        this.r = c;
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
        a6 a6Var = this.r;
        if (a6Var == null) {
            cr3.w("binding");
            a6Var = null;
        }
        return a6Var.f;
    }

    @Override // com.snaptube.premium.selfupgrade.BaseUpgradeActivity
    public zu8 o1() {
        a6 a6Var = this.r;
        if (a6Var == null) {
            cr3.w("binding");
            a6Var = null;
        }
        zu8 zu8Var = a6Var.k;
        cr3.e(zu8Var, "binding.upgradeProgressLayout");
        return zu8Var;
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.q < t) {
            Z1();
            return;
        }
        this.q = currentTimeMillis;
        q48.l(this, R.string.toast_double_click_back);
    }

    @Override // com.snaptube.premium.selfupgrade.BaseUpgradeActivity
    public void t1() {
        a6 a6Var = this.r;
        a6 a6Var2 = null;
        if (a6Var == null) {
            cr3.w("binding");
            a6Var = null;
        }
        a6Var.g.setText(c1());
        a6 a6Var3 = this.r;
        if (a6Var3 == null) {
            cr3.w("binding");
            a6Var3 = null;
        }
        a6Var3.g.setMovementMethod(LinkMovementMethod.getInstance());
        a6 a6Var4 = this.r;
        if (a6Var4 == null) {
            cr3.w("binding");
            a6Var4 = null;
        }
        a6Var4.j.setText(getString(R.string.force_update_title, d1().getBigVersion()));
        a6 a6Var5 = this.r;
        if (a6Var5 == null) {
            cr3.w("binding");
        } else {
            a6Var2 = a6Var5;
        }
        a6Var2.k.e.setText(n1());
    }

    @Override // com.snaptube.premium.selfupgrade.BaseUpgradeActivity
    public void u1() {
        int i;
        t1();
        a6 a6Var = this.r;
        a6 a6Var2 = null;
        if (a6Var == null) {
            cr3.w("binding");
            a6Var = null;
        }
        FrameLayout frameLayout = a6Var.k.b;
        cr3.e(frameLayout, "binding.upgradeProgressLayout.flContainer");
        ViewKt.n(frameLayout, new vu2() { // from class: com.snaptube.premium.selfupgrade.force.ForceUpdateActivity$initView$1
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
                a.a.e(true);
                ForceUpdateActivity.this.D1();
                d1 = ForceUpdateActivity.this.d1();
                j1 = ForceUpdateActivity.this.j1();
                b.k(d1, "force_update_dialog", true, j1, "upgrade_main_page");
            }
        });
        a6 a6Var3 = this.r;
        if (a6Var3 == null) {
            cr3.w("binding");
            a6Var3 = null;
        }
        ImageView imageView = a6Var3.d;
        cr3.e(imageView, "binding.ivFeedback");
        if (Config.A4()) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        a6 a6Var4 = this.r;
        if (a6Var4 == null) {
            cr3.w("binding");
        } else {
            a6Var2 = a6Var4;
        }
        a6Var2.d.setOnClickListener(new View.OnClickListener() { // from class: o.jp2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ForceUpdateActivity.b2(ForceUpdateActivity.this, view);
            }
        });
    }

    @Override // com.snaptube.premium.selfupgrade.BaseUpgradeActivity
    public void y1() {
        c2();
        b.x(d1(), "force_update_dialog", d1().isApkExist(), j1());
    }
}
