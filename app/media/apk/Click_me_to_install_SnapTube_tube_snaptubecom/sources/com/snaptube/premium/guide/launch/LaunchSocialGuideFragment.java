package com.snaptube.premium.guide.launch;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.plugin.extension.chooseformat.view.PopupFragment;
import com.snaptube.premium.guide.launch.LaunchSocialGuideFragment;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.navigator.LaunchFlag;
import com.snaptube.premium.navigator.STNavigator;
import com.snaptube.premium.views.CommonPopupView;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.dd3;
import o.dd8;
import o.hr2;
import o.i14;
import o.nf1;
import o.o24;
import o.tu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000Y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0007*\u0001'\u0018\u0000 +2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/snaptube/premium/guide/launch/LaunchSocialGuideFragment;", "Lcom/snaptube/plugin/extension/chooseformat/view/PopupFragment;", "<init>", "()V", "Lo/dd8;", "initViews", "X2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lo/o24;", "B2", "()Lo/o24;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "G2", "()I", "onStart", "Y2", "", "action", "W2", "(Ljava/lang/String;)V", "Lo/hr2;", "l", "Lo/i14;", "T2", "()Lo/hr2;", "binding", "com/snaptube/premium/guide/launch/LaunchSocialGuideFragment$b", "m", "Lcom/snaptube/premium/guide/launch/LaunchSocialGuideFragment$b;", "viewModel", "n", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nLaunchSocialGuideFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LaunchSocialGuideFragment.kt\ncom/snaptube/premium/guide/launch/LaunchSocialGuideFragment\n+ 2 Any.kt\ncom/snaptube/ktx/AnyKt\n*L\n1#1,145:1\n8#2:146\n*S KotlinDebug\n*F\n+ 1 LaunchSocialGuideFragment.kt\ncom/snaptube/premium/guide/launch/LaunchSocialGuideFragment\n*L\n116#1:146\n*E\n"})
/* loaded from: classes4.dex */
public final class LaunchSocialGuideFragment extends PopupFragment {
    public static final a n = new a(null);
    public final i14 l = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.guide.launch.LaunchSocialGuideFragment$binding$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final hr2 invoke() {
            return hr2.c(LayoutInflater.from(LaunchSocialGuideFragment.this.getContext()));
        }
    });
    public final b m = new b();

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends o24 {
    }

    public static final void U2(LaunchSocialGuideFragment launchSocialGuideFragment, View view) {
        cr3.f(launchSocialGuideFragment, "this$0");
        launchSocialGuideFragment.Y2();
        launchSocialGuideFragment.dismiss();
        launchSocialGuideFragment.W2("external_download_guide_popup_try");
    }

    public static final void V2(LaunchSocialGuideFragment launchSocialGuideFragment, View view) {
        cr3.f(launchSocialGuideFragment, "this$0");
        launchSocialGuideFragment.dismiss();
        launchSocialGuideFragment.W2("external_download_guide_popup_close");
    }

    private final void X2() {
        new ReportPropertyBuilder().setEventName("Exposure").setAction("external_download_guide_popup").reportEvent();
    }

    private final void initViews() {
        T2().f.setOnClickListener(new View.OnClickListener() { // from class: o.o04
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LaunchSocialGuideFragment.U2(LaunchSocialGuideFragment.this, view);
            }
        });
        T2().e.setOnClickListener(new View.OnClickListener() { // from class: o.p04
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LaunchSocialGuideFragment.V2(LaunchSocialGuideFragment.this, view);
            }
        });
    }

    @Override // com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment
    public o24 B2() {
        return this.m;
    }

    @Override // com.snaptube.plugin.extension.chooseformat.view.PopupFragment
    public int G2() {
        return 0;
    }

    public final hr2 T2() {
        return (hr2) this.l.getValue();
    }

    public final void W2(String str) {
        new ReportPropertyBuilder().setEventName("Click").setAction(str).reportEvent();
    }

    public final void Y2() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            dd3.a.a(STNavigator.a, activity, "/search_home", null, LaunchFlag.SINGLE_TASK, 4, null);
            LinkedList linkedList = new LinkedList();
            linkedList.addAll(activity.getSupportFragmentManager().getFragments());
            while (!linkedList.isEmpty()) {
                Fragment fragment = (Fragment) linkedList.pop();
                if (fragment instanceof com.snaptube.premium.home.a) {
                    Bundle bundle = new Bundle();
                    bundle.putString("position_source", "external_download_guide_popup");
                    dd8 dd8Var = dd8.a;
                    ((com.snaptube.premium.home.a) fragment).p1("/download/more", bundle);
                    return;
                }
                List<Fragment> fragments = fragment.getChildFragmentManager().getFragments();
                cr3.e(fragments, "fragment.childFragmentManager.fragments");
                linkedList.addAll(0, fragments);
            }
        }
    }

    @Override // com.snaptube.plugin.extension.chooseformat.view.PopupFragment, com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        CommonPopupView H2 = H2();
        if (H2 != null) {
            H2.setIsContentViewNeedBackground(false);
        }
    }

    @Override // com.snaptube.plugin.extension.chooseformat.view.PopupFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        FrameLayout b2 = T2().b();
        cr3.e(b2, "binding.root");
        return b2;
    }

    @Override // com.snaptube.plugin.extension.chooseformat.view.PopupFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        X2();
    }

    @Override // com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        initViews();
    }
}
