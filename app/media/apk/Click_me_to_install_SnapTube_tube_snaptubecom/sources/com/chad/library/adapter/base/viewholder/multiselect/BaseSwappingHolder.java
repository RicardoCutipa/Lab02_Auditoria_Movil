package com.chad.library.adapter.base.viewholder.multiselect;

import android.view.View;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/chad/library/adapter/base/viewholder/multiselect/BaseSwappingHolder;", "Lcom/chad/library/adapter/base/viewholder/multiselect/SwappingHolder;", "Landroid/view/View;", "itemView", "Lcom/chad/library/adapter/base/viewholder/multiselect/MultiSelector;", "multiSelector", "<init>", "(Landroid/view/View;Lcom/chad/library/adapter/base/viewholder/multiselect/MultiSelector;)V", "Lo/dd8;", "onRebind", "()V", "Lcom/chad/library/adapter/base/viewholder/multiselect/MultiSelector;", "getMultiSelector", "()Lcom/chad/library/adapter/base/viewholder/multiselect/MultiSelector;", "com.github.CymChad.brvah"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public class BaseSwappingHolder extends SwappingHolder {
    @NotNull
    private final MultiSelector multiSelector;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSwappingHolder(@NotNull View view, @NotNull MultiSelector multiSelector) {
        super(view, multiSelector);
        cr3.f(view, "itemView");
        cr3.f(multiSelector, "multiSelector");
        this.multiSelector = multiSelector;
    }

    @NotNull
    public final MultiSelector getMultiSelector() {
        return this.multiSelector;
    }

    @Override // com.chad.library.adapter.base.viewholder.multiselect.MultiSelectorBindingHolder, androidx.recyclerview.widget.RebindReportingHolderV2
    public void onRebind() {
        this.multiSelector.bindHolder(this, getLayoutPosition(), getItemId());
    }
}
