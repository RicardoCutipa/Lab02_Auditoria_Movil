package com.wandoujia.base.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.snaptube.premium.base.ui.R$drawable;
import com.wandoujia.base.R$id;
import com.wandoujia.base.R$string;
import o.z35;
/* loaded from: classes4.dex */
public class CommonErrorView extends LinearLayout {
    public ImageView a;
    public TextView b;
    public View c;
    public TextView d;

    public CommonErrorView(Context context) {
        super(context);
    }

    private void setErrorCause(CharSequence charSequence) {
        TextView textView = this.b;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    private void setErrorTip(CharSequence charSequence) {
        TextView textView = this.d;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public final void a() {
        this.a = (ImageView) findViewById(R$id.iv_error);
        this.b = (TextView) findViewById(R$id.tv_error_cause);
        this.d = (TextView) findViewById(R$id.tv_error_tip);
        this.c = findViewById(R$id.vpn_ad_container);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        a();
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        findViewById(R$id.tv_retry).setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i == 0) {
            if (!z35.B(getContext())) {
                this.a.setImageResource(R$drawable.ic_icon_offline);
                setErrorCause(getContext().getText(R$string.offline_tips));
            } else {
                this.a.setImageResource(R$drawable.ic_pic_overload);
                setErrorCause(getContext().getText(R$string.other_error_tips));
            }
            setErrorTip(getContext().getString(R$string.network_check_tips2));
            this.c.setVisibility(8);
        }
        super.setVisibility(i);
    }

    public CommonErrorView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CommonErrorView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
