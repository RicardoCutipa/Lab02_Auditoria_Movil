package com.dayuwuxian.clean.ui.photo;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavDestination;
import com.dayuwuxian.clean.R$anim;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.base.BaseFragment;
import com.dayuwuxian.clean.bean.PhotoInfo;
import com.dayuwuxian.clean.ui.photo.PhotoDetailActionKt;
import com.dayuwuxian.clean.viewmodel.PhotoScanViewModel;
import com.snaptube.ktx.fragment.FragmentKt;
import com.wandoujia.base.R$string;
import com.wandoujia.base.view.EventSimpleMaterialDesignDialog;
import io.intercom.android.sdk.models.carousel.ActionType;
import kotlin.Pair;
import o.cq5;
import o.cr3;
import o.dd8;
import o.fr2;
import o.j24;
import o.k24;
import o.re7;
import o.tu2;
import o.vu2;
import o.x15;
import o.zd0;
import o.zp0;
import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes2.dex */
public abstract class PhotoDetailActionKt {

    /* loaded from: classes2.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[GarbageType.values().length];
            try {
                iArr[GarbageType.TYPE_SCREENSHOTS_JUNK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GarbageType.TYPE_SIMILAR_PHOTO_JUNK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GarbageType.TYPE_DUPLICATE_PHOTO_JUNK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static final int f(GarbageType garbageType) {
        cr3.f(garbageType, "type");
        int i = a.a[garbageType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return R$id.photo_screenshot;
                }
                return R$id.photo_same;
            }
            return R$id.photo_similar;
        }
        return R$id.photo_screenshot;
    }

    public static final int g(GarbageType garbageType) {
        int i = a.a[garbageType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return R$id.action_screenshot_to_photo_preview;
                }
                return R$id.action_photo_same_to_photo_preview;
            }
            return R$id.action_photo_similar_to_photo_preview;
        }
        return R$id.action_screenshot_to_photo_preview;
    }

    public static final int h(GarbageType garbageType) {
        cr3.f(garbageType, "type");
        int i = a.a[garbageType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return R$string.photo_screenshots;
                }
                return R$string.photo_duplicate;
            }
            return R$string.photo_similar;
        }
        return R$string.photo_screenshots;
    }

    public static final int i(GarbageType garbageType) {
        cr3.f(garbageType, "type");
        int i = a.a[garbageType.ordinal()];
        if (i != 2) {
            if (i != 3) {
                return R$id.action_photo_similar_to_photo_transfer;
            }
            return R$id.action_photo_same_to_photo_transfer;
        }
        return R$id.action_photo_similar_to_photo_transfer;
    }

    public static final void j(boolean z, BaseFragment baseFragment, vu2 vu2Var) {
        cr3.f(baseFragment, "fragment");
        cr3.f(vu2Var, "dataEmpty");
        j24 viewLifecycleOwner = baseFragment.getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner, "fragment.viewLifecycleOwner");
        zd0.d(k24.a(viewLifecycleOwner), null, null, new PhotoDetailActionKt$navigateUpIfDataEmpty$1(z, vu2Var, baseFragment, null), 3, null);
    }

    public static final void k(Fragment fragment, PhotoScanViewModel photoScanViewModel, PhotoInfo photoInfo, int i, int i2, tu2 tu2Var) {
        cr3.f(fragment, "fragment");
        cr3.f(photoScanViewModel, "viewModel");
        cr3.f(photoInfo, "photoInfo");
        cr3.f(tu2Var, "updatePreviewState");
        NavDestination A = fr2.a(fragment).A();
        if (A != null && A.k() == i) {
            tu2Var.invoke();
            x15.a aVar = new x15.a();
            aVar.c(R$anim.fragment_close_exit);
            aVar.f(R$anim.fragment_open_exit);
            fr2.a(fragment).K(i2, null, aVar.a());
        }
    }

    public static /* synthetic */ void l(Fragment fragment, final PhotoScanViewModel photoScanViewModel, final PhotoInfo photoInfo, int i, int i2, tu2 tu2Var, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            i2 = g(photoInfo.getPhotoType());
        }
        int i4 = i2;
        if ((i3 & 32) != 0) {
            tu2Var = new tu2() { // from class: com.dayuwuxian.clean.ui.photo.PhotoDetailActionKt$navigationPreview$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m28invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m28invoke() {
                    PhotoScanViewModel.this.e1(photoInfo.getUri(), photoInfo.getParentTag());
                }
            };
        }
        k(fragment, photoScanViewModel, photoInfo, i, i4, tu2Var);
    }

    public static final void m(final Fragment fragment, final GarbageType garbageType, final Pair pair, final PhotoScanViewModel photoScanViewModel, final tu2 tu2Var, final tu2 tu2Var2, final tu2 tu2Var3, final vu2 vu2Var) {
        cr3.f(fragment, "fragment");
        cr3.f(garbageType, "type");
        cr3.f(pair, "checkInfo");
        cr3.f(photoScanViewModel, "viewModel");
        cr3.f(tu2Var, "doDelete");
        cr3.f(tu2Var2, "undoDelete");
        cr3.f(tu2Var3, "realDelete");
        cr3.f(vu2Var, ActionType.DISMISS);
        if (!FragmentKt.d(fragment)) {
            return;
        }
        cq5.f(garbageType);
        EventSimpleMaterialDesignDialog.a aVar = new EventSimpleMaterialDesignDialog.a(fragment.getContext());
        Context context = fragment.getContext();
        cr3.c(context);
        aVar.g(context.getString(R$string.delete_photos, pair.getFirst())).k(R$string.delete, new DialogInterface.OnClickListener() { // from class: o.jp5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PhotoDetailActionKt.n(GarbageType.this, pair, fragment, photoScanViewModel, tu2Var, tu2Var2, tu2Var3, vu2Var, dialogInterface, i);
            }
        }).h(R$string.cancel, new DialogInterface.OnClickListener() { // from class: o.kp5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PhotoDetailActionKt.o(dialogInterface, i);
            }
        }).p();
    }

    public static final void n(GarbageType garbageType, Pair pair, Fragment fragment, PhotoScanViewModel photoScanViewModel, tu2 tu2Var, tu2 tu2Var2, tu2 tu2Var3, vu2 vu2Var, DialogInterface dialogInterface, int i) {
        cr3.f(garbageType, "$type");
        cr3.f(pair, "$checkInfo");
        cr3.f(fragment, "$fragment");
        cr3.f(photoScanViewModel, "$viewModel");
        cr3.f(tu2Var, "$doDelete");
        cr3.f(tu2Var2, "$undoDelete");
        cr3.f(tu2Var3, "$realDelete");
        cr3.f(vu2Var, "$dismiss");
        cq5.e(garbageType, pair);
        zp0.i(true);
        p(fragment, garbageType, pair, photoScanViewModel, tu2Var, tu2Var2, tu2Var3, vu2Var);
    }

    public static final void o(DialogInterface dialogInterface, int i) {
    }

    public static final void p(final Fragment fragment, final GarbageType garbageType, final Pair pair, final PhotoScanViewModel photoScanViewModel, final tu2 tu2Var, final tu2 tu2Var2, final tu2 tu2Var3, final vu2 vu2Var) {
        if (!FragmentKt.d(fragment)) {
            return;
        }
        vu2Var.invoke(Boolean.FALSE);
        View view = fragment.getView();
        Context context = fragment.getContext();
        cr3.c(context);
        re7.c(view, context.getString(R$string.video_delete_success), new Runnable() { // from class: o.lp5
            @Override // java.lang.Runnable
            public final void run() {
                PhotoDetailActionKt.q(Fragment.this, tu2Var);
            }
        }, new Runnable() { // from class: o.mp5
            @Override // java.lang.Runnable
            public final void run() {
                PhotoDetailActionKt.r(Fragment.this, vu2Var, photoScanViewModel, garbageType, pair, tu2Var3);
            }
        }, new Runnable() { // from class: o.np5
            @Override // java.lang.Runnable
            public final void run() {
                PhotoDetailActionKt.s(Fragment.this, vu2Var, tu2Var2);
            }
        });
    }

    public static final void q(Fragment fragment, tu2 tu2Var) {
        cr3.f(fragment, "$fragment");
        cr3.f(tu2Var, "$doDelete");
        if (FragmentKt.d(fragment)) {
            tu2Var.invoke();
        }
    }

    public static final void r(Fragment fragment, vu2 vu2Var, PhotoScanViewModel photoScanViewModel, GarbageType garbageType, Pair pair, tu2 tu2Var) {
        cr3.f(fragment, "$fragment");
        cr3.f(vu2Var, "$dismiss");
        cr3.f(photoScanViewModel, "$viewModel");
        cr3.f(garbageType, "$type");
        cr3.f(pair, "$checkInfo");
        cr3.f(tu2Var, "$realDelete");
        if (FragmentKt.d(fragment)) {
            vu2Var.invoke(Boolean.TRUE);
            photoScanViewModel.p0();
            cq5.g(garbageType, pair);
            tu2Var.invoke();
        }
    }

    public static final void s(Fragment fragment, vu2 vu2Var, tu2 tu2Var) {
        cr3.f(fragment, "$fragment");
        cr3.f(vu2Var, "$dismiss");
        cr3.f(tu2Var, "$undoDelete");
        if (FragmentKt.d(fragment)) {
            vu2Var.invoke(Boolean.TRUE);
            tu2Var.invoke();
        }
    }
}
