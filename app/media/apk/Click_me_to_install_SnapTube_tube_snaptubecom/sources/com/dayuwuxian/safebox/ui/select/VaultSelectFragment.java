package com.dayuwuxian.safebox.ui.select;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.dayuwuxian.safebox.bean.MediaFile;
import com.dayuwuxian.safebox.bean.MediaType;
import com.dayuwuxian.safebox.ui.select.VaultSelectFragment;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.base.BaseFragment;
import com.snaptube.base.ktx.ObservableKt;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.base.ui.R$anim;
import com.snaptube.premium.view.rebacktop.FastScrollGridLayoutManager;
import com.snaptube.premium.view.rebacktop.FastScrollLinearLayoutManager;
import com.snaptube.premium.view.rebacktop.ReBackUpHelper;
import com.snaptube.ui.library.R$drawable;
import com.trello.rxlifecycle.android.FragmentEvent;
import com.wandoujia.base.R$plurals;
import com.wandoujia.base.R$string;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.base.view.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.c61;
import o.cl8;
import o.cr3;
import o.dd8;
import o.do7;
import o.dr3;
import o.ef5;
import o.fk8;
import o.fy4;
import o.i14;
import o.io7;
import o.j24;
import o.jk1;
import o.jv2;
import o.k24;
import o.km7;
import o.nf1;
import o.qk8;
import o.tu2;
import o.vu0;
import o.vu2;
import o.wz2;
import o.x94;
import o.xs2;
import o.yh;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 H2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001IB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0005J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0005J+\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020'0\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010%R\u0016\u0010.\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010)R\u0016\u00101\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u001b\u00107\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u001d\u0010D\u001a\u0004\u0018\u00010@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u00104\u001a\u0004\bB\u0010CR\u0014\u0010G\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006J"}, d2 = {"Lcom/dayuwuxian/safebox/ui/select/VaultSelectFragment;", "Lcom/snaptube/base/BaseFragment;", "Lo/km7$b;", "Lo/ef5;", "<init>", "()V", "Lo/dd8;", "f3", "g3", "l3", "n3", "m3", "", "Lcom/dayuwuxian/safebox/bean/MediaFile;", "d3", "()Ljava/util/List;", "q3", "r3", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "I2", "(Landroid/view/View;)V", "Lo/km7;", "S", "()Lo/km7;", "", "onBackPressed", "()Z", f.c, "Ljava/util/List;", "data", "", "g", "I", "type", h.a, "selectedIndexList", "i", "scrollInitPos", "j", "Z", "isExit", "Lo/xs2;", CampaignEx.JSON_KEY_AD_K, "Lo/i14;", "c3", "()Lo/xs2;", "binding", "Lo/cl8;", "l", "Lo/cl8;", PubnativeInsightCrashModel.ERROR_ADAPTER, "Landroidx/recyclerview/widget/LinearLayoutManager;", "m", "Landroidx/recyclerview/widget/LinearLayoutManager;", "smoothLinearLayoutManager", "Lo/fk8;", "n", "e3", "()Lo/fk8;", "vaultModel", o.a, "Lo/km7;", "multiSelector", TtmlNode.TAG_P, "a", "safebox_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nVaultSelectFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VaultSelectFragment.kt\ncom/dayuwuxian/safebox/ui/select/VaultSelectFragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,308:1\n24#2:309\n262#3,2:310\n260#3:317\n1855#4:312\n1856#4:314\n1855#4,2:315\n1855#4,2:318\n1#5:313\n*S KotlinDebug\n*F\n+ 1 VaultSelectFragment.kt\ncom/dayuwuxian/safebox/ui/select/VaultSelectFragment\n*L\n51#1:309\n87#1:310,2\n250#1:317\n169#1:312\n169#1:314\n221#1:315,2\n196#1:318,2\n*E\n"})
/* loaded from: classes2.dex */
public final class VaultSelectFragment extends BaseFragment implements km7.b, ef5 {
    public static final a p = new a(null);
    public boolean j;
    public cl8 l;
    public LinearLayoutManager m;

    /* renamed from: o  reason: collision with root package name */
    public final km7 f119o;
    public List f = vu0.j();
    public int g = MediaType.AUDIO.getId();
    public List h = vu0.j();
    public int i = -1;
    public final i14 k = kotlin.b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.dayuwuxian.safebox.ui.select.VaultSelectFragment$special$$inlined$viewBinding$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final xs2 invoke() {
            Object invoke = xs2.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
            if (invoke != null) {
                return (xs2) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.dayuwuxian.safebox.databinding.FragmentVaultSelectBinding");
        }
    });
    public final i14 n = kotlin.b.b(new tu2() { // from class: com.dayuwuxian.safebox.ui.select.VaultSelectFragment$vaultModel$2
        {
            super(0);
        }

        @Override // o.tu2
        @Nullable
        public final fk8 invoke() {
            Context requireContext = VaultSelectFragment.this.requireContext();
            qk8 qk8Var = requireContext instanceof qk8 ? (qk8) requireContext : null;
            if (qk8Var != null) {
                return qk8Var.A();
            }
            return null;
        }
    });

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public final boolean a(FragmentManager fragmentManager) {
            if (fragmentManager.findFragmentByTag("DownloadedSelectFragment") != null) {
                return true;
            }
            return false;
        }

        public final void b(int i, FragmentManager fragmentManager, List list, List list2, int i2) {
            cr3.f(fragmentManager, "fragmentManager");
            cr3.f(list, "data");
            cr3.f(list2, "selectedIndexList");
            if (a(fragmentManager)) {
                return;
            }
            int i3 = 0;
            FragmentTransaction customAnimations = fragmentManager.beginTransaction().setCustomAnimations(R$anim.fragment_alpha_open_enter, 0, 0, R$anim.fragment_alpha_close_exit);
            VaultSelectFragment vaultSelectFragment = new VaultSelectFragment();
            vaultSelectFragment.g = i;
            vaultSelectFragment.f = list;
            vaultSelectFragment.h = list2;
            if (i2 > 0) {
                i3 = i2 + 1;
            }
            vaultSelectFragment.i = i3;
            dd8 dd8Var = dd8.a;
            customAnimations.add(16908290, vaultSelectFragment, "DownloadedSelectFragment").addToBackStack("DownloadedSelectFragment").commitAllowingStateLoss();
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes2.dex */
    public static final class b implements km7.c {
        public b() {
        }

        @Override // o.km7.c
        public void a() {
            VaultSelectFragment.this.r3();
            if (VaultSelectFragment.this.g != MediaType.IMAGE.getId()) {
                cl8 cl8Var = VaultSelectFragment.this.l;
                if (cl8Var == null) {
                    cr3.w(PubnativeInsightCrashModel.ERROR_ADAPTER);
                    cl8Var = null;
                }
                cl8Var.notifyItemChanged(0);
            }
        }
    }

    public VaultSelectFragment() {
        km7 km7Var = new km7();
        km7Var.setSelectable(true);
        km7Var.d(new b());
        this.f119o = km7Var;
    }

    private final fk8 e3() {
        return (fk8) this.n.getValue();
    }

    private final void f3() {
        LinearLayoutManager fastScrollLinearLayoutManager;
        RecyclerView recyclerView = c3().g;
        cr3.e(recyclerView, "binding.rvList");
        this.l = new cl8(this, this, recyclerView);
        int i = this.g;
        MediaType mediaType = MediaType.IMAGE;
        if (i == mediaType.getId()) {
            fastScrollLinearLayoutManager = new FastScrollGridLayoutManager(getContext(), 3);
        } else {
            fastScrollLinearLayoutManager = new FastScrollLinearLayoutManager(getContext());
        }
        this.m = fastScrollLinearLayoutManager;
        RecyclerView recyclerView2 = c3().g;
        AppCompatImageButton b2 = c3().b.b();
        LinearLayoutManager linearLayoutManager = this.m;
        cl8 cl8Var = null;
        if (linearLayoutManager == null) {
            cr3.w("smoothLinearLayoutManager");
            linearLayoutManager = null;
        }
        ReBackUpHelper.a(recyclerView2, b2, linearLayoutManager, getViewLifecycleOwner());
        if (this.g == mediaType.getId()) {
            c3().g.addItemDecoration(new wz2(3, jk1.b(getContext(), 4), jk1.b(getContext(), 4)));
        }
        c3().g.setHasFixedSize(true);
        RecyclerView recyclerView3 = c3().g;
        cl8 cl8Var2 = this.l;
        if (cl8Var2 == null) {
            cr3.w(PubnativeInsightCrashModel.ERROR_ADAPTER);
            cl8Var2 = null;
        }
        recyclerView3.setAdapter(cl8Var2);
        cl8 cl8Var3 = this.l;
        if (cl8Var3 == null) {
            cr3.w(PubnativeInsightCrashModel.ERROR_ADAPTER);
            cl8Var3 = null;
        }
        cl8Var3.u(this.g, this.f, this.h);
        cl8 cl8Var4 = this.l;
        if (cl8Var4 == null) {
            cr3.w(PubnativeInsightCrashModel.ERROR_ADAPTER);
        } else {
            cl8Var = cl8Var4;
        }
        cl8Var.registerAdapterDataObserver(new RecyclerView.i() { // from class: com.dayuwuxian.safebox.ui.select.VaultSelectFragment$initAdapter$1
            @Override // androidx.recyclerview.widget.RecyclerView.i
            public void f(int i2, int i3) {
                boolean z;
                super.f(i2, i3);
                z = VaultSelectFragment.this.j;
                if (z) {
                    return;
                }
                j24 viewLifecycleOwner = VaultSelectFragment.this.getViewLifecycleOwner();
                cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
                k24.a(viewLifecycleOwner).f(new VaultSelectFragment$initAdapter$1$onItemRangeRemoved$1(VaultSelectFragment.this, null));
                VaultSelectFragment.this.j = true;
            }
        });
    }

    private final void g3() {
        rx.c W = RxBus.d().c(1125).g(B2(FragmentEvent.DESTROY_VIEW)).W(yh.c());
        cr3.e(W, "getInstance()\n      .fil…dSchedulers.mainThread())");
        ObservableKt.i(W, new vu2() { // from class: com.dayuwuxian.safebox.ui.select.VaultSelectFragment$initEvents$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                km7 km7Var;
                km7 km7Var2;
                xs2 c3;
                Object obj = dVar.d;
                if (obj != null) {
                    cl8 cl8Var = null;
                    if (!(obj instanceof Boolean)) {
                        obj = null;
                    }
                    Boolean bool = (Boolean) obj;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        Object obj2 = dVar.e;
                        if (obj2 != null) {
                            if (!(obj2 instanceof List)) {
                                obj2 = null;
                            }
                            List list = (List) obj2;
                            if (list == null || booleanValue || list.isEmpty()) {
                                return;
                            }
                            km7Var = VaultSelectFragment.this.f119o;
                            km7Var.clearSelections();
                            km7Var2 = VaultSelectFragment.this.f119o;
                            km7Var2.setSelectable(false);
                            c3 = VaultSelectFragment.this.c3();
                            RecyclerView recyclerView = c3.g;
                            cr3.e(recyclerView, "binding.rvList");
                            fy4.a(recyclerView, false);
                            cl8 cl8Var2 = VaultSelectFragment.this.l;
                            if (cl8Var2 == null) {
                                cr3.w(PubnativeInsightCrashModel.ERROR_ADAPTER);
                            } else {
                                cl8Var = cl8Var2;
                            }
                            cl8Var.t(list);
                        }
                    }
                }
            }
        });
    }

    public static final void h3(VaultSelectFragment vaultSelectFragment, View view) {
        cr3.f(vaultSelectFragment, "this$0");
        vaultSelectFragment.l3();
    }

    public static final void i3(VaultSelectFragment vaultSelectFragment, View view) {
        cr3.f(vaultSelectFragment, "this$0");
        vaultSelectFragment.n3();
    }

    public static final void j3(VaultSelectFragment vaultSelectFragment, View view) {
        cr3.f(vaultSelectFragment, "this$0");
        FragmentActivity activity = vaultSelectFragment.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public static final void k3(VaultSelectFragment vaultSelectFragment, View view) {
        cr3.f(vaultSelectFragment, "this$0");
        vaultSelectFragment.m3();
    }

    private final void l3() {
        if (getActivity() != null) {
            List<MediaFile> d3 = d3();
            if (d3.isEmpty()) {
                return;
            }
            final ArrayList arrayList = new ArrayList();
            for (MediaFile mediaFile : d3) {
                String h = mediaFile.h();
                if (h != null) {
                    arrayList.add(h);
                }
            }
            fk8 e3 = e3();
            if (e3 != null) {
                e3.a(arrayList, false, new tu2() { // from class: com.dayuwuxian.safebox.ui.select.VaultSelectFragment$onDeleteClick$1$2

                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
                    @DebugMetadata(c = "com.dayuwuxian.safebox.ui.select.VaultSelectFragment$onDeleteClick$1$2$1", f = "VaultSelectFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    /* renamed from: com.dayuwuxian.safebox.ui.select.VaultSelectFragment$onDeleteClick$1$2$1  reason: invalid class name */
                    /* loaded from: classes2.dex */
                    public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
                        final /* synthetic */ ArrayList<String> $pathList;
                        int label;
                        final /* synthetic */ VaultSelectFragment this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(VaultSelectFragment vaultSelectFragment, ArrayList<String> arrayList, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.this$0 = vaultSelectFragment;
                            this.$pathList = arrayList;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @NotNull
                        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                            return new AnonymousClass1(this.this$0, this.$pathList, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @Nullable
                        public final Object invokeSuspend(@NotNull Object obj) {
                            km7 km7Var;
                            km7 km7Var2;
                            xs2 c3;
                            dr3.f();
                            if (this.label == 0) {
                                kotlin.c.b(obj);
                                km7Var = this.this$0.f119o;
                                km7Var.clearSelections();
                                km7Var2 = this.this$0.f119o;
                                km7Var2.setSelectable(false);
                                c3 = this.this$0.c3();
                                RecyclerView recyclerView = c3.g;
                                cr3.e(recyclerView, "binding.rvList");
                                fy4.a(recyclerView, false);
                                cl8 cl8Var = this.this$0.l;
                                if (cl8Var == null) {
                                    cr3.w(PubnativeInsightCrashModel.ERROR_ADAPTER);
                                    cl8Var = null;
                                }
                                cl8Var.t(this.$pathList);
                                return dd8.a;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        @Override // o.jv2
                        @Nullable
                        public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
                            return ((AnonymousClass1) create(c61Var, continuation)).invokeSuspend(dd8.a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // o.tu2
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m44invoke();
                        return dd8.a;
                    }

                    /* renamed from: invoke  reason: collision with other method in class */
                    public final void m44invoke() {
                        j24 viewLifecycleOwner = VaultSelectFragment.this.getViewLifecycleOwner();
                        cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
                        zd0.d(k24.a(viewLifecycleOwner), null, null, new AnonymousClass1(VaultSelectFragment.this, arrayList, null), 3, null);
                    }
                });
            }
        }
    }

    public static final void o3(VaultSelectFragment vaultSelectFragment, DialogInterface dialogInterface, int i) {
        fk8 e3;
        cr3.f(vaultSelectFragment, "this$0");
        dialogInterface.dismiss();
        List<MediaFile> d3 = vaultSelectFragment.d3();
        if (d3.isEmpty()) {
            return;
        }
        x94.a.b(new ArrayList(d3));
        ArrayList arrayList = new ArrayList();
        for (MediaFile mediaFile : d3) {
            String h = mediaFile.h();
            if (h != null) {
                arrayList.add(h);
            }
        }
        Context context = vaultSelectFragment.getContext();
        if (context != null && (e3 = vaultSelectFragment.e3()) != null) {
            e3.o(context, false, arrayList);
        }
    }

    public static final void p3(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }

    @Override // com.snaptube.base.BaseFragment
    public void I2(View view) {
        boolean z;
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.I2(view);
        ConstraintLayout b2 = c3().b();
        cr3.e(b2, "binding.root");
        io7.f(b2, false, true, true, 1, null);
        c3().h.setOnClickListener(new View.OnClickListener() { // from class: o.uk8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VaultSelectFragment.h3(VaultSelectFragment.this, view2);
            }
        });
        c3().j.setOnClickListener(new View.OnClickListener() { // from class: o.vk8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VaultSelectFragment.i3(VaultSelectFragment.this, view2);
            }
        });
        c3().e.setOnClickListener(new View.OnClickListener() { // from class: o.wk8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VaultSelectFragment.j3(VaultSelectFragment.this, view2);
            }
        });
        c3().f.setOnClickListener(new View.OnClickListener() { // from class: o.xk8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VaultSelectFragment.k3(VaultSelectFragment.this, view2);
            }
        });
        ImageView imageView = c3().f;
        cr3.e(imageView, "binding.ivMultiSelect");
        int i = 0;
        if (this.g == MediaType.IMAGE.getId()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            i = 8;
        }
        imageView.setVisibility(i);
        f3();
        g3();
        r3();
        q3();
    }

    @Override // o.km7.b
    public km7 S() {
        return this.f119o;
    }

    public final xs2 c3() {
        return (xs2) this.k.getValue();
    }

    public final List d3() {
        ArrayList arrayList = new ArrayList();
        List<Integer> selectedPositions = this.f119o.getSelectedPositions();
        cr3.e(selectedPositions, "multiSelector.selectedPositions");
        for (Integer num : selectedPositions) {
            cr3.e(num, IntentUtil.POS);
            if (num.intValue() >= 0) {
                int intValue = num.intValue();
                cl8 cl8Var = this.l;
                MediaFile mediaFile = null;
                if (cl8Var == null) {
                    cr3.w(PubnativeInsightCrashModel.ERROR_ADAPTER);
                    cl8Var = null;
                }
                if (intValue < cl8Var.getData().size()) {
                    cl8 cl8Var2 = this.l;
                    if (cl8Var2 == null) {
                        cr3.w(PubnativeInsightCrashModel.ERROR_ADAPTER);
                        cl8Var2 = null;
                    }
                    Object obj = cl8Var2.getData().get(num.intValue());
                    if (obj instanceof MediaFile) {
                        mediaFile = (MediaFile) obj;
                    }
                    if (mediaFile != null) {
                        arrayList.add(mediaFile);
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // o.km7.a
    public void m1() {
        km7.b.a.a(this);
    }

    public final void m3() {
        km7 km7Var = this.f119o;
        if (km7Var.getSelectedPositions().size() < this.f.size()) {
            int size = this.f.size();
            for (int i = 0; i < size; i++) {
                cl8 cl8Var = this.l;
                if (cl8Var == null) {
                    cr3.w(PubnativeInsightCrashModel.ERROR_ADAPTER);
                    cl8Var = null;
                }
                km7Var.setSelected(i, cl8Var.getItemId(i), true);
            }
            return;
        }
        km7Var.clearSelections();
    }

    public final void n3() {
        new c.e(getActivity()).m(R$string.unlock_files).f(R$string.sure_unlock_files).k(R$string.confirm, new DialogInterface.OnClickListener() { // from class: o.yk8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                VaultSelectFragment.o3(VaultSelectFragment.this, dialogInterface, i);
            }
        }).h(R$string.cancel_clean, new DialogInterface.OnClickListener() { // from class: o.zk8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                VaultSelectFragment.p3(dialogInterface, i);
            }
        }).p();
    }

    @Override // o.ef5
    public boolean onBackPressed() {
        getParentFragmentManager().popBackStack();
        return true;
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        c3().b().setPadding(0, do7.b(getContext()), 0, 0);
        ConstraintLayout b2 = c3().b();
        cr3.e(b2, "binding.root");
        return b2;
    }

    @Override // o.km7.a
    public void p() {
        km7.b.a.b(this);
    }

    public final void q3() {
        int i = this.i;
        if (i >= 0) {
            cl8 cl8Var = this.l;
            LinearLayoutManager linearLayoutManager = null;
            if (cl8Var == null) {
                cr3.w(PubnativeInsightCrashModel.ERROR_ADAPTER);
                cl8Var = null;
            }
            if (i < cl8Var.getData().size()) {
                LinearLayoutManager linearLayoutManager2 = this.m;
                if (linearLayoutManager2 == null) {
                    cr3.w("smoothLinearLayoutManager");
                } else {
                    linearLayoutManager = linearLayoutManager2;
                }
                linearLayoutManager.scrollToPositionWithOffset(i, 0);
            }
        }
    }

    public final void r3() {
        int i;
        c3().i.setText(getResources().getQuantityString(R$plurals.selected_items_num, this.f119o.getSelectedPositions().size(), Integer.valueOf(this.f119o.getSelectedPositions().size())));
        List selectedPositions = this.f119o.getSelectedPositions();
        cr3.e(selectedPositions, "multiSelector.selectedPositions");
        boolean z = !selectedPositions.isEmpty();
        c3().h.setEnabled(z);
        c3().j.setEnabled(z);
        ImageView imageView = c3().f;
        cr3.e(imageView, "binding.ivMultiSelect");
        if (imageView.getVisibility() == 0) {
            ImageView imageView2 = c3().f;
            int size = this.f119o.getSelectedPositions().size();
            cl8 cl8Var = this.l;
            if (cl8Var == null) {
                cr3.w(PubnativeInsightCrashModel.ERROR_ADAPTER);
                cl8Var = null;
            }
            if (size == cl8Var.getItemCount()) {
                i = R$drawable.ic_unselect_all;
            } else {
                i = R$drawable.ic_select_all;
            }
            imageView2.setImageResource(i);
        }
    }
}
