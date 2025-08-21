package io.intercom.android.sdk.helpcenter.collections;

import android.view.View;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import io.intercom.android.sdk.databinding.IntercomCollectionsListItemBinding;
import io.intercom.android.sdk.helpcenter.collections.CollectionListRow;
import io.intercom.android.sdk.helpcenter.collections.CollectionViewHolder;
import io.intercom.android.sdk.helpcenter.utils.RtlUtilKt;
import kotlin.Metadata;
import o.cr3;
import o.vu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lio/intercom/android/sdk/helpcenter/collections/CollectionViewHolder;", "Lio/intercom/android/sdk/helpcenter/collections/CollectionsListViewHolder;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lkotlin/Function1;", "", "Lo/dd8;", "onClick", "<init>", "(Landroid/view/View;Lo/vu2;)V", "Lio/intercom/android/sdk/helpcenter/collections/CollectionListRow;", "collectionListRow", "bind", "(Lio/intercom/android/sdk/helpcenter/collections/CollectionListRow;)V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Lo/vu2;", "getOnClick", "()Lo/vu2;", "Lio/intercom/android/sdk/databinding/IntercomCollectionsListItemBinding;", "binding", "Lio/intercom/android/sdk/databinding/IntercomCollectionsListItemBinding;", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public final class CollectionViewHolder extends CollectionsListViewHolder {
    @NotNull
    private final IntercomCollectionsListItemBinding binding;
    @NotNull
    private final vu2 onClick;
    @NotNull
    private final View view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionViewHolder(@NotNull View view, @NotNull vu2 vu2Var) {
        super(view);
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vu2Var, "onClick");
        this.view = view;
        this.onClick = vu2Var;
        IntercomCollectionsListItemBinding bind = IntercomCollectionsListItemBinding.bind(view);
        cr3.e(bind, "bind(view)");
        this.binding = bind;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bind$lambda-1$lambda-0  reason: not valid java name */
    public static final void m484bind$lambda1$lambda0(CollectionViewHolder collectionViewHolder, CollectionListRow.CollectionRow collectionRow, View view) {
        cr3.f(collectionViewHolder, "this$0");
        cr3.f(collectionRow, "$collectionUiModel");
        collectionViewHolder.getOnClick().invoke(collectionRow.getId());
    }

    @Override // io.intercom.android.sdk.helpcenter.collections.CollectionsListViewHolder
    public void bind(@NotNull CollectionListRow collectionListRow) {
        cr3.f(collectionListRow, "collectionListRow");
        final CollectionListRow.CollectionRow collectionRow = (CollectionListRow.CollectionRow) collectionListRow;
        IntercomCollectionsListItemBinding intercomCollectionsListItemBinding = this.binding;
        TextView textView = intercomCollectionsListItemBinding.collectionTitle;
        cr3.e(textView, "collectionTitle");
        RtlUtilKt.setMaxWidthToScreen(textView);
        TextView textView2 = intercomCollectionsListItemBinding.collectionDescription;
        cr3.e(textView2, "collectionDescription");
        RtlUtilKt.setMaxWidthToScreen(textView2);
        intercomCollectionsListItemBinding.collectionTitle.setText(collectionRow.getTitleText());
        intercomCollectionsListItemBinding.collectionDescription.setVisibility(collectionRow.getDescriptionVisibility());
        intercomCollectionsListItemBinding.collectionDescription.setText(collectionRow.getDescriptionText());
        intercomCollectionsListItemBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: o.tu0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CollectionViewHolder.m484bind$lambda1$lambda0(CollectionViewHolder.this, collectionRow, view);
            }
        });
    }

    @NotNull
    public final vu2 getOnClick() {
        return this.onClick;
    }

    @NotNull
    public final View getView() {
        return this.view;
    }
}
