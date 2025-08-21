package io.intercom.android.sdk.helpcenter.collections;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b \u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/intercom/android/sdk/helpcenter/collections/CollectionsListViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/view/View;", "item", "<init>", "(Landroid/view/View;)V", "Lio/intercom/android/sdk/helpcenter/collections/CollectionListRow;", "collectionListRow", "Lo/dd8;", "bind", "(Lio/intercom/android/sdk/helpcenter/collections/CollectionListRow;)V", "Landroid/view/View;", "getItem", "()Landroid/view/View;", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public abstract class CollectionsListViewHolder extends RecyclerView.a0 {
    @NotNull
    private final View item;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionsListViewHolder(@NotNull View view) {
        super(view);
        cr3.f(view, "item");
        this.item = view;
    }

    public abstract void bind(@NotNull CollectionListRow collectionListRow);

    @NotNull
    public final View getItem() {
        return this.item;
    }
}
