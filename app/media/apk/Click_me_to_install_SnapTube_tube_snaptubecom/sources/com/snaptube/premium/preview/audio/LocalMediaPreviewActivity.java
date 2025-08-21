package com.snaptube.premium.preview.audio;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.n;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.BaseSwipeBackActivity;
import com.snaptube.premium.localplay.LocalPlayController;
import com.snaptube.premium.log.AppStartRecorder;
import com.snaptube.premium.preview.audio.AudioPreviewFragment;
import com.snaptube.premium.preview.guide.LocalPlayGuideHelper;
import com.snaptube.premium.preview.video.LocalPlaybackViewModel;
import com.snaptube.premium.preview.video.LocalVideoPlayFragment;
import com.snaptube.premium.service.PlayerService;
import com.snaptube.premium.viewmodel.UiDarkConfig;
import com.snaptube.premium.views.PopupFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.b;
import kotlin.collections.d;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.dd8;
import o.ee1;
import o.eg3;
import o.i14;
import o.k24;
import o.m03;
import o.mt8;
import o.nf1;
import o.no5;
import o.tu2;
import o.v45;
import o.ve6;
import o.wq7;
import o.x54;
import o.x71;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 P2\u00020\u00012\u00020\u0002:\u0001QB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u0017J+\u0010 \u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b \u0010!J+\u0010\"\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b\"\u0010!J\u001b\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0007H\u0002¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0015H\u0002¢\u0006\u0004\b&\u0010\u0017J\u000f\u0010'\u001a\u00020\u0015H\u0002¢\u0006\u0004\b'\u0010\u0017J\u000f\u0010(\u001a\u00020\u0007H\u0002¢\u0006\u0004\b(\u0010\u0004J\u0017\u0010)\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b)\u0010\u0013J\u0017\u0010*\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b,\u0010\u0013J\u0017\u0010-\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b-\u0010\u0013J\u000f\u0010.\u001a\u00020\u0007H\u0002¢\u0006\u0004\b.\u0010\u0004J\u0019\u0010/\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b1\u0010\u0013R\u001b\u00107\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001b\u0010<\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u00104\u001a\u0004\b:\u0010;R\u0018\u0010?\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010B\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u001b\u0010G\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u00104\u001a\u0004\bE\u0010FR\u0016\u0010I\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010AR\u0016\u0010K\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010AR\u0016\u0010M\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010AR\u0016\u0010O\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010A¨\u0006R"}, d2 = {"Lcom/snaptube/premium/preview/audio/LocalMediaPreviewActivity;", "Lcom/snaptube/premium/activity/BaseSwipeBackActivity;", "Lo/v45$a;", "<init>", "()V", "Landroid/content/Context;", "newBase", "Lo/dd8;", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "onResume", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "onBackPressed", "", "useThemeColor", "()Z", "forceUseNightMode", "z", "G0", "Lcom/snaptube/player_guide/PlayerGuideAdPos;", AdFbPostKey.AD_POS, "", "", SnapAdConstants.KEY_PARAMS, "P0", "(Lcom/snaptube/player_guide/PlayerGuideAdPos;Ljava/util/Map;)Z", "N0", "L0", "()Ljava/util/Map;", "a1", "g1", "f1", "O0", "b1", "c1", "(Landroid/content/Intent;)Z", "d1", "Q0", "h1", "W0", "(Landroid/content/Intent;)Ljava/lang/String;", "H0", "Lcom/snaptube/premium/localplay/LocalPlayController;", h.a, "Lo/i14;", "X0", "()Lcom/snaptube/premium/localplay/LocalPlayController;", "playController", "Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel;", "i", "Z0", "()Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel;", "viewModel", "j", "Ljava/lang/String;", "mediaType", CampaignEx.JSON_KEY_AD_K, "Z", "isSecretMedia", "Lcom/snaptube/premium/preview/guide/LocalPlayGuideHelper;", "l", "T0", "()Lcom/snaptube/premium/preview/guide/LocalPlayGuideHelper;", "localPlayGuideHelper", "m", "needResumeCreateFragment", "n", "needResumeActiveGuideApp", o.a, "needResumeFinish", TtmlNode.TAG_P, "firstResume", "q", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nLocalMediaPreviewActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalMediaPreviewActivity.kt\ncom/snaptube/premium/preview/audio/LocalMediaPreviewActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 Boolean.kt\ncom/snaptube/ktx/BooleanKt\n+ 4 Any.kt\ncom/snaptube/ktx/AnyKt\n*L\n1#1,399:1\n75#2,13:400\n10#3,4:413\n8#4:417\n8#4:418\n8#4:419\n*S KotlinDebug\n*F\n+ 1 LocalMediaPreviewActivity.kt\ncom/snaptube/premium/preview/audio/LocalMediaPreviewActivity\n*L\n45#1:400,13\n159#1:413,4\n261#1:417\n264#1:418\n265#1:419\n*E\n"})
/* loaded from: classes4.dex */
public final class LocalMediaPreviewActivity extends BaseSwipeBackActivity implements v45.a {
    public static final a q = new a(null);
    public final i14 h = b.b(new tu2() { // from class: com.snaptube.premium.preview.audio.LocalMediaPreviewActivity$playController$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final LocalPlayController invoke() {
            return new LocalPlayController(LocalMediaPreviewActivity.this);
        }
    });
    public final i14 i = new ViewModelLazy(ve6.b(LocalPlaybackViewModel.class), new tu2() { // from class: com.snaptube.premium.preview.audio.LocalMediaPreviewActivity$special$$inlined$viewModels$default$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final mt8 invoke() {
            return ComponentActivity.this.getViewModelStore();
        }
    }, new tu2() { // from class: com.snaptube.premium.preview.audio.LocalMediaPreviewActivity$special$$inlined$viewModels$default$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final n.b invoke() {
            return ComponentActivity.this.getDefaultViewModelProviderFactory();
        }
    }, new tu2() { // from class: com.snaptube.premium.preview.audio.LocalMediaPreviewActivity$special$$inlined$viewModels$default$3
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final x71 invoke() {
            x71 x71Var;
            tu2 tu2Var = tu2.this;
            return (tu2Var == null || (x71Var = (x71) tu2Var.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : x71Var;
        }
    });
    public String j;
    public boolean k;
    public final i14 l;
    public boolean m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f456o;
    public boolean p;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public LocalMediaPreviewActivity() {
        Intent intent = getIntent();
        this.k = intent != null ? intent.getBooleanExtra("extra_is_secret_media", false) : false;
        this.l = b.b(new tu2() { // from class: com.snaptube.premium.preview.audio.LocalMediaPreviewActivity$localPlayGuideHelper$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final LocalPlayGuideHelper invoke() {
                return new LocalPlayGuideHelper(LocalMediaPreviewActivity.this.getIntent());
            }
        });
        this.p = true;
    }

    public final boolean G0() {
        PlayerGuideAdPos n = LocalPlayGuideHelper.h.n(this.j);
        T0().o(n);
        if (T0().s(false)) {
            finish();
            return true;
        } else if (N0(n, L0())) {
            return true;
        } else {
            if (!T0().r(n)) {
                return false;
            }
            finish();
            return true;
        }
    }

    public final void H0(Intent intent) {
        Bundle bundle = new Bundle();
        bundle.putString("position_source", "share_local_media");
        bundle.putParcelable("DATA_URI", intent.getData());
        dd8 dd8Var = dd8.a;
        intent.putExtra("report_params", bundle);
    }

    public final Map L0() {
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return d.g();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : extras.keySet()) {
            String string = extras.getString(str);
            if (string != null) {
                cr3.e(str, "key");
                cr3.e(string, "it");
                linkedHashMap.put(str, string);
            }
        }
        return linkedHashMap;
    }

    public final boolean N0(PlayerGuideAdPos playerGuideAdPos, Map map) {
        Intent intent = getIntent();
        if (intent != null && intent.getBooleanExtra("extra_disable_app_guide", false)) {
            return false;
        }
        if (!m03.b0().b(playerGuideAdPos)) {
            if (T0().d(playerGuideAdPos, map)) {
                this.n = true;
                this.f456o = true;
                return true;
            } else if (!T0().e(playerGuideAdPos, map)) {
                return false;
            } else {
                this.n = true;
                this.m = true;
                return true;
            }
        }
        return P0(playerGuideAdPos, map);
    }

    public final void O0() {
        if (cr3.a(this.j, "TYPE_AUDIO")) {
            Intent intent = getIntent();
            cr3.e(intent, "intent");
            Q0(intent);
        }
        Z0().V(X0());
        k24.a(this).f(new LocalMediaPreviewActivity$doCreateFragment$1(this, null));
        if (!no5.g()) {
            Z0().K0(this, new tu2() { // from class: com.snaptube.premium.preview.audio.LocalMediaPreviewActivity$doCreateFragment$2
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m169invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m169invoke() {
                    LocalMediaPreviewActivity localMediaPreviewActivity = LocalMediaPreviewActivity.this;
                    Intent intent2 = localMediaPreviewActivity.getIntent();
                    cr3.e(intent2, "intent");
                    localMediaPreviewActivity.onNewIntent(intent2);
                }
            });
        }
    }

    public final boolean P0(PlayerGuideAdPos playerGuideAdPos, Map map) {
        if (T0().c(playerGuideAdPos, map)) {
            this.n = true;
            return true;
        }
        return false;
    }

    public final void Q0(Intent intent) {
        String stringExtra = intent.getStringExtra("extra_play_id");
        Bundle bundleExtra = intent.getBundleExtra("report_params");
        int intExtra = intent.getIntExtra("option_action", 0);
        if (intent.getData() != null) {
            PlayerService.j.g(this, intent.getData(), bundleExtra);
        } else if (intExtra > 0) {
            h1();
        } else if (stringExtra != null && stringExtra.length() > 0) {
            PlayerService.j.f(this, stringExtra, bundleExtra);
        } else {
            h1();
        }
    }

    public final LocalPlayGuideHelper T0() {
        return (LocalPlayGuideHelper) this.l.getValue();
    }

    public final String W0(Intent intent) {
        String type = intent.getType();
        if (type != null && wq7.M(type, "video", false, 2, null)) {
            return "TYPE_VIDEO";
        }
        String type2 = intent.getType();
        if (type2 == null || !wq7.M(type2, MimeTypes.BASE_TYPE_AUDIO, false, 2, null)) {
            return null;
        }
        return "TYPE_AUDIO";
    }

    public final LocalPlayController X0() {
        return (LocalPlayController) this.h.getValue();
    }

    public final LocalPlaybackViewModel Z0() {
        return (LocalPlaybackViewModel) this.i.getValue();
    }

    public final void a1() {
        if (this.k) {
            setUiDarkConfig(new UiDarkConfig(new tu2() { // from class: com.snaptube.premium.preview.audio.LocalMediaPreviewActivity$handleUIDarkTheme$1$1
                @Override // o.tu2
                @NotNull
                public final Boolean invoke() {
                    return Boolean.FALSE;
                }
            }, new tu2() { // from class: com.snaptube.premium.preview.audio.LocalMediaPreviewActivity$handleUIDarkTheme$1$2
                @Override // o.tu2
                @NotNull
                public final Boolean invoke() {
                    return Boolean.FALSE;
                }
            }, null, null, 12, null));
        }
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        this.k = x54.a();
        super.attachBaseContext(context);
    }

    public final void b1(Intent intent) {
        Bundle bundleExtra = intent.getBundleExtra("report_params");
        Bundle bundle = new Bundle(intent.getExtras());
        if (bundleExtra != null) {
            bundle.putAll(bundleExtra);
        }
        String str = this.j;
        if (cr3.a(str, "TYPE_AUDIO")) {
            AudioPreviewFragment.a aVar = AudioPreviewFragment.T;
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            cr3.e(supportFragmentManager, "supportFragmentManager");
            aVar.a(supportFragmentManager, bundle, "LocalMediaPreviewActivity_fragment", new tu2() { // from class: com.snaptube.premium.preview.audio.LocalMediaPreviewActivity$launchFragment$1
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m170invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m170invoke() {
                    LocalMediaPreviewActivity.this.onBackPressed();
                }
            });
        } else if (cr3.a(str, "TYPE_VIDEO")) {
            LocalVideoPlayFragment.a aVar2 = LocalVideoPlayFragment.P;
            FragmentManager supportFragmentManager2 = getSupportFragmentManager();
            cr3.e(supportFragmentManager2, "supportFragmentManager");
            aVar2.a(supportFragmentManager2, bundle, "LocalMediaPreviewActivity_fragment", new tu2() { // from class: com.snaptube.premium.preview.audio.LocalMediaPreviewActivity$launchFragment$2
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m171invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m171invoke() {
                    LocalMediaPreviewActivity.this.onBackPressed();
                }
            });
        } else {
            finish();
        }
    }

    public final boolean c1(Intent intent) {
        d1(intent);
        String stringExtra = intent.getStringExtra("EXTRA_MEDIA_TYPE");
        if (stringExtra == null) {
            stringExtra = W0(intent);
            if (stringExtra != null) {
                H0(intent);
            } else {
                stringExtra = null;
            }
        }
        this.j = stringExtra;
        if (!cr3.a(stringExtra, "TYPE_AUDIO") && !cr3.a(this.j, "TYPE_VIDEO")) {
            return false;
        }
        return true;
    }

    public final void d1(Intent intent) {
        if (cr3.a(intent.getAction(), "android.intent.action.VIEW")) {
            intent.putExtra("app_start_pos_new", "intent_other");
        }
    }

    public final boolean f1() {
        if (!this.n) {
            return false;
        }
        if (T0().s(true)) {
            finish();
            this.n = false;
            return true;
        } else if (!T0().r(LocalPlayGuideHelper.h.n(this.j))) {
            return false;
        } else {
            finish();
            this.n = false;
            return true;
        }
    }

    @Override // com.snaptube.base.BaseActivity
    public boolean forceUseNightMode() {
        return this.k;
    }

    public final boolean g1() {
        if (!this.m) {
            return false;
        }
        O0();
        this.m = false;
        return true;
    }

    public final void h1() {
        if (!PlayerService.j.b()) {
            NavigationManager.B1(this, new Intent(this, PlayerService.class));
        }
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!isFinishing()) {
            super.onBackPressed();
        }
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        if (bundle != null) {
            bundle.clear();
        }
        super.onCreate(bundle);
        getWindow().setBackgroundDrawableResource(R.drawable.shape_transparent);
        boolean z = false;
        e(false);
        Intent intent = getIntent();
        cr3.e(intent, "intent");
        if (!c1(intent)) {
            finish();
            return;
        }
        a1();
        Intent intent2 = getIntent();
        if (intent2 != null) {
            z = intent2.getBooleanExtra("extra_is_secret_media", false);
        }
        x54.b(z);
        boolean a2 = x54.a();
        this.k = a2;
        if (a2) {
            O0();
        } else if (!ee1.b() && G0()) {
        } else {
            O0();
        }
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        x54.b(false);
        super.onDestroy();
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        PopupFragment popupFragment;
        cr3.f(intent, "intent");
        super.onNewIntent(intent);
        if (intent.hasExtra("app_start_pos_new")) {
            AppStartRecorder.h(intent);
        }
        if (!c1(intent)) {
            finish();
        } else if (!ee1.b() && T0().d(LocalPlayGuideHelper.h.n(this.j), L0())) {
            finish();
        } else {
            a1();
            Fragment findFragmentByTag = getSupportFragmentManager().findFragmentByTag("LocalMediaPreviewActivity_fragment");
            if (findFragmentByTag != null) {
                if ((cr3.a(this.j, "TYPE_AUDIO") && (findFragmentByTag instanceof AudioPreviewFragment)) || (cr3.a(this.j, "TYPE_VIDEO") && (findFragmentByTag instanceof LocalVideoPlayFragment))) {
                    Bundle extras = intent.getExtras();
                    if (extras != null) {
                        Bundle bundleExtra = intent.getBundleExtra("report_params");
                        Bundle bundle = new Bundle(extras);
                        if (bundleExtra != null) {
                            bundle.putAll(bundleExtra);
                        }
                        findFragmentByTag.setArguments(bundle);
                    }
                    if (!(findFragmentByTag instanceof eg3)) {
                        findFragmentByTag = null;
                    }
                    eg3 eg3Var = (eg3) findFragmentByTag;
                    if (eg3Var != null) {
                        eg3Var.onNewIntent(intent);
                        return;
                    }
                    return;
                }
                boolean z = findFragmentByTag instanceof PopupFragment;
                if (z) {
                    popupFragment = findFragmentByTag;
                } else {
                    popupFragment = null;
                }
                PopupFragment popupFragment2 = popupFragment;
                if (popupFragment2 != null) {
                    popupFragment2.U2(null);
                }
                if (!z) {
                    findFragmentByTag = null;
                }
                PopupFragment popupFragment3 = (PopupFragment) findFragmentByTag;
                if (popupFragment3 != null) {
                    popupFragment3.dismiss();
                }
                Z0().W();
                b1(intent);
            }
        }
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.p) {
            this.p = false;
        } else if (f1()) {
            this.m = false;
        } else if (this.f456o) {
            finish();
        } else {
            g1();
        }
    }

    @Override // com.snaptube.base.BaseActivity
    public boolean useThemeColor() {
        return false;
    }

    @Override // o.v45.a
    public boolean z() {
        return !this.k;
    }
}
