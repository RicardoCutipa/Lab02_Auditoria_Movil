package io.intercom.android.sdk.views.holder;

import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import com.google.android.flexbox.FlexboxLayout;
import com.intercom.commons.utilities.ScreenUtils;
import io.intercom.android.sdk.Provider;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.blocks.lib.BlockType;
import io.intercom.android.sdk.blocks.lib.models.Block;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.metrics.MetricTracker;
import io.intercom.android.sdk.models.Part;
import io.intercom.android.sdk.models.ReplyOption;
import io.intercom.android.sdk.models.Suggestion;
import io.intercom.android.sdk.utilities.BackgroundUtils;
import io.intercom.android.sdk.utilities.Phrase;
import io.intercom.android.sdk.views.ExpandableLayout;
import io.intercom.android.sdk.views.PartMetadataFormatter;
import java.util.List;
import java.util.concurrent.TimeUnit;
/* loaded from: classes5.dex */
public class PartViewHolder extends BlocksPartViewHolder {
    private static final long TIMESTAMP_UPDATE_PERIOD = TimeUnit.MINUTES.toMillis(1);
    private final Provider<AppConfig> appConfigProvider;
    private final TextView attribution;
    private ViewGroup blocks;
    @VisibleForTesting
    final TextView metaData;
    private final MetricTracker metricTracker;
    private final PartMetadataFormatter partMetadataFormatter;
    private final int viewType;

    public PartViewHolder(View view, int i, ConversationListener conversationListener, @Nullable ClipboardManager clipboardManager, PartMetadataFormatter partMetadataFormatter, Provider<AppConfig> provider, MetricTracker metricTracker) {
        super(view, conversationListener, clipboardManager);
        this.viewType = i;
        this.partMetadataFormatter = partMetadataFormatter;
        this.appConfigProvider = provider;
        this.metricTracker = metricTracker;
        this.metaData = (TextView) view.findViewById(R.id.metadata);
        this.attribution = (TextView) view.findViewById(R.id.attribution);
    }

    @Nullable
    private Drawable getBackgroundDrawable(Context context, int i, boolean z, int i2, Part part) {
        int i3;
        int topDrawable;
        boolean hasPreviousConcatPart = hasPreviousConcatPart(part, i2);
        if (z) {
            if (hasPreviousConcatPart) {
                topDrawable = getMiddleDrawable(i);
            } else {
                topDrawable = getTopDrawable(i);
            }
            return ContextCompat.getDrawable(context, topDrawable);
        }
        if (hasPreviousConcatPart) {
            i3 = getBottomDrawable(i);
        } else {
            i3 = R.drawable.intercom_bubble_background;
        }
        return ContextCompat.getDrawable(context, i3);
    }

    @DrawableRes
    private int getBottomDrawable(int i) {
        if (i == 0) {
            return R.drawable.intercom_bubble_background_user_bottom;
        }
        return R.drawable.intercom_bubble_background_admin_bottom;
    }

    @DrawableRes
    private int getMiddleDrawable(int i) {
        if (i == 0) {
            return R.drawable.intercom_bubble_background_user_middle;
        }
        return R.drawable.intercom_bubble_background_admin_middle;
    }

    @DrawableRes
    private int getTopDrawable(int i) {
        if (i == 0) {
            return R.drawable.intercom_bubble_background_user_top;
        }
        return R.drawable.intercom_bubble_background_admin_top;
    }

    private boolean hasPreviousConcatPart(Part part, int i) {
        if (i > 0) {
            return Part.shouldConcatenate(part, this.conversationListener.getPart(i - 1));
        }
        return false;
    }

    private boolean isSingleImagePart(Part part) {
        List<Block> blocks = part.getBlocks();
        if (blocks.size() != 1) {
            return false;
        }
        BlockType type = blocks.get(0).getType();
        if (type != BlockType.LOCALIMAGE && type != BlockType.IMAGE) {
            return false;
        }
        return true;
    }

    private void setAdminEndMargin(Part part) {
        float dimension;
        Context context = this.cellLayout.getContext();
        if (isSingleCardPart(part)) {
            dimension = context.getResources().getDimension(R.dimen.intercom_conversation_row_card_margin);
        } else {
            dimension = context.getResources().getDimension(R.dimen.intercom_conversation_row_margin);
        }
        int i = (int) dimension;
        if (this.cellLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.cellLayout.getLayoutParams();
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, i, marginLayoutParams.bottomMargin);
        }
    }

    private void setBubbleBackground(Part part, View view, int i, boolean z, int i2) {
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        int paddingTop = view.getPaddingTop();
        int paddingBottom = view.getPaddingBottom();
        if (!isSingleImagePart(part) && !isSingleCardPart(part)) {
            Context context = this.cellLayout.getContext();
            int dimension = (int) context.getResources().getDimension(R.dimen.intercom_cell_horizontal_padding);
            this.cellLayout.setPadding(dimension, 0, dimension, 0);
            Drawable backgroundDrawable = getBackgroundDrawable(context, i, z, i2, part);
            if (!part.isAdmin() && i != 4) {
                backgroundDrawable.setColorFilter(this.appConfigProvider.get().getPrimaryColor(), PorterDuff.Mode.SRC_IN);
            }
            BackgroundUtils.setBackground(this.cellLayout, backgroundDrawable);
        } else {
            this.cellLayout.setBackgroundColor(0);
            this.cellLayout.setPadding(0, 0, 0, 0);
            paddingTop = 0;
            paddingBottom = 0;
        }
        view.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }

    private void setupAttribution(Part part) {
        if (this.attribution == null) {
            return;
        }
        if (shouldShowAttribution(part)) {
            CharSequence format = Phrase.from(this.metaData.getContext(), R.string.intercom_gif_attribution).put("providername", part.getBlocks().get(0).getAttribution()).format();
            this.attribution.setVisibility(0);
            this.attribution.setText(format);
            return;
        }
        this.attribution.setVisibility(8);
    }

    private void setupHolderBackground(int i, Part part, boolean z, int i2) {
        setBubbleBackground(part, this.blocks, i, z, i2);
        ImageView imageView = this.networkAvatar;
        if (imageView != null) {
            if (z) {
                imageView.setVisibility(4);
            } else if (i == 1 || i == 5 || i == 4) {
                showAvatar(part.getParticipant(), this.networkAvatar, this.appConfigProvider.get());
            }
        }
    }

    private boolean shouldConcatenate(Part part, int i) {
        int i2;
        if (i == -1 || (i2 = i + 1) >= this.conversationListener.getCount()) {
            return false;
        }
        return Part.shouldConcatenate(part, this.conversationListener.getPart(i2));
    }

    private boolean shouldExpand(Part part) {
        if (!isSelectedPart(part) && !isLastPart(part) && !isNextPartTyping(getAdapterPosition())) {
            return false;
        }
        return true;
    }

    private boolean shouldShowAttribution(Part part) {
        if (!isSingleImagePart(part) || TextUtils.isEmpty(part.getBlocks().get(0).getAttribution()) || !part.getMessageState().equals(Part.MessageState.NORMAL)) {
            return false;
        }
        return true;
    }

    public void addComposerSuggestions(final Part part, final TextView textView, final FlexboxLayout flexboxLayout) {
        if (isLastPart(part)) {
            flexboxLayout.setVisibility(0);
        } else {
            flexboxLayout.setVisibility(8);
            textView.setVisibility(8);
        }
        flexboxLayout.removeAllViews();
        LayoutInflater from = LayoutInflater.from(flexboxLayout.getContext());
        List<Suggestion> suggestions = part.getComposerSuggestions().getSuggestions();
        for (int i = 0; i < suggestions.size(); i++) {
            final Suggestion suggestion = suggestions.get(i);
            TextView textView2 = (TextView) from.inflate(R.layout.intercom_quick_reply_button, (ViewGroup) null);
            textView2.setText(suggestion.getText());
            this.appConfigProvider.get();
            BackgroundUtils.setButtonColor(textView2, this.appConfigProvider.get().getPrimaryColor());
            textView2.setOnClickListener(new View.OnClickListener() { // from class: io.intercom.android.sdk.views.holder.PartViewHolder.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    flexboxLayout.setVisibility(8);
                    textView.setVisibility(8);
                    PartViewHolder.this.conversationListener.onComposerSuggestionClicked(part, suggestion);
                }
            });
            flexboxLayout.addView(textView2);
            this.metricTracker.receivedComposerSuggestions(suggestion.getUuid(), this.conversationListener.getConversationId(), part.getId());
        }
    }

    public void addReplyOptions(final Part part, final FlexboxLayout flexboxLayout) {
        if (isLastPart(part)) {
            flexboxLayout.setVisibility(0);
        } else {
            flexboxLayout.setVisibility(8);
        }
        flexboxLayout.removeAllViews();
        LayoutInflater from = LayoutInflater.from(flexboxLayout.getContext());
        List<ReplyOption> replyOptions = part.getReplyOptions();
        for (int i = 0; i < replyOptions.size(); i++) {
            final ReplyOption replyOption = replyOptions.get(i);
            TextView textView = (TextView) from.inflate(R.layout.intercom_quick_reply_button, (ViewGroup) null);
            textView.setText(replyOption.text());
            this.appConfigProvider.get();
            BackgroundUtils.setButtonColor(textView, this.appConfigProvider.get().getPrimaryColor());
            textView.setOnClickListener(new View.OnClickListener() { // from class: io.intercom.android.sdk.views.holder.PartViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    flexboxLayout.setVisibility(8);
                    PartViewHolder.this.conversationListener.onQuickReplyClicked(part.getParticipant(), part, replyOption);
                }
            });
            flexboxLayout.addView(textView);
            this.metricTracker.receivedQuickReply(replyOption.uuid(), this.conversationListener.getConversationId(), part.getId());
        }
    }

    public void bind(Part part, ViewGroup viewGroup) {
        int adapterPosition = getAdapterPosition();
        boolean shouldConcatenate = shouldConcatenate(part, adapterPosition);
        this.blocks = setUpHolderBlocks(part, this.cellLayout, this.bubble, viewGroup);
        setupHolderBackground(this.viewType, part, shouldConcatenate, adapterPosition);
        if (part.isAdmin()) {
            setAdminEndMargin(part);
            updateAvatarMarginForCard(part);
        }
        setupMetaData(this.viewType, part);
        setupAttribution(part);
        checkForEntranceAnimation(this.viewType, part, this.networkAvatar, this.cellLayout, this.blocks);
        ExpandableLayout expandableLayout = this.bubble;
        if (expandableLayout != null) {
            expandableLayout.setExpanded(shouldExpand(part), false);
        }
        if (isLastPart(part) && part.getReplyOptions().size() > 0) {
            LayoutInflater from = LayoutInflater.from(this.itemView.getContext());
            LinearLayout linearLayout = (LinearLayout) this.itemView.getRootView();
            int i = R.id.intercom_reply_options;
            FlexboxLayout flexboxLayout = (FlexboxLayout) linearLayout.findViewById(i);
            if (flexboxLayout == null) {
                flexboxLayout = (FlexboxLayout) from.inflate(R.layout.intercom_quick_reply_layout, (ViewGroup) null);
                flexboxLayout.setId(i);
                linearLayout.addView(flexboxLayout);
            }
            addReplyOptions(part, flexboxLayout);
        }
    }

    @VisibleForTesting
    public boolean isLastPart(Part part) {
        ConversationListener conversationListener = this.conversationListener;
        if (part == conversationListener.getPart(conversationListener.getCount() - 1) && !Part.ADMIN_IS_TYPING_STYLE.equals(part.getMessageStyle())) {
            return true;
        }
        return false;
    }

    @VisibleForTesting
    public boolean isNextPartTyping(int i) {
        int i2;
        if (i == -1 || (i2 = i + 1) > this.conversationListener.getCount() - 1 || !Part.ADMIN_IS_TYPING_STYLE.equals(this.conversationListener.getPart(i2).getMessageStyle())) {
            return false;
        }
        return true;
    }

    @VisibleForTesting
    public boolean isSelectedPart(Part part) {
        if (part == this.conversationListener.getSelectedPart()) {
            return true;
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int adapterPosition = getAdapterPosition();
        if (adapterPosition != -1) {
            this.conversationListener.onPartClicked(adapterPosition, this);
        }
    }

    @Override // io.intercom.android.sdk.views.holder.BlocksPartViewHolder, android.view.View.OnLongClickListener
    public /* bridge */ /* synthetic */ boolean onLongClick(View view) {
        return super.onLongClick(view);
    }

    public void setExpanded(boolean z) {
        ExpandableLayout expandableLayout = this.bubble;
        if (expandableLayout != null) {
            expandableLayout.setExpanded(z, true);
        }
    }

    @VisibleForTesting
    public void setupMetaData(int i, final Part part) {
        TextView textView = this.metaData;
        if (textView == null) {
            return;
        }
        if (i != 2 && i != 3) {
            ConversationListener conversationListener = this.conversationListener;
            boolean z = true;
            if (part != conversationListener.getPart(conversationListener.getCount() - 1)) {
                z = false;
            }
            final Resources resources = this.metaData.getResources();
            this.metaData.setText(this.partMetadataFormatter.getMetadataString(part, z, resources));
            if (z) {
                this.metaData.postDelayed(new Runnable() { // from class: io.intercom.android.sdk.views.holder.PartViewHolder.3
                    @Override // java.lang.Runnable
                    public void run() {
                        PartViewHolder partViewHolder = PartViewHolder.this;
                        partViewHolder.metaData.setText(partViewHolder.partMetadataFormatter.getMetadataString(part, true, resources));
                        PartViewHolder.this.metaData.postDelayed(this, PartViewHolder.TIMESTAMP_UPDATE_PERIOD);
                    }
                }, TIMESTAMP_UPDATE_PERIOD);
            }
            if (Part.MessageState.UPLOAD_FAILED == part.getMessageState()) {
                this.metaData.setCompoundDrawablesWithIntrinsicBounds(R.drawable.intercom_message_error, 0, 0, 0);
                return;
            } else {
                this.metaData.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                return;
            }
        }
        textView.setVisibility(4);
        TextView textView2 = this.metaData;
        textView2.setHeight(ScreenUtils.dpToPx(10.0f, textView2.getContext()));
    }
}
