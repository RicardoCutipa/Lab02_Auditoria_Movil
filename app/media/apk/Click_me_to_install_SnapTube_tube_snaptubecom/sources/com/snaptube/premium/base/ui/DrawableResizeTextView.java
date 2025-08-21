package com.snaptube.premium.base.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.DyAppCompatTextView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/snaptube/premium/base/ui/DrawableResizeTextView;", "Landroidx/appcompat/widget/DyAppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "base-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class DrawableResizeTextView extends DyAppCompatTextView {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DrawableResizeTextView(@NotNull Context context) {
        this(context, null, 2, null);
        cr3.f(context, "context");
    }

    public /* synthetic */ DrawableResizeTextView(Context context, AttributeSet attributeSet, int i, nf1 nf1Var) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DrawableResizeTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0, 4, null);
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        cr3.f(context, "context");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.DrawableResizeTextView);
        cr3.e(obtainStyledAttributes, "context.obtainStyledAttr…e.DrawableResizeTextView)");
        try {
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DrawableResizeTextView_startDrawableSize, 0);
            int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DrawableResizeTextView_endDrawableSize, 0);
            int dimensionPixelSize3 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DrawableResizeTextView_topDrawableSize, 0);
            int dimensionPixelSize4 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DrawableResizeTextView_bottomDrawableSize, 0);
            Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
            cr3.e(compoundDrawablesRelative, "compoundDrawablesRelative");
            if (dimensionPixelSize > 0 && (drawable4 = compoundDrawablesRelative[0]) != null) {
                drawable4.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            }
            if (dimensionPixelSize3 > 0 && (drawable3 = compoundDrawablesRelative[1]) != null) {
                drawable3.setBounds(0, 0, dimensionPixelSize3, dimensionPixelSize3);
            }
            if (dimensionPixelSize2 > 0 && (drawable2 = compoundDrawablesRelative[2]) != null) {
                drawable2.setBounds(0, 0, dimensionPixelSize2, dimensionPixelSize2);
            }
            if (dimensionPixelSize4 > 0 && (drawable = compoundDrawablesRelative[3]) != null) {
                drawable.setBounds(0, 0, dimensionPixelSize4, dimensionPixelSize4);
            }
            setCompoundDrawablesRelative(compoundDrawablesRelative[0], compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
            obtainStyledAttributes.recycle();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }
}
