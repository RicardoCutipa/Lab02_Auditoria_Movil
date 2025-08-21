package io.intercom.android.sdk.conversation;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s;
import com.intercom.commons.utilities.TimeProvider;
import com.intercom.input.gallery.GalleryImage;
import com.squareup.otto.Subscribe;
import io.intercom.android.nexus.NexusClient;
import io.intercom.android.nexus.NexusEvent;
import io.intercom.android.sdk.Injector;
import io.intercom.android.sdk.Provider;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.actions.Actions;
import io.intercom.android.sdk.annotations.SeenState;
import io.intercom.android.sdk.api.Api;
import io.intercom.android.sdk.blocks.LightboxOpeningImageClickListener;
import io.intercom.android.sdk.blocks.LinkOpeningButtonClickListener;
import io.intercom.android.sdk.blocks.UploadingImageCache;
import io.intercom.android.sdk.blocks.ViewHolderGenerator;
import io.intercom.android.sdk.blocks.function.TimestampAdder;
import io.intercom.android.sdk.blocks.lib.BlockType;
import io.intercom.android.sdk.blocks.lib.Blocks;
import io.intercom.android.sdk.blocks.lib.BlocksViewHolder;
import io.intercom.android.sdk.blocks.lib.models.Author;
import io.intercom.android.sdk.blocks.lib.models.Block;
import io.intercom.android.sdk.blocks.lib.models.BlockAttachment;
import io.intercom.android.sdk.conversation.IntercomLinkPresenter;
import io.intercom.android.sdk.conversation.attribute.AttributeAnimateEndListener;
import io.intercom.android.sdk.conversation.events.AdminIsTypingEvent;
import io.intercom.android.sdk.helpcenter.articles.ArticleStatsArguments;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.identity.UserIdentity;
import io.intercom.android.sdk.metrics.MetricTracker;
import io.intercom.android.sdk.metrics.ops.OpsMetricTracker;
import io.intercom.android.sdk.models.Attachments;
import io.intercom.android.sdk.models.Avatar;
import io.intercom.android.sdk.models.BotIntro;
import io.intercom.android.sdk.models.ComposerSuggestions;
import io.intercom.android.sdk.models.Conversation;
import io.intercom.android.sdk.models.Part;
import io.intercom.android.sdk.models.Participant;
import io.intercom.android.sdk.models.ReplyOption;
import io.intercom.android.sdk.models.Suggestion;
import io.intercom.android.sdk.models.events.ConversationEvent;
import io.intercom.android.sdk.models.events.FormSubmitSuccessEvent;
import io.intercom.android.sdk.models.events.NewConversationEvent;
import io.intercom.android.sdk.models.events.NewTriggerConversationEvent;
import io.intercom.android.sdk.models.events.ReplyEvent;
import io.intercom.android.sdk.models.events.UploadEvent;
import io.intercom.android.sdk.models.events.failure.FormSubmitFailedEvent;
import io.intercom.android.sdk.models.events.failure.NewConversationFailedEvent;
import io.intercom.android.sdk.models.events.failure.ReplyFailedEvent;
import io.intercom.android.sdk.models.events.failure.UploadFailedEvent;
import io.intercom.android.sdk.models.events.realtime.UserContentSeenByAdminEvent;
import io.intercom.android.sdk.state.State;
import io.intercom.android.sdk.store.Selectors;
import io.intercom.android.sdk.store.Store;
import io.intercom.android.sdk.utilities.KeyboardUtils;
import io.intercom.android.sdk.utilities.ViewUtils;
import io.intercom.android.sdk.views.AdminIsTypingView;
import io.intercom.android.sdk.views.AttributeCollectorCardView;
import io.intercom.android.sdk.views.BaseAttributeView;
import io.intercom.android.sdk.views.IntercomLinkView;
import io.intercom.android.sdk.views.decoration.ConversationItemDecoration;
import io.intercom.android.sdk.views.holder.QuickReplyClickListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import o.fe0;
import o.mt;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class ConversationContentPresenter implements IntercomLinkPresenter.IntercomLinkHost, QuickReplyClickListener, SuggestionsClickListener {
    private static final String IMAGE_MIME_TYPE = "image";
    private static final long PART_DISPLAY_DELIVERED_TIMEOUT = TimeUnit.MINUTES.toMillis(1);
    private final ConversationPartAdapter adapter;
    private final Api api;
    private Provider<AppConfig> appConfigProvider;
    private ArticleStatsArguments articleStatsArguments;
    private final Blocks blocks;
    private final BlocksViewHolder blocksAdminViewHolder;
    private final BlocksViewHolder blocksAnnouncementViewHolder;
    private final BlocksViewHolder blocksConversationRatingViewHolder;
    private final BlocksViewHolder blocksLinkListHolder;
    private final BlocksViewHolder blocksLinkViewHolder;
    private final BlocksViewHolder blocksPreviewViewHolder;
    private final BlocksViewHolder blocksUserViewHolder;
    @Nullable
    private BotIntro botIntro;
    private final fe0 bus;
    private final Context context;
    private String conversationId;
    private RecyclerView conversationList;
    private Host host;
    private final IntercomLinkPresenter intercomLinkPresenter;
    private final LinearLayoutManager layoutManager;
    private final MetricTracker metricTracker;
    private final NexusClient nexusClient;
    private final OpsMetricTracker opsMetricTracker;
    private final List<Part> parts;
    private Runnable replyDeliveredUpdater;
    private final SoundPlayer soundPlayer;
    private final Store<State> store;
    private final UploadingImageCache uploadingImageCache;
    private final UserIdentity userIdentity;
    private final Part loadingPart = new Part.Builder().withStyle(Part.LOADING_LAYOUT).build();
    private final TimestampAdder timestampAdder = TimestampAdder.create();
    final List<Part> sendingParts = new ArrayList();
    private final Map<String, AdminIsTypingView> isTypingViews = new mt();

    /* loaded from: classes5.dex */
    public interface Host {
        Conversation getConversation();

        String getConversationId();

        void onConversationCreated(Conversation conversation);

        void onFormSubmitted();
    }

    @VisibleForTesting
    public ConversationContentPresenter(Host host, RecyclerView recyclerView, ConversationPartAdapter conversationPartAdapter, LinearLayoutManager linearLayoutManager, IntercomLinkPresenter intercomLinkPresenter, List<Part> list, SoundPlayer soundPlayer, Blocks blocks, ViewHolderGenerator viewHolderGenerator, UserIdentity userIdentity, Api api, OpsMetricTracker opsMetricTracker, UploadingImageCache uploadingImageCache, Context context, String str, MetricTracker metricTracker, fe0 fe0Var, Store store, NexusClient nexusClient, Provider<AppConfig> provider, ArticleStatsArguments articleStatsArguments) {
        this.host = host;
        this.conversationList = recyclerView;
        this.adapter = conversationPartAdapter;
        this.layoutManager = linearLayoutManager;
        this.intercomLinkPresenter = intercomLinkPresenter;
        this.parts = list;
        this.soundPlayer = soundPlayer;
        this.blocks = blocks;
        this.userIdentity = userIdentity;
        this.api = api;
        this.opsMetricTracker = opsMetricTracker;
        this.uploadingImageCache = uploadingImageCache;
        this.context = context;
        this.conversationId = str;
        this.metricTracker = metricTracker;
        this.bus = fe0Var;
        this.store = store;
        this.nexusClient = nexusClient;
        this.appConfigProvider = provider;
        this.articleStatsArguments = articleStatsArguments;
        this.blocksUserViewHolder = viewHolderGenerator.getUserHolder();
        this.blocksAnnouncementViewHolder = viewHolderGenerator.getContainerCardHolder();
        this.blocksAdminViewHolder = viewHolderGenerator.getAdminHolder();
        this.blocksLinkViewHolder = viewHolderGenerator.getLinkHolder();
        this.blocksConversationRatingViewHolder = viewHolderGenerator.getConversationRatingHolder();
        this.blocksPreviewViewHolder = viewHolderGenerator.getPreviewHolder();
        this.blocksLinkListHolder = viewHolderGenerator.getLinkListHolder();
        conversationPartAdapter.setQuickReplyClickListener(this);
        conversationPartAdapter.setSuggesstionsClickListener(this);
    }

    private Part addSendingPart(List<Block.Builder> list) {
        Part createSendingPart = createSendingPart(list);
        this.sendingParts.add(createSendingPart);
        displaySendingPart(createSendingPart);
        return createSendingPart;
    }

    public static ConversationContentPresenter create(Host host, RecyclerView recyclerView, ConversationPartAdapter conversationPartAdapter, IntercomLinkView intercomLinkView, Provider<AppConfig> provider, Api api, List<Part> list, String str, SoundPlayer soundPlayer, Blocks blocks, UserIdentity userIdentity, OpsMetricTracker opsMetricTracker, Activity activity, Store store, NexusClient nexusClient, ArticleStatsArguments articleStatsArguments) {
        Injector injector = Injector.get();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerView.getContext());
        IntercomLinkPresenter intercomLinkPresenter = new IntercomLinkPresenter(intercomLinkView, provider, api, str, injector.getAppIdentity().appId(), injector.getUserIdentity().getIntercomId(), false);
        UploadingImageCache uploadingImageCache = new UploadingImageCache();
        return new ConversationContentPresenter(host, recyclerView, conversationPartAdapter, linearLayoutManager, intercomLinkPresenter, list, soundPlayer, blocks, new ViewHolderGenerator(uploadingImageCache, api, provider, str, new LightboxOpeningImageClickListener(api), new LinkOpeningButtonClickListener(api), injector.getGson(), injector.getBus(), injector.getMetricTracker(), activity), userIdentity, api, opsMetricTracker, uploadingImageCache, activity, str, injector.getMetricTracker(), injector.getBus(), store, nexusClient, provider, articleStatsArguments);
    }

    private List<Block.Builder> createBlocksForUpload(UploadEvent uploadEvent, Block block) {
        if (uploadEvent.getUpload().getContentType().contains("image")) {
            return Collections.singletonList(block.toBuilder().withType(BlockType.IMAGE.getSerializedName()).withUrl(uploadEvent.getUpload().getPublicUrl()));
        }
        List<BlockAttachment> attachments = block.getAttachments();
        if (attachments.isEmpty()) {
            return Collections.emptyList();
        }
        return Collections.singletonList(block.toBuilder().withAttachments(Collections.singletonList(attachments.get(0).toBuilder().withSize(uploadEvent.getSize()).withId(uploadEvent.getUpload().getId()).build())).withType(BlockType.ATTACHMENTLIST.getSerializedName()));
    }

    private Part createComposerSuggestionsPart(ComposerSuggestions composerSuggestions) {
        Part build = new Part.Builder().withCreatedAt(TimeUnit.MILLISECONDS.toSeconds(TimeProvider.SYSTEM.currentTimeMillis())).withStyle(Part.COMPOSER_SUGGESTIONS_STYLE).build();
        build.setComposerSuggestions(composerSuggestions);
        return build;
    }

    private Part createSendingPart(List<Block.Builder> list) {
        Part build = new Part.Builder().withCreatedAt(TimeUnit.MILLISECONDS.toSeconds(TimeProvider.SYSTEM.currentTimeMillis())).withStyle(Part.CHAT_MESSAGE_STYLE).withBlocks(list).build();
        build.setMessageState(Part.MessageState.SENDING);
        build.setParticipant(getUserParticipant());
        build.setEntranceAnimation(true);
        return build;
    }

    private void displaySendingPart(Part part) {
        this.soundPlayer.playReplySentSound();
        this.parts.add(part);
        this.adapter.setViewForPart(part, this.blocks.createBlocks(part.getBlocks(), this.blocksPreviewViewHolder));
        this.adapter.notifyDataSetChanged();
        smoothScrollToBottom();
    }

    private void hideLoadingIndicator() {
        int indexOf = this.parts.indexOf(this.loadingPart);
        if (indexOf >= 0) {
            this.parts.remove(indexOf);
            this.adapter.notifyItemRemoved(indexOf);
        }
    }

    private void markAsFailed(int i, String str, boolean z) {
        Part.MessageState messageState;
        int positionOfPart = positionOfPart(i, str);
        if (positionOfPart >= 0) {
            Part part = this.parts.get(positionOfPart);
            View childAt = this.adapter.getViewForPart(part).getChildAt(0);
            if (childAt instanceof UploadProgressListener) {
                ((UploadProgressListener) childAt).uploadStopped();
            }
            if (z) {
                messageState = Part.MessageState.UPLOAD_FAILED;
            } else {
                messageState = Part.MessageState.FAILED;
            }
            part.setMessageState(messageState);
            this.adapter.notifyDataSetChanged();
        }
    }

    private int positionOfPart(int i, String str) {
        if (i >= 0 && i < this.parts.size()) {
            if (this.parts.get(i).getId().equals(str)) {
                return i;
            }
            return positionOfPartById(str);
        }
        return -1;
    }

    private int positionOfPartById(String str) {
        for (int size = this.parts.size() - 1; size >= 0; size--) {
            if (this.parts.get(size).getId().equals(str)) {
                return size;
            }
        }
        return -1;
    }

    private void removeSendingPartsIfNeeded() {
        Iterator<Part> it2 = this.sendingParts.iterator();
        while (it2.hasNext()) {
            Part next = it2.next();
            if (next.getUpload() == null) {
                it2.remove();
            } else {
                this.parts.add(next);
            }
        }
    }

    private void retryFailedUpload(Part part) {
        UploadProgressListener uploadProgressListener;
        int positionOfPart = positionOfPart(this.parts.size() - 1, part.getId());
        if (positionOfPart >= 0) {
            uploadProgressListener = (UploadProgressListener) this.adapter.getViewForPart(this.parts.get(positionOfPart)).getChildAt(0);
            uploadProgressListener.uploadStarted();
        } else {
            uploadProgressListener = new UploadProgressListener() { // from class: io.intercom.android.sdk.conversation.ConversationContentPresenter.4
                @Override // io.intercom.android.sdk.conversation.UploadProgressListener
                public void uploadNotice(byte b) {
                }

                @Override // io.intercom.android.sdk.conversation.UploadProgressListener
                public void uploadSmoothEnd() {
                }

                @Override // io.intercom.android.sdk.conversation.UploadProgressListener
                public void uploadStarted() {
                }

                @Override // io.intercom.android.sdk.conversation.UploadProgressListener
                public void uploadStopped() {
                }
            };
        }
        UploadProgressListener uploadProgressListener2 = uploadProgressListener;
        part.setMessageState(Part.MessageState.SENDING);
        List<Part> list = this.parts;
        list.remove(list.indexOf(part));
        this.parts.add(part);
        this.adapter.notifyDataSetChanged();
        this.api.uploadFile(part.getUpload(), positionOfPart, part.getId(), this.uploadingImageCache, uploadProgressListener2, this.context);
    }

    private void showLoadingIndicator() {
        this.parts.add(0, this.loadingPart);
        this.adapter.notifyItemInserted(0);
    }

    private void showRetryDialog(final Part part) {
        new AlertDialog.a(this.conversationList.getContext()).setTitle(R.string.intercom_inbox_error_state_title).setMessage(R.string.intercom_failed_delivery).setPositiveButton(R.string.intercom_retry, new DialogInterface.OnClickListener() { // from class: io.intercom.android.sdk.conversation.ConversationContentPresenter.5
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                ConversationContentPresenter.this.retryTapped(part);
            }
        }).show();
    }

    private void smoothScrollToBottom() {
        this.conversationList.smoothScrollToPosition(this.adapter.getCount() - 1);
    }

    private void startConversationOnServer(List<Block.Builder> list, String str) {
        String str2;
        BotIntro botIntro = this.botIntro;
        if (botIntro != null) {
            str2 = botIntro.getId();
        } else {
            str2 = null;
        }
        this.api.startNewConversation(list, this.parts.size() - 1, str, ((ComposerSuggestions) this.store.select(Selectors.COMPOSER_SUGGESTIONS)).getSuggestions(), str2, this.articleStatsArguments);
    }

    private void updateSendPartOpsMetric() {
        this.opsMetricTracker.trackEvent(OpsMetricTracker.FINISH, OpsMetricTracker.SEND_PART_TIME_TO_COMPLETE_REQUEST);
        this.opsMetricTracker.trackEvent("start", OpsMetricTracker.SEND_PART_TIME_TO_RENDER_RESULT);
        this.conversationList.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: io.intercom.android.sdk.conversation.ConversationContentPresenter.7
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                ConversationContentPresenter.this.opsMetricTracker.trackEvent(OpsMetricTracker.FINISH, OpsMetricTracker.SEND_PART_TIME_TO_RENDER_RESULT);
                ViewUtils.removeGlobalLayoutListener(ConversationContentPresenter.this.conversationList, this);
            }
        });
    }

    public void addBotIntro() {
        BotIntro botIntro = this.store.state().botIntroState().getBotIntro();
        this.botIntro = botIntro;
        if (!BotIntro.BOT_INTRO_NULL.equals(botIntro)) {
            ArrayList arrayList = new ArrayList();
            for (List<Block.Builder> list : this.botIntro.getBlocks()) {
                Part build = new Part.Builder().withBlocks(list).build();
                build.setParticipant(this.botIntro.getBuiltParticipant());
                arrayList.add(build);
            }
            this.parts.addAll(arrayList);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                addViewForPart((Part) it2.next());
            }
            this.adapter.notifyDataSetChanged();
        }
    }

    @Override // io.intercom.android.sdk.conversation.IntercomLinkPresenter.IntercomLinkHost
    public void addBottomPadding(int i) {
        RecyclerView recyclerView = this.conversationList;
        recyclerView.setPadding(recyclerView.getPaddingLeft(), this.conversationList.getPaddingTop(), this.conversationList.getPaddingRight(), this.conversationList.getPaddingBottom() + i);
    }

    public void addComposerSuggestionsPart(ComposerSuggestions composerSuggestions) {
        if (composerSuggestions.getSuggestions().isEmpty()) {
            return;
        }
        Part createComposerSuggestionsPart = createComposerSuggestionsPart(composerSuggestions);
        if (!this.parts.isEmpty()) {
            List<Part> list = this.parts;
            Part part = list.get(list.size() - 1);
            if (Part.COMPOSER_SUGGESTIONS_STYLE.equals(part.getMessageStyle())) {
                this.parts.remove(part);
            }
        }
        this.parts.add(createComposerSuggestionsPart);
        this.adapter.notifyDataSetChanged();
    }

    public void addTemporaryExpectationsMessage() {
        String temporaryExpectationsMessage = this.appConfigProvider.get().getTemporaryExpectationsMessage();
        if (!temporaryExpectationsMessage.isEmpty()) {
            this.parts.add(0, new Part.Builder().withStyle(Part.TEMPORARY_EXPECTATIONS_LAYOUT).withBlocks(Collections.singletonList(new Block.Builder().withText(temporaryExpectationsMessage))).build());
            this.adapter.notifyItemInserted(0);
        }
    }

    @VisibleForTesting
    public void addViewForPart(Part part) {
        if (!"quick_reply".equals(part.getMessageStyle()) && !Part.COMPOSER_SUGGESTIONS_STYLE.equals(part.getMessageStyle())) {
            List<Block> blocks = part.getBlocks();
            if (!part.getAttachments().isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (Attachments attachments : part.getAttachments()) {
                    arrayList.add(new BlockAttachment.Builder().withName(attachments.getName()).withUrl(attachments.getUrl()).withContentType(attachments.getContentType()).build());
                }
                blocks.add(new Block.Builder().withType(BlockType.ATTACHMENTLIST.name()).withAttachments(arrayList).build());
            }
            if (part.getParticipant().isUserWithId(this.userIdentity.getIntercomId())) {
                this.adapter.setViewForPart(part, this.blocks.createBlocks(blocks, this.blocksUserViewHolder));
            } else if (!Part.POST_MESSAGE_STYLE.equals(part.getMessageStyle()) && !Part.NOTE_MESSAGE_STYLE.equals(part.getMessageStyle())) {
                if (part.isLinkCard()) {
                    this.adapter.setViewForPart(part, this.blocks.createBlocks(blocks, this.blocksLinkViewHolder));
                } else if (part.isSingleBlockPartOfType(BlockType.CONVERSATIONRATING)) {
                    this.adapter.setViewForPart(part, this.blocks.createBlocks(blocks, this.blocksConversationRatingViewHolder));
                } else if (part.isSingleBlockPartOfType(BlockType.LINKLIST)) {
                    this.adapter.setViewForPart(part, this.blocks.createBlocks(blocks, this.blocksLinkListHolder));
                } else if (Part.ATTRIBUTE_COLLECTOR_STYLE.equals(part.getMessageStyle())) {
                    LinearLayout linearLayout = new LinearLayout(this.context);
                    linearLayout.setOrientation(1);
                    this.adapter.setViewForPart(part, linearLayout);
                } else {
                    this.adapter.setViewForPart(part, this.blocks.createBlocks(blocks, this.blocksAdminViewHolder));
                }
            } else {
                this.adapter.setViewForPart(part, this.blocks.createBlocks(blocks, this.blocksAnnouncementViewHolder));
            }
        }
    }

    public void cleanup() {
        this.conversationList.removeCallbacks(this.replyDeliveredUpdater);
    }

    public void fetchConversation(final String str) {
        if (!str.isEmpty()) {
            this.opsMetricTracker.trackEvent("start", OpsMetricTracker.LOAD_CONVERSATION_TIME_TO_COMPLETE_REQUEST);
            this.conversationId = str;
            AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: io.intercom.android.sdk.conversation.ConversationContentPresenter.3
                @Override // java.lang.Runnable
                public void run() {
                    ConversationContentPresenter.this.api.getConversation(str, null);
                }
            });
        }
    }

    @Subscribe
    public void formSubmitFailed(FormSubmitFailedEvent formSubmitFailedEvent) {
        ViewGroup viewForPart;
        int positionOfPartById = positionOfPartById(formSubmitFailedEvent.getPartId());
        if (positionOfPartById >= 0 && (viewForPart = this.adapter.getViewForPart(this.parts.get(positionOfPartById))) != null && viewForPart.getChildCount() > 0) {
            int childCount = viewForPart.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewForPart.getChildAt(i);
                String string = this.context.getResources().getString(R.string.intercom_something_went_wrong_try_again);
                BaseAttributeView baseAttributeView = (BaseAttributeView) childAt;
                if (baseAttributeView.getAttribute().getIdentifier().equals(formSubmitFailedEvent.getAttributeIdentifier())) {
                    baseAttributeView.displayEmptyState();
                    baseAttributeView.displayErrorState(string);
                    return;
                }
            }
        }
    }

    @Subscribe
    public void formSubmitSuccess(FormSubmitSuccessEvent formSubmitSuccessEvent) {
        ViewGroup viewForPart;
        int positionOfPartById = positionOfPartById(formSubmitSuccessEvent.getPartId());
        if (positionOfPartById >= 0 && (viewForPart = this.adapter.getViewForPart(this.parts.get(positionOfPartById))) != null && viewForPart.getParent() != null) {
            ViewParent parent = viewForPart.getParent();
            if (parent instanceof AttributeCollectorCardView) {
                AttributeCollectorCardView attributeCollectorCardView = (AttributeCollectorCardView) parent;
                if (attributeCollectorCardView.isExpanded()) {
                    attributeCollectorCardView.animateBack(new AttributeAnimateEndListener(formSubmitSuccessEvent.getConversation(), this.bus));
                    KeyboardUtils.hideKeyboard(attributeCollectorCardView);
                    this.host.onFormSubmitted();
                    return;
                }
                this.bus.post(new ConversationEvent.Builder(formSubmitSuccessEvent.getConversation()).isAttributeUpdated(true).build());
            }
        }
    }

    public Participant getUserParticipant() {
        String intercomId = this.userIdentity.getIntercomId();
        Participant participant = this.host.getConversation().getParticipant(intercomId);
        if (participant == Participant.NULL) {
            return new Participant.Builder().withId(intercomId).build();
        }
        return participant;
    }

    @Override // io.intercom.android.sdk.conversation.IntercomLinkPresenter.IntercomLinkHost
    public boolean isAtBottom() {
        return !this.conversationList.canScrollVertically(1);
    }

    @Subscribe
    public void newConversationFailure(NewConversationFailedEvent newConversationFailedEvent) {
        markAsFailed(newConversationFailedEvent.getPosition(), newConversationFailedEvent.getPartId(), false);
    }

    @Subscribe
    public void newConversationSuccess(NewConversationEvent newConversationEvent) {
        if (!this.parts.isEmpty()) {
            List<Part> list = this.parts;
            if (list.get(list.size() - 1).getId().equals(newConversationEvent.getPartId())) {
                onNewConversation(newConversationEvent);
                this.host.onConversationCreated(newConversationEvent.getConversation());
            }
        }
    }

    @Subscribe
    public void newTriggerConversationSuccess(NewTriggerConversationEvent newTriggerConversationEvent) {
        updateSendPartOpsMetric();
        Conversation conversation = newTriggerConversationEvent.getConversation();
        this.conversationId = conversation.getId();
        this.parts.clear();
        this.sendingParts.clear();
        for (int i = 0; i < conversation.getParts().size(); i++) {
            addViewForPart(conversation.getParts().get(i));
            this.parts.add(conversation.getParts().get(i));
        }
        this.adapter.setConversationId(this.conversationId);
        this.adapter.notifyDataSetChanged();
        this.intercomLinkPresenter.setSolution(conversation.getIntercomLinkSolution());
        this.host.onConversationCreated(newTriggerConversationEvent.getConversation());
        this.store.dispatch(Actions.conversationMarkedAsRead(this.conversationId));
        this.nexusClient.fire(NexusEvent.getConversationSeenEvent(this.conversationId, this.userIdentity.getIntercomId()));
    }

    public synchronized void onAdminStartedTyping(AdminIsTypingEvent adminIsTypingEvent) {
        final String adminId = adminIsTypingEvent.getAdminId();
        if (this.isTypingViews.containsKey(adminId)) {
            this.isTypingViews.get(adminId).renewTypingAnimation();
            return;
        }
        final Part build = new Part.Builder().withParticipantIsAdmin(true).withStyle(Part.ADMIN_IS_TYPING_STYLE).build();
        Participant participant = this.host.getConversation().getParticipant(adminId);
        if (participant == Participant.NULL) {
            participant = Participant.create(adminId, adminIsTypingEvent.getAdminName(), Participant.ADMIN_TYPE, "", Avatar.create(adminIsTypingEvent.getAdminAvatarUrl(), ""), Boolean.FALSE);
        }
        build.setParticipant(participant);
        build.setEntranceAnimation(true);
        boolean isAtBottom = isAtBottom();
        this.parts.add(build);
        Context context = this.conversationList.getContext();
        ViewGroup viewGroup = (LinearLayout) View.inflate(context, R.layout.intercom_blocks_admin_layout, null);
        AdminIsTypingView adminIsTypingView = new AdminIsTypingView(context);
        adminIsTypingView.setListener(new AdminIsTypingView.Listener() { // from class: io.intercom.android.sdk.conversation.ConversationContentPresenter.2
            @Override // io.intercom.android.sdk.views.AdminIsTypingView.Listener
            public void onAdminTypingAnimationEnded(AdminIsTypingView adminIsTypingView2) {
                ConversationContentPresenter.this.onAdminStoppedTyping(adminId, build.getId());
            }
        });
        viewGroup.addView(adminIsTypingView);
        this.isTypingViews.put(adminId, adminIsTypingView);
        this.adapter.setViewForPart(build, viewGroup);
        this.adapter.notifyDataSetChanged();
        if (isAtBottom) {
            smoothScrollToBottom();
        }
    }

    public void onAdminStoppedTyping(String str, String str2) {
        this.isTypingViews.remove(str);
        int positionOfPart = positionOfPart(this.parts.size() - 1, str2);
        if (positionOfPart >= 0) {
            this.parts.remove(positionOfPart);
            this.adapter.notifyDataSetChanged();
        }
    }

    public void onConversationFetched(ConversationEvent conversationEvent, boolean z) {
        this.opsMetricTracker.trackEvent(OpsMetricTracker.FINISH, OpsMetricTracker.LOAD_CONVERSATION_TIME_TO_COMPLETE_REQUEST);
        this.opsMetricTracker.trackEvent("start", OpsMetricTracker.LOAD_CONVERSATION_TIME_TO_RENDER_RESULT);
        Conversation response = conversationEvent.getResponse();
        this.parts.clear();
        if (z) {
            RecyclerView recyclerView = this.conversationList;
            recyclerView.startAnimation(AnimationUtils.loadAnimation(recyclerView.getContext(), R.anim.intercom_conversation_slide_in));
        }
        for (int i = 0; i < response.getParts().size(); i++) {
            Part part = response.getParts().get(i);
            if (i >= response.getParts().size() - 1 || !"quick_reply".equals(part.getMessageStyle())) {
                if (this.adapter.getViewForPart(part) == null) {
                    addViewForPart(part);
                }
                this.parts.add(part);
            }
        }
        removeSendingPartsIfNeeded();
        addTemporaryExpectationsMessage();
        this.timestampAdder.addDayDividers(this.parts);
        this.adapter.notifyDataSetChanged();
        this.intercomLinkPresenter.setSolution(response.getIntercomLinkSolution());
        this.conversationList.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: io.intercom.android.sdk.conversation.ConversationContentPresenter.8
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                ConversationContentPresenter.this.opsMetricTracker.trackEvent(OpsMetricTracker.FINISH, OpsMetricTracker.LOAD_CONVERSATION_TIME_TO_RENDER_RESULT);
                ViewUtils.removeGlobalLayoutListener(ConversationContentPresenter.this.conversationList, this);
            }
        });
    }

    public void onGlobalLayout() {
        this.intercomLinkPresenter.updateIntercomLink(this);
    }

    public void onNewConversation(NewConversationEvent newConversationEvent) {
        updateSendPartOpsMetric();
        Conversation conversation = newConversationEvent.getConversation();
        this.parts.clear();
        addTemporaryExpectationsMessage();
        this.parts.addAll(newConversationEvent.getConversation().getParts());
        for (Part part : this.parts) {
            addViewForPart(part);
        }
        String id = conversation.getId();
        this.conversationId = id;
        this.adapter.setConversationId(id);
        this.sendingParts.clear();
        this.adapter.notifyDataSetChanged();
        this.intercomLinkPresenter.setSolution(conversation.getIntercomLinkSolution());
    }

    public void onNewPartReceived() {
        for (AdminIsTypingView adminIsTypingView : this.isTypingViews.values()) {
            if (adminIsTypingView != null) {
                adminIsTypingView.cancelTypingAnimation();
            }
        }
        smoothScrollToBottom();
    }

    public void onPartClicked(Part part) {
        if (part.getMessageState() == Part.MessageState.FAILED) {
            showRetryDialog(part);
        } else if (part.getMessageState() == Part.MessageState.UPLOAD_FAILED) {
            retryFailedUpload(part);
        }
    }

    public void onProfileScrolled() {
        View view;
        int count = this.adapter.getCount() - 1;
        if (count > 0) {
            view = this.conversationList.getChildAt(count);
        } else {
            view = null;
        }
        this.intercomLinkPresenter.onProfileScrolled(view);
    }

    @Override // io.intercom.android.sdk.views.holder.QuickReplyClickListener
    public void onQuickReplyClicked(Participant participant, Part part, ReplyOption replyOption) {
        Author.Builder builder = new Author.Builder();
        builder.withFirstName(participant.getForename()).withName(participant.getName()).withAvatar(participant.getAvatar().getImageUrl());
        Block.Builder builder2 = new Block.Builder();
        builder2.withText(replyOption.text()).withAuthor(builder.build());
        ArrayList arrayList = new ArrayList();
        arrayList.add(builder2);
        Part addSendingPart = addSendingPart(arrayList);
        this.api.addConversationQuickReply(this.conversationId, part, replyOption.uuid(), positionOfPart(this.parts.size() - 1, addSendingPart.getId()), addSendingPart.getId());
        this.metricTracker.clickedQuickReply(replyOption.uuid(), this.conversationId, part.getId());
    }

    public void onReplyDelivered(ReplyEvent replyEvent) {
        updateSendPartOpsMetric();
        final Part response = replyEvent.getResponse();
        int positionOfPart = positionOfPart(replyEvent.getPosition(), replyEvent.getPartId());
        if (positionOfPart >= 0 && this.parts.get(positionOfPart).isSendingPart()) {
            this.sendingParts.remove(this.parts.remove(positionOfPart));
        }
        if (!this.parts.contains(response)) {
            addViewForPart(response);
            response.setDisplayDelivered(true);
            this.parts.add(response);
            this.adapter.notifyDataSetChanged();
        }
        this.conversationList.removeCallbacks(this.replyDeliveredUpdater);
        Runnable runnable = new Runnable() { // from class: io.intercom.android.sdk.conversation.ConversationContentPresenter.6
            @Override // java.lang.Runnable
            public void run() {
                response.setDisplayDelivered(false);
                ConversationContentPresenter.this.adapter.notifyDataSetChanged();
            }
        };
        this.replyDeliveredUpdater = runnable;
        this.conversationList.postDelayed(runnable, PART_DISPLAY_DELIVERED_TIMEOUT);
    }

    @Override // io.intercom.android.sdk.conversation.SuggestionsClickListener
    public void onSuggestionClicked(Part part, Suggestion suggestion) {
        Block.Builder builder = new Block.Builder();
        builder.withText(suggestion.getText());
        this.parts.clear();
        ArrayList arrayList = new ArrayList();
        arrayList.add(builder);
        Part addSendingPart = addSendingPart(arrayList);
        String uuid = UUID.randomUUID().toString();
        this.store.dispatch(Actions.composerSuggestionSelected(uuid));
        this.api.triggerInboundCustomBot(addSendingPart, suggestion.getUuid(), positionOfPart(this.parts.size() - 1, addSendingPart.getId()), uuid);
        this.metricTracker.clickedComposerSuggestion(suggestion.getUuid(), this.conversationId, part.getId());
    }

    @Subscribe
    public void onUserContentSeenByAdmin(UserContentSeenByAdminEvent userContentSeenByAdminEvent) {
        if (userContentSeenByAdminEvent.getConversationId().equals(this.conversationId) && !this.parts.isEmpty()) {
            boolean z = false;
            for (int size = this.parts.size() - 1; size >= 0; size--) {
                Part part = this.parts.get(size);
                if (!z && !part.isAdmin()) {
                    part.setSeenByAdmin(SeenState.SEEN);
                    z = true;
                } else {
                    part.setSeenByAdmin(SeenState.HIDE);
                }
            }
            this.adapter.notifyDataSetChanged();
        }
    }

    public void playSoundForNewAdminPart(List<Part> list) {
        for (Part part : list) {
            if (part.isAdmin()) {
                if (part.getParticipant().isBot().booleanValue()) {
                    this.soundPlayer.playOperatorReceivedSound();
                    return;
                } else {
                    this.soundPlayer.playMessageReceivedSound();
                    return;
                }
            }
        }
    }

    @Subscribe
    public void replyFailure(ReplyFailedEvent replyFailedEvent) {
        markAsFailed(replyFailedEvent.getPosition(), replyFailedEvent.getPartId(), replyFailedEvent.isUpload());
        this.soundPlayer.playReplyFailedSound();
    }

    public void retryTapped(Part part) {
        part.setMessageState(Part.MessageState.SENDING);
        this.parts.remove(part);
        this.parts.add(part);
        this.adapter.notifyDataSetChanged();
        List<Block> blocks = part.getBlocks();
        int size = blocks.size();
        ArrayList arrayList = new ArrayList(blocks.size());
        for (int i = 0; i < size; i++) {
            arrayList.add(blocks.get(i).toBuilder());
        }
        sendPart(arrayList);
    }

    public void scrollToBottom() {
        this.conversationList.scrollToPosition(this.adapter.getCount() - 1);
    }

    public void scrollToTop() {
        this.conversationList.scrollToPosition(0);
    }

    public void sendPart(List<Block.Builder> list) {
        this.opsMetricTracker.trackEvent(OpsMetricTracker.FINISH, OpsMetricTracker.SEND_PART_TIME_TO_PROCESS_ACTION);
        this.opsMetricTracker.trackEvent("start", OpsMetricTracker.SEND_PART_TIME_TO_COMPLETE_REQUEST);
        Part addSendingPart = addSendingPart(list);
        if (TextUtils.isEmpty(this.conversationId)) {
            startConversationOnServer(list, addSendingPart.getId());
        } else {
            this.api.replyToConversation(this.conversationId, list, this.parts.size() - 1, addSendingPart.getId(), false);
        }
    }

    public void setup() {
        this.opsMetricTracker.trackEvent(OpsMetricTracker.FINISH, OpsMetricTracker.LOAD_CONVERSATION_TIME_TO_PROCESS_ACTION);
        this.conversationList.setLayoutManager(this.layoutManager);
        this.conversationList.setAdapter(this.adapter);
        RecyclerView recyclerView = this.conversationList;
        recyclerView.addItemDecoration(new ConversationItemDecoration(recyclerView.getContext(), this.parts));
        ((s) this.conversationList.getItemAnimator()).W(false);
        this.conversationList.setNestedScrollingEnabled(true);
        this.conversationList.setVisibility(0);
        this.conversationList.addOnScrollListener(new RecyclerView.q() { // from class: io.intercom.android.sdk.conversation.ConversationContentPresenter.1
            @Override // androidx.recyclerview.widget.RecyclerView.q
            public void onScrollStateChanged(RecyclerView recyclerView2, int i) {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.q
            public void onScrolled(RecyclerView recyclerView2, int i, int i2) {
                ConversationContentPresenter.this.intercomLinkPresenter.updateIntercomLink(ConversationContentPresenter.this);
            }
        });
        this.intercomLinkPresenter.setup(this);
    }

    public void showContentView() {
        hideLoadingIndicator();
        this.conversationList.setVisibility(0);
    }

    public void showErrorView() {
        hideLoadingIndicator();
        this.conversationList.setVisibility(8);
    }

    public void showLoadingView() {
        showLoadingIndicator();
        this.conversationList.setVisibility(0);
    }

    public void smoothScrollToTop() {
        this.conversationList.smoothScrollToPosition(0);
    }

    @Subscribe
    public void uploadFailure(UploadFailedEvent uploadFailedEvent) {
        markAsFailed(uploadFailedEvent.getPosition(), uploadFailedEvent.getPartId(), true);
        this.soundPlayer.playReplyFailedSound();
    }

    public void uploadImage(List<Block.Builder> list, GalleryImage galleryImage) {
        Part addSendingPart = addSendingPart(list);
        addSendingPart.setUpload(galleryImage);
        this.api.uploadFile(galleryImage, this.parts.size() - 1, addSendingPart.getId(), this.uploadingImageCache, (UploadProgressListener) this.adapter.getViewForPart(addSendingPart).getChildAt(0), this.context);
    }

    @Subscribe
    public void uploadSuccess(UploadEvent uploadEvent) {
        String tempPartId = uploadEvent.getTempPartId();
        int positionOfPart = positionOfPart(uploadEvent.getTempPartPosition(), tempPartId);
        if (positionOfPart < 0) {
            return;
        }
        Part part = this.parts.get(positionOfPart);
        if (!part.getBlocks().isEmpty() && tempPartId.equals(part.getId())) {
            List<Block.Builder> createBlocksForUpload = createBlocksForUpload(uploadEvent, part.getBlocks().get(0));
            if (TextUtils.isEmpty(this.conversationId)) {
                startConversationOnServer(createBlocksForUpload, tempPartId);
            } else {
                this.api.replyToConversation(this.conversationId, createBlocksForUpload, positionOfPart, part.getId(), true);
            }
        }
    }
}
