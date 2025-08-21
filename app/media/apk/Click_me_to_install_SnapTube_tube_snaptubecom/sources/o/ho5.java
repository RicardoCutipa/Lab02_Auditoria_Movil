package o;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.dayuwuxian.clean.R$drawable;
import com.dayuwuxian.clean.ui.widget.MultiplePermissionDialog;
import com.dayuwuxian.clean.util.AppUtil;
import com.snaptube.ktx.fragment.FragmentKt;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Timer;
import java.util.TimerTask;
/* loaded from: classes2.dex */
public abstract class ho5 {

    /* loaded from: classes2.dex */
    public static final class a extends TimerTask {
        public final /* synthetic */ Fragment a;
        public final /* synthetic */ Timer b;

        public a(Fragment fragment, Timer timer) {
            this.a = fragment;
            this.b = timer;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            FragmentActivity fragmentActivity;
            if (!AppUtil.g0()) {
                Fragment fragment = this.a;
                if (fragment != null) {
                    fragmentActivity = fragment.getActivity();
                } else {
                    fragmentActivity = null;
                }
                AppUtil.p(fragmentActivity, "phoenix.intent.action.CLEAR_TOP");
                this.b.cancel();
            }
        }
    }

    public static final boolean c(Context context, Intent intent) {
        if (context == null || intent == null) {
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        cr3.e(packageManager, "context.packageManager");
        if (packageManager.queryIntentActivities(intent, 65536).size() <= 0) {
            return false;
        }
        return true;
    }

    public static final Timer d(Fragment fragment) {
        FragmentActivity fragmentActivity;
        Context context = null;
        if (fragment == null || FragmentKt.d(fragment)) {
            if (fragment != null) {
                fragmentActivity = fragment.getActivity();
            } else {
                fragmentActivity = null;
            }
            if (vv7.U(fragmentActivity)) {
                if (Build.VERSION.SDK_INT >= 30) {
                    Intent intent = new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
                    intent.setData(Uri.parse("package:" + GlobalConfig.getAppContext().getPackageName()));
                    if (fragment != null) {
                        context = fragment.getContext();
                    }
                    if (!c(context, intent)) {
                        intent = new Intent("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION");
                    }
                    if (fragment != null) {
                        fragment.startActivityForResult(intent, 1001);
                    }
                }
                Timer timer = new Timer();
                timer.schedule(new a(fragment, timer), 0L, 500L);
                return timer;
            }
        }
        return null;
    }

    public static final MultiplePermissionDialog e(final String str, Context context, final Runnable runnable, final Runnable runnable2) {
        cr3.f(str, "from");
        cr3.f(runnable, "runnable");
        cr3.f(runnable2, "dismissRunnable");
        if (context == null) {
            return null;
        }
        xp0.x0(true);
        MultiplePermissionDialog multiplePermissionDialog = new MultiplePermissionDialog(context, null, 2, null);
        if (AppUtil.g0()) {
            ir0.J("all_files_auth_request_popup", str);
            String L = AppUtil.L(R$string.access_pupup_files);
            cr3.e(L, "getString(com.wandoujia.…tring.access_pupup_files)");
            multiplePermissionDialog.h0(L);
            String L2 = AppUtil.L(R$string.clean_access_files_hint);
            cr3.e(L2, "getString(com.wandoujia.….clean_access_files_hint)");
            multiplePermissionDialog.g0(L2);
            multiplePermissionDialog.f0(R$drawable.ic_files_access);
        } else {
            ir0.J("all_data_auth_request_popup", str);
            String L3 = AppUtil.L(R$string.clean_access_data_title);
            cr3.e(L3, "getString(com.wandoujia.….clean_access_data_title)");
            multiplePermissionDialog.h0(L3);
            String L4 = AppUtil.L(R$string.clean_access_data_hint);
            cr3.e(L4, "getString(com.wandoujia.…g.clean_access_data_hint)");
            multiplePermissionDialog.g0(L4);
            multiplePermissionDialog.f0(R$drawable.ic_data_access);
        }
        multiplePermissionDialog.setCanceledOnTouchOutside(!GlobalConfig.isForcePermissionDialog());
        multiplePermissionDialog.e0(new DialogInterface.OnClickListener() { // from class: o.fo5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ho5.f(str, runnable, dialogInterface, i);
            }
        });
        if (!GlobalConfig.isForcePermissionDialog()) {
            multiplePermissionDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o.go5
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    ho5.g(runnable2, dialogInterface);
                }
            });
        }
        multiplePermissionDialog.show();
        return multiplePermissionDialog;
    }

    public static final void f(String str, Runnable runnable, DialogInterface dialogInterface, int i) {
        cr3.f(str, "$from");
        cr3.f(runnable, "$runnable");
        if (i == -1) {
            if (AppUtil.g0()) {
                ir0.J("all_files_auth_request_popup_allow", str);
            } else {
                ir0.J("all_data_auth_request_popup_allow", str);
            }
            runnable.run();
        }
    }

    public static final void g(Runnable runnable, DialogInterface dialogInterface) {
        cr3.f(runnable, "$dismissRunnable");
        runnable.run();
    }
}
