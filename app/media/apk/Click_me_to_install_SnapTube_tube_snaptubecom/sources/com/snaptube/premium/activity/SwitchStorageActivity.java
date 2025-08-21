package com.snaptube.premium.activity;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.SwitchStorageActivity;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.download.storage.DownloadRootDirStore;
import io.intercom.android.sdk.metrics.ops.OpsMetricTracker;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import o.er1;
import o.nf1;
import o.tm0;
import o.ut7;
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/snaptube/premium/activity/SwitchStorageActivity;", "Lcom/snaptube/premium/activity/BaseSwipeBackActivity;", "<init>", "()V", "Lo/dd8;", "N0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", OpsMetricTracker.FINISH, "onDestroy", "O0", "Ljava/lang/Runnable;", com.mbridge.msdk.c.h.a, "Ljava/lang/Runnable;", "handleSwitchStorageRunnable", "Lo/ut7;", "i", "Lo/ut7;", "switchStorageDialog", "", "j", "J", "requiredSize", CampaignEx.JSON_KEY_AD_K, "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class SwitchStorageActivity extends BaseSwipeBackActivity {
    public static final a k = new a(null);
    public static List l;
    public Runnable h;
    public ut7 i;
    public long j;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final void a(List list) {
            SwitchStorageActivity.l = list;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public static final class b implements ut7.c {
        public final /* synthetic */ ut7 a;
        public final /* synthetic */ SwitchStorageActivity b;

        /* loaded from: classes3.dex */
        public static final class a implements tm0.a {
            public final /* synthetic */ SwitchStorageActivity a;
            public final /* synthetic */ tm0 b;

            public a(SwitchStorageActivity switchStorageActivity, tm0 tm0Var) {
                this.a = switchStorageActivity;
                this.b = tm0Var;
            }

            @Override // o.tm0.a
            public void a() {
                this.b.dismiss();
            }

            @Override // o.tm0.a
            public void b(String str) {
                cr3.f(str, "newDownloadDir");
                Config.t5(true);
                DownloadRootDirStore.a.s(str, false);
                this.a.N0();
                this.b.dismiss();
            }
        }

        public b(ut7 ut7Var, SwitchStorageActivity switchStorageActivity) {
            this.a = ut7Var;
            this.b = switchStorageActivity;
        }

        public static final void e(SwitchStorageActivity switchStorageActivity, DialogInterface dialogInterface) {
            cr3.f(switchStorageActivity, "this$0");
            switchStorageActivity.finish();
        }

        public static final void f(SwitchStorageActivity switchStorageActivity, DialogInterface dialogInterface) {
            cr3.f(switchStorageActivity, "this$0");
            switchStorageActivity.finish();
        }

        @Override // o.ut7.c
        public void a() {
            this.a.dismiss();
            NavigationManager.W(this.b, "clean_from_choose_format");
        }

        @Override // o.ut7.c
        public void b(String str, int i) {
            cr3.f(str, "newRootDir");
            this.a.dismiss();
            if (i == 1) {
                tm0 tm0Var = new tm0(this.b, str, "show_format_choose_view_new");
                final SwitchStorageActivity switchStorageActivity = this.b;
                tm0Var.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: o.rt7
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        SwitchStorageActivity.b.e(SwitchStorageActivity.this, dialogInterface);
                    }
                });
                tm0Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o.st7
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        SwitchStorageActivity.b.f(SwitchStorageActivity.this, dialogInterface);
                    }
                });
                tm0Var.i(new a(switchStorageActivity, tm0Var));
                tm0Var.show();
                return;
            }
            Config.t5(true);
            DownloadRootDirStore.a.s(str, false);
            this.b.N0();
            this.b.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N0() {
        List list = l;
        if (list != null) {
            try {
                if (er1.k().g(this, list, 0L) == list.size()) {
                    ProductionEnv.d("SwitchStorageActivity", "Start downloading…");
                }
            } catch (Throwable unused) {
            }
        }
        l = null;
    }

    public static final void P0(SwitchStorageActivity switchStorageActivity, DialogInterface dialogInterface) {
        cr3.f(switchStorageActivity, "this$0");
        switchStorageActivity.finish();
    }

    public static final void Q0(SwitchStorageActivity switchStorageActivity) {
        cr3.f(switchStorageActivity, "this$0");
        switchStorageActivity.O0();
    }

    public final void O0() {
        ut7 ut7Var = new ut7(this, this.j, "show_format_choose_view_new");
        ut7Var.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: o.qt7
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                SwitchStorageActivity.P0(SwitchStorageActivity.this, dialogInterface);
            }
        });
        ut7Var.i(new b(ut7Var, this));
        ut7Var.show();
        this.i = ut7Var;
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, android.app.Activity
    public void finish() {
        super.finish();
        RxBus.d().i(new RxBus.d(1246, 1246));
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawableResource(R.drawable.shape_transparent);
        Intent intent = getIntent();
        long j = 0;
        if (intent != null) {
            j = intent.getLongExtra("extra_required_size", 0L);
        }
        this.j = j;
        this.h = new Runnable() { // from class: o.pt7
            @Override // java.lang.Runnable
            public final void run() {
                SwitchStorageActivity.Q0(SwitchStorageActivity.this);
            }
        };
        Handler L = PhoenixApplication.L();
        Runnable runnable = this.h;
        cr3.c(runnable);
        L.post(runnable);
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (this.h != null) {
            Handler L = PhoenixApplication.L();
            Runnable runnable = this.h;
            cr3.c(runnable);
            L.removeCallbacks(runnable);
            this.h = null;
        }
        l = null;
        super.onDestroy();
    }
}
