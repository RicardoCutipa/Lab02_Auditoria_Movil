package com.dayuwuxian.clean.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.DyAppCompatTextView;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes2.dex */
public class RemoveFontPaddingTextView extends DyAppCompatTextView {
    public RemoveFontPaddingTextView(@NonNull @NotNull Context context) {
        this(context, null);
    }

    public void d() {
        setTop(getPaint().getFontMetricsInt().ascent - getPaint().getFontMetricsInt().top);
    }

    public void f() {
        setTop(-(getPaint().getFontMetricsInt().ascent - getPaint().getFontMetricsInt().top));
    }

    public RemoveFontPaddingTextView(@NonNull @NotNull Context context, @Nullable @org.jetbrains.annotations.Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RemoveFontPaddingTextView(@NonNull @NotNull Context context, @Nullable @org.jetbrains.annotations.Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
