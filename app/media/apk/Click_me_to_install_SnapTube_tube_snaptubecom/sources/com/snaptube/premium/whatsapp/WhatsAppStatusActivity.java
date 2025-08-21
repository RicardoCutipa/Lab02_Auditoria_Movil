package com.snaptube.premium.whatsapp;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.phoenix.download.DownloadInfo;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.mixed_list.view.FABBatchDownload;
import com.snaptube.permission.a;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.BaseSwipeBackActivity;
import com.snaptube.premium.batch_download.a;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.dialog.coordinator.PopCoordinator;
import com.snaptube.premium.dialog.coordinator.element.CopyLinkPopElement;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.whatsapp.WhatsAppStatusActivity;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.base.view.c;
import com.wandoujia.em.common.protomodel.Card;
import dagger.Lazy;
import java.util.ArrayList;
import javax.inject.Inject;
import o.bo6;
import o.e7;
import o.ib7;
import o.j19;
import o.lo5;
import o.no5;
import o.th3;
import o.vc3;
import o.w3;
import o.z19;
/* loaded from: classes4.dex */
public class WhatsAppStatusActivity extends BaseSwipeBackActivity implements vc3, a.InterfaceC0403a {
    public static String k = "home_page_add_click";
    public static String l = "wa_guide_dialog";
    public static String m = "tool_center";
    public static String n = "setting";

    /* renamed from: o  reason: collision with root package name */
    public static String f484o = "from";
    public WhatsAppStatusFragment h;
    public ArrayList i;
    @Inject
    Lazy<th3> j;

    /* loaded from: classes4.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(RxBus.d dVar) {
            WhatsAppStatusActivity.this.i = (ArrayList) dVar.d;
        }
    }

    /* loaded from: classes4.dex */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            WhatsAppStatusActivity.this.finish();
        }
    }

    /* loaded from: classes4.dex */
    public class c extends ib7 {
        public c() {
        }

        @Override // o.ib7
        public void d() {
            WhatsAppStatusActivity.this.a1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a1() {
        if (no5.g()) {
            Q0();
        } else {
            d1();
        }
    }

    public static void f1(Context context, String str) {
        Intent intent = new Intent(context, WhatsAppStatusActivity.class);
        intent.putExtra(IntentUtil.POS, str);
        context.startActivity(intent);
    }

    public final void P0() {
        PopCoordinator.i0(this).d().b(new CopyLinkPopElement(this, this.j)).complete();
    }

    public void Q0() {
        Intent intent = getIntent();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Fragment findFragmentByTag = supportFragmentManager.findFragmentByTag(WhatsAppStatusFragment.class.getSimpleName());
        if (findFragmentByTag instanceof WhatsAppStatusFragment) {
            this.h = (WhatsAppStatusFragment) findFragmentByTag;
            return;
        }
        this.h = new WhatsAppStatusFragment();
        Bundle bundle = new Bundle();
        if (intent != null && intent.getExtras() != null) {
            bundle.putAll(intent.getExtras());
        }
        this.h.setArguments(bundle);
        this.h.f5(true);
        FragmentTransaction beginTransaction = supportFragmentManager.beginTransaction();
        beginTransaction.replace(R.id.container, this.h, WhatsAppStatusFragment.class.getSimpleName());
        beginTransaction.commitAllowingStateLoss();
    }

    public final /* synthetic */ void W0(DialogInterface dialogInterface, int i) {
        j19.k();
        c1();
    }

    public final /* synthetic */ void X0(DialogInterface dialogInterface, int i) {
        d1();
    }

    public final /* synthetic */ void Z0(DialogInterface dialogInterface) {
        d1();
    }

    public void b1() {
        if (no5.g()) {
            Q0();
        } else if (!Config.T4()) {
            d1();
        } else {
            c.e eVar = new c.e(this);
            eVar.f(R.string.request_storage_permission_tips).c(true).l(getResources().getString(R.string.allow), new DialogInterface.OnClickListener() { // from class: o.m19
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    WhatsAppStatusActivity.this.W0(dialogInterface, i);
                }
            }).h(R.string.cancel, new DialogInterface.OnClickListener() { // from class: o.n19
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    WhatsAppStatusActivity.this.X0(dialogInterface, i);
                }
            });
            com.wandoujia.base.view.c a2 = eVar.a();
            a2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: o.o19
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    WhatsAppStatusActivity.this.Z0(dialogInterface);
                }
            });
            a2.setCanceledOnTouchOutside(false);
            a2.show();
            j19.l();
            Config.J6(false);
        }
    }

    public final void c1() {
        lo5.a().e(this, new a.C0382a().g(no5.e()).h(new c()).i("wa_status").d(1).b(true).e(R.string.allow_files_access_to_view_and_download_status).a());
    }

    public final void d1() {
        if (!isFinishing() && !isDestroyed()) {
            FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
            beginTransaction.replace(R.id.container, new WhatsAppNoPermissionFragment(), WhatsAppStatusFragment.class.getSimpleName());
            beginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // o.vc3
    public boolean g0(Context context, Card card, Intent intent) {
        String str;
        if (intent != null) {
            if ("play".equals(intent.getAction())) {
                if (this.h != null && Config.k2()) {
                    NavigationManager.g0(context, (ArrayList) this.h.o3().t(), "wa_settings", intent.getIntExtra("key_position", 0));
                } else {
                    if (z19.k(card) == 2) {
                        str = DownloadInfo.ContentType.VIDEO.name();
                    } else if (z19.k(card) == 1) {
                        str = DownloadInfo.ContentType.IMAGE.name();
                    } else {
                        str = "";
                    }
                    if (!TextUtils.isEmpty(str)) {
                        e7.m(z19.l(card), z19.j(card), str);
                    }
                }
                return true;
            } else if (NativeAdPresenter.DOWNLOAD.equals(intent.getAction())) {
                z19.a(this, card, false, "wa_settings");
                new ReportPropertyBuilder().setEventName("Click").setAction("whatsapp_page").setProperty("extra_info", "download whatsapp media from list").setProperty("card_id", 3002).reportEvent();
                return true;
            }
        }
        return false;
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ArrayList arrayList = this.i;
        if (arrayList != null && !arrayList.isEmpty()) {
            View decorView = getWindow().getDecorView();
            int intValue = ((Integer) this.i.get(0)).intValue();
            int intValue2 = ((Integer) this.i.get(1)).intValue();
            int intValue3 = ((Integer) this.i.get(2)).intValue();
            int intValue4 = ((Integer) this.i.get(3)).intValue();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(decorView, "scaleY", 1.0f, (intValue3 / decorView.getMeasuredWidth()) / 2.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(decorView, "scaleX", 1.0f, (intValue4 / decorView.getMeasuredHeight()) / 2.0f);
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(decorView, "translationX", 0.0f, (intValue + (intValue3 / 2)) - (decorView.getMeasuredWidth() / 2));
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(decorView, "translationY", 0.0f, (intValue2 + (intValue4 / 2)) - (decorView.getMeasuredHeight() / 2));
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(decorView, "alpha", 1.0f, 0.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(300L);
            animatorSet.addListener(new b());
            animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5);
            animatorSet.start();
            Config.L6(false);
            return;
        }
        super.onBackPressed();
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_whatsapp_status);
        b1();
        P0();
        j19.a(getIntent());
        A0(RxBus.d().c(1203).g(RxBus.f).s0(new a(), new w3() { // from class: o.l19
            @Override // o.w3
            public final void call(Object obj) {
                ProductionEnv.throwExceptForDebugging((Throwable) obj);
            }
        }));
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        bo6.K().h("/whatsapp", new ReportPropertyBuilder().setProperty(f484o, j19.a));
    }

    @Override // com.snaptube.premium.batch_download.a.InterfaceC0403a
    public FABBatchDownload z1() {
        return (FABBatchDownload) findViewById(R.id.fab_batch_download);
    }
}
