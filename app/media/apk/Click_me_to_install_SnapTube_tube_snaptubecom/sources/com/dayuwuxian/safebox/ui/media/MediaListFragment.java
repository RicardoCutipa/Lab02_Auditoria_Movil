package com.dayuwuxian.safebox.ui.media;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentKt;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.dayuwuxian.safebox.R$id;
import com.dayuwuxian.safebox.R$layout;
import com.dayuwuxian.safebox.bean.MediaFile;
import com.dayuwuxian.safebox.bean.MediaType;
import com.dayuwuxian.safebox.config.Preference;
import com.dayuwuxian.safebox.ui.base.BaseSafeBoxActivity;
import com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment;
import com.dayuwuxian.safebox.ui.home.SafeBoxHomeFragment;
import com.dayuwuxian.safebox.ui.home.SafeBoxMenu;
import com.dayuwuxian.safebox.ui.media.MediaListFragment;
import com.dayuwuxian.safebox.ui.menu.CustomMenuActionProvider;
import com.dayuwuxian.safebox.ui.password.PasswordFragment;
import com.dayuwuxian.safebox.ui.select.VaultSelectFragment;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.ktx.FlowKt;
import com.snaptube.premium.base.ui.DrawableCompatTextView;
import com.snaptube.premium.base.ui.R$color;
import com.snaptube.premium.view.rebacktop.FastScrollGridLayoutManager;
import com.snaptube.premium.view.rebacktop.FastScrollLinearLayoutManager;
import com.snaptube.premium.view.rebacktop.ReBackUpHelper;
import com.snaptube.ui.library.R$drawable;
import com.snaptube.util.ProductionEnv;
import com.snaptube.util.ViewExtKt;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.base.utils.RxBus;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.ag2;
import o.an5;
import o.cr3;
import o.cy4;
import o.dd8;
import o.dr3;
import o.dw;
import o.fk8;
import o.io2;
import o.io7;
import o.j24;
import o.jk1;
import o.jo2;
import o.jv2;
import o.k31;
import o.l4;
import o.ld;
import o.lq6;
import o.mo2;
import o.n4;
import o.nf1;
import o.nn1;
import o.od2;
import o.qr2;
import o.qr7;
import o.rb7;
import o.rx3;
import o.tm4;
import o.tq6;
import o.tu2;
import o.ve6;
import o.vu2;
import o.w3;
import o.wa7;
import o.wz2;
import o.xq4;
import o.xv5;
import o.xz0;
import o.yh;
import o.zr7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 X2\u00020\u0001:\u0004¨\u0001©\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u0003J\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0013H\u0016¢\u0006\u0004\b \u0010\u0015J\u0015\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J)\u0010)\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\r2\u0006\u0010&\u001a\u00020\r2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J'\u0010/\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\t2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J\u0011\u00101\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0006H\u0002¢\u0006\u0004\b3\u0010\u0003J\u0017\u00106\u001a\u00020\r2\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0006H\u0002¢\u0006\u0004\b8\u0010\u0003J\u000f\u00109\u001a\u00020\u0006H\u0002¢\u0006\u0004\b9\u0010\u0003J\u0019\u0010<\u001a\u00020\u00062\b\u0010;\u001a\u0004\u0018\u00010:H\u0002¢\u0006\u0004\b<\u0010=J\u0019\u0010?\u001a\u00020\u00062\b\b\u0002\u0010>\u001a\u00020\u0013H\u0002¢\u0006\u0004\b?\u0010@J'\u0010D\u001a\u00020\u00062\u000e\u0010C\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010A2\u0006\u0010>\u001a\u00020\u0013H\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020\u00062\u0006\u0010F\u001a\u00020\rH\u0002¢\u0006\u0004\bG\u0010HJ\u0019\u0010J\u001a\u0004\u0018\u0001042\u0006\u0010I\u001a\u00020\rH\u0002¢\u0006\u0004\bJ\u0010KJ#\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0L2\u0006\u0010I\u001a\u00020\rH\u0002¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u0013H\u0002¢\u0006\u0004\bO\u0010\u0015J\u000f\u0010P\u001a\u00020\u0006H\u0002¢\u0006\u0004\bP\u0010\u0003J\u000f\u0010Q\u001a\u00020\u0006H\u0002¢\u0006\u0004\bQ\u0010\u0003J\u000f\u0010R\u001a\u00020\u0006H\u0002¢\u0006\u0004\bR\u0010\u0003J\u000f\u0010S\u001a\u00020\u0006H\u0002¢\u0006\u0004\bS\u0010\u0003R\u0018\u0010V\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010I\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010\\\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010`\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010b\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010[R\u0018\u0010d\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010UR\u0018\u0010h\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010l\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0018\u0010;\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010r\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0018\u0010u\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR+\u0010{\u001a\u00020\u00132\u0006\u0010v\u001a\u00020\u00138B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010\u0015\"\u0004\bz\u0010@R+\u0010\u007f\u001a\u00020\r2\u0006\u0010v\u001a\u00020\r8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b|\u0010x\u001a\u0004\b}\u0010\u000f\"\u0004\b~\u0010HR/\u0010\u0083\u0001\u001a\u00020\u00132\u0006\u0010v\u001a\u00020\u00138B@BX\u0082\u008e\u0002¢\u0006\u0015\n\u0005\b\u0080\u0001\u0010x\u001a\u0005\b\u0081\u0001\u0010\u0015\"\u0005\b\u0082\u0001\u0010@R/\u0010\u0087\u0001\u001a\u00020\u00132\u0006\u0010v\u001a\u00020\u00138B@BX\u0082\u008e\u0002¢\u0006\u0015\n\u0005\b\u0084\u0001\u0010x\u001a\u0005\b\u0085\u0001\u0010\u0015\"\u0005\b\u0086\u0001\u0010@R\u001c\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0019\u0010\u008e\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0019\u0010\u0090\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u008d\u0001R\u0018\u0010\u0094\u0001\u001a\u00030\u0091\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001b\u0010\u0097\u0001\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\u009b\u0001\u001a\u00030\u0098\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001d\u0010¡\u0001\u001a\u00030\u009c\u00018\u0006¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001R\u001a\u0010¥\u0001\u001a\u00030¢\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0019\u0010§\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010\u008d\u0001¨\u0006ª\u0001"}, d2 = {"Lcom/dayuwuxian/safebox/ui/media/MediaListFragment;", "Lcom/dayuwuxian/safebox/ui/base/BaseSafeBoxFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "H2", "()I", "onResume", "N2", "G2", "", "T2", "()Z", "onDestroyView", "onDestroy", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "inflater", "onCreateOptionsMenu", "(Landroid/view/Menu;Landroid/view/MenuInflater;)V", "X3", "m1", "S2", "Lo/l4;", "callback", "c4", "(Lo/l4;)V", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "itemView", "animView", "Ljava/lang/Runnable;", "onAnimEnd", "x3", "(Landroid/view/View;Landroid/view/View;Ljava/lang/Runnable;)V", "C3", "()Landroid/view/View;", "i4", "", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "y3", "(Ljava/lang/String;)I", "I3", "J3", "Landroidx/recyclerview/widget/RecyclerView;", "mediaRecycler", "Z3", "(Landroidx/recyclerview/widget/RecyclerView;)V", SnapAdConstants.VALUE_CONTAINER_STATUS_LOADING, "Q3", "(Z)V", "", "Lcom/dayuwuxian/safebox/bean/MediaFile;", "dataList", "V3", "(Ljava/util/List;Z)V", Format.Fields.SIZE, "Y3", "(I)V", "type", "z3", "(I)Ljava/lang/String;", "Lkotlin/Pair;", "B3", "(I)Lkotlin/Pair;", "P3", "d4", "e4", "F3", "f4", CampaignEx.JSON_KEY_AD_K, "Landroid/view/View;", "globalView", "l", "I", "Lo/qr7;", "m", "Lo/qr7;", "subscription", "Lo/cy4;", "n", "Lo/cy4;", "multiSelectHelper", o.a, "updateSubscription", TtmlNode.TAG_P, "layEmpty", "Landroid/widget/ImageView;", "q", "Landroid/widget/ImageView;", "emptyImg", "Landroid/widget/ProgressBar;", CampaignEx.JSON_KEY_AD_R, "Landroid/widget/ProgressBar;", "pbLoading", "s", "Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "t", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "refresh", "u", "Lo/l4;", "actionCallback", "<set-?>", "v", "Lcom/dayuwuxian/safebox/config/Preference;", "E3", "b4", "needShowPwDialog", "w", "getEnterCountForVault", "setEnterCountForVault", "enterCountForVault", SnapAdConstants.KEY_X, "D3", "a4", "needShowLockTip", SnapAdConstants.KEY_Y, "getHasClickShortCutMenu", "setHasClickShortCutMenu", "hasClickShortCutMenu", "Lo/an5;", "z", "Lo/an5;", "dialog", "A", "Z", "loadEnd", "B", "hasReport", "Lo/xz0;", "C", "Lo/xz0;", "subscriptions", "D", "Ljava/lang/String;", "from", "Lo/od2;", "E", "Lo/od2;", "faqArticleHelper", "Lo/tm4;", "F", "Lo/tm4;", "A3", "()Lo/tm4;", PubnativeInsightCrashModel.ERROR_ADAPTER, "Lo/qr2;", "G", "Lo/qr2;", "viewBinding", "H", "hasExposure", "a", "b", "safebox_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nMediaListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaListFragment.kt\ncom/dayuwuxian/safebox/ui/media/MediaListFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 5 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 6 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 7 Any.kt\ncom/snaptube/ktx/AnyKt\n*L\n1#1,708:1\n1045#2:709\n1#3:710\n47#4:711\n49#4:715\n50#5:712\n55#5:714\n106#6:713\n8#7:716\n*S KotlinDebug\n*F\n+ 1 MediaListFragment.kt\ncom/dayuwuxian/safebox/ui/media/MediaListFragment\n*L\n190#1:709\n303#1:711\n303#1:715\n303#1:712\n303#1:714\n303#1:713\n589#1:716\n*E\n"})
/* loaded from: classes2.dex */
public final class MediaListFragment extends BaseSafeBoxFragment {
    public boolean A;
    public boolean B;
    public final xz0 C;
    public String D;
    public final od2 E;
    public final tm4 F;
    public qr2 G;
    public boolean H;
    public View k;
    public int l = MediaType.AUDIO.getId();
    public qr7 m;
    public cy4 n;

    /* renamed from: o  reason: collision with root package name */
    public qr7 f117o;
    public View p;
    public ImageView q;
    public ProgressBar r;
    public RecyclerView s;
    public SwipeRefreshLayout t;
    public l4 u;
    public final Preference v;
    public final Preference w;
    public final Preference x;
    public final Preference y;
    public an5 z;
    public static final /* synthetic */ rx3[] J = {ve6.g(new MutablePropertyReference1Impl(MediaListFragment.class, "needShowPwDialog", "getNeedShowPwDialog()Z", 0)), ve6.g(new MutablePropertyReference1Impl(MediaListFragment.class, "enterCountForVault", "getEnterCountForVault()I", 0)), ve6.g(new MutablePropertyReference1Impl(MediaListFragment.class, "needShowLockTip", "getNeedShowLockTip()Z", 0)), ve6.g(new MutablePropertyReference1Impl(MediaListFragment.class, "hasClickShortCutMenu", "getHasClickShortCutMenu()Z", 0))};
    public static final a I = new a(null);

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public final MediaListFragment a(int i) {
            MediaListFragment mediaListFragment = new MediaListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("args_type", i);
            mediaListFragment.setArguments(bundle);
            return mediaListFragment;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends RecyclerView.i {
        public final tu2 a;

        public b(tu2 tu2Var) {
            cr3.f(tu2Var, "action");
            this.a = tu2Var;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void a() {
            this.a.invoke();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void b(int i, int i2) {
            this.a.invoke();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void d(int i, int i2) {
            this.a.invoke();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void e(int i, int i2, int i3) {
            this.a.invoke();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void f(int i, int i2) {
            this.a.invoke();
        }
    }

    /* loaded from: classes2.dex */
    public static final class c extends wa7 {
        public final /* synthetic */ Runnable a;

        public c(Runnable runnable) {
            this.a = runnable;
        }

        @Override // o.wa7, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animation");
            this.a.run();
        }
    }

    /* loaded from: classes2.dex */
    public static final class d extends b {
        public d(MediaListFragment$initAfterViewCreated$2 mediaListFragment$initAfterViewCreated$2) {
            super(mediaListFragment$initAfterViewCreated$2);
        }

        @Override // com.dayuwuxian.safebox.ui.media.MediaListFragment.b, androidx.recyclerview.widget.RecyclerView.i
        public void d(int i, int i2) {
            super.d(i, i2);
            RecyclerView recyclerView = MediaListFragment.this.s;
            if (recyclerView != null) {
                recyclerView.scrollToPosition(0);
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class e extends RecyclerView.q {
        public e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            SafeBoxHomeFragment safeBoxHomeFragment;
            cr3.f(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i, i2);
            Fragment parentFragment = MediaListFragment.this.getParentFragment();
            ExtendedFloatingActionButton extendedFloatingActionButton = null;
            if (parentFragment instanceof SafeBoxHomeFragment) {
                safeBoxHomeFragment = (SafeBoxHomeFragment) parentFragment;
            } else {
                safeBoxHomeFragment = null;
            }
            if (safeBoxHomeFragment != null) {
                extendedFloatingActionButton = safeBoxHomeFragment.r3();
            }
            if (i2 <= 0) {
                if (extendedFloatingActionButton != null && !extendedFloatingActionButton.A()) {
                    extendedFloatingActionButton.y();
                }
            } else if (extendedFloatingActionButton != null && extendedFloatingActionButton.A()) {
                extendedFloatingActionButton.H();
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class f extends rb7 {
        public f() {
        }

        @Override // o.rb7
        /* renamed from: d */
        public void c(RxBus.d dVar) {
            Object obj;
            int y3;
            RecyclerView recyclerView;
            if (dVar != null) {
                obj = dVar.d;
            } else {
                obj = null;
            }
            if ((obj instanceof String) && (y3 = MediaListFragment.this.y3((String) obj)) >= 0 && (recyclerView = MediaListFragment.this.s) != null) {
                recyclerView.scrollToPosition(y3);
            }
        }
    }

    public MediaListFragment() {
        Boolean bool = Boolean.TRUE;
        this.v = new Preference("key_need_show_pw_set_dialog", bool, null, null, 12, null);
        this.w = new Preference("key_enter_vault_count", 0, null, null, 12, null);
        this.x = new Preference("key_need_show_lock_tip", bool, null, null, 12, null);
        this.y = new Preference("key_has_click_short_cut_menu", Boolean.FALSE, null, null, 12, null);
        this.C = new xz0();
        this.E = new od2(ag2.d());
        this.F = new tm4();
    }

    private final void F3() {
        ProgressBar progressBar = this.r;
        if (progressBar != null) {
            ViewExtKt.g(progressBar, false);
        }
        RecyclerView recyclerView = this.s;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
    }

    public static final boolean G3(MediaListFragment mediaListFragment, View view) {
        cr3.f(mediaListFragment, "this$0");
        mediaListFragment.m1();
        return true;
    }

    public static final void H3(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    private final void J3() {
        View view;
        ImageView imageView;
        ProgressBar progressBar;
        RecyclerView recyclerView;
        SwipeRefreshLayout swipeRefreshLayout;
        int i;
        View view2 = getView();
        qr2 qr2Var = null;
        if (view2 != null) {
            view = view2.findViewById(R$id.lay_empty);
        } else {
            view = null;
        }
        this.p = view;
        View view3 = getView();
        if (view3 != null) {
            imageView = (ImageView) view3.findViewById(R$id.iv_tips_img);
        } else {
            imageView = null;
        }
        this.q = imageView;
        View view4 = getView();
        if (view4 != null) {
            progressBar = (ProgressBar) view4.findViewById(R$id.pb_loading);
        } else {
            progressBar = null;
        }
        this.r = progressBar;
        View view5 = getView();
        if (view5 != null) {
            recyclerView = (RecyclerView) view5.findViewById(R$id.rv_media);
        } else {
            recyclerView = null;
        }
        this.s = recyclerView;
        View view6 = getView();
        if (view6 != null) {
            swipeRefreshLayout = (SwipeRefreshLayout) view6.findViewById(R$id.refresh_fragment_media_list_refresh);
        } else {
            swipeRefreshLayout = null;
        }
        this.t = swipeRefreshLayout;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setColorSchemeColors(getResources().getColor(R$color.v5_accent_5_color));
        }
        SwipeRefreshLayout swipeRefreshLayout2 = this.t;
        if (swipeRefreshLayout2 != null) {
            swipeRefreshLayout2.setOnRefreshListener(new SwipeRefreshLayout.j() { // from class: o.cn4
                @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.j
                public final void E0() {
                    MediaListFragment.N3(MediaListFragment.this);
                }
            });
        }
        Z3(this.s);
        RecyclerView recyclerView2 = this.s;
        if (recyclerView2 != null) {
            recyclerView2.setRecycledViewPool(new RecyclerView.r());
        }
        RecyclerView recyclerView3 = this.s;
        if (recyclerView3 != null) {
            io7.f(recyclerView3, false, true, false, 1, null);
        }
        qr2 qr2Var2 = this.G;
        if (qr2Var2 == null) {
            cr3.w("viewBinding");
            qr2Var2 = null;
        }
        DrawableCompatTextView drawableCompatTextView = qr2Var2.c.e;
        if (this.E.a()) {
            i = 0;
        } else {
            i = 8;
        }
        drawableCompatTextView.setVisibility(i);
        qr2 qr2Var3 = this.G;
        if (qr2Var3 == null) {
            cr3.w("viewBinding");
            qr2Var3 = null;
        }
        qr2Var3.c.e.setOnClickListener(new View.OnClickListener() { // from class: o.dn4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view7) {
                MediaListFragment.O3(MediaListFragment.this, view7);
            }
        });
        qr2 qr2Var4 = this.G;
        if (qr2Var4 == null) {
            cr3.w("viewBinding");
            qr2Var4 = null;
        }
        qr2Var4.d.c.setOnClickListener(new View.OnClickListener() { // from class: o.en4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view7) {
                MediaListFragment.K3(MediaListFragment.this, view7);
            }
        });
        qr2 qr2Var5 = this.G;
        if (qr2Var5 == null) {
            cr3.w("viewBinding");
        } else {
            qr2Var = qr2Var5;
        }
        qr2Var.d.b.setOnClickListener(new View.OnClickListener() { // from class: o.fn4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view7) {
                MediaListFragment.L3(MediaListFragment.this, view7);
            }
        });
    }

    public static final void K3(MediaListFragment mediaListFragment, View view) {
        cr3.f(mediaListFragment, "this$0");
        if (mediaListFragment.F.t()) {
            return;
        }
        Fragment parentFragment = mediaListFragment.getParentFragment();
        cr3.d(parentFragment, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.home.SafeBoxHomeFragment");
        int y3 = ((SafeBoxHomeFragment) parentFragment).y3();
        Fragment parentFragment2 = mediaListFragment.getParentFragment();
        cr3.d(parentFragment2, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.home.SafeBoxHomeFragment");
        int w3 = ((SafeBoxHomeFragment) parentFragment2).w3();
        Fragment parentFragment3 = mediaListFragment.getParentFragment();
        cr3.d(parentFragment3, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.home.SafeBoxHomeFragment");
        lq6.j(y3, w3, ((SafeBoxHomeFragment) parentFragment3).x3(), "external_lock_guide_popup");
        mediaListFragment.E.c(mediaListFragment.getContext());
        RxBus.d().f(1175);
        mediaListFragment.a4(false);
    }

    public static final void L3(final MediaListFragment mediaListFragment, View view) {
        View view2;
        View view3;
        cr3.f(mediaListFragment, "this$0");
        if (mediaListFragment.F.t()) {
            return;
        }
        qr2 qr2Var = null;
        if (mediaListFragment.k == null) {
            FragmentActivity activity = mediaListFragment.getActivity();
            if (activity != null) {
                view2 = activity.findViewById(R$id.view_lock_tip_container);
            } else {
                view2 = null;
            }
            mediaListFragment.k = view2;
            if (view2 != null) {
                view3 = view2.findViewById(R$id.ll_lock_tip_container);
            } else {
                view3 = null;
            }
            if (view3 != null) {
                view3.setVisibility(0);
            }
        }
        View view4 = mediaListFragment.k;
        if (view4 != null) {
            view4.setVisibility(0);
        }
        qr2 qr2Var2 = mediaListFragment.G;
        if (qr2Var2 == null) {
            cr3.w("viewBinding");
        } else {
            qr2Var = qr2Var2;
        }
        qr2Var.d.c.setVisibility(4);
        mediaListFragment.a4(false);
        View view5 = mediaListFragment.k;
        if (view5 != null) {
            mediaListFragment.x3(view5, view5, new Runnable() { // from class: o.wm4
                @Override // java.lang.Runnable
                public final void run() {
                    MediaListFragment.M3(MediaListFragment.this);
                }
            });
        }
    }

    public static final void M3(MediaListFragment mediaListFragment) {
        cr3.f(mediaListFragment, "this$0");
        qr2 qr2Var = mediaListFragment.G;
        if (qr2Var == null) {
            cr3.w("viewBinding");
            qr2Var = null;
        }
        qr2Var.d.c.setVisibility(8);
        View view = mediaListFragment.k;
        if (view != null) {
            view.setVisibility(8);
        }
        RxBus.d().f(1175);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(mediaListFragment.C3(), "scaleX", 1.0f, 1.5f, 1.4f, 1.3f, 1.2f, 1.1f, 1.0f), ObjectAnimator.ofFloat(mediaListFragment.C3(), "scaleY", 1.0f, 1.5f, 1.4f, 1.3f, 1.2f, 1.1f, 1.0f));
        animatorSet.setDuration(400L);
        animatorSet.start();
    }

    public static final void N3(MediaListFragment mediaListFragment) {
        String str;
        cr3.f(mediaListFragment, "this$0");
        if (mediaListFragment.l == MediaType.AUDIO.getId()) {
            str = "vault_music";
        } else {
            str = "vault_video";
        }
        lq6.u(str);
        mediaListFragment.Q3(true);
    }

    public static final void O3(MediaListFragment mediaListFragment, View view) {
        cr3.f(mediaListFragment, "this$0");
        Fragment parentFragment = mediaListFragment.getParentFragment();
        cr3.d(parentFragment, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.home.SafeBoxHomeFragment");
        int y3 = ((SafeBoxHomeFragment) parentFragment).y3();
        Fragment parentFragment2 = mediaListFragment.getParentFragment();
        cr3.d(parentFragment2, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.home.SafeBoxHomeFragment");
        int w3 = ((SafeBoxHomeFragment) parentFragment2).w3();
        Fragment parentFragment3 = mediaListFragment.getParentFragment();
        cr3.d(parentFragment3, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.home.SafeBoxHomeFragment");
        lq6.j(y3, w3, ((SafeBoxHomeFragment) parentFragment3).x3(), "no_file");
        mediaListFragment.E.c(mediaListFragment.getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean P3() {
        return this.F.i().isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q3(final boolean z) {
        qr7 qr7Var;
        rx.c l;
        if (k31.n()) {
            return;
        }
        if (z) {
            e4();
        }
        zr7.a(this.m);
        fk8 M2 = M2();
        if (M2 != null && (l = M2.l(this.l)) != null) {
            final MediaListFragment$loadData$1 mediaListFragment$loadData$1 = new MediaListFragment$loadData$1(this, z);
            qr7Var = l.s0(new w3() { // from class: o.an4
                @Override // o.w3
                public final void call(Object obj) {
                    MediaListFragment.S3(vu2.this, obj);
                }
            }, new w3() { // from class: o.bn4
                @Override // o.w3
                public final void call(Object obj) {
                    MediaListFragment.T3(MediaListFragment.this, z, (Throwable) obj);
                }
            });
        } else {
            qr7Var = null;
        }
        this.m = qr7Var;
    }

    public static /* synthetic */ void R3(MediaListFragment mediaListFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        mediaListFragment.Q3(z);
    }

    public static final void S3(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void T3(MediaListFragment mediaListFragment, boolean z, Throwable th) {
        cr3.f(mediaListFragment, "this$0");
        ProductionEnv.printStacktrace(th);
        ProductionEnv.logException("get_vault_playlist_exception", th);
        mediaListFragment.F3();
        if (!k31.n() && z && mediaListFragment.H) {
            mediaListFragment.H = false;
            lq6.s(mediaListFragment.z3(mediaListFragment.l), mediaListFragment.F.i(), mediaListFragment.D, mediaListFragment.B3(mediaListFragment.l));
            mediaListFragment.B = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U3(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void W3(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    private final void e4() {
        RecyclerView recyclerView = this.s;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        ProgressBar progressBar = this.r;
        if (progressBar != null) {
            ViewExtKt.g(progressBar, true);
        }
        View view = this.p;
        if (view != null) {
            ViewExtKt.g(view, false);
        }
    }

    public static final void g4(MediaListFragment mediaListFragment, DialogInterface dialogInterface, int i) {
        cr3.f(mediaListFragment, "this$0");
        PasswordFragment.a aVar = PasswordFragment.B;
        FragmentActivity activity = mediaListFragment.getActivity();
        cr3.d(activity, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.base.BaseSafeBoxActivity");
        aVar.b(mediaListFragment, (BaseSafeBoxActivity) activity, true, false, 1100, true, "vault_dialog_password");
        lq6.c("click_vault_dialog_set_password");
    }

    public static final void h4(MediaListFragment mediaListFragment, DialogInterface dialogInterface, int i) {
        cr3.f(mediaListFragment, "this$0");
        dialogInterface.dismiss();
        lq6.c("click_vault_dialog_sill_exit");
        mediaListFragment.T2();
    }

    public final tm4 A3() {
        return this.F;
    }

    public final Pair B3(int i) {
        Pair pair;
        if (i == MediaType.VIDEO.getId()) {
            pair = new Pair(Integer.valueOf(k31.h()), Integer.valueOf(k31.j()));
        } else if (i == MediaType.AUDIO.getId()) {
            pair = new Pair(Integer.valueOf(k31.f()), Integer.valueOf(k31.e()));
        } else if (i == MediaType.IMAGE.getId()) {
            pair = new Pair(Integer.valueOf(k31.g()), Integer.valueOf(k31.i()));
        } else {
            pair = null;
        }
        if (pair == null) {
            return new Pair(0, 0);
        }
        return pair;
    }

    public final View C3() {
        return null;
    }

    public final boolean D3() {
        return ((Boolean) this.x.e(this, J[2])).booleanValue();
    }

    public final boolean E3() {
        return ((Boolean) this.v.e(this, J[0])).booleanValue();
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment
    public void G2() {
        if (!this.B && this.A) {
            lq6.s(z3(this.l), this.F.i(), this.D, B3(this.l));
        }
        this.H = true;
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment
    public int H2() {
        return R$layout.fragment_media_list;
    }

    public final void I3() {
        dw b2;
        fk8 M2 = M2();
        if (M2 != null && (b2 = M2.b()) != null) {
            final io2 g = b2.g();
            io2 I2 = mo2.I(mo2.l(mo2.u(new io2() { // from class: com.dayuwuxian.safebox.ui.media.MediaListFragment$initAudioView$lambda$7$$inlined$map$1

                /* renamed from: com.dayuwuxian.safebox.ui.media.MediaListFragment$initAudioView$lambda$7$$inlined$map$1$2  reason: invalid class name */
                /* loaded from: classes2.dex */
                public static final class AnonymousClass2 implements jo2 {
                    public final /* synthetic */ jo2 a;
                    public final /* synthetic */ MediaListFragment b;

                    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                    @DebugMetadata(c = "com.dayuwuxian.safebox.ui.media.MediaListFragment$initAudioView$lambda$7$$inlined$map$1$2", f = "MediaListFragment.kt", i = {}, l = {Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "emit", n = {}, s = {})
                    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
                    /* renamed from: com.dayuwuxian.safebox.ui.media.MediaListFragment$initAudioView$lambda$7$$inlined$map$1$2$1  reason: invalid class name */
                    /* loaded from: classes2.dex */
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @Nullable
                        public final Object invokeSuspend(@NotNull Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(jo2 jo2Var, MediaListFragment mediaListFragment) {
                        this.a = jo2Var;
                        this.b = mediaListFragment;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
                    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
                    @Override // o.jo2
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                        /*
                            r6 = this;
                            boolean r0 = r8 instanceof com.dayuwuxian.safebox.ui.media.MediaListFragment$initAudioView$lambda$7$$inlined$map$1.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r8
                            com.dayuwuxian.safebox.ui.media.MediaListFragment$initAudioView$lambda$7$$inlined$map$1$2$1 r0 = (com.dayuwuxian.safebox.ui.media.MediaListFragment$initAudioView$lambda$7$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            com.dayuwuxian.safebox.ui.media.MediaListFragment$initAudioView$lambda$7$$inlined$map$1$2$1 r0 = new com.dayuwuxian.safebox.ui.media.MediaListFragment$initAudioView$lambda$7$$inlined$map$1$2$1
                            r0.<init>(r8)
                        L18:
                            java.lang.Object r8 = r0.result
                            java.lang.Object r1 = o.dr3.f()
                            int r2 = r0.label
                            r3 = 1
                            if (r2 == 0) goto L31
                            if (r2 != r3) goto L29
                            kotlin.c.b(r8)
                            goto L53
                        L29:
                            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                            r7.<init>(r8)
                            throw r7
                        L31:
                            kotlin.c.b(r8)
                            o.jo2 r8 = r6.a
                            java.lang.String r7 = (java.lang.String) r7
                            com.dayuwuxian.safebox.ui.media.MediaListFragment r2 = r6.b
                            o.fk8 r2 = com.dayuwuxian.safebox.ui.media.MediaListFragment.q3(r2)
                            if (r2 == 0) goto L49
                            long r4 = java.lang.Long.parseLong(r7)
                            java.lang.Long r7 = r2.h(r4)
                            goto L4a
                        L49:
                            r7 = 0
                        L4a:
                            r0.label = r3
                            java.lang.Object r7 = r8.emit(r7, r0)
                            if (r7 != r1) goto L53
                            return r1
                        L53:
                            o.dd8 r7 = o.dd8.a
                            return r7
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.dayuwuxian.safebox.ui.media.MediaListFragment$initAudioView$lambda$7$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                @Override // o.io2
                public Object collect(jo2 jo2Var, Continuation continuation) {
                    Object collect = io2.this.collect(new AnonymousClass2(jo2Var, this), continuation);
                    if (collect == dr3.f()) {
                        return collect;
                    }
                    return dd8.a;
                }
            }), b2.a(), new MediaListFragment$initAudioView$1$2(null)), nn1.b());
            j24 viewLifecycleOwner = getViewLifecycleOwner();
            cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
            FlowKt.c(I2, viewLifecycleOwner, null, new vu2() { // from class: com.dayuwuxian.safebox.ui.media.MediaListFragment$initAudioView$1$3
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((xv5) obj);
                    return dd8.a;
                }

                public final void invoke(@NotNull xv5 xv5Var) {
                    cr3.f(xv5Var, "it");
                    long a2 = xv5Var.a();
                    int b3 = xv5Var.b();
                    ProductionEnv.d("MediaListFragment", "combine: " + a2 + " ==> " + b3);
                    MediaListFragment.this.A3().A(xv5Var);
                }
            }, 2, null);
        }
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [com.dayuwuxian.safebox.ui.media.MediaListFragment$initAfterViewCreated$2] */
    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment
    public void N2() {
        LinearLayoutManager fastScrollLinearLayoutManager;
        RecyclerView recyclerView;
        setHasOptionsMenu(true);
        J3();
        SwipeRefreshLayout swipeRefreshLayout = this.t;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setEnabled(false);
        }
        RecyclerView recyclerView2 = this.s;
        qr2 qr2Var = this.G;
        if (qr2Var == null) {
            cr3.w("viewBinding");
            qr2Var = null;
        }
        AppCompatImageButton b2 = qr2Var.b.b();
        int i = this.l;
        MediaType mediaType = MediaType.IMAGE;
        if (i == mediaType.getId()) {
            fastScrollLinearLayoutManager = new FastScrollGridLayoutManager(getContext(), 3);
        } else {
            fastScrollLinearLayoutManager = new FastScrollLinearLayoutManager(getContext());
        }
        ReBackUpHelper.a(recyclerView2, b2, fastScrollLinearLayoutManager, this);
        if (this.l == mediaType.getId() && (recyclerView = this.s) != null) {
            recyclerView.addItemDecoration(new wz2(3, jk1.b(getContext(), 4), jk1.b(getContext(), 4)));
        }
        RecyclerView recyclerView3 = this.s;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.F);
        }
        this.F.registerAdapterDataObserver(new d(new tu2() { // from class: com.dayuwuxian.safebox.ui.media.MediaListFragment$initAfterViewCreated$2
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m42invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m42invoke() {
                boolean P3;
                MediaListFragment.this.d4();
                MediaListFragment.this.X3();
                P3 = MediaListFragment.this.P3();
                if (P3) {
                    MediaListFragment mediaListFragment = MediaListFragment.this;
                    mediaListFragment.Y3(mediaListFragment.A3().i().size());
                }
            }
        }));
        this.F.x(new View.OnLongClickListener() { // from class: o.ym4
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                boolean G3;
                G3 = MediaListFragment.G3(MediaListFragment.this, view);
                return G3;
            }
        });
        FragmentActivity requireActivity = requireActivity();
        cr3.e(requireActivity, "requireActivity()");
        cy4 cy4Var = new cy4(requireActivity, this.F, M2());
        this.n = cy4Var;
        cy4Var.q(this.u);
        cy4 cy4Var2 = this.n;
        if (cy4Var2 != null) {
            cy4Var2.r(new vu2() { // from class: com.dayuwuxian.safebox.ui.media.MediaListFragment$initAfterViewCreated$4
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((List) obj);
                    return dd8.a;
                }

                /* JADX WARN: Code restructure failed: missing block: B:10:0x0036, code lost:
                    r1 = r3.this$0.M2();
                 */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void invoke(@org.jetbrains.annotations.NotNull java.util.List<com.dayuwuxian.safebox.bean.MediaFile> r4) {
                    /*
                        r3 = this;
                        java.lang.String r0 = "data"
                        o.cr3.f(r4, r0)
                        o.x94 r0 = o.x94.a
                        java.util.ArrayList r1 = new java.util.ArrayList
                        r1.<init>(r4)
                        r0.b(r1)
                        java.util.ArrayList r0 = new java.util.ArrayList
                        r0.<init>()
                        java.util.Iterator r4 = r4.iterator()
                    L18:
                        boolean r1 = r4.hasNext()
                        if (r1 == 0) goto L2e
                        java.lang.Object r1 = r4.next()
                        com.dayuwuxian.safebox.bean.MediaFile r1 = (com.dayuwuxian.safebox.bean.MediaFile) r1
                        java.lang.String r1 = r1.h()
                        if (r1 == 0) goto L18
                        r0.add(r1)
                        goto L18
                    L2e:
                        com.dayuwuxian.safebox.ui.media.MediaListFragment r4 = com.dayuwuxian.safebox.ui.media.MediaListFragment.this
                        android.content.Context r4 = r4.getContext()
                        if (r4 == 0) goto L42
                        com.dayuwuxian.safebox.ui.media.MediaListFragment r1 = com.dayuwuxian.safebox.ui.media.MediaListFragment.this
                        o.fk8 r1 = com.dayuwuxian.safebox.ui.media.MediaListFragment.q3(r1)
                        if (r1 == 0) goto L42
                        r2 = 0
                        r1.o(r4, r2, r0)
                    L42:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.dayuwuxian.safebox.ui.media.MediaListFragment$initAfterViewCreated$4.invoke(java.util.List):void");
                }
            });
        }
        if (this.l == MediaType.AUDIO.getId()) {
            I3();
        }
        xz0 xz0Var = this.C;
        rx.c W = RxBus.d().c(1156, 1157).W(yh.c());
        final vu2 vu2Var = new vu2() { // from class: com.dayuwuxian.safebox.ui.media.MediaListFragment$initAfterViewCreated$5
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                SwipeRefreshLayout swipeRefreshLayout2;
                SwipeRefreshLayout swipeRefreshLayout3;
                if (dVar.b == 1156) {
                    swipeRefreshLayout3 = MediaListFragment.this.t;
                    if (swipeRefreshLayout3 == null) {
                        return;
                    }
                    swipeRefreshLayout3.setRefreshing(true);
                    return;
                }
                MediaListFragment.this.Q3(false);
                swipeRefreshLayout2 = MediaListFragment.this.t;
                if (swipeRefreshLayout2 == null) {
                    return;
                }
                swipeRefreshLayout2.setRefreshing(false);
            }
        };
        xz0Var.a(W.r0(new w3() { // from class: o.zm4
            @Override // o.w3
            public final void call(Object obj) {
                MediaListFragment.H3(vu2.this, obj);
            }
        }));
        if (!k31.n()) {
            R3(this, false, 1, null);
        } else {
            e4();
        }
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment
    public boolean S2() {
        return false;
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment
    public boolean T2() {
        if (this.F.t()) {
            cy4 cy4Var = this.n;
            if (cy4Var == null) {
                return true;
            }
            cy4Var.l();
            return true;
        }
        if (TextUtils.isEmpty(J2()) && (getParentFragment() instanceof SafeBoxHomeFragment)) {
            Fragment parentFragment = getParentFragment();
            cr3.d(parentFragment, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.home.SafeBoxHomeFragment");
            if (((SafeBoxHomeFragment) parentFragment).t3() > 0 && E3() && !I2()) {
                b4(false);
                f4();
                return true;
            }
        }
        an5 an5Var = this.z;
        if (an5Var != null && an5Var.isShowing()) {
            return true;
        }
        return super.T2();
    }

    public final void V3(List list, boolean z) {
        int i;
        int i2;
        if (list != null) {
            i = list.size();
        } else {
            i = 0;
        }
        Y3(i);
        F3();
        if (list != null) {
            i2 = list.size();
        } else {
            i2 = 0;
        }
        if (i2 > 0) {
            qr2 qr2Var = null;
            if (D3() && this.E.a()) {
                if (z) {
                    lq6.c("external_lock_guide_popup");
                }
                qr2 qr2Var2 = this.G;
                if (qr2Var2 == null) {
                    cr3.w("viewBinding");
                } else {
                    qr2Var = qr2Var2;
                }
                qr2Var.d.c.setVisibility(0);
                xz0 xz0Var = this.C;
                rx.c W = RxBus.d().c(1175).W(yh.c());
                final vu2 vu2Var = new vu2() { // from class: com.dayuwuxian.safebox.ui.media.MediaListFragment$onDateComplete$1
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((RxBus.d) obj);
                        return dd8.a;
                    }

                    public final void invoke(RxBus.d dVar) {
                        qr2 qr2Var3;
                        View view;
                        qr2Var3 = MediaListFragment.this.G;
                        if (qr2Var3 == null) {
                            cr3.w("viewBinding");
                            qr2Var3 = null;
                        }
                        LinearLayout linearLayout = qr2Var3.d.c;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(8);
                        }
                        view = MediaListFragment.this.k;
                        if (view == null) {
                            return;
                        }
                        view.setVisibility(8);
                    }
                };
                xz0Var.a(W.r0(new w3() { // from class: o.xm4
                    @Override // o.w3
                    public final void call(Object obj) {
                        MediaListFragment.W3(vu2.this, obj);
                    }
                }));
            } else {
                qr2 qr2Var3 = this.G;
                if (qr2Var3 == null) {
                    cr3.w("viewBinding");
                } else {
                    qr2Var = qr2Var3;
                }
                qr2Var.d.c.setVisibility(8);
            }
        }
        if (!k31.n() && z && this.H) {
            this.H = false;
            lq6.s(z3(this.l), this.F.i(), this.D, B3(this.l));
            this.B = true;
        }
        this.A = true;
        d4();
    }

    public final void X3() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.invalidateOptionsMenu();
        }
    }

    public final void Y3(int i) {
        if (getParentFragment() instanceof SafeBoxHomeFragment) {
            Fragment parentFragment = getParentFragment();
            cr3.d(parentFragment, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.home.SafeBoxHomeFragment");
            ((SafeBoxHomeFragment) parentFragment).a4(this.l, i);
        }
    }

    public final void Z3(RecyclerView recyclerView) {
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new e());
        }
    }

    public final void a4(boolean z) {
        this.x.g(this, J[2], Boolean.valueOf(z));
    }

    public final void b4(boolean z) {
        this.v.g(this, J[0], Boolean.valueOf(z));
    }

    public final void c4(l4 l4Var) {
        cr3.f(l4Var, "callback");
        this.u = l4Var;
    }

    public final void d4() {
        View view;
        if (this.A && (view = this.p) != null) {
            ViewExtKt.g(view, P3());
        }
    }

    public final void f4() {
        if (getContext() != null) {
            Context requireContext = requireContext();
            cr3.e(requireContext, "requireContext()");
            an5 r = new an5(requireContext).t(new DialogInterface.OnClickListener() { // from class: o.gn4
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    MediaListFragment.g4(MediaListFragment.this, dialogInterface, i);
                }
            }).r(new DialogInterface.OnClickListener() { // from class: o.vm4
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    MediaListFragment.h4(MediaListFragment.this, dialogInterface, i);
                }
            });
            this.z = r;
            if (r != null) {
                r.show();
            }
            lq6.c("vault_dialog_password_show");
        }
    }

    public final void i4() {
        qr7 v0;
        if (this.l == MediaType.IMAGE.getId() && (v0 = RxBus.d().c(1164).v0(new f())) != null) {
            this.C.a(v0);
        }
    }

    public final void m1() {
        FragmentManager supportFragmentManager;
        RecyclerView.LayoutManager layoutManager;
        int i;
        this.F.q().setSelectable(false);
        RecyclerView recyclerView = this.s;
        LinearLayoutManager linearLayoutManager = null;
        if (recyclerView != null) {
            recyclerView.setItemAnimator(null);
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
            RecyclerView recyclerView2 = this.s;
            if (recyclerView2 != null) {
                layoutManager = recyclerView2.getLayoutManager();
            } else {
                layoutManager = null;
            }
            if (layoutManager instanceof LinearLayoutManager) {
                linearLayoutManager = layoutManager;
            }
            if (linearLayoutManager != null) {
                i = linearLayoutManager.findFirstVisibleItemPosition();
            } else {
                i = 0;
            }
            VaultSelectFragment.a aVar = VaultSelectFragment.p;
            int i2 = this.l;
            List i3 = this.F.i();
            cr3.e(i3, "adapter.currentList");
            aVar.b(i2, supportFragmentManager, i3, this.F.r(), i);
        }
        this.F.q().clearSelections();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 1100 && i2 == -1) {
            FragmentActivity activity = getActivity();
            cr3.d(activity, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.base.BaseSafeBoxActivity");
            ((BaseSafeBoxActivity) activity).D0(true);
            an5 an5Var = this.z;
            if (an5Var != null) {
                an5Var.dismiss();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int id;
        String str;
        Intent intent;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            id = arguments.getInt("args_type");
        } else {
            id = MediaType.AUDIO.getId();
        }
        this.l = id;
        FragmentActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null) {
            str = intent.getStringExtra("vault_from");
        } else {
            str = null;
        }
        this.D = str;
        rx.c W = RxBus.d().c(1061, 1256, 1125).W(yh.c());
        final vu2 vu2Var = new vu2() { // from class: com.dayuwuxian.safebox.ui.media.MediaListFragment$onCreate$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                MediaListFragment.this.Q3(false);
            }
        };
        this.f117o = W.r0(new w3() { // from class: o.um4
            @Override // o.w3
            public final void call(Object obj) {
                MediaListFragment.U3(vu2.this, obj);
            }
        });
        i4();
        FragmentKt.setFragmentResultListener(this, "key_add_vault", new jv2() { // from class: com.dayuwuxian.safebox.ui.media.MediaListFragment$onCreate$2
            {
                super(2);
            }

            @Override // o.jv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((String) obj, (Bundle) obj2);
                return dd8.a;
            }

            public final void invoke(@NotNull String str2, @NotNull Bundle bundle2) {
                RecyclerView recyclerView;
                cr3.f(str2, "<anonymous parameter 0>");
                cr3.f(bundle2, "bundle");
                if (!bundle2.getBoolean("key_add_vault") || (recyclerView = MediaListFragment.this.s) == null) {
                    return;
                }
                recyclerView.setItemAnimator(new f());
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        int i;
        int i2;
        cr3.f(menu, "menu");
        cr3.f(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        MenuItem findItem = menu.findItem(com.wandoujia.base.R$id.action_menu_multi_select);
        if (findItem == null) {
            MenuItem a2 = tq6.a(menu, 5, SafeBoxMenu.MULTI_SELECT);
            Context requireContext = requireContext();
            cr3.e(requireContext, "requireContext()");
            CustomMenuActionProvider customMenuActionProvider = new CustomMenuActionProvider(requireContext);
            int i3 = R$drawable.ic_select_multi;
            if (P3()) {
                i2 = com.snaptube.ui.library.R$color.content_soft;
            } else {
                i2 = com.snaptube.ui.library.R$color.white_opacity100;
            }
            findItem = xq4.b(a2, customMenuActionProvider.e(i3, i2).c(new tu2() { // from class: com.dayuwuxian.safebox.ui.media.MediaListFragment$onCreateOptionsMenu$1
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m43invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m43invoke() {
                    Fragment parentFragment = MediaListFragment.this.getParentFragment();
                    if (parentFragment != null) {
                        if (!(parentFragment instanceof SafeBoxHomeFragment)) {
                            parentFragment = null;
                        }
                        SafeBoxHomeFragment safeBoxHomeFragment = (SafeBoxHomeFragment) parentFragment;
                        if (safeBoxHomeFragment != null) {
                            safeBoxHomeFragment.m1();
                        }
                    }
                }
            }));
            findItem.setShowAsAction(2);
        }
        n4 a3 = xq4.a(findItem);
        if (a3 != null) {
            if (!(a3 instanceof CustomMenuActionProvider)) {
                a3 = null;
            }
            CustomMenuActionProvider customMenuActionProvider2 = (CustomMenuActionProvider) a3;
            if (customMenuActionProvider2 != null) {
                int i4 = R$drawable.ic_select_multi;
                if (P3()) {
                    i = com.snaptube.ui.library.R$color.content_soft;
                } else {
                    i = com.snaptube.ui.library.R$color.white_opacity100;
                }
                customMenuActionProvider2.e(i4, i);
            }
        }
        View actionView = findItem.getActionView();
        if (actionView != null) {
            actionView.setEnabled(!P3());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        qr7 qr7Var = this.f117o;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
        this.C.b();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        zr7.a(this.m);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        d4();
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        qr2 a2 = qr2.a(view);
        cr3.e(a2, "bind(view)");
        this.G = a2;
        super.onViewCreated(view, bundle);
    }

    public final void x3(View view, View view2, Runnable runnable) {
        View C3 = C3();
        if (C3 == null) {
            ProductionEnv.errorLog("MediaListFragment", "more menu id should be fl_menu_more");
        } else {
            new ld(view, view2, C3, C3.findViewById(com.wandoujia.base.R$id.mask)).e(new c(runnable));
        }
    }

    public final int y3(String str) {
        String str2;
        int itemCount = this.F.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            MediaFile n = this.F.n(i);
            if (n != null) {
                str2 = n.h();
            } else {
                str2 = null;
            }
            if (cr3.a(str2, str)) {
                return i;
            }
        }
        return -1;
    }

    public final String z3(int i) {
        if (i == MediaType.VIDEO.getId()) {
            return "exposure_vault_video_list";
        }
        if (i == MediaType.AUDIO.getId()) {
            return "exposure_vault_audio_list";
        }
        if (i == MediaType.IMAGE.getId()) {
            return "exposure_vault_image_list";
        }
        return null;
    }
}
