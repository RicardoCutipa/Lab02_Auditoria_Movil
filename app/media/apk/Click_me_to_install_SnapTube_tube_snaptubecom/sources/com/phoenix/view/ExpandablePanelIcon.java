package com.phoenix.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.snaptube.premium.R$styleable;
/* loaded from: classes3.dex */
public class ExpandablePanelIcon extends ImageView {
    public int a;
    public int b;

    public ExpandablePanelIcon(Context context) {
        super(context);
    }

    public void a() {
        setImageResource(this.b);
    }

    public void b() {
        setImageResource(this.a);
    }

    public ExpandablePanelIcon(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ExpandablePanelIcon(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ExpandablePanel, 0, 0);
        int resourceId = obtainStyledAttributes.getResourceId(3, 0);
        this.a = resourceId;
        if (resourceId != 0) {
            int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
            this.b = resourceId2;
            if (resourceId2 != 0) {
                a();
                obtainStyledAttributes.recycle();
                return;
            }
            throw new IllegalArgumentException("The collapsedIconSrc attribute is required and must refer to a valid drawable.");
        }
        throw new IllegalArgumentException("The expandedIconSrc attribute is required and must refer to a valid drawable.");
    }
}
