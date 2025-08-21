package io.intercom.android.sdk.conversation.attribute;

import android.animation.Animator;
import io.intercom.android.sdk.models.Conversation;
import io.intercom.android.sdk.models.events.ConversationEvent;
import o.fe0;
/* loaded from: classes5.dex */
public class AttributeAnimateEndListener implements Animator.AnimatorListener {
    private final fe0 bus;
    private final Conversation conversation;

    public AttributeAnimateEndListener(Conversation conversation, fe0 fe0Var) {
        this.conversation = conversation;
        this.bus = fe0Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.bus.post(new ConversationEvent.Builder(this.conversation).isAttributeUpdated(true).build());
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
