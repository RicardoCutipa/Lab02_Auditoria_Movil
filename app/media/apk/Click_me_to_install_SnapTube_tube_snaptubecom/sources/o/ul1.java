package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class ul1 implements es8 {
    public final ConstraintLayout a;
    public final EditText b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;

    public ul1(ConstraintLayout constraintLayout, EditText editText, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.a = constraintLayout;
        this.b = editText;
        this.c = textView;
        this.d = textView2;
        this.e = textView3;
        this.f = textView4;
    }

    public static ul1 a(View view) {
        int i = R.id.et_comment;
        EditText editText = (EditText) fs8.a(view, R.id.et_comment);
        if (editText != null) {
            i = R.id.tv_button_cancel;
            TextView textView = (TextView) fs8.a(view, R.id.tv_button_cancel);
            if (textView != null) {
                i = R.id.tv_button_ok;
                TextView textView2 = (TextView) fs8.a(view, R.id.tv_button_ok);
                if (textView2 != null) {
                    i = R.id.tv_error_tip;
                    TextView textView3 = (TextView) fs8.a(view, R.id.tv_error_tip);
                    if (textView3 != null) {
                        i = R.id.tv_title;
                        TextView textView4 = (TextView) fs8.a(view, R.id.tv_title);
                        if (textView4 != null) {
                            return new ul1((ConstraintLayout) view, editText, textView, textView2, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ul1 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static ul1 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.dialog_download_edit_file_name, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ConstraintLayout b() {
        return this.a;
    }
}
