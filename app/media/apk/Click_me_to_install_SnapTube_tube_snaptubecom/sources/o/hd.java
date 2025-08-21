package o;

import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.sites.SiteInfo;
import com.snaptube.premium.sites.SpeeddialInfo;
import java.util.concurrent.Callable;
/* loaded from: classes4.dex */
public class hd {
    public static final int[] a = {R.string.hint_enter_title, R.string.hint_enter_title_empty};
    public static final int[] b = {R.color.text_secondary_color, R.color.text_color_error};
    public static final int[] c = {R.string.hint_enter_url, R.string.hint_enter_url_empty};

    /* loaded from: classes4.dex */
    public class a implements View.OnClickListener {
        public final /* synthetic */ Dialog a;

        public a(Dialog dialog) {
            this.a = dialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.a.dismiss();
        }
    }

    /* loaded from: classes4.dex */
    public class b implements View.OnClickListener {
        public final /* synthetic */ EditText a;
        public final /* synthetic */ EditText b;
        public final /* synthetic */ Context c;
        public final /* synthetic */ int d;
        public final /* synthetic */ CheckBox e;
        public final /* synthetic */ Dialog f;

        public b(EditText editText, EditText editText2, Context context, int i, CheckBox checkBox, Dialog dialog) {
            this.a = editText;
            this.b = editText2;
            this.c = context;
            this.d = i;
            this.e = checkBox;
            this.f = dialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String trim = this.a.getText().toString().trim();
            String trim2 = this.b.getText().toString().trim();
            if (TextUtils.isEmpty(trim)) {
                hd.m(this.a, hd.a, true);
            } else if (TextUtils.isEmpty(trim2)) {
                hd.m(this.b, hd.c, true);
            } else {
                SiteInfo h = hd.h(hd.i(trim2), trim);
                if (h == null) {
                    hd.m(this.b, hd.c, true);
                    this.b.setText("");
                    return;
                }
                hd.g(this.c, h, this.d, this.e.isChecked());
                Config.c0().edit().putBoolean("key.add_to_speed_dial_last_check_status", this.e.isChecked()).apply();
                this.f.dismiss();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class c extends vb7 {
        public final /* synthetic */ EditText a;

        public c(EditText editText) {
            this.a = editText;
        }

        @Override // o.vb7, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            super.afterTextChanged(editable);
            Object tag = this.a.getTag(R.id.view_tag_is_error);
            if ((tag instanceof Boolean) && ((Boolean) tag).booleanValue() && !TextUtils.isEmpty(editable)) {
                hd.m(this.a, hd.a, false);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class d extends vb7 {
        public final /* synthetic */ EditText a;

        public d(EditText editText) {
            this.a = editText;
        }

        @Override // o.vb7, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            super.afterTextChanged(editable);
            Object tag = this.a.getTag(R.id.view_tag_is_error);
            if ((tag instanceof Boolean) && ((Boolean) tag).booleanValue() && !TextUtils.isEmpty(editable)) {
                hd.m(this.a, hd.c, false);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class e extends rb7 {
        public final /* synthetic */ Context a;

        public e(Context context) {
            this.a = context;
        }

        @Override // o.rb7
        /* renamed from: d */
        public void c(Void r2) {
            q48.l(this.a, R.string.browser_bookmarked);
        }
    }

    /* loaded from: classes4.dex */
    public class f implements Callable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ SiteInfo b;

        public f(Context context, SiteInfo siteInfo) {
            this.a = context;
            this.b = siteInfo;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            com.snaptube.premium.sites.b.h(this.a).b(this.b, true);
            return null;
        }
    }

    public static void f(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        rx.c.K(new f(context, h(i(str), str2))).x0(q18.b).W(yh.c()).v0(new e(context));
    }

    public static void g(Context context, SiteInfo siteInfo, int i, boolean z) {
        boolean z2;
        if (i == 2) {
            if (z && !com.snaptube.premium.sites.b.h(context).p(siteInfo.getUrl()) && -1 != com.snaptube.premium.sites.b.h(context).f(new SpeeddialInfo(siteInfo))) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((!com.snaptube.premium.sites.b.h(context).o(siteInfo.getUrl()) && -1 != com.snaptube.premium.sites.b.h(context).b(siteInfo, true)) || z2) {
                bv8.h(R.string.toast_webview_bookmark_added, 0);
            }
        } else if (i == 0 && !com.snaptube.premium.sites.b.h(context).p(siteInfo.getUrl())) {
            com.snaptube.premium.sites.b.h(context).f(new SpeeddialInfo(siteInfo));
        } else if (i == 1 && !com.snaptube.premium.sites.b.h(context).o(siteInfo.getUrl())) {
            com.snaptube.premium.sites.b.h(context).b(siteInfo, true);
        }
    }

    public static SiteInfo h(String str, String str2) {
        if (TextUtils.isEmpty(Uri.parse(str).getHost())) {
            return null;
        }
        return new SiteInfo(str, str2, "", "", "", "", 1, false);
    }

    public static String i(String str) {
        if (str.startsWith("http")) {
            return str;
        }
        return Format.DOWNLOAD_HTTP + str;
    }

    public static void j(Context context, int i, int i2, int i3, boolean z) {
        k(context, i, i2, i3, z, "", "");
    }

    public static void k(Context context, int i, int i2, int i3, boolean z, String str, String str2) {
        int i4;
        Dialog dialog = new Dialog(context, R.style.no_frame_dialog);
        dialog.setContentView(R.layout.dialog_add_sites);
        Button button = (Button) dialog.findViewById(R.id.cancel);
        Button button2 = (Button) dialog.findViewById(R.id.ok);
        EditText editText = (EditText) dialog.findViewById(R.id.input_title);
        EditText editText2 = (EditText) dialog.findViewById(R.id.input_url);
        CheckBox checkBox = (CheckBox) dialog.findViewById(R.id.also_add_to_homepage);
        checkBox.setChecked(Config.c0().getBoolean("key.add_to_speed_dial_last_check_status", true));
        ((TextView) dialog.findViewById(R.id.dialog_title)).setText(context.getString(i));
        ((TextView) dialog.findViewById(R.id.dialog_prompt_text)).setText(context.getString(i2));
        if (!TextUtils.isEmpty(str2)) {
            editText.setText("");
            editText.append(str2);
        }
        if (!TextUtils.isEmpty(str)) {
            editText2.setText("");
            editText2.append(str);
        }
        if (z) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        checkBox.setVisibility(i4);
        button.setOnClickListener(new a(dialog));
        button2.setOnClickListener(new b(editText, editText2, context, i3, checkBox, dialog));
        editText.addTextChangedListener(new c(editText));
        editText2.addTextChangedListener(new d(editText2));
        dialog.getWindow().setSoftInputMode(4);
        if (vv7.U(context)) {
            dialog.show();
        }
    }

    public static void l(Context context) {
        j(context, R.string.title_add_to_bookmark, R.string.dialog_prompt_add_to_bookmark, 2, true);
    }

    public static void m(EditText editText, int[] iArr, boolean z) {
        int i;
        int i2;
        int i3;
        if (iArr != null && iArr.length >= 2) {
            editText.setTag(R.id.view_tag_is_error, Boolean.valueOf(z));
            if (z) {
                i = iArr[1];
            } else {
                i = iArr[0];
            }
            editText.setHint(i);
            Context context = editText.getContext();
            if (z) {
                i2 = b[1];
            } else {
                i2 = b[0];
            }
            editText.setHintTextColor(ContextCompat.getColor(context, i2));
            Context context2 = editText.getContext();
            if (z) {
                i3 = R.drawable.edit_bg_line_error;
            } else {
                i3 = R.drawable.edit_bg_line;
            }
            editText.setBackground(ContextCompat.getDrawable(context2, i3));
        }
    }
}
