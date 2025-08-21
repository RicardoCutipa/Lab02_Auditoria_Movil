package o;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.text.method.ScrollingMovementMethod;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.snaptube.premium.R;
import com.wandoujia.download.utils.StorageUtil;
import java.io.File;
/* loaded from: classes4.dex */
public class i21 {
    public Dialog a;
    public Activity b;
    public final int c = 1;
    public CheckBox d;

    /* loaded from: classes4.dex */
    public class a implements View.OnClickListener {
        public final /* synthetic */ TextView a;
        public final /* synthetic */ Activity b;
        public final /* synthetic */ String c;
        public final /* synthetic */ Button d;
        public final /* synthetic */ e e;

        public a(TextView textView, Activity activity, String str, Button button, e eVar) {
            this.a = textView;
            this.b = activity;
            this.c = str;
            this.d = button;
            this.e = eVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ViewCompat.canScrollVertically(this.a, 1)) {
                TextView textView = this.a;
                textView.scrollBy(0, textView.getMeasuredHeight() - this.a.getLineHeight());
                if (!ViewCompat.canScrollVertically(this.a, 1)) {
                    i21.this.e(this.b, this.c, this.d, this.e);
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements View.OnTouchListener {
        public final /* synthetic */ TextView a;
        public final /* synthetic */ Activity b;
        public final /* synthetic */ String c;
        public final /* synthetic */ Button d;
        public final /* synthetic */ e e;

        public b(TextView textView, Activity activity, String str, Button button, e eVar) {
            this.a = textView;
            this.b = activity;
            this.c = str;
            this.d = button;
            this.e = eVar;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if ((((this.a.getLineHeight() * this.a.getLineCount()) + this.a.getPaddingTop()) + this.a.getPaddingBottom()) - this.a.getHeight() <= this.a.getScrollY()) {
                i21.this.e(this.b, this.c, this.d, this.e);
                return false;
            }
            return false;
        }
    }

    /* loaded from: classes4.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            i21.this.a.dismiss();
        }
    }

    /* loaded from: classes4.dex */
    public class d implements View.OnClickListener {
        public final /* synthetic */ e a;

        public d(e eVar) {
            this.a = eVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            i21.this.a.dismiss();
            this.a.a();
        }
    }

    /* loaded from: classes4.dex */
    public interface e {
        void a();
    }

    public i21(Activity activity, String str, boolean z, e eVar) {
        this.b = activity;
        Dialog dialog = new Dialog(activity, R.style.no_frame_dialog);
        this.a = dialog;
        dialog.setContentView(R.layout.choose_download_location_dialog);
        TextView textView = (TextView) this.a.findViewById(R.id.path);
        Button button = (Button) this.a.findViewById(R.id.select);
        Button button2 = (Button) this.a.findViewById(R.id.cancel);
        this.d = (CheckBox) this.a.findViewById(R.id.checked);
        if (c(activity)) {
            this.d.setVisibility(8);
        } else {
            this.d.setVisibility(0);
            this.d.setChecked(z);
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(activity, R.drawable.ic_download_path_folder), (Drawable) null, (Drawable) null, (Drawable) null);
        textView.setText(str);
        if (g(activity, str)) {
            TextView textView2 = (TextView) this.a.findViewById(R.id.title);
            textView2.setText(R.string.download_folder_is_private_title);
            textView2.setTextColor(-65536);
            TextView textView3 = (TextView) this.a.findViewById(R.id.message);
            textView3.setTextColor(androidx.core.content.res.a.d(button.getResources(), R.color.text_primary_color, null));
            textView3.setMovementMethod(new ScrollingMovementMethod());
            textView3.setText(R.string.download_folder_is_private_description);
            button.setText(activity.getText(R.string.read_more).toString().toUpperCase());
            button.setTextColor(androidx.core.content.res.a.d(button.getResources(), R.color.text_primary_color, null));
            button.setOnClickListener(new a(textView3, activity, str, button, eVar));
            textView3.setOnTouchListener(new b(textView3, activity, str, button, eVar));
        } else {
            d(activity, str, button, eVar);
        }
        button2.setText(activity.getText(R.string.cancel).toString().toUpperCase());
        button2.setOnClickListener(new c());
    }

    public static boolean c(Activity activity) {
        if (vv7.U(activity) && activity.getCallingActivity() == null) {
            return true;
        }
        return false;
    }

    public final void d(Activity activity, String str, Button button, e eVar) {
        button.setOnClickListener(new d(eVar));
    }

    public final void e(Activity activity, String str, Button button, e eVar) {
        button.setText(R.string.select_anyway);
        button.setEnabled(true);
        button.setTextColor(androidx.core.content.res.a.d(activity.getResources(), R.color.button_accent_medium_color, null));
        d(activity, str, button, eVar);
    }

    public void f() {
        if (vv7.U(this.b)) {
            this.a.show();
        }
    }

    public final boolean g(Activity activity, String str) {
        if (!StorageUtil.q(activity, str) && (!ai.h() || !vv7.a0(new File(str)))) {
            return false;
        }
        return true;
    }
}
