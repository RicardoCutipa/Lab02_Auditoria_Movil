package com.snaptube.premium.vault.password;

import android.content.Context;
import android.text.TextUtils;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.dayuwuxian.safebox.config.Preference;
import com.snaptube.player_guide.c;
import com.snaptube.premium.NavigationManager;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import o.cr3;
import o.i24;
import o.k31;
import o.nf1;
import o.rx3;
import o.ve6;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u00122\u00020\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0011\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\t\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/snaptube/premium/vault/password/VaultPasswordHelper;", "Lo/i24;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lo/dd8;", "onResume", "()V", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "", "b", "Lcom/dayuwuxian/safebox/config/Preference;", "()Ljava/lang/String;", "passwordPreference", c.a, "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class VaultPasswordHelper implements i24 {
    public final Context a;
    public final Preference b;
    public static final /* synthetic */ rx3[] d = {ve6.i(new PropertyReference1Impl(VaultPasswordHelper.class, "passwordPreference", "getPasswordPreference()Ljava/lang/String;", 0))};
    public static final a c = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(ComponentActivity componentActivity) {
            cr3.f(componentActivity, "activity");
            componentActivity.getLifecycle().a(new VaultPasswordHelper(componentActivity, null));
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public /* synthetic */ VaultPasswordHelper(Context context, nf1 nf1Var) {
        this(context);
    }

    private final String a() {
        return (String) this.b.e(this, d[0]);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        if (k31.m() && !TextUtils.isEmpty(a())) {
            NavigationManager.B0(this.a, "vault_from_temp_left");
        }
    }

    public VaultPasswordHelper(Context context) {
        this.a = context;
        this.b = new Preference("key_is_safe_box_pw", "", null, null, 12, null);
    }
}
