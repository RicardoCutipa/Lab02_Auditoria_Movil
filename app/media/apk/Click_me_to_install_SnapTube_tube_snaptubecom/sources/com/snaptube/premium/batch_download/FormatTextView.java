package com.snaptube.premium.batch_download;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public class FormatTextView extends ConstraintLayout {
    public TextView A;
    public Format z;

    public FormatTextView(Context context) {
        super(context);
        m0();
    }

    private void m0() {
        LayoutInflater.from(getContext()).inflate(R.layout.format_text_view, (ViewGroup) this, true);
        this.A = (TextView) findViewById(R.id.format_text);
    }

    public Format getFormat() {
        return this.z;
    }

    public void setActived(boolean z) {
        int i;
        int i2;
        TextView textView = this.A;
        if (z) {
            i = R.drawable.bg_block_accent_round_corner_12;
        } else {
            i = R.drawable.bg_block_content_round_corner_12;
        }
        textView.setBackgroundResource(i);
        TextView textView2 = this.A;
        Resources resources = getResources();
        if (z) {
            i2 = R.color.black;
        } else {
            i2 = R.color.text_primary_color;
        }
        textView2.setTextColor(resources.getColor(i2));
    }

    public void setFormat(Format format) {
        this.z = format;
        this.A.setText(format.getAlias());
    }

    public FormatTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m0();
    }

    public FormatTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m0();
    }
}
