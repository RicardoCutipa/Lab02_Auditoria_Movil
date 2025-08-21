package com.snaptube.premium.preview.audio;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.snaptube.premium.R;
import com.snaptube.premium.preview.DependBottomSheetBehavior;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import o.pn2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 \u0015*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u0016B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u0001H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/snaptube/premium/preview/audio/AudioDependBottomSheetBehavior;", "Landroid/view/View;", "V", "Lcom/snaptube/premium/preview/DependBottomSheetBehavior;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "parent", "child", "dependency", "", "L0", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)I", "N0", "M0", "()I", "titleBarHeight", "F0", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class AudioDependBottomSheetBehavior<V extends View> extends DependBottomSheetBehavior<V> {
    public static final a F0 = new a(null);
    public static final int G0 = pn2.a(16.0f);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioDependBottomSheetBehavior(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
    }

    @Override // com.snaptube.premium.preview.DependBottomSheetBehavior
    public int L0(CoordinatorLayout coordinatorLayout, View view, View view2) {
        cr3.f(coordinatorLayout, "parent");
        cr3.f(view, "child");
        cr3.f(view2, "dependency");
        return coordinatorLayout.getHeight() - ((int) view2.findViewById(R.id.anchor_view).getY());
    }

    @Override // com.snaptube.premium.preview.DependBottomSheetBehavior
    public int M0() {
        return pn2.a(72.0f);
    }

    @Override // com.snaptube.premium.preview.DependBottomSheetBehavior
    public int N0(CoordinatorLayout coordinatorLayout, View view, View view2) {
        cr3.f(coordinatorLayout, "parent");
        cr3.f(view, "child");
        cr3.f(view2, "dependency");
        View findViewById = coordinatorLayout.findViewById(R.id.ll_controller);
        return coordinatorLayout.getHeight() - ((((int) findViewById.getY()) + findViewById.getHeight()) + G0);
    }
}
