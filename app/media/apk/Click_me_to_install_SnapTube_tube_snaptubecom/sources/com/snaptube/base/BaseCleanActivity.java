package com.snaptube.base;

import android.os.Bundle;
import androidx.activity.a;
import com.dywx.dyframework.base.DyAppCompatActivity;
import com.snaptube.util.ProductionEnv;
import java.util.Locale;
import kotlin.Metadata;
import o.a84;
import o.cr3;
import o.qh;
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/snaptube/base/BaseCleanActivity;", "Lcom/dywx/dyframework/base/DyAppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "", "e", "onCreateViewError", "(Ljava/lang/Throwable;)V", "Ljava/util/Locale;", "getCurrentLocale", "()Ljava/util/Locale;", "base_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public class BaseCleanActivity extends DyAppCompatActivity {
    @Override // o.qb3
    public Locale getCurrentLocale() {
        return a84.a();
    }

    @Override // com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        a.b(this, null, null, 3, null);
        qh.a.a(this);
        super.onCreate(bundle);
    }

    @Override // o.ub3
    public void onCreateViewError(Throwable th) {
        cr3.f(th, "e");
        ProductionEnv.throwExceptForDebugging("LangSwitch", th);
    }
}
