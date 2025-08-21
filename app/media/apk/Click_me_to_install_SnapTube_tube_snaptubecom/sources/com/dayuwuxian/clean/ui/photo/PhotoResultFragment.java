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
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.n;
import androidx.recyclerview.widget.RecyclerView;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.adapter.CustomLinearLayoutManager;
import com.dayuwuxian.clean.base.BaseFragment;
import com.dayuwuxian.clean.bean.PhotoResultModel$PhotoItem;
import com.dayuwuxian.clean.bean.PhotoResultType;
import com.dayuwuxian.clean.photo.dao.PhotoInfoRepository;
import com.dayuwuxian.clean.photo.dao.SCCleanDatabase;
import com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel;
import com.dywx.design.R$attr;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.mbridge.msdk.c.h;
import com.snaptube.player_guide.f;
import com.snaptube.ui.library.R$color;
import com.snaptube.ui.library.R$drawable;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import o.ca8;
import o.cq5;
import o.cr3;
import o.dd8;
import o.dq5;
import o.ee0;
import o.ex3;
import o.fr2;
import o.gs2;
import o.i14;
import o.io7;
import o.ir0;
import o.j24;
import o.jo2;
import o.k24;
import o.mt8;
import o.no5;
import o.p91;
import o.qq4;
import o.ry1;
import o.tu2;
import o.ve6;
import o.xd0;
import org.jetbrains.annotations.NotNull;
import snap.clean.boost.fast.security.master.data.GarbageType;
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u000eJ\u000f\u0010\u001e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\u0017\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\"\u0010\u0004J\u0017\u0010#\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b#\u0010\nJ\u0017\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u000bH\u0016¢\u0006\u0004\b)\u0010\u0018J\u000f\u0010*\u001a\u00020\u0005H\u0002¢\u0006\u0004\b*\u0010\u0004J\u0017\u0010-\u001a\u00020\u00052\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u001b\u00106\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u0010\u001bR\u0016\u00109\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0011\u0010=\u001a\u00020:8F¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lcom/dayuwuxian/clean/ui/photo/PhotoResultFragment;", "Lcom/dayuwuxian/clean/base/BaseFragment;", "Lo/gs2;", "<init>", "()V", "Lo/dd8;", "j3", "Landroid/view/Menu;", "menu", "d3", "(Landroid/view/Menu;)V", "", "isEmpty", "l3", "(Z)V", "enable", "k3", "", "H2", "()I", "Landroidx/appcompat/widget/Toolbar;", "K2", "()Landroidx/appcompat/widget/Toolbar;", "S2", "()Z", "", "J2", "()Ljava/lang/String;", "doRequested", "U2", "T2", "binding", "g3", "(Lo/gs2;)V", "onDestroyView", "onPrepareOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "W2", "onBackPressed", "i3", "Lcom/dayuwuxian/clean/bean/PhotoResultType;", "photoType", "h3", "(Lcom/dayuwuxian/clean/bean/PhotoResultType;)V", "Lo/dq5;", f.c, "Lo/dq5;", "mAdapter", "g", "Lo/i14;", "e3", "from", h.a, "Z", "isAppBarCollapsed", "Lcom/dayuwuxian/clean/viewmodel/PhotoHomeViewModel;", "f3", "()Lcom/dayuwuxian/clean/viewmodel/PhotoHomeViewModel;", "viewModel", "clean_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nPhotoResultFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoResultFragment.kt\ncom/dayuwuxian/clean/ui/photo/PhotoResultFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 ExtensionUtil.kt\ncom/dayuwuxian/clean/util/ExtensionUtilKt\n*L\n1#1,252:1\n86#2,4:253\n262#3,2:257\n262#3,2:259\n262#3,2:261\n33#4,10:263\n33#4,10:273\n33#4,10:283\n*S KotlinDebug\n*F\n+ 1 PhotoResultFragment.kt\ncom/dayuwuxian/clean/ui/photo/PhotoResultFragment\n*L\n48#1:253,4\n168#1:257,2\n169#1:259,2\n170#1:261,2\n224#1:263,10\n230#1:273,10\n236#1:283,10\n*E\n"})
/* loaded from: classes2.dex */
public final class PhotoResultFragment extends BaseFragment<gs2> {
    public dq5 f;
    public final i14 g = kotlin.b.b(new tu2() { // from class: com.dayuwuxian.clean.ui.photo.PhotoResultFragment$from$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final String invoke() {
            Bundle bundle;
            String string;
            Bundle arguments = PhotoResultFragment.this.getArguments();
            if (arguments == null || (string = arguments.getString("clean_from")) == null) {
                Bundle arguments2 = PhotoResultFragment.this.getArguments();
                String string2 = (arguments2 == null || (bundle = arguments2.getBundle("fragment_args_key")) == null) ? null : bundle.getString("clean_from");
                return string2 == null ? "" : string2;
            }
            return string;
        }
    });
    public boolean h;

    /* loaded from: classes2.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[GarbageType.values().length];
            try {
                iArr[GarbageType.TYPE_DUPLICATE_PHOTO_JUNK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GarbageType.TYPE_SCREENSHOTS_JUNK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GarbageType.TYPE_SIMILAR_PHOTO_JUNK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* loaded from: classes2.dex */
    public static final class b implements dq5.b {
        public b() {
        }

        @Override // o.dq5.b
        public void a(int i, PhotoResultModel$PhotoItem photoResultModel$PhotoItem) {
            cr3.f(photoResultModel$PhotoItem, "photoInfo");
            if (!photoResultModel$PhotoItem.canToDetail()) {
                return;
            }
            cq5.b(photoResultModel$PhotoItem.getPhotoType().getType(), PhotoResultFragment.this.e3(), photoResultModel$PhotoItem.getContentInfo());
            PhotoResultFragment.this.h3(photoResultModel$PhotoItem.getPhotoType());
        }
    }

    /* loaded from: classes2.dex */
    public static final class c extends p91 {
        public c() {
        }

        @Override // o.p91
        public void b(float f) {
            if (!PhotoResultFragment.this.isAdded()) {
                return;
            }
            PhotoResultFragment.X2(PhotoResultFragment.this).B.setAlpha(1.0f - f);
        }

        @Override // o.p91
        public void c(int i) {
            String str;
            if (!PhotoResultFragment.this.isAdded()) {
                return;
            }
            if (i == p91.c.a()) {
                PhotoResultFragment.this.h = true;
                Toolbar toolbar = PhotoResultFragment.X2(PhotoResultFragment.this).I;
                CharSequence text = PhotoResultFragment.X2(PhotoResultFragment.this).F.getText();
                Context context = PhotoResultFragment.this.getContext();
                if (context != null) {
                    str = context.getString(R$string.photo_to_clean);
                } else {
                    str = null;
                }
                toolbar.setTitle(((Object) text) + " " + str);
                return;
            }
            PhotoResultFragment.this.h = false;
            PhotoResultFragment.X2(PhotoResultFragment.this).I.setTitle(PhotoResultFragment.this.getString(R$string.photo_cleaner));
        }
    }

    /* loaded from: classes2.dex */
    public static final class d implements jo2 {
        public d() {
        }

        @Override // o.jo2
        /* renamed from: a */
        public final Object emit(List list, Continuation continuation) {
            dq5 dq5Var = PhotoResultFragment.this.f;
            if (dq5Var == null) {
                cr3.w("mAdapter");
                dq5Var = null;
            }
            dq5Var.k(list);
            return dd8.a;
        }
    }

    /* loaded from: classes2.dex */
    public static final class e implements jo2 {
        public e() {
        }

        public final Object a(boolean z, Continuation continuation) {
            int i;
            int i2;
            TextView textView = PhotoResultFragment.X2(PhotoResultFragment.this).E;
            PhotoResultFragment photoResultFragment = PhotoResultFragment.this;
            if (z) {
                i = R$string.photo_to_clean;
            } else {
                i = R$string.photo_scanning;
            }
            textView.setText(photoResultFragment.getString(i));
            LinearProgressIndicator linearProgressIndicator = PhotoResultFragment.X2(PhotoResultFragment.this).G;
            cr3.e(linearProgressIndicator, "binding.progressBar");
            if (z) {
                i2 = 4;
            } else {
                i2 = 0;
            }
            linearProgressIndicator.setVisibility(i2);
            return dd8.a;
        }

        @Override // o.jo2
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return a(((Boolean) obj).booleanValue(), continuation);
        }
    }

    public static final /* synthetic */ gs2 X2(PhotoResultFragment photoResultFragment) {
        return (gs2) photoResultFragment.G2();
    }

    private final void d3(Menu menu) {
        menu.clear();
        int i = 0;
        SubMenu addSubMenu = menu.addSubMenu(0, R$id.menu_keep, 0, R$string.keep);
        addSubMenu.setIcon(R$drawable.ic_favorite);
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

    /* JADX INFO: Access modifiers changed from: private */
    public final String e3() {
        return (String) this.g.getValue();
    }

    private final void j3() {
        f3().j0(e3());
        l3(false);
        f3().k0();
    }

    private final void k3(boolean z) {
        ViewGroup.LayoutParams layoutParams = ((gs2) G2()).J.getLayoutParams();
        cr3.d(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
        AppBarLayout.LayoutParams layoutParams2 = (AppBarLayout.LayoutParams) layoutParams;
        if (z) {
            layoutParams2.d(7);
        } else {
            layoutParams2.d(0);
        }
        ((gs2) G2()).J.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l3(boolean z) {
        int i;
        int i2;
        if (getLifecycle().b().isAtLeast(Lifecycle.State.STARTED)) {
            Group group = ((gs2) G2()).z;
            cr3.e(group, "binding.emptyGroup");
            int i3 = 8;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            group.setVisibility(i);
            ConstraintLayout constraintLayout = ((gs2) G2()).B;
            cr3.e(constraintLayout, "binding.headInfo");
            if (!z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            constraintLayout.setVisibility(i2);
            RecyclerView recyclerView = ((gs2) G2()).H;
            cr3.e(recyclerView, "binding.resultList");
            if (!z) {
                i3 = 0;
            }
            recyclerView.setVisibility(i3);
        }
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public int H2() {
        return R$layout.fragment_scan_photo_result;
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public String J2() {
        return "photo_cleaner";
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public Toolbar K2() {
        Toolbar toolbar = ((gs2) G2()).I;
        cr3.e(toolbar, "binding.tbHeader");
        return toolbar;
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public boolean S2() {
        return true;
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public void T2() {
        super.T2();
        ir0.d("photos_clean_main_exposure", e3());
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public void U2(boolean z) {
        boolean g = no5.g();
        if (z) {
            if (g) {
                j3();
            } else {
                l3(true);
            }
        }
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public void W2() {
        Lifecycle.State state = Lifecycle.State.STARTED;
        j24 viewLifecycleOwner = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
        xd0.d(k24.a(viewLifecycleOwner), null, null, new PhotoResultFragment$subscribeViewModel$$inlined$launchAndRepeatWithViewLifecycle$default$1(this, state, null, this), 3, null);
        j24 viewLifecycleOwner2 = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner2, "viewLifecycleOwner");
        xd0.d(k24.a(viewLifecycleOwner2), null, null, new PhotoResultFragment$subscribeViewModel$$inlined$launchAndRepeatWithViewLifecycle$default$2(this, state, null, this), 3, null);
        j24 viewLifecycleOwner3 = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner3, "viewLifecycleOwner");
        xd0.d(k24.a(viewLifecycleOwner3), null, null, new PhotoResultFragment$subscribeViewModel$$inlined$launchAndRepeatWithViewLifecycle$default$3(this, state, null, this), 3, null);
    }

    public final PhotoHomeViewModel f3() {
        tu2 tu2Var = new tu2() { // from class: com.dayuwuxian.clean.ui.photo.PhotoResultFragment$viewModel$1
            @Override // o.tu2
            @NotNull
            public final n.b invoke() {
                PhotoHomeViewModel.Companion companion = PhotoHomeViewModel.j;
                SCCleanDatabase.a aVar = SCCleanDatabase.a;
                Context appContext = GlobalConfig.getAppContext();
                cr3.e(appContext, "getAppContext()");
                return companion.a(new PhotoInfoRepository(aVar.b(appContext).k()));
            }
        };
        ex3 b2 = ve6.b(PhotoHomeViewModel.class);
        tu2 tu2Var2 = new tu2() { // from class: com.dayuwuxian.clean.ui.photo.PhotoResultFragment$special$$inlined$activityViewModels$1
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
            tu2Var = new tu2() { // from class: com.dayuwuxian.clean.ui.photo.PhotoResultFragment$special$$inlined$activityViewModels$2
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
        return (PhotoHomeViewModel) FragmentViewModelLazyKt.createViewModelLazy(this, b2, tu2Var2, tu2Var).getValue();
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    /* renamed from: g3 */
    public void P2(gs2 gs2Var) {
        cr3.f(gs2Var, "binding");
        View q = gs2Var.q();
        cr3.e(q, "binding.root");
        io7.f(q, true, false, false, 6, null);
        dq5 dq5Var = new dq5();
        dq5Var.p(new b());
        this.f = dq5Var;
        RecyclerView recyclerView = gs2Var.H;
        Context context = recyclerView.getContext();
        cr3.e(context, "context");
        recyclerView.setLayoutManager(new CustomLinearLayoutManager(context, null, 0, 0, 14, null));
        dq5 dq5Var2 = this.f;
        if (dq5Var2 == null) {
            cr3.w("mAdapter");
            dq5Var2 = null;
        }
        recyclerView.setAdapter(dq5Var2);
        recyclerView.setItemAnimator(null);
        k3(true);
        i3();
    }

    public final void h3(PhotoResultType photoResultType) {
        int i;
        int i2 = a.a[photoResultType.getType().ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    i = R$id.action_photo_result_to_screenshot;
                } else {
                    i = R$id.action_photo_result_to_photo_similar;
                }
            } else {
                i = R$id.action_photo_result_to_screenshot;
            }
        } else {
            i = R$id.action_photo_result_to_photo_same;
        }
        BaseFragment.R2(this, i, R$id.photo_result, ee0.a(ca8.a("clean_from", e3())), null, 8, null);
    }

    public final void i3() {
        ((gs2) G2()).y.b(new c());
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public boolean onBackPressed() {
        if (isAdded()) {
            return fr2.a(this).O();
        }
        return true;
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        ((gs2) G2()).H.setAdapter(null);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        cr3.f(menuItem, "item");
        if (menuItem.getItemId() == R$id.menu_keep) {
            ir0.c("click_photos_clean_keep_list");
            BaseFragment.R2(this, R$id.action_photo_result_to_photo_keep, R$id.photo_result, null, null, 12, null);
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPrepareOptionsMenu(Menu menu) {
        cr3.f(menu, "menu");
        d3(menu);
    }
}
