package o;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
/* loaded from: classes4.dex */
public final class io8 {
    public final View a;
    public final ImageView b;
    public final TextView c;

    public io8(View view, ImageView imageView, TextView textView) {
        cr3.f(view, "container");
        cr3.f(imageView, "ivIcon");
        cr3.f(textView, "tvName");
        this.a = view;
        this.b = imageView;
        this.c = textView;
        view.setZ(1.0f);
    }

    public final void a(boolean z) {
        int i;
        View view = this.a;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    public final void b(int i, int i2, View.OnClickListener onClickListener) {
        this.b.setImageResource(i);
        this.c.setText(i2);
        if (onClickListener != null) {
            this.a.setOnClickListener(onClickListener);
        }
    }
}
