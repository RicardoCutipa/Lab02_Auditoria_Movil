package o;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$layout;
import com.snaptube.ui.library.R$drawable;
import com.wandoujia.base.R$style;
/* loaded from: classes2.dex */
public class aq0 extends Dialog {
    public DialogInterface.OnClickListener a;
    public View b;
    public ViewGroup c;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (aq0.this.a != null) {
                aq0.this.a.onClick(aq0.this, -2);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (aq0.this.a != null) {
                aq0.this.a.onClick(aq0.this, -1);
            }
        }
    }

    public aq0(Context context) {
        super(context, R$style.bottom_sheet_no_frame_dialog);
        b();
    }

    public final void b() {
        setContentView(R$layout.dialog_clean);
        View findViewById = findViewById(R$id.ll_dialog_clean_container);
        this.b = findViewById;
        findViewById.findViewById(R$id.tv_dialog_clean_cancel).setOnClickListener(new a());
        this.b.findViewById(R$id.tv_dialog_clean_allow).setOnClickListener(new b());
        this.c = (ViewGroup) this.b.findViewById(R$id.ll_dialog_clean_bottom_container);
        if (getWindow() != null) {
            getWindow().setBackgroundDrawable(ContextCompat.getDrawable(getContext(), R$drawable.shape_corner_4dp_bg));
        }
    }

    public aq0 c(boolean z) {
        setCanceledOnTouchOutside(false);
        return this;
    }

    public aq0 d(String str) {
        this.b.findViewById(R$id.fl_dialog_clean_middle_container).setVisibility(8);
        View view = this.b;
        int i = R$id.title;
        view.findViewById(i).setVisibility(0);
        ((TextView) this.b.findViewById(i)).setText(str);
        return this;
    }

    public aq0 e(int i) {
        return f(this.b.getContext().getString(i));
    }

    public aq0 f(String str) {
        this.b.findViewById(R$id.fl_dialog_clean_middle_container).setVisibility(8);
        if (!TextUtils.isEmpty(str)) {
            View view = this.b;
            int i = R$id.tv_dialog_clean_message;
            view.findViewById(i).setVisibility(0);
            ((TextView) this.b.findViewById(i)).setText(str);
        } else {
            this.b.findViewById(R$id.tv_dialog_clean_message).setVisibility(8);
        }
        return this;
    }

    public aq0 g(int i) {
        ((TextView) this.b.findViewById(R$id.tv_dialog_clean_cancel)).setText(i);
        return this;
    }

    public aq0 h(DialogInterface.OnClickListener onClickListener) {
        this.a = onClickListener;
        return this;
    }

    public aq0 i(int i) {
        ((TextView) this.b.findViewById(R$id.tv_dialog_clean_allow)).setText(i);
        return this;
    }

    public aq0 j(int i) {
        ((TextView) this.b.findViewById(R$id.title)).setTypeface(Typeface.DEFAULT, i);
        return this;
    }

    public aq0 k(int i) {
        ((LinearLayout.LayoutParams) this.c.getLayoutParams()).topMargin = i;
        return this;
    }

    public aq0 l(Drawable drawable) {
        if (getWindow() != null) {
            getWindow().setBackgroundDrawable(drawable);
        }
        return this;
    }

    @Override // android.app.Dialog
    public void show() {
        if (!vv7.U(getContext())) {
            return;
        }
        super.show();
    }
}
