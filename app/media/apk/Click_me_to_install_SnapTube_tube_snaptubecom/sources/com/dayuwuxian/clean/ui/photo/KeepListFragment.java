package com.dayuwuxian.clean.ui.photo;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.n;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.base.BaseFragment;
import com.dayuwuxian.clean.bean.PhotoHeader;
import com.dayuwuxian.clean.bean.PhotoInfo;
import com.dayuwuxian.clean.bean.PhotoItemData;
import com.dayuwuxian.clean.photo.dao.PhotoInfoRepository;
import com.dayuwuxian.clean.photo.dao.SCCleanDatabase;
import com.dayuwuxian.clean.ui.photo.KeepListFragment;
import com.dayuwuxian.clean.ui.widget.StickyLayout;
import com.dayuwuxian.clean.util.AppUtil;
import com.dayuwuxian.clean.viewmodel.PhotoScanViewModel;
import com.dywx.design.R$attr;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.player_guide.f;
import com.snaptube.ui.library.R$color;
import com.snaptube.ui.library.R$drawable;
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
import o.io2;
import o.io7;
import o.ir0;
import o.j24;
import o.jk1;
import o.jo2;
import o.k24;
import o.mo2;
import o.mt8;
import o.nc0;
import o.op5;
import o.or3;
import o.qq4;
import o.r92;
import o.ry1;
import o.to7;
import o.tu2;
import o.uo7;
import o.ve6;
import o.vu2;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import snap.clean.boost.fast.security.master.data.GarbageType;
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u00024>\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\tJ\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\u0004J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\nH\u0002¢\u0006\u0004\b#\u0010 J\u0017\u0010&\u001a\u00020\u00072\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'R\u001a\u0010+\u001a\u00020\r8\u0006X\u0086D¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u000fR\u0016\u0010.\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\"\u00103\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u0002000/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0017\u0010=\u001a\u0002088\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0011\u0010E\u001a\u00020B8F¢\u0006\u0006\u001a\u0004\bC\u0010D¨\u0006F"}, d2 = {"Lcom/dayuwuxian/clean/ui/photo/KeepListFragment;", "Lcom/dayuwuxian/clean/base/BaseFragment;", "Lo/es2;", "<init>", "()V", "Landroid/view/Menu;", "menu", "Lo/dd8;", "f3", "(Landroid/view/Menu;)V", "", "onBackPressed", "()Z", "", "H2", "()I", "Landroidx/appcompat/widget/Toolbar;", "K2", "()Landroidx/appcompat/widget/Toolbar;", "T2", "V2", "onPrepareOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "W2", "binding", "k3", "(Lo/es2;)V", "isSelectedAll", "o3", "(Z)V", "m3", "isEmpty", "n3", "Lcom/dayuwuxian/clean/ui/widget/StickyLayout;", TtmlNode.TAG_LAYOUT, "j3", "(Lcom/dayuwuxian/clean/ui/widget/StickyLayout;)V", f.c, "I", "h3", "SPAN_COUNT", "g", "Z", "canNavigation", "Lkotlin/Pair;", "", h.a, "Lkotlin/Pair;", "checkInfo", "com/dayuwuxian/clean/ui/photo/KeepListFragment$photoCallback$1", "i", "Lcom/dayuwuxian/clean/ui/photo/KeepListFragment$photoCallback$1;", "photoCallback", "Lo/op5;", "j", "Lo/op5;", "g3", "()Lo/op5;", PubnativeInsightCrashModel.ERROR_ADAPTER, "com/dayuwuxian/clean/ui/photo/KeepListFragment$a", CampaignEx.JSON_KEY_AD_K, "Lcom/dayuwuxian/clean/ui/photo/KeepListFragment$a;", "callback", "Lcom/dayuwuxian/clean/viewmodel/PhotoScanViewModel;", "i3", "()Lcom/dayuwuxian/clean/viewmodel/PhotoScanViewModel;", "viewModel", "clean_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nKeepListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeepListFragment.kt\ncom/dayuwuxian/clean/ui/photo/KeepListFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 ExtensionUtil.kt\ncom/dayuwuxian/clean/util/ExtensionUtilKt\n*L\n1#1,294:1\n86#2,4:295\n262#3,2:299\n262#3,2:301\n33#4,10:303\n33#4,10:313\n33#4,10:323\n*S KotlinDebug\n*F\n+ 1 KeepListFragment.kt\ncom/dayuwuxian/clean/ui/photo/KeepListFragment\n*L\n55#1:295,4\n210#1:299,2\n211#1:301,2\n216#1:303,10\n226#1:313,10\n232#1:323,10\n*E\n"})
/* loaded from: classes2.dex */
public final class KeepListFragment extends BaseFragment<es2> {
    public final int f = 3;
    public boolean g = true;
    public Pair h = ca8.a(0, 0L);
    public final KeepListFragment$photoCallback$1 i;
    public final op5 j;
    public final a k;

    /* loaded from: classes2.dex */
    public static final class a implements or3 {
        public a() {
        }

        @Override // o.or3
        public boolean a(int i) {
            if (KeepListFragment.this.g3().getItemViewType(i) == op5.e.a()) {
                return true;
            }
            return false;
        }

        @Override // o.or3
        public void c() {
            KeepListFragment.Y2(KeepListFragment.this).z.n0();
        }

        @Override // o.or3
        public int d(int i) {
            return KeepListFragment.this.g3().q(i);
        }

        @Override // o.or3
        public void e(RecyclerView.a0 a0Var, int i) {
            cr3.f(a0Var, "holder");
            KeepListFragment.this.g3().bindViewHolder(a0Var, i);
        }

        @Override // o.or3
        public RecyclerView.a0 f(ViewGroup viewGroup, int i) {
            cr3.f(viewGroup, "parent");
            RecyclerView.a0 createViewHolder = KeepListFragment.this.g3().createViewHolder(viewGroup, i);
            cr3.e(createViewHolder, "adapter.createViewHolder(parent, viewType)");
            return createViewHolder;
        }

        @Override // o.or3
        public void g(RecyclerView.i iVar) {
            cr3.f(iVar, "observer");
            KeepListFragment.this.g3().registerAdapterDataObserver(iVar);
        }

        @Override // o.or3
        public int getItemViewType(int i) {
            return KeepListFragment.this.g3().getItemViewType(i);
        }

        @Override // o.or3
        public int h(int i) {
            return KeepListFragment.this.g3().r(i);
        }
    }

    /* loaded from: classes2.dex */
    public static final class b extends GridLayoutManager.c {
        public b() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int getSpanSize(int i) {
            Object obj;
            PhotoItemData photoItemData = (PhotoItemData) KeepListFragment.this.g3().i().get(i);
            if (photoItemData != null) {
                obj = photoItemData.getData();
            } else {
                obj = null;
            }
            if (obj instanceof PhotoHeader) {
                return KeepListFragment.this.h3();
            }
            return 1;
        }
    }

    /* loaded from: classes2.dex */
    public static final class c implements jo2 {
        public c() {
        }

        @Override // o.jo2
        /* renamed from: a */
        public final Object emit(List list, Continuation continuation) {
            ArrayList arrayList = new ArrayList();
            KeepListFragment.this.n3(list.isEmpty());
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(new PhotoItemData((PhotoInfo) it2.next()));
            }
            KeepListFragment.this.g3().k(arrayList);
            return dd8.a;
        }
    }

    /* loaded from: classes2.dex */
    public static final class d implements jo2 {
        public d() {
        }

        public final Object a(boolean z, Continuation continuation) {
            KeepListFragment.this.o3(z);
            KeepListFragment.this.m3();
            return dd8.a;
        }

        @Override // o.jo2
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return a(((Boolean) obj).booleanValue(), continuation);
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
            KeepListFragment.this.h = pair;
            boolean z2 = true;
            KeepListFragment.Y2(KeepListFragment.this).y.setText(KeepListFragment.this.getString(R$string.delete_count, AppUtil.m(new BigDecimal(((Number) pair.getSecond()).longValue()))));
            View view = KeepListFragment.Y2(KeepListFragment.this).F;
            if (((Number) pair.getSecond()).longValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            view.setEnabled(z);
            TextView textView = KeepListFragment.Y2(KeepListFragment.this).y;
            if (((Number) pair.getSecond()).longValue() <= 0) {
                z2 = false;
            }
            textView.setEnabled(z2);
            return dd8.a;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.dayuwuxian.clean.ui.photo.KeepListFragment$photoCallback$1, o.op5$b] */
    public KeepListFragment() {
        ?? r0 = new op5.b() { // from class: com.dayuwuxian.clean.ui.photo.KeepListFragment$photoCallback$1
            @Override // o.op5.b
            public void a(int i, PhotoInfo photoInfo) {
                cr3.f(photoInfo, "photoInfo");
                KeepListFragment.this.i3().Q0(photoInfo, !photoInfo.isChecked(), false);
            }

            @Override // o.op5.b
            public void b(int i, final PhotoInfo photoInfo) {
                boolean z;
                cr3.f(photoInfo, "photoInfo");
                z = KeepListFragment.this.g;
                if (z) {
                    KeepListFragment keepListFragment = KeepListFragment.this;
                    PhotoScanViewModel i3 = keepListFragment.i3();
                    int i2 = R$id.photo_keep;
                    int i4 = R$id.action_photo_keep_to_photo_preview;
                    final KeepListFragment keepListFragment2 = KeepListFragment.this;
                    PhotoDetailActionKt.k(keepListFragment, i3, photoInfo, i2, i4, new tu2() { // from class: com.dayuwuxian.clean.ui.photo.KeepListFragment$photoCallback$1$onItemClick$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // o.tu2
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m27invoke();
                            return dd8.a;
                        }

                        /* renamed from: invoke  reason: collision with other method in class */
                        public final void m27invoke() {
                            KeepListFragment.this.i3().b1(photoInfo.getUri(), photoInfo.getParentTag());
                        }
                    });
                }
            }

            @Override // o.op5.b
            public void c(int i, PhotoHeader photoHeader) {
                cr3.f(photoHeader, "photoHeader");
            }
        };
        this.i = r0;
        this.j = new op5(r0);
        this.k = new a();
    }

    public static final /* synthetic */ es2 Y2(KeepListFragment keepListFragment) {
        return (es2) keepListFragment.G2();
    }

    private final void f3(Menu menu) {
        menu.clear();
        int i = 0;
        SubMenu addSubMenu = menu.addSubMenu(0, R$id.menu_select_all_file, 0, R$string.menu_sort_playlist_title);
        addSubMenu.setIcon(R$drawable.ic_unselect_all);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            i = ry1.b(activity, R$attr.contentMainColor, R$color.content_main);
        }
        Drawable icon = addSubMenu.getItem().getIcon();
        if (icon != null) {
            icon.setColorFilter(i, PorterDuff.Mode.SRC_ATOP);
        }
        qq4.h(addSubMenu.getItem(), 2);
    }

    public static final void l3(final KeepListFragment keepListFragment, View view) {
        cr3.f(keepListFragment, "this$0");
        cq5.o(keepListFragment.h);
        PhotoDetailActionKt.m(keepListFragment, GarbageType.TYPE_PHOTO, keepListFragment.h, keepListFragment.i3(), new KeepListFragment$initView$1$1(keepListFragment.i3()), new KeepListFragment$initView$1$2(keepListFragment.i3()), new tu2() { // from class: com.dayuwuxian.clean.ui.photo.KeepListFragment$initView$1$3

            @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
            @DebugMetadata(c = "com.dayuwuxian.clean.ui.photo.KeepListFragment$initView$1$3$1", f = "KeepListFragment.kt", i = {}, l = {262}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.dayuwuxian.clean.ui.photo.KeepListFragment$initView$1$3$1  reason: invalid class name */
            /* loaded from: classes2.dex */
            public static final class AnonymousClass1 extends SuspendLambda implements vu2 {
                int label;
                final /* synthetic */ KeepListFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(KeepListFragment keepListFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(1, continuation);
                    this.this$0 = keepListFragment;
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
                        io2 z0 = this.this$0.i3().z0();
                        this.label = 1;
                        obj = mo2.x(z0, this);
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
                m26invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m26invoke() {
                boolean z;
                z = KeepListFragment.this.g;
                KeepListFragment keepListFragment2 = KeepListFragment.this;
                PhotoDetailActionKt.j(z, keepListFragment2, new AnonymousClass1(keepListFragment2, null));
            }
        }, new vu2() { // from class: com.dayuwuxian.clean.ui.photo.KeepListFragment$initView$1$4
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return dd8.a;
            }

            public final void invoke(boolean z) {
                KeepListFragment.this.g = z;
            }
        });
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public int H2() {
        return R$layout.fragment_scan_photo_detail;
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public Toolbar K2() {
        Toolbar toolbar = ((es2) G2()).E;
        cr3.e(toolbar, "binding.tbHeader");
        toolbar.setTitle(getString(R$string.photo_keep_list));
        return toolbar;
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public void T2() {
        super.T2();
        ir0.c("photos_clean_keep_list_exposure");
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public void V2() {
        super.V2();
        i3().W0();
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public void W2() {
        i3().J0();
        Lifecycle.State state = Lifecycle.State.STARTED;
        j24 viewLifecycleOwner = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
        zd0.d(k24.a(viewLifecycleOwner), null, null, new KeepListFragment$subscribeViewModel$$inlined$launchAndRepeatWithViewLifecycle$default$1(this, state, null, this), 3, null);
        j24 viewLifecycleOwner2 = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner2, "viewLifecycleOwner");
        zd0.d(k24.a(viewLifecycleOwner2), null, null, new KeepListFragment$subscribeViewModel$$inlined$launchAndRepeatWithViewLifecycle$default$2(this, state, null, this), 3, null);
        j24 viewLifecycleOwner3 = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner3, "viewLifecycleOwner");
        zd0.d(k24.a(viewLifecycleOwner3), null, null, new KeepListFragment$subscribeViewModel$$inlined$launchAndRepeatWithViewLifecycle$default$3(this, state, null, this), 3, null);
    }

    public final op5 g3() {
        return this.j;
    }

    public final int h3() {
        return this.f;
    }

    public final PhotoScanViewModel i3() {
        tu2 tu2Var = new tu2() { // from class: com.dayuwuxian.clean.ui.photo.KeepListFragment$viewModel$1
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
        tu2 tu2Var2 = new tu2() { // from class: com.dayuwuxian.clean.ui.photo.KeepListFragment$special$$inlined$activityViewModels$1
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
            tu2Var = new tu2() { // from class: com.dayuwuxian.clean.ui.photo.KeepListFragment$special$$inlined$activityViewModels$2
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

    public final void j3(StickyLayout stickyLayout) {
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

    @Override // com.dayuwuxian.clean.base.BaseFragment
    /* renamed from: k3 */
    public void P2(es2 es2Var) {
        cr3.f(es2Var, "binding");
        es2Var.E.setTitle(getString(R$string.photo_screenshots));
        View q = es2Var.q();
        cr3.e(q, "binding.root");
        io7.f(q, true, false, false, 6, null);
        StickyLayout stickyLayout = es2Var.z;
        cr3.e(stickyLayout, "binding.detailList");
        j3(stickyLayout);
        es2Var.y.setOnClickListener(new View.OnClickListener() { // from class: o.xx3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KeepListFragment.l3(KeepListFragment.this, view);
            }
        });
    }

    public final void m3() {
        this.j.notifyDataSetChanged();
    }

    public final void n3(boolean z) {
        int i;
        Group group = ((es2) G2()).A;
        cr3.e(group, "binding.emptyGroup");
        int i2 = 8;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        group.setVisibility(i);
        FrameLayout frameLayout = ((es2) G2()).D;
        cr3.e(frameLayout, "binding.layoutDelete");
        if (!z) {
            i2 = 0;
        }
        frameLayout.setVisibility(i2);
    }

    public final void o3(boolean z) {
        MenuItem menuItem;
        int i;
        Drawable icon;
        int i2;
        Menu menu;
        Toolbar K2 = K2();
        if (K2 != null && (menu = K2.getMenu()) != null) {
            menuItem = menu.findItem(R$id.menu_select_all_file);
        } else {
            menuItem = null;
        }
        if (menuItem != null) {
            if (z) {
                i2 = R$drawable.ic_unselect_all;
            } else {
                i2 = R$drawable.ic_select_all;
            }
            menuItem.setIcon(i2);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            i = ry1.b(activity, R$attr.contentMainColor, R$color.content_main);
        } else {
            i = 0;
        }
        if (menuItem != null && (icon = menuItem.getIcon()) != null) {
            icon.setColorFilter(i, PorterDuff.Mode.SRC_ATOP);
        }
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

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        cr3.f(menuItem, "item");
        if (menuItem.getItemId() == R$id.menu_select_all_file) {
            i3().c1();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPrepareOptionsMenu(Menu menu) {
        cr3.f(menu, "menu");
        f3(menu);
    }
}
