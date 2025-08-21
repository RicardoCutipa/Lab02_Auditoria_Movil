package com.snaptube.premium.views;

import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.preference.SwitchPreferenceCompat;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.premium.R;
import o.r26;
/* loaded from: classes4.dex */
public class HighlightSwitchPreference extends SwitchPreferenceCompat {
    public boolean U;
    public boolean V;

    public HighlightSwitchPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.U = true;
    }

    public final void O0(View view) {
        int color = ContextCompat.getColor(view.getContext(), R.color.color_tool_bar_bg_End);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(view, TtmlNode.ATTR_TTS_BACKGROUND_COLOR, new ArgbEvaluator(), 0, Integer.valueOf(color), 0, Integer.valueOf(color), 0);
        ofObject.setDuration(3000L);
        ofObject.start();
    }

    @Override // androidx.preference.SwitchPreferenceCompat, androidx.preference.Preference
    public void P(r26 r26Var) {
        super.P(r26Var);
        if (this.V && this.U) {
            O0(r26Var.itemView);
            this.U = false;
        }
    }
}
