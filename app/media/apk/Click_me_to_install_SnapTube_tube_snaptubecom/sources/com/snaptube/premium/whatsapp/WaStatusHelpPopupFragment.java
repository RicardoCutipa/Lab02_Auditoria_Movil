package com.snaptube.premium.whatsapp;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.permission.a;
import com.snaptube.player_guide.c;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.views.CommonPopupView;
import com.snaptube.premium.views.PopupFragment;
import com.snaptube.premium.whatsapp.WaStatusHelpPopupFragment;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.gt2;
import o.i14;
import o.ib7;
import o.io7;
import o.j19;
import o.jo5;
import o.lo5;
import o.m03;
import o.nf1;
import o.no5;
import o.q48;
import o.sq5;
import o.tu2;
import o.zp7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 42\u00020\u0001:\u00015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\bJ!\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u0019\u0010\u001f\u001a\u00020\u001e2\b\b\u0001\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\u0003J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010\u0003J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*R\u001b\u00100\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0016\u00103\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00066"}, d2 = {"Lcom/snaptube/premium/whatsapp/WaStatusHelpPopupFragment;", "Lcom/snaptube/premium/views/PopupFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "M2", "()Z", "Landroid/widget/FrameLayout$LayoutParams;", "P2", "()Landroid/widget/FrameLayout$LayoutParams;", "k3", "j3", "", "res", "", "b3", "(I)Ljava/lang/String;", "i3", "Lo/sq5;", "dialog", "g3", "(Lo/sq5;)V", "d3", "Landroid/content/Context;", "context", "h3", "(Landroid/content/Context;)V", "Lo/gt2;", "q", "Lo/i14;", "c3", "()Lo/gt2;", "binding", CampaignEx.JSON_KEY_AD_R, "Ljava/lang/String;", "positionSource", "s", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nWaStatusHelpPopupFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WaStatusHelpPopupFragment.kt\ncom/snaptube/premium/whatsapp/WaStatusHelpPopupFragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,223:1\n24#2:224\n1786#3:225\n1183#3,3:227\n1#4:226\n*S KotlinDebug\n*F\n+ 1 WaStatusHelpPopupFragment.kt\ncom/snaptube/premium/whatsapp/WaStatusHelpPopupFragment\n*L\n42#1:224\n186#1:225\n186#1:227,3\n186#1:226\n*E\n"})
/* loaded from: classes4.dex */
public final class WaStatusHelpPopupFragment extends PopupFragment {
    public static final a s = new a(null);
    public final i14 q = kotlin.b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.whatsapp.WaStatusHelpPopupFragment$special$$inlined$viewBinding$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final gt2 invoke() {
            Object invoke = gt2.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
            if (invoke != null) {
                return (gt2) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.snaptube.premium.databinding.FragmentWhatsappStatusHowToUseBinding");
        }
    });
    public String r = "";

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final WaStatusHelpPopupFragment a(FragmentManager fragmentManager, String str) {
            cr3.f(fragmentManager, "fm");
            cr3.f(str, "positionSource");
            WaStatusHelpPopupFragment waStatusHelpPopupFragment = new WaStatusHelpPopupFragment();
            Bundle bundle = new Bundle();
            bundle.putString("position_source", str);
            waStatusHelpPopupFragment.setArguments(bundle);
            waStatusHelpPopupFragment.show(fragmentManager, "WaStatusHelpPopupFragment");
            return waStatusHelpPopupFragment;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends ib7 {
        public final /* synthetic */ sq5 b;

        public b(sq5 sq5Var) {
            this.b = sq5Var;
        }

        @Override // o.ib7
        public void d() {
            if (FragmentKt.d(WaStatusHelpPopupFragment.this)) {
                WaStatusHelpPopupFragment.this.k3();
                if (no5.g()) {
                    WaStatusHelpPopupFragment.this.j3();
                    try {
                        this.b.dismiss();
                    } catch (Exception e) {
                        ProductionEnv.logException("WaStatusHelpPopupFragment", e);
                    }
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class c implements sq5.b {
        public c() {
        }

        @Override // o.sq5.b
        public void a(View view, sq5 sq5Var) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(sq5Var, "dialog");
            WaStatusHelpPopupFragment.this.g3(sq5Var);
            jo5.c(no5.e(), "Dialog", "wa_homepage");
        }

        @Override // o.sq5.b
        public void b(View view, sq5 sq5Var) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(sq5Var, "dialog");
            jo5.d(no5.e(), "Dialog", "wa_homepage");
            sq5Var.dismiss();
        }

        @Override // o.sq5.b
        public void c(sq5 sq5Var) {
            sq5.b.a.a(this, sq5Var);
        }
    }

    public static final void e3(WaStatusHelpPopupFragment waStatusHelpPopupFragment, View view) {
        cr3.f(waStatusHelpPopupFragment, "this$0");
        waStatusHelpPopupFragment.dismiss();
        waStatusHelpPopupFragment.d3();
    }

    public static final void f3(WaStatusHelpPopupFragment waStatusHelpPopupFragment, View view) {
        cr3.f(waStatusHelpPopupFragment, "this$0");
        if (!no5.g()) {
            waStatusHelpPopupFragment.i3();
        } else {
            waStatusHelpPopupFragment.j3();
        }
    }

    @Override // com.snaptube.premium.views.PopupFragment
    public boolean M2() {
        return false;
    }

    @Override // com.snaptube.premium.views.PopupFragment
    public FrameLayout.LayoutParams P2() {
        return new FrameLayout.LayoutParams(-1, -1);
    }

    public final String b3(int i) {
        String string = getString(i);
        cr3.e(string, "getString(res)");
        String format = String.format(string, Arrays.copyOf(new Object[]{getString(R.string.whatsapp)}, 1));
        cr3.e(format, "format(...)");
        return format;
    }

    public final gt2 c3() {
        return (gt2) this.q.getValue();
    }

    public final void d3() {
        j19.c("wa_homepage", true);
    }

    public final void g3(sq5 sq5Var) {
        lo5.a().f(this, new a.C0382a().g(no5.e()).h(new b(sq5Var)).i("wa_homepage").f(false).a());
    }

    public final void h3(Context context) {
        String string = getString(R.string.watch_status_you_want_to_save);
        cr3.e(string, "getString(\n      com.wan…us_you_want_to_save\n    )");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        while (i < string.length()) {
            int i3 = i2 + 1;
            if (cr3.a(String.valueOf(string.charAt(i)), " ")) {
                arrayList.add(Integer.valueOf(i2));
            }
            i++;
            i2 = i3;
        }
        SpannableString spannableString = new SpannableString("2. " + string);
        if (arrayList.size() > 1) {
            Object obj = arrayList.get(0);
            cr3.e(obj, "indexArray[0]");
            spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, R.color.attention_main)), 3, ((Number) obj).intValue() + 3, 17);
        }
        c3().i.setText(spannableString);
    }

    public final void i3() {
        jo5.e(no5.e(), "Dialog", "wa_homepage");
        sq5.a.C0563a c0563a = sq5.a.f654o;
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        c0563a.a(requireContext).E(R.string.access_pupup_files).D(b3(R.string.download_viewed_status_from_whatsapp)).t(R.drawable.pic_wa_download).a(false).A(R.string.ok).w(R.string.cancel).e(new c()).b().show();
    }

    public final void j3() {
        if (m03.W(Config.w2())) {
            NavigationManager.d1(getContext());
            Config.K6(true);
            j19.b("wa_homepage", true);
            return;
        }
        q48.g(getContext(), R.string.install_first, "WhatsApp");
    }

    public final void k3() {
        String string;
        TextView textView = c3().g;
        if (no5.g()) {
            string = getString(R.string.whatsapp_status_open);
        } else {
            string = getString(R.string.allow_all_files_access_to_save);
        }
        textView.setText(string);
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        View view;
        super.onActivityCreated(bundle);
        if (Q2() != null && (view = getView()) != null) {
            cr3.e(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            io7.f(view, true, false, false, 2, null);
        }
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("position_source");
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        this.r = str;
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        ConstraintLayout b2 = c3().b();
        cr3.e(b2, "binding.root");
        return b2;
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        CommonPopupView Q2 = Q2();
        if (Q2 != null) {
            Q2.setFullScreenEnable(true);
        }
        TextView textView = c3().h;
        String b3 = b3(R.string.open_whatsapp);
        textView.setText("1. " + b3);
        Context context = view.getContext();
        cr3.e(context, "view.context");
        h3(context);
        TextView textView2 = c3().j;
        zp7 zp7Var = zp7.a;
        Locale locale = Locale.getDefault();
        String string = getString(R.string.back_to_snaptube_to_save);
        cr3.e(string, "getString(com.wandoujia.…back_to_snaptube_to_save)");
        String format = String.format(locale, string, Arrays.copyOf(new Object[]{getString(R.string.snaptube)}, 1));
        cr3.e(format, "format(...)");
        textView2.setText("3. " + format);
        c3().c.setOnClickListener(new View.OnClickListener() { // from class: o.dx8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WaStatusHelpPopupFragment.e3(WaStatusHelpPopupFragment.this, view2);
            }
        });
        k3();
        c3().g.setOnClickListener(new View.OnClickListener() { // from class: o.ex8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WaStatusHelpPopupFragment.f3(WaStatusHelpPopupFragment.this, view2);
            }
        });
        j19.e(this.r, true);
    }
}
