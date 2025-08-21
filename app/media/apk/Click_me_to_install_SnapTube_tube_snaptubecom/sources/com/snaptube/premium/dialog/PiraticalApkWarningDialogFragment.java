package com.snaptube.premium.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentTransaction;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.dialog.PiraticalApkWarningDialogFragment;
import com.snaptube.premium.fragment.BaseDialogFragment;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.selfupgrade.force.AppForceUpdateHelper;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.ef5;
import o.fw1;
import o.i14;
import o.q48;
import o.tu2;
import o.v45;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0013J!\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u0019\u0010\u001e\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001d\u0010%\u001a\u0004\u0018\u00010 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001d\u0010(\u001a\u0004\u0018\u00010 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010$R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/snaptube/premium/dialog/PiraticalApkWarningDialogFragment;", "Lcom/snaptube/premium/fragment/BaseDialogFragment;", "Lo/ef5;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "C2", "()I", "B2", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "onBackPressed", "()Z", "M2", "Landroid/view/Window;", "window", "N2", "(Landroid/view/Window;)V", "", "d", "Lo/i14;", "K2", "()Ljava/lang/String;", "mPos", "e", "J2", "mFrom", "", f.c, "J", "lastClick", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nPiraticalApkWarningDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PiraticalApkWarningDialogFragment.kt\ncom/snaptube/premium/dialog/PiraticalApkWarningDialogFragment\n+ 2 SpannableString.kt\nandroidx/core/text/SpannableStringKt\n*L\n1#1,145:1\n30#2:146\n49#2,2:147\n*S KotlinDebug\n*F\n+ 1 PiraticalApkWarningDialogFragment.kt\ncom/snaptube/premium/dialog/PiraticalApkWarningDialogFragment\n*L\n72#1:146\n76#1:147,2\n*E\n"})
/* loaded from: classes4.dex */
public final class PiraticalApkWarningDialogFragment extends BaseDialogFragment implements ef5 {
    public final i14 d = b.b(new tu2() { // from class: com.snaptube.premium.dialog.PiraticalApkWarningDialogFragment$mPos$2
        {
            super(0);
        }

        @Override // o.tu2
        @Nullable
        public final String invoke() {
            Bundle arguments = PiraticalApkWarningDialogFragment.this.getArguments();
            if (arguments != null) {
                return arguments.getString(IntentUtil.POS);
            }
            return null;
        }
    });
    public final i14 e = b.b(new tu2() { // from class: com.snaptube.premium.dialog.PiraticalApkWarningDialogFragment$mFrom$2
        {
            super(0);
        }

        @Override // o.tu2
        @Nullable
        public final String invoke() {
            Bundle arguments = PiraticalApkWarningDialogFragment.this.getArguments();
            if (arguments != null) {
                return arguments.getString("from");
            }
            return null;
        }
    });
    public long f = -1;

    private final String J2() {
        return (String) this.e.getValue();
    }

    public static final void L2(PiraticalApkWarningDialogFragment piraticalApkWarningDialogFragment, View view) {
        cr3.f(piraticalApkWarningDialogFragment, "this$0");
        piraticalApkWarningDialogFragment.M2();
    }

    @Override // com.snaptube.premium.fragment.BaseDialogFragment
    public int B2() {
        return -1;
    }

    @Override // com.snaptube.premium.fragment.BaseDialogFragment
    public int C2() {
        return -1;
    }

    public final String K2() {
        return (String) this.d.getValue();
    }

    public final void M2() {
        startActivity(Intent.createChooser(new Intent("android.intent.action.VIEW").setData(Uri.parse(GlobalConfig.getOfficialSiteUrl())), ""));
        ReportPropertyBuilder.e().setEventName("Click").setAction("not_an_official_version_popup_go_download").setProperty("position_source", K2()).setProperty("from", J2()).reportEvent();
    }

    public final void N2(Window window) {
        if (window == null) {
            return;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 23) {
            window.addFlags(-2013265920);
            window.setStatusBarColor(0);
            Context context = window.getContext();
            cr3.e(context, "window.context");
            if (!v45.b(context)) {
                window.getDecorView().setSystemUiVisibility(FragmentTransaction.TRANSIT_EXIT_MASK);
            }
        }
        if (i >= 28) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            cr3.e(attributes, "window.getAttributes()");
            attributes.layoutInDisplayCutoutMode = 1;
            window.setAttributes(attributes);
        }
    }

    @Override // o.ef5
    public boolean onBackPressed() {
        if (cr3.a("compulsory_upgrade", J2())) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime - this.f < TimeUnit.SECONDS.toMillis(2L)) {
                AppForceUpdateHelper.a.h();
                return true;
            }
            this.f = elapsedRealtime;
            q48.l(requireContext(), R.string.toast_double_click_back);
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.no_frame_dialog_translucent_status);
        ReportPropertyBuilder.e().setEventName("$AppViewScreen").setAction("not_an_official_version_popup").setProperty("position_source", K2()).setProperty("from", J2()).reportEvent();
    }

    @Override // com.snaptube.premium.fragment.BaseDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        cr3.f(layoutInflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        N2(window);
        return layoutInflater.inflate(R.layout.fragment_piratical_apk_warning, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Window window;
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        String string = getString(R.string.update_official);
        cr3.e(string, "getString(com.wandoujia.…R.string.update_official)");
        SpannableString valueOf = SpannableString.valueOf(string);
        cr3.e(valueOf, "valueOf(this)");
        try {
            int c0 = StringsKt__StringsKt.c0(valueOf, " ", 0, false, 6, null);
            if (c0 > 0) {
                Context requireContext = requireContext();
                cr3.e(requireContext, "requireContext()");
                valueOf.setSpan(new fw1(requireContext, R.drawable.bg_update_text), 0, c0, 17);
            }
        } catch (Exception e) {
            ProductionEnv.printStacktrace(e);
        }
        ((TextView) view.findViewById(R.id.tv_title)).setText(valueOf);
        ((TextView) view.findViewById(R.id.tv_log)).setText(getString(R.string.update_official_tips1, GlobalConfig.getOfficialSiteUrl()));
        view.findViewById(R.id.tv_go_download).setOnClickListener(new View.OnClickListener() { // from class: o.zq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PiraticalApkWarningDialogFragment.L2(PiraticalApkWarningDialogFragment.this, view2);
            }
        });
        E2(this);
    }
}
