package com.snaptube.plugin.extension.chooseformat.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.premium.R$styleable;
import kotlin.Metadata;
import kotlin.b;
import o.cr3;
import o.i14;
import o.tu2;
import o.y04;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/snaptube/plugin/extension/chooseformat/view/FormatSelectableView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "selected", "Lo/dd8;", "setSelected", "(Z)V", "", CampaignEx.JSON_KEY_DESC, "setDesc", "(Ljava/lang/CharSequence;)V", "Lo/y04;", "a", "Lo/i14;", "getBinding", "()Lo/y04;", "binding", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class FormatSelectableView extends FrameLayout {
    public final i14 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatSelectableView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        this.a = b.b(new tu2() { // from class: com.snaptube.plugin.extension.chooseformat.view.FormatSelectableView$binding$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final y04 invoke() {
                y04 a = y04.a(FormatSelectableView.this);
                cr3.e(a, "bind(this)");
                return a;
            }
        });
        y04.b(LayoutInflater.from(context), this);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FormatSelectableView);
        getBinding().c.setImageDrawable(obtainStyledAttributes.getDrawable(0));
        getBinding().e.setText(obtainStyledAttributes.getText(2));
        getBinding().b.setChecked(obtainStyledAttributes.getBoolean(1, false));
        getBinding().b.setClickable(false);
        obtainStyledAttributes.recycle();
    }

    private final y04 getBinding() {
        return (y04) this.a.getValue();
    }

    public final void setDesc(@NotNull CharSequence charSequence) {
        cr3.f(charSequence, CampaignEx.JSON_KEY_DESC);
        getBinding().d.setText(charSequence);
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        super.setSelected(z);
        getBinding().b.setChecked(z);
    }
}
