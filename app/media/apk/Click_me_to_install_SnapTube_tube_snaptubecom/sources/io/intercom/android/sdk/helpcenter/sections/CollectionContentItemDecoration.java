package io.intercom.android.sdk.helpcenter.sections;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import io.intercom.android.sdk.R;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lio/intercom/android/sdk/helpcenter/sections/CollectionContentItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$l;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Canvas;", "canvas", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$x;", RemoteConfigConstants$ResponseFieldKey.STATE, "Lo/dd8;", "onDraw", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$x;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "", "padding", "I", "Landroid/graphics/drawable/Drawable;", "dividerDrawable", "Landroid/graphics/drawable/Drawable;", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public final class CollectionContentItemDecoration extends RecyclerView.l {
    @NotNull
    private final Context context;
    @Nullable
    private Drawable dividerDrawable;
    private final int padding;

    public CollectionContentItemDecoration(@NotNull Context context) {
        cr3.f(context, "context");
        this.context = context;
        this.padding = (int) TypedValue.applyDimension(1, 16.0f, context.getResources().getDisplayMetrics());
        this.dividerDrawable = ContextCompat.getDrawable(context, R.drawable.intercom_list_divider);
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void onDraw(@NotNull Canvas canvas, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.x xVar) {
        int childCount;
        int intrinsicHeight;
        int childAdapterPosition;
        cr3.f(canvas, "canvas");
        cr3.f(recyclerView, "parent");
        cr3.f(xVar, RemoteConfigConstants$ResponseFieldKey.STATE);
        int paddingLeft = recyclerView.getPaddingLeft() + this.padding;
        int width = (recyclerView.getWidth() - recyclerView.getPaddingRight()) - this.padding;
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null && (childCount = recyclerView.getChildCount()) > 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                View childAt = recyclerView.getChildAt(i);
                int childAdapterPosition2 = recyclerView.getChildAdapterPosition(childAt);
                if (childAdapterPosition2 == -1) {
                    return;
                }
                int bottom = childAt.getBottom();
                Drawable drawable = this.dividerDrawable;
                if (drawable == null) {
                    intrinsicHeight = 0;
                } else {
                    intrinsicHeight = drawable.getIntrinsicHeight();
                }
                int i3 = intrinsicHeight + bottom;
                if (adapter.getItemViewType(childAdapterPosition2) == 1 && (childAdapterPosition = recyclerView.getChildAdapterPosition(recyclerView.getChildAt(i2))) != -1 && adapter.getItemViewType(childAdapterPosition) == 1) {
                    Drawable drawable2 = this.dividerDrawable;
                    if (drawable2 != null) {
                        drawable2.setBounds(paddingLeft, bottom, width, i3);
                    }
                    Drawable drawable3 = this.dividerDrawable;
                    if (drawable3 != null) {
                        drawable3.draw(canvas);
                    }
                }
                if (i2 < childCount) {
                    i = i2;
                } else {
                    return;
                }
            }
        }
    }
}
