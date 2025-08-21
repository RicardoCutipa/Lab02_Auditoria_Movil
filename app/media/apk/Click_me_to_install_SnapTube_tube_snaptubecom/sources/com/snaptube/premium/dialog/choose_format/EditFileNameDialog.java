package com.snaptube.premium.dialog.choose_format;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.snaptube.player_guide.c;
import com.snaptube.premium.R;
import com.snaptube.premium.dialog.choose_format.EditFileNameDialog;
import com.wandoujia.base.view.EventDialog;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.nf1;
import o.ul1;
import o.vu2;
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001d2\u00020\u0001:\u0001\nJ\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR2\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00040\u000f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/snaptube/premium/dialog/choose_format/EditFileNameDialog;", "Lcom/wandoujia/base/view/EventDialog;", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "onActivityStop", "()V", "", "a", "Ljava/lang/CharSequence;", "getFileName", "()Ljava/lang/CharSequence;", "fileName", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "file", "b", "Lo/vu2;", "getCallback", "()Lo/vu2;", "callback", "Lo/ul1;", c.a, "Lo/ul1;", "binding", "d", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class EditFileNameDialog extends EventDialog {
    public static final a d = new a(null);
    public final CharSequence a;
    public final vu2 b;
    public ul1 c;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String str;
            String obj;
            ul1 ul1Var = null;
            if (editable != null && (obj = editable.toString()) != null) {
                str = StringsKt__StringsKt.a1(obj).toString();
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                ul1 ul1Var2 = EditFileNameDialog.this.c;
                if (ul1Var2 == null) {
                    cr3.w("binding");
                    ul1Var2 = null;
                }
                if (ul1Var2.e.getVisibility() == 0) {
                    ul1 ul1Var3 = EditFileNameDialog.this.c;
                    if (ul1Var3 == null) {
                        cr3.w("binding");
                        ul1Var3 = null;
                    }
                    ul1Var3.e.setVisibility(4);
                    ul1 ul1Var4 = EditFileNameDialog.this.c;
                    if (ul1Var4 == null) {
                        cr3.w("binding");
                    } else {
                        ul1Var = ul1Var4;
                    }
                    ul1Var.b.setSelected(false);
                }
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public static final void e(EditFileNameDialog editFileNameDialog, View view) {
        cr3.f(editFileNameDialog, "this$0");
        editFileNameDialog.cancel();
    }

    public static final void f(EditFileNameDialog editFileNameDialog, View view) {
        cr3.f(editFileNameDialog, "this$0");
        ul1 ul1Var = editFileNameDialog.c;
        ul1 ul1Var2 = null;
        if (ul1Var == null) {
            cr3.w("binding");
            ul1Var = null;
        }
        String obj = StringsKt__StringsKt.a1(ul1Var.b.getText().toString()).toString();
        if (!TextUtils.isEmpty(obj)) {
            editFileNameDialog.b.invoke(obj);
            editFileNameDialog.cancel();
            return;
        }
        ul1 ul1Var3 = editFileNameDialog.c;
        if (ul1Var3 == null) {
            cr3.w("binding");
            ul1Var3 = null;
        }
        ul1Var3.e.setText(editFileNameDialog.getContext().getString(R.string.hint_input_filename));
        ul1 ul1Var4 = editFileNameDialog.c;
        if (ul1Var4 == null) {
            cr3.w("binding");
            ul1Var4 = null;
        }
        ul1Var4.e.setVisibility(0);
        ul1 ul1Var5 = editFileNameDialog.c;
        if (ul1Var5 == null) {
            cr3.w("binding");
        } else {
            ul1Var2 = ul1Var5;
        }
        ul1Var2.b.setSelected(true);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onActivityStop() {
        cancel();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ul1 c = ul1.c(LayoutInflater.from(getContext()));
        cr3.e(c, "inflate(LayoutInflater.from(context))");
        this.c = c;
        ul1 ul1Var = null;
        if (c == null) {
            cr3.w("binding");
            c = null;
        }
        setContentView(c.b());
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(5);
        }
        ul1 ul1Var2 = this.c;
        if (ul1Var2 == null) {
            cr3.w("binding");
            ul1Var2 = null;
        }
        ul1Var2.c.setOnClickListener(new View.OnClickListener() { // from class: o.y02
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditFileNameDialog.e(EditFileNameDialog.this, view);
            }
        });
        ul1 ul1Var3 = this.c;
        if (ul1Var3 == null) {
            cr3.w("binding");
            ul1Var3 = null;
        }
        ul1Var3.b.setText(this.a);
        ul1 ul1Var4 = this.c;
        if (ul1Var4 == null) {
            cr3.w("binding");
            ul1Var4 = null;
        }
        ul1Var4.b.addTextChangedListener(new b());
        ul1 ul1Var5 = this.c;
        if (ul1Var5 == null) {
            cr3.w("binding");
        } else {
            ul1Var = ul1Var5;
        }
        ul1Var.d.setOnClickListener(new View.OnClickListener() { // from class: o.a12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditFileNameDialog.f(EditFileNameDialog.this, view);
            }
        });
    }
}
