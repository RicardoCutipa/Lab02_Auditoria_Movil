package o;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.appcompat.app.AlertDialog;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.snaptube.mixed_list.R$id;
import com.snaptube.mixed_list.R$layout;
import com.wandoujia.base.R$string;
import java.io.IOException;
import o.di6;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class ws {
    public Context a;
    public Activity b;
    public View c;
    public ee5 d = new ee5();
    public final String e = "https://hooks.slack.com/services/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";

    /* loaded from: classes3.dex */
    public class a implements DialogInterface.OnClickListener {
        public final /* synthetic */ EditText a;

        public a(EditText editText) {
            this.a = editText;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            String obj = this.a.getText().toString();
            if (TextUtils.isEmpty(obj)) {
                ws wsVar = ws.this;
                wsVar.i(wsVar.b.getString(R$string.empty_input));
                return;
            }
            ws wsVar2 = ws.this;
            wsVar2.i(wsVar2.b.getString(R$string.wait_applying_curator));
            ws.this.e(obj);
        }
    }

    /* loaded from: classes3.dex */
    public class b implements kg0 {
        public b() {
        }

        @Override // o.kg0
        public void onFailure(ig0 ig0Var, IOException iOException) {
            iOException.printStackTrace();
            if (ws.this.g()) {
                ws wsVar = ws.this;
                wsVar.i(wsVar.b.getString(R$string.fail_applying_curator));
            }
        }

        @Override // o.kg0
        public void onResponse(ig0 ig0Var, gk6 gk6Var) {
            if (ws.this.g() && gk6Var.isSuccessful()) {
                ws wsVar = ws.this;
                wsVar.i(wsVar.b.getString(R$string.done_applying_curator));
            }
            gk6Var.close();
        }
    }

    public ws(Context context) {
        this.a = context;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            this.b = activity;
            this.c = activity.findViewById(16908290);
        }
    }

    public final void e(String str) {
        String str2;
        boolean a2 = t12.a(str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("channel", "#snaptube-curator");
            jSONObject.put("username", "Curator-Apply-Bot");
            if (a2) {
                jSONObject.put("text", "User applied SnapTube Curator with Email: " + str);
            } else {
                jSONObject.put("text", "User applied SnapTube Curator with Facebook ID: " + str);
            }
            str2 = jSONObject.toString();
        } catch (JSONException e) {
            e.printStackTrace();
            str2 = null;
        }
        f("https://hooks.slack.com/services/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", str2, new b());
    }

    public final ig0 f(String str, String str2, kg0 kg0Var) {
        ig0 a2 = this.d.a(new di6.a().s(str).k(fi6.create(x21.a, str2)).b());
        FirebasePerfOkHttpClient.enqueue(a2, kg0Var);
        return a2;
    }

    public final boolean g() {
        return vv7.U(this.b);
    }

    public void h() {
        if (g()) {
            View inflate = this.b.getLayoutInflater().inflate(R$layout.alert_dialog_custom_edit_text, (ViewGroup) null);
            EditText editText = (EditText) inflate.findViewById(R$id.edit_text);
            editText.setHint(this.b.getString(R$string.hint_apply_curator));
            new AlertDialog.a(this.a).setTitle(this.b.getString(R$string.snaptube_curator)).setMessage(this.b.getString(R$string.apply_curator_message)).setView(inflate).setNegativeButton(R$string.cancel, (DialogInterface.OnClickListener) null).setPositiveButton(R$string.submit, new a(editText)).show();
        }
    }

    public final void i(String str) {
        View view = this.c;
        if (view != null) {
            ve7.g(view, str, 0).f();
        }
    }
}
