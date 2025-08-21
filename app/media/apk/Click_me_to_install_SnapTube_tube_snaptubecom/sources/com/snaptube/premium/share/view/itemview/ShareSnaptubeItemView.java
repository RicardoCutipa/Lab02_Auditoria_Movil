package com.snaptube.premium.share.view.itemview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.snaptube.premium.R;
import com.snaptube.premium.share.view.itemview.ShareSnaptubeItemView;
import o.hs3;
import o.y77;
/* loaded from: classes4.dex */
public class ShareSnaptubeItemView extends ConstraintLayout {
    public y77 A;
    public a B;
    public hs3 z;

    /* loaded from: classes4.dex */
    public interface a {
        void a(y77 y77Var);
    }

    public ShareSnaptubeItemView(Context context) {
        super(context);
        o0(context);
    }

    private void o0(Context context) {
        this.z = hs3.b(LayoutInflater.from(context), this);
        setOnClickListener(new View.OnClickListener() { // from class: o.a87
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShareSnaptubeItemView.this.p0(view);
            }
        });
    }

    public void n0(y77 y77Var) {
        this.A = y77Var;
        if (y77Var != null) {
            this.z.d.setText(y77Var.d);
            this.z.b.setBackgroundColor(y77Var.b);
            this.z.c.setImageResource(y77Var.c);
            return;
        }
        this.z.d.setText("");
        this.z.c.setImageBitmap(null);
        this.z.b.setBackgroundColor(getResources().getColor(R.color.share_background_color));
    }

    public final /* synthetic */ void p0(View view) {
        a aVar = this.B;
        if (aVar != null) {
            aVar.a(this.A);
        }
    }

    public void setOnItemClickListener(a aVar) {
        this.B = aVar;
    }

    public ShareSnaptubeItemView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        o0(context);
    }

    public ShareSnaptubeItemView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        o0(context);
    }
}
