package io.intercom.android.sdk.views.holder;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.recyclerview.widget.RecyclerView;
import com.intercom.commons.utilities.HtmlCompat;
import com.intercom.twig.Twig;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.blocks.lib.BlockType;
import io.intercom.android.sdk.blocks.lib.models.Block;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.logger.LumberMill;
import io.intercom.android.sdk.models.Part;
import io.intercom.android.sdk.models.Participant;
import io.intercom.android.sdk.utilities.AvatarUtils;
import io.intercom.android.sdk.views.AdminIsTypingView;
import io.intercom.android.sdk.views.ExpandableLayout;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public abstract class BlocksPartViewHolder extends RecyclerView.a0 implements View.OnClickListener, View.OnLongClickListener, ConversationPartViewHolder {
    @Nullable
    final ExpandableLayout bubble;
    protected final ViewGroup cellLayout;
    @Nullable
    private final ClipboardManager clipboardManager;
    private final String clipboardMessage;
    final ConversationListener conversationListener;
    final ImageView networkAvatar;
    private final Twig twig;

    /* renamed from: io.intercom.android.sdk.views.holder.BlocksPartViewHolder$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$intercom$android$sdk$blocks$lib$BlockType;

        static {
            int[] iArr = new int[BlockType.values().length];
            $SwitchMap$io$intercom$android$sdk$blocks$lib$BlockType = iArr;
            try {
                iArr[BlockType.SUBHEADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$intercom$android$sdk$blocks$lib$BlockType[BlockType.HEADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$intercom$android$sdk$blocks$lib$BlockType[BlockType.CODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$intercom$android$sdk$blocks$lib$BlockType[BlockType.PARAGRAPH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$intercom$android$sdk$blocks$lib$BlockType[BlockType.LINK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$intercom$android$sdk$blocks$lib$BlockType[BlockType.UNORDEREDLIST.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$io$intercom$android$sdk$blocks$lib$BlockType[BlockType.ORDEREDLIST.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public BlocksPartViewHolder(View view, ConversationListener conversationListener) {
        this(view, conversationListener, null);
    }

    private static void appendLine(SpannableStringBuilder spannableStringBuilder, @Nullable CharSequence charSequence) {
        if (charSequence != null && charSequence.length() != 0) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append(charSequence);
        }
    }

    @VisibleForTesting
    public static String getPartText(Part part) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (Block block : part.getBlocks()) {
            switch (AnonymousClass1.$SwitchMap$io$intercom$android$sdk$blocks$lib$BlockType[block.getType().ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    appendLine(spannableStringBuilder, HtmlCompat.fromHtml(block.getText()));
                    break;
                case 5:
                    appendLine(spannableStringBuilder, block.getUrl());
                    break;
                case 6:
                case 7:
                    for (String str : block.getItems()) {
                        appendLine(spannableStringBuilder, str);
                    }
                    break;
            }
        }
        if (spannableStringBuilder.length() == 0) {
            return part.getSummary();
        }
        return spannableStringBuilder.toString();
    }

    private void setUpRowFocusRules(View view, Part part, ExpandableLayout expandableLayout) {
        if (expandableLayout == null) {
            return;
        }
        expandableLayout.setAlpha(1.0f);
        if (Part.MessageState.FAILED == part.getMessageState() || Part.MessageState.UPLOAD_FAILED == part.getMessageState()) {
            ((ViewGroup) view).setDescendantFocusability(393216);
        }
    }

    public void checkForEntranceAnimation(int i, Part part, ImageView imageView, View view, ViewGroup viewGroup) {
        if (part.hasEntranceAnimation()) {
            if (i == 5) {
                part.setEntranceAnimation(false);
                imageView.setAlpha(0.0f);
                imageView.setScaleX(0.5f);
                imageView.setScaleY(0.5f);
                imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(300L).setStartDelay(100L).start();
                view.setAlpha(0.0f);
                view.setScaleX(0.5f);
                view.setScaleY(0.5f);
                view.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(300L).setStartDelay(150L).start();
                ((AdminIsTypingView) viewGroup.getChildAt(0)).beginAnimation();
            } else if (Part.MessageState.SENDING == part.getMessageState()) {
                part.setEntranceAnimation(false);
                view.setAlpha(0.0f);
                view.setTranslationY(view.getTranslationY() + 100.0f);
                view.animate().setStartDelay(100L).alpha(1.0f).translationYBy(-100.0f).start();
            }
        }
    }

    public boolean isSingleCardPart(Part part) {
        List<Block> blocks = part.getBlocks();
        if (blocks.size() != 1) {
            return false;
        }
        Block block = blocks.get(0);
        if (block.getType() != BlockType.MESSENGERCARD || TextUtils.isEmpty(block.getFallbackUrl())) {
            return false;
        }
        return true;
    }

    public boolean onLongClick(View view) {
        int adapterPosition;
        if (this.clipboardManager == null || (adapterPosition = getAdapterPosition()) == -1) {
            return false;
        }
        try {
            this.clipboardManager.setPrimaryClip(ClipData.newPlainText("message", getPartText(this.conversationListener.getPart(adapterPosition))));
            Toast.makeText(this.itemView.getContext(), this.clipboardMessage, 0).show();
            return true;
        } catch (Exception e) {
            this.twig.internal(e.getMessage());
            return false;
        }
    }

    public ViewGroup setUpHolderBlocks(Part part, ViewGroup viewGroup, ExpandableLayout expandableLayout, ViewGroup viewGroup2) {
        viewGroup.setVisibility(0);
        if (viewGroup2.getParent() != null) {
            ((ViewGroup) viewGroup2.getParent()).removeView(viewGroup2);
        }
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        viewGroup.addView(viewGroup2, 0);
        setUpRowFocusRules(this.itemView, part, expandableLayout);
        return viewGroup2;
    }

    public void showAvatar(Participant participant, ImageView imageView, AppConfig appConfig) {
        imageView.setVisibility(0);
        AvatarUtils.loadAvatarIntoView(participant.getAvatar(), imageView, appConfig);
    }

    public void updateAvatarMarginForCard(Part part) {
        boolean z;
        int i;
        Resources resources = this.networkAvatar.getContext().getResources();
        int i2 = 0;
        if (!part.isLinkCard() && !part.isLinkList() && !isSingleCardPart(part)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            i = (int) resources.getDimension(R.dimen.intercom_card_shadow_bottom_margin);
        } else {
            i = 0;
        }
        if (!z) {
            i2 = (int) resources.getDimension(R.dimen.intercom_conversation_row_icon_spacer);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.networkAvatar.getLayoutParams();
        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, i2, i);
    }

    public BlocksPartViewHolder(View view, ConversationListener conversationListener, @Nullable ClipboardManager clipboardManager) {
        super(view);
        this.twig = LumberMill.getLogger();
        this.conversationListener = conversationListener;
        this.clipboardManager = clipboardManager;
        this.clipboardMessage = view.getContext().getString(R.string.intercom_copied_to_clipboard);
        this.networkAvatar = (ImageView) view.findViewById(R.id.avatarView);
        this.cellLayout = (ViewGroup) view.findViewById(R.id.cellLayout);
        this.bubble = (ExpandableLayout) view.findViewById(R.id.intercom_bubble);
        view.setOnClickListener(this);
        view.setOnLongClickListener(this);
    }
}
