package com.snaptube.premium.share.view.itemview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.snaptube.premium.R;
import o.ib8;
import o.jk1;
import o.ms3;
import o.y67;
/* loaded from: classes4.dex */
public class SysShareItemView extends LinearLayout {
    public y67 a;
    public b b;
    public ms3 c;

    /* loaded from: classes4.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SysShareItemView.this.b != null) {
                SysShareItemView.this.b.a(SysShareItemView.this.a);
            }
        }
    }

    /* loaded from: classes4.dex */
    public interface b {
        void a(y67 y67Var);
    }

    public SysShareItemView(Context context) {
        super(context);
        d(context);
    }

    public void c(y67 y67Var, b bVar) {
        this.a = y67Var;
        this.b = bVar;
        this.c.b.setBackgroundColor(0);
        if (y67Var != null) {
            if (y67Var.c != null) {
                this.c.b.setImageDrawable(y67Var.f(getContext()));
                this.c.c.setText(y67Var.d(getContext().getPackageManager()));
                return;
            }
            this.c.b.setImageResource(y67Var.a);
            this.c.b.setBackgroundColor(getContext().getResources().getColor(R.color.grey));
            this.c.c.setText(y67Var.b);
            return;
        }
        this.c.c.setText("");
        this.c.b.setImageBitmap(null);
    }

    public final void d(Context context) {
        setOrientation(1);
        this.c = ms3.b(LayoutInflater.from(context), this);
        setLayoutParams(new ViewGroup.LayoutParams((int) ((ib8.d(context) - ((jk1.b(context, 8) * 1.0f) * 6.0f)) / 5.0f), jk1.b(context, 80)));
        setOnClickListener(new a());
    }

    public SysShareItemView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        d(context);
    }

    public SysShareItemView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        d(context);
    }
}
