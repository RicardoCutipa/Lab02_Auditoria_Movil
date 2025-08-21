package com.dayuwuxian.safebox.ui.setting;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.FragmentActivity;
import com.dayuwuxian.safebox.R$color;
import com.dayuwuxian.safebox.R$layout;
import com.dayuwuxian.safebox.config.Preference;
import com.dayuwuxian.safebox.ui.base.BaseSafeBoxActivity;
import com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment;
import com.dayuwuxian.safebox.ui.password.PasswordFragment;
import com.dayuwuxian.safebox.ui.setting.SettingFragment;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.snaptube.ktx.fragment.FragmentKt;
import com.wandoujia.base.R$string;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.ds2;
import o.lq6;
import o.nf1;
import o.rx3;
import o.ve6;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 52\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u0003R+\u0010%\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001a8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010\u001dR+\u0010,\u001a\u00020&2\u0006\u0010\u001f\u001a\u00020&8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010!\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R+\u00100\u001a\u00020&2\u0006\u0010\u001f\u001a\u00020&8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b-\u0010!\u001a\u0004\b.\u0010)\"\u0004\b/\u0010+R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103¨\u00067"}, d2 = {"Lcom/dayuwuxian/safebox/ui/setting/SettingFragment;", "Lcom/dayuwuxian/safebox/ui/base/BaseSafeBoxFragment;", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "N2", "Landroid/view/Menu;", "menu", "onPrepareOptionsMenu", "(Landroid/view/Menu;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "H2", "()I", "G2", "", "isSwitchOn", "j3", "(Z)V", "d3", "<set-?>", CampaignEx.JSON_KEY_AD_K, "Lcom/dayuwuxian/safebox/config/Preference;", "getHasClickSetEmail", "()Z", "h3", "hasClickSetEmail", "", "l", "getSecurityEmail", "()Ljava/lang/String;", "setSecurityEmail", "(Ljava/lang/String;)V", "securityEmail", "m", "c3", "i3", "passwd", "Lo/ds2;", "n", "Lo/ds2;", "viewBinding", o.a, "a", "safebox_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSettingFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingFragment.kt\ncom/dayuwuxian/safebox/ui/setting/SettingFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,141:1\n1#2:142\n*E\n"})
/* loaded from: classes2.dex */
public final class SettingFragment extends BaseSafeBoxFragment {
    public final Preference k = new Preference("key_is_first_time_in", Boolean.TRUE, null, null, 12, null);
    public final Preference l = new Preference("key_security_email", "", null, null, 12, null);
    public final Preference m = new Preference("key_is_safe_box_pw", "", null, null, 12, null);
    public ds2 n;
    public static final /* synthetic */ rx3[] p = {ve6.g(new MutablePropertyReference1Impl(SettingFragment.class, "hasClickSetEmail", "getHasClickSetEmail()Z", 0)), ve6.g(new MutablePropertyReference1Impl(SettingFragment.class, "securityEmail", "getSecurityEmail()Ljava/lang/String;", 0)), ve6.g(new MutablePropertyReference1Impl(SettingFragment.class, "passwd", "getPasswd()Ljava/lang/String;", 0))};

    /* renamed from: o  reason: collision with root package name */
    public static final a f121o = new a(null);

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final void e3(SettingFragment settingFragment, View view) {
        cr3.f(settingFragment, "this$0");
        lq6.c("vault_setting_change_password");
        settingFragment.d3();
    }

    public static final void f3(SettingFragment settingFragment, View view) {
        cr3.f(settingFragment, "this$0");
        ds2 ds2Var = settingFragment.n;
        ds2 ds2Var2 = null;
        if (ds2Var == null) {
            cr3.w("viewBinding");
            ds2Var = null;
        }
        SwitchCompat switchCompat = ds2Var.k;
        ds2 ds2Var3 = settingFragment.n;
        if (ds2Var3 == null) {
            cr3.w("viewBinding");
        } else {
            ds2Var2 = ds2Var3;
        }
        switchCompat.setChecked(!ds2Var2.k.isChecked());
        if (!TextUtils.isEmpty(settingFragment.c3())) {
            lq6.c("vault_setting_off_email");
            PasswordFragment.a aVar = PasswordFragment.B;
            FragmentActivity activity = settingFragment.getActivity();
            cr3.d(activity, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.base.BaseSafeBoxActivity");
            aVar.b(settingFragment, (BaseSafeBoxActivity) activity, false, false, 1001, true, "reset_setting_pw");
            return;
        }
        lq6.c("vault_setting_on_password");
        PasswordFragment.a aVar2 = PasswordFragment.B;
        FragmentActivity activity2 = settingFragment.getActivity();
        cr3.d(activity2, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.base.BaseSafeBoxActivity");
        aVar2.b(settingFragment, (BaseSafeBoxActivity) activity2, true, false, 1000, true, "reset_setting_pw");
    }

    public static final void g3(SettingFragment settingFragment, View view) {
        cr3.f(settingFragment, "this$0");
        lq6.c("vault_setting_set_email");
        if (settingFragment.getContext() != null) {
            SecurityEmailFragment.q.d(settingFragment);
            settingFragment.h3(false);
        }
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment
    public void G2() {
        super.G2();
        lq6.l("exposure_vault_setting");
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment
    public int H2() {
        return R$layout.fragment_safebox_setting_layout;
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment
    public void N2() {
        j3(!TextUtils.isEmpty(c3()));
        ds2 ds2Var = this.n;
        ds2 ds2Var2 = null;
        if (ds2Var == null) {
            cr3.w("viewBinding");
            ds2Var = null;
        }
        ds2Var.c.setOnClickListener(new View.OnClickListener() { // from class: o.k57
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingFragment.e3(SettingFragment.this, view);
            }
        });
        ds2 ds2Var3 = this.n;
        if (ds2Var3 == null) {
            cr3.w("viewBinding");
            ds2Var3 = null;
        }
        ds2Var3.i.setOnClickListener(new View.OnClickListener() { // from class: o.l57
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingFragment.f3(SettingFragment.this, view);
            }
        });
        ds2 ds2Var4 = this.n;
        if (ds2Var4 == null) {
            cr3.w("viewBinding");
        } else {
            ds2Var2 = ds2Var4;
        }
        ds2Var2.g.setOnClickListener(new View.OnClickListener() { // from class: o.m57
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingFragment.g3(SettingFragment.this, view);
            }
        });
        String string = getResources().getString(R$string.security_setting);
        cr3.e(string, "resources.getString(com.….string.security_setting)");
        X2(string);
    }

    public final String c3() {
        return (String) this.m.e(this, p[2]);
    }

    public final void d3() {
        if (getContext() != null) {
            PasswordFragment.a aVar = PasswordFragment.B;
            FragmentActivity activity = getActivity();
            cr3.d(activity, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.base.BaseSafeBoxActivity");
            aVar.b(this, (BaseSafeBoxActivity) activity, true, false, 1002, true, "from_settings");
        }
    }

    public final void h3(boolean z) {
        this.k.g(this, p[0], Boolean.valueOf(z));
    }

    public final void i3(String str) {
        this.m.g(this, p[2], str);
    }

    public final void j3(boolean z) {
        ds2 ds2Var = this.n;
        ds2 ds2Var2 = null;
        if (ds2Var == null) {
            cr3.w("viewBinding");
            ds2Var = null;
        }
        ds2Var.g.setEnabled(z);
        ds2 ds2Var3 = this.n;
        if (ds2Var3 == null) {
            cr3.w("viewBinding");
            ds2Var3 = null;
        }
        ds2Var3.c.setEnabled(z);
        ds2 ds2Var4 = this.n;
        if (ds2Var4 == null) {
            cr3.w("viewBinding");
            ds2Var4 = null;
        }
        ds2Var4.k.setChecked(z);
        if (z) {
            ds2 ds2Var5 = this.n;
            if (ds2Var5 == null) {
                cr3.w("viewBinding");
                ds2Var5 = null;
            }
            TextView textView = ds2Var5.b;
            Resources resources = getResources();
            int i = R$color.vault_text_enable;
            textView.setTextColor(resources.getColor(i));
            ds2 ds2Var6 = this.n;
            if (ds2Var6 == null) {
                cr3.w("viewBinding");
            } else {
                ds2Var2 = ds2Var6;
            }
            ds2Var2.f.setTextColor(getResources().getColor(i));
            return;
        }
        ds2 ds2Var7 = this.n;
        if (ds2Var7 == null) {
            cr3.w("viewBinding");
            ds2Var7 = null;
        }
        TextView textView2 = ds2Var7.b;
        Resources resources2 = getResources();
        int i2 = R$color.vault_text_disable;
        textView2.setTextColor(resources2.getColor(i2));
        ds2 ds2Var8 = this.n;
        if (ds2Var8 == null) {
            cr3.w("viewBinding");
        } else {
            ds2Var2 = ds2Var8;
        }
        ds2Var2.f.setTextColor(getResources().getColor(i2));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (!FragmentKt.d(this)) {
            return;
        }
        switch (i) {
            case 1000:
                if (i2 == -1) {
                    FragmentActivity activity = getActivity();
                    cr3.d(activity, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.base.BaseSafeBoxActivity");
                    ((BaseSafeBoxActivity) activity).D0(true);
                    j3(true);
                    return;
                }
                j3(false);
                return;
            case 1001:
                if (i2 == -1) {
                    j3(false);
                    i3("");
                    lq6.d("password_off_success", "setting");
                    return;
                }
                j3(true);
                return;
            case 1002:
                if (i2 == -1) {
                    FragmentActivity activity2 = getActivity();
                    cr3.d(activity2, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.base.BaseSafeBoxActivity");
                    ((BaseSafeBoxActivity) activity2).D0(true);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPrepareOptionsMenu(Menu menu) {
        cr3.f(menu, "menu");
        super.onPrepareOptionsMenu(menu);
        menu.clear();
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        ds2 a2 = ds2.a(view);
        cr3.e(a2, "bind(view)");
        this.n = a2;
        super.onViewCreated(view, bundle);
    }
}
