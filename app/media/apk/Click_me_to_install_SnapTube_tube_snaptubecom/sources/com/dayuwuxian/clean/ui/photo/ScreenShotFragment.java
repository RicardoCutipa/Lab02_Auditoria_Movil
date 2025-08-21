package com.dayuwuxian.clean.ui.photo;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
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
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.base.BaseFragment;
import com.dayuwuxian.clean.bean.PhotoHeader;
import com.dayuwuxian.clean.bean.PhotoInfo;
import com.dayuwuxian.clean.bean.PhotoItemData;
import com.dayuwuxian.clean.photo.dao.PhotoInfoRepository;
import com.dayuwuxian.clean.photo.dao.SCCleanDatabase;
import com.dayuwuxian.clean.ui.photo.ScreenShotFragment;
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
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.ca8;
import o.cq5;
import o.cr3;
import o.dd8;
import o.es2;
import o.ex3;
import o.fr2;
import o.hj1;
import o.io7;
import o.j24;
import o.jk1;
import o.jo2;
import o.k24;
import o.mt8;
import o.op5;
import o.or3;
import o.qq4;
import o.r92;
import o.ry1;
import o.tb6;
import o.to7;
import o.tu2;
import o.uo7;
import o.ve6;
import o.vu0;
import o.vu2;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import snap.clean.boost.fast.security.master.data.GarbageType;
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0002IS\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\fH\u0016¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\fH\u0016¢\u0006\u0004\b$\u0010\u0004J\u0017\u0010%\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b%\u0010\u000eJ\u0017\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J-\u00101\u001a\u0004\u0018\u0001002\u0006\u0010+\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010,2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\fH\u0016¢\u0006\u0004\b3\u0010\u0004J\u0017\u00105\u001a\u00020\f2\u0006\u00104\u001a\u00020\u0002H\u0016¢\u0006\u0004\b5\u00106R\u001a\u0010:\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010\u001fR\u0016\u0010=\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\"\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020?0>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010H\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010<R\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0017\u0010R\u001a\u00020M8\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u0014\u0010V\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0011\u0010Z\u001a\u00020W8F¢\u0006\u0006\u001a\u0004\bX\u0010Y¨\u0006["}, d2 = {"Lcom/dayuwuxian/clean/ui/photo/ScreenShotFragment;", "Lcom/dayuwuxian/clean/base/BaseFragment;", "Lo/es2;", "<init>", "()V", "Lcom/dayuwuxian/clean/bean/PhotoHeader;", "photoHeader", "", "l3", "(Lcom/dayuwuxian/clean/bean/PhotoHeader;)I", "Landroid/view/Menu;", "menu", "Lo/dd8;", "j3", "(Landroid/view/Menu;)V", "", "isSelectedAll", "t3", "(Z)V", "startPosition", "itemCount", "s3", "(II)V", "r3", "Lcom/dayuwuxian/clean/ui/widget/StickyLayout;", TtmlNode.TAG_LAYOUT, "o3", "(Lcom/dayuwuxian/clean/ui/widget/StickyLayout;)V", "onBackPressed", "()Z", "H2", "()I", "Landroidx/appcompat/widget/Toolbar;", "K2", "()Landroidx/appcompat/widget/Toolbar;", "V2", "T2", "onPrepareOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "W2", "binding", "p3", "(Lo/es2;)V", f.c, "I", "m3", "SPAN_COUNT", "g", "Z", "canNavigation", "Lkotlin/Pair;", "", h.a, "Lkotlin/Pair;", "checkInfo", "", "i", "Ljava/lang/String;", "from", "j", "isReportExposure", "com/dayuwuxian/clean/ui/photo/ScreenShotFragment$c", CampaignEx.JSON_KEY_AD_K, "Lcom/dayuwuxian/clean/ui/photo/ScreenShotFragment$c;", "photoCallback", "Lo/op5;", "l", "Lo/op5;", "k3", "()Lo/op5;", PubnativeInsightCrashModel.ERROR_ADAPTER, "com/dayuwuxian/clean/ui/photo/ScreenShotFragment$a", "m", "Lcom/dayuwuxian/clean/ui/photo/ScreenShotFragment$a;", "callback", "Lcom/dayuwuxian/clean/viewmodel/PhotoScanViewModel;", "n3", "()Lcom/dayuwuxian/clean/viewmodel/PhotoScanViewModel;", "viewModel", "clean_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nScreenShotFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenShotFragment.kt\ncom/dayuwuxian/clean/ui/photo/ScreenShotFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 ExtensionUtil.kt\ncom/dayuwuxian/clean/util/ExtensionUtilKt\n*L\n1#1,323:1\n86#2,4:324\n33#3,10:328\n33#3,10:338\n33#3,10:348\n*S KotlinDebug\n*F\n+ 1 ScreenShotFragment.kt\ncom/dayuwuxian/clean/ui/photo/ScreenShotFragment\n*L\n51#1:324,4\n225#1:328,10\n256#1:338,10\n262#1:348,10\n*E\n"})
/* loaded from: classes2.dex */
public final class ScreenShotFragment extends BaseFragment<es2> {
    public final int f = 3;
    public boolean g = true;
    public Pair h = ca8.a(0, 0L);
    public final String i;
    public boolean j;
    public final c k;
    public final op5 l;
    public final a m;

    /* loaded from: classes2.dex */
    public static final class a implements or3 {
        public a() {
        }

        @Override // o.or3
        public boolean a(int i) {
            if (ScreenShotFragment.this.k3().getItemViewType(i) == op5.e.a()) {
                return true;
            }
            return false;
        }

        @Override // o.or3
        public void c() {
            ScreenShotFragment.Y2(ScreenShotFragment.this).z.n0();
        }

        @Override // o.or3
        public int d(int i) {
            return ScreenShotFragment.this.k3().q(i);
        }

        @Override // o.or3
        public void e(RecyclerView.a0 a0Var, int i) {
            cr3.f(a0Var, "holder");
            ScreenShotFragment.this.k3().bindViewHolder(a0Var, i);
        }

        @Override // o.or3
        public RecyclerView.a0 f(ViewGroup viewGroup, int i) {
            cr3.f(viewGroup, "parent");
            RecyclerView.a0 createViewHolder = ScreenShotFragment.this.k3().createViewHolder(viewGroup, i);
            cr3.e(createViewHolder, "adapter.createViewHolder(parent, viewType)");
            return createViewHolder;
        }

        @Override // o.or3
        public void g(RecyclerView.i iVar) {
            cr3.f(iVar, "observer");
            ScreenShotFragment.this.k3().registerAdapterDataObserver(iVar);
        }

        @Override // o.or3
        public int getItemViewType(int i) {
            return ScreenShotFragment.this.k3().getItemViewType(i);
        }

        @Override // o.or3
        public int h(int i) {
            return ScreenShotFragment.this.k3().r(i);
        }
    }

    /* loaded from: classes2.dex */
    public static final class b extends GridLayoutManager.c {
        public b() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int getSpanSize(int i) {
            Object obj;
            PhotoItemData photoItemData = (PhotoItemData) ScreenShotFragment.this.k3().i().get(i);
            if (photoItemData != null) {
                obj = photoItemData.getData();
            } else {
                obj = null;
            }
            if (obj instanceof PhotoHeader) {
                return ScreenShotFragment.this.m3();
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
            ScreenShotFragment.this.n3().K0(photoInfo, !photoInfo.isChecked());
            ScreenShotFragment.this.n3().X0(null);
        }

        @Override // o.op5.b
        public void b(int i, PhotoInfo photoInfo) {
            cr3.f(photoInfo, "photoInfo");
            if (ScreenShotFragment.this.g) {
                cq5.m(photoInfo.getPhotoType(), ScreenShotFragment.this.i);
                ScreenShotFragment.this.n3().P0(photoInfo.getParentTag(), photoInfo.getUri());
                ScreenShotFragment screenShotFragment = ScreenShotFragment.this;
                PhotoDetailActionKt.l(screenShotFragment, screenShotFragment.n3(), photoInfo, PhotoDetailActionKt.f(GarbageType.TYPE_SCREENSHOTS_JUNK), 0, null, 48, null);
                Parcelable listState = ScreenShotFragment.Y2(ScreenShotFragment.this).z.getListState();
                if (listState != null) {
                    ScreenShotFragment.this.n3().X0(listState);
                }
            }
        }

        @Override // o.op5.b
        public void c(int i, PhotoHeader photoHeader) {
            cr3.f(photoHeader, "photoHeader");
            ScreenShotFragment.this.n3().N0(photoHeader, !photoHeader.isSelectAll());
            ScreenShotFragment.this.n3().X0(null);
            ScreenShotFragment screenShotFragment = ScreenShotFragment.this;
            screenShotFragment.s3(tb6.c(screenShotFragment.l3(photoHeader) + 1, 0), photoHeader.getChild().size());
        }
    }

    /* loaded from: classes2.dex */
    public static final class d implements jo2 {
        public d() {
        }

        public final Object a(boolean z, Continuation continuation) {
            ScreenShotFragment.this.t3(z);
            ScreenShotFragment.this.r3();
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
            boolean z2;
            ScreenShotFragment.this.h = pair;
            View view = ScreenShotFragment.Y2(ScreenShotFragment.this).F;
            if (((Number) pair.getSecond()).longValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            view.setEnabled(z);
            TextView textView = ScreenShotFragment.Y2(ScreenShotFragment.this).y;
            if (((Number) pair.getSecond()).longValue() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            textView.setEnabled(z2);
            ScreenShotFragment.Y2(ScreenShotFragment.this).y.setText(ScreenShotFragment.this.getString(R$string.delete_count, AppUtil.m(new BigDecimal(((Number) pair.getSecond()).longValue()))));
            return dd8.a;
        }
    }

    public ScreenShotFragment() {
        String str;
        Bundle bundle;
        Bundle arguments = getArguments();
        if (arguments == null || (str = arguments.getString("clean_from")) == null) {
            Bundle arguments2 = getArguments();
            if (arguments2 != null && (bundle = arguments2.getBundle("fragment_args_key")) != null) {
                str = bundle.getString("clean_from");
            } else {
                str = null;
            }
        }
        this.i = str == null ? "" : str;
        c cVar = new c();
        this.k = cVar;
        this.l = new op5(cVar);
        this.m = new a();
    }

    public static final /* synthetic */ es2 Y2(ScreenShotFragment screenShotFragment) {
        return (es2) screenShotFragment.G2();
    }

    private final void j3(Menu menu) {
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

    private final void o3(StickyLayout stickyLayout) {
        stickyLayout.setAdapter(this.l);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), this.f);
        gridLayoutManager.setSpanSizeLookup(new b());
        stickyLayout.setLayoutManager(gridLayoutManager);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            boolean e2 = r92.e(activity);
            stickyLayout.m0(new uo7(stickyLayout.getStickContainer(), this.m, 0, 4, null));
            int b2 = jk1.b(activity, 4);
            stickyLayout.getRecyclerView().addItemDecoration(new to7(b2, b2, this.f, e2, this.m));
        }
    }

    public static final void q3(final ScreenShotFragment screenShotFragment, View view) {
        cr3.f(screenShotFragment, "this$0");
        GarbageType garbageType = GarbageType.TYPE_SCREENSHOTS_JUNK;
        cq5.h(garbageType, screenShotFragment.n3().w0(), screenShotFragment.h);
        PhotoDetailActionKt.m(screenShotFragment, garbageType, screenShotFragment.h, screenShotFragment.n3(), new ScreenShotFragment$initView$1$1(screenShotFragment.n3()), new ScreenShotFragment$initView$1$2(screenShotFragment.n3()), new tu2() { // from class: com.dayuwuxian.clean.ui.photo.ScreenShotFragment$initView$1$3

            @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
            @DebugMetadata(c = "com.dayuwuxian.clean.ui.photo.ScreenShotFragment$initView$1$3$1", f = "ScreenShotFragment.kt", i = {}, l = {291, 292}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.dayuwuxian.clean.ui.photo.ScreenShotFragment$initView$1$3$1  reason: invalid class name */
            /* loaded from: classes2.dex */
            public static final class AnonymousClass1 extends SuspendLambda implements vu2 {
                int label;
                final /* synthetic */ ScreenShotFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(ScreenShotFragment screenShotFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(1, continuation);
                    this.this$0 = screenShotFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<dd8> create(@NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
                }

                /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:
                    if (r5 != com.dayuwuxian.clean.viewmodel.PhotoScanViewModel.LoadState.COMPLETE) goto L8;
                 */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @org.jetbrains.annotations.Nullable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) {
                    /*
                        r4 = this;
                        java.lang.Object r0 = o.dr3.f()
                        int r1 = r4.label
                        r2 = 2
                        r3 = 1
                        if (r1 == 0) goto L1e
                        if (r1 == r3) goto L1a
                        if (r1 != r2) goto L12
                        kotlin.c.b(r5)
                        goto L51
                    L12:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r0)
                        throw r5
                    L1a:
                        kotlin.c.b(r5)
                        goto L34
                    L1e:
                        kotlin.c.b(r5)
                        com.dayuwuxian.clean.ui.photo.ScreenShotFragment r5 = r4.this$0
                        com.dayuwuxian.clean.viewmodel.PhotoScanViewModel r5 = r5.n3()
                        o.hz4 r5 = r5.D0()
                        r4.label = r3
                        java.lang.Object r5 = o.mo2.x(r5, r4)
                        if (r5 != r0) goto L34
                        return r0
                    L34:
                        java.util.Collection r5 = (java.util.Collection) r5
                        if (r5 == 0) goto L3e
                        boolean r5 = r5.isEmpty()
                        if (r5 == 0) goto L56
                    L3e:
                        com.dayuwuxian.clean.ui.photo.ScreenShotFragment r5 = r4.this$0
                        com.dayuwuxian.clean.viewmodel.PhotoScanViewModel r5 = r5.n3()
                        o.hz4 r5 = r5.C0()
                        r4.label = r2
                        java.lang.Object r5 = o.mo2.v(r5, r4)
                        if (r5 != r0) goto L51
                        return r0
                    L51:
                        com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$LoadState r0 = com.dayuwuxian.clean.viewmodel.PhotoScanViewModel.LoadState.COMPLETE
                        if (r5 != r0) goto L56
                        goto L57
                    L56:
                        r3 = 0
                    L57:
                        java.lang.Boolean r5 = o.nc0.a(r3)
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.dayuwuxian.clean.ui.photo.ScreenShotFragment$initView$1$3.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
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
                m33invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m33invoke() {
                boolean z = ScreenShotFragment.this.g;
                ScreenShotFragment screenShotFragment2 = ScreenShotFragment.this;
                PhotoDetailActionKt.j(z, screenShotFragment2, new AnonymousClass1(screenShotFragment2, null));
            }
        }, new vu2() { // from class: com.dayuwuxian.clean.ui.photo.ScreenShotFragment$initView$1$4
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return dd8.a;
            }

            public final void invoke(boolean z) {
                ScreenShotFragment.this.g = z;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r3() {
        op5 op5Var = this.l;
        op5Var.notifyItemRangeChanged(0, op5Var.i().size(), vu0.j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t3(boolean z) {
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
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public void V2() {
        super.V2();
        n3().V0();
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public void W2() {
        Lifecycle.State state = Lifecycle.State.STARTED;
        j24 viewLifecycleOwner = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
        zd0.d(k24.a(viewLifecycleOwner), null, null, new ScreenShotFragment$subscribeViewModel$$inlined$launchAndRepeatWithViewLifecycle$default$1(this, state, null, this), 3, null);
        j24 viewLifecycleOwner2 = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner2, "viewLifecycleOwner");
        zd0.d(k24.a(viewLifecycleOwner2), null, null, new ScreenShotFragment$subscribeViewModel$$inlined$launchAndRepeatWithViewLifecycle$default$2(this, state, null, this), 3, null);
        j24 viewLifecycleOwner3 = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner3, "viewLifecycleOwner");
        zd0.d(k24.a(viewLifecycleOwner3), null, null, new ScreenShotFragment$subscribeViewModel$$inlined$launchAndRepeatWithViewLifecycle$default$3(this, state, null, this), 3, null);
    }

    public final op5 k3() {
        return this.l;
    }

    public final int l3(PhotoHeader photoHeader) {
        return this.l.i().indexOf(new PhotoItemData(photoHeader));
    }

    public final int m3() {
        return this.f;
    }

    public final PhotoScanViewModel n3() {
        tu2 tu2Var = new tu2() { // from class: com.dayuwuxian.clean.ui.photo.ScreenShotFragment$viewModel$1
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
        tu2 tu2Var2 = new tu2() { // from class: com.dayuwuxian.clean.ui.photo.ScreenShotFragment$special$$inlined$activityViewModels$1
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
            tu2Var = new tu2() { // from class: com.dayuwuxian.clean.ui.photo.ScreenShotFragment$special$$inlined$activityViewModels$2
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
    public boolean onBackPressed() {
        boolean z;
        if (!this.g) {
            return true;
        }
        n3().X0(null);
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

    @Override // com.dayuwuxian.clean.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        n3().I0(GarbageType.TYPE_SCREENSHOTS_JUNK);
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        cr3.f(menuItem, "item");
        if (menuItem.getItemId() == R$id.menu_select_all_file) {
            n3().f1();
            n3().X0(null);
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPrepareOptionsMenu(Menu menu) {
        cr3.f(menu, "menu");
        j3(menu);
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    /* renamed from: p3 */
    public void P2(es2 es2Var) {
        cr3.f(es2Var, "binding");
        es2Var.E.setTitle(getString(R$string.photo_screenshots));
        View q = es2Var.q();
        cr3.e(q, "binding.root");
        io7.f(q, true, true, false, 4, null);
        StickyLayout stickyLayout = es2Var.z;
        cr3.e(stickyLayout, "binding.detailList");
        o3(stickyLayout);
        es2Var.y.setOnClickListener(new View.OnClickListener() { // from class: o.mv6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScreenShotFragment.q3(ScreenShotFragment.this, view);
            }
        });
    }

    public final void s3(int i, int i2) {
        this.l.notifyItemRangeChanged(i, i2, vu0.j());
    }
}
