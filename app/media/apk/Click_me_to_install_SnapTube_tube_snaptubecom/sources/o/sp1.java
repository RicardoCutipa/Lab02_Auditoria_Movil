package o;

import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import java.io.File;
import java.util.Locale;
/* loaded from: classes4.dex */
public class sp1 {
    public View a;
    public ImageView b;
    public ProgressBar c;
    public TextView d;

    public sp1(View view, View.OnClickListener onClickListener) {
        this.a = view;
        this.b = (ImageView) view.findViewById(R.id.icon);
        this.c = (ProgressBar) view.findViewById(R.id.progress);
        this.d = (TextView) view.findViewById(R.id.capacity);
        ((Button) view.findViewById(R.id.btn_confirm)).setOnClickListener(onClickListener);
    }

    public final void a(double d, double d2) {
        Locale locale = Locale.US;
        String format = String.format(locale, "%.2fGB", Double.valueOf(d / 1.073741824E9d));
        String format2 = String.format(locale, "%.2fGB", Double.valueOf(d2 / 1.073741824E9d));
        TextView textView = this.d;
        textView.setText(format2 + "/" + format);
    }

    public final void b(long j, float f) {
        int i;
        float f2 = f / ((float) j);
        if (f2 > 0.8f) {
            i = R.drawable.progress_horizontal_red;
        } else {
            i = R.drawable.progress_horizontal_common;
        }
        this.c.setProgressDrawable(ContextCompat.getDrawable(PhoenixApplication.y(), i));
        this.c.setProgress((int) (f2 * 100.0f));
    }

    public void c(String str) {
        int i;
        long x;
        long y;
        View view = this.a;
        if (!TextUtils.equals(str, File.separator)) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        boolean Q = di2.Q(this.a.getContext(), str);
        this.b.setImageResource(cs1.a(!Q ? 1 : 0));
        if (Q) {
            x = vv7.I();
        } else {
            x = di2.x(str);
        }
        if (Q) {
            y = vv7.o();
        } else {
            y = di2.y(str);
        }
        long j = x - y;
        if (j < 0) {
            j = 0;
        }
        b(x, (float) j);
        a(x, j);
    }
}
