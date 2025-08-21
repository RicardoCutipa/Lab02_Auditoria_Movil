package com.snaptube.premium.dialog;

import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import o.oh5;
import o.vv7;
/* loaded from: classes4.dex */
public class NoEnoughSpaceDialog extends DialogFragment {
    public String c;
    public DialogInterface.OnDismissListener e;
    public String b = "";
    public boolean d = false;

    /* loaded from: classes4.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NavigationManager.Y(view.getContext());
            NoEnoughSpaceDialog.this.d = true;
            NoEnoughSpaceDialog.this.H2();
            NoEnoughSpaceDialog.this.D2();
        }
    }

    /* loaded from: classes4.dex */
    public static class b {
        public static long d(int i) {
            return i * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }

        public static boolean e(String str, String str2, String str3, String str4) {
            long j = i().getLong(str, -1L);
            if (j > 0) {
                if (System.currentTimeMillis() < j + TimeUnit.DAYS.toMillis(h().getInt(str2, 10))) {
                    if (i().getInt(str4, 0) < h().getInt(str3, 3)) {
                        return false;
                    }
                    return true;
                }
                i().edit().remove(str).remove(str4).apply();
            }
            return false;
        }

        public static boolean f(String str) {
            int hashCode = str.hashCode();
            if (hashCode != 1377214390) {
                if (hashCode == 1648288125) {
                    str.equals("from_download");
                }
            } else if (str.equals("from_appStart")) {
                return g();
            }
            if (!e("key.first_disable_time_download", "key.no_enough_space_dialog_disable_days_download", "key.no_enough_space_dialog_max_cancel_num_download", "key.cancel_num_download") && j()) {
                return true;
            }
            return false;
        }

        public static boolean g() {
            if (!h().getBoolean("key.no_enough_space_dialog_enable_on_app_start", true)) {
                return false;
            }
            if (System.currentTimeMillis() - i().getLong("key.last_show_time_on_app_start", -1L) < TimeUnit.DAYS.toMillis(1L) || e("key.first_disable_time_app_start", "key.no_enough_space_dialog_disable_days_app_start", "key.no_enough_space_dialog_max_cancel_num_app_start", "key.cancel_num_app_start")) {
                return false;
            }
            return j();
        }

        public static SharedPreferences h() {
            return PhoenixApplication.y().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0);
        }

        public static SharedPreferences i() {
            return PhoenixApplication.y().getSharedPreferences("sp_no_enough_space_dialog", 0);
        }

        public static boolean j() {
            return !vv7.c(d(h().getInt("key.no_enough_space_dialog_min_space_mb", 50)));
        }

        public static void k(String str) {
            int hashCode = str.hashCode();
            if (hashCode != 1377214390) {
                if (hashCode == 1648288125) {
                    str.equals("from_download");
                }
            } else if (str.equals("from_appStart")) {
                l("key.cancel_num_app_start", "key.first_disable_time_app_start");
                return;
            }
            l("key.cancel_num_download", "key.first_disable_time_download");
        }

        public static void l(String str, String str2) {
            i().edit().putInt(str, i().getInt(str, 0) + 1).apply();
            if (i().getLong(str2, -1L) <= 0) {
                i().edit().putLong(str2, System.currentTimeMillis()).apply();
            }
        }

        public static void m(String str) {
            if ("from_appStart".equals(str)) {
                i().edit().putLong("key.last_show_time_on_app_start", System.currentTimeMillis()).apply();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D2() {
        try {
            dismissAllowingStateLoss();
        } catch (Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
        }
    }

    private void E2(View view) {
        view.findViewById(R.id.btn_ok).setOnClickListener(new a());
        J2(view);
        oh5.a.b((ImageView) view.findViewById(R.id.top_banner), oh5.c);
    }

    public static boolean K2(AppCompatActivity appCompatActivity, String str) {
        FragmentManager supportFragmentManager;
        if (vv7.U(appCompatActivity) && b.f(str) && (supportFragmentManager = appCompatActivity.getSupportFragmentManager()) != null && !supportFragmentManager.isStateSaved() && !supportFragmentManager.isDestroyed()) {
            try {
                new NoEnoughSpaceDialog().show(supportFragmentManager, str);
                return true;
            } catch (IllegalStateException e) {
                ProductionEnv.throwExceptForDebugging(e);
            }
        }
        return false;
    }

    public final void F2(String str) {
        new ReportPropertyBuilder().setEventName("Click").setAction("clean_up_button").setProperty("from", this.b).setProperty("position_source", str).setProperty("status", this.c).reportEvent();
    }

    public final void G2() {
        F2("close_clean_up_dialog_outside");
        b.k(this.b);
    }

    public final void H2() {
        F2("enter_clean_up_from_dialog");
    }

    public final void I2() {
        F2("show_clean_up_dialog");
        b.m(this.b);
    }

    public final void J2(View view) {
        this.c = String.format(Locale.US, "%.2fMB", Float.valueOf(((float) vv7.s()) / 1048576.0f));
        TextView textView = (TextView) view.findViewById(R.id.title);
        String string = getString(R.string.dialog_no_enough_storage_title, this.c);
        int indexOf = string.indexOf(this.c);
        int length = this.c.length() + indexOf;
        if (indexOf > 0 && length <= string.length()) {
            SpannableString spannableString = new SpannableString(string);
            spannableString.setSpan(new ForegroundColorSpan(-65536), indexOf, length, 33);
            textView.setText(spannableString);
            return;
        }
        textView.setText(string);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.dialog_no_enough_space, viewGroup);
        getDialog().requestWindowFeature(1);
        E2(inflate);
        return inflate;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        if (!this.d) {
            G2();
        }
        DialogInterface.OnDismissListener onDismissListener = this.e;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        this.b = str;
        super.show(fragmentManager, str);
        I2();
    }
}
