package com.dayuwuxian.safebox.ui.password;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.CycleInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.dayuwuxian.safebox.R$id;
import com.dayuwuxian.safebox.R$layout;
import com.dayuwuxian.safebox.config.Preference;
import com.dayuwuxian.safebox.ui.base.BaseSafeBoxActivity;
import com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment;
import com.dayuwuxian.safebox.ui.home.SafeBoxHomeFragment;
import com.dayuwuxian.safebox.ui.password.PasswordFragment;
import com.dayuwuxian.safebox.ui.setting.SecurityEmailFragment;
import com.google.android.gms.common.AccountPicker;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.ktx.view.ViewKt;
import com.snaptube.premium.base.ui.DrawableCompatEditText;
import com.snaptube.ui.library.R$color;
import com.snaptube.ui.library.R$drawable;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.base.view.EventListPopupWindow;
import com.wandoujia.base.view.c;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import o.ai;
import o.am4;
import o.cr3;
import o.dd8;
import o.dl8;
import o.do7;
import o.eq7;
import o.fk8;
import o.ib8;
import o.jk1;
import o.k31;
import o.lq6;
import o.nf1;
import o.pn2;
import o.q48;
import o.rx3;
import o.sq5;
import o.sq7;
import o.uu0;
import o.ve6;
import o.ve7;
import o.vr2;
import o.vu0;
import o.vu2;
import o.w3;
import o.wv6;
import o.xq4;
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 x2\u00020\u00012\u00020\u0002:\u0001yB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\tJ\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u0014J\u000f\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b#\u0010$J-\u0010+\u001a\u0004\u0018\u00010\u00052\u0006\u0010&\u001a\u00020%2\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\nH\u0016¢\u0006\u0004\b-\u0010\u001aJ\u000f\u0010.\u001a\u00020\u0007H\u0014¢\u0006\u0004\b.\u0010\u0004J\r\u0010/\u001a\u00020\u0007¢\u0006\u0004\b/\u0010\u0004J\u0017\u00101\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u0005H\u0016¢\u0006\u0004\b1\u0010\tJ\u001f\u00105\u001a\u00020\u00072\u0006\u00103\u001a\u0002022\u0006\u0010&\u001a\u000204H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0007H\u0016¢\u0006\u0004\b7\u0010\u0004J)\u0010<\u001a\u00020\u00072\u0006\u00108\u001a\u00020\"2\u0006\u00109\u001a\u00020\"2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\nH\u0016¢\u0006\u0004\b>\u0010\u001aR\u0016\u0010A\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010F\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010@R\u0016\u0010H\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010@R\u0016\u0010J\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010@R\u0018\u0010M\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010O\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010LR\u0018\u0010Q\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010LR\u0016\u0010T\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010V\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010SR+\u0010\\\u001a\u00020\n2\u0006\u0010W\u001a\u00020\n8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010\u001a\"\u0004\b[\u0010\rR+\u0010_\u001a\u00020\n2\u0006\u0010W\u001a\u00020\n8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010Y\u001a\u0004\b]\u0010\u001a\"\u0004\b^\u0010\rR+\u0010d\u001a\u00020\u00122\u0006\u0010W\u001a\u00020\u00128B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b`\u0010Y\u001a\u0004\ba\u0010b\"\u0004\bc\u0010\u0014R&\u0010m\u001a\u00060ej\u0002`f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\u0018\u0010o\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010LR\u0018\u0010s\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010w\u001a\u00020t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bu\u0010v¨\u0006{²\u0006\u000e\u0010z\u001a\u00020\n8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/dayuwuxian/safebox/ui/password/PasswordFragment;", "Lcom/dayuwuxian/safebox/ui/base/BaseSafeBoxFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lo/dd8;", "P3", "(Landroid/view/View;)V", "", "value", "Q3", "(Z)V", "isDelete", "N3", "anchor", "F3", "", "n3", "(Ljava/lang/String;)V", "I3", "m3", "O3", "v3", "u3", "()Z", "positionSource", "z3", "M3", "B3", "Landroid/view/animation/TranslateAnimation;", "r3", "()Landroid/view/animation/TranslateAnimation;", "", "H2", "()I", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "S2", "N2", "J3", "v", "onClick", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "(Landroid/view/Menu;Landroid/view/MenuInflater;)V", "G2", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "T2", CampaignEx.JSON_KEY_AD_K, "Z", "hasJumpSecondPage", "l", "Landroid/view/View;", "anchorView", "m", "needResetPw", "n", "needAutoJumpToHome", o.a, "isStartFromResult", TtmlNode.TAG_P, "Ljava/lang/String;", "from", "q", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, CampaignEx.JSON_KEY_AD_R, "verifyPwPositionSource", "s", "I", "mediaType", "t", "errorNumber", "<set-?>", "u", "Lcom/dayuwuxian/safebox/config/Preference;", "q3", "D3", "hasShowPwSet", "p3", "C3", "hasJumpEmailSecurity", "w", "getSecurityEmail", "()Ljava/lang/String;", "E3", "securityEmail", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", SnapAdConstants.KEY_X, "Ljava/lang/StringBuilder;", "s3", "()Ljava/lang/StringBuilder;", "setStringBuilder", "(Ljava/lang/StringBuilder;)V", "stringBuilder", SnapAdConstants.KEY_Y, "firstValue", "Lcom/wandoujia/base/view/EventListPopupWindow;", "z", "Lcom/wandoujia/base/view/EventListPopupWindow;", "mPopupWindow", "Lo/vr2;", "A", "Lo/vr2;", "viewBinding", "B", "a", "hasLockDownload", "safebox_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nPasswordFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PasswordFragment.kt\ncom/dayuwuxian/safebox/ui/password/PasswordFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,616:1\n1#2:617\n350#3:618\n350#3:619\n350#3:620\n315#3:621\n329#3,4:622\n316#3:626\n*S KotlinDebug\n*F\n+ 1 PasswordFragment.kt\ncom/dayuwuxian/safebox/ui/password/PasswordFragment\n*L\n138#1:618\n139#1:619\n141#1:620\n142#1:621\n142#1:622,4\n142#1:626\n*E\n"})
/* loaded from: classes2.dex */
public final class PasswordFragment extends BaseSafeBoxFragment implements View.OnClickListener {
    public vr2 A;
    public boolean k;
    public View l;
    public boolean m;

    /* renamed from: o  reason: collision with root package name */
    public boolean f118o;
    public String p;
    public String q;
    public String r;
    public int t;
    public final Preference u;
    public final Preference v;
    public final Preference w;
    public StringBuilder x;
    public String y;
    public EventListPopupWindow z;
    public static final /* synthetic */ rx3[] C = {ve6.g(new MutablePropertyReference1Impl(PasswordFragment.class, "hasShowPwSet", "getHasShowPwSet()Z", 0)), ve6.g(new MutablePropertyReference1Impl(PasswordFragment.class, "hasJumpEmailSecurity", "getHasJumpEmailSecurity()Z", 0)), ve6.g(new MutablePropertyReference1Impl(PasswordFragment.class, "securityEmail", "getSecurityEmail()Ljava/lang/String;", 0)), ve6.f(new MutablePropertyReference0Impl(PasswordFragment.class, "hasLockDownload", "<v#0>", 0))};
    public static final a B = new a(null);
    public boolean n = true;
    public int s = 1;

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public final void a(BaseSafeBoxActivity baseSafeBoxActivity, boolean z, boolean z2, String str) {
            boolean z3;
            cr3.f(baseSafeBoxActivity, "activity");
            cr3.f(str, "from");
            Bundle bundle = new Bundle();
            bundle.putBoolean("key_need_reset_pw", z);
            bundle.putBoolean("key_need_auto_jump_to_home", z2);
            bundle.putString("vault_from", str);
            String canonicalName = PasswordFragment.class.getCanonicalName();
            if (Build.VERSION.SDK_INT <= 22) {
                z3 = true;
            } else {
                z3 = false;
            }
            baseSafeBoxActivity.E0(canonicalName, baseSafeBoxActivity, bundle, z3);
        }

        public final void b(BaseSafeBoxFragment baseSafeBoxFragment, BaseSafeBoxActivity baseSafeBoxActivity, boolean z, boolean z2, int i, boolean z3, String str) {
            boolean z4;
            cr3.f(baseSafeBoxFragment, "fragment");
            cr3.f(baseSafeBoxActivity, "activity");
            cr3.f(str, "from");
            Bundle bundle = new Bundle();
            bundle.putBoolean("key_need_reset_pw", z);
            bundle.putBoolean("key_need_auto_jump_to_home", z2);
            bundle.putBoolean("key_is_from_result", z3);
            String canonicalName = PasswordFragment.class.getCanonicalName();
            if (Build.VERSION.SDK_INT <= 22) {
                z4 = true;
            } else {
                z4 = false;
            }
            baseSafeBoxActivity.G0(str, baseSafeBoxFragment, canonicalName, baseSafeBoxActivity, bundle, z4, i);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes2.dex */
    public static final class b implements Animation.AnimationListener {
        public b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            cr3.f(animation, "animation");
            PasswordFragment.this.B3();
            sq7.i(PasswordFragment.this.s3());
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            cr3.f(animation, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            cr3.f(animation, "animation");
        }
    }

    /* loaded from: classes2.dex */
    public static final class c implements sq5.b {
        public c() {
        }

        @Override // o.sq5.b
        public void a(View view, sq5 sq5Var) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(sq5Var, "dialog");
            lq6.c("click_forget_password_popup_reset");
            PasswordFragment.this.z3("forget_password_popup");
        }

        @Override // o.sq5.b
        public void b(View view, sq5 sq5Var) {
            sq5.b.a.b(this, view, sq5Var);
        }

        @Override // o.sq5.b
        public void c(sq5 sq5Var) {
            cr3.f(sq5Var, "dialog");
            PasswordFragment passwordFragment = PasswordFragment.this;
            passwordFragment.F3(passwordFragment.l);
        }
    }

    public PasswordFragment() {
        Boolean bool = Boolean.FALSE;
        this.u = new Preference("key_safe_box_pw_set_from_download", bool, null, null, 12, null);
        this.v = new Preference("key_has_jump_to_email_security", bool, null, null, 12, null);
        this.w = new Preference("key_security_email", "", null, null, 12, null);
        this.x = new StringBuilder();
    }

    public static final void A3(PasswordFragment passwordFragment, View view) {
        cr3.f(passwordFragment, "this$0");
        passwordFragment.F3(view);
    }

    private final void E3(String str) {
        this.w.g(this, C[2], str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F3(View view) {
        if (view != null) {
            ArrayAdapter arrayAdapter = new ArrayAdapter(view.getContext(), R$layout.item_menu_password, R$id.more_item_text, uu0.d(getString(R$string.forget_password)));
            EventListPopupWindow eventListPopupWindow = new EventListPopupWindow(view.getContext());
            this.z = eventListPopupWindow;
            eventListPopupWindow.k0(view);
            EventListPopupWindow eventListPopupWindow2 = this.z;
            if (eventListPopupWindow2 != null) {
                eventListPopupWindow2.n0(8388613);
            }
            EventListPopupWindow eventListPopupWindow3 = this.z;
            if (eventListPopupWindow3 != null) {
                eventListPopupWindow3.r0(true);
            }
            int b2 = jk1.b(view.getContext(), 8);
            if (!ib8.h(view)) {
                b2 = -b2;
            }
            EventListPopupWindow eventListPopupWindow4 = this.z;
            if (eventListPopupWindow4 != null) {
                eventListPopupWindow4.g(b2);
            }
            EventListPopupWindow eventListPopupWindow5 = this.z;
            if (eventListPopupWindow5 != null) {
                eventListPopupWindow5.C0(true);
            }
            EventListPopupWindow eventListPopupWindow6 = this.z;
            if (eventListPopupWindow6 != null) {
                eventListPopupWindow6.m0(jk1.a(view.getContext(), 224.0f));
            }
            EventListPopupWindow eventListPopupWindow7 = this.z;
            if (eventListPopupWindow7 != null) {
                eventListPopupWindow7.y(arrayAdapter);
            }
            EventListPopupWindow eventListPopupWindow8 = this.z;
            if (eventListPopupWindow8 != null) {
                eventListPopupWindow8.t0(new AdapterView.OnItemClickListener() { // from class: o.tm5
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public final void onItemClick(AdapterView adapterView, View view2, int i, long j) {
                        PasswordFragment.H3(PasswordFragment.this, adapterView, view2, i, j);
                    }
                });
            }
            EventListPopupWindow eventListPopupWindow9 = this.z;
            if (eventListPopupWindow9 != null) {
                eventListPopupWindow9.s0(new PopupWindow.OnDismissListener() { // from class: o.um5
                    @Override // android.widget.PopupWindow.OnDismissListener
                    public final void onDismiss() {
                        PasswordFragment.G3();
                    }
                });
            }
            EventListPopupWindow eventListPopupWindow10 = this.z;
            if (eventListPopupWindow10 != null) {
                eventListPopupWindow10.a();
            }
        }
    }

    public static final void G3() {
    }

    public static final void H3(PasswordFragment passwordFragment, AdapterView adapterView, View view, int i, long j) {
        cr3.f(passwordFragment, "this$0");
        cr3.f(adapterView, "<anonymous parameter 0>");
        cr3.f(view, "<anonymous parameter 1>");
        passwordFragment.z3("password_forget");
        EventListPopupWindow eventListPopupWindow = passwordFragment.z;
        if (eventListPopupWindow != null) {
            eventListPopupWindow.dismiss();
        }
    }

    public static final void K3(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }

    public static final void L3(PasswordFragment passwordFragment, DialogInterface dialogInterface, int i) {
        cr3.f(passwordFragment, "this$0");
        dialogInterface.dismiss();
        passwordFragment.m3();
    }

    public static final void o3(ve7.c cVar, View view) {
        cVar.b();
    }

    public static final int t3(int i) {
        return (int) (i * 0.6666666666666666d);
    }

    public static final void w3(Preference preference, boolean z) {
        preference.g(null, C[3], Boolean.valueOf(z));
    }

    public static final void x3(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void y3(String str, PasswordFragment passwordFragment, Throwable th) {
        cr3.f(str, "$path");
        cr3.f(passwordFragment, "this$0");
        dl8.d(th, str, passwordFragment.p, "single");
        lq6.e("lock_files_failed", passwordFragment.p, am4.b(str));
        ve7.e(GlobalConfig.getAppContext(), dl8.a.a(th), 0).f();
    }

    public final void B3() {
        vr2 vr2Var = this.A;
        vr2 vr2Var2 = null;
        if (vr2Var == null) {
            cr3.w("viewBinding");
            vr2Var = null;
        }
        vr2Var.z.setSelected(false);
        vr2 vr2Var3 = this.A;
        if (vr2Var3 == null) {
            cr3.w("viewBinding");
            vr2Var3 = null;
        }
        vr2Var3.B.setSelected(false);
        vr2 vr2Var4 = this.A;
        if (vr2Var4 == null) {
            cr3.w("viewBinding");
            vr2Var4 = null;
        }
        vr2Var4.A.setSelected(false);
        vr2 vr2Var5 = this.A;
        if (vr2Var5 == null) {
            cr3.w("viewBinding");
            vr2Var5 = null;
        }
        vr2Var5.y.setSelected(false);
        vr2 vr2Var6 = this.A;
        if (vr2Var6 == null) {
            cr3.w("viewBinding");
            vr2Var6 = null;
        }
        vr2Var6.z.setEnabled(true);
        vr2 vr2Var7 = this.A;
        if (vr2Var7 == null) {
            cr3.w("viewBinding");
            vr2Var7 = null;
        }
        vr2Var7.B.setEnabled(true);
        vr2 vr2Var8 = this.A;
        if (vr2Var8 == null) {
            cr3.w("viewBinding");
            vr2Var8 = null;
        }
        vr2Var8.A.setEnabled(true);
        vr2 vr2Var9 = this.A;
        if (vr2Var9 == null) {
            cr3.w("viewBinding");
        } else {
            vr2Var2 = vr2Var9;
        }
        vr2Var2.y.setEnabled(true);
    }

    public final void C3(boolean z) {
        this.v.g(this, C[1], Boolean.valueOf(z));
    }

    public final void D3(boolean z) {
        this.u.g(this, C[0], Boolean.valueOf(z));
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment
    public void G2() {
        String str;
        Intent intent;
        super.G2();
        lq6.c("locked_page_forget");
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("trigger_tag");
        } else {
            str = null;
        }
        if (str == null) {
            FragmentActivity activity = getActivity();
            if (activity != null && (intent = activity.getIntent()) != null) {
                str = intent.getStringExtra("trigger_tag");
            } else {
                str = null;
            }
        }
        if (!TextUtils.isEmpty(J2()) && !this.m) {
            lq6.o("exposure_pw_input", this.p, null, str);
            return;
        }
        if (u3() && !q3()) {
            D3(true);
            Context context = getContext();
            if (context != null) {
                final ve7.c d = ve7.d(context, R$string.vault_unlockpage_snackbar, -2);
                d.c(R$string.ok, new View.OnClickListener() { // from class: o.qm5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PasswordFragment.o3(ve7.c.this, view);
                    }
                });
                d.f();
            }
        }
        lq6.o("exposure_password_setting", this.p, null, str);
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment
    public int H2() {
        return R$layout.fragment_password;
    }

    public final void I3() {
        Context context = getContext();
        if (context != null) {
            lq6.c("exposure_forget_password_popup");
            sq5.a.f654o.a(context).u(ContextCompat.getDrawable(context, R$drawable.pic_password)).F(context.getString(R$string.forget_password)).D(context.getString(R$string.vault_forget_verify_guide)).B(context.getString(R$string.reset)).e(new c()).b().show();
        }
    }

    public final void J3() {
        new c.e(getActivity()).m(R$string.quit_setting_email_title).f(R$string.quit_setting_email_content).k(R$string.stay, new DialogInterface.OnClickListener() { // from class: o.rm5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PasswordFragment.K3(dialogInterface, i);
            }
        }).h(R$string.quit, new DialogInterface.OnClickListener() { // from class: o.sm5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PasswordFragment.L3(PasswordFragment.this, dialogInterface, i);
            }
        }).p();
    }

    public final void M3() {
        vr2 vr2Var = this.A;
        if (vr2Var == null) {
            cr3.w("viewBinding");
            vr2Var = null;
        }
        vr2Var.d.startAnimation(r3());
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment
    public void N2() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String str;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int i2;
        Intent intent;
        Intent intent2;
        String string = getResources().getString(R$string.label_vault);
        cr3.e(string, "resources.getString(com.…ase.R.string.label_vault)");
        X2(string);
        vr2 vr2Var = this.A;
        ViewGroup.MarginLayoutParams marginLayoutParams3 = null;
        if (vr2Var == null) {
            cr3.w("viewBinding");
            vr2Var = null;
        }
        vr2Var.c.setOnClickListener(this);
        vr2 vr2Var2 = this.A;
        if (vr2Var2 == null) {
            cr3.w("viewBinding");
            vr2Var2 = null;
        }
        vr2Var2.v.setOnClickListener(this);
        vr2 vr2Var3 = this.A;
        if (vr2Var3 == null) {
            cr3.w("viewBinding");
            vr2Var3 = null;
        }
        vr2Var3.q.setOnClickListener(this);
        vr2 vr2Var4 = this.A;
        if (vr2Var4 == null) {
            cr3.w("viewBinding");
            vr2Var4 = null;
        }
        vr2Var4.u.setOnClickListener(this);
        vr2 vr2Var5 = this.A;
        if (vr2Var5 == null) {
            cr3.w("viewBinding");
            vr2Var5 = null;
        }
        vr2Var5.t.setOnClickListener(this);
        vr2 vr2Var6 = this.A;
        if (vr2Var6 == null) {
            cr3.w("viewBinding");
            vr2Var6 = null;
        }
        vr2Var6.f672o.setOnClickListener(this);
        vr2 vr2Var7 = this.A;
        if (vr2Var7 == null) {
            cr3.w("viewBinding");
            vr2Var7 = null;
        }
        vr2Var7.n.setOnClickListener(this);
        vr2 vr2Var8 = this.A;
        if (vr2Var8 == null) {
            cr3.w("viewBinding");
            vr2Var8 = null;
        }
        vr2Var8.s.setOnClickListener(this);
        vr2 vr2Var9 = this.A;
        if (vr2Var9 == null) {
            cr3.w("viewBinding");
            vr2Var9 = null;
        }
        vr2Var9.r.setOnClickListener(this);
        vr2 vr2Var10 = this.A;
        if (vr2Var10 == null) {
            cr3.w("viewBinding");
            vr2Var10 = null;
        }
        vr2Var10.m.setOnClickListener(this);
        vr2 vr2Var11 = this.A;
        if (vr2Var11 == null) {
            cr3.w("viewBinding");
            vr2Var11 = null;
        }
        vr2Var11.p.setOnClickListener(this);
        vr2 vr2Var12 = this.A;
        if (vr2Var12 == null) {
            cr3.w("viewBinding");
            vr2Var12 = null;
        }
        vr2Var12.i.setOnClickListener(this);
        vr2 vr2Var13 = this.A;
        if (vr2Var13 == null) {
            cr3.w("viewBinding");
            vr2Var13 = null;
        }
        vr2Var13.w.setOnClickListener(this);
        vr2 vr2Var14 = this.A;
        if (vr2Var14 == null) {
            cr3.w("viewBinding");
            vr2Var14 = null;
        }
        ImageView imageView = vr2Var14.c;
        cr3.e(imageView, "viewBinding.ivFragmentPwDelete");
        P3(imageView);
        vr2 vr2Var15 = this.A;
        if (vr2Var15 == null) {
            cr3.w("viewBinding");
            vr2Var15 = null;
        }
        TextView textView = vr2Var15.v;
        cr3.e(textView, "viewBinding.tvFragmentPwZero");
        P3(textView);
        vr2 vr2Var16 = this.A;
        if (vr2Var16 == null) {
            cr3.w("viewBinding");
            vr2Var16 = null;
        }
        TextView textView2 = vr2Var16.q;
        cr3.e(textView2, "viewBinding.tvFragmentPwOne");
        P3(textView2);
        vr2 vr2Var17 = this.A;
        if (vr2Var17 == null) {
            cr3.w("viewBinding");
            vr2Var17 = null;
        }
        TextView textView3 = vr2Var17.u;
        cr3.e(textView3, "viewBinding.tvFragmentPwTwo");
        P3(textView3);
        vr2 vr2Var18 = this.A;
        if (vr2Var18 == null) {
            cr3.w("viewBinding");
            vr2Var18 = null;
        }
        TextView textView4 = vr2Var18.t;
        cr3.e(textView4, "viewBinding.tvFragmentPwThree");
        P3(textView4);
        vr2 vr2Var19 = this.A;
        if (vr2Var19 == null) {
            cr3.w("viewBinding");
            vr2Var19 = null;
        }
        TextView textView5 = vr2Var19.f672o;
        cr3.e(textView5, "viewBinding.tvFragmentPwFour");
        P3(textView5);
        vr2 vr2Var20 = this.A;
        if (vr2Var20 == null) {
            cr3.w("viewBinding");
            vr2Var20 = null;
        }
        TextView textView6 = vr2Var20.n;
        cr3.e(textView6, "viewBinding.tvFragmentPwFive");
        P3(textView6);
        vr2 vr2Var21 = this.A;
        if (vr2Var21 == null) {
            cr3.w("viewBinding");
            vr2Var21 = null;
        }
        TextView textView7 = vr2Var21.s;
        cr3.e(textView7, "viewBinding.tvFragmentPwSix");
        P3(textView7);
        vr2 vr2Var22 = this.A;
        if (vr2Var22 == null) {
            cr3.w("viewBinding");
            vr2Var22 = null;
        }
        TextView textView8 = vr2Var22.r;
        cr3.e(textView8, "viewBinding.tvFragmentPwSeven");
        P3(textView8);
        vr2 vr2Var23 = this.A;
        if (vr2Var23 == null) {
            cr3.w("viewBinding");
            vr2Var23 = null;
        }
        TextView textView9 = vr2Var23.m;
        cr3.e(textView9, "viewBinding.tvFragmentPwEight");
        P3(textView9);
        vr2 vr2Var24 = this.A;
        if (vr2Var24 == null) {
            cr3.w("viewBinding");
            vr2Var24 = null;
        }
        TextView textView10 = vr2Var24.p;
        cr3.e(textView10, "viewBinding.tvFragmentPwNine");
        P3(textView10);
        Bundle arguments = getArguments();
        int i3 = 0;
        if (arguments != null) {
            z = arguments.getBoolean("key_is_from_result");
        } else {
            z = false;
        }
        this.f118o = z;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            z2 = arguments2.getBoolean("key_need_reset_pw");
        } else {
            z2 = false;
        }
        this.m = z2;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            z3 = arguments3.getBoolean("key_need_auto_jump_to_home");
        } else {
            z3 = true;
        }
        this.n = z3;
        if (!TextUtils.isEmpty(J2()) && !this.m) {
            z4 = true;
        } else {
            z4 = false;
        }
        Q3(z4);
        FragmentActivity activity = getActivity();
        if (activity != null && (intent2 = activity.getIntent()) != null) {
            str = intent2.getStringExtra("vault_path");
        } else {
            str = null;
        }
        this.q = str;
        FragmentActivity activity2 = getActivity();
        int i4 = -1;
        if (activity2 != null && (intent = activity2.getIntent()) != null) {
            i4 = intent.getIntExtra("media_type", -1);
        }
        this.s = i4;
        Toolbar L2 = L2();
        cr3.c(L2);
        ViewGroup.LayoutParams layoutParams = L2.getLayoutParams();
        cr3.d(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).topMargin += do7.b(getContext());
        Toolbar L22 = L2();
        cr3.c(L22);
        L22.requestLayout();
        vr2 vr2Var25 = this.A;
        if (vr2Var25 == null) {
            cr3.w("viewBinding");
            vr2Var25 = null;
        }
        vr2Var25.C.setEnabled(true);
        vr2 vr2Var26 = this.A;
        if (vr2Var26 == null) {
            cr3.w("viewBinding");
            vr2Var26 = null;
        }
        vr2Var26.E.setEnabled(false);
        vr2 vr2Var27 = this.A;
        if (vr2Var27 == null) {
            cr3.w("viewBinding");
            vr2Var27 = null;
        }
        vr2Var27.D.setEnabled(false);
        int f = wv6.f(getContext());
        int g = wv6.g(getContext());
        if (1 <= f && f < 1001 && f / g < 1.7777777777777777d) {
            vr2 vr2Var28 = this.A;
            if (vr2Var28 == null) {
                cr3.w("viewBinding");
                vr2Var28 = null;
            }
            LinearLayout linearLayout = vr2Var28.b;
            cr3.e(linearLayout, "initAfterViewCreated$lambda$1");
            ViewKt.m(linearLayout, t3(linearLayout.getPaddingTop()));
            vr2 vr2Var29 = this.A;
            if (vr2Var29 == null) {
                cr3.w("viewBinding");
                vr2Var29 = null;
            }
            TextView textView11 = vr2Var29.l;
            cr3.e(textView11, "initAfterViewCreated$lambda$2");
            ViewGroup.LayoutParams layoutParams2 = textView11.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams != null) {
                i = marginLayoutParams.topMargin;
            } else {
                i = 0;
            }
            ViewKt.k(textView11, t3(i));
            vr2 vr2Var30 = this.A;
            if (vr2Var30 == null) {
                cr3.w("viewBinding");
                vr2Var30 = null;
            }
            LinearLayout linearLayout2 = vr2Var30.d;
            cr3.e(linearLayout2, "initAfterViewCreated$lambda$3");
            ViewGroup.LayoutParams layoutParams3 = linearLayout2.getLayoutParams();
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3;
            } else {
                marginLayoutParams2 = null;
            }
            if (marginLayoutParams2 != null) {
                i2 = marginLayoutParams2.topMargin;
            } else {
                i2 = 0;
            }
            ViewKt.k(linearLayout2, t3(i2));
            vr2 vr2Var31 = this.A;
            if (vr2Var31 == null) {
                cr3.w("viewBinding");
                vr2Var31 = null;
            }
            ConstraintLayout constraintLayout = vr2Var31.f;
            cr3.e(constraintLayout, "initAfterViewCreated$lambda$5");
            ViewGroup.LayoutParams layoutParams4 = constraintLayout.getLayoutParams();
            if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams4;
            }
            if (marginLayoutParams3 != null) {
                i3 = marginLayoutParams3.topMargin;
            }
            ViewKt.k(constraintLayout, t3(i3));
            ViewGroup.LayoutParams layoutParams5 = constraintLayout.getLayoutParams();
            if (layoutParams5 != null) {
                layoutParams5.height -= pn2.a(30.0f);
                constraintLayout.setLayoutParams(layoutParams5);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
    }

    public final void N3(boolean z) {
        vr2 vr2Var = null;
        if (z) {
            if (this.x.length() < 4) {
                vr2 vr2Var2 = this.A;
                if (vr2Var2 == null) {
                    cr3.w("viewBinding");
                    vr2Var2 = null;
                }
                vr2Var2.y.setSelected(false);
                if (this.x.length() < 3) {
                    vr2 vr2Var3 = this.A;
                    if (vr2Var3 == null) {
                        cr3.w("viewBinding");
                        vr2Var3 = null;
                    }
                    vr2Var3.A.setSelected(false);
                    if (this.x.length() < 2) {
                        vr2 vr2Var4 = this.A;
                        if (vr2Var4 == null) {
                            cr3.w("viewBinding");
                            vr2Var4 = null;
                        }
                        vr2Var4.B.setSelected(false);
                        if (this.x.length() == 0) {
                            vr2 vr2Var5 = this.A;
                            if (vr2Var5 == null) {
                                cr3.w("viewBinding");
                            } else {
                                vr2Var = vr2Var5;
                            }
                            vr2Var.z.setSelected(false);
                        }
                    }
                }
            }
        } else if (this.x.length() > 0) {
            vr2 vr2Var6 = this.A;
            if (vr2Var6 == null) {
                cr3.w("viewBinding");
                vr2Var6 = null;
            }
            vr2Var6.z.setSelected(true);
            if (this.x.length() > 1) {
                vr2 vr2Var7 = this.A;
                if (vr2Var7 == null) {
                    cr3.w("viewBinding");
                    vr2Var7 = null;
                }
                vr2Var7.B.setSelected(true);
                if (this.x.length() > 2) {
                    vr2 vr2Var8 = this.A;
                    if (vr2Var8 == null) {
                        cr3.w("viewBinding");
                        vr2Var8 = null;
                    }
                    vr2Var8.A.setSelected(true);
                    if (this.x.length() > 3) {
                        vr2 vr2Var9 = this.A;
                        if (vr2Var9 == null) {
                            cr3.w("viewBinding");
                        } else {
                            vr2Var = vr2Var9;
                        }
                        vr2Var.y.setSelected(true);
                        if (this.x.length() == 4) {
                            String sb = this.x.toString();
                            cr3.e(sb, "stringBuilder.toString()");
                            n3(sb);
                            this.x = new StringBuilder();
                        }
                    }
                }
            }
        }
    }

    public final void O3() {
        vr2 vr2Var = this.A;
        vr2 vr2Var2 = null;
        if (vr2Var == null) {
            cr3.w("viewBinding");
            vr2Var = null;
        }
        vr2Var.z.setEnabled(false);
        vr2 vr2Var3 = this.A;
        if (vr2Var3 == null) {
            cr3.w("viewBinding");
            vr2Var3 = null;
        }
        vr2Var3.B.setEnabled(false);
        vr2 vr2Var4 = this.A;
        if (vr2Var4 == null) {
            cr3.w("viewBinding");
            vr2Var4 = null;
        }
        vr2Var4.A.setEnabled(false);
        vr2 vr2Var5 = this.A;
        if (vr2Var5 == null) {
            cr3.w("viewBinding");
        } else {
            vr2Var2 = vr2Var5;
        }
        vr2Var2.y.setEnabled(false);
    }

    public final void P3(View view) {
        if (ai.h()) {
            Drawable background = view.getBackground();
            cr3.d(background, "null cannot be cast to non-null type android.graphics.drawable.RippleDrawable");
            ((RippleDrawable) background).setHotspotBounds(jk1.a(getContext(), 10.0f), jk1.a(getContext(), 10.0f), jk1.a(getContext(), 50.0f), jk1.a(getContext(), 50.0f));
        }
    }

    public final void Q3(boolean z) {
        Intent intent;
        String str;
        Intent intent2;
        vr2 vr2Var = null;
        if (z) {
            vr2 vr2Var2 = this.A;
            if (vr2Var2 == null) {
                cr3.w("viewBinding");
                vr2Var2 = null;
            }
            vr2Var2.l.setText(R$string.title_enter_your_pw);
            setHasOptionsMenu(true);
            FragmentActivity activity = getActivity();
            if (activity != null && (intent2 = activity.getIntent()) != null) {
                str = intent2.getStringExtra("vault_from");
            } else {
                str = null;
            }
            this.p = str;
            vr2 vr2Var3 = this.A;
            if (vr2Var3 == null) {
                cr3.w("viewBinding");
            } else {
                vr2Var = vr2Var3;
            }
            vr2Var.e.setVisibility(8);
            return;
        }
        vr2 vr2Var4 = this.A;
        if (vr2Var4 == null) {
            cr3.w("viewBinding");
            vr2Var4 = null;
        }
        vr2Var4.e.setVisibility(0);
        vr2 vr2Var5 = this.A;
        if (vr2Var5 == null) {
            cr3.w("viewBinding");
            vr2Var5 = null;
        }
        vr2Var5.l.setText(R$string.title_enter_pw);
        FragmentActivity activity2 = getActivity();
        this.p = (activity2 == null || (intent = activity2.getIntent()) == null || (r7 = intent.getStringExtra("vault_from")) == null) ? "reset_pw" : "reset_pw";
        if (!p3()) {
            vr2 vr2Var6 = this.A;
            if (vr2Var6 == null) {
                cr3.w("viewBinding");
                vr2Var6 = null;
            }
            vr2Var6.D.setVisibility(0);
            vr2 vr2Var7 = this.A;
            if (vr2Var7 == null) {
                cr3.w("viewBinding");
            } else {
                vr2Var = vr2Var7;
            }
            vr2Var.x.setVisibility(0);
        } else {
            vr2 vr2Var8 = this.A;
            if (vr2Var8 == null) {
                cr3.w("viewBinding");
                vr2Var8 = null;
            }
            vr2Var8.D.setVisibility(8);
            vr2 vr2Var9 = this.A;
            if (vr2Var9 == null) {
                cr3.w("viewBinding");
            } else {
                vr2Var = vr2Var9;
            }
            vr2Var.x.setVisibility(8);
        }
        setHasOptionsMenu(false);
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment
    public boolean S2() {
        return false;
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment
    public boolean T2() {
        if (this.k) {
            this.k = false;
            vr2 vr2Var = this.A;
            if (vr2Var == null) {
                cr3.w("viewBinding");
                vr2Var = null;
            }
            vr2Var.l.setText(R$string.title_enter_pw);
            O3();
            B3();
            sq7.i(this.x);
            vr2 vr2Var2 = this.A;
            if (vr2Var2 == null) {
                cr3.w("viewBinding");
                vr2Var2 = null;
            }
            vr2Var2.C.setEnabled(true);
            vr2 vr2Var3 = this.A;
            if (vr2Var3 == null) {
                cr3.w("viewBinding");
                vr2Var3 = null;
            }
            vr2Var3.E.setEnabled(false);
            vr2 vr2Var4 = this.A;
            if (vr2Var4 == null) {
                cr3.w("viewBinding");
                vr2Var4 = null;
            }
            vr2Var4.D.setEnabled(false);
            this.y = null;
            return true;
        }
        if (TextUtils.isEmpty(J2())) {
            lq6.c("password_set_leave");
        }
        if (!this.m && ((TextUtils.isEmpty(this.p) || TextUtils.equals(this.p, "vault_from_temp_left")) && !this.f118o)) {
            Context context = getContext();
            if (context != null) {
                Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
                if (launchIntentForPackage != null) {
                    launchIntentForPackage.setFlags(67108864);
                }
                startActivity(launchIntentForPackage);
            }
            return true;
        }
        return super.T2();
    }

    public final void m3() {
        k31.B(false);
        if (this.f118o) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.setResult(-1);
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.finish();
                return;
            }
            return;
        }
        v3();
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n3(java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dayuwuxian.safebox.ui.password.PasswordFragment.n3(java.lang.String):void");
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean z;
        String str;
        Editable editable;
        String stringExtra;
        if (i != 1023) {
            if (i == 1024 && i2 == -1) {
                vr2 vr2Var = this.A;
                vr2 vr2Var2 = null;
                if (vr2Var == null) {
                    cr3.w("viewBinding");
                    vr2Var = null;
                }
                DrawableCompatEditText drawableCompatEditText = vr2Var.j;
                if (intent != null && (stringExtra = intent.getStringExtra("authAccount")) != null) {
                    editable = eq7.a(stringExtra);
                } else {
                    editable = null;
                }
                drawableCompatEditText.setText(editable);
                vr2 vr2Var3 = this.A;
                if (vr2Var3 == null) {
                    cr3.w("viewBinding");
                    vr2Var3 = null;
                }
                vr2Var3.j.setTextColor(-1);
                vr2 vr2Var4 = this.A;
                if (vr2Var4 == null) {
                    cr3.w("viewBinding");
                    vr2Var4 = null;
                }
                vr2Var4.i.setText(R$string.change);
                vr2 vr2Var5 = this.A;
                if (vr2Var5 == null) {
                    cr3.w("viewBinding");
                } else {
                    vr2Var2 = vr2Var5;
                }
                E3(String.valueOf(vr2Var2.j.getText()));
                lq6.c("email_set_success");
                m3();
                return;
            }
            return;
        }
        if (i2 == -1) {
            V2("");
            EventListPopupWindow eventListPopupWindow = this.z;
            if (eventListPopupWindow != null) {
                eventListPopupWindow.dismiss();
            }
        }
        if (i2 != -1) {
            z = true;
        } else {
            z = false;
        }
        Q3(z);
        if (i2 == -1) {
            if (cr3.a(this.r, "forget_password_popup")) {
                str = "vault_from_forget_dialog";
            } else {
                str = "vault_from_forget_popup";
            }
            this.p = str;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        cr3.f(view, "v");
        if (view.getId() == R$id.tv_skip) {
            lq6.c("click_set_password_process_security_email_skip");
            J3();
        } else if (view.getId() == R$id.save_button) {
            Intent newChooseAccountIntent = AccountPicker.newChooseAccountIntent(null, null, new String[]{"com.google", "com.google.android.legacyimap"}, true, null, null, null, null);
            cr3.e(newChooseAccountIntent, "newChooseAccountIntent(n…, null, null, null, null)");
            startActivityForResult(newChooseAccountIntent, 1024);
        } else if (view instanceof ImageView) {
            if (this.x.length() > 0) {
                StringBuilder sb = this.x;
                sb.deleteCharAt(sb.length() - 1);
                N3(true);
            }
        } else if (view instanceof TextView) {
            this.x.append(((TextView) view).getText());
            N3(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        MenuItem c2;
        MenuItem actionView;
        cr3.f(menu, "menu");
        cr3.f(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        View inflate = View.inflate(getContext(), R$layout.menu_password, null);
        this.l = inflate;
        if (inflate != null) {
            inflate.setOnClickListener(new View.OnClickListener() { // from class: o.nm5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PasswordFragment.A3(PasswordFragment.this, view);
                }
            });
        }
        MenuItem add = menu.add(0, com.wandoujia.base.R$id.action_menu_forget_pw, 2, getString(R$string.forget_password));
        if (add != null && (c2 = xq4.c(add, R$drawable.ic_more_vertical, R$color.content_main)) != null && (actionView = c2.setActionView(this.l)) != null) {
            actionView.setShowAsAction(2);
        }
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        if (onCreateView != null) {
            vr2 a2 = vr2.a(onCreateView);
            cr3.e(a2, "bind(it)");
            this.A = a2;
            return onCreateView;
        }
        return null;
    }

    public final boolean p3() {
        return ((Boolean) this.v.e(this, C[1])).booleanValue();
    }

    public final boolean q3() {
        return ((Boolean) this.u.e(this, C[0])).booleanValue();
    }

    public final TranslateAnimation r3() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 30.0f, 0.0f, 0.0f);
        translateAnimation.setInterpolator(new CycleInterpolator(3.0f));
        translateAnimation.setDuration(700L);
        translateAnimation.setAnimationListener(new b());
        return translateAnimation;
    }

    public final StringBuilder s3() {
        return this.x;
    }

    public final boolean u3() {
        if (!cr3.a(this.p, "download_vault_switch") && !cr3.a(this.p, "batch_download_vault_switch")) {
            return false;
        }
        return true;
    }

    public final void v3() {
        rx.c q;
        if (!this.m && !u3()) {
            if (cr3.a(this.p, "vault_from_temp_left")) {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                    return;
                }
                return;
            }
            final String str = this.q;
            if (str != null) {
                fk8 M2 = M2();
                if (M2 != null && (q = M2.q(str, this.p)) != null) {
                    final vu2 vu2Var = new vu2() { // from class: com.dayuwuxian.safebox.ui.password.PasswordFragment$jumpToMainPage$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // o.vu2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((String) obj);
                            return dd8.a;
                        }

                        public final void invoke(String str2) {
                            fk8 M22;
                            fk8 M23;
                            M22 = PasswordFragment.this.M2();
                            if (M22 != null) {
                                M22.i(true, vu0.f(str));
                            }
                            M23 = PasswordFragment.this.M2();
                            if (M23 != null) {
                                M23.e();
                            }
                            q48.e(PasswordFragment.this.getContext(), R$string.snack_lock_success);
                        }
                    };
                    q.s0(new w3() { // from class: o.om5
                        @Override // o.w3
                        public final void call(Object obj) {
                            PasswordFragment.x3(vu2.this, obj);
                        }
                    }, new w3() { // from class: o.pm5
                        @Override // o.w3
                        public final void call(Object obj) {
                            PasswordFragment.y3(str, this, (Throwable) obj);
                        }
                    });
                }
                FragmentActivity activity2 = getActivity();
                if (activity2 != null) {
                    activity2.onBackPressed();
                    return;
                }
                return;
            } else if (!cr3.a(this.p, "myfiles_music") && !cr3.a(this.p, "myfiles_download") && !cr3.a(this.p, "myfiles_video") && !cr3.a(this.p, "vault") && !cr3.a(this.p, "outside")) {
                Context context = getContext();
                cr3.d(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                int backStackEntryCount = ((AppCompatActivity) context).getSupportFragmentManager().getBackStackEntryCount();
                FragmentActivity activity3 = getActivity();
                if (activity3 != null) {
                    activity3.onBackPressed();
                }
                if (backStackEntryCount <= 0 && this.n && (getActivity() instanceof BaseSafeBoxActivity)) {
                    Bundle bundle = new Bundle();
                    bundle.putString("vault_from", this.p);
                    bundle.putInt("media_type", this.s);
                    FragmentActivity activity4 = getActivity();
                    cr3.d(activity4, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.base.BaseSafeBoxActivity");
                    ((BaseSafeBoxActivity) activity4).E0(SafeBoxHomeFragment.class.getCanonicalName(), getActivity(), bundle, false);
                    return;
                }
                return;
            } else {
                FragmentActivity activity5 = getActivity();
                if (activity5 != null) {
                    activity5.finish();
                    return;
                }
                return;
            }
        }
        if (u3()) {
            w3(new Preference("key_has_lock_download", Boolean.FALSE, null, null, 12, null), true);
            RxBus.d().i(new RxBus.d(1127));
        }
        FragmentActivity activity6 = getActivity();
        if (activity6 != null) {
            activity6.onBackPressed();
        }
    }

    public final void z3(String str) {
        Bundle bundle;
        if (getActivity() instanceof BaseSafeBoxActivity) {
            this.r = str;
            FragmentActivity activity = getActivity();
            cr3.d(activity, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.base.BaseSafeBoxActivity");
            BaseSafeBoxActivity baseSafeBoxActivity = (BaseSafeBoxActivity) activity;
            String canonicalName = SecurityEmailFragment.class.getCanonicalName();
            FragmentActivity activity2 = getActivity();
            Context context = getContext();
            if (context != null) {
                bundle = SecurityEmailFragment.q.b(context);
            } else {
                bundle = null;
            }
            baseSafeBoxActivity.G0(null, this, canonicalName, activity2, bundle, false, 1023);
        }
    }
}
