package com.snaptube.premium.localplay.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.snaptube.premium.R;
import com.snaptube.premium.R$styleable;
import kotlin.Metadata;
import kotlin.b;
import o.cr3;
import o.cr4;
import o.i14;
import o.tu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/snaptube/premium/localplay/view/SpeedItemView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "isChecked", "Lo/dd8;", "setChecked", "(Z)V", "Lo/cr4;", "a", "Lo/i14;", "getBinding", "()Lo/cr4;", "binding", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class SpeedItemView extends LinearLayout {
    public final i14 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpeedItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        this.a = b.b(new tu2() { // from class: com.snaptube.premium.localplay.view.SpeedItemView$binding$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final cr4 invoke() {
                return cr4.a(SpeedItemView.this);
            }
        });
        LayoutInflater.from(context).inflate(R.layout.merge_speed_item_view, (ViewGroup) this, true);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SpeedItemView);
        cr3.e(obtainStyledAttributes, "context.obtainStyledAttr….styleable.SpeedItemView)");
        getBinding().c.setImageDrawable(obtainStyledAttributes.getDrawable(0));
        getBinding().d.setText(obtainStyledAttributes.getString(2));
        setChecked(obtainStyledAttributes.getBoolean(1, false));
        obtainStyledAttributes.recycle();
    }

    private final cr4 getBinding() {
        return (cr4) this.a.getValue();
    }

    public final void setChecked(boolean z) {
        getBinding().b.setChecked(z);
        setSelected(z);
    }
}
