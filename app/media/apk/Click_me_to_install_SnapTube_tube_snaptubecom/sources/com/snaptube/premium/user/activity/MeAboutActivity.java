package com.snaptube.premium.user.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.mbridge.msdk.c.h;
import com.phoenix.slog.SnapTubeLoggerManager;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.ktx.view.ViewKt;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.BaseSwipeBackActivity;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.controller.DialogHelper;
import com.snaptube.premium.dialog.PiraticalApkWarningDialogFragment;
import com.snaptube.premium.selfupgrade.CheckSelfUpgradeManager;
import com.snaptube.premium.selfupgrade.incremental_upgrade.UpgradeConfig;
import com.snaptube.premium.user.activity.MeAboutActivity;
import com.wandoujia.base.config.GlobalConfig;
import kotlin.Metadata;
import o.aj8;
import o.bl5;
import o.cr3;
import o.dd8;
import o.i6;
import o.mw4;
import o.nr7;
import o.o;
import o.od2;
import o.pd1;
import o.pu6;
import o.q48;
import o.uf7;
import o.vj4;
import o.vu2;
import o.y57;
import o.yh;
import o.z35;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u0019\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u0004R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/snaptube/premium/user/activity/MeAboutActivity;", "Lcom/snaptube/premium/activity/BaseSwipeBackActivity;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "Z0", "", "isFirstCheck", "X0", "(Z)V", "i1", "h1", "Landroid/widget/TextView;", "tvInfo", "j1", "(Landroid/widget/TextView;)V", "c1", "b1", "Lo/i6;", h.a, "Lo/i6;", "binding", "i", "Z", "isManualCheck", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class MeAboutActivity extends BaseSwipeBackActivity implements View.OnClickListener {
    public i6 h;
    public boolean i;

    public static final void a1(od2 od2Var, MeAboutActivity meAboutActivity, View view) {
        cr3.f(od2Var, "$faqArticleHelper");
        cr3.f(meAboutActivity, "this$0");
        od2Var.c(meAboutActivity);
    }

    public static final void d1(MeAboutActivity meAboutActivity, View view) {
        cr3.f(meAboutActivity, "this$0");
        meAboutActivity.finish();
    }

    public static final void f1(MeAboutActivity meAboutActivity) {
        cr3.f(meAboutActivity, "this$0");
        DialogHelper.a.l(meAboutActivity);
        SnapTubeLoggerManager.Instance.reportForce();
    }

    public static final void g1(TextView textView, String str, View view) {
        cr3.f(textView, "$this_apply");
        y57.a.q("about");
        NavigationManager.V(textView.getContext(), str);
    }

    public final void X0(final boolean z) {
        i6 i6Var = this.h;
        i6 i6Var2 = null;
        if (i6Var == null) {
            cr3.w("binding");
            i6Var = null;
        }
        i6Var.d.b().setVisibility(0);
        i6 i6Var3 = this.h;
        if (i6Var3 == null) {
            cr3.w("binding");
            i6Var3 = null;
        }
        i6Var3.k.setVisibility(8);
        i6 i6Var4 = this.h;
        if (i6Var4 == null) {
            cr3.w("binding");
        } else {
            i6Var2 = i6Var4;
        }
        i6Var2.h.setVisibility(8);
        CheckSelfUpgradeManager.p(this, "MeAboutActivity").x0(pu6.d()).W(yh.c()).v0(new nr7() { // from class: com.snaptube.premium.user.activity.MeAboutActivity$checkUpgrade$1
            @Override // o.qd5
            /* renamed from: c */
            public void onNext(UpgradeConfig upgradeConfig) {
                boolean z2;
                i6 i6Var5;
                i6 i6Var6;
                i6 i6Var7;
                i6 i6Var8;
                i6 i6Var9;
                i6 i6Var10;
                if (upgradeConfig == null) {
                    MeAboutActivity.this.h1();
                    return;
                }
                i6 i6Var11 = null;
                if (!CheckSelfUpgradeManager.k(CheckSelfUpgradeManager.P(upgradeConfig))) {
                    i6Var8 = MeAboutActivity.this.h;
                    if (i6Var8 == null) {
                        cr3.w("binding");
                        i6Var8 = null;
                    }
                    i6Var8.k.setVisibility(0);
                    i6Var9 = MeAboutActivity.this.h;
                    if (i6Var9 == null) {
                        cr3.w("binding");
                        i6Var9 = null;
                    }
                    i6Var9.h.setVisibility(8);
                    i6Var10 = MeAboutActivity.this.h;
                    if (i6Var10 == null) {
                        cr3.w("binding");
                    } else {
                        i6Var11 = i6Var10;
                    }
                    LinearLayout linearLayout = i6Var11.l;
                    cr3.e(linearLayout, "binding.meAboutUpgradeGroup");
                    final MeAboutActivity meAboutActivity = MeAboutActivity.this;
                    ViewKt.n(linearLayout, new vu2() { // from class: com.snaptube.premium.user.activity.MeAboutActivity$checkUpgrade$1$onNext$1
                        {
                            super(1);
                        }

                        @Override // o.vu2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((View) obj);
                            return dd8.a;
                        }

                        public final void invoke(@NotNull View view) {
                            cr3.f(view, "it");
                            MeAboutActivity.this.i = true;
                            MeAboutActivity.this.X0(false);
                        }
                    });
                    if (!z) {
                        q48.l(MeAboutActivity.this, R.string.setting_dialog_already_new_version);
                        return;
                    }
                    return;
                }
                z2 = MeAboutActivity.this.i;
                if (z2) {
                    MeAboutActivity.this.i1();
                }
                i6Var5 = MeAboutActivity.this.h;
                if (i6Var5 == null) {
                    cr3.w("binding");
                    i6Var5 = null;
                }
                i6Var5.k.setVisibility(8);
                i6Var6 = MeAboutActivity.this.h;
                if (i6Var6 == null) {
                    cr3.w("binding");
                    i6Var6 = null;
                }
                i6Var6.h.setVisibility(0);
                i6Var7 = MeAboutActivity.this.h;
                if (i6Var7 == null) {
                    cr3.w("binding");
                } else {
                    i6Var11 = i6Var7;
                }
                LinearLayout linearLayout2 = i6Var11.l;
                cr3.e(linearLayout2, "binding.meAboutUpgradeGroup");
                final MeAboutActivity meAboutActivity2 = MeAboutActivity.this;
                ViewKt.n(linearLayout2, new vu2() { // from class: com.snaptube.premium.user.activity.MeAboutActivity$checkUpgrade$1$onNext$2
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((View) obj);
                        return dd8.a;
                    }

                    public final void invoke(@NotNull View view) {
                        cr3.f(view, "it");
                        MeAboutActivity.this.i1();
                    }
                });
            }

            @Override // o.qd5
            public void onCompleted() {
                i6 i6Var5;
                i6Var5 = MeAboutActivity.this.h;
                if (i6Var5 == null) {
                    cr3.w("binding");
                    i6Var5 = null;
                }
                i6Var5.d.b().setVisibility(8);
            }

            @Override // o.qd5
            public void onError(Throwable th) {
                MeAboutActivity.this.h1();
            }
        });
    }

    public final void Z0() {
        int i;
        final od2 od2Var = new od2(Config.P());
        boolean a = od2Var.a();
        i6 i6Var = this.h;
        i6 i6Var2 = null;
        if (i6Var == null) {
            cr3.w("binding");
            i6Var = null;
        }
        LinearLayout linearLayout = i6Var.f;
        if (a) {
            i = 0;
        } else {
            i = 8;
        }
        linearLayout.setVisibility(i);
        if (a) {
            i6 i6Var3 = this.h;
            if (i6Var3 == null) {
                cr3.w("binding");
            } else {
                i6Var2 = i6Var3;
            }
            i6Var2.f.setOnClickListener(new View.OnClickListener() { // from class: o.sj4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MeAboutActivity.a1(od2.this, this, view);
                }
            });
        }
    }

    public final void b1() {
        i6 i6Var = this.h;
        i6 i6Var2 = null;
        if (i6Var == null) {
            cr3.w("binding");
            i6Var = null;
        }
        i6Var.e.d.setOnClickListener(this);
        i6 i6Var3 = this.h;
        if (i6Var3 == null) {
            cr3.w("binding");
            i6Var3 = null;
        }
        i6Var3.e.f.setOnClickListener(this);
        i6 i6Var4 = this.h;
        if (i6Var4 == null) {
            cr3.w("binding");
            i6Var4 = null;
        }
        i6Var4.e.e.setOnClickListener(this);
        i6 i6Var5 = this.h;
        if (i6Var5 == null) {
            cr3.w("binding");
        } else {
            i6Var2 = i6Var5;
        }
        i6Var2.e.c.setOnClickListener(this);
    }

    public final void c1() {
        vj4 vj4Var = new vj4();
        i6 i6Var = this.h;
        if (i6Var == null) {
            cr3.w("binding");
            i6Var = null;
        }
        vj4Var.c(i6Var.n);
    }

    public final void h1() {
        int i;
        i6 i6Var = this.h;
        i6 i6Var2 = null;
        if (i6Var == null) {
            cr3.w("binding");
            i6Var = null;
        }
        i6Var.k.setVisibility(0);
        i6 i6Var3 = this.h;
        if (i6Var3 == null) {
            cr3.w("binding");
            i6Var3 = null;
        }
        i6Var3.h.setVisibility(8);
        i6 i6Var4 = this.h;
        if (i6Var4 == null) {
            cr3.w("binding");
        } else {
            i6Var2 = i6Var4;
        }
        LinearLayout linearLayout = i6Var2.l;
        cr3.e(linearLayout, "binding.meAboutUpgradeGroup");
        ViewKt.n(linearLayout, new vu2() { // from class: com.snaptube.premium.user.activity.MeAboutActivity$onErrorOrNotNetwork$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((View) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull View view) {
                cr3.f(view, "it");
                MeAboutActivity.this.i = true;
                MeAboutActivity.this.X0(false);
            }
        });
        if (this.i) {
            if (!z35.B(this)) {
                i = R.string.no_network_tips2;
            } else {
                i = R.string.setting_toast_update_failed;
            }
            q48.e(this, i);
        }
    }

    public final void i1() {
        new o(this, Config.Y3(this)).c();
    }

    public final void j1(TextView textView) {
        if (textView == null) {
            return;
        }
        textView.setText(textView.getResources().getString(R.string.version, bl5.d(textView.getContext())));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
        Integer num;
        if (view != null) {
            num = Integer.valueOf(view.getId());
        } else {
            num = null;
        }
        if (num != null && num.intValue() == R.id.tv_me_about_credits) {
            NavigationManager.Z(this);
        } else if (num != null && num.intValue() == R.id.tv_me_about_setting_terms) {
            NavigationManager.y0(this);
        } else if (num != null && num.intValue() == R.id.tv_me_about_privacy_policy) {
            NavigationManager.A0(this);
        }
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        i6 c = i6.c(getLayoutInflater());
        cr3.e(c, "inflate(layoutInflater)");
        this.h = c;
        i6 i6Var = null;
        if (c == null) {
            cr3.w("binding");
            c = null;
        }
        setContentView(c.b());
        i6 i6Var2 = this.h;
        if (i6Var2 == null) {
            cr3.w("binding");
            i6Var2 = null;
        }
        i6Var2.f581o.setNavigationOnClickListener(new View.OnClickListener() { // from class: o.pj4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MeAboutActivity.d1(MeAboutActivity.this, view);
            }
        });
        i6 i6Var3 = this.h;
        if (i6Var3 == null) {
            cr3.w("binding");
            i6Var3 = null;
        }
        setSupportActionBar(i6Var3.f581o);
        i6 i6Var4 = this.h;
        if (i6Var4 == null) {
            cr3.w("binding");
            i6Var4 = null;
        }
        new mw4(i6Var4.b, new mw4.b() { // from class: o.qj4
            @Override // o.mw4.b
            public final void a() {
                MeAboutActivity.f1(MeAboutActivity.this);
            }
        });
        i6 i6Var5 = this.h;
        if (i6Var5 == null) {
            cr3.w("binding");
            i6Var5 = null;
        }
        j1(i6Var5.q);
        Z0();
        X0(true);
        this.i = false;
        c1();
        b1();
        i6 i6Var6 = this.h;
        if (i6Var6 == null) {
            cr3.w("binding");
            i6Var6 = null;
        }
        i6Var6.e.b.setText(getString(R.string.about_dialog_declaration, pd1.d()));
        if (uf7.c(this, false)) {
            PiraticalApkWarningDialogFragment piraticalApkWarningDialogFragment = new PiraticalApkWarningDialogFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putString(IntentUtil.POS, "me_about");
            piraticalApkWarningDialogFragment.setArguments(bundle2);
            piraticalApkWarningDialogFragment.G2(getSupportFragmentManager());
        }
        i6 i6Var7 = this.h;
        if (i6Var7 == null) {
            cr3.w("binding");
        } else {
            i6Var = i6Var7;
        }
        final TextView textView = i6Var.p;
        final String snaptubeHomePageUrl = GlobalConfig.getSnaptubeHomePageUrl();
        textView.setText(aj8.a(snaptubeHomePageUrl));
        textView.setPaintFlags(textView.getPaintFlags() | 8);
        textView.setOnClickListener(new View.OnClickListener() { // from class: o.rj4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MeAboutActivity.g1(textView, snaptubeHomePageUrl, view);
            }
        });
    }
}
