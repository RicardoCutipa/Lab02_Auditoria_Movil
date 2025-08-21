package io.intercom.android.sdk.views.holder;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.VisibleForTesting;
import io.intercom.android.sdk.Provider;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.conversation.attribute.AttributeMetadata;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.models.Attribute;
import io.intercom.android.sdk.models.Part;
import io.intercom.android.sdk.utilities.ColorUtils;
import io.intercom.android.sdk.views.AttributeCollectorCardView;
import io.intercom.android.sdk.views.BaseAttributeView;
import io.intercom.android.sdk.views.BooleanAttributeView;
import io.intercom.android.sdk.views.DateAttributeView;
import io.intercom.android.sdk.views.ListAttributeView;
import io.intercom.android.sdk.views.TextAttributeView;
import java.util.List;
import java.util.Locale;
import o.gi4;
/* loaded from: classes5.dex */
public class AttributeCollectorViewHolder extends BlocksPartViewHolder implements ConversationPartViewHolder {
    private final Provider<AppConfig> appConfigProvider;
    private final ConversationListener conversationListener;
    private final View.OnFocusChangeListener inputFocusChangeListener;
    private final Locale locale;

    public AttributeCollectorViewHolder(View view, Provider<AppConfig> provider, ConversationListener conversationListener, Locale locale) {
        super(view, conversationListener);
        this.inputFocusChangeListener = new View.OnFocusChangeListener() { // from class: io.intercom.android.sdk.views.holder.AttributeCollectorViewHolder.1
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view2, boolean z) {
                if (z) {
                    AttributeCollectorViewHolder.this.expandAttributeCard();
                }
            }
        };
        this.conversationListener = conversationListener;
        this.appConfigProvider = provider;
        this.locale = locale;
        applyCardBorderStyle(this.cellLayout);
        gi4.d((FrameLayout.LayoutParams) this.cellLayout.getLayoutParams(), this.cellLayout.getContext().getResources().getDimensionPixelSize(R.dimen.intercom_attribute_part_left_margin));
    }

    private void addAttributeView(ViewGroup viewGroup, Attribute attribute, AttributeMetadata attributeMetadata, String str) {
        Context context = viewGroup.getContext();
        String renderType = attribute.getRenderType();
        renderType.hashCode();
        char c = 65535;
        switch (renderType.hashCode()) {
            case -1034364087:
                if (renderType.equals(AttributeType.NUMBER)) {
                    c = 0;
                    break;
                }
                break;
            case 3076014:
                if (renderType.equals(AttributeType.DATE)) {
                    c = 1;
                    break;
                }
                break;
            case 3322014:
                if (renderType.equals("list")) {
                    c = 2;
                    break;
                }
                break;
            case 3556653:
                if (renderType.equals("text")) {
                    c = 3;
                    break;
                }
                break;
            case 64711720:
                if (renderType.equals(AttributeType.BOOLEAN)) {
                    c = 4;
                    break;
                }
                break;
            case 75849770:
                if (renderType.equals(AttributeType.WEBSITE)) {
                    c = 5;
                    break;
                }
                break;
            case 96619420:
                if (renderType.equals("email")) {
                    c = 6;
                    break;
                }
                break;
            case 97526364:
                if (renderType.equals(AttributeType.FLOAT)) {
                    c = 7;
                    break;
                }
                break;
            case 106642798:
                if (renderType.equals(AttributeType.PHONE)) {
                    c = '\b';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 3:
            case 5:
            case 6:
            case 7:
            case '\b':
                TextAttributeView textAttributeView = new TextAttributeView(context);
                textAttributeView.setMetadata(attributeMetadata);
                textAttributeView.updateSubmitButtonColor(this.appConfigProvider.get());
                textAttributeView.setOnSubmitClickListener(str, this.conversationListener);
                textAttributeView.setUpAttribute(attribute, this.locale);
                textAttributeView.setOnFocusChangeListener(this.inputFocusChangeListener);
                viewGroup.addView(textAttributeView);
                return;
            case 1:
                DateAttributeView dateAttributeView = new DateAttributeView(context);
                dateAttributeView.setMetadata(attributeMetadata);
                dateAttributeView.updateAttributeContent(attribute);
                dateAttributeView.setOnClickListener(str, this.conversationListener);
                viewGroup.addView(dateAttributeView);
                return;
            case 2:
                ListAttributeView listAttributeView = new ListAttributeView(context);
                listAttributeView.setMetadata(attributeMetadata);
                listAttributeView.updateAttributeContent(attribute);
                listAttributeView.setOnClickListener(str, this.conversationListener);
                viewGroup.addView(listAttributeView);
                return;
            case 4:
                BooleanAttributeView booleanAttributeView = new BooleanAttributeView(context);
                booleanAttributeView.setMetadata(attributeMetadata);
                booleanAttributeView.updateAttributeContent(attribute);
                booleanAttributeView.setOnSubmitClickListener(str, this.conversationListener);
                viewGroup.addView(booleanAttributeView);
                return;
            default:
                return;
        }
    }

    private void applyCardBorderStyle(View view) {
        ColorUtils.updateInnerBorderColor(this.appConfigProvider.get(), view);
    }

    @Override // io.intercom.android.sdk.views.holder.ConversationPartViewHolder
    public void bind(Part part, ViewGroup viewGroup) {
        if (this.networkAvatar != null) {
            showAvatar(part.getParticipant(), this.networkAvatar, this.appConfigProvider.get());
            updateAvatarMarginForCard(part);
        }
        renderAttributes(viewGroup, part.getForm().getAttributes(), part.getId());
        if (this.cellLayout.getChildCount() > 0) {
            this.cellLayout.removeAllViews();
        }
        if (viewGroup.getParent() != null) {
            ((ViewGroup) viewGroup.getParent()).removeView(viewGroup);
        }
        this.cellLayout.addView(viewGroup);
    }

    @VisibleForTesting
    public void expandAttributeCard() {
        ViewGroup viewGroup = this.cellLayout;
        if (viewGroup instanceof AttributeCollectorCardView) {
            ((AttributeCollectorCardView) viewGroup).animateToExpand();
            this.networkAvatar.setVisibility(8);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // io.intercom.android.sdk.views.holder.BlocksPartViewHolder, android.view.View.OnLongClickListener
    public /* bridge */ /* synthetic */ boolean onLongClick(View view) {
        return super.onLongClick(view);
    }

    @VisibleForTesting
    public void renderAttributes(ViewGroup viewGroup, List<Attribute> list, String str) {
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Attribute attribute = list.get(i);
            addAttributeView(viewGroup, attribute, new AttributeMetadata.Builder().withPosition(i).withTotalCount(size).build(), str);
            if (size > 1 && !attribute.hasValue()) {
                updateMultiAttributesLabel(viewGroup);
                return;
            }
        }
    }

    @VisibleForTesting
    public void updateMultiAttributesLabel(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        if (childCount > 0) {
            View childAt = viewGroup.getChildAt(0);
            if (childAt instanceof BaseAttributeView) {
                ((BaseAttributeView) childAt).showLabel(childCount);
            }
        }
    }
}
