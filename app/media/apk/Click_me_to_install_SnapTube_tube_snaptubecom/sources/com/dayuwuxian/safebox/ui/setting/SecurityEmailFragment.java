package com.dayuwuxian.safebox.ui.setting;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.dayuwuxian.safebox.R$id;
import com.dayuwuxian.safebox.R$layout;
import com.dayuwuxian.safebox.R$menu;
import com.dayuwuxian.safebox.config.Preference;
import com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment;
import com.dayuwuxian.safebox.ui.login.GoogleLoginWebViewFragment;
import com.dayuwuxian.safebox.ui.setting.SecurityEmailFragment;
import com.google.android.gms.common.AccountPicker;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.premium.base.ui.DrawableCompatEditText;
import com.snaptube.premium.base.ui.DrawableCompatTextView;
import com.snaptube.ui.library.R$color;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.R$string;
import com.wandoujia.base.view.c;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import o.ag2;
import o.cr3;
import o.cs2;
import o.eq7;
import o.lq6;
import o.nf1;
import o.od2;
import o.q48;
import o.rx3;
import o.ve6;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 L2\u00020\u0001:\u0002MNB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010\u0003J)\u0010%\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u001a2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010\u0003J\u000f\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010\u0003J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-R+\u00106\u001a\u00020.2\u0006\u0010/\u001a\u00020.8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001e\u0010;\u001a\n\u0012\u0004\u0012\u000208\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006O"}, d2 = {"Lcom/dayuwuxian/safebox/ui/setting/SecurityEmailFragment;", "Lcom/dayuwuxian/safebox/ui/base/BaseSafeBoxFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "inflater", "onCreateOptionsMenu", "(Landroid/view/Menu;Landroid/view/MenuInflater;)V", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "N2", "G2", "", "H2", "()I", "T2", "()Z", "l3", "onPause", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "j3", "g3", "e3", "Landroidx/fragment/app/FragmentActivity;", "activity", "o3", "(Landroidx/fragment/app/FragmentActivity;)V", "", "<set-?>", CampaignEx.JSON_KEY_AD_K, "Lcom/dayuwuxian/safebox/config/Preference;", "f3", "()Ljava/lang/String;", "k3", "(Ljava/lang/String;)V", "securityEmail", "Ljava/lang/ref/WeakReference;", "Lcom/google/android/gms/common/api/GoogleApiClient;", "l", "Ljava/lang/ref/WeakReference;", "refGoogleApiClient", "Lcom/dayuwuxian/safebox/ui/setting/SecurityEmailFragment$b;", "m", "Lcom/dayuwuxian/safebox/ui/setting/SecurityEmailFragment$b;", "typeMode", "Lo/od2;", "n", "Lo/od2;", "faqArticleHelper", "Lo/cs2;", o.a, "Lo/cs2;", "viewBinding", "Lcom/google/android/gms/common/api/GoogleApiClient$OnConnectionFailedListener;", TtmlNode.TAG_P, "Lcom/google/android/gms/common/api/GoogleApiClient$OnConnectionFailedListener;", "onGoogleConnectionFailedListener", "q", "a", "b", "safebox_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSecurityEmailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SecurityEmailFragment.kt\ncom/dayuwuxian/safebox/ui/setting/SecurityEmailFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,258:1\n1#2:259\n*E\n"})
/* loaded from: classes2.dex */
public final class SecurityEmailFragment extends BaseSafeBoxFragment {
    public WeakReference l;
    public b m;

    /* renamed from: o  reason: collision with root package name */
    public cs2 f120o;
    public static final /* synthetic */ rx3[] r = {ve6.g(new MutablePropertyReference1Impl(SecurityEmailFragment.class, "securityEmail", "getSecurityEmail()Ljava/lang/String;", 0))};
    public static final a q = new a(null);
    public final Preference k = new Preference("key_security_email", "", null, null, 12, null);
    public final od2 n = new od2(ag2.e());
    public final GoogleApiClient.OnConnectionFailedListener p = new GoogleApiClient.OnConnectionFailedListener() { // from class: o.c17
        @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
        public final void onConnectionFailed(ConnectionResult connectionResult) {
            SecurityEmailFragment.i3(connectionResult);
        }
    };

    /* loaded from: classes2.dex */
    public static final class a {
        public static final /* synthetic */ rx3[] a = {ve6.h(new PropertyReference0Impl(a.class, "securityEmail", "<v#0>", 0))};

        public a() {
        }

        public static final String c(Preference preference) {
            return (String) preference.e(null, a[0]);
        }

        public final BaseSafeBoxFragment a(Context context, String str) {
            String string;
            cr3.f(context, "context");
            cr3.f(str, "content");
            SecurityEmailFragment securityEmailFragment = new SecurityEmailFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key_tool_bar", context.getResources().getString(R$string.security_email));
            bundle.putString("key_select_content", str);
            if (securityEmailFragment.f3().length() > 0) {
                string = context.getResources().getString(R$string.vault_email_set_guide_change);
            } else {
                string = context.getResources().getString(R$string.vault_email_set_guide_set);
            }
            bundle.putString("key_button_text", string);
            securityEmailFragment.setArguments(bundle);
            return securityEmailFragment;
        }

        public final Bundle b(Context context) {
            cr3.f(context, "context");
            Bundle bundle = new Bundle();
            Preference preference = new Preference("key_security_email", "", null, null, 12, null);
            bundle.putString("vault_from", "from_verify");
            if (c(preference).length() == 0) {
                bundle.putString("key_tool_bar", context.getResources().getString(R$string.security_email));
                bundle.putString("key_select_content", context.getResources().getString(R$string.vault_email_set_guide_hint));
                bundle.putString("key_button_text", context.getResources().getString(R$string.vault_email_set_guide_set));
            } else {
                bundle.putString("key_tool_bar", context.getResources().getString(R$string.forget_password));
                bundle.putString("key_select_content", context.getResources().getString(R$string.vault_email_verify_guide_verify));
                bundle.putString("key_button_text", context.getResources().getString(R$string.verify));
            }
            return bundle;
        }

        public final void d(BaseSafeBoxFragment baseSafeBoxFragment) {
            cr3.f(baseSafeBoxFragment, "fragment");
            Context context = baseSafeBoxFragment.getContext();
            if (context != null) {
                a aVar = SecurityEmailFragment.q;
                String string = baseSafeBoxFragment.getResources().getString(R$string.vault_email_set_guide_hint);
                cr3.e(string, "fragment.resources.getSt…ult_email_set_guide_hint)");
                BaseSafeBoxFragment a2 = aVar.a(context, string);
                if (a2 != null) {
                    BaseSafeBoxFragment.D2(baseSafeBoxFragment, a2, false, false, 6, null);
                }
            }
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class b {

        /* loaded from: classes2.dex */
        public static final class a extends b {
            public static final a a = new a();

            public a() {
                super(null);
            }
        }

        /* renamed from: com.dayuwuxian.safebox.ui.setting.SecurityEmailFragment$b$b  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0201b extends b {
            public static final C0201b a = new C0201b();

            public C0201b() {
                super(null);
            }
        }

        public b() {
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0055, code lost:
        if (o.cr3.a(r1, com.dayuwuxian.safebox.ui.setting.SecurityEmailFragment.b.a.a) != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void h3(com.dayuwuxian.safebox.ui.setting.SecurityEmailFragment r4, android.view.View r5) {
        /*
            java.lang.String r5 = "this$0"
            o.cr3.f(r4, r5)
            o.cs2 r5 = r4.f120o
            java.lang.String r0 = "viewBinding"
            r1 = 0
            if (r5 != 0) goto L10
            o.cr3.w(r0)
            r5 = r1
        L10:
            com.snaptube.premium.base.ui.DrawableCompatTextView r5 = r5.d
            java.lang.CharSequence r5 = r5.getText()
            android.content.res.Resources r2 = r4.getResources()
            int r3 = com.wandoujia.base.R$string.vault_email_set_guide_set
            java.lang.String r2 = r2.getString(r3)
            boolean r5 = o.cr3.a(r5, r2)
            if (r5 != 0) goto L62
            o.cs2 r5 = r4.f120o
            if (r5 != 0) goto L2e
            o.cr3.w(r0)
            r5 = r1
        L2e:
            com.snaptube.premium.base.ui.DrawableCompatTextView r5 = r5.d
            java.lang.CharSequence r5 = r5.getText()
            android.content.res.Resources r0 = r4.getResources()
            int r2 = com.wandoujia.base.R$string.change
            java.lang.String r0 = r0.getString(r2)
            boolean r5 = o.cr3.a(r5, r0)
            if (r5 == 0) goto L58
            com.dayuwuxian.safebox.ui.setting.SecurityEmailFragment$b r5 = r4.m
            if (r5 != 0) goto L4e
            java.lang.String r5 = "typeMode"
            o.cr3.w(r5)
            goto L4f
        L4e:
            r1 = r5
        L4f:
            com.dayuwuxian.safebox.ui.setting.SecurityEmailFragment$b$a r5 = com.dayuwuxian.safebox.ui.setting.SecurityEmailFragment.b.a.a
            boolean r5 = o.cr3.a(r1, r5)
            if (r5 == 0) goto L58
            goto L62
        L58:
            androidx.fragment.app.FragmentActivity r5 = r4.getActivity()
            if (r5 == 0) goto L65
            r4.o3(r5)
            goto L65
        L62:
            r4.j3()
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dayuwuxian.safebox.ui.setting.SecurityEmailFragment.h3(com.dayuwuxian.safebox.ui.setting.SecurityEmailFragment, android.view.View):void");
    }

    public static final void i3(ConnectionResult connectionResult) {
        cr3.f(connectionResult, "connectionResult");
        int errorCode = connectionResult.getErrorCode();
        String errorMessage = connectionResult.getErrorMessage();
        ProductionEnv.logException("SecurityEmailFragment", new Exception("Google connection failed: (" + errorCode + ") " + errorMessage));
    }

    private final void k3(String str) {
        this.k.g(this, r[0], str);
    }

    public static final void m3(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }

    public static final void n3(SecurityEmailFragment securityEmailFragment, DialogInterface dialogInterface, int i) {
        cr3.f(securityEmailFragment, "this$0");
        dialogInterface.dismiss();
        securityEmailFragment.E2();
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment
    public void G2() {
        String str;
        super.G2();
        b bVar = this.m;
        b bVar2 = null;
        if (bVar == null) {
            cr3.w("typeMode");
            bVar = null;
        }
        b.C0201b c0201b = b.C0201b.a;
        if (cr3.a(bVar, c0201b)) {
            lq6.l("exposure_forget");
        } else {
            lq6.l("exposure_email_setting");
        }
        b bVar3 = this.m;
        if (bVar3 == null) {
            cr3.w("typeMode");
        } else {
            bVar2 = bVar3;
        }
        if (cr3.a(bVar2, c0201b)) {
            str = "vault_password_input";
        } else {
            str = "vault_setting";
        }
        lq6.m("exposure_vault_security_email", str);
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment
    public int H2() {
        return R$layout.fragment_safebox_security_email;
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment
    public void N2() {
        g3();
        cs2 cs2Var = null;
        if (f3().length() != 0) {
            cs2 cs2Var2 = this.f120o;
            if (cs2Var2 == null) {
                cr3.w("viewBinding");
                cs2Var2 = null;
            }
            cs2Var2.e.setText(eq7.a(f3()));
            cs2 cs2Var3 = this.f120o;
            if (cs2Var3 == null) {
                cr3.w("viewBinding");
                cs2Var3 = null;
            }
            cs2Var3.e.setTextColor(-1);
        }
        cs2 cs2Var4 = this.f120o;
        if (cs2Var4 == null) {
            cr3.w("viewBinding");
        } else {
            cs2Var = cs2Var4;
        }
        cs2Var.d.setOnClickListener(new View.OnClickListener() { // from class: o.d17
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SecurityEmailFragment.h3(SecurityEmailFragment.this, view);
            }
        });
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment
    public boolean T2() {
        if (TextUtils.isEmpty(f3())) {
            l3();
            return true;
        }
        return E2();
    }

    public final void e3() {
        Intent newChooseAccountIntent = AccountPicker.newChooseAccountIntent(null, null, new String[]{"com.google", "com.google.android.legacyimap"}, true, null, null, null, null);
        cr3.e(newChooseAccountIntent, "newChooseAccountIntent(n…, null, null, null, null)");
        startActivityForResult(newChooseAccountIntent, 1024);
    }

    public final String f3() {
        return (String) this.k.e(this, r[0]);
    }

    public final void g3() {
        b bVar;
        String string;
        String string2;
        String string3;
        Bundle arguments = getArguments();
        if (arguments != null && (string3 = arguments.getString("key_tool_bar")) != null) {
            X2(string3);
        }
        Bundle arguments2 = getArguments();
        String str = null;
        if (arguments2 != null && (string2 = arguments2.getString("key_select_content")) != null) {
            cs2 cs2Var = this.f120o;
            if (cs2Var == null) {
                cr3.w("viewBinding");
                cs2Var = null;
            }
            cs2Var.f.setText(string2);
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null && (string = arguments3.getString("key_button_text")) != null) {
            cs2 cs2Var2 = this.f120o;
            if (cs2Var2 == null) {
                cr3.w("viewBinding");
                cs2Var2 = null;
            }
            cs2Var2.d.setText(string);
            cs2 cs2Var3 = this.f120o;
            if (cs2Var3 == null) {
                cr3.w("viewBinding");
                cs2Var3 = null;
            }
            cs2Var3.d.setTextColor(getResources().getColor(R$color.gray00_opacity100));
        }
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            str = arguments4.getString("vault_from");
        }
        if (cr3.a(str, "from_verify")) {
            bVar = b.C0201b.a;
        } else {
            bVar = b.a.a;
        }
        this.m = bVar;
    }

    public final void j3() {
        cs2 cs2Var = this.f120o;
        cs2 cs2Var2 = null;
        if (cs2Var == null) {
            cr3.w("viewBinding");
            cs2Var = null;
        }
        if (cr3.a(cs2Var.d.getText(), getResources().getString(R$string.vault_email_set_guide_set))) {
            lq6.c("click_vault_setting_set_email_confirm");
        } else {
            cs2 cs2Var3 = this.f120o;
            if (cs2Var3 == null) {
                cr3.w("viewBinding");
            } else {
                cs2Var2 = cs2Var3;
            }
            if (cr3.a(cs2Var2.d.getText(), getResources().getString(R$string.vault_email_set_guide_change))) {
                lq6.c("click_vault_setting_set_email_change");
            }
        }
        e3();
    }

    public final void l3() {
        new c.e(getActivity()).m(R$string.quit_setting_email_title).f(R$string.quit_setting_email_content).k(R$string.stay, new DialogInterface.OnClickListener() { // from class: o.e17
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SecurityEmailFragment.m3(dialogInterface, i);
            }
        }).h(R$string.quit, new DialogInterface.OnClickListener() { // from class: o.f17
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SecurityEmailFragment.n3(SecurityEmailFragment.this, dialogInterface, i);
            }
        }).p();
    }

    public final void o3(FragmentActivity fragmentActivity) {
        cs2 cs2Var = this.f120o;
        cs2 cs2Var2 = null;
        if (cs2Var == null) {
            cr3.w("viewBinding");
            cs2Var = null;
        }
        if (TextUtils.isEmpty(String.valueOf(cs2Var.e.getText()))) {
            return;
        }
        lq6.c("click_vault_setting_set_email_verify");
        GoogleLoginWebViewFragment.a aVar = GoogleLoginWebViewFragment.s;
        cs2 cs2Var3 = this.f120o;
        if (cs2Var3 == null) {
            cr3.w("viewBinding");
        } else {
            cs2Var2 = cs2Var3;
        }
        aVar.a(String.valueOf(cs2Var2.e.getText()), this);
        lq6.c("locked_page_forget_verify");
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        Editable editable;
        String string;
        String string2;
        String stringExtra;
        GoogleApiClient googleApiClient;
        Context context;
        if (i != 1024) {
            if (i == 1025) {
                if (i2 != -1) {
                    if (i2 == 0 && (context = getContext()) != null) {
                        q48.m(context, "Login in failed");
                    }
                } else {
                    lq6.c("locked_page_forget_verify_success");
                    Context context2 = getContext();
                    if (context2 != null) {
                        q48.m(context2, "Login in succeed");
                    }
                }
            }
        } else if (i2 == -1) {
            cs2 cs2Var = this.f120o;
            cs2 cs2Var2 = null;
            if (cs2Var == null) {
                cr3.w("viewBinding");
                cs2Var = null;
            }
            DrawableCompatEditText drawableCompatEditText = cs2Var.e;
            if (intent != null && (stringExtra = intent.getStringExtra("authAccount")) != null) {
                editable = eq7.a(stringExtra);
            } else {
                editable = null;
            }
            drawableCompatEditText.setText(editable);
            cs2 cs2Var3 = this.f120o;
            if (cs2Var3 == null) {
                cr3.w("viewBinding");
                cs2Var3 = null;
            }
            k3(String.valueOf(cs2Var3.e.getText()));
            lq6.c("email_set_success");
            cs2 cs2Var4 = this.f120o;
            if (cs2Var4 == null) {
                cr3.w("viewBinding");
                cs2Var4 = null;
            }
            cs2Var4.e.setTextColor(-1);
            cs2 cs2Var5 = this.f120o;
            if (cs2Var5 == null) {
                cr3.w("viewBinding");
                cs2Var5 = null;
            }
            DrawableCompatTextView drawableCompatTextView = cs2Var5.d;
            b bVar = this.m;
            if (bVar == null) {
                cr3.w("typeMode");
                bVar = null;
            }
            b.C0201b c0201b = b.C0201b.a;
            if (cr3.a(bVar, c0201b)) {
                cs2 cs2Var6 = this.f120o;
                if (cs2Var6 == null) {
                    cr3.w("viewBinding");
                    cs2Var6 = null;
                }
                string = cs2Var6.d.getContext().getString(R$string.verify);
            } else {
                cs2 cs2Var7 = this.f120o;
                if (cs2Var7 == null) {
                    cr3.w("viewBinding");
                    cs2Var7 = null;
                }
                string = cs2Var7.d.getContext().getString(R$string.change);
            }
            drawableCompatTextView.setText(string);
            cs2 cs2Var8 = this.f120o;
            if (cs2Var8 == null) {
                cr3.w("viewBinding");
                cs2Var8 = null;
            }
            TextView textView = cs2Var8.f;
            b bVar2 = this.m;
            if (bVar2 == null) {
                cr3.w("typeMode");
                bVar2 = null;
            }
            if (cr3.a(bVar2, c0201b)) {
                cs2 cs2Var9 = this.f120o;
                if (cs2Var9 == null) {
                    cr3.w("viewBinding");
                } else {
                    cs2Var2 = cs2Var9;
                }
                string2 = cs2Var2.d.getContext().getString(R$string.vault_email_verify_guide_verify);
            } else {
                cs2 cs2Var10 = this.f120o;
                if (cs2Var10 == null) {
                    cr3.w("viewBinding");
                } else {
                    cs2Var2 = cs2Var10;
                }
                string2 = cs2Var2.d.getContext().getString(R$string.vault_email_set_guide_hint);
            }
            textView.setText(string2);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                q48.m(activity, getResources().getString(R$string.set_email_success));
            }
        }
        WeakReference weakReference = this.l;
        if (weakReference != null && (googleApiClient = (GoogleApiClient) weakReference.get()) != null) {
            googleApiClient.disconnect();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        cr3.f(menu, "menu");
        cr3.f(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(R$menu.menu_faq, menu);
        MenuItem findItem = menu.findItem(R$id.menu_item_faq);
        if (findItem != null) {
            findItem.setVisible(this.n.a());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        cr3.f(menuItem, "item");
        if (menuItem.getItemId() == R$id.menu_item_faq) {
            this.n.c(getContext());
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        GoogleApiClient googleApiClient;
        super.onPause();
        WeakReference weakReference = this.l;
        if (weakReference != null && (googleApiClient = (GoogleApiClient) weakReference.get()) != null) {
            googleApiClient.disconnect();
        }
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cs2 a2 = cs2.a(view);
        cr3.e(a2, "bind(view)");
        this.f120o = a2;
        super.onViewCreated(view, bundle);
    }
}
