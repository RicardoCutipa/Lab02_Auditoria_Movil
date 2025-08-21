package com.dayuwuxian.clean.ui.photo;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.gesture.GestureOverlayView;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.n;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.dayuwuxian.clean.R$drawable;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.base.BaseFragment;
import com.dayuwuxian.clean.bean.PhotoHeader;
import com.dayuwuxian.clean.bean.PhotoInfo;
import com.dayuwuxian.clean.photo.dao.PhotoInfoRepository;
import com.dayuwuxian.clean.photo.dao.SCCleanDatabase;
import com.dayuwuxian.clean.ui.PhotoPreviewInnerFragment;
import com.dayuwuxian.clean.ui.photo.PhotoPreviewFragment;
import com.dayuwuxian.clean.viewmodel.PhotoScanViewModel;
import com.google.android.material.appbar.MaterialToolbar;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.player_guide.f;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.cq5;
import o.cr3;
import o.dd8;
import o.ex3;
import o.fr2;
import o.he9;
import o.hi6;
import o.hj1;
import o.io7;
import o.j24;
import o.jk1;
import o.jo2;
import o.k24;
import o.la7;
import o.mt8;
import o.r92;
import o.tb6;
import o.td2;
import o.tu2;
import o.ve6;
import o.vp5;
import o.wr2;
import o.wu0;
import o.zd0;
import o.zx2;
import org.jetbrains.annotations.NotNull;
import snap.clean.boost.fast.security.master.data.GarbageType;
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u000fJ!\u0010\u0018\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u0004R\u001c\u0010\u001e\u001a\b\u0018\u00010\u001bR\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u0011\u0010/\u001a\u00020,8F¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00061"}, d2 = {"Lcom/dayuwuxian/clean/ui/photo/PhotoPreviewFragment;", "Lcom/dayuwuxian/clean/base/BaseFragment;", "Lo/wr2;", "<init>", "()V", "", "H2", "()I", "Lo/dd8;", "W2", "Landroidx/appcompat/widget/Toolbar;", "K2", "()Landroidx/appcompat/widget/Toolbar;", "binding", "h3", "(Lo/wr2;)V", "V2", "onDestroyView", "", "onBackPressed", "()Z", "l3", "Lcom/dayuwuxian/clean/bean/PhotoInfo;", "photoInfo", "k3", "(Lo/wr2;Lcom/dayuwuxian/clean/bean/PhotoInfo;)V", "m3", "Lcom/dayuwuxian/clean/ui/photo/PhotoPreviewFragment$PreviewPhotoAdapter;", f.c, "Lcom/dayuwuxian/clean/ui/photo/PhotoPreviewFragment$PreviewPhotoAdapter;", PubnativeInsightCrashModel.ERROR_ADAPTER, "Lo/la7;", "g", "Lo/la7;", "indicatorAdapter", h.a, "I", "prevPosition", "Landroid/animation/ObjectAnimator;", "i", "Landroid/animation/ObjectAnimator;", "showAnimator", "j", "dismissAnimator", "Lcom/dayuwuxian/clean/viewmodel/PhotoScanViewModel;", "g3", "()Lcom/dayuwuxian/clean/viewmodel/PhotoScanViewModel;", "viewModel", "PreviewPhotoAdapter", "clean_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nPhotoPreviewFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPreviewFragment.kt\ncom/dayuwuxian/clean/ui/photo/PhotoPreviewFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 ExtensionUtil.kt\ncom/dayuwuxian/clean/util/ExtensionUtilKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,341:1\n86#2,4:342\n33#3,10:346\n33#3,10:356\n1#4:366\n262#5,2:367\n260#5:369\n262#5,2:370\n262#5,2:372\n*S KotlinDebug\n*F\n+ 1 PhotoPreviewFragment.kt\ncom/dayuwuxian/clean/ui/photo/PhotoPreviewFragment\n*L\n60#1:342,4\n74#1:346,10\n106#1:356,10\n237#1:367,2\n246#1:369\n262#1:370,2\n273#1:372,2\n*E\n"})
/* loaded from: classes2.dex */
public final class PhotoPreviewFragment extends BaseFragment<wr2> {
    public PreviewPhotoAdapter f;
    public la7 g;
    public int h = -1;
    public ObjectAnimator i;
    public ObjectAnimator j;

    /* loaded from: classes2.dex */
    public final class PreviewPhotoAdapter extends FragmentStateAdapter {
        public final List i;
        public final /* synthetic */ PhotoPreviewFragment j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PreviewPhotoAdapter(PhotoPreviewFragment photoPreviewFragment, FragmentActivity fragmentActivity) {
            super(fragmentActivity);
            cr3.f(fragmentActivity, "fa");
            this.j = photoPreviewFragment;
            this.i = new ArrayList();
        }

        public final PhotoInfo C(int i) {
            if (this.i.size() > i && i >= 0) {
                return (PhotoInfo) this.i.get(i);
            }
            return null;
        }

        public final void D(PhotoInfo photoInfo) {
            cr3.f(photoInfo, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
            int indexOf = this.i.indexOf(photoInfo);
            if (this.i.remove(photoInfo)) {
                notifyItemRemoved(indexOf);
            }
        }

        public final void E(List list) {
            cr3.f(list, "pathList");
            this.i.clear();
            this.i.addAll(list);
            g.e b = g.b(new vp5(this.i, list));
            cr3.e(b, "calculateDiff(PhotoInfoD…Callback(data, pathList))");
            b.c(this);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.i.size();
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int i) {
            return ((PhotoInfo) this.i.get(i)).hashCode();
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        public boolean j(long j) {
            List<PhotoInfo> list = this.i;
            ArrayList arrayList = new ArrayList(wu0.t(list, 10));
            for (PhotoInfo photoInfo : list) {
                arrayList.add(Long.valueOf(photoInfo.hashCode()));
            }
            return arrayList.contains(Long.valueOf(j));
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        public Fragment k(int i) {
            PhotoPreviewInnerFragment.a aVar = PhotoPreviewInnerFragment.e;
            String photoPath = ((PhotoInfo) this.i.get(i)).getPhotoPath();
            if (photoPath == null) {
                photoPath = ((PhotoInfo) this.i.get(i)).getUri();
            }
            final PhotoPreviewFragment photoPreviewFragment = this.j;
            return aVar.a(photoPath, new tu2() { // from class: com.dayuwuxian.clean.ui.photo.PhotoPreviewFragment$PreviewPhotoAdapter$createFragment$1
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m29invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m29invoke() {
                    if (FragmentKt.d(PhotoPreviewFragment.this)) {
                        cq5.q(PhotoPreviewFragment.this.g3().x0(), PhotoPreviewFragment.this.g3().w0());
                        PhotoPreviewFragment.this.m3();
                    }
                }
            });
        }
    }

    /* loaded from: classes2.dex */
    public static final class a extends ViewPager2.i {
        public final /* synthetic */ wr2 b;

        public a(wr2 wr2Var) {
            this.b = wr2Var;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void c(int i) {
            boolean z;
            PhotoPreviewInnerFragment photoPreviewInnerFragment;
            PreviewPhotoAdapter previewPhotoAdapter = PhotoPreviewFragment.this.f;
            if (previewPhotoAdapter == null) {
                return;
            }
            if (PhotoPreviewFragment.this.h != -1 && PhotoPreviewFragment.this.h != i && PhotoPreviewFragment.this.h < previewPhotoAdapter.getItemCount()) {
                FragmentManager supportFragmentManager = PhotoPreviewFragment.this.requireActivity().getSupportFragmentManager();
                long itemId = previewPhotoAdapter.getItemId(PhotoPreviewFragment.this.h);
                Fragment findFragmentByTag = supportFragmentManager.findFragmentByTag(f.c + itemId);
                if (findFragmentByTag instanceof PhotoPreviewInnerFragment) {
                    photoPreviewInnerFragment = (PhotoPreviewInnerFragment) findFragmentByTag;
                } else {
                    photoPreviewInnerFragment = null;
                }
                if (photoPreviewInnerFragment != null) {
                    photoPreviewInnerFragment.D2();
                }
            }
            PhotoPreviewFragment.this.h = i;
            CheckBox checkBox = this.b.A;
            PhotoInfo C = previewPhotoAdapter.C(i);
            if (C != null) {
                z = C.isChecked();
            } else {
                z = false;
            }
            checkBox.setChecked(z);
            if (i != this.b.I.getCurrentItem() && !this.b.I.f()) {
                this.b.I.setCurrentItem(i);
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class b extends ViewPager2.i {
        public final /* synthetic */ wr2 a;
        public final /* synthetic */ PhotoPreviewFragment b;

        public b(wr2 wr2Var, PhotoPreviewFragment photoPreviewFragment) {
            this.a = wr2Var;
            this.b = photoPreviewFragment;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void a(int i) {
            PhotoInfo C;
            super.a(i);
            PhotoInfo photoInfo = null;
            if (i == 0) {
                int currentItem = this.a.I.getCurrentItem();
                PhotoScanViewModel g3 = this.b.g3();
                PreviewPhotoAdapter previewPhotoAdapter = this.b.f;
                g3.O0((previewPhotoAdapter == null || (C = previewPhotoAdapter.C(currentItem)) == null || (r2 = C.getParentTag()) == null) ? "" : "", currentItem);
                PhotoPreviewFragment photoPreviewFragment = this.b;
                wr2 wr2Var = this.a;
                PreviewPhotoAdapter previewPhotoAdapter2 = photoPreviewFragment.f;
                if (previewPhotoAdapter2 != null) {
                    photoInfo = previewPhotoAdapter2.C(currentItem);
                }
                photoPreviewFragment.k3(wr2Var, photoInfo);
                return;
            }
            CheckBox checkBox = this.a.z;
            cr3.e(checkBox, "binding.cbBottom");
            checkBox.setVisibility(8);
            this.a.C.setImageBitmap(null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void c(int i) {
            if (i != this.a.J.getCurrentItem() && !this.a.J.f()) {
                this.a.J.setCurrentItem(i, false);
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class c implements GestureOverlayView.OnGestureListener {
        public final /* synthetic */ wr2 b;

        public c(wr2 wr2Var) {
            this.b = wr2Var;
        }

        @Override // android.gesture.GestureOverlayView.OnGestureListener
        public void onGesture(GestureOverlayView gestureOverlayView, MotionEvent motionEvent) {
            if (motionEvent != null && motionEvent.getAction() == 0) {
                cq5.s(PhotoPreviewFragment.this.g3().x0(), PhotoPreviewFragment.this.g3().w0());
            }
            ViewPager2 viewPager2 = this.b.I;
            cr3.e(viewPager2, "binding.vpPhotoIndicator");
            r92.b(viewPager2, motionEvent, 0, 2, null);
        }

        @Override // android.gesture.GestureOverlayView.OnGestureListener
        public void onGestureCancelled(GestureOverlayView gestureOverlayView, MotionEvent motionEvent) {
            ViewPager2 viewPager2 = this.b.I;
            cr3.e(viewPager2, "binding.vpPhotoIndicator");
            r92.b(viewPager2, motionEvent, 0, 2, null);
        }

        @Override // android.gesture.GestureOverlayView.OnGestureListener
        public void onGestureEnded(GestureOverlayView gestureOverlayView, MotionEvent motionEvent) {
            ViewPager2 viewPager2 = this.b.I;
            cr3.e(viewPager2, "binding.vpPhotoIndicator");
            r92.b(viewPager2, motionEvent, 0, 2, null);
        }

        @Override // android.gesture.GestureOverlayView.OnGestureListener
        public void onGestureStarted(GestureOverlayView gestureOverlayView, MotionEvent motionEvent) {
            if (motionEvent != null && motionEvent.getAction() == 0) {
                cq5.s(PhotoPreviewFragment.this.g3().x0(), PhotoPreviewFragment.this.g3().w0());
                CheckBox checkBox = this.b.z;
                cr3.e(checkBox, "binding.cbBottom");
                checkBox.setVisibility(8);
                this.b.C.setImageBitmap(null);
            }
            ViewPager2 viewPager2 = this.b.I;
            cr3.e(viewPager2, "binding.vpPhotoIndicator");
            r92.b(viewPager2, motionEvent, 0, 2, null);
        }
    }

    /* loaded from: classes2.dex */
    public static final class d implements jo2 {

        /* loaded from: classes2.dex */
        public static final class a implements Runnable {
            public final /* synthetic */ PhotoPreviewFragment a;

            public a(PhotoPreviewFragment photoPreviewFragment) {
                this.a = photoPreviewFragment;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View childAt = PhotoPreviewFragment.a3(this.a).I.getChildAt(0);
                cr3.d(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                ((RecyclerView) childAt).scrollBy(-1, 0);
                View childAt2 = PhotoPreviewFragment.a3(this.a).I.getChildAt(0);
                cr3.d(childAt2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                ((RecyclerView) childAt2).scrollBy(1, 0);
            }
        }

        public d() {
        }

        @Override // o.jo2
        /* renamed from: a */
        public final Object emit(PhotoHeader photoHeader, Continuation continuation) {
            boolean z;
            PhotoInfo photoInfo;
            PhotoInfo C;
            List i;
            if (photoHeader != null) {
                PhotoPreviewFragment photoPreviewFragment = PhotoPreviewFragment.this;
                List<PhotoInfo> child = photoHeader.getChild();
                la7 la7Var = photoPreviewFragment.g;
                boolean z2 = false;
                if (la7Var != null && (i = la7Var.i()) != null && i.size() == child.size()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean z3 = !z;
                if (!child.isEmpty()) {
                    PreviewPhotoAdapter previewPhotoAdapter = photoPreviewFragment.f;
                    if (previewPhotoAdapter != null) {
                        previewPhotoAdapter.E(child);
                    }
                    la7 la7Var2 = photoPreviewFragment.g;
                    if (la7Var2 != null) {
                        la7Var2.k(child);
                    }
                    PhotoPreviewFragment.a3(photoPreviewFragment).I.setOffscreenPageLimit(tb6.g(child.size(), 5));
                    int j = tb6.j(photoHeader.getChildIndex(), 0, child.size() - 1);
                    if (z3 || j != PhotoPreviewFragment.a3(photoPreviewFragment).J.getCurrentItem()) {
                        ViewPager2 viewPager2 = PhotoPreviewFragment.a3(photoPreviewFragment).J;
                        cr3.e(viewPager2, "binding.vpPhotos");
                        r92.h(viewPager2, j, false);
                        ViewPager2 viewPager22 = PhotoPreviewFragment.a3(photoPreviewFragment).I;
                        cr3.e(viewPager22, "binding.vpPhotoIndicator");
                        r92.h(viewPager22, j, false);
                        PhotoPreviewFragment.a3(photoPreviewFragment).I.postDelayed(new a(photoPreviewFragment), 50L);
                    }
                    wr2 a3 = PhotoPreviewFragment.a3(photoPreviewFragment);
                    PreviewPhotoAdapter previewPhotoAdapter2 = photoPreviewFragment.f;
                    if (previewPhotoAdapter2 != null) {
                        photoInfo = previewPhotoAdapter2.C(j);
                    } else {
                        photoInfo = null;
                    }
                    photoPreviewFragment.k3(a3, photoInfo);
                    CheckBox checkBox = PhotoPreviewFragment.a3(photoPreviewFragment).A;
                    PreviewPhotoAdapter previewPhotoAdapter3 = photoPreviewFragment.f;
                    if (previewPhotoAdapter3 != null && (C = previewPhotoAdapter3.C(j)) != null) {
                        z2 = C.isChecked();
                    }
                    checkBox.setChecked(z2);
                } else {
                    photoPreviewFragment.onBackPressed();
                    return dd8.a;
                }
            }
            return dd8.a;
        }
    }

    /* loaded from: classes2.dex */
    public static final class e implements jo2 {
        public e() {
        }

        public final Object a(boolean z, Continuation continuation) {
            boolean z2;
            TextView textView = PhotoPreviewFragment.a3(PhotoPreviewFragment.this).E;
            cr3.e(textView, "binding.tvKeep");
            int i = 0;
            if (z && PhotoPreviewFragment.this.g3().x0() == GarbageType.TYPE_SCREENSHOTS_JUNK) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                i = 8;
            }
            textView.setVisibility(i);
            return dd8.a;
        }

        @Override // o.jo2
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return a(((Boolean) obj).booleanValue(), continuation);
        }
    }

    public static final /* synthetic */ wr2 a3(PhotoPreviewFragment photoPreviewFragment) {
        return (wr2) photoPreviewFragment.G2();
    }

    public static final void i3(PhotoPreviewFragment photoPreviewFragment, wr2 wr2Var, View view) {
        PhotoInfo C;
        cr3.f(photoPreviewFragment, "this$0");
        cr3.f(wr2Var, "$binding");
        PreviewPhotoAdapter previewPhotoAdapter = photoPreviewFragment.f;
        if (previewPhotoAdapter != null && (C = previewPhotoAdapter.C(wr2Var.J.getCurrentItem())) != null) {
            cq5.r(C.getPhotoType(), photoPreviewFragment.g3().w0());
            PreviewPhotoAdapter previewPhotoAdapter2 = photoPreviewFragment.f;
            if (previewPhotoAdapter2 != null) {
                previewPhotoAdapter2.D(C);
            }
            photoPreviewFragment.g3().M0(C);
            photoPreviewFragment.g3().O0(C.getPhotoTag(), wr2Var.J.getCurrentItem() - 1);
        }
    }

    public static final void j3(PhotoPreviewFragment photoPreviewFragment, wr2 wr2Var, View view) {
        PhotoInfo C;
        cr3.f(photoPreviewFragment, "this$0");
        cr3.f(wr2Var, "$binding");
        PreviewPhotoAdapter previewPhotoAdapter = photoPreviewFragment.f;
        if (previewPhotoAdapter != null && (C = previewPhotoAdapter.C(wr2Var.J.getCurrentItem())) != null) {
            photoPreviewFragment.g3().K0(C, wr2Var.A.isChecked());
            photoPreviewFragment.g3().Q0(C, wr2Var.A.isChecked(), true);
        }
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public int H2() {
        return R$layout.fragment_photo_preview;
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public Toolbar K2() {
        MaterialToolbar materialToolbar = ((wr2) G2()).D;
        cr3.e(materialToolbar, "binding.tbHeader");
        io7.f(materialToolbar, true, false, true, 2, null);
        MaterialToolbar materialToolbar2 = ((wr2) G2()).D;
        cr3.e(materialToolbar2, "binding.tbHeader");
        return materialToolbar2;
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public void V2() {
        super.V2();
        g3().W0();
        g3().V0();
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public void W2() {
        Lifecycle.State state = Lifecycle.State.STARTED;
        j24 viewLifecycleOwner = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
        zd0.d(k24.a(viewLifecycleOwner), null, null, new PhotoPreviewFragment$subscribeViewModel$$inlined$launchAndRepeatWithViewLifecycle$default$1(this, state, null, this), 3, null);
        j24 viewLifecycleOwner2 = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner2, "viewLifecycleOwner");
        zd0.d(k24.a(viewLifecycleOwner2), null, null, new PhotoPreviewFragment$subscribeViewModel$$inlined$launchAndRepeatWithViewLifecycle$default$2(this, state, null, this), 3, null);
    }

    public final PhotoScanViewModel g3() {
        tu2 tu2Var = new tu2() { // from class: com.dayuwuxian.clean.ui.photo.PhotoPreviewFragment$viewModel$1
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
        tu2 tu2Var2 = new tu2() { // from class: com.dayuwuxian.clean.ui.photo.PhotoPreviewFragment$special$$inlined$activityViewModels$1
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
            tu2Var = new tu2() { // from class: com.dayuwuxian.clean.ui.photo.PhotoPreviewFragment$special$$inlined$activityViewModels$2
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
    public void P2(final wr2 wr2Var) {
        cr3.f(wr2Var, "binding");
        l3(wr2Var);
        wr2Var.E.setOnClickListener(new View.OnClickListener() { // from class: o.zp5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PhotoPreviewFragment.i3(PhotoPreviewFragment.this, wr2Var, view);
            }
        });
        wr2Var.A.setOnClickListener(new View.OnClickListener() { // from class: o.aq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PhotoPreviewFragment.j3(PhotoPreviewFragment.this, wr2Var, view);
            }
        });
        ConstraintLayout constraintLayout = wr2Var.B;
        cr3.e(constraintLayout, "binding.clSelector");
        io7.j(constraintLayout, jk1.b(GlobalConfig.getAppContext(), 128));
    }

    public final void k3(final wr2 wr2Var, PhotoInfo photoInfo) {
        int i;
        if (photoInfo != null) {
            ImageFilterView imageFilterView = wr2Var.C;
            cr3.e(imageFilterView, "binding.ivPhoto");
            ((hi6) ((hi6) com.bumptech.glide.a.w(wr2Var.q()).y(photoInfo.getPhotoPath()).m(R$drawable.ic_photo_failed)).J0(new zx2(imageFilterView, photoInfo.getPhotoPath())).c()).H0(wr2Var.C);
            boolean isChecked = photoInfo.isChecked();
            CheckBox checkBox = wr2Var.z;
            cr3.e(checkBox, "binding.cbBottom");
            if (isChecked) {
                i = 0;
            } else {
                i = 8;
            }
            checkBox.setVisibility(i);
            wr2Var.z.setChecked(isChecked);
            dd8 dd8Var = dd8.a;
            return;
        }
        new tu2() { // from class: com.dayuwuxian.clean.ui.photo.PhotoPreviewFragment$setCenterIndicatorView$2
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m30invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m30invoke() {
                CheckBox checkBox2 = wr2.this.z;
                cr3.e(checkBox2, "binding.cbBottom");
                checkBox2.setVisibility(8);
                wr2.this.C.setImageBitmap(null);
            }
        };
    }

    public final void l3(wr2 wr2Var) {
        ViewPager2 viewPager2 = wr2Var.J;
        FragmentActivity requireActivity = requireActivity();
        cr3.e(requireActivity, "requireActivity()");
        PreviewPhotoAdapter previewPhotoAdapter = new PreviewPhotoAdapter(this, requireActivity);
        this.f = previewPhotoAdapter;
        viewPager2.setAdapter(previewPhotoAdapter);
        wr2Var.J.setSaveEnabled(false);
        wr2Var.J.j(new a(wr2Var));
        ViewPager2 viewPager22 = wr2Var.I;
        viewPager22.setUserInputEnabled(false);
        viewPager22.setClipChildren(false);
        viewPager22.setClipToPadding(false);
        la7 la7Var = new la7();
        this.g = la7Var;
        viewPager22.setAdapter(la7Var);
        viewPager22.setPageTransformer(new he9());
        viewPager22.j(new b(wr2Var, this));
        wr2Var.H.removeAllOnGestureListeners();
        wr2Var.H.addOnGestureListener(new c(wr2Var));
    }

    public final void m3() {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        MaterialToolbar materialToolbar = ((wr2) G2()).D;
        cr3.e(materialToolbar, "binding.tbHeader");
        if (materialToolbar.getVisibility() == 0) {
            if (this.i == null) {
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(((wr2) G2()).B, View.TRANSLATION_Y, ((wr2) G2()).B.getHeight());
                ofFloat.setInterpolator(new td2());
                ofFloat.setDuration(300L);
                ofFloat.start();
                this.i = ofFloat;
            }
            ObjectAnimator objectAnimator3 = this.i;
            if (objectAnimator3 != null && !objectAnimator3.isRunning() && (objectAnimator2 = this.i) != null) {
                objectAnimator2.start();
            }
            MaterialToolbar materialToolbar2 = ((wr2) G2()).D;
            cr3.e(materialToolbar2, "binding.tbHeader");
            materialToolbar2.setVisibility(8);
            return;
        }
        if (this.j == null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(((wr2) G2()).B, View.TRANSLATION_Y, 0.0f);
            ofFloat2.setInterpolator(new td2());
            ofFloat2.setDuration(300L);
            this.j = ofFloat2;
        }
        ObjectAnimator objectAnimator4 = this.j;
        if (objectAnimator4 != null && !objectAnimator4.isRunning() && (objectAnimator = this.j) != null) {
            objectAnimator.start();
        }
        MaterialToolbar materialToolbar3 = ((wr2) G2()).D;
        cr3.e(materialToolbar3, "binding.tbHeader");
        materialToolbar3.setVisibility(0);
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment
    public boolean onBackPressed() {
        if (isAdded()) {
            return fr2.a(this).O();
        }
        return false;
    }

    @Override // com.dayuwuxian.clean.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        ObjectAnimator objectAnimator = this.i;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.j;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        super.onDestroyView();
    }
}
