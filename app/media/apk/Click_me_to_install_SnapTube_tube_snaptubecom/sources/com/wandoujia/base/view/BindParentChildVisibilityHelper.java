package com.wandoujia.base.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.wandoujia.base.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/wandoujia/base/view/BindParentChildVisibilityHelper;", "Landroidx/constraintlayout/widget/ConstraintHelper;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "container", "Lo/dd8;", CampaignEx.JSON_KEY_AD_R, "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "j", "I", "mParentId", CampaignEx.JSON_KEY_AD_K, "mChildId", "base_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class BindParentChildVisibilityHelper extends ConstraintHelper {
    public final int j;
    public final int k;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BindParentChildVisibilityHelper(@NotNull Context context) {
        this(context, null, 0, 6, null);
        cr3.f(context, "context");
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void r(ConstraintLayout constraintLayout) {
        View view;
        int i = this.j;
        if (i != -1 && this.k != -1) {
            View view2 = null;
            if (constraintLayout != null) {
                view = constraintLayout.findViewById(i);
            } else {
                view = null;
            }
            if (constraintLayout != null) {
                view2 = constraintLayout.findViewById(this.k);
            }
            if (view != null && view2 != null) {
                view.setVisibility(view2.getVisibility());
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BindParentChildVisibilityHelper(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        cr3.f(context, "context");
    }

    public /* synthetic */ BindParentChildVisibilityHelper(Context context, AttributeSet attributeSet, int i, int i2, nf1 nf1Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BindParentChildVisibilityHelper(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BindParentChildVisibilityHelper);
        cr3.e(obtainStyledAttributes, "context.obtainStyledAttr…entChildVisibilityHelper)");
        this.j = obtainStyledAttributes.getResourceId(R$styleable.BindParentChildVisibilityHelper_parentId, -1);
        this.k = obtainStyledAttributes.getResourceId(R$styleable.BindParentChildVisibilityHelper_childId, -1);
        obtainStyledAttributes.recycle();
    }
}
