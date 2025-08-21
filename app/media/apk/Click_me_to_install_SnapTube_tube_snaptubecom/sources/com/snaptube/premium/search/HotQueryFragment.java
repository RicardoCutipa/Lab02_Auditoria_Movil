package com.snaptube.premium.search;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.n;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.player_guide.view.BaseSnaptubeFragment;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.manager.SearchHistoryManager;
import com.snaptube.premium.navigator.STNavigator;
import com.snaptube.premium.search.ActionBarSearchView;
import com.snaptube.premium.search.HotQueryFragment;
import com.snaptube.premium.search.SearchConst$SearchFrom;
import com.snaptube.premium.search.SearchSuggestionTextView;
import com.snaptube.premium.search.c;
import com.snaptube.premium.search.viewmodel.ClipboardLinkViewModel;
import com.snaptube.premium.sites.SpeedDialUtil;
import com.snaptube.premium.utils.CopyLinkDownloadUtils;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import o.ax0;
import o.b44;
import o.bo6;
import o.ca8;
import o.cp;
import o.cr3;
import o.d88;
import o.dd3;
import o.dd8;
import o.dq3;
import o.e7;
import o.eg3;
import o.fb1;
import o.fx0;
import o.fz8;
import o.hm6;
import o.i14;
import o.io7;
import o.it3;
import o.ix6;
import o.j24;
import o.k24;
import o.k93;
import o.kd8;
import o.kj3;
import o.m08;
import o.mt8;
import o.mv2;
import o.nf1;
import o.nf3;
import o.o00;
import o.o58;
import o.pu2;
import o.q18;
import o.qr7;
import o.rd5;
import o.sg3;
import o.ss7;
import o.tb;
import o.ts7;
import o.tu2;
import o.ub7;
import o.un;
import o.uv2;
import o.vb;
import o.ve6;
import o.vu0;
import o.vu2;
import o.w3;
import o.w32;
import o.xm3;
import o.y53;
import o.zx6;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0006\u0018\u0000 °\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002±\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u0019\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u0017J#\u0010\u001d\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010\u0005J\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020#2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020#2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010\u0005J\u0017\u0010)\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010\nJ!\u0010,\u001a\u00020\b2\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010*H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\bH\u0002¢\u0006\u0004\b.\u0010\u0005J\u000f\u0010/\u001a\u00020\u0006H\u0002¢\u0006\u0004\b/\u0010\u0010J\u000f\u00100\u001a\u00020\bH\u0002¢\u0006\u0004\b0\u0010\u0005J\u0011\u00102\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\b2\u00103J!\u00107\u001a\u00020\b2\b\u00104\u001a\u0004\u0018\u00010\u000b2\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\bH\u0002¢\u0006\u0004\b9\u0010\u0005J\u000f\u0010:\u001a\u00020\bH\u0002¢\u0006\u0004\b:\u0010\u0005J\u000f\u0010;\u001a\u00020\bH\u0002¢\u0006\u0004\b;\u0010\u0005J\u000f\u0010<\u001a\u00020\bH\u0002¢\u0006\u0004\b<\u0010\u0005J\u0019\u0010>\u001a\u00020\b2\b\u0010=\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b>\u0010\u0017J!\u0010?\u001a\u00020\b2\u0006\u00106\u001a\u0002012\b\u0010=\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010B\u001a\u00020AH\u0014¢\u0006\u0004\bB\u0010CJ)\u0010I\u001a\u00020\u00062\u0006\u0010E\u001a\u00020D2\b\u0010F\u001a\u0004\u0018\u00010 2\u0006\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\bH\u0016¢\u0006\u0004\bK\u0010\u0005J\u000f\u0010L\u001a\u00020\bH\u0016¢\u0006\u0004\bL\u0010\u0005J\u000f\u0010M\u001a\u00020\bH\u0016¢\u0006\u0004\bM\u0010\u0005J\u000f\u0010N\u001a\u00020\u0006H\u0014¢\u0006\u0004\bN\u0010\u0010J\u0017\u0010Q\u001a\u00020\b2\u0006\u0010P\u001a\u00020OH\u0014¢\u0006\u0004\bQ\u0010RJ\u001f\u0010U\u001a\u00020\b2\u0006\u0010S\u001a\u00020\u00062\u0006\u0010T\u001a\u00020AH\u0016¢\u0006\u0004\bU\u0010VJ%\u0010X\u001a\b\u0012\u0004\u0012\u00020#0W2\u0006\u0010S\u001a\u00020\u00062\u0006\u0010T\u001a\u00020AH\u0016¢\u0006\u0004\bX\u0010YJ\u0019\u0010Z\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\bZ\u0010&J\u0017\u0010\\\u001a\u00020[2\u0006\u0010E\u001a\u00020DH\u0014¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\bH\u0016¢\u0006\u0004\b^\u0010\u0005J\u000f\u0010_\u001a\u00020\bH\u0014¢\u0006\u0004\b_\u0010\u0005J7\u0010d\u001a\u00020\b2\u000e\u0010a\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010`2\u0006\u0010b\u001a\u00020\u00062\u0006\u0010c\u001a\u00020\u00062\u0006\u0010T\u001a\u00020AH\u0014¢\u0006\u0004\bd\u0010eJ%\u0010f\u001a\u00020\b2\f\u0010a\u001a\b\u0012\u0004\u0012\u00020 0`2\u0006\u0010b\u001a\u00020\u0006H\u0014¢\u0006\u0004\bf\u0010gJ'\u0010i\u001a\u00020\b2\u000e\u0010h\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010`2\u0006\u0010b\u001a\u00020\u0006H\u0014¢\u0006\u0004\bi\u0010gJ\u000f\u0010j\u001a\u00020\u0006H\u0014¢\u0006\u0004\bj\u0010\u0010J\u000f\u0010k\u001a\u00020\bH\u0016¢\u0006\u0004\bk\u0010\u0005J\u0017\u0010l\u001a\u00020\b2\u0006\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bl\u0010mR\u0018\u0010p\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0018\u0010t\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010v\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010oR\u0018\u0010x\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010oR\u001b\u0010~\u001a\u00020y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}R\u001b\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0018\u0010\u0084\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010nR\u001c\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001b\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0018\u0010\u008d\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010nR\u001b\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008a\u0001R\u0019\u0010\u0091\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u008a\u0001R\u001b\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u008a\u0001R\u001b\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u008a\u0001R\u001c\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001c\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001c\u0010¡\u0001\u001a\u0005\u0018\u00010\u009e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u001c\u0010¥\u0001\u001a\u0005\u0018\u00010¢\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0018\u0010§\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¦\u0001\u0010nR\u001c\u0010«\u0001\u001a\u0005\u0018\u00010¨\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R$\u0010¯\u0001\u001a\u000f\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020A0¬\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001¨\u0006²\u0001"}, d2 = {"Lcom/snaptube/premium/search/HotQueryFragment;", "Lcom/snaptube/player_guide/view/BaseSnaptubeFragment;", "Lo/k93;", "Lo/eg3;", "<init>", "()V", "", "hasHistory", "Lo/dd8;", "l6", "(Z)V", "", "hint", "n6", "(Ljava/lang/String;)V", "a6", "()Z", "k6", "S5", "W5", "Landroid/os/Bundle;", "bundle", "w6", "(Landroid/os/Bundle;)V", "args", "i6", "key", "Lcom/snaptube/premium/search/SearchConst$SearchFrom;", "from", "j6", "(Ljava/lang/String;Lcom/snaptube/premium/search/SearchConst$SearchFrom;)V", "R5", "Lcom/wandoujia/em/common/protomodel/Card;", "P5", "()Lcom/wandoujia/em/common/protomodel/Card;", "Lcom/wandoujia/em/common/protomodel/ListPageResponse;", "response", "e6", "(Lcom/wandoujia/em/common/protomodel/ListPageResponse;)Lcom/wandoujia/em/common/protomodel/ListPageResponse;", "c6", "u6", "m6", "Lkotlin/Function0;", "action", "s6", "(Lo/tu2;)V", "Q5", "d6", "r6", "Landroid/view/View;", "X5", "()Landroid/view/View;", "thumbnailUrl", "Landroid/widget/ImageView;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "y6", "(Ljava/lang/String;Landroid/widget/ImageView;)V", "b6", "v6", "f6", "o6", "savedInstanceState", "onCreate", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "F2", "()I", "Landroid/content/Context;", "context", "card", "Landroid/content/Intent;", "intent", "g0", "(Landroid/content/Context;Lcom/wandoujia/em/common/protomodel/Card;Landroid/content/Intent;)Z", "onStop", "onDestroyView", "onDestroy", "C4", "Lo/nf3;", "builder", "X4", "(Lo/nf3;)V", "useCache", "direction", "e5", "(ZI)V", "Lrx/c;", "S4", "(ZI)Lrx/c;", "W4", "Lo/hm6;", "W3", "(Landroid/content/Context;)Lo/hm6;", "onResume", "d4", "", "cards", "hasNext", "swap", "X3", "(Ljava/util/List;ZZI)V", "Y2", "(Ljava/util/List;Z)V", "newCards", "G4", "J3", "onStart", "onNewIntent", "(Landroid/content/Intent;)V", "Z", "Landroid/view/View;", "rootView", "Lcom/snaptube/premium/search/ActionBarSearchNewView;", "f0", "Lcom/snaptube/premium/search/ActionBarSearchNewView;", "searchView", "v0", "statusBarView", "w0", "clipboardPrompt", "Lcom/snaptube/premium/search/viewmodel/ClipboardLinkViewModel;", "x0", "Lo/i14;", "Z5", "()Lcom/snaptube/premium/search/viewmodel/ClipboardLinkViewModel;", "viewModel", "Lcom/snaptube/premium/manager/SearchHistoryManager$b;", "y0", "Lcom/snaptube/premium/manager/SearchHistoryManager$b;", "onHistoryChangeListener", "z0", "hasInsertAdCard", "Lo/kd8;", "A0", "Lo/kd8;", "clip", "B0", "Ljava/lang/String;", "hotQuerySwitchWord", "C0", "showSuggestion", "D0", "searchType", "E0", "searchQuery", "F0", "defaultTab", "G0", "specifiedFrom", "Lo/sg3;", "H0", "Lo/sg3;", "suggestionRepo", "Lo/qr7;", "I0", "Lo/qr7;", "subscriptor", "Lo/cp$a;", "J0", "Lo/cp$a;", "backgroundStateListener", "Lo/cp;", "K0", "Lo/cp;", "lifecycleTracker", "L0", "hasSoftKeyboardShownOnResume", "Lo/it3;", "M0", "Lo/it3;", "showSoftKeyboardJob", "", "N0", "Ljava/util/Map;", "cardsOrder", "O0", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nHotQueryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HotQueryFragment.kt\ncom/snaptube/premium/search/HotQueryFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 Utils.kt\ncom/snaptube/ktx/UtilsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,737:1\n84#2,6:738\n19#3,4:744\n1#4:748\n1045#5:749\n1855#5,2:750\n*S KotlinDebug\n*F\n+ 1 HotQueryFragment.kt\ncom/snaptube/premium/search/HotQueryFragment\n*L\n104#1:738,6\n373#1:744,4\n482#1:749\n501#1:750,2\n*E\n"})
/* loaded from: classes4.dex */
public final class HotQueryFragment extends BaseSnaptubeFragment implements k93, eg3 {
    public static final a O0 = new a(null);
    public kd8 A0;
    public String B0;
    public String D0;
    public String F0;
    public String G0;
    public sg3 H0;
    public qr7 I0;
    public cp.a J0;
    public cp K0;
    public boolean L0;
    public it3 M0;
    public View Z;
    public ActionBarSearchNewView f0;
    public View v0;
    public View w0;
    public SearchHistoryManager.b y0;
    public boolean z0;
    public final i14 x0 = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(ClipboardLinkViewModel.class), new tu2() { // from class: com.snaptube.premium.search.HotQueryFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final mt8 invoke() {
            mt8 viewModelStore = Fragment.this.requireActivity().getViewModelStore();
            cr3.e(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }, new tu2() { // from class: com.snaptube.premium.search.HotQueryFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final n.b invoke() {
            n.b defaultViewModelProviderFactory = Fragment.this.requireActivity().getDefaultViewModelProviderFactory();
            cr3.e(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    });
    public boolean C0 = true;
    public String E0 = "";
    public final Map N0 = kotlin.collections.d.j(ca8.a(2006, 0), ca8.a(2007, 1), ca8.a(Integer.valueOf((int) Sdk.SDKMetric.SDKMetricType.AD_WILL_CLOSE_VALUE), 2));

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements SearchSuggestionTextView.d {
        public b() {
        }

        @Override // com.snaptube.premium.search.SearchSuggestionTextView.d
        public List a(String str) {
            sg3 sg3Var;
            cr3.f(str, "query");
            if (!HotQueryFragment.this.C0) {
                HotQueryFragment.this.C0 = true;
                return null;
            } else if (TextUtils.isEmpty(str) || (sg3Var = HotQueryFragment.this.H0) == null) {
                return null;
            } else {
                return sg3Var.a(str, true);
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class c implements Comparator {
        public c() {
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return fx0.a((Integer) HotQueryFragment.this.N0.get(((Card) obj).cardId), (Integer) HotQueryFragment.this.N0.get(((Card) obj2).cardId));
        }
    }

    /* loaded from: classes4.dex */
    public static final class d extends cp.a {
        public d() {
            super(false);
        }

        @Override // o.cp.a
        public void c(boolean z, Activity activity) {
            cr3.f(activity, "activity");
            if (!z) {
                HotQueryFragment.t6(HotQueryFragment.this, null, 1, null);
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class e implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public e(vu2 vu2Var) {
            cr3.f(vu2Var, "function");
            this.a = vu2Var;
        }

        @Override // o.uv2
        public final mv2 a() {
            return this.a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof rd5) && (obj instanceof uv2)) {
                return cr3.a(a(), ((uv2) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }

        @Override // o.rd5
        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    /* loaded from: classes4.dex */
    public static final class f extends ub7 {
        public final /* synthetic */ ImageView d;

        public f(ImageView imageView) {
            this.d = imageView;
        }

        @Override // o.ax7
        /* renamed from: q */
        public void i(Drawable drawable, d88 d88Var) {
            cr3.f(drawable, "resource");
            this.d.setImageDrawable(drawable);
        }
    }

    public static final void T5(HotQueryFragment hotQueryFragment, View view) {
        cr3.f(hotQueryFragment, "this$0");
        hotQueryFragment.f6();
    }

    public static final void U5(HotQueryFragment hotQueryFragment, String str, SearchConst$SearchFrom searchConst$SearchFrom) {
        cr3.f(hotQueryFragment, "this$0");
        hotQueryFragment.j6(str, searchConst$SearchFrom);
    }

    public static final void V5(HotQueryFragment hotQueryFragment, String str, String str2) {
        cr3.f(hotQueryFragment, "this$0");
        if (dq3.b(str2) == null) {
            hotQueryFragment.j6(str2, SearchConst$SearchFrom.HOT);
            return;
        }
        if (str == null) {
            str = "";
        }
        c.a aVar = com.snaptube.premium.search.c.a;
        String fromKey = SearchConst$SearchFrom.PRESET_WORD.getFromKey();
        cr3.e(fromKey, "PRESET_WORD.fromKey");
        c.a.i(aVar, str, fromKey, null, null, null, 28, null);
    }

    public static final ListPageResponse Y5(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (ListPageResponse) vu2Var.invoke(obj);
    }

    private final void f6() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public static final void g6(HotQueryFragment hotQueryFragment) {
        cr3.f(hotQueryFragment, "this$0");
        boolean a6 = hotQueryFragment.a6();
        hotQueryFragment.m6(a6);
        hotQueryFragment.l6(a6);
    }

    public static final void h6(HotQueryFragment hotQueryFragment) {
        cr3.f(hotQueryFragment, "this$0");
        if (!FragmentKt.d(hotQueryFragment)) {
            return;
        }
        hotQueryFragment.r6();
    }

    private final void o6() {
        v6();
        rx.c g = RxBus.d().c(1080).g(RxBus.f);
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.search.HotQueryFragment$setupSubscriptor$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                String str;
                if (dVar.a == 1080) {
                    Object obj = dVar.d;
                    if (obj instanceof String) {
                        cr3.d(obj, "null cannot be cast to non-null type kotlin.String");
                        str = (String) obj;
                    } else {
                        str = null;
                    }
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    Bundle arguments = HotQueryFragment.this.getArguments();
                    if (arguments != null) {
                        arguments.putString("SearchKey", str);
                    }
                    Bundle arguments2 = HotQueryFragment.this.getArguments();
                    if (arguments2 != null) {
                        arguments2.putString("phoenix.intent.extra.SEARCH_QUERY", str);
                    }
                    Bundle arguments3 = HotQueryFragment.this.getArguments();
                    if (arguments3 != null) {
                        arguments3.putBoolean("quiteUpdateText", true);
                    }
                }
            }
        };
        this.I0 = g.s0(new w3() { // from class: o.w53
            @Override // o.w3
            public final void call(Object obj) {
                HotQueryFragment.p6(vu2.this, obj);
            }
        }, new w3() { // from class: o.x53
            @Override // o.w3
            public final void call(Object obj) {
                HotQueryFragment.q6((Throwable) obj);
            }
        });
    }

    public static final void p6(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void q6(Throwable th) {
        ProductionEnv.throwExceptForDebugging(new IllegalStateException(th));
    }

    public static /* synthetic */ void t6(HotQueryFragment hotQueryFragment, tu2 tu2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            tu2Var = null;
        }
        hotQueryFragment.s6(tu2Var);
    }

    private final void v6() {
        qr7 qr7Var;
        qr7 qr7Var2 = this.I0;
        if (qr7Var2 != null) {
            cr3.c(qr7Var2);
            if (!qr7Var2.isUnsubscribed() && (qr7Var = this.I0) != null) {
                qr7Var.unsubscribe();
            }
        }
    }

    public static final void x6(HotQueryFragment hotQueryFragment, boolean z, String str, Bundle bundle) {
        SearchSuggestionTextView searchSuggestionTextView;
        SearchSuggestionTextView searchTextView;
        SearchSuggestionTextView searchTextView2;
        boolean z2;
        SearchSuggestionTextView searchTextView3;
        SearchSuggestionTextView searchTextView4;
        cr3.f(hotQueryFragment, "this$0");
        cr3.f(str, "$searchKey");
        if (!FragmentKt.d(hotQueryFragment)) {
            return;
        }
        if (z) {
            ActionBarSearchNewView actionBarSearchNewView = hotQueryFragment.f0;
            if (actionBarSearchNewView != null && (searchTextView4 = actionBarSearchNewView.getSearchTextView()) != null) {
                searchTextView4.i(str);
            }
            ActionBarSearchNewView actionBarSearchNewView2 = hotQueryFragment.f0;
            if (actionBarSearchNewView2 != null && (searchTextView3 = actionBarSearchNewView2.getSearchTextView()) != null) {
                searchTextView3.requestFocus();
            }
        } else {
            ActionBarSearchNewView actionBarSearchNewView3 = hotQueryFragment.f0;
            if (actionBarSearchNewView3 != null && (searchTextView2 = actionBarSearchNewView3.getSearchTextView()) != null) {
                searchTextView2.k(str);
            }
            ActionBarSearchNewView actionBarSearchNewView4 = hotQueryFragment.f0;
            if (actionBarSearchNewView4 != null && (searchTextView = actionBarSearchNewView4.getSearchTextView()) != null) {
                searchTextView.requestFocus();
            }
            Object systemService = hotQueryFragment.requireContext().getSystemService("input_method");
            cr3.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            ActionBarSearchNewView actionBarSearchNewView5 = hotQueryFragment.f0;
            if (actionBarSearchNewView5 != null) {
                searchSuggestionTextView = actionBarSearchNewView5.getSearchTextView();
            } else {
                searchSuggestionTextView = null;
            }
            inputMethodManager.showSoftInput(searchSuggestionTextView, 0);
        }
        ActionBarSearchNewView actionBarSearchNewView6 = hotQueryFragment.f0;
        if (actionBarSearchNewView6 != null) {
            if (str.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            actionBarSearchNewView6.setRightButtonVisible(z2, false);
        }
        if (bundle != null) {
            bundle.remove("quiteUpdateText");
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean C4() {
        return false;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment
    public int F2() {
        return R.layout.fragment_hot_query;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void G4(List list, boolean z) {
        this.w.H(n3(), list, z);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean J3() {
        return false;
    }

    public final Card P5() {
        Card build = new Card.Builder().annotation(vu0.o(new CardAnnotation.Builder().annotationId(20005).stringValue(getString(R.string.recent_searches)).build())).cardId(2006).build();
        cr3.e(build, "Builder()\n        .annot…RY_CARD)\n        .build()");
        return build;
    }

    public final void Q5() {
        it3 it3Var;
        it3 it3Var2 = this.M0;
        if (it3Var2 != null && it3Var2.isActive() && (it3Var = this.M0) != null) {
            it3.a.a(it3Var, null, 1, null);
        }
    }

    public final void R5() {
        View currentFocus;
        FragmentActivity activity = getActivity();
        if (activity != null && (currentFocus = activity.getCurrentFocus()) != null) {
            currentFocus.clearFocus();
        }
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public rx.c S4(boolean z, int i) {
        rx.c o2 = SpeedDialUtil.o("youtube_search_hot");
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.search.HotQueryFragment$getListObserver$1
            {
                super(1);
            }

            @Override // o.vu2
            public final ListPageResponse invoke(ListPageResponse listPageResponse) {
                boolean a6;
                Card P5;
                List<Card> list;
                Object obj;
                ArrayList arrayList = new ArrayList();
                if (!b44.a(listPageResponse)) {
                    Card card = listPageResponse.card.get(0);
                    cr3.e(card, "sites.card[0]");
                    arrayList.add(card);
                }
                ListPageResponse c2 = SearchHelper.a.c();
                if (c2 != null && (list = c2.card) != null) {
                    Iterator<T> it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it2.next();
                        Integer num = ((Card) obj).cardId;
                        if (num != null && num.intValue() == 2007) {
                            break;
                        }
                    }
                    Card card2 = (Card) obj;
                    if (card2 != null) {
                        arrayList.add(card2);
                    }
                }
                a6 = HotQueryFragment.this.a6();
                if (a6) {
                    P5 = HotQueryFragment.this.P5();
                    arrayList.add(P5);
                }
                return new ListPageResponse.Builder().card(arrayList).build();
            }
        };
        rx.c S = o2.S(new pu2() { // from class: o.v53
            @Override // o.pu2
            public final Object call(Object obj) {
                ListPageResponse Y5;
                Y5 = HotQueryFragment.Y5(vu2.this, obj);
                return Y5;
            }
        });
        cr3.e(S, "override fun getListObse…       .build()\n    }\n  }");
        return S;
    }

    public final void S5() {
        ActionBarSearchNewView actionBarSearchNewView;
        SearchSuggestionTextView searchTextView;
        e7.k(this);
        ActionBarSearchNewView actionBarSearchNewView2 = this.f0;
        if (actionBarSearchNewView2 != null) {
            actionBarSearchNewView2.setupLeftButton(R.drawable.ic_left, new View.OnClickListener() { // from class: o.r53
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HotQueryFragment.T5(HotQueryFragment.this, view);
                }
            }, R.color.content_main);
        }
        SearchPresetWordHelper searchPresetWordHelper = SearchPresetWordHelper.a;
        final String e2 = searchPresetWordHelper.e();
        if (TextUtils.isEmpty(e2)) {
            String str = this.B0;
            if (str != null) {
                n6(str);
                ActionBarSearchNewView actionBarSearchNewView3 = this.f0;
                if (actionBarSearchNewView3 != null) {
                    actionBarSearchNewView3.setPresetWords(this.B0);
                }
            } else {
                n6(getString(R.string.search_to_download));
            }
        } else {
            n6(e2);
            ActionBarSearchNewView actionBarSearchNewView4 = this.f0;
            if (actionBarSearchNewView4 != null) {
                actionBarSearchNewView4.setPresetWords(e2);
            }
            ActionBarSearchNewView actionBarSearchNewView5 = this.f0;
            if (actionBarSearchNewView5 != null) {
                actionBarSearchNewView5.setDefaultAction(searchPresetWordHelper.f());
            }
        }
        ActionBarSearchNewView actionBarSearchNewView6 = this.f0;
        if (actionBarSearchNewView6 != null) {
            actionBarSearchNewView6.g(true);
        }
        if (!TextUtils.isEmpty(this.E0) && (actionBarSearchNewView = this.f0) != null && (searchTextView = actionBarSearchNewView.getSearchTextView()) != null) {
            searchTextView.setText(this.E0);
        }
        ActionBarSearchNewView actionBarSearchNewView7 = this.f0;
        if (actionBarSearchNewView7 != null) {
            actionBarSearchNewView7.setOnSearchListener(new ActionBarSearchView.f() { // from class: o.s53
                @Override // com.snaptube.premium.search.ActionBarSearchView.f
                public final void a(String str2, SearchConst$SearchFrom searchConst$SearchFrom) {
                    HotQueryFragment.U5(HotQueryFragment.this, str2, searchConst$SearchFrom);
                }
            });
        }
        ActionBarSearchNewView actionBarSearchNewView8 = this.f0;
        if (actionBarSearchNewView8 != null) {
            actionBarSearchNewView8.setEditTextEnable(true);
        }
        ActionBarSearchNewView actionBarSearchNewView9 = this.f0;
        if (actionBarSearchNewView9 != null) {
            actionBarSearchNewView9.setRequestSuggestionListener(new b());
        }
        ActionBarSearchNewView actionBarSearchNewView10 = this.f0;
        if (actionBarSearchNewView10 != null) {
            actionBarSearchNewView10.setOnActionListener(new ActionBarSearchView.e() { // from class: o.t53
                @Override // com.snaptube.premium.search.ActionBarSearchView.e
                public final void a(String str2) {
                    HotQueryFragment.V5(HotQueryFragment.this, e2, str2);
                }
            });
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public hm6 W3(Context context) {
        cr3.f(context, "context");
        return new w32.b().d(new ax0(context, this)).e(this).b(2007, R.layout.card_hot_searches, y53.class).b(2011, R.layout.card_carousel_container, o00.class).b(2006, R.layout.card_history_searches, zx6.class).a();
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public ListPageResponse W4(ListPageResponse listPageResponse) {
        if (listPageResponse == null) {
            ListPageResponse listPageResponse2 = ListPageResponse.EMPTY;
            cr3.e(listPageResponse2, "EMPTY");
            return listPageResponse2;
        }
        return c6(e6(listPageResponse));
    }

    public final void W5() {
        String str;
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("from");
        } else {
            str = null;
        }
        if (TextUtils.equals(str, "form_toolbar")) {
            o58.a("click_toolsbar_search");
        }
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void X3(List list, boolean z, boolean z2, int i) {
        super.X3(list, z, z2, i);
        u6();
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public void X4(nf3 nf3Var) {
        String str;
        cr3.f(nf3Var, "builder");
        super.X4(nf3Var);
        nf3Var.setProperty("query", SearchPresetWordHelper.a.e());
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("phoenix.intent.extra.SEARCH_FROM");
        } else {
            str = null;
        }
        nf3Var.setProperty("from", str);
    }

    public final View X5() {
        ViewStub viewStub;
        View inflate;
        View view = this.w0;
        if (view == null) {
            View view2 = this.Z;
            if (view2 != null && (viewStub = (ViewStub) view2.findViewById(R.id.clipboard_prompt_stub)) != null && (inflate = viewStub.inflate()) != null) {
                this.w0 = inflate;
                return inflate;
            }
            return null;
        }
        cr3.c(view);
        return view;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void Y2(List list, boolean z) {
        cr3.f(list, "cards");
        this.w.o(n3(), list, z);
    }

    public final ClipboardLinkViewModel Z5() {
        return (ClipboardLinkViewModel) this.x0.getValue();
    }

    public final boolean a6() {
        List f2 = SearchHistoryManager.d().f();
        if (f2 != null && (!f2.isEmpty())) {
            return true;
        }
        return false;
    }

    public final void b6() {
        SearchSuggestionTextView searchSuggestionTextView;
        if (d6()) {
            ActionBarSearchNewView actionBarSearchNewView = this.f0;
            if (actionBarSearchNewView != null) {
                searchSuggestionTextView = actionBarSearchNewView.getSearchTextView();
            } else {
                searchSuggestionTextView = null;
            }
            xm3.c(searchSuggestionTextView);
        }
    }

    public final ListPageResponse c6(ListPageResponse listPageResponse) {
        List<Card> arrayList = new ArrayList<>(listPageResponse.card);
        Iterator<Card> it2 = listPageResponse.card.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Card next = it2.next();
            Integer num = next.cardId;
            if (num != null && 2008 == num.intValue()) {
                arrayList.remove(next);
                break;
            }
        }
        ListPageResponse build = listPageResponse.newBuilder().card(arrayList).build();
        cr3.e(build, "response.newBuilder().card(cards).build()");
        return build;
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void d4() {
        super.d4();
        this.z0 = false;
    }

    public final boolean d6() {
        return Config.Q4();
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public void e5(boolean z, int i) {
        super.e5(z, i);
        SearchHelper.e();
    }

    public final ListPageResponse e6(ListPageResponse listPageResponse) {
        List<Card> list = listPageResponse.card;
        if (list == null) {
            return listPageResponse;
        }
        cr3.e(list, "response.card");
        ListPageResponse build = listPageResponse.newBuilder().card(CollectionsKt___CollectionsKt.z0(list, new c())).build();
        cr3.e(build, "response.newBuilder().card(newCards).build()");
        return build;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, o.vc3
    public boolean g0(Context context, Card card, Intent intent) {
        cr3.f(context, "context");
        cr3.f(intent, "intent");
        if (TextUtils.equals(intent.getAction(), "phoenix.mixed_list.intent.action.RELOAD_LIST")) {
            c4(intent.getBooleanExtra("phoenix.mixed_list.intent.extra.USE_CACHE", false));
            return true;
        } else if (TextUtils.equals(intent.getAction(), "phoenix.mixed_list.intent.action.LOAD_MORE")) {
            onLoadMore();
            return true;
        } else {
            if (TextUtils.equals(intent.getStringExtra(IntentUtil.POS), "recos_SEARCH_HOT")) {
                intent.putExtra(IntentUtil.POS, SearchConst$SearchFrom.YOUTUBE_HOT.getFromKey());
            }
            w6(intent.getExtras());
            Bundle bundle = new Bundle();
            bundle.putAll(intent.getExtras());
            bundle.putString("action", intent.getAction());
            bundle.putBoolean("key_intent_from_hot_queries", true);
            if (card == null) {
                i6(bundle);
            } else {
                Integer num = card.cardId;
                if (num != null && num.intValue() == 1120) {
                    String stringExtra = intent.getStringExtra(IntentUtil.POS);
                    Uri data = intent.getData();
                    Uri uri = null;
                    if (data != null) {
                        if (TextUtils.isEmpty(stringExtra)) {
                            data = null;
                        } else if (TextUtils.isEmpty(data.getQueryParameter(IntentUtil.POS))) {
                            data = data.buildUpon().appendQueryParameter(IntentUtil.POS, stringExtra).build();
                        }
                        uri = data;
                    }
                    if (uri != null) {
                        bundle.putString("url", uri.toString());
                    }
                    i6(bundle);
                }
            }
            return true;
        }
    }

    public final void i6(Bundle bundle) {
        STNavigator sTNavigator = STNavigator.a;
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        dd3.a.a(sTNavigator, requireContext, "/search_mixed_result", bundle, null, 8, null);
    }

    public final void j6(String str, SearchConst$SearchFrom searchConst$SearchFrom) {
        String str2;
        String e2 = ts7.a.e(str);
        SearchConst$SearchFrom searchConst$SearchFrom2 = SearchConst$SearchFrom.YOUTUBE_MANUAL;
        if (!TextUtils.isEmpty(e2) && searchConst$SearchFrom != SearchConst$SearchFrom.SUGGESTION) {
            SearchConst$SearchFrom searchConst$SearchFrom3 = SearchConst$SearchFrom.SITE_SUGGESTION;
            if (searchConst$SearchFrom != searchConst$SearchFrom3) {
                SearchHistoryManager.d().a(e2);
            }
            fz8 fz8Var = fz8.a;
            Context requireContext = requireContext();
            cr3.e(requireContext, "requireContext()");
            String str3 = null;
            if (searchConst$SearchFrom != null) {
                str2 = searchConst$SearchFrom.getFromKey();
            } else {
                str2 = null;
            }
            boolean b2 = fz8Var.b(requireContext, e2, str2);
            if (!b2) {
                NavigationManager.X0(requireContext(), e2, str, false, searchConst$SearchFrom2.getFromKey(), null, true);
            }
            if (searchConst$SearchFrom == searchConst$SearchFrom3 || !b2) {
                if (searchConst$SearchFrom != null) {
                    str3 = searchConst$SearchFrom.getFromKey();
                }
                String str4 = str3;
                if (str != null && str4 != null) {
                    c.a.i(com.snaptube.premium.search.c.a, str, str4, "intent_url", null, null, 24, null);
                    return;
                }
                return;
            }
            return;
        }
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        String str5 = this.D0;
        if (str5 == null) {
            str5 = arguments.getString("phoenix.intent.extra.SEARCH_TYPE");
        }
        String a2 = ix6.a(searchConst$SearchFrom, this.G0);
        Bundle bundle = new Bundle();
        bundle.putString("action", "android.intent.action.SEARCH");
        bundle.putString("query", str);
        bundle.putString("phoenix.intent.extra.SEARCH_QUERY", str);
        bundle.putString("phoenix.intent.extra.SEARCH_TYPE", str5);
        bundle.putString("search_type", str5);
        bundle.putString("phoenix.intent.extra.SEARCH_FROM", a2);
        bundle.putBoolean("key_intent_from_hot_queries", true);
        bundle.putString("phoenix.intent.extra.EXTRA_SELECT_DEFAULT_TAB", this.F0);
        bundle.putString("phoenix.intent.extra.SEARCH_CLICK_FROM", a2);
        bundle.putString("phoenix.intent.extra.JUMP_TYPE", "query_search");
        STNavigator sTNavigator = STNavigator.a;
        Context requireContext2 = requireContext();
        cr3.e(requireContext2, "requireContext()");
        dd3.a.a(sTNavigator, requireContext2, "/search_mixed_result", bundle, null, 8, null);
    }

    public final void k6() {
        String str;
        boolean z;
        String str2;
        String str3;
        String str4;
        Bundle arguments = getArguments();
        String str5 = null;
        if (arguments != null) {
            str = arguments.getString("phoenix.intent.extra.SEARCH_QUERY");
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        this.E0 = str;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            z = arguments2.getBoolean("phoenix.intent.extra.SEARCH_SHOW_SUGGESTION");
        } else {
            z = true;
        }
        this.C0 = z;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            str2 = arguments3.getString("phoenix.intent.extra.SEARCH_TYPE");
        } else {
            str2 = null;
        }
        this.D0 = str2;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            str3 = arguments4.getString("phoenix.intent.extra.SEARCH_HOT_QUERY_SWITCH");
        } else {
            str3 = null;
        }
        this.B0 = str3;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            str4 = arguments5.getString("phoenix.intent.extra.EXTRA_SELECT_DEFAULT_TAB");
        } else {
            str4 = null;
        }
        this.F0 = str4;
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            str5 = arguments6.getString("phoenix.intent.extra.SEARCH_FROM");
        }
        this.G0 = str5;
    }

    public final void l6(boolean z) {
        SearchSuggestionTextView searchTextView;
        if (!z) {
            n6(getString(R.string.search_to_download));
            ActionBarSearchNewView actionBarSearchNewView = this.f0;
            if (actionBarSearchNewView != null) {
                actionBarSearchNewView.setPresetWords("");
            }
            ActionBarSearchNewView actionBarSearchNewView2 = this.f0;
            if (actionBarSearchNewView2 != null && (searchTextView = actionBarSearchNewView2.getSearchTextView()) != null) {
                m08.a(searchTextView);
            }
        }
    }

    public final void m6(boolean z) {
        Integer num;
        if (o3() != null && o3().getItemCount() > 0) {
            int itemCount = o3().getItemCount();
            for (int i = 0; i < itemCount; i++) {
                Card s = o3().s(i);
                if (s != null && (num = s.cardId) != null && num.intValue() == 2006) {
                    if (!z) {
                        o3().t().remove(i);
                        o3().notifyItemRemoved(i);
                        return;
                    }
                    o3().notifyItemChanged(i);
                    return;
                }
            }
            Intent intent = new Intent("phoenix.mixed_list.intent.action.RELOAD_LIST");
            intent.putExtra("phoenix.mixed_list.intent.extra.USE_CACHE", true);
            Context requireContext = requireContext();
            cr3.e(requireContext, "requireContext()");
            g0(requireContext, null, intent);
        }
    }

    public final void n6(String str) {
        SearchSuggestionTextView searchSuggestionTextView;
        ActionBarSearchNewView actionBarSearchNewView = this.f0;
        if (actionBarSearchNewView != null) {
            searchSuggestionTextView = actionBarSearchNewView.getSearchTextView();
        } else {
            searchSuggestionTextView = null;
        }
        if (searchSuggestionTextView != null) {
            searchSuggestionTextView.setHint(" " + str);
        }
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.y0 = new SearchHistoryManager.b() { // from class: o.q53
            @Override // com.snaptube.premium.manager.SearchHistoryManager.b
            public final void a() {
                HotQueryFragment.g6(HotQueryFragment.this);
            }
        };
        k6();
        SearchHistoryManager.d().i(this.y0);
        o6();
        this.K0 = cp.a;
        d dVar = new d();
        this.J0 = dVar;
        cp cpVar = this.K0;
        if (cpVar != null) {
            cpVar.a(dVar);
        }
        W5();
        l4(false);
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        v6();
        SearchHistoryManager.d().k(this.y0);
        super.onDestroy();
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        cp cpVar;
        cp.a aVar = this.J0;
        if (aVar != null && (cpVar = this.K0) != null) {
            cpVar.f(aVar);
        }
        R5();
        Q5();
        this.v0 = null;
        ActionBarSearchNewView actionBarSearchNewView = this.f0;
        if (actionBarSearchNewView != null) {
            actionBarSearchNewView.setOnSearchListener(null);
        }
        ActionBarSearchNewView actionBarSearchNewView2 = this.f0;
        if (actionBarSearchNewView2 != null) {
            actionBarSearchNewView2.setOnActionListener(null);
        }
        ActionBarSearchNewView actionBarSearchNewView3 = this.f0;
        if (actionBarSearchNewView3 != null) {
            actionBarSearchNewView3.setRequestSuggestionListener(null);
        }
        this.f0 = null;
        this.Z = null;
        super.onDestroyView();
    }

    @Override // o.eg3
    public void onNewIntent(Intent intent) {
        SearchSuggestionTextView searchTextView;
        cr3.f(intent, "intent");
        String stringExtra = intent.getStringExtra("phoenix.intent.extra.SEARCH_QUERY");
        if (stringExtra != null) {
            ActionBarSearchNewView actionBarSearchNewView = this.f0;
            if (actionBarSearchNewView != null && (searchTextView = actionBarSearchNewView.getSearchTextView()) != null) {
                searchTextView.setText(stringExtra);
            }
            ActionBarSearchNewView actionBarSearchNewView2 = this.f0;
            if (actionBarSearchNewView2 != null) {
                actionBarSearchNewView2.setPresetWords(stringExtra);
            }
            t6(this, null, 1, null);
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (!this.L0) {
            s6(new tu2() { // from class: com.snaptube.premium.search.HotQueryFragment$onResume$1
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m183invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m183invoke() {
                    HotQueryFragment.this.L0 = true;
                }
            });
        }
        com.snaptube.premium.search.c.a.e(this.B0, SearchConst$SearchFrom.PRESET_WORD.getFromKey());
        tb F0 = ((un) fb1.a(PhoenixApplication.y())).F0();
        vb.a aVar = vb.e;
        String subPos = AdsPos.SEARCH_VIDEO_RESULT.subPos(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        cr3.e(subPos, "SEARCH_VIDEO_RESULT.subPos(\"0\")");
        F0.c(aVar.a(subPos));
        q18.a.post(new Runnable() { // from class: o.u53
            @Override // java.lang.Runnable
            public final void run() {
                HotQueryFragment.h6(HotQueryFragment.this);
            }
        });
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        bo6.K().h("/list/hotQuery", null);
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Q5();
        b6();
        ActionBarSearchNewView actionBarSearchNewView = this.f0;
        if (actionBarSearchNewView != null) {
            actionBarSearchNewView.f();
        }
        super.onStop();
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        this.Z = view;
        this.f0 = (ActionBarSearchNewView) view.findViewById(R.id.search_view);
        this.v0 = view.findViewById(R.id.status_bar_view);
        p4(true);
        S5();
        w6(getArguments());
        this.A0 = kd8.b(requireContext());
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        this.H0 = new ss7(requireContext);
        io7.f(view, true, false, false, 2, null);
    }

    public final void r6() {
        j24 K2;
        LifecycleCoroutineScope a2;
        kd8 kd8Var = this.A0;
        if (kd8Var == null) {
            return;
        }
        cr3.c(kd8Var);
        String i = CopyLinkDownloadUtils.a.i(kd8Var.c());
        if (Z5().b0(i) && (K2 = K2()) != null && (a2 = k24.a(K2)) != null) {
            a2.f(new HotQueryFragment$showClipboardPrompt$1(this, i, null));
        }
    }

    public final void s6(tu2 tu2Var) {
        Q5();
        this.M0 = k24.a(this).e(new HotQueryFragment$showKeyboardIfNeed$1(this, tu2Var, null));
    }

    public final void u6() {
        if (this.Y && !this.z0 && !this.w.u()) {
            List<Card> t = this.w.t();
            cr3.e(t, "adapter.cards");
            for (Card card : t) {
                Integer num = card.cardId;
                if (num != null && num.intValue() == 2011) {
                    return;
                }
            }
            ProductionEnv.debugLog("HotQueryFragment", "insert hot query AD card!");
        }
    }

    public final void w6(final Bundle bundle) {
        final String str;
        final boolean z;
        if (bundle == null || (str = bundle.getString("SearchKey")) == null) {
            if (bundle != null) {
                str = bundle.getString("phoenix.intent.extra.SEARCH_QUERY");
            } else {
                str = null;
            }
            if (str == null) {
                return;
            }
        }
        if (bundle != null) {
            z = bundle.getBoolean("quiteUpdateText");
        } else {
            z = false;
        }
        q18.a.post(new Runnable() { // from class: o.p53
            @Override // java.lang.Runnable
            public final void run() {
                HotQueryFragment.x6(HotQueryFragment.this, z, str, bundle);
            }
        });
    }

    public final void y6(String str, ImageView imageView) {
        kj3.j(requireActivity(), str, new f(imageView));
    }
}
