package io.intercom.android.sdk.conversation;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.content.ClipboardManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.intercom.commons.utilities.TimeProvider;
import io.intercom.android.sdk.Provider;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.api.Api;
import io.intercom.android.sdk.blocks.lib.BlockType;
import io.intercom.android.sdk.blocks.lib.models.Block;
import io.intercom.android.sdk.conversation.attribute.AttributeInputListener;
import io.intercom.android.sdk.conversation.attribute.OnDateAttributeSetListener;
import io.intercom.android.sdk.helpcenter.articles.ArticleActivity;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.identity.UserIdentity;
import io.intercom.android.sdk.metrics.MetricTracker;
import io.intercom.android.sdk.models.Attribute;
import io.intercom.android.sdk.models.Link;
import io.intercom.android.sdk.models.Part;
import io.intercom.android.sdk.models.Participant;
import io.intercom.android.sdk.models.ReplyOption;
import io.intercom.android.sdk.models.Suggestion;
import io.intercom.android.sdk.utilities.ContextLocaliser;
import io.intercom.android.sdk.utilities.LinkOpener;
import io.intercom.android.sdk.utilities.TimeFormatter;
import io.intercom.android.sdk.views.ListAttributeSelectorDialogBuilder;
import io.intercom.android.sdk.views.PartMetadataFormatter;
import io.intercom.android.sdk.views.holder.AttributeCollectorViewHolder;
import io.intercom.android.sdk.views.holder.ComposerSuggestionsViewHolder;
import io.intercom.android.sdk.views.holder.ContainerCardViewHolder;
import io.intercom.android.sdk.views.holder.ConversationListener;
import io.intercom.android.sdk.views.holder.ConversationLoadingViewHolder;
import io.intercom.android.sdk.views.holder.ConversationPartViewHolder;
import io.intercom.android.sdk.views.holder.ConversationRatingViewHolder;
import io.intercom.android.sdk.views.holder.EventViewHolder;
import io.intercom.android.sdk.views.holder.LinkListViewHolder;
import io.intercom.android.sdk.views.holder.LinkViewHolder;
import io.intercom.android.sdk.views.holder.PartViewHolder;
import io.intercom.android.sdk.views.holder.QuickReplyClickListener;
import io.intercom.android.sdk.views.holder.QuickReplyViewHolder;
import io.intercom.android.sdk.views.holder.TemporaryExpectationsViewHolder;
import io.intercom.android.sdk.views.holder.TimeStampViewHolder;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class ConversationPartAdapter extends RecyclerView.Adapter implements ConversationListener {
    private boolean allowExpansionArrow = false;
    private final Api api;
    private final Provider<AppConfig> appConfigProvider;
    private final ClipboardManager clipboardManager;
    private String conversationId;
    private Listener listener;
    private final Locale locale;
    private final MetricTracker metricTracker;
    private final List<Part> partList;
    private final PartMetadataFormatter partMetadataFormatter;
    private final Map<Part, ViewGroup> partViewMap;
    @Nullable
    private QuickReplyClickListener quickReplyClickListener;
    private final Activity rootActivity;
    @Nullable
    private Part selectedPart;
    @Nullable
    private SuggestionsClickListener suggestionsClickListener;
    private final TimeFormatter timeFormatter;
    private final UserIdentity userIdentity;

    /* loaded from: classes5.dex */
    public interface Listener {
        void onPartClicked(Part part);

        void onPostCardClicked(Part part);
    }

    public ConversationPartAdapter(List<Part> list, ClipboardManager clipboardManager, Listener listener, PartMetadataFormatter partMetadataFormatter, TimeFormatter timeFormatter, Map<Part, ViewGroup> map, Api api, Activity activity, String str, Provider<AppConfig> provider, UserIdentity userIdentity, MetricTracker metricTracker, Locale locale) {
        this.partList = list;
        this.clipboardManager = clipboardManager;
        this.listener = listener;
        this.partMetadataFormatter = partMetadataFormatter;
        this.timeFormatter = timeFormatter;
        this.partViewMap = map;
        this.api = api;
        this.rootActivity = activity;
        this.conversationId = str;
        this.appConfigProvider = provider;
        this.userIdentity = userIdentity;
        this.metricTracker = metricTracker;
        this.locale = locale;
    }

    public static ConversationPartAdapter create(Activity activity, List<Part> list, Listener listener, Api api, String str, Provider<AppConfig> provider, UserIdentity userIdentity, TimeProvider timeProvider, ContextLocaliser contextLocaliser, MetricTracker metricTracker, Locale locale) {
        ClipboardManager clipboardManager = (ClipboardManager) activity.getSystemService("clipboard");
        TimeFormatter timeFormatter = new TimeFormatter(contextLocaliser.createLocalisedContext(activity), timeProvider);
        return new ConversationPartAdapter(list, clipboardManager, listener, new PartMetadataFormatter(timeFormatter), timeFormatter, new HashMap(), api, activity, str, provider, userIdentity, metricTracker, locale);
    }

    private void openArticleActivity(Block block) {
        this.rootActivity.startActivity(ArticleActivity.buildIntent(this.rootActivity, new ArticleActivity.ArticleActivityArguments(block.getArticleId(), "conversation")));
    }

    private void startAllowingExpansionArrowIfPositionIsNotLast(int i) {
        boolean z = this.allowExpansionArrow;
        boolean z2 = true;
        if (i == this.partList.size() - 1) {
            z2 = false;
        }
        this.allowExpansionArrow = z | z2;
    }

    @Override // io.intercom.android.sdk.views.holder.ConversationListener
    public String getConversationId() {
        return this.conversationId;
    }

    @Override // io.intercom.android.sdk.views.holder.ConversationListener
    public int getCount() {
        return getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.partList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        Part part = this.partList.get(i);
        String messageStyle = part.getMessageStyle();
        if (part.isEvent().booleanValue()) {
            return 12;
        }
        if (Part.ADMIN_IS_TYPING_STYLE.equals(messageStyle)) {
            return 5;
        }
        if (Part.DAY_DIVIDER_STYLE.equals(messageStyle)) {
            return 6;
        }
        if (Part.LOADING_LAYOUT.equals(messageStyle)) {
            return 7;
        }
        if (Part.COMPOSER_SUGGESTIONS_STYLE.equals(messageStyle)) {
            return 16;
        }
        if (Part.TEMPORARY_EXPECTATIONS_LAYOUT.equals(messageStyle)) {
            return 17;
        }
        Participant participant = part.getParticipant();
        if (participant.isAdmin()) {
            if (part.isLinkCard()) {
                if (part.isInitialMessage()) {
                    return 8;
                }
                return 9;
            } else if (part.isSingleBlockPartOfType(BlockType.CONVERSATIONRATING)) {
                return 10;
            } else {
                if (part.isSingleBlockPartOfType(BlockType.LINKLIST)) {
                    return 13;
                }
                if (Part.POST_MESSAGE_STYLE.equals(messageStyle)) {
                    return 2;
                }
                if (Part.NOTE_MESSAGE_STYLE.equals(messageStyle)) {
                    startAllowingExpansionArrowIfPositionIsNotLast(i);
                    return 3;
                } else if (Part.ATTRIBUTE_COLLECTOR_STYLE.equals(messageStyle)) {
                    return 15;
                } else {
                    if ("quick_reply".equals(messageStyle)) {
                        return 14;
                    }
                    return 1;
                }
            }
        } else if (participant.isUserWithId(this.userIdentity.getIntercomId())) {
            return 0;
        } else {
            return 4;
        }
    }

    @Override // io.intercom.android.sdk.views.holder.ConversationListener
    public Part getPart(int i) {
        return this.partList.get(i);
    }

    @Override // io.intercom.android.sdk.views.holder.ConversationListener
    @Nullable
    public Part getSelectedPart() {
        return this.selectedPart;
    }

    @Nullable
    public ViewGroup getViewForPart(Part part) {
        return this.partViewMap.get(part);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.a0 a0Var, int i) {
        if (a0Var instanceof ConversationPartViewHolder) {
            Part part = getPart(i);
            ViewGroup viewGroup = this.partViewMap.get(part);
            if (viewGroup == null) {
                viewGroup = new FrameLayout(a0Var.itemView.getContext());
            }
            ((ConversationPartViewHolder) a0Var).bind(part, viewGroup);
        }
    }

    @Override // io.intercom.android.sdk.views.holder.ConversationListener
    public void onComposerSuggestionClicked(Part part, Suggestion suggestion) {
        SuggestionsClickListener suggestionsClickListener = this.suggestionsClickListener;
        if (suggestionsClickListener == null) {
            return;
        }
        suggestionsClickListener.onSuggestionClicked(part, suggestion);
    }

    @Override // io.intercom.android.sdk.views.holder.ConversationListener
    public void onContainerCardClicked(int i, ContainerCardViewHolder containerCardViewHolder) {
        Part part = this.partList.get(i);
        int itemViewType = getItemViewType(i);
        if (itemViewType != 2) {
            if (itemViewType == 3 && this.allowExpansionArrow) {
                containerCardViewHolder.toggleExpanded();
                return;
            }
            return;
        }
        this.listener.onPostCardClicked(part);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.a0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        switch (i) {
            case 1:
            case 4:
            case 5:
                return new PartViewHolder(from.inflate(R.layout.intercom_row_admin_part, viewGroup, false), i, this, this.clipboardManager, this.partMetadataFormatter, this.appConfigProvider, this.metricTracker);
            case 2:
                return new ContainerCardViewHolder(from.inflate(R.layout.intercom_row_post, viewGroup, false), i, this, this.clipboardManager, false, this.appConfigProvider);
            case 3:
                return new ContainerCardViewHolder(from.inflate(R.layout.intercom_row_note, viewGroup, false), i, this, this.clipboardManager, this.allowExpansionArrow, this.appConfigProvider);
            case 6:
                return new TimeStampViewHolder(from.inflate(R.layout.intercom_day_divider, viewGroup, false), this.timeFormatter);
            case 7:
                return new ConversationLoadingViewHolder(from.inflate(R.layout.intercom_row_loading, viewGroup, false));
            case 8:
                return new LinkViewHolder(from.inflate(R.layout.intercom_row_link, viewGroup, false), i, this, this.clipboardManager, this.appConfigProvider);
            case 9:
                return new LinkViewHolder(from.inflate(R.layout.intercom_row_link_reply, viewGroup, false), i, this, this.clipboardManager, this.appConfigProvider);
            case 10:
                return new ConversationRatingViewHolder(from.inflate(R.layout.intercom_row_conversation_rating, viewGroup, false), this, this.appConfigProvider);
            case 11:
            default:
                return new PartViewHolder(from.inflate(R.layout.intercom_row_user_part, viewGroup, false), i, this, this.clipboardManager, this.partMetadataFormatter, this.appConfigProvider, this.metricTracker);
            case 12:
                return new EventViewHolder(from.inflate(R.layout.intercom_row_event, viewGroup, false), this.appConfigProvider);
            case 13:
                return new LinkListViewHolder(from.inflate(R.layout.intercom_row_link_list, viewGroup, false), this, this.appConfigProvider);
            case 14:
                return new QuickReplyViewHolder(from.inflate(R.layout.intercom_row_quick_reply_part, viewGroup, false), i, this, this.clipboardManager, this.partMetadataFormatter, this.appConfigProvider, this.metricTracker);
            case 15:
                return new AttributeCollectorViewHolder(from.inflate(R.layout.intercom_row_attribute_collector_part, viewGroup, false), this.appConfigProvider, this, this.locale);
            case 16:
                return new ComposerSuggestionsViewHolder(from.inflate(R.layout.intercom_row_composer_suggestions_part, viewGroup, false), i, this, this.clipboardManager, this.partMetadataFormatter, this.appConfigProvider, this.metricTracker);
            case 17:
                return new TemporaryExpectationsViewHolder(from.inflate(R.layout.intercom_row_temporary_expectations, viewGroup, false));
        }
    }

    @Override // io.intercom.android.sdk.views.holder.ConversationListener
    public void onDateAttributeClicked(String str, String str2, String str3, AttributeInputListener attributeInputListener) {
        Calendar calendar = Calendar.getInstance();
        DatePickerDialog datePickerDialog = new DatePickerDialog(this.rootActivity, R.style.Intercom_DatePicker, new OnDateAttributeSetListener(str, str2, str3, this, attributeInputListener), calendar.get(1), calendar.get(2), calendar.get(5));
        datePickerDialog.show();
        int primaryColor = this.appConfigProvider.get().getPrimaryColor();
        Button button = datePickerDialog.getButton(-1);
        button.setText(17039370);
        button.setTextColor(primaryColor);
        datePickerDialog.getButton(-2).setTextColor(primaryColor);
    }

    @Override // io.intercom.android.sdk.views.holder.ConversationListener
    public void onLinkClicked(int i, View view) {
        Block linkBlock = this.partList.get(i).getLinkBlock();
        if (Link.ARTICLE_TYPE.equals(linkBlock.getLinkType())) {
            openArticleActivity(linkBlock);
        } else {
            LinkOpener.handleUrl(linkBlock.getUrl(), this.rootActivity, this.api);
        }
    }

    @Override // io.intercom.android.sdk.views.holder.ConversationListener
    public void onListAttributeClicked(String str, Attribute attribute, AttributeInputListener attributeInputListener) {
        new ListAttributeSelectorDialogBuilder(this.rootActivity, str, attribute, this, attributeInputListener).show();
    }

    @Override // io.intercom.android.sdk.views.holder.ConversationListener
    public void onPartClicked(int i, PartViewHolder partViewHolder) {
        Part part = this.partList.get(i);
        if (part.getMessageState() != Part.MessageState.FAILED && part.getMessageState() != Part.MessageState.UPLOAD_FAILED) {
            if (i < getCount() - 1) {
                Part part2 = this.selectedPart;
                if (part == part2) {
                    this.selectedPart = null;
                    partViewHolder.setExpanded(false);
                    return;
                }
                notifyItemChanged(this.partList.indexOf(part2));
                this.selectedPart = part;
                partViewHolder.setExpanded(true);
                return;
            }
            return;
        }
        this.listener.onPartClicked(part);
    }

    @Override // io.intercom.android.sdk.views.holder.ConversationListener
    public void onQuickReplyClicked(Participant participant, Part part, ReplyOption replyOption) {
        QuickReplyClickListener quickReplyClickListener = this.quickReplyClickListener;
        if (quickReplyClickListener == null) {
            return;
        }
        quickReplyClickListener.onQuickReplyClicked(participant, part, replyOption);
    }

    @Override // io.intercom.android.sdk.views.holder.ConversationListener
    public void onSubmitAttribute(String str, String str2, Object obj, String str3) {
        this.api.submitForm(this.conversationId, str, str2, obj, str3);
    }

    public void removeViewForPart(Part part) {
        this.partViewMap.remove(part);
    }

    @Override // io.intercom.android.sdk.views.holder.ConversationListener
    public void setConversationId(String str) {
        this.conversationId = str;
    }

    public void setListener(Listener listener) {
        this.listener = listener;
    }

    public void setQuickReplyClickListener(@Nullable QuickReplyClickListener quickReplyClickListener) {
        this.quickReplyClickListener = quickReplyClickListener;
    }

    public void setSuggesstionsClickListener(@Nullable SuggestionsClickListener suggestionsClickListener) {
        this.suggestionsClickListener = suggestionsClickListener;
    }

    public void setViewForPart(Part part, ViewGroup viewGroup) {
        this.partViewMap.put(part, viewGroup);
    }
}
