package com.snaptube.premium.home.social;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.player_guide.c;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.home.social.SocialPasteDownloadFragment;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.log.model.DismissReason;
import com.snaptube.premium.utils.CopyLinkDownloadUtils;
import com.snaptube.premium.views.CommonPopupView;
import com.snaptube.premium.views.PopupFragment;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.InputMethodHelper;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.e12;
import o.i14;
import o.jk1;
import o.k24;
import o.kd8;
import o.nf1;
import o.rs2;
import o.tu2;
import o.v45;
import o.vb7;
import o.wq7;
import o.xm3;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 C2\u00020\u0001:\u0001DB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001bH\u0002¢\u0006\u0004\b \u0010\u001eJ\u000f\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0018H\u0002¢\u0006\u0004\b$\u0010\u001aR\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001d\u0010-\u001a\u0004\u0018\u00010\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b,\u0010#R\u001d\u0010\u001f\u001a\u0004\u0018\u00010\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010'\u001a\u0004\b/\u0010#R\u001d\u00104\u001a\u0004\u0018\u0001008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010'\u001a\u0004\b2\u00103R\u0014\u00108\u001a\u0002058\u0002X\u0082D¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010:\u001a\u0002058\u0002X\u0082D¢\u0006\u0006\n\u0004\b9\u00107R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006E"}, d2 = {"Lcom/snaptube/premium/home/social/SocialPasteDownloadFragment;", "Lcom/snaptube/premium/views/PopupFragment;", "<init>", "()V", "Lo/dd8;", "l3", "r3", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroyView", "onDestroy", "", "M2", "()Z", "", "action", "t3", "(Ljava/lang/String;)V", "url", "s3", "f3", "k3", "()Ljava/lang/String;", "g3", "Lo/rs2;", "q", "Lo/i14;", "h3", "()Lo/rs2;", "binding", CampaignEx.JSON_KEY_AD_R, "j3", "from", "s", "m", "Lo/kd8;", "t", "i3", "()Lo/kd8;", "clip", "", "u", "I", "urlEditContentHeight", "v", "urlEditLineHeight", "", "w", "F", "softInputDistance", "Landroid/text/TextWatcher;", SnapAdConstants.KEY_X, "Landroid/text/TextWatcher;", "textWatcher", SnapAdConstants.KEY_Y, "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSocialPasteDownloadFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SocialPasteDownloadFragment.kt\ncom/snaptube/premium/home/social/SocialPasteDownloadFragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,247:1\n24#2:248\n193#3,3:249\n262#3,2:252\n*S KotlinDebug\n*F\n+ 1 SocialPasteDownloadFragment.kt\ncom/snaptube/premium/home/social/SocialPasteDownloadFragment\n*L\n41#1:248\n80#1:249,3\n161#1:252,2\n*E\n"})
/* loaded from: classes4.dex */
public final class SocialPasteDownloadFragment extends PopupFragment {
    public static final a y = new a(null);
    public float w;
    public final i14 q = kotlin.b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.home.social.SocialPasteDownloadFragment$special$$inlined$viewBinding$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final rs2 invoke() {
            Object invoke = rs2.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
            if (invoke != null) {
                return (rs2) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.snaptube.premium.databinding.FragmentSocialPasteDownloadBinding");
        }
    });
    public final i14 r = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.home.social.SocialPasteDownloadFragment$from$2
        {
            super(0);
        }

        @Override // o.tu2
        @Nullable
        public final String invoke() {
            Bundle arguments = SocialPasteDownloadFragment.this.getArguments();
            if (arguments != null) {
                return arguments.getString("key_from");
            }
            return null;
        }
    });
    public final i14 s = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.home.social.SocialPasteDownloadFragment$url$2
        {
            super(0);
        }

        @Override // o.tu2
        @Nullable
        public final String invoke() {
            Bundle arguments = SocialPasteDownloadFragment.this.getArguments();
            if (arguments != null) {
                return arguments.getString("key_url");
            }
            return null;
        }
    });
    public final i14 t = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.home.social.SocialPasteDownloadFragment$clip$2
        {
            super(0);
        }

        @Override // o.tu2
        public final kd8 invoke() {
            return kd8.b(SocialPasteDownloadFragment.this.getContext());
        }
    });
    public final int u = 112;
    public final int v = 20;
    public final TextWatcher x = new c();

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(FragmentManager fragmentManager, String str, String str2) {
            cr3.f(fragmentManager, "fragmentManager");
            cr3.f(str, "from");
            Fragment findFragmentByTag = fragmentManager.findFragmentByTag("SocialPasteFragment");
            if (findFragmentByTag != null && findFragmentByTag.isAdded()) {
                return;
            }
            if (findFragmentByTag != null) {
                fragmentManager.beginTransaction().remove(findFragmentByTag).commitNowAllowingStateLoss();
            }
            Bundle bundle = new Bundle();
            bundle.putString("key_from", str);
            bundle.putString("key_url", str2);
            SocialPasteDownloadFragment socialPasteDownloadFragment = new SocialPasteDownloadFragment();
            socialPasteDownloadFragment.setArguments(bundle);
            socialPasteDownloadFragment.show(fragmentManager, "SocialPasteFragment");
            fragmentManager.executePendingTransactions();
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            SocialPasteDownloadFragment.this.h3().b.animate().translationY(0.0f);
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends vb7 {
        public c() {
        }

        @Override // o.vb7, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            SocialPasteDownloadFragment socialPasteDownloadFragment;
            int i;
            TextView textView = SocialPasteDownloadFragment.this.h3().f;
            if (editable != null && !wq7.A(editable)) {
                socialPasteDownloadFragment = SocialPasteDownloadFragment.this;
                i = R.string.download;
            } else {
                socialPasteDownloadFragment = SocialPasteDownloadFragment.this;
                i = R.string.paste_to_download;
            }
            textView.setText(socialPasteDownloadFragment.getString(i));
            TextView textView2 = SocialPasteDownloadFragment.this.h3().h;
            cr3.e(textView2, "binding.tvErrorTips");
            textView2.setVisibility(8);
        }
    }

    private final String j3() {
        return (String) this.r.getValue();
    }

    private final void l3() {
        InputMethodHelper.h(this, new InputMethodHelper.c() { // from class: o.ih7
            @Override // com.wandoujia.base.utils.InputMethodHelper.c
            public final void a(Rect rect, boolean z) {
                SocialPasteDownloadFragment.m3(SocialPasteDownloadFragment.this, rect, z);
            }
        });
        U2(new CommonPopupView.g() { // from class: o.jh7
            @Override // com.snaptube.premium.views.CommonPopupView.g
            public final void H0(DismissReason dismissReason) {
                SocialPasteDownloadFragment.n3(SocialPasteDownloadFragment.this, dismissReason);
            }
        });
        CommonPopupView Q2 = Q2();
        if (Q2 != null) {
            Q2.setBackpressListener(new View.OnKeyListener() { // from class: o.kh7
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                    boolean o3;
                    o3 = SocialPasteDownloadFragment.o3(SocialPasteDownloadFragment.this, view, i, keyEvent);
                    return o3;
                }
            });
        }
        h3().g.setOnClickListener(new View.OnClickListener() { // from class: o.lh7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SocialPasteDownloadFragment.p3(SocialPasteDownloadFragment.this, view);
            }
        });
        h3().f.setOnClickListener(new View.OnClickListener() { // from class: o.mh7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SocialPasteDownloadFragment.q3(SocialPasteDownloadFragment.this, view);
            }
        });
        h3().c.addTextChangedListener(this.x);
    }

    private final String m() {
        return (String) this.s.getValue();
    }

    public static final void m3(SocialPasteDownloadFragment socialPasteDownloadFragment, Rect rect, boolean z) {
        cr3.f(socialPasteDownloadFragment, "this$0");
        AppCompatEditText appCompatEditText = socialPasteDownloadFragment.h3().c;
        cr3.e(appCompatEditText, "binding.etLink");
        int a2 = e12.a(appCompatEditText) * socialPasteDownloadFragment.v;
        int i = socialPasteDownloadFragment.u;
        if (a2 <= i) {
            AppCompatEditText appCompatEditText2 = socialPasteDownloadFragment.h3().c;
            cr3.e(appCompatEditText2, "binding.etLink");
            i = socialPasteDownloadFragment.v * e12.a(appCompatEditText2);
        }
        int bottom = (socialPasteDownloadFragment.h3().f.getBottom() - socialPasteDownloadFragment.h3().d.getBottom()) - jk1.b(socialPasteDownloadFragment.getContext(), i + 24);
        int bottom2 = socialPasteDownloadFragment.h3().f.getBottom();
        int bottom3 = socialPasteDownloadFragment.h3().d.getBottom();
        AppCompatEditText appCompatEditText3 = socialPasteDownloadFragment.h3().c;
        cr3.e(appCompatEditText3, "binding.etLink");
        int a3 = e12.a(appCompatEditText3);
        ProductionEnv.d("download bottom=" + bottom2 + ", binding.title.bottom=" + bottom3 + ", distance=" + bottom + ", binding.etLink.lineCount=" + a3);
        if (bottom < 0) {
            return;
        }
        if (z) {
            socialPasteDownloadFragment.w = -bottom;
            socialPasteDownloadFragment.h3().b.animate().translationY(socialPasteDownloadFragment.w);
            return;
        }
        socialPasteDownloadFragment.w = 0.0f;
        socialPasteDownloadFragment.h3().b.setTranslationY(socialPasteDownloadFragment.w);
    }

    public static final void n3(SocialPasteDownloadFragment socialPasteDownloadFragment, DismissReason dismissReason) {
        cr3.f(socialPasteDownloadFragment, "this$0");
        xm3.a(socialPasteDownloadFragment.getActivity());
    }

    public static final boolean o3(SocialPasteDownloadFragment socialPasteDownloadFragment, View view, int i, KeyEvent keyEvent) {
        cr3.f(socialPasteDownloadFragment, "this$0");
        return socialPasteDownloadFragment.g3();
    }

    public static final void p3(SocialPasteDownloadFragment socialPasteDownloadFragment, View view) {
        FragmentManager supportFragmentManager;
        cr3.f(socialPasteDownloadFragment, "this$0");
        FragmentActivity activity = socialPasteDownloadFragment.getActivity();
        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
            socialPasteDownloadFragment.f3();
            Bundle bundle = new Bundle();
            bundle.putString("key_from", socialPasteDownloadFragment.j3());
            com.snaptube.premium.guide.social.SocialGuideFragment.g.a(supportFragmentManager, 16908290, bundle);
            socialPasteDownloadFragment.t3("how_to_download_button_click");
        }
    }

    public static final void q3(SocialPasteDownloadFragment socialPasteDownloadFragment, View view) {
        cr3.f(socialPasteDownloadFragment, "this$0");
        zd0.d(k24.a(socialPasteDownloadFragment), null, null, new SocialPasteDownloadFragment$initEvent$5$1(socialPasteDownloadFragment, null), 3, null);
    }

    private final void r3() {
        int i;
        ScrollView scrollView = h3().b;
        Context y2 = PhoenixApplication.y();
        cr3.e(y2, "getAppContext()");
        if (v45.b(y2)) {
            i = R.drawable.shape_corner_8dp_tr_tl_gray00_opacity100;
        } else {
            i = R.drawable.shape_corner_8dp_tr_tl_lib_gray100;
        }
        scrollView.setBackgroundResource(i);
        CommonPopupView Q2 = Q2();
        if (Q2 != null) {
            Q2.setIsContentViewNeedBackground(false);
        }
        String m = m();
        if (m != null && !wq7.A(m)) {
            h3().c.setText(m());
        }
    }

    @Override // com.snaptube.premium.views.PopupFragment
    public boolean M2() {
        return false;
    }

    public final void f3() {
        h3().b.setTranslationY(0.0f);
        xm3.a(getActivity());
        dismiss();
    }

    public final boolean g3() {
        Fragment fragment;
        FragmentManager supportFragmentManager;
        FragmentManager supportFragmentManager2;
        FragmentActivity activity = getActivity();
        if (activity != null && (supportFragmentManager2 = activity.getSupportFragmentManager()) != null) {
            fragment = supportFragmentManager2.findFragmentByTag("SocialGuideFragment");
        } else {
            fragment = null;
        }
        if (fragment != null) {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null && (supportFragmentManager = activity2.getSupportFragmentManager()) != null) {
                supportFragmentManager.popBackStack();
                return true;
            }
            return true;
        }
        return false;
    }

    public final rs2 h3() {
        return (rs2) this.q.getValue();
    }

    public final kd8 i3() {
        return (kd8) this.t.getValue();
    }

    public final String k3() {
        String j3 = j3();
        if (j3 != null) {
            switch (j3.hashCode()) {
                case -991745245:
                    if (j3.equals("youtube")) {
                        return "home_paste_youtube_link";
                    }
                    break;
                case -873713414:
                    if (j3.equals("tiktok")) {
                        return "home_paste_tiktok_link";
                    }
                    break;
                case 28903346:
                    if (j3.equals("instagram")) {
                        return "home_paste_instagram_link";
                    }
                    break;
                case 497130182:
                    if (j3.equals("facebook")) {
                        return "home_paste_facebook_link";
                    }
                    break;
            }
        }
        return "";
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Window window;
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(32);
        }
        super.onCreate(bundle);
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        ScrollView b2 = h3().b();
        cr3.e(b2, "binding.root");
        return b2;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        Window window;
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(50);
        }
        super.onDestroy();
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        h3().c.removeTextChangedListener(this.x);
        super.onDestroyView();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.w != 0.0f) {
            ScrollView scrollView = h3().b;
            cr3.e(scrollView, "binding.contentLayout");
            scrollView.postDelayed(new b(), 200L);
        }
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        l3();
        r3();
    }

    public final void s3(String str) {
        TextView textView = h3().h;
        cr3.e(textView, "binding.tvErrorTips");
        textView.setVisibility(8);
        Context context = getContext();
        if (context != null) {
            f3();
            CopyLinkDownloadUtils.e(CopyLinkDownloadUtils.a, str, context, k3(), false, false, 16, null);
        }
    }

    public final void t3(String str) {
        new ReportPropertyBuilder().setEventName("Click").setAction(str).setProperty("position_source", k3()).reportEvent();
    }
}
