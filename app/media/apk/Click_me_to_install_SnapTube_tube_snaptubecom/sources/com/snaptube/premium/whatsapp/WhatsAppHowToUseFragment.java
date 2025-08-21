package com.snaptube.premium.whatsapp;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.snaptube.base.BaseFragment;
import com.snaptube.player_guide.f;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.whatsapp.WhatsAppHowToUseFragment;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.gt2;
import o.j19;
import o.m03;
import o.nf1;
import o.q48;
import o.zp7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0003R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/snaptube/premium/whatsapp/WhatsAppHowToUseFragment;", "Lcom/snaptube/base/BaseFragment;", "<init>", "()V", "Landroid/content/Context;", "context", "Lo/dd8;", "R2", "(Landroid/content/Context;)V", "N2", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "O2", "", f.c, "Z", "isEmptyPage", "Lo/gt2;", "g", "Lo/gt2;", "binding", h.a, "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nWhatsAppHowToUseFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WhatsAppHowToUseFragment.kt\ncom/snaptube/premium/whatsapp/WhatsAppHowToUseFragment\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,112:1\n1786#2:113\n1183#2,3:115\n1#3:114\n*S KotlinDebug\n*F\n+ 1 WhatsAppHowToUseFragment.kt\ncom/snaptube/premium/whatsapp/WhatsAppHowToUseFragment\n*L\n87#1:113\n87#1:115,3\n87#1:114\n*E\n"})
/* loaded from: classes4.dex */
public class WhatsAppHowToUseFragment extends BaseFragment {
    public static final a h = new a(null);
    public boolean f = true;
    public gt2 g;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    private final void N2() {
        j19.c("wa_settings", !this.f);
    }

    public static final void P2(WhatsAppHowToUseFragment whatsAppHowToUseFragment, View view) {
        cr3.f(whatsAppHowToUseFragment, "this$0");
        whatsAppHowToUseFragment.O2();
        whatsAppHowToUseFragment.N2();
    }

    public static final void Q2(WhatsAppHowToUseFragment whatsAppHowToUseFragment, View view) {
        cr3.f(whatsAppHowToUseFragment, "this$0");
        if (m03.W(Config.w2())) {
            NavigationManager.d1(whatsAppHowToUseFragment.getContext());
            Config.K6(true);
            j19.b("wa_settings", !whatsAppHowToUseFragment.f);
            return;
        }
        q48.g(whatsAppHowToUseFragment.getContext(), R.string.install_first, "WhatsApp");
    }

    private final void R2(Context context) {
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
        if (arrayList.size() > 0) {
            Object obj = arrayList.get(0);
            cr3.e(obj, "indexArray[0]");
            spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, R.color.attention_main)), 3, ((Number) obj).intValue() + 3, 17);
        }
        gt2 gt2Var = this.g;
        if (gt2Var == null) {
            cr3.w("binding");
            gt2Var = null;
        }
        gt2Var.i.setText(spannableString);
    }

    public void O2() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        gt2 c = gt2.c(layoutInflater);
        cr3.e(c, "inflate(inflater)");
        this.g = c;
        if (c == null) {
            cr3.w("binding");
            c = null;
        }
        ConstraintLayout b = c.b();
        cr3.e(b, "binding.root");
        return b;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    @SuppressLint({"SetTextI18n"})
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        boolean z;
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            z = arguments.getBoolean("is_empty_page");
        } else {
            z = true;
        }
        this.f = z;
        gt2 gt2Var = this.g;
        gt2 gt2Var2 = null;
        if (gt2Var == null) {
            cr3.w("binding");
            gt2Var = null;
        }
        TextView textView = gt2Var.h;
        zp7 zp7Var = zp7.a;
        String string = getString(R.string.open_whatsapp);
        cr3.e(string, "getString(com.wandoujia.…e.R.string.open_whatsapp)");
        String format = String.format(string, Arrays.copyOf(new Object[]{getString(R.string.whatsapp)}, 1));
        cr3.e(format, "format(...)");
        textView.setText("1. " + format);
        Context context = view.getContext();
        cr3.e(context, "view.context");
        R2(context);
        gt2 gt2Var3 = this.g;
        if (gt2Var3 == null) {
            cr3.w("binding");
            gt2Var3 = null;
        }
        TextView textView2 = gt2Var3.j;
        String string2 = getString(R.string.back_to_snaptube_to_save);
        cr3.e(string2, "getString(com.wandoujia.…back_to_snaptube_to_save)");
        String format2 = String.format(string2, Arrays.copyOf(new Object[]{getString(R.string.snaptube)}, 1));
        cr3.e(format2, "format(...)");
        textView2.setText("3. " + format2);
        gt2 gt2Var4 = this.g;
        if (gt2Var4 == null) {
            cr3.w("binding");
            gt2Var4 = null;
        }
        gt2Var4.c.setOnClickListener(new View.OnClickListener() { // from class: o.u09
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WhatsAppHowToUseFragment.P2(WhatsAppHowToUseFragment.this, view2);
            }
        });
        gt2 gt2Var5 = this.g;
        if (gt2Var5 == null) {
            cr3.w("binding");
        } else {
            gt2Var2 = gt2Var5;
        }
        gt2Var2.g.setOnClickListener(new View.OnClickListener() { // from class: o.v09
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WhatsAppHowToUseFragment.Q2(WhatsAppHowToUseFragment.this, view2);
            }
        });
    }
}
