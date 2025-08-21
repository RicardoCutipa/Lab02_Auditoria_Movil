package com.dayuwuxian.clean.ui.photo;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.n;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.base.BaseFragment;
import com.dayuwuxian.clean.bean.PhotoHeader;
import com.dayuwuxian.clean.bean.PhotoInfo;
import com.dayuwuxian.clean.bean.PhotoItemData;
import com.dayuwuxian.clean.photo.dao.PhotoInfoRepository;
import com.dayuwuxian.clean.photo.dao.SCCleanDatabase;
import com.dayuwuxian.clean.ui.photo.TransferPhotoFragment;
import com.dayuwuxian.clean.ui.widget.StickyLayout;
import com.dayuwuxian.clean.util.AppUtil;
import com.dayuwuxian.clean.viewmodel.PhotoScanViewModel;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.player_guide.f;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.ca8;
import o.cq5;
import o.cr3;
import o.dd8;
import o.dr3;
import o.es2;
import o.ex3;
import o.fr2;
import o.hj1;
import o.hz4;
import o.io7;
import o.j24;
import o.jk1;
import o.jo2;
import o.k24;
import o.mo2;
import o.mt8;
import o.nc0;
import o.op5;
import o.or3;
import o.r92;
import o.to7;
import o.tu2;
import o.uo7;
import o.ve6;
import o.vu2;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0002%/\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001c\u001a\u00020\r8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000fR\u0016\u0010\u001f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\"\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020!0 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0017\u0010.\u001a\u00020)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0011\u00106\u001a\u0002038F¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00067"}, d2 = {"Lcom/dayuwuxian/clean/ui/photo/TransferPhotoFragment;", "Lcom/dayuwuxian/clean/base/BaseFragment;", "Lo/es2;", "<init>", "()V", "Lcom/dayuwuxian/clean/ui/widget/StickyLayout;", TtmlNode.TAG_LAYOUT, "Lo/dd8;", "g3", "(Lcom/dayuwuxian/clean/ui/widget/StickyLayout;)V", "", "onBackPressed", "()Z", "", "H2", "()I", "Landroidx/appcompat/widget/Toolbar;", "K2", "()Landroidx/appcompat/widget/Toolbar;", "T2", "V2", "W2", "binding", "h3", "(Lo/es2;)V", f.c, "I", "e3", "SPAN_COUNT", "g", "Z", "canNavigation", "Lkotlin/Pair;", "", h.a, "Lkotlin/Pair;", "checkInfo", "com/dayuwuxian/clean/ui/photo/TransferPhotoFragment$c", "i", "Lcom/dayuwuxian/clean/ui/photo/TransferPhotoFragment$c;", "photoCallback", "Lo/op5;", "j", "Lo/op5;", "d3", "()Lo/op5;", PubnativeInsightCrashModel.ERROR_ADAPTER, "com/dayuwuxian/clean/ui/photo/TransferPhotoFragment$a", CampaignEx.JSON_KEY_AD_K, "Lcom/dayuwuxian/clean/ui/photo/TransferPhotoFragment$a;", "callback", "Lcom/dayuwuxian/clean/viewmodel/PhotoScanViewModel;", "f3", "()Lcom/dayuwuxian/clean/viewmodel/PhotoScanViewModel;", "viewModel", "clean_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nTransferPhotoFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransferPhotoFragment.kt\ncom/dayuwuxian/clean/ui/photo/TransferPhotoFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 ExtensionUtil.kt\ncom/dayuwuxian/clean/util/ExtensionUtilKt\n*L\n1#1,222:1\n86#2,4:223\n33#3,10:227\n33#3,10:237\n*S KotlinDebug\n*F\n+ 1 TransferPhotoFragment.kt\ncom/dayuwuxian/clean/ui/photo/TransferPhotoFragment\n*L\n46#1:223,4\n145#1:227,10\n158#1:237,10\n*E\n"})
/* loaded from: classes2.dex */
public final class TransferPhotoFragment extends BaseFragment<es2> {
    public final int f = 3;
    public boolean g = true;
    public Pair h = ca8.a(0, 0L);
    public final c i;
    public final op5 j;
    public final a k;

    /* loaded from: classes2.dex */
    public static final class a implements or3 {
        public a() {
        }

        @Override // o.or3
        public boolean a(int i) {
            if (TransferPhotoFragment.this.d3().getItemViewType(i) == op5.e.a()) {
                return true;
            }
            return false;
        }

        @Override // o.or3
        public void c() {
            TransferPhotoFragment.Z2(TransferPhotoFragment.this).z.n0();
        }

        @Override // o.or3
        public int d(int i) {
            return TransferPhotoFragment.this.d3().q(i);
        }

        @Override // o.or3
        public void e(RecyclerView.a0 a0Var, int i) {
            cr3.f(a0Var, "holder");
            TransferPhotoFragment.this.d3().bindViewHolder(a0Var, i);
        }

        @Override // o.or3
        public RecyclerView.a0 f(ViewGroup viewGroup, int i) {
            cr3.f(viewGroup, "parent");
            RecyclerView.a0 createViewHolder = TransferPhotoFragment.this.d3().createViewHolder(viewGroup, i);
            cr3.e(createViewHolder, "adapter.createViewHolder(parent, viewType)");
            return createViewHolder;
        }

        @Override // o.or3
        public void g(RecyclerView.i iVar) {
            cr3.f(iVar, "observer");
            TransferPhotoFragment.this.d3().registerAdapterDataObserver(iVar);
        }

        @Override // o.or3
        public int getItemViewType(int i) {
            return TransferPhotoFragment.this.d3().getItemViewType(i);
        }

        @Override // o.or3
        public int h(int i) {
            return TransferPhotoFragment.this.d3().r(i);
        }
    }

    /* loaded from: classes2.dex */
    public static final class b extends GridLayoutManager.c {
        public b() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int getSpanSize(int i) {
            Object obj;
            PhotoItemData photoItemData = (PhotoItemData) TransferPhotoFragment.this.d3().i().get(i);
            if (photoItemData != null) {
                obj = photoItemData.getData();
            } else {
                obj = null;
            }
            if (obj instanceof PhotoHeader) {
                return TransferPhotoFragment.this.e3();
            }
            return 1;
        }
    }

    /* loaded from: classes2.dex */
    public static final class c implements op5.b {
        public c() {
        }

        @Override // o.op5.b
        public void a(int i, PhotoInfo photoInfo) {
            cr3.f(photoInfo, "photoInfo");
            TransferPhotoFragment.this.f3().K0(photoInfo, !photoInfo.isChecked());
        }

        @Override // o.op5.b
        public void b(int i, PhotoInfo photoInfo) {
            cr3.f(photoInfo, "photoInfo");
        }

        @Override // o.op5.b
        public void c(int i, PhotoHeader photoHeader) {
            cr3.f(photoHeader, "photoHeader");
        }
    }

    /* loaded from: classes2.dex */
    public static final class d implements jo2 {
        public d() {
        }

        @Override // o.jo2
        /* renamed from: a */
        public final Object emit(List list, Continuation continuation) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(new PhotoItemData((PhotoInfo) it2.next()));
            }
            if (list.isEmpty()) {
                TransferPhotoFragment.this.onBackPressed();
            }
            Toolbar K2 = TransferPhotoFragment.this.K2();
            if (K2 != null) {
                K2.setTitle(TransferPhotoFragment.this.getString(R$string.selected_tips, String.valueOf(list.size())));
            }
            TransferPhotoFragment.this.d3().k(arrayList);
            return dd8.a;
        }
    }

    /* loaded from: classes2.dex */
    public static final class e implements jo2 {
        public e() {
        }

        @Override // o.jo2
        /* renamed from: a */
        public final Object emit(Pair pair, Continuation continuation) {
            boolean z;
            TransferPhotoFragment.this.h = pair;
            boolean z2 = true;
            TransferPhotoFragment.Z2(TransferPhotoFragment.this).y.setText(TransferPhotoFragment.this.getString(R$string.delete_count, AppUtil.m(new BigDecimal(((Number) pair.getSecond()).longValue()))));
            View view = TransferPhotoFragment.Z2(TransferPhotoFragment.this).F;
            if (((Number) pair.getSecond()).longValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            view.setEnabled(z);
            TextView textView = TransferPhotoFragment.Z2(TransferPhotoFragment.this).y;
            if (((Number) pair.getSecond()).longValue() <= 0) {
                z2 = false;
            }
            textView.setEnabled(z2);
            return dd8.a;
        }
    }

    public TransferPhotoFragment() {
        c cVar = new c();
        this.i = cVar;
        this.j = new op5(cVar);
        this.k = new a();
    }

    public static final /* synthetic */ es2 Z2(TransferPhotoFragment transferPhotoFragment) {
        return (es2) transferPhotoFragment.G2();
    }

    private final void g3(StickyLayout stickyLayout) {
        stickyLayout.setAdapter(this.j);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), this.f);
        gridLayoutManager.setSpanSizeLookup(new b());
        stickyLayout.setLayoutManager(gridLayoutManager);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            boolean e2 = r92.e(activity);
            stickyLayout.m0(new uo7(stickyLayout.getStickContainer(), this.k, 0, 4, null));
            int b2 = jk1.b(activity, 4);
            stickyLayout.getRecyclerView().addItemDecoration(new to7(b2, b2, this.f, e2, this.k));
        }
    }

    public static final void i3(es2 es2Var, final TransferPhotoFragment transferPhotoFragment, View view) {
        cr3.f(es2Var, "$binding");
        cr3.f(transferPhotoFragment, "this$0");
        es2Var.y.setOnClickListener(new View.OnClickListener() { // from class: o.t78
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TransferPhotoFragment.j3(TransferPhotoFragment.this, view2);
            }
        });
    }

    public static final void j3(final TransferPhotoFragment transferPhotoFragment, View view) {
        cr3.f(transferPhotoFragment, "this$0");
        cq5.t(transferPhotoFragment.f3().x0(), transferPhotoFragment.f3().w0(), transferPhotoFragment.h);
        PhotoDetailActionKt.m(transferPhotoFragment, transferPhotoFragment.f3().x0(), transferPhotoFragment.h, transferPhotoFragment.f3(), new TransferPhotoFragment$initView$1$1$1(transferPhotoFragment.f3()), new TransferPhotoFragment$initView$1$1$2(transferPhotoFragment.f3()), new tu2() { // from class: com.dayuwuxian.clean.ui.photo.TransferPhotoFragment$initView$1$1$3

            @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
            @DebugMetadata(c = "com.dayuwuxian.clean.ui.photo.TransferPhotoFragment$initView$1$1$3$1", f = "TransferPhotoFragment.kt", i = {}, l = {PsExtractor.PRIVATE_STREAM_1}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.dayuwuxian.clean.ui.photo.TransferPhotoFragment$initView$1$1$3$1  reason: invalid class name */
            /* loaded from: classes2.dex */
            public static final class AnonymousClass1 extends SuspendLambda implements vu2 {
                int label;
                final /* synthetic */ TransferPhotoFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(TransferPhotoFragment transferPhotoFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(1, continuation);
                    this.this$0 = transferPhotoFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<dd8> create(@NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object f = dr3.f();
                    int i = this.label;
                    boolean z = true;
                    if (i != 0) {
                        if (i == 1) {
                            c.b(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        c.b(obj);
                        hz4 H0 = this.this$0.f3().H0();
                        this.label = 1;
                        obj = mo2.x(H0, this);
                        if (obj == f) {
                            return f;
                        }
                    }
                    Collection collection = (Collection) obj;
                    if (collection != null && !collection.isEmpty()) {
                        z = false;
                    }
                    return nc0.a(z);
                }

                @Override // o.vu2
                @Nullable
                public final Object invoke(@Nullable Continuation<? super Boolean> continuation) {
                    return ((AnonymousClass1) create(continuation)).invokeSuspend(dd8.a);
                }
            }

            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m39invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m39invoke() {
                boolean z;
                z = TransferPhotoFragment.this.g;
                TransferPhotoFragment transferPhotoFragment2 = TransferPhotoFragment.this;
                PhotoDetailActionKt.j(z, transferPhotoFragment2, new AnonymousClass1(transferPhotoFragment2, null));
            }
        }, new vu2() { // from class: com.dayuwuxian.clean.ui.photo.TransferPhotoFragment$initView$1$1$4
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return dd8.a;
            }

            public final void invoke(boolean z) {
                TransferPhotoFragment.this.g = z;
            }
        });
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public int H2() {
        return R$layout.fragment_scan_photo_detail;
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public Toolbar K2() {
        return ((es2) G2()).E;
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public void T2() {
        super.T2();
        cq5.u(f3().x0(), f3().w0());
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public void V2() {
        super.V2();
        f3().V0();
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public void W2() {
        Lifecycle.State state = Lifecycle.State.STARTED;
        j24 viewLifecycleOwner = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
        zd0.d(k24.a(viewLifecycleOwner), null, null, new TransferPhotoFragment$subscribeViewModel$$inlined$launchAndRepeatWithViewLifecycle$default$1(this, state, null, this), 3, null);
        j24 viewLifecycleOwner2 = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner2, "viewLifecycleOwner");
        zd0.d(k24.a(viewLifecycleOwner2), null, null, new TransferPhotoFragment$subscribeViewModel$$inlined$launchAndRepeatWithViewLifecycle$default$2(this, state, null, this), 3, null);
    }

    public final op5 d3() {
        return this.j;
    }

    public final int e3() {
        return this.f;
    }

    public final PhotoScanViewModel f3() {
        tu2 tu2Var = new tu2() { // from class: com.dayuwuxian.clean.ui.photo.TransferPhotoFragment$viewModel$1
            @Override // o.tu2
            @NotNull
            public final n.b invoke() {
                PhotoScanViewModel.Companion companion = PhotoScanViewModel.C;
                SCCleanDatabase.a aVar = SCCleanDatabase.a;
                Context appContext = GlobalConfig.getAppContext();
                cr3.e(appContext, "getAppContext()");
                PhotoInfoRepository photoInfoRepository = new PhotoInfoRepository(aVar.b(appContext).k());
                Context appContext2 = GlobalConfig.getAppContext();
                cr3.e(appContext2, "getAppContext()");
                return companion.c(photoInfoRepository, new hj1(appContext2));
            }
        };
        ex3 b2 = ve6.b(PhotoScanViewModel.class);
        tu2 tu2Var2 = new tu2() { // from class: com.dayuwuxian.clean.ui.photo.TransferPhotoFragment$special$$inlined$activityViewModels$1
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
        };
        if (tu2Var == null) {
            tu2Var = new tu2() { // from class: com.dayuwuxian.clean.ui.photo.TransferPhotoFragment$special$$inlined$activityViewModels$2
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
            };
        }
        return (PhotoScanViewModel) FragmentViewModelLazyKt.createViewModelLazy(this, b2, tu2Var2, tu2Var).getValue();
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    /* renamed from: h3 */
    public void P2(final es2 es2Var) {
        cr3.f(es2Var, "binding");
        es2Var.E.setTitle(getString(R$string.photo_screenshots));
        View q = es2Var.q();
        cr3.e(q, "binding.root");
        io7.f(q, true, true, false, 4, null);
        StickyLayout stickyLayout = es2Var.z;
        cr3.e(stickyLayout, "binding.detailList");
        g3(stickyLayout);
        es2Var.y.setOnClickListener(new View.OnClickListener() { // from class: o.s78
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TransferPhotoFragment.i3(es2.this, this, view);
            }
        });
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public boolean onBackPressed() {
        boolean z;
        if (!this.g) {
            return true;
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            z = arguments.getBoolean("is_back_to_business_home");
        } else {
            z = false;
        }
        if (!z) {
            return fr2.a(this).O();
        }
        if (!this.g) {
            return false;
        }
        return super.onBackPressed();
    }
}
