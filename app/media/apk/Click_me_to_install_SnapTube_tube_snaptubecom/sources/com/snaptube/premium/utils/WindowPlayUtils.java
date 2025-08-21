package com.snaptube.premium.utils;

import android.app.Activity;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.widget.ProgressBar;
import androidx.annotation.Keep;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.dialog.WindowPermissionActivity;
import com.snaptube.premium.playback.window.PIPConfig;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.view.c;
import o.bc2;
import o.io5;
import o.no5;
import o.pl6;
import o.vp3;
import o.vv7;
import o.ze6;
/* loaded from: classes4.dex */
public class WindowPlayUtils {
    public static int a = 1234;
    public static int b = 2345;
    public static PIPConfig c;
    public static SharedPreferences.OnSharedPreferenceChangeListener d = new a();

    /* loaded from: classes4.dex */
    public class a implements SharedPreferences.OnSharedPreferenceChangeListener {
        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            if ("key.pip_play_config".equals(str)) {
                WindowPlayUtils.c = Config.c1();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements DialogInterface.OnClickListener {
        public final /* synthetic */ Context a;

        public b(Context context) {
            this.a = context;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            bc2.a(this.a);
        }
    }

    /* loaded from: classes4.dex */
    public class c implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
        }
    }

    /* loaded from: classes4.dex */
    public interface d {
        void a(Intent intent);

        void b();
    }

    public static void a() {
        if (i()) {
            return;
        }
        Config.j6(b() + 1);
    }

    public static int b() {
        return Config.U0();
    }

    public static String c() {
        if (h()) {
            return "permission.PICTURE_IN_PICTURE";
        }
        return "android.permission.SYSTEM_ALERT_WINDOW";
    }

    public static boolean d() {
        int i;
        try {
            i = ((AppOpsManager) PhoenixApplication.y().getSystemService("appops")).checkOpNoThrow("android:picture_in_picture", Process.myUid(), PhoenixApplication.y().getPackageName());
        } catch (Exception e) {
            e.printStackTrace();
            i = 1;
        }
        if (i == 0) {
            return true;
        }
        return false;
    }

    public static boolean e() {
        return no5.f();
    }

    public static boolean f(Activity activity) {
        boolean isInPictureInPictureMode;
        if (activity != null && h()) {
            isInPictureInPictureMode = activity.isInPictureInPictureMode();
            if (isInPictureInPictureMode) {
                return true;
            }
        }
        return false;
    }

    public static boolean g() {
        return d();
    }

    @Keep
    public static boolean getUserSwitch() {
        return Config.l2();
    }

    public static boolean h() {
        if (Build.VERSION.SDK_INT >= 26 && PhoenixApplication.y().getPackageManager().hasSystemFeature("android.software.picture_in_picture") && GlobalConfig.getPIPEnable() && (!pl6.j() || !pl6.i())) {
            return true;
        }
        return false;
    }

    @Keep
    public static boolean hasWindowPlayPermission() {
        if (h()) {
            return d();
        }
        return e();
    }

    public static boolean i() {
        if (getUserSwitch() && e() && Config.N2()) {
            return true;
        }
        return false;
    }

    public static boolean j() {
        if ((e() && Config.N2()) || !getUserSwitch()) {
            return false;
        }
        return Config.c();
    }

    public static void k(Activity activity, DialogInterface.OnDismissListener onDismissListener) {
        if (h()) {
            try {
                activity.startActivityForResult(new Intent("android.settings.PICTURE_IN_PICTURE_SETTINGS", Uri.parse("package:" + activity.getPackageName())), a);
            } catch (Exception unused) {
                r(activity, onDismissListener);
            }
        }
    }

    public static void l(Activity activity, DialogInterface.OnDismissListener onDismissListener) {
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                activity.startActivityForResult(io5.a(activity.getPackageName()), a);
                return;
            } catch (Exception unused) {
                r(activity, onDismissListener);
                return;
            }
        }
        r(activity, onDismissListener);
    }

    public static void m(Activity activity, Intent intent, d dVar, String str) {
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("key.from", str);
        }
        if (j()) {
            intent.setClass(activity, WindowPermissionActivity.class);
            if (TextUtils.equals(str, "BackPressed")) {
                NavigationManager.t1(activity, intent, b);
            } else {
                NavigationManager.q1(activity, intent);
            }
        } else if (!i()) {
            dVar.b();
        } else {
            dVar.a(intent);
        }
    }

    public static void n(String str, Activity activity, VideoPlayInfo videoPlayInfo, d dVar) {
        Intent c2 = vp3.c(videoPlayInfo.videoDetailInfo);
        c2.putExtra("video_play_info", videoPlayInfo);
        m(activity, c2, dVar, str);
    }

    public static void o(boolean z) {
        GlobalConfig.setPIPEnabled(z);
    }

    public static void p(ProgressBar progressBar, int i) {
        try {
            ze6.e(progressBar, "mMinHeight", Integer.valueOf(i));
            ze6.e(progressBar, "mMaxHeight", Integer.valueOf(i));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void q(boolean z) {
        Config.F6(z);
    }

    public static void r(Context context, DialogInterface.OnDismissListener onDismissListener) {
        if (!vv7.U(context)) {
            return;
        }
        com.wandoujia.base.view.c a2 = new c.e(context).n(context.getString(R.string.grand_permission_fail)).g(context.getString(R.string.notice_grand_permission_fail)).l(context.getString(R.string.ok), new c()).i(context.getString(R.string.learn_more).toUpperCase(), new b(context)).a();
        a2.setOnDismissListener(onDismissListener);
        a2.show();
    }
}
