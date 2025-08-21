package com.snaptube.premium.home.social;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.n;
import com.mbridge.msdk.c.h;
import com.snaptube.base.BaseActivity;
import com.snaptube.base.ktx.ObservableKt;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.dialog.coordinator.PopCoordinator;
import com.snaptube.premium.dialog.coordinator.element.CopyLinkPopElement;
import com.snaptube.premium.home.social.SocialGuideAdActivity;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.wandoujia.base.utils.RxBus;
import dagger.Lazy;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.dd8;
import o.i14;
import o.nf1;
import o.qr7;
import o.th3;
import o.tu2;
import o.um6;
import o.v6;
import o.vu2;
import o.ws2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 ;2\u00020\u0001:\u0002<=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\r\u0010\u0003J\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J!\u0010\u0016\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0016\u0010$\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001b\u00101\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u001a\u001a\u0004\b/\u00100R*\u0010:\u001a\n\u0012\u0004\u0012\u000203\u0018\u0001028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006>"}, d2 = {"Lcom/snaptube/premium/home/social/SocialGuideAdActivity;", "Lcom/snaptube/base/BaseActivity;", "<init>", "()V", "Lo/dd8;", "z0", "H0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onBackPressed", "onDestroy", "", "B0", "()Ljava/lang/String;", "C0", "L0", IntentUtil.POS, "", "durationMs", "E0", "(Ljava/lang/String;J)V", "Lo/v6;", "b", "Lo/i14;", "A0", "()Lo/v6;", "binding", c.a, "Ljava/lang/String;", "d", "from", "e", "J", "start", "", f.c, "I", "tabId", "Lo/qr7;", "g", "Lo/qr7;", "subscription", "Lcom/snaptube/premium/home/social/a;", h.a, "D0", "()Lcom/snaptube/premium/home/social/a;", "viewModel", "Ldagger/Lazy;", "Lo/th3;", "i", "Ldagger/Lazy;", "getEngine", "()Ldagger/Lazy;", "setEngine", "(Ldagger/Lazy;)V", "engine", "j", "a", "GuideModel", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSocialGuideAdActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SocialGuideAdActivity.kt\ncom/snaptube/premium/home/social/SocialGuideAdActivity\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n+ 3 FragmentActivity.kt\ncom/snaptube/ktx/activity/FragmentActivityKt\n+ 4 Any.kt\ncom/snaptube/ktx/AnyKt\n*L\n1#1,163:1\n17#2:164\n41#3,2:165\n8#4:167\n*S KotlinDebug\n*F\n+ 1 SocialGuideAdActivity.kt\ncom/snaptube/premium/home/social/SocialGuideAdActivity\n*L\n37#1:164\n44#1:165,2\n89#1:167\n*E\n"})
/* loaded from: classes4.dex */
public final class SocialGuideAdActivity extends BaseActivity {
    public static final a j = new a(null);
    public final i14 b;
    public String c;
    public String d;
    public long e;
    public int f;
    public qr7 g;
    public final i14 h;
    @Inject
    @Nullable
    private Lazy<th3> i;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(Context context, int i, Map map) {
            cr3.f(context, "context");
            cr3.f(map, "extraMap");
            Intent intent = new Intent(context, SocialGuideAdActivity.class);
            intent.putExtra("position_source", (String) map.get("position_source"));
            intent.putExtra("from", (String) map.get("from"));
            intent.putExtra("title", (String) map.get("title"));
            intent.putExtra("site_name", (String) map.get("site_name"));
            intent.putExtra("seek_pos", i);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public SocialGuideAdActivity() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.b = b.a(lazyThreadSafetyMode, new tu2() { // from class: com.snaptube.premium.home.social.SocialGuideAdActivity$special$$inlined$viewBinding$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final v6 invoke() {
                Object invoke = v6.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, FragmentActivity.this.getLayoutInflater());
                if (invoke != null) {
                    return (v6) invoke;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.snaptube.premium.databinding.ActivitySocialGuideAdBinding");
            }
        });
        this.h = b.a(lazyThreadSafetyMode, new tu2() { // from class: com.snaptube.premium.home.social.SocialGuideAdActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.snaptube.premium.home.social.a, o.gt8] */
            /* JADX WARN: Type inference failed for: r0v3, types: [com.snaptube.premium.home.social.a, o.gt8] */
            @Override // o.tu2
            @NotNull
            public final a invoke() {
                ?? a2;
                n.b bVar = n.b.this;
                return (bVar == null || (a2 = new n(this, bVar).a(a.class)) == 0) ? new n(this).a(a.class) : a2;
            }
        });
    }

    public static final void G0(SocialGuideAdActivity socialGuideAdActivity, View view) {
        cr3.f(socialGuideAdActivity, "this$0");
        socialGuideAdActivity.finish();
        socialGuideAdActivity.E0(socialGuideAdActivity.c, System.currentTimeMillis() - socialGuideAdActivity.e);
    }

    private final void H0() {
        GuideModel s = D0().s(this.f, B0(), C0());
        if (s != null) {
            ws2.a(this, R.id.fragment_container, SocialGuideFragment.f.a(s, this.c, this.d));
        }
    }

    private final void z0() {
        PopCoordinator.i0(this).d().b(new CopyLinkPopElement(this, this.i)).complete();
    }

    public final v6 A0() {
        return (v6) this.b.getValue();
    }

    public final String B0() {
        Intent intent = getIntent();
        if (intent != null) {
            return intent.getStringExtra("title");
        }
        return null;
    }

    public final String C0() {
        Intent intent = getIntent();
        if (intent != null) {
            return intent.getStringExtra("site_name");
        }
        return null;
    }

    public final com.snaptube.premium.home.social.a D0() {
        return (com.snaptube.premium.home.social.a) this.h.getValue();
    }

    public final void E0(String str, long j2) {
        new ReportPropertyBuilder().setEventName("Click").setAction("external_download_ad_back").setProperty("from", this.d).setProperty("position_source", str).setProperty("ad_show_time", Long.valueOf(j2)).reportEvent();
    }

    public final void L0() {
        rx.c c = RxBus.d().c(1274);
        cr3.e(c, "getInstance().filter(Eve…EVENT_CLOSE_SOCIAL_GUIDE)");
        this.g = ObservableKt.i(c, new vu2() { // from class: com.snaptube.premium.home.social.SocialGuideAdActivity$subscribeEvent$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                SocialGuideAdActivity.this.finish();
            }
        });
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        E0(this.c, System.currentTimeMillis() - this.e);
    }

    @Override // com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        setContentView(A0().b());
        L0();
        Intent intent = getIntent();
        String str2 = null;
        if (intent != null) {
            str = intent.getStringExtra("position_source");
        } else {
            str = null;
        }
        this.c = str;
        Intent intent2 = getIntent();
        if (intent2 != null) {
            str2 = intent2.getStringExtra("from");
        }
        this.d = str2;
        Intent intent3 = getIntent();
        int i = 1;
        if (intent3 != null) {
            i = intent3.getIntExtra("seek_pos", 1);
        }
        this.f = i;
        A0().c.setOnClickListener(new View.OnClickListener() { // from class: o.yg7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SocialGuideAdActivity.G0(SocialGuideAdActivity.this, view);
            }
        });
        H0();
        z0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        qr7 qr7Var = this.g;
        if (qr7Var != null) {
            um6.a(qr7Var);
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.e == 0) {
            this.e = System.currentTimeMillis();
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b&\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0010J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0088\u0001\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010-J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u000101HÖ\u0003J\t\u00102\u001a\u00020\u0003HÖ\u0001J\t\u00103\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001a¨\u00064"}, d2 = {"Lcom/snaptube/premium/home/social/SocialGuideAdActivity$GuideModel;", "Ljava/io/Serializable;", "tabId", "", "tabName", "", "tabIcon", "pkgNames", "", "tip1", "img1", "tip2", "img2", "tip3", "img3", "siteName", "(ILjava/lang/String;ILjava/util/List;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getImg1", "()I", "getImg2", "getImg3", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPkgNames", "()Ljava/util/List;", "getSiteName", "()Ljava/lang/String;", "getTabIcon", "getTabId", "getTabName", "getTip1", "getTip2", "getTip3", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ILjava/lang/String;ILjava/util/List;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/snaptube/premium/home/social/SocialGuideAdActivity$GuideModel;", "equals", "", "other", "", "hashCode", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class GuideModel implements Serializable {
        private final int img1;
        private final int img2;
        @Nullable
        private final Integer img3;
        @NotNull
        private final List<String> pkgNames;
        @Nullable
        private final String siteName;
        private final int tabIcon;
        private final int tabId;
        @NotNull
        private final String tabName;
        @NotNull
        private final String tip1;
        @NotNull
        private final String tip2;
        @Nullable
        private final String tip3;

        public GuideModel(int i, @NotNull String str, int i2, @NotNull List<String> list, @NotNull String str2, int i3, @NotNull String str3, int i4, @Nullable String str4, @Nullable Integer num, @Nullable String str5) {
            cr3.f(str, "tabName");
            cr3.f(list, "pkgNames");
            cr3.f(str2, "tip1");
            cr3.f(str3, "tip2");
            this.tabId = i;
            this.tabName = str;
            this.tabIcon = i2;
            this.pkgNames = list;
            this.tip1 = str2;
            this.img1 = i3;
            this.tip2 = str3;
            this.img2 = i4;
            this.tip3 = str4;
            this.img3 = num;
            this.siteName = str5;
        }

        public final int component1() {
            return this.tabId;
        }

        @Nullable
        public final Integer component10() {
            return this.img3;
        }

        @Nullable
        public final String component11() {
            return this.siteName;
        }

        @NotNull
        public final String component2() {
            return this.tabName;
        }

        public final int component3() {
            return this.tabIcon;
        }

        @NotNull
        public final List<String> component4() {
            return this.pkgNames;
        }

        @NotNull
        public final String component5() {
            return this.tip1;
        }

        public final int component6() {
            return this.img1;
        }

        @NotNull
        public final String component7() {
            return this.tip2;
        }

        public final int component8() {
            return this.img2;
        }

        @Nullable
        public final String component9() {
            return this.tip3;
        }

        @NotNull
        public final GuideModel copy(int i, @NotNull String str, int i2, @NotNull List<String> list, @NotNull String str2, int i3, @NotNull String str3, int i4, @Nullable String str4, @Nullable Integer num, @Nullable String str5) {
            cr3.f(str, "tabName");
            cr3.f(list, "pkgNames");
            cr3.f(str2, "tip1");
            cr3.f(str3, "tip2");
            return new GuideModel(i, str, i2, list, str2, i3, str3, i4, str4, num, str5);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof GuideModel) {
                GuideModel guideModel = (GuideModel) obj;
                return this.tabId == guideModel.tabId && cr3.a(this.tabName, guideModel.tabName) && this.tabIcon == guideModel.tabIcon && cr3.a(this.pkgNames, guideModel.pkgNames) && cr3.a(this.tip1, guideModel.tip1) && this.img1 == guideModel.img1 && cr3.a(this.tip2, guideModel.tip2) && this.img2 == guideModel.img2 && cr3.a(this.tip3, guideModel.tip3) && cr3.a(this.img3, guideModel.img3) && cr3.a(this.siteName, guideModel.siteName);
            }
            return false;
        }

        public final int getImg1() {
            return this.img1;
        }

        public final int getImg2() {
            return this.img2;
        }

        @Nullable
        public final Integer getImg3() {
            return this.img3;
        }

        @NotNull
        public final List<String> getPkgNames() {
            return this.pkgNames;
        }

        @Nullable
        public final String getSiteName() {
            return this.siteName;
        }

        public final int getTabIcon() {
            return this.tabIcon;
        }

        public final int getTabId() {
            return this.tabId;
        }

        @NotNull
        public final String getTabName() {
            return this.tabName;
        }

        @NotNull
        public final String getTip1() {
            return this.tip1;
        }

        @NotNull
        public final String getTip2() {
            return this.tip2;
        }

        @Nullable
        public final String getTip3() {
            return this.tip3;
        }

        public int hashCode() {
            int hashCode = ((((((((((((((this.tabId * 31) + this.tabName.hashCode()) * 31) + this.tabIcon) * 31) + this.pkgNames.hashCode()) * 31) + this.tip1.hashCode()) * 31) + this.img1) * 31) + this.tip2.hashCode()) * 31) + this.img2) * 31;
            String str = this.tip3;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            Integer num = this.img3;
            int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            String str2 = this.siteName;
            return hashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            int i = this.tabId;
            String str = this.tabName;
            int i2 = this.tabIcon;
            List<String> list = this.pkgNames;
            String str2 = this.tip1;
            int i3 = this.img1;
            String str3 = this.tip2;
            int i4 = this.img2;
            String str4 = this.tip3;
            Integer num = this.img3;
            String str5 = this.siteName;
            return "GuideModel(tabId=" + i + ", tabName=" + str + ", tabIcon=" + i2 + ", pkgNames=" + list + ", tip1=" + str2 + ", img1=" + i3 + ", tip2=" + str3 + ", img2=" + i4 + ", tip3=" + str4 + ", img3=" + num + ", siteName=" + str5 + ")";
        }

        public /* synthetic */ GuideModel(int i, String str, int i2, List list, String str2, int i3, String str3, int i4, String str4, Integer num, String str5, int i5, nf1 nf1Var) {
            this(i, str, i2, list, str2, i3, str3, i4, str4, num, (i5 & 1024) != 0 ? str : str5);
        }
    }
}
