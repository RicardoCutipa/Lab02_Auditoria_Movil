package o;

import android.app.Activity;
import android.app.Dialog;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import com.snaptube.premium.R;
import java.io.File;
/* loaded from: classes4.dex */
public class s71 {
    public Activity a;
    public Dialog b;
    public String c;

    /* loaded from: classes4.dex */
    public class a implements View.OnClickListener {
        public final /* synthetic */ EditText a;
        public final /* synthetic */ Activity b;
        public final /* synthetic */ c c;

        public a(EditText editText, Activity activity, c cVar) {
            this.a = editText;
            this.b = activity;
            this.c = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String obj = this.a.getText().toString();
            if (TextUtils.isEmpty(obj)) {
                Activity activity = this.b;
                q48.h(activity, activity.getText(R.string.toast_not_input_foldername));
                return;
            }
            File file = new File(rh2.i(s71.this.c, obj));
            if (file.exists()) {
                Activity activity2 = this.b;
                q48.h(activity2, activity2.getText(R.string.toast_file_exist));
            } else if (file.mkdir()) {
                s71.this.b.dismiss();
                this.c.a();
            } else {
                Activity activity3 = this.b;
                q48.h(activity3, activity3.getText(R.string.toast_addfolder_failed));
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            s71.this.b.dismiss();
        }
    }

    /* loaded from: classes4.dex */
    public interface c {
        void a();
    }

    public s71(Activity activity, String str, c cVar) {
        this.a = activity;
        this.c = str;
        Dialog dialog = new Dialog(activity, R.style.no_frame_dialog);
        this.b = dialog;
        dialog.setContentView(R.layout.create_download_folder_layout);
        ((Button) this.b.findViewById(R.id.ok)).setOnClickListener(new a((EditText) this.b.findViewById(R.id.folder_name), activity, cVar));
        ((Button) this.b.findViewById(R.id.cancel)).setOnClickListener(new b());
        this.b.getWindow().setSoftInputMode(4);
    }

    public void c() {
        if (vv7.U(this.a)) {
            this.b.show();
        }
    }
}
