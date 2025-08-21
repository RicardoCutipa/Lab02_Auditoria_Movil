package io.intercom.android.sdk.utilities.extensions;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import io.intercom.android.sdk.annotations.SeenState;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0001*\u00020\u0005H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroid/view/View;", "Lo/dd8;", SeenState.HIDE, "(Landroid/view/View;)V", "show", "Landroidx/recyclerview/widget/RecyclerView;", "clearDecorations", "(Landroidx/recyclerview/widget/RecyclerView;)V", "intercom-sdk-base_release"}, k = 2, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public final class ViewExtensionsKt {
    public static final void clearDecorations(@NotNull RecyclerView recyclerView) {
        int i;
        cr3.f(recyclerView, "<this>");
        if (recyclerView.getItemDecorationCount() <= 0 || recyclerView.getItemDecorationCount() - 1 < 0) {
            return;
        }
        while (true) {
            int i2 = i - 1;
            recyclerView.removeItemDecorationAt(i);
            if (i2 >= 0) {
                i = i2;
            } else {
                return;
            }
        }
    }

    public static final void hide(@NotNull View view) {
        cr3.f(view, "<this>");
        view.setVisibility(8);
    }

    public static final void show(@NotNull View view) {
        cr3.f(view, "<this>");
        view.setVisibility(0);
    }
}
