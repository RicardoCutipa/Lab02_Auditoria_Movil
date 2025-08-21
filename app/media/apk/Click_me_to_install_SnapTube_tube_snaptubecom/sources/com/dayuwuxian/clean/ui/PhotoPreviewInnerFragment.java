package com.dayuwuxian.clean.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.dayuwuxian.clean.ui.PhotoPreviewInnerFragment;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.player_guide.c;
import com.snaptube.ui.library.R$color;
import com.snaptube.ui.viewpager.NestedScrollableHost;
import it.sephiroth.android.library.imagezoom.ImageViewTouch;
import it.sephiroth.android.library.imagezoom.ImageViewTouchBase;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import o.aa2;
import o.cr3;
import o.dc6;
import o.hi6;
import o.nf1;
import o.rx3;
import o.tu2;
import o.ve6;
import o.yr2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 $2\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0003R*\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/dayuwuxian/clean/ui/PhotoPreviewInnerFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lo/dd8;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "D2", "Lkotlin/Function0;", "b", "Lo/tu2;", "getOnTapListener", "()Lo/tu2;", "E2", "(Lo/tu2;)V", "onTapListener", "Lo/yr2;", c.a, "Lo/yr2;", "binding", "", "d", "Lo/dc6;", "B2", "()Ljava/lang/String;", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "e", "a", "clean_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nPhotoPreviewInnerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPreviewInnerFragment.kt\ncom/dayuwuxian/clean/ui/PhotoPreviewInnerFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1#2:66\n*E\n"})
/* loaded from: classes2.dex */
public final class PhotoPreviewInnerFragment extends Fragment {
    public tu2 b;
    public yr2 c;
    public final dc6 d = aa2.b(this, "args_path", null, 2, null).a(this, f[0]);
    public static final /* synthetic */ rx3[] f = {ve6.i(new PropertyReference1Impl(PhotoPreviewInnerFragment.class, MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "getPath()Ljava/lang/String;", 0))};
    public static final a e = new a(null);

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public final PhotoPreviewInnerFragment a(String str, tu2 tu2Var) {
            cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
            Bundle bundle = new Bundle();
            bundle.putString("args_path", str);
            PhotoPreviewInnerFragment photoPreviewInnerFragment = new PhotoPreviewInnerFragment();
            photoPreviewInnerFragment.setArguments(bundle);
            photoPreviewInnerFragment.E2(tu2Var);
            return photoPreviewInnerFragment;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final void C2(PhotoPreviewInnerFragment photoPreviewInnerFragment) {
        cr3.f(photoPreviewInnerFragment, "this$0");
        tu2 tu2Var = photoPreviewInnerFragment.b;
        if (tu2Var != null) {
            tu2Var.invoke();
        }
    }

    public final String B2() {
        return (String) this.d.a(this, f[0]);
    }

    public final void D2() {
        yr2 yr2Var = this.c;
        if (yr2Var == null) {
            cr3.w("binding");
            yr2Var = null;
        }
        yr2Var.b.y();
    }

    public final void E2(tu2 tu2Var) {
        this.b = tu2Var;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        yr2 c = yr2.c(layoutInflater);
        cr3.e(c, "inflate(inflater)");
        this.c = c;
        if (c == null) {
            cr3.w("binding");
            c = null;
        }
        NestedScrollableHost b = c.b();
        cr3.e(b, "binding.root");
        return b;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ColorDrawable colorDrawable;
        Resources resources;
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Context context = getContext();
        yr2 yr2Var = null;
        if (context != null && (resources = context.getResources()) != null) {
            colorDrawable = new ColorDrawable(resources.getColor(R$color.bg));
        } else {
            colorDrawable = null;
        }
        hi6 hi6Var = (hi6) com.bumptech.glide.a.v(requireContext()).y(B2()).f0(colorDrawable);
        yr2 yr2Var2 = this.c;
        if (yr2Var2 == null) {
            cr3.w("binding");
            yr2Var2 = null;
        }
        hi6Var.H0(yr2Var2.b);
        yr2 yr2Var3 = this.c;
        if (yr2Var3 == null) {
            cr3.w("binding");
            yr2Var3 = null;
        }
        yr2Var3.b.setDisplayType(ImageViewTouchBase.DisplayType.FIT_WIDTH);
        yr2 yr2Var4 = this.c;
        if (yr2Var4 == null) {
            cr3.w("binding");
        } else {
            yr2Var = yr2Var4;
        }
        yr2Var.b.setSingleTapListener(new ImageViewTouch.c() { // from class: o.bq5
            @Override // it.sephiroth.android.library.imagezoom.ImageViewTouch.c
            public final void a() {
                PhotoPreviewInnerFragment.C2(PhotoPreviewInnerFragment.this);
            }
        });
    }
}
