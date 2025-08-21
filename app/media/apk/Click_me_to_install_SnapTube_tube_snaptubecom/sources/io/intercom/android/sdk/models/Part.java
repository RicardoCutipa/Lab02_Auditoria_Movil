package io.intercom.android.sdk.models;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.intercom.input.gallery.GalleryImage;
import io.intercom.android.sdk.annotations.SeenState;
import io.intercom.android.sdk.blocks.lib.BlockType;
import io.intercom.android.sdk.blocks.lib.models.Block;
import io.intercom.android.sdk.models.Attachments;
import io.intercom.android.sdk.models.ComposerSuggestions;
import io.intercom.android.sdk.models.EventData;
import io.intercom.android.sdk.models.Form;
import io.intercom.android.sdk.models.ReactionReply;
import io.intercom.android.sdk.models.ReplyOption;
import io.intercom.android.sdk.utilities.NullSafety;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
/* loaded from: classes5.dex */
public class Part implements Parcelable {
    public static final String ADMIN_IS_TYPING_STYLE = "admin_is_typing_style";
    public static final String ATTRIBUTE_COLLECTOR_STYLE = "attribute_collector";
    public static final String CHAT_MESSAGE_STYLE = "chat";
    public static final String COMPOSER_SUGGESTIONS_STYLE = "composer_suggestions_style";
    public static final String DAY_DIVIDER_STYLE = "day_divider_style";
    public static final String LEGACY_ANNOUNCEMENT_STYLE = "announcement";
    public static final String LEGACY_SMALL_ANNOUNCEMENT_STYLE = "small-announcement";
    public static final String LOADING_LAYOUT = "loading_layout_style";
    public static final String NOTE_MESSAGE_STYLE = "note";
    public static final String POST_MESSAGE_STYLE = "post";
    public static final String QUICK_REPLY_STYLE = "quick_reply";
    public static final String TEMPORARY_EXPECTATIONS_LAYOUT = "temporary_expectations_style";
    private final List<Attachments> attachments;
    private final List<Block> blocks;
    private String clientAssignedUuid;
    private ComposerSuggestions composerSuggestions;
    private final long createdAt;
    private final DeliveryOption deliveryOption;
    private boolean displayDelivered;
    private boolean entranceAnimation;
    private final EventData eventData;
    private final Form form;
    private final String id;
    private final boolean isInitialMessage;
    private MessageState messageState;
    private final String messageStyle;
    private Participant participant;
    private String participantId;
    private final boolean participantIsAdmin;
    private final ReactionReply reactionReply;
    private final List<ReplyOption> replyOptions;
    private String seenByAdmin;
    private final String summary;
    @Nullable
    private GalleryImage uploadImage;
    public static final Part NULL = new Part(new Builder());
    public static final Parcelable.Creator<Part> CREATOR = new Parcelable.Creator<Part>() { // from class: io.intercom.android.sdk.models.Part.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Part createFromParcel(Parcel parcel) {
            return new Part(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Part[] newArray(int i) {
            return new Part[i];
        }
    };

    /* loaded from: classes5.dex */
    public static final class Builder {
        @Nullable
        List<Attachments.Builder> attachments;
        @Nullable
        List<Block.Builder> body;
        @Nullable
        String client_assigned_uuid;
        @Nullable
        ComposerSuggestions.Builder composer_suggestions;
        long created_at;
        @Nullable
        String delivery_option;
        @Nullable
        EventData.Builder event_data;
        @Nullable
        Form.Builder form;
        @Nullable
        String id;
        boolean is_initial_message;
        @Nullable
        String message_style;
        @Nullable
        String participant_id;
        boolean participant_is_admin;
        @Nullable
        ReactionReply.Builder reactions_reply;
        @Nullable
        List<ReplyOption.Builder> reply_options;
        @Nullable
        String seen_by_admin;
        @Nullable
        String summary;

        public Part build() {
            return new Part(this);
        }

        public Builder withBlocks(List<Block.Builder> list) {
            this.body = list;
            return this;
        }

        public Builder withClientAssignedUuid(String str) {
            this.client_assigned_uuid = str;
            return this;
        }

        public Builder withComposerSuggestions(ComposerSuggestions.Builder builder) {
            this.composer_suggestions = builder;
            return this;
        }

        public Builder withCreatedAt(long j) {
            this.created_at = j;
            return this;
        }

        public Builder withForm(Form.Builder builder) {
            this.form = builder;
            return this;
        }

        public Builder withId(String str) {
            this.id = str;
            return this;
        }

        public Builder withParticipantIsAdmin(boolean z) {
            this.participant_is_admin = z;
            return this;
        }

        public Builder withReplyOptions(List<ReplyOption.Builder> list) {
            this.reply_options = list;
            return this;
        }

        public Builder withStyle(String str) {
            this.message_style = str;
            return this;
        }
    }

    /* loaded from: classes5.dex */
    public enum DeliveryOption {
        FULL,
        SUMMARY,
        BADGE
    }

    /* loaded from: classes5.dex */
    public enum MessageState {
        SENDING,
        FAILED,
        UPLOAD_FAILED,
        NORMAL
    }

    private static DeliveryOption convertDeliveryOption(@Nullable String str) {
        if (str == null) {
            return DeliveryOption.SUMMARY;
        }
        try {
            return DeliveryOption.valueOf(str.toUpperCase());
        } catch (IllegalArgumentException unused) {
            return DeliveryOption.SUMMARY;
        }
    }

    public static String convertLegacyMessageStyle(@Nullable String str) {
        if (LEGACY_ANNOUNCEMENT_STYLE.equals(str)) {
            return POST_MESSAGE_STYLE;
        }
        if (LEGACY_SMALL_ANNOUNCEMENT_STYLE.equals(str)) {
            return NOTE_MESSAGE_STYLE;
        }
        if (ADMIN_IS_TYPING_STYLE.equals(str)) {
            return ADMIN_IS_TYPING_STYLE;
        }
        if (DAY_DIVIDER_STYLE.equals(str)) {
            return DAY_DIVIDER_STYLE;
        }
        if (LOADING_LAYOUT.equals(str)) {
            return LOADING_LAYOUT;
        }
        if ("quick_reply".equals(str)) {
            return "quick_reply";
        }
        if (ATTRIBUTE_COLLECTOR_STYLE.equals(str)) {
            return ATTRIBUTE_COLLECTOR_STYLE;
        }
        if (COMPOSER_SUGGESTIONS_STYLE.equals(str)) {
            return COMPOSER_SUGGESTIONS_STYLE;
        }
        if (TEMPORARY_EXPECTATIONS_LAYOUT.equals(str)) {
            return TEMPORARY_EXPECTATIONS_LAYOUT;
        }
        return CHAT_MESSAGE_STYLE;
    }

    private static boolean nextPartFromSameParticipant(Part part, Part part2) {
        return part.getParticipantId().equals(part2.getParticipantId());
    }

    public static boolean shouldConcatenate(Part part, Part part2) {
        if (DAY_DIVIDER_STYLE.equals(part.getMessageStyle()) || part.isLinkCard() || part.isEvent().booleanValue() || part2.isEvent().booleanValue() || part2.isQuickReplyOnly().booleanValue() || Math.abs(part2.getCreatedAt() - part.getCreatedAt()) >= TimeUnit.MINUTES.toSeconds(3L) || !nextPartFromSameParticipant(part, part2) || part2.getCreatedAt() == 0) {
            return false;
        }
        return true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Part) {
            return this.id.equals(((Part) obj).id);
        }
        return false;
    }

    public List<Attachments> getAttachments() {
        return this.attachments;
    }

    public List<Block> getBlocks() {
        return this.blocks;
    }

    public ComposerSuggestions getComposerSuggestions() {
        return this.composerSuggestions;
    }

    public long getCreatedAt() {
        return this.createdAt;
    }

    public DeliveryOption getDeliveryOption() {
        return this.deliveryOption;
    }

    public EventData getEventData() {
        return this.eventData;
    }

    public Form getForm() {
        return this.form;
    }

    public String getId() {
        return this.id;
    }

    public Block getLinkBlock() {
        return this.blocks.get(0);
    }

    public MessageState getMessageState() {
        return this.messageState;
    }

    public String getMessageStyle() {
        return this.messageStyle;
    }

    public Participant getParticipant() {
        return this.participant;
    }

    public String getParticipantId() {
        return this.participantId;
    }

    public ReactionReply getReactionReply() {
        return this.reactionReply;
    }

    public List<ReplyOption> getReplyOptions() {
        return this.replyOptions;
    }

    public String getSeenByAdmin() {
        if (this.participantIsAdmin) {
            return SeenState.HIDE;
        }
        return this.seenByAdmin;
    }

    public String getSummary() {
        return this.summary;
    }

    @Nullable
    public GalleryImage getUpload() {
        return this.uploadImage;
    }

    public String getUuid() {
        return this.clientAssignedUuid;
    }

    public boolean hasAttachments() {
        return !this.attachments.isEmpty();
    }

    public boolean hasEntranceAnimation() {
        return this.entranceAnimation;
    }

    public int hashCode() {
        return this.id.hashCode();
    }

    public boolean isAdmin() {
        return this.participantIsAdmin;
    }

    public boolean isDisplayDelivered() {
        return this.displayDelivered;
    }

    public Boolean isEvent() {
        return Boolean.valueOf(!this.eventData.getEventAsPlainText().isEmpty());
    }

    public boolean isGifOnlyPart() {
        if (this.blocks.size() != 1 || TextUtils.isEmpty(this.blocks.get(0).getAttribution())) {
            return false;
        }
        return true;
    }

    public boolean isInitialMessage() {
        return this.isInitialMessage;
    }

    public boolean isLinkCard() {
        if (isSingleBlockPartOfType(BlockType.LINK) && CHAT_MESSAGE_STYLE.equals(this.messageStyle)) {
            return true;
        }
        return false;
    }

    public boolean isLinkList() {
        if (isSingleBlockPartOfType(BlockType.LINKLIST) && CHAT_MESSAGE_STYLE.equals(this.messageStyle)) {
            return true;
        }
        return false;
    }

    public boolean isMessagePart() {
        if (!POST_MESSAGE_STYLE.equals(this.messageStyle) && !NOTE_MESSAGE_STYLE.equals(this.messageStyle) && !CHAT_MESSAGE_STYLE.equals(this.messageStyle)) {
            return false;
        }
        return true;
    }

    @VisibleForTesting
    public Boolean isQuickReplyOnly() {
        boolean z;
        if (this.replyOptions.size() > 0 && this.blocks.size() == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public boolean isReply() {
        return !this.isInitialMessage;
    }

    public boolean isSendingPart() {
        return getMessageState().equals(MessageState.SENDING);
    }

    public boolean isSingleBlockPartOfType(BlockType blockType) {
        if (this.blocks.size() != 1 || this.blocks.get(0).getType() != blockType) {
            return false;
        }
        return true;
    }

    public boolean isUser() {
        return !isAdmin();
    }

    public void setComposerSuggestions(ComposerSuggestions composerSuggestions) {
        this.composerSuggestions = composerSuggestions;
    }

    public void setDisplayDelivered(boolean z) {
        this.displayDelivered = z;
    }

    public void setEntranceAnimation(boolean z) {
        this.entranceAnimation = z;
    }

    public void setMessageState(MessageState messageState) {
        this.messageState = messageState;
    }

    public void setParticipant(Participant participant) {
        this.participant = participant;
        this.participantId = participant.getId();
    }

    public void setSeenByAdmin(String str) {
        this.seenByAdmin = str;
    }

    public void setUpload(GalleryImage galleryImage) {
        this.uploadImage = galleryImage;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.participantId);
        parcel.writeByte(this.participantIsAdmin ? (byte) 1 : (byte) 0);
        parcel.writeList(this.blocks);
        parcel.writeList(this.attachments);
        parcel.writeList(this.replyOptions);
        parcel.writeString(this.messageStyle);
        parcel.writeLong(this.createdAt);
        parcel.writeString(this.summary);
        if (ReactionReply.isNull(this.reactionReply)) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeValue(this.reactionReply);
        }
        parcel.writeString(this.seenByAdmin);
        parcel.writeValue(this.participant);
        parcel.writeValue(this.eventData);
        parcel.writeByte(this.isInitialMessage ? (byte) 1 : (byte) 0);
        parcel.writeString(this.deliveryOption.name());
        parcel.writeValue(this.form);
        parcel.writeValue(this.composerSuggestions);
    }

    public Part() {
        this(new Builder());
    }

    private Part(Builder builder) {
        ReactionReply build;
        String str = builder.id;
        this.id = str == null ? UUID.randomUUID().toString() : str;
        this.participantId = NullSafety.valueOrEmpty(builder.participant_id);
        this.participantIsAdmin = builder.participant_is_admin;
        this.summary = NullSafety.valueOrEmpty(builder.summary);
        this.createdAt = builder.created_at;
        this.messageStyle = convertLegacyMessageStyle(builder.message_style);
        this.deliveryOption = convertDeliveryOption(builder.delivery_option);
        this.blocks = new ArrayList();
        List<Block.Builder> list = builder.body;
        if (list != null) {
            for (Block.Builder builder2 : list) {
                this.blocks.add(builder2.build());
            }
        }
        ReactionReply.Builder builder3 = builder.reactions_reply;
        if (builder3 == null) {
            build = ReactionReply.NULL;
        } else {
            build = builder3.build();
        }
        this.reactionReply = build;
        String str2 = builder.seen_by_admin;
        this.seenByAdmin = str2 == null ? SeenState.HIDE : str2;
        this.attachments = new ArrayList();
        List<Attachments.Builder> list2 = builder.attachments;
        if (list2 != null) {
            for (Attachments.Builder builder4 : list2) {
                this.attachments.add(builder4.build());
            }
        }
        EventData.Builder builder5 = builder.event_data;
        this.eventData = builder5 == null ? EventData.NULL : builder5.build();
        this.participant = Participant.NULL;
        this.displayDelivered = false;
        this.entranceAnimation = false;
        this.isInitialMessage = builder.is_initial_message;
        this.messageState = MessageState.NORMAL;
        this.replyOptions = new ArrayList();
        List<ReplyOption.Builder> list3 = builder.reply_options;
        if (list3 != null) {
            for (ReplyOption.Builder builder6 : list3) {
                this.replyOptions.add(builder6.build());
            }
        }
        Form.Builder builder7 = builder.form;
        this.form = builder7 == null ? Form.NULL : builder7.build();
        ComposerSuggestions.Builder builder8 = builder.composer_suggestions;
        this.composerSuggestions = builder8 == null ? ComposerSuggestions.NULL : builder8.build();
        this.clientAssignedUuid = NullSafety.valueOrEmpty(builder.client_assigned_uuid);
    }

    private Part(Parcel parcel) {
        this.id = parcel.readString();
        this.participantId = parcel.readString();
        this.participantIsAdmin = parcel.readByte() != 0;
        ArrayList arrayList = new ArrayList();
        this.blocks = arrayList;
        parcel.readList(arrayList, Block.class.getClassLoader());
        ArrayList arrayList2 = new ArrayList();
        this.attachments = arrayList2;
        parcel.readList(arrayList2, Attachments.class.getClassLoader());
        ArrayList arrayList3 = new ArrayList();
        this.replyOptions = arrayList3;
        parcel.readList(arrayList3, ReplyOption.class.getClassLoader());
        this.messageStyle = parcel.readString();
        this.createdAt = parcel.readLong();
        this.summary = parcel.readString();
        if (parcel.readByte() == 0) {
            this.reactionReply = ReactionReply.NULL;
        } else {
            this.reactionReply = (ReactionReply) parcel.readValue(ReactionReply.class.getClassLoader());
        }
        this.seenByAdmin = parcel.readString();
        this.participant = (Participant) parcel.readValue(Participant.class.getClassLoader());
        this.eventData = (EventData) parcel.readValue(EventData.class.getClassLoader());
        this.isInitialMessage = parcel.readByte() != 0;
        this.deliveryOption = convertDeliveryOption(parcel.readString());
        this.form = (Form) parcel.readValue(Form.class.getClassLoader());
        this.composerSuggestions = (ComposerSuggestions) parcel.readValue(ComposerSuggestions.class.getClassLoader());
    }
}
