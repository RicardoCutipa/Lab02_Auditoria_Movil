package com.snaptube.premium.home.social;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.home.social.SocialGuideAdActivity;
import com.snaptube.premium.home.social.SocialGuideFragment;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ViewExtKt;
import java.io.Serializable;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import o.ax7;
import o.cr3;
import o.dh7;
import o.hi6;
import o.i14;
import o.js3;
import o.k24;
import o.nf1;
import o.nf3;
import o.si6;
import o.tu2;
import o.ux0;
import o.vt3;
import o.yw1;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 72\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J+\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J!\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\u00020\u0004*\u00020\u00192\b\u0010!\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0017H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010\u0003R\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001d\u00100\u001a\u0004\u0018\u00010\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010)\u001a\u0004\b.\u0010/R\u001b\u00103\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010)\u001a\u0004\b2\u0010%R\u001b\u00106\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010)\u001a\u0004\b5\u0010%¨\u00069"}, d2 = {"Lcom/snaptube/premium/home/social/SocialGuideFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Lo/dd8;", "L2", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onResume", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/snaptube/premium/home/social/SocialGuideAdActivity$GuideModel;", "data", "I2", "(Lcom/snaptube/premium/home/social/SocialGuideAdActivity$GuideModel;)V", "", "url", "Landroid/widget/ImageView;", "imageView", "", "fallbackResId", "", "timeoutMillis", "J2", "(Ljava/lang/String;Landroid/widget/ImageView;IJ)V", "resId", "O2", "(Landroid/widget/ImageView;Ljava/lang/Integer;)V", "E2", "()Ljava/lang/String;", "M2", "Lo/js3;", "b", "Lo/i14;", "D2", "()Lo/js3;", "binding", c.a, "G2", "()Lcom/snaptube/premium/home/social/SocialGuideAdActivity$GuideModel;", GuardianManager.MODEL, "d", "H2", IntentUtil.POS, "e", "F2", "from", f.c, "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSocialGuideFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SocialGuideFragment.kt\ncom/snaptube/premium/home/social/SocialGuideFragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n*L\n1#1,208:1\n24#2:209\n*S KotlinDebug\n*F\n+ 1 SocialGuideFragment.kt\ncom/snaptube/premium/home/social/SocialGuideFragment\n*L\n37#1:209\n*E\n"})
/* loaded from: classes4.dex */
public final class SocialGuideFragment extends Fragment {
    public static final a f = new a(null);
    public final i14 b = kotlin.b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.home.social.SocialGuideFragment$special$$inlined$viewBinding$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final js3 invoke() {
            Object invoke = js3.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
            if (invoke != null) {
                return (js3) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.snaptube.premium.databinding.ItemSocialGuideDetailBinding");
        }
    });
    public final i14 c = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.home.social.SocialGuideFragment$model$2
        {
            super(0);
        }

        @Override // o.tu2
        @Nullable
        public final SocialGuideAdActivity.GuideModel invoke() {
            Serializable serializable;
            Bundle arguments = SocialGuideFragment.this.getArguments();
            if (arguments == null || (serializable = arguments.getSerializable("arg_data")) == null) {
                return null;
            }
            return serializable instanceof SocialGuideAdActivity.GuideModel ? serializable : null;
        }
    });
    public final i14 d = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.home.social.SocialGuideFragment$pos$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final String invoke() {
            String string;
            Bundle arguments = SocialGuideFragment.this.getArguments();
            return (arguments == null || (string = arguments.getString(IntentUtil.POS)) == null) ? "" : string;
        }
    });
    public final i14 e = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.home.social.SocialGuideFragment$from$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final String invoke() {
            String string;
            Bundle arguments = SocialGuideFragment.this.getArguments();
            return (arguments == null || (string = arguments.getString("from")) == null) ? "" : string;
        }
    });

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final SocialGuideFragment a(SocialGuideAdActivity.GuideModel guideModel, String str, String str2) {
            cr3.f(guideModel, GuardianManager.MODEL);
            SocialGuideFragment socialGuideFragment = new SocialGuideFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("arg_data", guideModel);
            bundle.putString(IntentUtil.POS, str);
            bundle.putString("from", str2);
            socialGuideFragment.setArguments(bundle);
            return socialGuideFragment;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements si6 {
        public final /* synthetic */ Ref$BooleanRef a;
        public final /* synthetic */ ux0 b;

        public b(Ref$BooleanRef ref$BooleanRef, ux0 ux0Var) {
            this.a = ref$BooleanRef;
            this.b = ux0Var;
        }

        @Override // o.si6
        /* renamed from: a */
        public boolean d(Drawable drawable, Object obj, ax7 ax7Var, DataSource dataSource, boolean z) {
            this.a.element = true;
            this.b.complete();
            return false;
        }

        @Override // o.si6
        public boolean c(GlideException glideException, Object obj, ax7 ax7Var, boolean z) {
            this.a.element = false;
            this.b.complete();
            return false;
        }
    }

    private final String F2() {
        return (String) this.e.getValue();
    }

    private final String H2() {
        return (String) this.d.getValue();
    }

    public static /* synthetic */ void K2(SocialGuideFragment socialGuideFragment, String str, ImageView imageView, int i, long j, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            j = 3000;
        }
        socialGuideFragment.J2(str, imageView, i, j);
    }

    private final void L2() {
        new ReportPropertyBuilder().setEventName("Exposure").setAction(E2()).setProperty("position_source", H2()).setProperty("from", F2()).reportEvent();
    }

    public static final void N2(SocialGuideFragment socialGuideFragment, SocialGuideAdActivity.GuideModel guideModel, View view) {
        cr3.f(socialGuideFragment, "this$0");
        cr3.f(guideModel, "$data");
        NavigationManager.O0(socialGuideFragment.getContext(), guideModel.getTabName(), guideModel.getPkgNames());
        socialGuideFragment.M2();
    }

    public final js3 D2() {
        return (js3) this.b.getValue();
    }

    public final String E2() {
        String str;
        dh7 dh7Var = dh7.a;
        SocialGuideAdActivity.GuideModel G2 = G2();
        if (G2 != null) {
            str = G2.getSiteName();
        } else {
            str = null;
        }
        return dh7Var.a(str);
    }

    public final SocialGuideAdActivity.GuideModel G2() {
        return (SocialGuideAdActivity.GuideModel) this.c.getValue();
    }

    public final void I2(SocialGuideAdActivity.GuideModel guideModel) {
        zd0.d(k24.a(this), null, null, new SocialGuideFragment$loadImageFromConfigure$1(guideModel, this, null), 3, null);
    }

    public final void J2(String str, ImageView imageView, int i, long j) {
        ux0 b2;
        b2 = vt3.b(null, 1, null);
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ((hi6) ((hi6) ((hi6) com.bumptech.glide.a.x(this).y(str).m(i)).Y0(yw1.j()).e0(R.drawable.shape_corner_16dp_gray_soft)).J0(new b(ref$BooleanRef, b2)).m(i)).H0(imageView);
        zd0.d(k24.a(this), null, null, new SocialGuideFragment$loadImageWithTimeout$2(j, ref$BooleanRef, this, imageView, i, b2, null), 3, null);
    }

    public final void M2() {
        String str;
        nf3 property = new ReportPropertyBuilder().setEventName("Click").setProperty("position_source", H2()).setProperty("from", F2());
        dh7 dh7Var = dh7.a;
        SocialGuideAdActivity.GuideModel G2 = G2();
        if (G2 != null) {
            str = G2.getSiteName();
        } else {
            str = null;
        }
        property.setAction(dh7Var.b(str)).reportEvent();
    }

    public final void O2(ImageView imageView, Integer num) {
        if (num != null && num.intValue() != 0) {
            ViewExtKt.e(imageView, num.intValue());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        ConstraintLayout b2 = D2().b();
        cr3.e(b2, "binding.root");
        return b2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        L2();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        final SocialGuideAdActivity.GuideModel G2 = G2();
        if (G2 != null) {
            if (G2.getTabId() == 5) {
                I2(G2);
            } else {
                ImageView imageView = D2().b;
                cr3.e(imageView, "binding.ivGuide1");
                O2(imageView, Integer.valueOf(G2.getImg1()));
                ImageView imageView2 = D2().c;
                cr3.e(imageView2, "binding.ivGuide2");
                O2(imageView2, Integer.valueOf(G2.getImg2()));
            }
            ImageView imageView3 = D2().d;
            cr3.e(imageView3, "binding.ivGuide3");
            O2(imageView3, G2.getImg3());
            D2().f.setText(G2.getTip1());
            D2().g.setText(G2.getTip2());
            D2().h.setText(G2.getTip3());
            TextView textView = D2().e;
            String string = getString(R.string.open_app);
            String tabName = G2.getTabName();
            textView.setText(string + " " + tabName);
            D2().e.setOnClickListener(new View.OnClickListener() { // from class: o.zg7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SocialGuideFragment.N2(SocialGuideFragment.this, G2, view2);
                }
            });
        }
    }
}
