package io.intercom.android.sdk.helpcenter.sections;

import android.view.View;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import io.intercom.android.sdk.databinding.IntercomSectionListItemBinding;
import io.intercom.android.sdk.helpcenter.collections.ArticleSectionRow;
import io.intercom.android.sdk.helpcenter.utils.RtlUtilKt;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lio/intercom/android/sdk/helpcenter/sections/SectionViewHolder;", "Lio/intercom/android/sdk/helpcenter/sections/ArticleSectionsViewHolder;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "<init>", "(Landroid/view/View;)V", "Lio/intercom/android/sdk/helpcenter/collections/ArticleSectionRow;", "articleSectionRow", "Lo/dd8;", "bind", "(Lio/intercom/android/sdk/helpcenter/collections/ArticleSectionRow;)V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Lio/intercom/android/sdk/databinding/IntercomSectionListItemBinding;", "binding", "Lio/intercom/android/sdk/databinding/IntercomSectionListItemBinding;", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public final class SectionViewHolder extends ArticleSectionsViewHolder {
    @NotNull
    private final IntercomSectionListItemBinding binding;
    @NotNull
    private final View view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SectionViewHolder(@NotNull View view) {
        super(view);
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        this.view = view;
        IntercomSectionListItemBinding bind = IntercomSectionListItemBinding.bind(view);
        cr3.e(bind, "bind(view)");
        this.binding = bind;
    }

    @Override // io.intercom.android.sdk.helpcenter.sections.ArticleSectionsViewHolder
    public void bind(@NotNull ArticleSectionRow articleSectionRow) {
        cr3.f(articleSectionRow, "articleSectionRow");
        TextView textView = this.binding.intercomSectionTitle;
        cr3.e(textView, "binding.intercomSectionTitle");
        RtlUtilKt.setMaxWidthToScreen(textView);
        this.binding.intercomSectionTitle.setText(((ArticleSectionRow.SectionRow) articleSectionRow).getTitle());
    }

    @NotNull
    public final View getView() {
        return this.view;
    }
}
