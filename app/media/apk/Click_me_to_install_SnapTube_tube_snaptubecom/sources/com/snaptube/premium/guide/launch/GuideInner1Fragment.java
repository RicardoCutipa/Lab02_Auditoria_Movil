package com.snaptube.premium.guide.launch;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.n;
import androidx.recyclerview.widget.BaseViewHolder;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chad.library.adapter.base.BaseBinderAdapter;
import com.chad.library.adapter.base.binder.BaseItemBinder;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.snaptube.base.BaseFragment;
import com.snaptube.ktx.view.ViewKt;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.guide.launch.GuideInner1Fragment;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.ar2;
import o.cr3;
import o.i14;
import o.mt8;
import o.pn2;
import o.rr3;
import o.tu2;
import o.ve6;
import o.vu0;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0004'()*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010 \u001a\u00060\u001cR\u00020\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\u001fR!\u0010&\u001a\b\u0012\u0004\u0012\u00020\"0!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0013\u001a\u0004\b$\u0010%¨\u0006+"}, d2 = {"Lcom/snaptube/premium/guide/launch/GuideInner1Fragment;", "Lcom/snaptube/base/BaseFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lo/dd8;", "I2", "(Landroid/view/View;)V", "Lo/ar2;", f.c, "Lo/i14;", "M2", "()Lo/ar2;", "binding", "Lcom/snaptube/premium/guide/launch/LaunchGuideViewModel;", "g", "O2", "()Lcom/snaptube/premium/guide/launch/LaunchGuideViewModel;", "viewModel", "Lcom/snaptube/premium/guide/launch/GuideInner1Fragment$a;", h.a, "L2", "()Lcom/snaptube/premium/guide/launch/GuideInner1Fragment$a;", PubnativeInsightCrashModel.ERROR_ADAPTER, "", "Lcom/snaptube/premium/guide/launch/GuideInner1Fragment$b;", "i", "N2", "()Ljava/util/List;", "dataList", "a", "b", com.snaptube.player_guide.c.a, "d", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nGuideInner1Fragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuideInner1Fragment.kt\ncom/snaptube/premium/guide/launch/GuideInner1Fragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,129:1\n24#2:130\n84#3,6:131\n*S KotlinDebug\n*F\n+ 1 GuideInner1Fragment.kt\ncom/snaptube/premium/guide/launch/GuideInner1Fragment\n*L\n26#1:130\n27#1:131,6\n*E\n"})
/* loaded from: classes4.dex */
public final class GuideInner1Fragment extends BaseFragment {
    public final i14 f = kotlin.b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.guide.launch.GuideInner1Fragment$special$$inlined$viewBinding$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final ar2 invoke() {
            Object invoke = ar2.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
            if (invoke != null) {
                return (ar2) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.snaptube.premium.databinding.FragmentGuideInner1Binding");
        }
    });
    public final i14 g = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(LaunchGuideViewModel.class), new tu2() { // from class: com.snaptube.premium.guide.launch.GuideInner1Fragment$special$$inlined$activityViewModels$default$1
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
    }, new tu2() { // from class: com.snaptube.premium.guide.launch.GuideInner1Fragment$special$$inlined$activityViewModels$default$2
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
    public final i14 h = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.guide.launch.GuideInner1Fragment$adapter$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final GuideInner1Fragment.a invoke() {
            return new GuideInner1Fragment.a();
        }
    });
    public final i14 i = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.guide.launch.GuideInner1Fragment$dataList$2
        @Override // o.tu2
        @NotNull
        public final List<GuideInner1Fragment.b> invoke() {
            return vu0.o(new GuideInner1Fragment.b(R.drawable.ic_guide1_item_1, "Space song", "5.2MB/s", 77), new GuideInner1Fragment.b(R.drawable.ic_guide1_item_2, "PARÓDIA | MALVADA - ZÉ FELIPE", "3.1MB/s", 63), new GuideInner1Fragment.b(R.drawable.ic_guide1_item_3, "Eu Navegarei", "3.6MB/s", 25), new GuideInner1Fragment.b(R.drawable.ic_guide1_item_4, "Sendo assim / Muito estranho (Cuida bem de mim)", "2.3MB/s", 69), new GuideInner1Fragment.b(R.drawable.ic_guide1_item_5, "Ready for Love", "6.2MB/s", 50));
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
        public final String c;
        public final int d;

        public b(int i, String str, String str2, int i2) {
            cr3.f(str, "title");
            cr3.f(str2, "speedStr");
            this.a = i;
            this.b = str;
            this.c = str2;
            this.d = i2;
        }

        public final int a() {
            return this.a;
        }

        public final int b() {
            return this.d;
        }

        public final String c() {
            return this.c;
        }

        public final String d() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                return this.a == bVar.a && cr3.a(this.b, bVar.b) && cr3.a(this.c, bVar.c) && this.d == bVar.d;
            }
            return false;
        }

        public int hashCode() {
            return (((((this.a * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d;
        }

        public String toString() {
            int i = this.a;
            String str = this.b;
            String str2 = this.c;
            int i2 = this.d;
            return "Model(drawable=" + i + ", title=" + str + ", speedStr=" + str2 + ", progress=" + i2 + ")";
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
            GuideInner1Fragment guideInner1Fragment = GuideInner1Fragment.this;
            rr3 c = rr3.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            cr3.e(c, "inflate(\n          Layou…          false\n        )");
            return new d(guideInner1Fragment, c);
        }
    }

    /* loaded from: classes4.dex */
    public final class d extends BaseViewHolder {
        public final rr3 a;
        public final /* synthetic */ GuideInner1Fragment b;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public d(@org.jetbrains.annotations.NotNull com.snaptube.premium.guide.launch.GuideInner1Fragment r2, o.rr3 r3) {
            /*
                r1 = this;
                java.lang.String r0 = "binding"
                o.cr3.f(r3, r0)
                r1.b = r2
                androidx.constraintlayout.widget.ConstraintLayout r2 = r3.b()
                java.lang.String r0 = "binding.root"
                o.cr3.e(r2, r0)
                r1.<init>(r2)
                r1.a = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.guide.launch.GuideInner1Fragment.d.<init>(com.snaptube.premium.guide.launch.GuideInner1Fragment, o.rr3):void");
        }

        public final void O(b bVar) {
            cr3.f(bVar, "data");
            rr3 rr3Var = this.a;
            rr3Var.c.setImageResource(bVar.a());
            rr3Var.f.setText(bVar.d());
            rr3Var.e.setText(bVar.c());
            rr3Var.b.setProgress(bVar.b());
            TextView textView = rr3Var.d;
            int b = bVar.b();
            textView.setText(b + "%");
        }
    }

    private final LaunchGuideViewModel O2() {
        return (LaunchGuideViewModel) this.g.getValue();
    }

    @Override // com.snaptube.base.BaseFragment
    public void I2(View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.I2(view);
        M2().b.setLayoutManager(new LinearLayoutManager(requireContext()));
        M2().b.setAdapter(L2());
        L2().q(N2());
        if (O2().X()) {
            TextView textView = M2().c;
            cr3.e(textView, "binding.tvTitle");
            ViewKt.k(textView, pn2.a(60.0f));
        }
    }

    public final a L2() {
        return (a) this.h.getValue();
    }

    public final ar2 M2() {
        return (ar2) this.f.getValue();
    }

    public final List N2() {
        return (List) this.i.getValue();
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        LinearLayout b2 = M2().b();
        cr3.e(b2, "binding.root");
        return b2;
    }
}
