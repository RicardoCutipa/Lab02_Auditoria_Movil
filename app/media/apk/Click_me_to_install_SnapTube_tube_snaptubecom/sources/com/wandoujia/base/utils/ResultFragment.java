package com.wandoujia.base.utils;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.fragment.app.Fragment;
import com.google.android.gms.cloudmessaging.CloudMessagingReceiver;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.ResultFragment;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.dd8;
import o.k6;
import o.n6;
import o.nf1;
import o.q6;
import o.r6;
import o.s6;
import o.t6;
import o.tu2;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0005\u0018\u0000 C2\u00020\u0001:\u0001DB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eR:\u0010\u0019\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010\u0012\u0004\u0012\u00020\b0\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R0\u0010\u001e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020\b0\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u0016\"\u0004\b\u001d\u0010\u0018R(\u0010&\u001a\b\u0012\u0004\u0012\u00020\b0\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R,\u0010/\u001a\f\u0012\u0006\b\u0001\u0012\u00020(\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\"\u00108\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010\u001a0\u001a048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\"\u0010:\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010\u001a0\u001a048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00107R\"\u0010=\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010;0;048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00107R\"\u0010?\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010\u001a0\u001a048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00107R.\u0010B\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0011 5*\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010@0@048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u00107¨\u0006E"}, d2 = {"Lcom/wandoujia/base/utils/ResultFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/os/Bundle;", "arguments", "Lo/k6;", "options", "Lo/dd8;", "K2", "(Landroid/os/Bundle;Lo/k6;)V", "Landroidx/activity/result/ActivityResult;", DbParams.KEY_CHANNEL_RESULT, "I2", "(Landroidx/activity/result/ActivityResult;)V", "Lkotlin/Function1;", "", "", "", "b", "Lo/vu2;", "getOnPermissionsResult", "()Lo/vu2;", "setOnPermissionsResult", "(Lo/vu2;)V", "onPermissionsResult", "Landroid/content/Intent;", c.a, "getOnSuccess", "N2", "onSuccess", "Lkotlin/Function0;", "d", "Lo/tu2;", "getOnFail", "()Lo/tu2;", "M2", "(Lo/tu2;)V", "onFail", "Ljava/lang/Class;", "", "e", "Ljava/lang/Class;", "getTargetClazz", "()Ljava/lang/Class;", "O2", "(Ljava/lang/Class;)V", "targetClazz", "", f.c, "I", "code", "Lo/t6;", "kotlin.jvm.PlatformType", "g", "Lo/t6;", "intentLauncher", h.a, "normalLauncher", "Landroidx/activity/result/IntentSenderRequest;", "i", "intentSenderLauncher", "j", "requestWriteSettingsLauncher", "", CampaignEx.JSON_KEY_AD_K, "requestNormalPermissionLauncher", "l", "a", "base_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nResultFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResultFragment.kt\ncom/wandoujia/base/utils/ResultFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,271:1\n1#2:272\n*E\n"})
/* loaded from: classes4.dex */
public final class ResultFragment extends Fragment {
    public static final a l = new a(null);
    public Class e;
    public final t6 g;
    public final t6 h;
    public final t6 i;
    public final t6 j;
    public final t6 k;
    public vu2 b = new vu2() { // from class: com.wandoujia.base.utils.ResultFragment$onPermissionsResult$1
        public final void invoke(@NotNull Map<String, Boolean> map) {
            cr3.f(map, "it");
        }

        @Override // o.vu2
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Map) obj);
            return dd8.a;
        }
    };
    public vu2 c = new vu2() { // from class: com.wandoujia.base.utils.ResultFragment$onSuccess$1
        public final void invoke(@Nullable Intent intent) {
        }

        @Override // o.vu2
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Intent) obj);
            return dd8.a;
        }
    };
    public tu2 d = new tu2() { // from class: com.wandoujia.base.utils.ResultFragment$onFail$1
        /* renamed from: invoke  reason: collision with other method in class */
        public final void m364invoke() {
        }

        @Override // o.tu2
        public /* bridge */ /* synthetic */ Object invoke() {
            m364invoke();
            return dd8.a;
        }
    };
    public int f = -1;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public ResultFragment() {
        t6 registerForActivityResult = registerForActivityResult(new r6(), new n6() { // from class: o.qk6
            @Override // o.n6
            public final void onActivityResult(Object obj) {
                ResultFragment.F2(ResultFragment.this, (ActivityResult) obj);
            }
        });
        cr3.e(registerForActivityResult, "registerForActivityResul…  processResult(it)\n    }");
        this.g = registerForActivityResult;
        t6 registerForActivityResult2 = registerForActivityResult(new r6(), new n6() { // from class: o.rk6
            @Override // o.n6
            public final void onActivityResult(Object obj) {
                ResultFragment.H2(ResultFragment.this, (ActivityResult) obj);
            }
        });
        cr3.e(registerForActivityResult2, "registerForActivityResul…ess.invoke(it.data)\n    }");
        this.h = registerForActivityResult2;
        t6 registerForActivityResult3 = registerForActivityResult(new s6(), new n6() { // from class: o.sk6
            @Override // o.n6
            public final void onActivityResult(Object obj) {
                ResultFragment.G2(ResultFragment.this, (ActivityResult) obj);
            }
        });
        cr3.e(registerForActivityResult3, "registerForActivityResul…  processResult(it)\n    }");
        this.i = registerForActivityResult3;
        t6 registerForActivityResult4 = registerForActivityResult(new r6(), new n6() { // from class: o.tk6
            @Override // o.n6
            public final void onActivityResult(Object obj) {
                ResultFragment.L2(ResultFragment.this, (ActivityResult) obj);
            }
        });
        cr3.e(registerForActivityResult4, "registerForActivityResul…il.invoke()\n      }\n    }");
        this.j = registerForActivityResult4;
        t6 registerForActivityResult5 = registerForActivityResult(new q6(), new n6() { // from class: o.uk6
            @Override // o.n6
            public final void onActivityResult(Object obj) {
                ResultFragment.J2(ResultFragment.this, (Map) obj);
            }
        });
        cr3.e(registerForActivityResult5, "registerForActivityResul…nvoke(grantResults)\n    }");
        this.k = registerForActivityResult5;
    }

    public static final void F2(ResultFragment resultFragment, ActivityResult activityResult) {
        cr3.f(resultFragment, "this$0");
        cr3.e(activityResult, "it");
        resultFragment.I2(activityResult);
    }

    public static final void G2(ResultFragment resultFragment, ActivityResult activityResult) {
        cr3.f(resultFragment, "this$0");
        cr3.e(activityResult, "it");
        resultFragment.I2(activityResult);
    }

    public static final void H2(ResultFragment resultFragment, ActivityResult activityResult) {
        cr3.f(resultFragment, "this$0");
        resultFragment.c.invoke(activityResult.a());
    }

    public static final void J2(ResultFragment resultFragment, Map map) {
        cr3.f(resultFragment, "this$0");
        vu2 vu2Var = resultFragment.b;
        cr3.e(map, "grantResults");
        vu2Var.invoke(map);
    }

    public static final void L2(ResultFragment resultFragment, ActivityResult activityResult) {
        boolean canWrite;
        cr3.f(resultFragment, "this$0");
        if (Build.VERSION.SDK_INT >= 23) {
            canWrite = Settings.System.canWrite(resultFragment.requireActivity());
            if (canWrite) {
                resultFragment.c.invoke(null);
                return;
            }
        }
        resultFragment.d.invoke();
    }

    public final void I2(ActivityResult activityResult) {
        if (activityResult.b() == -1) {
            this.c.invoke(activityResult.a());
        } else {
            this.d.invoke();
        }
    }

    public final void K2(Bundle bundle, k6 k6Var) {
        int i = -1;
        if (bundle != null) {
            i = bundle.getInt("request_code", -1);
        }
        this.f = i;
        int i2 = 1;
        if (bundle != null) {
            i2 = bundle.getInt("start_type", 1);
        }
        Intent intent = null;
        Intent intent2 = null;
        PendingIntent pendingIntent = null;
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 != 4) {
                    if (bundle != null) {
                        intent2 = (Intent) bundle.getParcelable("intent");
                    }
                    if (intent2 == null) {
                        intent2 = new Intent();
                    }
                    Class<?> cls = this.e;
                    if (cls != null) {
                        intent2.setClass(requireContext(), cls);
                    }
                    try {
                        this.h.launch(intent2);
                        return;
                    } catch (Exception e) {
                        ProductionEnv.throwExceptForDebugging(e);
                        this.d.invoke();
                        return;
                    }
                }
                Intent intent3 = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
                String packageName = requireActivity().getPackageName();
                intent3.setData(Uri.parse("package:" + packageName));
                try {
                    this.j.launch(intent3);
                    return;
                } catch (Exception unused) {
                    this.d.invoke();
                    return;
                }
            }
            if (bundle != null) {
                pendingIntent = (PendingIntent) bundle.getParcelable(CloudMessagingReceiver.IntentKeys.PENDING_INTENT);
            }
            if (pendingIntent != null) {
                try {
                    IntentSender intentSender = pendingIntent.getIntentSender();
                    cr3.e(intentSender, "this.intentSender");
                    this.i.launch(new IntentSenderRequest.Builder(intentSender).a());
                    return;
                } catch (Exception unused2) {
                    this.d.invoke();
                    return;
                }
            }
            return;
        }
        if (bundle != null) {
            intent = (Intent) bundle.getParcelable("intent");
        }
        try {
            this.g.launch(intent, k6Var);
        } catch (Exception unused3) {
            this.d.invoke();
        }
    }

    public final void M2(tu2 tu2Var) {
        cr3.f(tu2Var, "<set-?>");
        this.d = tu2Var;
    }

    public final void N2(vu2 vu2Var) {
        cr3.f(vu2Var, "<set-?>");
        this.c = vu2Var;
    }

    public final void O2(Class cls) {
        this.e = cls;
    }
}
