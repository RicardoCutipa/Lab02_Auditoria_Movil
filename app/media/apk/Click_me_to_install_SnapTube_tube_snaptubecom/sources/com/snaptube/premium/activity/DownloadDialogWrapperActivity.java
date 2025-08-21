package com.snaptube.premium.activity;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.plugin.extension.nonlifecycle.external.ExternalGuideHelper;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.StartDownloadAdViewModel;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.DownloadDialogWrapperActivity;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.utils.permission.PermissionRequestFrequencyHelper;
import com.snaptube.premium.viewmodel.UiDarkConfig;
import com.wandoujia.base.utils.RxBus;
import io.intercom.android.sdk.metrics.ops.OpsMetricTracker;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cn0;
import o.cr3;
import o.g6;
import o.nf1;
import o.qr7;
import o.rb7;
import o.uc3;
import o.um6;
import o.z06;
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 -2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001.B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0012\u0010\u0005J\u0019\u0010\u0013\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u0013\u0010\u000fJ\u0019\u0010\u0016\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u0011J\u000f\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u0005J\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010\u0005J\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010%¨\u0006/"}, d2 = {"Lcom/snaptube/premium/activity/DownloadDialogWrapperActivity;", "Lcom/snaptube/premium/activity/BaseSwipeBackActivity;", "Landroid/content/DialogInterface$OnDismissListener;", "Lo/uc3;", "<init>", "()V", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "useThemeColor", "()Z", "onStart", "onPostCreate", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", OpsMetricTracker.FINISH, "onDestroy", "enableTransparentStatusBar", "H0", "Lcom/snaptube/premium/viewmodel/UiDarkConfig;", "G0", "()Lcom/snaptube/premium/viewmodel/UiDarkConfig;", "O0", "", "L0", "()Ljava/lang/String;", "Lo/qr7;", com.mbridge.msdk.c.h.a, "Lo/qr7;", "finishSubscription", "Ljava/lang/Runnable;", "i", "Ljava/lang/Runnable;", "handleSwitchStorageRunnable", "j", "externalGuideSubscribe", CampaignEx.JSON_KEY_AD_K, "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nDownloadDialogWrapperActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadDialogWrapperActivity.kt\ncom/snaptube/premium/activity/DownloadDialogWrapperActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,172:1\n1855#2,2:173\n1#3:175\n*S KotlinDebug\n*F\n+ 1 DownloadDialogWrapperActivity.kt\ncom/snaptube/premium/activity/DownloadDialogWrapperActivity\n*L\n100#1:173,2\n*E\n"})
/* loaded from: classes3.dex */
public class DownloadDialogWrapperActivity extends BaseSwipeBackActivity implements DialogInterface.OnDismissListener, uc3 {
    public static final a k = new a(null);
    public qr7 h;
    public Runnable i;
    public qr7 j;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final void a(Context context, VideoInfo videoInfo, Format format, Bundle bundle) {
            String str;
            Intent intent;
            if (context == null) {
                context = PhoenixApplication.y();
            }
            if (bundle != null) {
                str = cn0.j(bundle);
            } else {
                str = null;
            }
            if (z06.a(str)) {
                intent = new Intent(context, ExternalDownloadDialogWrapperActivity.class);
                intent.addFlags(268435456);
            } else {
                intent = new Intent(context, DownloadDialogWrapperActivity.class);
            }
            intent.putExtra("videoInfo", videoInfo);
            intent.putExtra(SnaptubeAdModel.KEY_FORMAT, format);
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            NavigationManager.q1(context, intent);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public static final class b extends rb7 {
        public b() {
        }

        @Override // o.rb7
        /* renamed from: d */
        public void c(RxBus.d dVar) {
            DownloadDialogWrapperActivity.this.finish();
        }
    }

    public static final void N0(DownloadDialogWrapperActivity downloadDialogWrapperActivity) {
        cr3.f(downloadDialogWrapperActivity, "this$0");
        downloadDialogWrapperActivity.O0();
    }

    public final UiDarkConfig G0() {
        UiDarkConfig.b bVar = null;
        for (Activity activity : g6.b()) {
            if (cr3.a(activity, this) && (bVar instanceof UiDarkConfig.b)) {
                return bVar.restoreUiDarkConfigure();
            }
            bVar = activity;
        }
        return null;
    }

    public final void H0() {
        UiDarkConfig G0 = G0();
        if (G0 != null) {
            s0(G0);
        }
    }

    public final String L0() {
        Map map;
        Serializable serializableExtra = getIntent().getSerializableExtra("report_extras");
        String str = null;
        if (serializableExtra instanceof Map) {
            map = (Map) serializableExtra;
        } else {
            map = null;
        }
        if (map != null) {
            Object obj = map.get("position_source");
            if (obj instanceof String) {
                str = (String) obj;
            }
        }
        if (z06.a(str)) {
            return "external_download";
        }
        return "other_download";
    }

    public final void O0() {
        this.h = RxBus.d().c(1209).g(RxBus.f).v0(new b());
        Bundle bundle = null;
        if (PermissionRequestFrequencyHelper.d() && PermissionRequestFrequencyHelper.i(this, L0())) {
            PermissionRequestFrequencyHelper.e();
            RxBus.d().f(1194);
            Intent intent = getIntent();
            if (intent != null) {
                bundle = intent.getExtras();
            }
            StartDownloadAdViewModel.J(this, bundle);
        } else if (ExternalGuideHelper.a.q(this)) {
            Intent intent2 = getIntent();
            if (intent2 != null) {
                bundle = intent2.getExtras();
            }
            StartDownloadAdViewModel.J(this, bundle);
        } else {
            Intent intent3 = getIntent();
            if (intent3 != null) {
                bundle = intent3.getExtras();
            }
            StartDownloadAdViewModel.J(this, bundle);
            finish();
        }
    }

    @Override // com.snaptube.base.BaseActivity
    public boolean enableTransparentStatusBar() {
        return false;
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.anim_fade_in, R.anim.anim_fade_out);
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawableResource(R.drawable.shape_transparent);
        ExternalGuideHelper.a.i(null);
        this.i = new Runnable() { // from class: o.aq1
            @Override // java.lang.Runnable
            public final void run() {
                DownloadDialogWrapperActivity.N0(DownloadDialogWrapperActivity.this);
            }
        };
        getWindow().getDecorView().post(this.i);
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        qr7 qr7Var = this.h;
        if (qr7Var != null) {
            um6.a(qr7Var);
        }
        qr7 qr7Var2 = this.j;
        if (qr7Var2 != null) {
            um6.a(qr7Var2);
        }
        getWindow().getDecorView().removeCallbacks(this.i);
        super.onDestroy();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        finish();
    }

    @Override // me.imid.swipebacklayout.lib.app.SwipeBackActivity, com.snaptube.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        View view;
        super.onPostCreate(bundle);
        ViewGroup viewGroup = (ViewGroup) findViewById(16908290);
        if (viewGroup != null) {
            view = viewGroup.getChildAt(0);
        } else {
            view = null;
        }
        if (view != null) {
            view.setFitsSystemWindows(true);
        }
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        H0();
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        finish();
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.snaptube.base.BaseActivity
    public boolean useThemeColor() {
        return false;
    }
}
