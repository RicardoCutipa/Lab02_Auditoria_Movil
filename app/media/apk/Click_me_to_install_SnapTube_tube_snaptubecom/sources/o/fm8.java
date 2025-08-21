package o;

import android.view.View;
import android.widget.LinearLayout;
import com.snaptube.premium.R;
import com.snaptube.premium.base.ui.DrawableCompatTextView;
/* loaded from: classes4.dex */
public final class fm8 implements es8 {
    public final LinearLayout a;
    public final DrawableCompatTextView b;
    public final DrawableCompatTextView c;
    public final DrawableCompatTextView d;
    public final DrawableCompatTextView e;

    public fm8(LinearLayout linearLayout, DrawableCompatTextView drawableCompatTextView, DrawableCompatTextView drawableCompatTextView2, DrawableCompatTextView drawableCompatTextView3, DrawableCompatTextView drawableCompatTextView4) {
        this.a = linearLayout;
        this.b = drawableCompatTextView;
        this.c = drawableCompatTextView2;
        this.d = drawableCompatTextView3;
        this.e = drawableCompatTextView4;
    }

    public static fm8 a(View view) {
        int i = R.id.inner_comment;
        DrawableCompatTextView drawableCompatTextView = (DrawableCompatTextView) fs8.a(view, R.id.inner_comment);
        if (drawableCompatTextView != null) {
            i = R.id.inner_download;
            DrawableCompatTextView drawableCompatTextView2 = (DrawableCompatTextView) fs8.a(view, R.id.inner_download);
            if (drawableCompatTextView2 != null) {
                i = R.id.inner_love;
                DrawableCompatTextView drawableCompatTextView3 = (DrawableCompatTextView) fs8.a(view, R.id.inner_love);
                if (drawableCompatTextView3 != null) {
                    i = R.id.inner_share;
                    DrawableCompatTextView drawableCompatTextView4 = (DrawableCompatTextView) fs8.a(view, R.id.inner_share);
                    if (drawableCompatTextView4 != null) {
                        return new fm8((LinearLayout) view, drawableCompatTextView, drawableCompatTextView2, drawableCompatTextView3, drawableCompatTextView4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
