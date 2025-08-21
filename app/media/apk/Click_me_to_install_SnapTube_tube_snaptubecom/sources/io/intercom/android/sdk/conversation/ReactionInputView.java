package io.intercom.android.sdk.conversation;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.intercom.commons.utilities.DeviceUtils;
import com.intercom.commons.utilities.ScreenUtils;
import com.intercom.twig.Twig;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.logger.LumberMill;
import io.intercom.android.sdk.models.Reaction;
import io.intercom.android.sdk.models.ReactionReply;
import io.intercom.android.sdk.utilities.ColorUtils;
import io.intercom.android.sdk.utilities.IntercomCoilKt;
import java.util.ArrayList;
import java.util.List;
import o.dk3;
import o.zw7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes5.dex */
public class ReactionInputView extends LinearLayout {
    private static final float REACTION_SCALE = 2.5f;
    private static final int VIBRATION_DURATION_MS = 10;
    private final ColorFilter deselectedFilter;
    Integer highlightedViewIndex;
    private ReactionListener listener;
    private ReactionReply reactionReply;
    private final List<ImageView> reactionViews;
    int reactionsLoaded;
    private final View.OnTouchListener touchListener;
    private final Twig twig;
    private final Vibrator vibrator;

    public ReactionInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void resetView() {
        removeAllViews();
        this.reactionViews.clear();
    }

    public void deselectViewAtIndex(int i) {
        ImageView imageView = this.reactionViews.get(i);
        imageView.animate().setInterpolator(new OvershootInterpolator(0.6f)).scaleX(1.0f).scaleY(1.0f).setDuration(200L).start();
        imageView.setColorFilter(this.deselectedFilter);
    }

    public Integer getCurrentSelectedIndex() {
        for (int i = 0; i < getChildCount(); i++) {
            Integer reactionIndex = this.reactionReply.getReactionIndex();
            Reaction reaction = this.reactionReply.getReactionSet().get(i);
            if (reactionIndex == null || reactionIndex.equals(Integer.valueOf(reaction.getIndex()))) {
                return Integer.valueOf(i);
            }
        }
        return null;
    }

    public void handleTouchUp() {
        Reaction reaction;
        Integer num = this.highlightedViewIndex;
        if (num != null && num.intValue() >= 0 && this.highlightedViewIndex.intValue() < this.reactionReply.getReactionSet().size() && (reaction = this.reactionReply.getReactionSet().get(this.highlightedViewIndex.intValue())) != null && (this.reactionReply.getReactionIndex() == null || reaction.getIndex() != this.reactionReply.getReactionIndex().intValue())) {
            this.reactionReply.setReactionIndex(reaction.getIndex());
            ReactionListener reactionListener = this.listener;
            if (reactionListener != null) {
                reactionListener.onReactionSelected(reaction);
            }
        }
        highlightSelectedReaction();
        this.highlightedViewIndex = null;
    }

    public void highlightSelectedReaction() {
        for (int i = 0; i < getChildCount(); i++) {
            Integer reactionIndex = this.reactionReply.getReactionIndex();
            Reaction reaction = this.reactionReply.getReactionSet().get(i);
            if (reactionIndex != null && !reactionIndex.equals(Integer.valueOf(reaction.getIndex()))) {
                deselectViewAtIndex(i);
            } else {
                selectViewAtIndex(1.0f, i);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setOnTouchListener(this.touchListener);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setOnTouchListener(null);
    }

    public void preloadReactionImages(ReactionReply reactionReply) {
        for (Reaction reaction : reactionReply.getReactionSet()) {
            IntercomCoilKt.loadIntercomImage(getContext(), new dk3.a(getContext()).d(reaction.getImageUrl()).a());
        }
    }

    public void selectViewAtIndex(float f, int i) {
        ImageView imageView = this.reactionViews.get(i);
        imageView.animate().setInterpolator(new OvershootInterpolator(2.0f)).scaleX(f).scaleY(f).setDuration(200L).start();
        imageView.clearColorFilter();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v3 */
    public void setUpReactions(ReactionReply reactionReply, final boolean z, ReactionListener reactionListener) {
        final Context context = getContext();
        this.reactionReply = reactionReply;
        this.listener = reactionListener;
        resetView();
        List<Reaction> reactionSet = reactionReply.getReactionSet();
        final int size = reactionSet.size();
        ?? r11 = 0;
        int i = 0;
        while (i < reactionSet.size()) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setClipChildren(r11);
            frameLayout.setClipToPadding(r11);
            frameLayout.setLayoutParams(new LinearLayout.LayoutParams(r11, -1, 1.0f));
            final ImageView imageView = new ImageView(context);
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.intercom_reaction_size);
            imageView.setLayoutParams(new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize, 17));
            imageView.setPivotY(getResources().getDimensionPixelSize(R.dimen.intercom_reaction_offset));
            imageView.setPivotX(dimensionPixelSize / 2);
            this.reactionViews.add(imageView);
            frameLayout.addView(imageView);
            Reaction reaction = reactionSet.get(i);
            IntercomCoilKt.loadIntercomImage(context, new dk3.a(context).x(new zw7() { // from class: io.intercom.android.sdk.conversation.ReactionInputView.1
                @Override // o.zw7
                public void onError(@Nullable Drawable drawable) {
                }

                @Override // o.zw7
                public void onStart(@Nullable Drawable drawable) {
                }

                @Override // o.zw7
                public void onSuccess(@NotNull Drawable drawable) {
                    imageView.setImageDrawable(drawable);
                    ReactionInputView reactionInputView = ReactionInputView.this;
                    int i2 = reactionInputView.reactionsLoaded + 1;
                    reactionInputView.reactionsLoaded = i2;
                    if (i2 == size) {
                        if (z) {
                            reactionInputView.setVisibility(0);
                            ReactionInputView reactionInputView2 = ReactionInputView.this;
                            reactionInputView2.setY(reactionInputView2.getHeight() + ScreenUtils.dpToPx(60.0f, context));
                            ReactionInputView.this.animate().setInterpolator(new OvershootInterpolator(0.6f)).translationY(0.0f).setDuration(300L).start();
                            return;
                        }
                        reactionInputView.setVisibility(0);
                    }
                }
            }).d(reaction.getImageUrl()).a());
            Integer reactionIndex = reactionReply.getReactionIndex();
            if (reactionIndex != null && !reactionIndex.equals(Integer.valueOf(reaction.getIndex()))) {
                deselectViewAtIndex(i);
            }
            addView(frameLayout);
            i++;
            r11 = 0;
        }
    }

    @SuppressLint({"MissingPermission"})
    public void vibrateForSelection() {
        if (DeviceUtils.hasPermission(getContext(), "android.permission.VIBRATE")) {
            this.vibrator.vibrate(10L);
        }
    }

    public ReactionInputView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.twig = LumberMill.getLogger();
        this.highlightedViewIndex = null;
        this.reactionsLoaded = 0;
        this.touchListener = new View.OnTouchListener() { // from class: io.intercom.android.sdk.conversation.ReactionInputView.2
            private final Rect touchRect = new Rect();

            private void handleTouchMove(MotionEvent motionEvent) {
                ReactionInputView.this.getHitRect(this.touchRect);
                if (this.touchRect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                    for (int i2 = 0; i2 < ReactionInputView.this.getChildCount(); i2++) {
                        ReactionInputView.this.getChildAt(i2).getHitRect(this.touchRect);
                        if (this.touchRect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            Integer num = ReactionInputView.this.highlightedViewIndex;
                            if (num == null || num.intValue() != i2) {
                                ReactionInputView.this.vibrateForSelection();
                                ReactionInputView.this.selectViewAtIndex(ReactionInputView.REACTION_SCALE, i2);
                            }
                            ReactionInputView reactionInputView = ReactionInputView.this;
                            Integer num2 = reactionInputView.highlightedViewIndex;
                            if (num2 == null) {
                                Integer currentSelectedIndex = reactionInputView.getCurrentSelectedIndex();
                                if (currentSelectedIndex != null && currentSelectedIndex.intValue() != i2) {
                                    ReactionInputView.this.deselectViewAtIndex(currentSelectedIndex.intValue());
                                }
                            } else if (num2.intValue() != i2) {
                                ReactionInputView reactionInputView2 = ReactionInputView.this;
                                reactionInputView2.deselectViewAtIndex(reactionInputView2.highlightedViewIndex.intValue());
                            }
                            ReactionInputView.this.highlightedViewIndex = Integer.valueOf(i2);
                        }
                    }
                    return;
                }
                ReactionInputView reactionInputView3 = ReactionInputView.this;
                if (reactionInputView3.highlightedViewIndex != null) {
                    reactionInputView3.highlightSelectedReaction();
                }
                ReactionInputView.this.highlightedViewIndex = null;
            }

            /* JADX WARN: Code restructure failed: missing block: B:6:0x000a, code lost:
                if (r3 != 2) goto L6;
             */
            @Override // android.view.View.OnTouchListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public boolean onTouch(android.view.View r3, android.view.MotionEvent r4) {
                /*
                    r2 = this;
                    int r3 = r4.getActionMasked()
                    r0 = 1
                    if (r3 == 0) goto L13
                    if (r3 == r0) goto Ld
                    r1 = 2
                    if (r3 == r1) goto L13
                    goto L16
                Ld:
                    io.intercom.android.sdk.conversation.ReactionInputView r3 = io.intercom.android.sdk.conversation.ReactionInputView.this
                    r3.handleTouchUp()
                    goto L16
                L13:
                    r2.handleTouchMove(r4)
                L16:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: io.intercom.android.sdk.conversation.ReactionInputView.AnonymousClass2.onTouch(android.view.View, android.view.MotionEvent):boolean");
            }
        };
        this.reactionViews = new ArrayList();
        setVisibility(8);
        if (isInEditMode()) {
            this.vibrator = null;
        } else {
            this.vibrator = (Vibrator) context.getSystemService("vibrator");
        }
        this.deselectedFilter = ColorUtils.newGreyscaleFilter();
    }
}
