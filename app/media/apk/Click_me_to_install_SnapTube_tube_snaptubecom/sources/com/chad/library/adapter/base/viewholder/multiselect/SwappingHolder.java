package com.chad.library.adapter.base.viewholder.multiselect;

import android.animation.AnimatorInflater;
import android.animation.StateListAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.StateSet;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.R$attr;
import com.chad.library.R$anim;
/* loaded from: classes2.dex */
public class SwappingHolder extends MultiSelectorBindingHolder implements SelectableHolder {
    private Drawable mDefaultModeBackgroundDrawable;
    private StateListAnimator mDefaultModeStateListAnimator;
    private boolean mIsSelectable;
    private MultiSelector mMultiSelector;
    private Drawable mSelectionModeBackgroundDrawable;
    private StateListAnimator mSelectionModeStateListAnimator;

    public SwappingHolder(View view, MultiSelector multiSelector) {
        super(view, multiSelector);
        this.mIsSelectable = false;
        this.mMultiSelector = multiSelector;
        setSelectionModeStateListAnimator(getRaiseStateListAnimator(view.getContext()));
        setDefaultModeStateListAnimator(view.getStateListAnimator());
        setSelectionModeBackgroundDrawable(getAccentStateDrawable(view.getContext()));
        setDefaultModeBackgroundDrawable(view.getBackground());
    }

    private static Drawable getAccentStateDrawable(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R$attr.colorAccent, typedValue, true);
        ColorDrawable colorDrawable = new ColorDrawable(typedValue.data);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16843518}, colorDrawable);
        stateListDrawable.addState(StateSet.WILD_CARD, null);
        return stateListDrawable;
    }

    private static StateListAnimator getRaiseStateListAnimator(Context context) {
        return AnimatorInflater.loadStateListAnimator(context, R$anim.raise);
    }

    private void refreshChrome() {
        Drawable drawable;
        StateListAnimator stateListAnimator;
        if (this.mIsSelectable) {
            drawable = this.mSelectionModeBackgroundDrawable;
        } else {
            drawable = this.mDefaultModeBackgroundDrawable;
        }
        this.itemView.setBackgroundDrawable(drawable);
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        if (this.mIsSelectable) {
            stateListAnimator = this.mSelectionModeStateListAnimator;
        } else {
            stateListAnimator = this.mDefaultModeStateListAnimator;
        }
        this.itemView.setStateListAnimator(stateListAnimator);
        if (stateListAnimator != null) {
            stateListAnimator.jumpToCurrentState();
        }
    }

    public Drawable getDefaultModeBackgroundDrawable() {
        return this.mDefaultModeBackgroundDrawable;
    }

    public StateListAnimator getDefaultModeStateListAnimator() {
        return this.mDefaultModeStateListAnimator;
    }

    public Drawable getSelectionModeBackgroundDrawable() {
        return this.mSelectionModeBackgroundDrawable;
    }

    public StateListAnimator getSelectionModeStateListAnimator() {
        return this.mSelectionModeStateListAnimator;
    }

    @Override // com.chad.library.adapter.base.viewholder.multiselect.SelectableHolder
    public boolean isActivated() {
        return this.itemView.isActivated();
    }

    @Override // com.chad.library.adapter.base.viewholder.multiselect.SelectableHolder
    public boolean isSelectable() {
        return this.mIsSelectable;
    }

    @Override // com.chad.library.adapter.base.viewholder.multiselect.SelectableHolder
    public void setActivated(boolean z) {
        this.itemView.setActivated(z);
    }

    public void setDefaultModeBackgroundDrawable(Drawable drawable) {
        this.mDefaultModeBackgroundDrawable = drawable;
        if (!this.mIsSelectable) {
            this.itemView.setBackgroundDrawable(drawable);
        }
    }

    public void setDefaultModeStateListAnimator(int i) {
        setDefaultModeStateListAnimator(AnimatorInflater.loadStateListAnimator(this.itemView.getContext(), i));
    }

    @Override // com.chad.library.adapter.base.viewholder.multiselect.SelectableHolder
    public void setSelectable(boolean z) {
        boolean z2;
        if (z != this.mIsSelectable) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.mIsSelectable = z;
        if (z2) {
            refreshChrome();
        }
    }

    public void setSelectionModeBackgroundDrawable(Drawable drawable) {
        this.mSelectionModeBackgroundDrawable = drawable;
        if (this.mIsSelectable) {
            this.itemView.setBackgroundDrawable(drawable);
        }
    }

    public void setSelectionModeStateListAnimator(StateListAnimator stateListAnimator) {
        this.mSelectionModeStateListAnimator = stateListAnimator;
    }

    public void setSelectionModeStateListAnimator(int i) {
        setSelectionModeStateListAnimator(AnimatorInflater.loadStateListAnimator(this.itemView.getContext(), i));
    }

    public void setDefaultModeStateListAnimator(StateListAnimator stateListAnimator) {
        this.mDefaultModeStateListAnimator = stateListAnimator;
    }

    public SwappingHolder(View view) {
        this(view, null);
    }
}
