package io.intercom.android.sdk.views;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.models.Attribute;
import io.intercom.android.sdk.utilities.BackgroundUtils;
import io.intercom.android.sdk.views.holder.ConversationListener;
/* loaded from: classes5.dex */
public class BooleanAttributeView extends BaseAttributeView {
    @VisibleForTesting
    final TextView no;
    @VisibleForTesting
    final TextView yes;

    public BooleanAttributeView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSelectedState(boolean z) {
        ColorStateList colorStateList;
        float f;
        int i;
        ColorStateList colorStateList2 = ContextCompat.getColorStateList(getContext(), R.color.intercom_boolean_attribute_selected_text_selector);
        ColorStateList colorStateList3 = ContextCompat.getColorStateList(getContext(), R.color.intercom_boolean_attribute_nonselected_text_selector);
        int color = ContextCompat.getColor(getContext(), R.color.intercom_attribute_selected_background);
        int color2 = ContextCompat.getColor(getContext(), R.color.intercom_white);
        int color3 = ContextCompat.getColor(getContext(), R.color.intercom_attribute_input_outline);
        TextView textView = this.yes;
        if (z) {
            colorStateList = colorStateList2;
        } else {
            colorStateList = colorStateList3;
        }
        textView.setTextColor(colorStateList);
        TextView textView2 = this.no;
        if (z) {
            colorStateList2 = colorStateList3;
        }
        textView2.setTextColor(colorStateList2);
        TextView textView3 = this.yes;
        float f2 = 0.5f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        textView3.setAlpha(f);
        TextView textView4 = this.no;
        if (!z) {
            f2 = 1.0f;
        }
        textView4.setAlpha(f2);
        Drawable background = this.yes.getBackground();
        int i2 = R.id.background;
        if (z) {
            i = color;
        } else {
            i = color2;
        }
        BackgroundUtils.setRippleButtonBackgroundColor(background, i2, i);
        Drawable background2 = this.no.getBackground();
        if (z) {
            color = color2;
        }
        BackgroundUtils.setRippleButtonBackgroundColor(background2, i2, color);
        BackgroundUtils.setRippleButtonStroke(getContext(), this.yes.getBackground(), i2, color3);
        BackgroundUtils.setRippleButtonStroke(getContext(), this.no.getBackground(), i2, color3);
        this.yes.setEnabled(false);
        this.no.setEnabled(false);
    }

    @Override // io.intercom.android.sdk.views.BaseAttributeView
    public void displayEmptyState() {
        ColorStateList colorStateList = ContextCompat.getColorStateList(getContext(), R.color.intercom_boolean_attribute_selected_text_selector);
        this.yes.setTextColor(colorStateList);
        this.no.setTextColor(colorStateList);
        int color = ContextCompat.getColor(getContext(), R.color.intercom_white);
        int color2 = ContextCompat.getColor(getContext(), R.color.intercom_attribute_input_outline);
        Drawable background = this.yes.getBackground();
        int i = R.id.background;
        BackgroundUtils.setRippleButtonBackgroundColor(background, i, color);
        BackgroundUtils.setRippleButtonBackgroundColor(this.no.getBackground(), i, color);
        BackgroundUtils.setRippleButtonStroke(getContext(), this.yes.getBackground(), i, color2);
        BackgroundUtils.setRippleButtonStroke(getContext(), this.no.getBackground(), i, color2);
        this.yes.setAlpha(1.0f);
        this.no.setAlpha(1.0f);
        this.yes.setEnabled(true);
        this.no.setEnabled(true);
    }

    @Override // io.intercom.android.sdk.views.BaseAttributeView
    public void displayErrorState(String str) {
        setError(str);
    }

    @Override // io.intercom.android.sdk.views.BaseAttributeView
    public int getLayoutRes() {
        return R.layout.intercom_view_boolean_attribute;
    }

    public void setOnSubmitClickListener(final String str, final ConversationListener conversationListener) {
        this.yes.setOnClickListener(new View.OnClickListener() { // from class: io.intercom.android.sdk.views.BooleanAttributeView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BooleanAttributeView.this.showSelectedState(true);
                Attribute attribute = BooleanAttributeView.this.getAttribute();
                conversationListener.onSubmitAttribute(str, attribute.getIdentifier(), Boolean.TRUE, attribute.getType());
            }
        });
        this.no.setOnClickListener(new View.OnClickListener() { // from class: io.intercom.android.sdk.views.BooleanAttributeView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BooleanAttributeView.this.showSelectedState(false);
                Attribute attribute = BooleanAttributeView.this.getAttribute();
                conversationListener.onSubmitAttribute(str, attribute.getIdentifier(), Boolean.FALSE, attribute.getType());
            }
        });
    }

    public void updateAttributeContent(Attribute attribute) {
        setAttribute(attribute);
        if (attribute.hasValue()) {
            showSelectedState(attribute.getValue().equals(Boolean.TRUE.toString()));
        } else {
            displayEmptyState();
        }
    }

    public BooleanAttributeView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.yes = (TextView) findViewById(R.id.yes);
        this.no = (TextView) findViewById(R.id.no);
    }
}
