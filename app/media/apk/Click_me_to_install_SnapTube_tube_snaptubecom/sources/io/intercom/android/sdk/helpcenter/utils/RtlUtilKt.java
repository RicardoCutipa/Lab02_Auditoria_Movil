package io.intercom.android.sdk.helpcenter.utils;

import android.view.ViewGroup;
import android.widget.TextView;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroid/widget/TextView;", "Lo/dd8;", "setMaxWidthToScreen", "(Landroid/widget/TextView;)V", "intercom-sdk-base_release"}, k = 2, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public final class RtlUtilKt {
    public static final void setMaxWidthToScreen(@NotNull TextView textView) {
        cr3.f(textView, "<this>");
        int i = textView.getResources().getDisplayMetrics().widthPixels;
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            textView.setMaxWidth((i - marginLayoutParams.getMarginStart()) - marginLayoutParams.getMarginEnd());
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }
}
