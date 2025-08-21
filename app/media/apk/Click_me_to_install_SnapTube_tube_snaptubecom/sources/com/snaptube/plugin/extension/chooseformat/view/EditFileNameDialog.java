package com.snaptube.plugin.extension.chooseformat.view;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.snaptube.plugin.extension.chooseformat.view.EditFileNameDialog;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.wandoujia.base.view.EventDialog;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.nf1;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB<\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R2\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/snaptube/plugin/extension/chooseformat/view/EditFileNameDialog;", "Lcom/wandoujia/base/view/EventDialog;", "Landroid/content/Context;", "context", "", "fileName", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "file", "Lo/dd8;", "callback", "<init>", "(Landroid/content/Context;Ljava/lang/CharSequence;Lo/vu2;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onActivityStop", "()V", "Ljava/lang/CharSequence;", "getFileName", "()Ljava/lang/CharSequence;", "Lo/vu2;", "getCallback", "()Lo/vu2;", "Companion", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class EditFileNameDialog extends EventDialog {
    @NotNull
    public static final a Companion = new a(null);
    @NotNull
    private final vu2 callback;
    @Nullable
    private final CharSequence fileName;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public static final class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String str;
            String obj;
            TextView textView = (TextView) EditFileNameDialog.this.findViewById(R.id.tv_error_tip);
            if (editable != null && (obj = editable.toString()) != null) {
                str = StringsKt__StringsKt.a1(obj).toString();
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str) && textView != null && textView.getVisibility() == 0) {
                textView.setVisibility(4);
                EditText editText = (EditText) EditFileNameDialog.this.findViewById(R.id.et_comment);
                if (editText != null) {
                    editText.setSelected(false);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditFileNameDialog(@NotNull Context context, @Nullable CharSequence charSequence, @NotNull vu2 vu2Var) {
        super(context, R.style.Theme_NoTitleDialog);
        cr3.f(context, "context");
        cr3.f(vu2Var, "callback");
        this.fileName = charSequence;
        this.callback = vu2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(EditFileNameDialog editFileNameDialog, View view) {
        cr3.f(editFileNameDialog, "this$0");
        editFileNameDialog.cancel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$3(EditFileNameDialog editFileNameDialog, View view) {
        Editable editable;
        cr3.f(editFileNameDialog, "this$0");
        EditText editText = (EditText) editFileNameDialog.findViewById(R.id.et_comment);
        if (editText != null) {
            editable = editText.getText();
        } else {
            editable = null;
        }
        String obj = StringsKt__StringsKt.a1(String.valueOf(editable)).toString();
        if (!TextUtils.isEmpty(obj)) {
            editFileNameDialog.callback.invoke(obj);
            editFileNameDialog.cancel();
            return;
        }
        TextView textView = (TextView) editFileNameDialog.findViewById(R.id.tv_error_tip);
        if (textView != null) {
            textView.setText(PhoenixApplication.y().getString(R.string.hint_input_filename));
            textView.setVisibility(0);
        }
        if (editText != null) {
            editText.setSelected(true);
        }
    }

    @NotNull
    public final vu2 getCallback() {
        return this.callback;
    }

    @Nullable
    public final CharSequence getFileName() {
        return this.fileName;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onActivityStop() {
        cancel();
    }

    @Override // android.app.Dialog
    public void onCreate(@Nullable Bundle bundle) {
        EditText editText;
        super.onCreate(bundle);
        setContentView(LayoutInflater.from(PhoenixApplication.y()).inflate(R.layout.choose_edit_file_name, (ViewGroup) null));
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(5);
        }
        TextView textView = (TextView) findViewById(R.id.tv_button_cancel);
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: o.z02
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EditFileNameDialog.onCreate$lambda$0(EditFileNameDialog.this, view);
                }
            });
        }
        CharSequence charSequence = this.fileName;
        if (charSequence != null && (editText = (EditText) findViewById(R.id.et_comment)) != null) {
            editText.setText(charSequence);
        }
        EditText editText2 = (EditText) findViewById(R.id.et_comment);
        if (editText2 != null) {
            editText2.addTextChangedListener(new b());
        }
        TextView textView2 = (TextView) findViewById(R.id.tv_button_ok);
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: o.b12
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EditFileNameDialog.onCreate$lambda$3(EditFileNameDialog.this, view);
                }
            });
        }
    }
}
