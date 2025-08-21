package io.intercom.android.sdk.blocks;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.app.AlertDialog;
import com.intercom.commons.utilities.ScreenUtils;
import io.intercom.android.sdk.Provider;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.api.Api;
import io.intercom.android.sdk.blocks.lib.interfaces.ConversationRatingBlock;
import io.intercom.android.sdk.blocks.lib.models.BlockMetadata;
import io.intercom.android.sdk.blocks.lib.models.ConversationRating;
import io.intercom.android.sdk.blocks.lib.models.ConversationRatingOption;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.utilities.BackgroundUtils;
import io.intercom.android.sdk.utilities.ColorUtils;
import io.intercom.android.sdk.utilities.FontUtils;
import io.intercom.android.sdk.utilities.IntercomCoilKt;
import io.intercom.android.sdk.views.ButtonSelector;
import java.util.ArrayList;
import java.util.List;
import o.dk3;
/* loaded from: classes5.dex */
public class ConversationRatingCard implements ConversationRatingBlock {
    private static final long ANIMATION_DURATION_MS = 200;
    private static final float DESELECTED_RATING_SCALE = 1.0f;
    private static final float DIALOG_HORIZONTAL_MARGIN = 16.0f;
    private static final float RATING_HORIZONTAL_PADDING = 17.0f;
    private static final float RATING_VERTICAL_PADDING = 14.0f;
    private static final float SELECTED_RATING_SCALE = 1.2f;
    private final Api api;
    private final Provider<AppConfig> appConfigProvider;
    private final String conversationId;
    private ConversationRating conversationRating;
    private LinearLayout rootLayout;
    private final View.OnClickListener ratingClickListener = new View.OnClickListener() { // from class: io.intercom.android.sdk.blocks.ConversationRatingCard.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int indexOf = ConversationRatingCard.this.ratingViews.indexOf(view);
            if (indexOf != -1 && ConversationRatingCard.this.ratingViews.size() == ConversationRatingCard.this.conversationRating.getOptions().size()) {
                ConversationRatingCard conversationRatingCard = ConversationRatingCard.this;
                conversationRatingCard.rateConversation(conversationRatingCard.conversationRating, ConversationRatingCard.this.conversationRating.getOptions().get(indexOf));
                ConversationRatingCard.this.updateSelectedRating();
            }
        }
    };
    private final List<ImageView> ratingViews = new ArrayList();
    private final ColorFilter deselectedFilter = ColorUtils.newGreyscaleFilter();

    public ConversationRatingCard(Api api, String str, Provider<AppConfig> provider) {
        this.api = api;
        this.conversationId = str;
        this.appConfigProvider = provider;
    }

    private View createConversationRatingBlock(ConversationRating conversationRating, ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        this.ratingViews.clear();
        this.conversationRating = conversationRating;
        this.rootLayout = (LinearLayout) LayoutInflater.from(context).inflate(R.layout.intercom_conversation_rating_block, viewGroup, false);
        updateViewVisibility();
        android.widget.Button button = (android.widget.Button) this.rootLayout.findViewById(R.id.intercom_rating_tell_us_more_button);
        BackgroundUtils.setBackground(button, new ButtonSelector(context, R.drawable.intercom_border, this.appConfigProvider.get().getPrimaryColor()));
        FontUtils.setRobotoMediumTypeface(button);
        button.setOnClickListener(new View.OnClickListener() { // from class: io.intercom.android.sdk.blocks.ConversationRatingCard.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ConversationRatingCard.this.showRemarkDialog(view.getContext());
            }
        });
        setupRatingsLayout();
        updateSelectedRating();
        return this.rootLayout;
    }

    private void deselectView(ImageView imageView) {
        imageView.animate().setInterpolator(new OvershootInterpolator(0.6f)).scaleX(DESELECTED_RATING_SCALE).scaleY(DESELECTED_RATING_SCALE).setDuration(ANIMATION_DURATION_MS).start();
        imageView.setColorFilter(this.deselectedFilter);
    }

    @Nullable
    private ConversationRatingOption findSelectedOption() {
        for (ConversationRatingOption conversationRatingOption : this.conversationRating.getOptions()) {
            if (conversationRatingOption.getIndex().equals(this.conversationRating.getRatingIndex())) {
                return conversationRatingOption;
            }
        }
        return null;
    }

    private static String imageUrlForUnicode(String str) {
        return "https://js.intercomcdn.com/images/stickers/" + str + ".png";
    }

    private void selectView(float f, ImageView imageView) {
        imageView.animate().setInterpolator(new OvershootInterpolator(2.0f)).scaleX(f).scaleY(f).setDuration(ANIMATION_DURATION_MS).start();
        imageView.clearColorFilter();
    }

    private void setupRatingsLayout() {
        LinearLayout linearLayout = (LinearLayout) this.rootLayout.findViewById(R.id.intercom_rating_options_layout);
        Context context = this.rootLayout.getContext();
        int dpToPx = ScreenUtils.dpToPx(RATING_VERTICAL_PADDING, context);
        int dpToPx2 = ScreenUtils.dpToPx(RATING_HORIZONTAL_PADDING, context);
        for (int i = 0; i < this.conversationRating.getOptions().size(); i++) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setClipChildren(false);
            frameLayout.setClipToPadding(false);
            frameLayout.setLayoutParams(new LinearLayout.LayoutParams(0, -1, DESELECTED_RATING_SCALE));
            ImageView imageView = new ImageView(context);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.intercom_conversation_rating_size);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize, 17);
            layoutParams.setMargins(dpToPx2, dpToPx, dpToPx2, dpToPx);
            imageView.setLayoutParams(layoutParams);
            imageView.setLongClickable(false);
            IntercomCoilKt.loadIntercomImage(context, new dk3.a(context).d(imageUrlForUnicode(this.conversationRating.getOptions().get(i).getUnicode())).v(imageView).a());
            imageView.setOnClickListener(this.ratingClickListener);
            frameLayout.addView(imageView);
            linearLayout.addView(frameLayout);
            this.ratingViews.add(imageView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showRemarkDialog(Context context) {
        AlertDialog.a aVar = new AlertDialog.a(context);
        aVar.setTitle(R.string.intercom_tell_us_more);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int dpToPx = ScreenUtils.dpToPx(DIALOG_HORIZONTAL_MARGIN, context);
        layoutParams.setMargins(dpToPx, 0, dpToPx, 0);
        final EditText editText = new EditText(context);
        editText.getBackground().mutate().setColorFilter(this.appConfigProvider.get().getPrimaryColor(), PorterDuff.Mode.SRC_ATOP);
        editText.setLayoutParams(layoutParams);
        linearLayout.addView(editText);
        aVar.setView(linearLayout);
        aVar.setPositiveButton(17039370, new DialogInterface.OnClickListener() { // from class: io.intercom.android.sdk.blocks.ConversationRatingCard.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                String obj = editText.getText().toString();
                ConversationRatingCard conversationRatingCard = ConversationRatingCard.this;
                conversationRatingCard.addRemarkToConversation(conversationRatingCard.conversationRating, obj);
            }
        });
        aVar.setNegativeButton(17039360, new DialogInterface.OnClickListener() { // from class: io.intercom.android.sdk.blocks.ConversationRatingCard.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        });
        final AlertDialog create = aVar.create();
        create.show();
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.intercom.android.sdk.blocks.ConversationRatingCard.5
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                if (z && create.getWindow() != null) {
                    create.getWindow().setSoftInputMode(5);
                }
            }
        });
        create.getButton(-1).setTextColor(this.appConfigProvider.get().getPrimaryColor());
        create.getButton(-2).setTextColor(this.appConfigProvider.get().getPrimaryColor());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSelectedRating() {
        if (this.conversationRating.getOptions().size() != this.ratingViews.size()) {
            return;
        }
        for (int i = 0; i < this.conversationRating.getOptions().size(); i++) {
            ConversationRatingOption conversationRatingOption = this.conversationRating.getOptions().get(i);
            ImageView imageView = this.ratingViews.get(i);
            if (this.conversationRating.getRatingIndex().intValue() == -1) {
                selectView(DESELECTED_RATING_SCALE, imageView);
            } else if (this.conversationRating.getRatingIndex().equals(conversationRatingOption.getIndex())) {
                selectView(SELECTED_RATING_SCALE, imageView);
            } else {
                deselectView(imageView);
            }
        }
    }

    private void updateViewVisibility() {
        boolean z;
        int i;
        int i2;
        int i3;
        if (this.rootLayout == null) {
            return;
        }
        int i4 = 0;
        if (this.conversationRating.getRatingIndex().intValue() != -1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !TextUtils.isEmpty(this.conversationRating.getRemark());
        TextView textView = (TextView) this.rootLayout.findViewById(R.id.rate_your_conversation_text_view);
        if (z2) {
            i = 8;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
        LinearLayout linearLayout = (LinearLayout) this.rootLayout.findViewById(R.id.intercom_rating_options_layout);
        if (z2) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        linearLayout.setVisibility(i2);
        android.widget.Button button = (android.widget.Button) this.rootLayout.findViewById(R.id.intercom_rating_tell_us_more_button);
        if (z && !z2) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        button.setVisibility(i3);
        LinearLayout linearLayout2 = (LinearLayout) this.rootLayout.findViewById(R.id.intercom_you_rated_layout);
        if (!z2) {
            i4 = 8;
        }
        linearLayout2.setVisibility(i4);
        ConversationRatingOption findSelectedOption = findSelectedOption();
        if (findSelectedOption != null) {
            ImageView imageView = (ImageView) this.rootLayout.findViewById(R.id.intercom_you_rated_image_view);
            IntercomCoilKt.loadIntercomImage(imageView.getContext(), new dk3.a(imageView.getContext()).d(imageUrlForUnicode(findSelectedOption.getUnicode())).v(imageView).a());
        }
    }

    @Override // io.intercom.android.sdk.blocks.lib.interfaces.ConversationRatingBlock
    public View addConversationRatingBlock(ConversationRating conversationRating, BlockMetadata blockMetadata, ViewGroup viewGroup) {
        return createConversationRatingBlock(conversationRating, viewGroup);
    }

    @VisibleForTesting
    public void addRemarkToConversation(ConversationRating conversationRating, String str) {
        if (!TextUtils.isEmpty(conversationRating.getRemark())) {
            return;
        }
        conversationRating.setRemark(str);
        this.api.addConversationRatingRemark(this.conversationId, str);
        updateViewVisibility();
    }

    @VisibleForTesting
    public void rateConversation(ConversationRating conversationRating, ConversationRatingOption conversationRatingOption) {
        if (conversationRating.getRatingIndex().equals(conversationRatingOption.getIndex())) {
            return;
        }
        conversationRating.setRatingIndex(conversationRatingOption.getIndex().intValue());
        this.api.rateConversation(this.conversationId, conversationRatingOption.getIndex().intValue());
        updateViewVisibility();
    }
}
