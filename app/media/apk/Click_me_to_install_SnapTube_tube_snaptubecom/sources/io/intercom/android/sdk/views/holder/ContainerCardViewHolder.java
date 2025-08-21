package io.intercom.android.sdk.views.holder;

import android.content.ClipboardManager;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.Provider;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.models.Part;
import io.intercom.android.sdk.utilities.Phrase;
import io.intercom.android.sdk.views.LockableScrollView;
/* loaded from: classes5.dex */
public class ContainerCardViewHolder extends BlocksPartViewHolder {
    private Provider<AppConfig> appConfigProvider;
    @Nullable
    ImageView arrowExpander;
    private final View fade;
    final LockableScrollView lockableScrollView;
    private final TextView title;
    private final int viewType;

    public ContainerCardViewHolder(View view, int i, ConversationListener conversationListener, @Nullable ClipboardManager clipboardManager, boolean z, Provider<AppConfig> provider) {
        super(view, conversationListener, clipboardManager);
        this.viewType = i;
        this.appConfigProvider = provider;
        this.title = (TextView) view.findViewById(R.id.intercom_container_card_title);
        this.fade = view.findViewById(R.id.intercom_container_fade_view);
        LockableScrollView lockableScrollView = (LockableScrollView) view.findViewById(R.id.cell_content);
        this.lockableScrollView = lockableScrollView;
        lockableScrollView.setScrollingEnabled(false);
        if (i == 3) {
            if (z) {
                this.arrowExpander = (ImageView) view.findViewById(R.id.expand_arrow);
            }
            lockableScrollView.setExpanded(!z);
        } else {
            lockableScrollView.setExpanded(false);
        }
        final View findViewById = view.findViewById(R.id.cellLayout);
        findViewById.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: io.intercom.android.sdk.views.holder.ContainerCardViewHolder.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                findViewById.getViewTreeObserver().removeOnPreDrawListener(this);
                ContainerCardViewHolder.this.setupViews();
                return false;
            }
        });
    }

    private boolean contentIsOverflowing() {
        if (this.lockableScrollView.getChildAt(0).getMeasuredHeight() <= this.lockableScrollView.getMaxHeight()) {
            return false;
        }
        return true;
    }

    private void layoutForCollapsedNoteWithArrow() {
        int i;
        ImageView imageView = this.arrowExpander;
        int i2 = 0;
        if (imageView != null) {
            if (contentIsOverflowing()) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
            this.arrowExpander.setScaleY(1.0f);
        }
        View view = this.fade;
        if (!contentIsOverflowing()) {
            i2 = 4;
        }
        view.setVisibility(i2);
    }

    private void layoutForExpandedNoteWithArrow() {
        int i;
        ImageView imageView = this.arrowExpander;
        if (imageView != null) {
            if (contentIsOverflowing()) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
            this.arrowExpander.setScaleY(-1.0f);
        }
        this.fade.setVisibility(4);
    }

    private void layoutForExpandedNoteWithoutArrow() {
        ImageView imageView = this.arrowExpander;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        this.fade.setVisibility(4);
    }

    private void layoutForPost() {
        int i;
        ImageView imageView = this.arrowExpander;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        View view = this.fade;
        if (contentIsOverflowing()) {
            i = 0;
        } else {
            i = 4;
        }
        view.setVisibility(i);
    }

    private void runOnMainThread(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            this.lockableScrollView.post(runnable);
        }
    }

    @Override // io.intercom.android.sdk.views.holder.ConversationPartViewHolder
    public void bind(Part part, ViewGroup viewGroup) {
        ViewGroup upHolderBlocks = setUpHolderBlocks(part, this.cellLayout, this.bubble, viewGroup);
        showAvatar(part.getParticipant(), this.networkAvatar, this.appConfigProvider.get());
        this.title.setText(Phrase.from(this.title.getContext(), R.string.intercom_teammate_from_company).put("name", part.getParticipant().getForename()).put("company", this.appConfigProvider.get().getName()).format());
        checkForEntranceAnimation(this.viewType, part, this.networkAvatar, this.cellLayout, upHolderBlocks);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int adapterPosition = getAdapterPosition();
        if (adapterPosition != -1) {
            this.conversationListener.onContainerCardClicked(adapterPosition, this);
        }
    }

    @Override // io.intercom.android.sdk.views.holder.BlocksPartViewHolder, android.view.View.OnLongClickListener
    public /* bridge */ /* synthetic */ boolean onLongClick(View view) {
        return super.onLongClick(view);
    }

    public void setupViews() {
        if (this.viewType == 2) {
            layoutForPost();
        } else if (this.arrowExpander == null) {
            layoutForExpandedNoteWithoutArrow();
        } else if (this.lockableScrollView.isExpanded()) {
            layoutForExpandedNoteWithArrow();
        } else {
            layoutForCollapsedNoteWithArrow();
        }
    }

    public void toggleExpanded() {
        runOnMainThread(new Runnable() { // from class: io.intercom.android.sdk.views.holder.ContainerCardViewHolder.2
            @Override // java.lang.Runnable
            public void run() {
                ImageView imageView = ContainerCardViewHolder.this.arrowExpander;
                if (imageView != null && imageView.getVisibility() == 0) {
                    ContainerCardViewHolder.this.lockableScrollView.toggleExpanded();
                    ContainerCardViewHolder.this.setupViews();
                }
            }
        });
    }
}
