package com.snaptube.premium.guide.launch;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.n;
import androidx.recyclerview.widget.BaseViewHolder;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseBinderAdapter;
import com.chad.library.adapter.base.binder.BaseItemBinder;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.snaptube.base.BaseFragment;
import com.snaptube.ktx.view.ViewKt;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.guide.launch.GuideInner3Fragment;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.cr2;
import o.cr3;
import o.i14;
import o.j24;
import o.mt8;
import o.pn2;
import o.sr3;
import o.tu2;
import o.ve6;
import o.vu0;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0004)*+,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0003J\r\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0003R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001cR\u001f\u0010\"\u001a\u00060\u001eR\u00020\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010!R!\u0010(\u001a\b\u0012\u0004\u0012\u00020$0#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0015\u001a\u0004\b&\u0010'¨\u0006-"}, d2 = {"Lcom/snaptube/premium/guide/launch/GuideInner3Fragment;", "Lcom/snaptube/base/BaseFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lo/dd8;", "I2", "(Landroid/view/View;)V", "Q2", "P2", "Lo/cr2;", f.c, "Lo/i14;", "M2", "()Lo/cr2;", "binding", "Lcom/snaptube/premium/guide/launch/LaunchGuideViewModel;", "g", "O2", "()Lcom/snaptube/premium/guide/launch/LaunchGuideViewModel;", "viewModel", "Lcom/snaptube/premium/guide/launch/GuideInner3Fragment$a;", h.a, "L2", "()Lcom/snaptube/premium/guide/launch/GuideInner3Fragment$a;", PubnativeInsightCrashModel.ERROR_ADAPTER, "", "Lcom/snaptube/premium/guide/launch/GuideInner3Fragment$b;", "i", "N2", "()Ljava/util/List;", "dataList", "a", "b", com.snaptube.player_guide.c.a, "d", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nGuideInner3Fragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuideInner3Fragment.kt\ncom/snaptube/premium/guide/launch/GuideInner3Fragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,153:1\n24#2:154\n84#3,6:155\n*S KotlinDebug\n*F\n+ 1 GuideInner3Fragment.kt\ncom/snaptube/premium/guide/launch/GuideInner3Fragment\n*L\n25#1:154\n26#1:155,6\n*E\n"})
/* loaded from: classes4.dex */
public final class GuideInner3Fragment extends BaseFragment {
    public final i14 f = kotlin.b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.guide.launch.GuideInner3Fragment$special$$inlined$viewBinding$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final cr2 invoke() {
            Object invoke = cr2.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
            if (invoke != null) {
                return (cr2) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.snaptube.premium.databinding.FragmentGuideInner3Binding");
        }
    });
    public final i14 g = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(LaunchGuideViewModel.class), new tu2() { // from class: com.snaptube.premium.guide.launch.GuideInner3Fragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final mt8 invoke() {
            mt8 viewModelStore = Fragment.this.requireActivity().getViewModelStore();
            cr3.e(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }, new tu2() { // from class: com.snaptube.premium.guide.launch.GuideInner3Fragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final n.b invoke() {
            n.b defaultViewModelProviderFactory = Fragment.this.requireActivity().getDefaultViewModelProviderFactory();
            cr3.e(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    });
    public final i14 h = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.guide.launch.GuideInner3Fragment$adapter$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final GuideInner3Fragment.a invoke() {
            return new GuideInner3Fragment.a();
        }
    });
    public final i14 i = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.guide.launch.GuideInner3Fragment$dataList$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final List<GuideInner3Fragment.b> invoke() {
            String string = GuideInner3Fragment.this.getString(R.string.youtube);
            cr3.e(string, "getString(com.wandoujia.base.R.string.youtube)");
            GuideInner3Fragment.b bVar = new GuideInner3Fragment.b(R.drawable.ic_youtube_colored, string);
            String string2 = GuideInner3Fragment.this.getString(R.string.tiktok);
            cr3.e(string2, "getString(com.wandoujia.base.R.string.tiktok)");
            GuideInner3Fragment.b bVar2 = new GuideInner3Fragment.b(R.drawable.ic_tiktok_colored, string2);
            String string3 = GuideInner3Fragment.this.getString(R.string.instagram);
            cr3.e(string3, "getString(com.wandoujia.base.R.string.instagram)");
            GuideInner3Fragment.b bVar3 = new GuideInner3Fragment.b(R.drawable.ic_instagram_colored, string3);
            String string4 = GuideInner3Fragment.this.getString(R.string.whatsapp);
            cr3.e(string4, "getString(com.wandoujia.base.R.string.whatsapp)");
            GuideInner3Fragment.b bVar4 = new GuideInner3Fragment.b(R.drawable.ic_wacleaner_colored, string4);
            String string5 = GuideInner3Fragment.this.getString(R.string.facebook);
            cr3.e(string5, "getString(com.wandoujia.base.R.string.facebook)");
            GuideInner3Fragment.b bVar5 = new GuideInner3Fragment.b(R.drawable.ic_facebook_colored, string5);
            String string6 = GuideInner3Fragment.this.getString(R.string.twitter);
            cr3.e(string6, "getString(com.wandoujia.base.R.string.twitter)");
            GuideInner3Fragment.b bVar6 = new GuideInner3Fragment.b(R.drawable.ic_twiiter_colored, string6);
            String string7 = GuideInner3Fragment.this.getString(R.string.pinterest);
            cr3.e(string7, "getString(com.wandoujia.base.R.string.pinterest)");
            GuideInner3Fragment.b bVar7 = new GuideInner3Fragment.b(R.drawable.ic_pinterest_colored, string7);
            String string8 = GuideInner3Fragment.this.getString(R.string.kwai);
            cr3.e(string8, "getString(com.wandoujia.base.R.string.kwai)");
            GuideInner3Fragment.b bVar8 = new GuideInner3Fragment.b(R.drawable.ic_kwai_colored, string8);
            String string9 = GuideInner3Fragment.this.getString(R.string.threads);
            cr3.e(string9, "getString(com.wandoujia.base.R.string.threads)");
            GuideInner3Fragment.b bVar9 = new GuideInner3Fragment.b(R.drawable.ic_thread_colored, string9);
            String string10 = GuideInner3Fragment.this.getString(R.string.snapchat);
            cr3.e(string10, "getString(com.wandoujia.base.R.string.snapchat)");
            GuideInner3Fragment.b bVar10 = new GuideInner3Fragment.b(R.drawable.ic_snapchat_colored, string10);
            String string11 = GuideInner3Fragment.this.getString(R.string.soundcloud);
            cr3.e(string11, "getString(com.wandoujia.base.R.string.soundcloud)");
            GuideInner3Fragment.b bVar11 = new GuideInner3Fragment.b(R.drawable.ic_soundcloud_colored, string11);
            String string12 = GuideInner3Fragment.this.getString(R.string.more);
            cr3.e(string12, "getString(com.wandoujia.base.R.string.more)");
            return vu0.o(bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, bVar9, bVar10, bVar11, new GuideInner3Fragment.b(R.drawable.ic_more_colored, string12));
        }
    });

    /* loaded from: classes4.dex */
    public final class a extends BaseBinderAdapter {
        public a() {
            super(null, 1, null);
            addItemBinder(0, b.class, new c(), null);
        }

        public final void q(List list) {
            cr3.f(list, "dataList");
            getData().clear();
            getData().addAll(list);
            notifyDataSetChanged();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {
        public final int a;
        public final String b;

        public b(int i, String str) {
            cr3.f(str, "title");
            this.a = i;
            this.b = str;
        }

        public final int a() {
            return this.a;
        }

        public final String b() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                return this.a == bVar.a && cr3.a(this.b, bVar.b);
            }
            return false;
        }

        public int hashCode() {
            return (this.a * 31) + this.b.hashCode();
        }

        public String toString() {
            int i = this.a;
            String str = this.b;
            return "Model(drawable=" + i + ", title=" + str + ")";
        }
    }

    /* loaded from: classes4.dex */
    public final class c extends BaseItemBinder {
        public c() {
        }

        @Override // com.chad.library.adapter.base.binder.BaseItemBinder
        /* renamed from: a */
        public void convert(d dVar, b bVar) {
            cr3.f(dVar, "holder");
            cr3.f(bVar, "data");
            dVar.O(bVar);
        }

        @Override // com.chad.library.adapter.base.binder.BaseItemBinder
        /* renamed from: b */
        public d onCreateViewHolder(ViewGroup viewGroup, int i) {
            cr3.f(viewGroup, "parent");
            GuideInner3Fragment guideInner3Fragment = GuideInner3Fragment.this;
            sr3 c = sr3.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            cr3.e(c, "inflate(\n          Layou…          false\n        )");
            return new d(guideInner3Fragment, c);
        }
    }

    /* loaded from: classes4.dex */
    public final class d extends BaseViewHolder {
        public final sr3 a;
        public final /* synthetic */ GuideInner3Fragment b;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public d(@org.jetbrains.annotations.NotNull com.snaptube.premium.guide.launch.GuideInner3Fragment r2, o.sr3 r3) {
            /*
                r1 = this;
                java.lang.String r0 = "binding"
                o.cr3.f(r3, r0)
                r1.b = r2
                android.widget.LinearLayout r2 = r3.b()
                java.lang.String r0 = "binding.root"
                o.cr3.e(r2, r0)
                r1.<init>(r2)
                r1.a = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.guide.launch.GuideInner3Fragment.d.<init>(com.snaptube.premium.guide.launch.GuideInner3Fragment, o.sr3):void");
        }

        public final void O(b bVar) {
            cr3.f(bVar, "data");
            sr3 sr3Var = this.a;
            sr3Var.b.setImageResource(bVar.a());
            sr3Var.c.setText(bVar.b());
        }
    }

    private final List N2() {
        return (List) this.i.getValue();
    }

    private final LaunchGuideViewModel O2() {
        return (LaunchGuideViewModel) this.g.getValue();
    }

    @Override // com.snaptube.base.BaseFragment
    public void I2(View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.I2(view);
        M2().c.setLayoutManager(new GridLayoutManager(requireContext(), 3));
        M2().c.setAdapter(L2());
        L2().q(N2());
        if (O2().X()) {
            ConstraintLayout constraintLayout = M2().b;
            cr3.e(constraintLayout, "binding.clTitle");
            ViewKt.k(constraintLayout, pn2.a(64.0f));
            RecyclerView recyclerView = M2().c;
            cr3.e(recyclerView, "binding.rvList");
            ViewKt.k(recyclerView, pn2.a(16.0f));
        }
    }

    public final a L2() {
        return (a) this.h.getValue();
    }

    public final cr2 M2() {
        return (cr2) this.f.getValue();
    }

    public final void P2() {
        M2().d.setText("");
        M2().f.setText("");
        M2().g.setText("");
        M2().e.setText("");
    }

    public final void Q2() {
        LaunchGuideAnimHelper launchGuideAnimHelper = LaunchGuideAnimHelper.a;
        j24 K2 = K2();
        RecyclerView recyclerView = M2().c;
        cr3.e(recyclerView, "binding.rvList");
        launchGuideAnimHelper.e(K2, recyclerView, O2().S());
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        LinearLayout b2 = M2().b();
        cr3.e(b2, "binding.root");
        return b2;
    }
}
