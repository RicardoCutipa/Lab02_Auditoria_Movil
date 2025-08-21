package com.snaptube.plugin.extension.nonlifecycle.root;

import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.plugin.extension.chooseformat.MediaTypeFormatFragment;
import com.snaptube.plugin.extension.chooseformat.view.PopupFragment;
import com.snaptube.plugin.extension.ins.MultiContentUIFragment;
import com.snaptube.plugin.extension.ins.view.ChooseFormatLoadingView;
import com.snaptube.plugin.extension.ins.view.DownloadButton;
import com.snaptube.plugin.extension.login.SiteLoginGuideView;
import com.snaptube.plugin.extension.nonlifecycle.SingleContentUIFragment;
import com.snaptube.plugin.extension.nonlifecycle.YoutubeContentUIFragment;
import com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatFragment;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.StartDownloadAdViewModel;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.VideoWebViewActivity;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.extractor.ChooseFormatStyle;
import com.snaptube.premium.views.CommonPopupView;
import com.snaptube.premium.views.viewanimator.ViewAnimatorHelper;
import com.snaptube.ui.anim.ViewAnimator;
import com.snaptube.util.ProductionEnv;
import com.snaptube.util.ViewExtKt;
import com.wandoujia.base.utils.RxBus;
import io.intercom.android.sdk.metrics.MetricTracker;
import java.net.URISyntaxException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.aj8;
import o.ax7;
import o.cb2;
import o.cn0;
import o.cr3;
import o.dd2;
import o.dd8;
import o.dy4;
import o.eb6;
import o.ef5;
import o.ev8;
import o.gb2;
import o.gb9;
import o.h28;
import o.i14;
import o.ib8;
import o.id7;
import o.ig8;
import o.ij;
import o.jb9;
import o.ju8;
import o.kb8;
import o.kj3;
import o.mv2;
import o.nf1;
import o.o24;
import o.o54;
import o.q99;
import o.qr7;
import o.rd5;
import o.si6;
import o.tu2;
import o.um6;
import o.uv2;
import o.vu2;
import o.w3;
import o.wa7;
import o.wn0;
import o.wq7;
import o.xe5;
import o.xh4;
import o.xi6;
import o.xp2;
import o.yd7;
import o.yn0;
import o.yw1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 §\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0006¨\u0001©\u0001ª\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u0019\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u0019\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u001b\u0010\u001e\u001a\u00020\u001b*\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010\u000eJ\u000f\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\u0005J\u0019\u0010$\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\fH\u0002¢\u0006\u0004\b)\u0010\u000eJ\u0017\u0010*\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b*\u0010%J\u000f\u0010+\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010\u0005J\u000f\u0010,\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010\u0005J\u0017\u0010-\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b-\u0010%J\u0019\u00100\u001a\u00020\u00062\b\u0010/\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b0\u00101J\u0019\u00102\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b2\u0010\u0015J\u000f\u00103\u001a\u00020\u0006H\u0002¢\u0006\u0004\b3\u0010\u0005J\u0019\u00105\u001a\u00020\u00062\b\u00104\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J!\u0010:\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u00104\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0006H\u0016¢\u0006\u0004\b<\u0010\u0005J\u000f\u0010=\u001a\u00020\u0006H\u0016¢\u0006\u0004\b=\u0010\u0005J\u000f\u0010>\u001a\u00020\u0006H\u0016¢\u0006\u0004\b>\u0010\u0005J\r\u0010?\u001a\u00020\u0006¢\u0006\u0004\b?\u0010\u0005J\u000f\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010D\u001a\u00020CH\u0014¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\fH\u0016¢\u0006\u0004\bF\u0010\u000eJ\u000f\u0010G\u001a\u00020\fH\u0016¢\u0006\u0004\bG\u0010\u000eJ!\u0010K\u001a\u00020\u00062\u0006\u0010H\u001a\u00020\f2\b\u0010J\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0004\bK\u0010LR\u0018\u0010P\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR$\u0010X\u001a\u0004\u0018\u00010Q8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u001b\u0010\\\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\u000eR\u001b\u0010`\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010Z\u001a\u0004\b^\u0010_R\u0018\u0010c\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010k\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010o\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010s\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010u\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010rR\u0018\u0010y\u001a\u0004\u0018\u00010v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0018\u0010}\u001a\u0004\u0018\u00010z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0018\u0010\u007f\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010bR\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010rR\u001a\u0010\u0083\u0001\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010bR\u001a\u0010\u0085\u0001\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010bR\u001a\u0010\u0087\u0001\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010bR\u001a\u0010\u0089\u0001\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010bR\u001a\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0019\u0010\u008e\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0019\u0010\u0091\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0019\u0010\u0093\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0090\u0001R\u0019\u0010\u0095\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u008d\u0001R\u0019\u0010\u0097\u0001\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0096\u0001R \u0010\u009b\u0001\u001a\u00030\u0098\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u008d\u0001\u0010Z\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0019\u0010\u009d\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u0090\u0001R\u0017\u0010\u009f\u0001\u001a\u00020.8\u0002X\u0082D¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u008b\u0001R\u001b\u0010¢\u0001\u001a\u0005\u0018\u00010 \u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bK\u0010¡\u0001R\u001c\u0010¦\u0001\u001a\u00070£\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001¨\u0006«\u0001"}, d2 = {"Lcom/snaptube/plugin/extension/nonlifecycle/root/ChooseFormatFragment;", "Lcom/snaptube/plugin/extension/chooseformat/view/PopupFragment;", "Lo/ef5;", "Lo/xe5;", "<init>", "()V", "Lo/dd8;", "H3", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "L3", "(Landroid/view/View;)V", "", "E3", "()Z", "O3", "v3", "K3", "Lo/o54$b;", MetricTracker.Action.FAILED, "U3", "(Lo/o54$b;)V", "Y3", "fadeout", "F3", "(Z)V", "X3", "Landroid/os/Bundle;", "", IntentUtil.DURATION, "t3", "(Landroid/os/Bundle;J)Landroid/os/Bundle;", "C3", "W3", "Lcom/snaptube/extractor/pluginlib/models/VideoInfo;", "videoInfo", "a4", "(Lcom/snaptube/extractor/pluginlib/models/VideoInfo;)V", "rootView", "T3", "(Landroid/view/View;Lcom/snaptube/extractor/pluginlib/models/VideoInfo;)V", "s3", "B3", "w3", "D3", "Z3", "", "url", "N3", "(Ljava/lang/String;)V", "P3", "u3", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/snaptube/premium/views/CommonPopupView;", "K2", "()Lcom/snaptube/premium/views/CommonPopupView;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroyView", "onDestroy", "Q3", "Lo/o24;", "B2", "()Lo/o24;", "", "G2", "()I", "E2", "onBackPressed", "login", "Landroid/content/Intent;", "actionAfterLogin", "M", "(ZLandroid/content/Intent;)V", "Lo/qr7;", "l", "Lo/qr7;", "closeSubscription", "Lcom/snaptube/plugin/extension/nonlifecycle/root/ChooseFormatFragment$b;", "m", "Lcom/snaptube/plugin/extension/nonlifecycle/root/ChooseFormatFragment$b;", "y3", "()Lcom/snaptube/plugin/extension/nonlifecycle/root/ChooseFormatFragment$b;", "S3", "(Lcom/snaptube/plugin/extension/nonlifecycle/root/ChooseFormatFragment$b;)V", "resultHandler", "n", "Lo/i14;", "M3", "isInBrowser", o.a, "z3", "()J", PubnativeInsightCrashModel.ERROR_TIMEOUT, TtmlNode.TAG_P, "Landroid/view/View;", "headLayout", "Lcom/snaptube/plugin/extension/ins/view/ChooseFormatLoadingView;", "q", "Lcom/snaptube/plugin/extension/ins/view/ChooseFormatLoadingView;", "loadingView", "Lcom/snaptube/plugin/extension/login/SiteLoginGuideView;", CampaignEx.JSON_KEY_AD_R, "Lcom/snaptube/plugin/extension/login/SiteLoginGuideView;", "siteLoginGuideView", "Landroidx/core/widget/NestedScrollView;", "s", "Landroidx/core/widget/NestedScrollView;", "nestScrollView", "Landroid/widget/TextView;", "t", "Landroid/widget/TextView;", "linkTvView", "u", "hostTvView", "Lcom/snaptube/plugin/extension/ins/view/DownloadButton;", "v", "Lcom/snaptube/plugin/extension/ins/view/DownloadButton;", "downloadBtn", "Landroid/widget/ImageView;", "w", "Landroid/widget/ImageView;", "coverIv", SnapAdConstants.KEY_X, "coverParentFl", SnapAdConstants.KEY_Y, "labelTvView", "z", "mainContent", "A", "contentLayout", "B", "flContent", "C", "layoutBottom", "D", "Ljava/lang/String;", "E", "J", "startTime", "F", "Z", "hasChooseUIFragment", "G", "hasShowLoading", "H", "startLoadingTime", "I", "networkErrorRetryCount", "Lcom/snaptube/plugin/extension/nonlifecycle/root/ChooseFormatViewModel;", "A3", "()Lcom/snaptube/plugin/extension/nonlifecycle/root/ChooseFormatViewModel;", "viewModel", "K", "isSiteLoginGuideShowed", "L", "formatFragmentTag", "Lo/ju8;", "Lo/ju8;", "skeletonCover", "Lcom/snaptube/plugin/extension/nonlifecycle/root/ChooseFormatFragment$c;", "N", "Lcom/snaptube/plugin/extension/nonlifecycle/root/ChooseFormatFragment$c;", "hideHeadRunnable", "O", "a", "b", com.snaptube.player_guide.c.a, "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nChooseFormatFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChooseFormatFragment.kt\ncom/snaptube/plugin/extension/nonlifecycle/root/ChooseFormatFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 String.kt\ncom/snaptube/ktx/text/StringKt\n*L\n1#1,726:1\n1#2:727\n283#3,2:728\n262#3,2:730\n262#3,2:732\n262#3,2:734\n262#3,2:736\n262#3,2:738\n262#3,2:740\n283#3,2:746\n283#3,2:748\n260#3:750\n13#4,2:742\n13#4,2:744\n*S KotlinDebug\n*F\n+ 1 ChooseFormatFragment.kt\ncom/snaptube/plugin/extension/nonlifecycle/root/ChooseFormatFragment\n*L\n350#1:728,2\n358#1:730,2\n400#1:732,2\n426#1:734,2\n431#1:736,2\n453#1:738,2\n467#1:740,2\n615#1:746,2\n654#1:748,2\n705#1:750\n469#1:742,2\n496#1:744,2\n*E\n"})
/* loaded from: classes3.dex */
public final class ChooseFormatFragment extends PopupFragment implements ef5, xe5 {
    public static final a O = new a(null);
    public View A;
    public View B;
    public View C;
    public String D;
    public long E;
    public boolean F;
    public boolean G;
    public long H;
    public int I;
    public boolean K;
    public ju8 M;
    public qr7 l;
    public b m;
    public View p;
    public ChooseFormatLoadingView q;
    public SiteLoginGuideView r;
    public NestedScrollView s;
    public TextView t;
    public TextView u;
    public DownloadButton v;
    public ImageView w;
    public View x;
    public TextView y;
    public View z;
    public final i14 n = kotlin.b.b(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatFragment$isInBrowser$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(ChooseFormatFragment.this.requireActivity() instanceof VideoWebViewActivity);
        }
    });

    /* renamed from: o  reason: collision with root package name */
    public final i14 f400o = kotlin.b.b(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatFragment$timeout$2
        {
            super(0);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0038, code lost:
            r0 = o.cn0.o(r6.this$0.getArguments());
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0042, code lost:
            if (r0 == null) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0044, code lost:
            r1 = (java.lang.String) kotlin.collections.CollectionsKt___CollectionsKt.b0(r0, 0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
            if (o.dd2.i(r1) == false) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0053, code lost:
            r2 = 5;
         */
        @Override // o.tu2
        @org.jetbrains.annotations.NotNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Long invoke() {
            /*
                r6 = this;
                com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatFragment r0 = com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatFragment.this
                android.os.Bundle r0 = r0.getArguments()
                r1 = 0
                if (r0 == 0) goto Le
                java.lang.String r0 = o.cn0.j(r0)
                goto Lf
            Le:
                r0 = r1
            Lf:
                r2 = 10
                if (r0 == 0) goto L64
                int r4 = r0.hashCode()
                r5 = -1907324443(0xffffffff8e5089e5, float:-2.5704373E-30)
                if (r4 == r5) goto L56
                r5 = -1796141364(0xffffffff94f10ecc, float:-2.4340618E-26)
                if (r4 == r5) goto L30
                r5 = 1583709169(0x5e657bf1, float:4.13401886E18)
                if (r4 == r5) goto L27
                goto L64
            L27:
                java.lang.String r4 = "action_send"
                boolean r0 = r0.equals(r4)
                if (r0 != 0) goto L38
                goto L64
            L30:
                java.lang.String r4 = "clip_internal"
                boolean r0 = r0.equals(r4)
                if (r0 == 0) goto L64
            L38:
                com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatFragment r0 = com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatFragment.this
                android.os.Bundle r0 = r0.getArguments()
                java.util.List r0 = o.cn0.o(r0)
                if (r0 == 0) goto L4c
                r1 = 0
                java.lang.Object r0 = kotlin.collections.CollectionsKt___CollectionsKt.b0(r0, r1)
                r1 = r0
                java.lang.String r1 = (java.lang.String) r1
            L4c:
                boolean r0 = o.dd2.i(r1)
                if (r0 == 0) goto L53
                goto L64
            L53:
                r2 = 5
                goto L64
            L56:
                java.lang.String r1 = "clip_internal_playlist"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L5f
                goto L64
            L5f:
                r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            L64:
                java.lang.Long r0 = java.lang.Long.valueOf(r2)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatFragment$timeout$2.invoke():java.lang.Long");
        }
    });
    public final i14 J = kotlin.b.b(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatFragment$viewModel$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final ChooseFormatViewModel invoke() {
            return new ChooseFormatViewModel(ChooseFormatFragment.this);
        }
    });
    public final String L = "key_format_fragment";
    public final c N = new c();

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        void a(String str);
    }

    /* loaded from: classes3.dex */
    public final class c implements Runnable {
        public boolean a;

        public c() {
        }

        public static final void b(ChooseFormatFragment chooseFormatFragment) {
            cr3.f(chooseFormatFragment, "this$0");
            CommonPopupView H2 = chooseFormatFragment.H2();
            if (H2 != null) {
                H2.u();
            }
        }

        public final void c(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            CommonPopupView H2;
            CommonPopupView H22 = ChooseFormatFragment.this.H2();
            if (H22 != null) {
                H22.setMeasureAutoScroll(true);
            }
            CommonPopupView H23 = ChooseFormatFragment.this.H2();
            if (H23 != null) {
                H23.setSmoothScrollDuration(500);
            }
            ChooseFormatFragment.this.D3();
            ChooseFormatLoadingView chooseFormatLoadingView = ChooseFormatFragment.this.q;
            if (chooseFormatLoadingView != null) {
                chooseFormatLoadingView.e(false);
            }
            if (this.a && (H2 = ChooseFormatFragment.this.H2()) != null) {
                final ChooseFormatFragment chooseFormatFragment = ChooseFormatFragment.this;
                H2.postDelayed(new Runnable() { // from class: o.on0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ChooseFormatFragment.c.b(ChooseFormatFragment.this);
                    }
                }, 500L);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static final class d implements rd5 {
        public d() {
        }

        @Override // o.rd5
        /* renamed from: a */
        public void onChanged(o54 o54Var) {
            cr3.f(o54Var, "value");
            if (o54Var instanceof o54.b) {
                if (ChooseFormatFragment.this.M3() && dd2.i(ChooseFormatFragment.this.D)) {
                    ChooseFormatFragment.this.Y3();
                } else if (!eb6.a.f(ChooseFormatFragment.this.D)) {
                    ChooseFormatFragment.this.U3((o54.b) o54Var);
                }
                wn0.l(ChooseFormatFragment.this.getArguments(), SystemClock.elapsedRealtime() - ChooseFormatFragment.this.E, ((o54.b) o54Var).b());
            } else if (o54Var instanceof o54.e) {
                if (!eb6.a.f(ChooseFormatFragment.this.D)) {
                    DownloadButton downloadButton = ChooseFormatFragment.this.v;
                    if (downloadButton != null) {
                        downloadButton.setVisibility(4);
                    }
                    ChooseFormatFragment.this.Y3();
                    wn0.l(ChooseFormatFragment.this.getArguments(), SystemClock.elapsedRealtime() - ChooseFormatFragment.this.E, "social_login_required");
                }
            } else if (o54Var instanceof o54.c) {
                ChooseFormatFragment.this.F3(true);
            } else if (!(o54Var instanceof o54.d)) {
                DownloadButton downloadButton2 = ChooseFormatFragment.this.v;
                if (downloadButton2 != null) {
                    downloadButton2.setVisibility(0);
                }
                SiteLoginGuideView siteLoginGuideView = ChooseFormatFragment.this.r;
                if (siteLoginGuideView != null) {
                    siteLoginGuideView.j();
                }
            } else if (!jb9.d(ChooseFormatFragment.this.D)) {
                DownloadButton downloadButton3 = ChooseFormatFragment.this.v;
                if (downloadButton3 != null) {
                    downloadButton3.setVisibility(0);
                }
                SiteLoginGuideView siteLoginGuideView2 = ChooseFormatFragment.this.r;
                if (siteLoginGuideView2 != null) {
                    siteLoginGuideView2.j();
                }
                ChooseFormatFragment.this.X3();
                wn0.q(ChooseFormatFragment.this.getArguments());
            } else {
                ChooseFormatFragment.G3(ChooseFormatFragment.this, false, 1, null);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static final class e implements ChooseFormatLoadingView.b {
        public e() {
        }

        @Override // com.snaptube.plugin.extension.ins.view.ChooseFormatLoadingView.b
        public void a(o54.b bVar) {
            ChooseFormatFragment.this.P3(bVar);
        }
    }

    /* loaded from: classes3.dex */
    public static final class f implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public f(vu2 vu2Var) {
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

    /* loaded from: classes3.dex */
    public static final class g implements si6 {
        public g() {
        }

        @Override // o.si6
        /* renamed from: a */
        public boolean d(Drawable drawable, Object obj, ax7 ax7Var, DataSource dataSource, boolean z) {
            ju8 ju8Var = ChooseFormatFragment.this.M;
            if (ju8Var != null) {
                ju8Var.b();
                return false;
            }
            return false;
        }

        @Override // o.si6
        public boolean c(GlideException glideException, Object obj, ax7 ax7Var, boolean z) {
            ju8 ju8Var = ChooseFormatFragment.this.M;
            if (ju8Var != null) {
                ju8Var.b();
                return false;
            }
            return false;
        }
    }

    public static /* synthetic */ void G3(ChooseFormatFragment chooseFormatFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        chooseFormatFragment.F3(z);
    }

    private final void H3() {
        rx.c g2 = RxBus.d().c(1246, 1134).g(RxBus.f);
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatFragment$initObserver$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull RxBus.d dVar) {
                cr3.f(dVar, NotificationCompat.CATEGORY_EVENT);
                int i = dVar.a;
                if (i == 1134) {
                    ChooseFormatFragment.this.u3();
                } else if (i != 1246) {
                } else {
                    ChooseFormatFragment.this.dismissAllowingStateLoss();
                }
            }
        };
        this.l = g2.s0(new w3() { // from class: o.jn0
            @Override // o.w3
            public final void call(Object obj) {
                ChooseFormatFragment.I3(vu2.this, obj);
            }
        }, new w3() { // from class: o.kn0
            @Override // o.w3
            public final void call(Object obj) {
                ChooseFormatFragment.J3((Throwable) obj);
            }
        });
    }

    public static final void I3(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void J3(Throwable th) {
        ProductionEnv.logException("RxjavaExecuteException", th);
    }

    private final void L3(View view) {
        this.A = view.findViewById(R.id.content_layout);
        this.B = view.findViewById(R.id.fl_content);
        this.z = view.findViewById(R.id.main_content);
        this.C = view.findViewById(R.id.layout_bottom);
        this.p = view.findViewById(R.id.choose_format_head_layout);
        this.q = (ChooseFormatLoadingView) view.findViewById(R.id.loading_view);
        DownloadButton downloadButton = (DownloadButton) view.findViewById(R.id.download_button);
        downloadButton.setEnabled(false);
        this.v = downloadButton;
        if (dy4.f(this.D) || gb9.j(this.D)) {
            ChooseFormatLoadingView chooseFormatLoadingView = this.q;
            if (chooseFormatLoadingView != null) {
                chooseFormatLoadingView.setTimeout(TimeUnit.SECONDS.toMillis(z3()));
            }
            ChooseFormatLoadingView chooseFormatLoadingView2 = this.q;
            if (chooseFormatLoadingView2 != null) {
                chooseFormatLoadingView2.setTimeoutCallback(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatFragment$initView$2
                    {
                        super(0);
                    }

                    @Override // o.tu2
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m126invoke();
                        return dd8.a;
                    }

                    /* renamed from: invoke  reason: collision with other method in class */
                    public final void m126invoke() {
                        ChooseFormatViewModel A3;
                        A3 = ChooseFormatFragment.this.A3();
                        A3.B().m(o54.a.c());
                    }
                });
            }
        }
        if (E3()) {
            G3(this, false, 1, null);
        } else {
            A3().S(false);
            O3();
        }
        this.E = SystemClock.elapsedRealtime();
        wn0.q(getArguments());
        this.s = (NestedScrollView) view.findViewById(R.id.scroll_view);
        CommonPopupView H2 = H2();
        if (H2 != null) {
            H2.setIgnoreMeasureTopOffset(true);
        }
        ChooseFormatLoadingView chooseFormatLoadingView3 = this.q;
        if (chooseFormatLoadingView3 != null) {
            chooseFormatLoadingView3.setOnRetryClickListener(new e());
        }
        ChooseFormatLoadingView chooseFormatLoadingView4 = this.q;
        if (chooseFormatLoadingView4 != null) {
            chooseFormatLoadingView4.setTimeoutCallback(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatFragment$initView$5
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m127invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m127invoke() {
                    ChooseFormatViewModel A3;
                    A3 = ChooseFormatFragment.this.A3();
                    A3.B().m(o54.a.c());
                }
            });
        }
        W3();
    }

    public static final void R3(NestedScrollView nestedScrollView) {
        int i;
        cr3.f(nestedScrollView, "$this_run");
        if (Config.y3()) {
            i = 33;
        } else {
            i = 130;
        }
        nestedScrollView.t(i);
    }

    public static final void V3(ChooseFormatFragment chooseFormatFragment) {
        cr3.f(chooseFormatFragment, "this$0");
        CommonPopupView H2 = chooseFormatFragment.H2();
        if (H2 != null) {
            H2.setMeasureSmoothScroll(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X3() {
        this.G = true;
        this.H = System.currentTimeMillis();
        ChooseFormatLoadingView chooseFormatLoadingView = this.q;
        if (chooseFormatLoadingView != null) {
            chooseFormatLoadingView.i(true);
        }
    }

    public static final void x3(ChooseFormatFragment chooseFormatFragment, boolean z) {
        cr3.f(chooseFormatFragment, "this$0");
        DownloadButton downloadButton = chooseFormatFragment.v;
        if (downloadButton != null) {
            downloadButton.setEnabled(z);
        }
        CommonPopupView H2 = chooseFormatFragment.H2();
        if (H2 != null) {
            H2.setSmoothScrollDuration(0);
        }
    }

    public final ChooseFormatViewModel A3() {
        return (ChooseFormatViewModel) this.J.getValue();
    }

    @Override // com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment
    public o24 B2() {
        return A3();
    }

    public final void B3(VideoInfo videoInfo) {
        boolean z;
        Z3(videoInfo);
        xp2 xp2Var = xp2.a;
        List<Format> formats = videoInfo.getFormats();
        cr3.e(formats, "videoInfo.formats");
        boolean p = xp2Var.p(formats);
        boolean c2 = yn0.a.c(videoInfo);
        boolean z2 = true;
        if (p && videoInfo.getFormatsCount() > 9) {
            z = true;
        } else {
            z = false;
        }
        boolean s3 = s3();
        if (s3) {
            w3();
        }
        if (C3() && c2) {
            if (s3 && !z) {
                CommonPopupView H2 = H2();
                if (H2 != null) {
                    H2.setMeasureAutoScroll(false);
                }
                c cVar = this.N;
                if (videoInfo.getFormatsCount() <= 12) {
                    z2 = false;
                }
                cVar.c(z2);
                CommonPopupView H22 = H2();
                if (H22 != null) {
                    H22.postDelayed(this.N, 100L);
                    return;
                }
                return;
            }
            D3();
        }
    }

    public final boolean C3() {
        if (!A3().I() && !M3()) {
            return false;
        }
        return true;
    }

    public final void D3() {
        ju8 ju8Var = this.M;
        if (ju8Var != null) {
            ju8Var.b();
        }
        TextView textView = this.u;
        if (textView != null) {
            ViewExtKt.g(textView, false);
        }
        TextView textView2 = this.t;
        if (textView2 != null) {
            ViewExtKt.g(textView2, false);
        }
        View view = this.x;
        if (view != null) {
            ViewExtKt.g(view, false);
        }
    }

    @Override // com.snaptube.plugin.extension.chooseformat.view.PopupFragment
    public boolean E2() {
        return false;
    }

    public final boolean E3() {
        if (!jb9.d(this.D) && !eb6.a.f(this.D)) {
            return false;
        }
        return true;
    }

    public final void F3(boolean z) {
        ChooseFormatLoadingView chooseFormatLoadingView = this.q;
        if (chooseFormatLoadingView != null) {
            chooseFormatLoadingView.e(z);
        }
        View view = this.z;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    @Override // com.snaptube.plugin.extension.chooseformat.view.PopupFragment
    public int G2() {
        return R.layout.choose_format_new;
    }

    @Override // com.snaptube.plugin.extension.chooseformat.view.PopupFragment
    public CommonPopupView K2() {
        CommonPopupView K2 = super.K2();
        if (K2 != null) {
            K2.setIsContentViewNeedBackground(false);
        }
        cr3.e(K2, "popupView");
        return K2;
    }

    public final void K3() {
        A3().G().i(getViewLifecycleOwner(), new f(new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatFragment$initVideoInfo$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((VideoInfo) obj);
                return dd8.a;
            }

            public final void invoke(@Nullable VideoInfo videoInfo) {
                boolean z;
                List<Format> formats;
                z = ChooseFormatFragment.this.F;
                if (!z && videoInfo != null && (formats = videoInfo.getFormats()) != null && (!formats.isEmpty())) {
                    ChooseFormatFragment.this.F = true;
                    ChooseFormatFragment.this.B3(videoInfo);
                }
                ChooseFormatFragment.this.a4(videoInfo);
            }
        }));
        A3().B().i(getViewLifecycleOwner(), new d());
    }

    @Override // o.xe5
    public void M(boolean z, Intent intent) {
        if (!PhoenixApplication.B().b().r().d()) {
            return;
        }
        A3().P();
        DownloadButton downloadButton = this.v;
        if (downloadButton != null) {
            downloadButton.setVisibility(0);
        }
    }

    public final boolean M3() {
        return ((Boolean) this.n.getValue()).booleanValue();
    }

    public final void N3(String str) {
        cb2.a.e(false);
        Context y = PhoenixApplication.y();
        Bundle arguments = getArguments();
        NavigationManager.c1(y, str, str, true, false, (arguments == null || (r0 = cn0.j(arguments)) == null) ? "intent" : "intent", false);
        C2(true);
    }

    public final void O3() {
        ig8.a.a().i(getViewLifecycleOwner(), new f(new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatFragment$observeUrlRedirect$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Pair) obj);
                return dd8.a;
            }

            public final void invoke(Pair<String, String> pair) {
                ChooseFormatViewModel A3;
                ChooseFormatViewModel A32;
                A3 = ChooseFormatFragment.this.A3();
                if (cr3.a(A3.B().f(), o54.d.b) && cr3.a(ChooseFormatFragment.this.D, pair.getFirst()) && (!wq7.A(pair.getSecond())) && eb6.a.f(pair.getSecond())) {
                    A32 = ChooseFormatFragment.this.A3();
                    A32.U(pair.getSecond());
                }
            }
        }));
    }

    public final void P3(o54.b bVar) {
        String str;
        Integer num;
        Bundle arguments = getArguments();
        if (bVar != null) {
            str = bVar.b();
        } else {
            str = null;
        }
        wn0.m(arguments, str);
        if (getActivity() != null && M3() && dy4.h(this.D)) {
            this.I = 0;
            RxBus.d().f(1271);
            ChooseFormatViewModel.T(A3(), false, 1, null);
            W3();
            return;
        }
        if (!M3() && this.I < 1) {
            if (bVar != null) {
                num = Integer.valueOf(bVar.a());
            } else {
                num = null;
            }
            if (gb2.j(num) || (bVar != null && bVar.c())) {
                this.I++;
                ChooseFormatViewModel.T(A3(), false, 1, null);
                W3();
                A3().P();
                return;
            }
        }
        this.I = 0;
        N3(this.D);
    }

    public final void Q3() {
        final NestedScrollView nestedScrollView = this.s;
        if (nestedScrollView != null) {
            nestedScrollView.post(new Runnable() { // from class: o.ln0
                @Override // java.lang.Runnable
                public final void run() {
                    ChooseFormatFragment.R3(NestedScrollView.this);
                }
            });
        }
    }

    public final void S3(b bVar) {
        this.m = bVar;
    }

    public final void T3(View view, VideoInfo videoInfo) {
        if (M3() && videoInfo.getFormatsCount() > 3) {
            view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    public final void U3(o54.b bVar) {
        SiteLoginGuideView siteLoginGuideView = this.r;
        if (siteLoginGuideView != null) {
            siteLoginGuideView.j();
        }
        DownloadButton downloadButton = this.v;
        if (downloadButton != null) {
            downloadButton.setVisibility(4);
        }
        if (M3() && bVar != null && bVar.c()) {
            ChooseFormatLoadingView chooseFormatLoadingView = this.q;
            if (chooseFormatLoadingView != null) {
                chooseFormatLoadingView.k();
            }
            ChooseFormatLoadingView chooseFormatLoadingView2 = this.q;
            if (chooseFormatLoadingView2 != null) {
                chooseFormatLoadingView2.o(bVar);
            }
        } else {
            ChooseFormatLoadingView chooseFormatLoadingView3 = this.q;
            if (chooseFormatLoadingView3 != null) {
                chooseFormatLoadingView3.g(bVar);
            }
        }
        View view = this.z;
        if (view != null) {
            view.setVisibility(8);
        }
        CommonPopupView H2 = H2();
        if (H2 != null) {
            H2.setMeasureSmoothScroll(false);
        }
        D3();
        CommonPopupView H22 = H2();
        if (H22 != null) {
            H22.post(new Runnable() { // from class: o.nn0
                @Override // java.lang.Runnable
                public final void run() {
                    ChooseFormatFragment.V3(ChooseFormatFragment.this);
                }
            });
        }
    }

    public final void W3() {
        TextView textView;
        TextView textView2;
        TextView textView3;
        ImageView imageView;
        View view;
        View view2;
        String o2;
        String str;
        View view3 = this.p;
        ImageView imageView2 = null;
        if (view3 != null) {
            textView = (TextView) view3.findViewById(R.id.tv_download_as_label);
        } else {
            textView = null;
        }
        this.y = textView;
        if (C3()) {
            View view4 = this.p;
            if (view4 != null) {
                textView2 = (TextView) view4.findViewById(R.id.tv_link);
            } else {
                textView2 = null;
            }
            this.t = textView2;
            if (textView2 != null) {
                textView2.setVisibility(0);
                textView2.setText(this.D);
            }
            View view5 = this.p;
            if (view5 != null) {
                textView3 = (TextView) view5.findViewById(R.id.tv_host);
            } else {
                textView3 = null;
            }
            if (!(textView3 instanceof TextView)) {
                textView3 = null;
            }
            this.u = textView3;
            if (textView3 != null) {
                textView3.setVisibility(0);
                try {
                    str = aj8.a(this.D);
                } catch (URISyntaxException unused) {
                    str = this.D;
                }
                textView3.setText(str);
            }
            yd7.a aVar = yd7.a;
            String str2 = this.D;
            if (str2 == null) {
                str2 = "";
            }
            int b2 = aVar.b(str2);
            View view6 = this.p;
            if (view6 != null) {
                imageView = (ImageView) view6.findViewById(R.id.iv_cover);
            } else {
                imageView = null;
            }
            this.w = imageView;
            View view7 = this.p;
            if (view7 != null) {
                view = view7.findViewById(R.id.fl_cover);
            } else {
                view = null;
            }
            this.x = view;
            ImageView imageView3 = this.w;
            if (imageView3 != null) {
                imageView3.setImageResource(b2);
            }
            View view8 = this.p;
            if (view8 != null) {
                view2 = view8.findViewById(R.id.head_cover_skeleton_view);
            } else {
                view2 = null;
            }
            View view9 = this.x;
            if (view9 != null) {
                ViewExtKt.g(view9, true);
            }
            ju8 ju8Var = this.M;
            if (ju8Var == null) {
                this.M = aVar.d(view2, R.layout.layout_skeleton_cover);
            } else if (ju8Var != null) {
                ju8Var.a();
            }
            View view10 = this.x;
            if (view10 != null) {
                imageView2 = (ImageView) view10.findViewById(R.id.skeleton_iv_cover);
            }
            if (imageView2 != null) {
                ViewExtKt.g(imageView2, true);
            }
            if (imageView2 != null) {
                imageView2.setImageResource(b2);
            }
            TextView textView4 = this.y;
            if (textView4 != null) {
                textView4.setVisibility(0);
                if (M3()) {
                    o2 = getString(R.string.download);
                } else {
                    o2 = xp2.a.o(this.D);
                }
                textView4.setText(o2);
            }
        }
    }

    public final void Y3() {
        if (!this.K && !id7.a.e(this.D)) {
            v3();
            String c2 = id7.c(this.D);
            if (c2 != null) {
                this.K = true;
                ChooseFormatLoadingView chooseFormatLoadingView = this.q;
                if (chooseFormatLoadingView != null) {
                    chooseFormatLoadingView.d();
                }
                NestedScrollView nestedScrollView = this.s;
                if (nestedScrollView != null) {
                    nestedScrollView.setAlpha(0.0f);
                }
                View view = this.C;
                if (view != null) {
                    view.setAlpha(0.0f);
                }
                SiteLoginGuideView siteLoginGuideView = this.r;
                if (siteLoginGuideView != null) {
                    siteLoginGuideView.p(c2, new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatFragment$showSiteLoginGuideView$1$1

                        /* loaded from: classes3.dex */
                        public static final class a extends wa7 {
                            public final /* synthetic */ ChooseFormatFragment a;

                            /* renamed from: com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatFragment$showSiteLoginGuideView$1$1$a$a  reason: collision with other inner class name */
                            /* loaded from: classes3.dex */
                            public static final class RunnableC0395a implements Runnable {
                                public final /* synthetic */ ChooseFormatFragment a;

                                public RunnableC0395a(ChooseFormatFragment chooseFormatFragment) {
                                    this.a = chooseFormatFragment;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    NestedScrollView nestedScrollView;
                                    View view;
                                    ViewPropertyAnimator animate;
                                    ViewPropertyAnimator animate2;
                                    nestedScrollView = this.a.s;
                                    if (nestedScrollView != null && (animate2 = nestedScrollView.animate()) != null) {
                                        animate2.alpha(1.0f);
                                    }
                                    view = this.a.C;
                                    if (view != null && (animate = view.animate()) != null) {
                                        animate.alpha(1.0f);
                                    }
                                }
                            }

                            public a(ChooseFormatFragment chooseFormatFragment) {
                                this.a = chooseFormatFragment;
                            }

                            @Override // o.wa7, android.animation.Animator.AnimatorListener
                            public void onAnimationEnd(Animator animator) {
                                NestedScrollView nestedScrollView;
                                ChooseFormatViewModel A3;
                                cr3.f(animator, "animation");
                                SiteLoginGuideView siteLoginGuideView = this.a.r;
                                if (siteLoginGuideView != null) {
                                    siteLoginGuideView.j();
                                }
                                nestedScrollView = this.a.s;
                                if (nestedScrollView != null) {
                                    nestedScrollView.postDelayed(new RunnableC0395a(this.a), 300L);
                                }
                                DownloadButton downloadButton = this.a.v;
                                if (downloadButton != null) {
                                    downloadButton.setVisibility(0);
                                }
                                ChooseFormatFragment.b y3 = this.a.y3();
                                if (y3 != null) {
                                    y3.a(this.a.D);
                                }
                                ChooseFormatLoadingView chooseFormatLoadingView = this.a.q;
                                if (chooseFormatLoadingView != null) {
                                    chooseFormatLoadingView.m();
                                }
                                A3 = this.a.A3();
                                A3.P();
                            }
                        }

                        {
                            super(0);
                        }

                        @Override // o.tu2
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m128invoke();
                            return dd8.a;
                        }

                        /* renamed from: invoke  reason: collision with other method in class */
                        public final void m128invoke() {
                            View view2;
                            id7 id7Var = id7.a;
                            view2 = ChooseFormatFragment.this.B;
                            id7Var.d(view2, ChooseFormatFragment.this.r, new a(ChooseFormatFragment.this));
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        U3(o54.a.b());
    }

    public final void Z3(VideoInfo videoInfo) {
        MultiContentUIFragment multiContentUIFragment;
        boolean z;
        MediaTypeFormatFragment mediaTypeFormatFragment;
        Bundle bundle;
        try {
            Fragment findFragmentByTag = getChildFragmentManager().findFragmentByTag(this.L);
            if (findFragmentByTag != null) {
                FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
                beginTransaction.remove(findFragmentByTag);
                beginTransaction.commit();
            }
            FragmentTransaction beginTransaction2 = getChildFragmentManager().beginTransaction();
            ChooseFormatStyle a2 = yn0.a.a(videoInfo);
            if (a2 == ChooseFormatStyle.MEDIA_TYPE) {
                MediaTypeFormatFragment mediaTypeFormatFragment2 = new MediaTypeFormatFragment();
                z = mediaTypeFormatFragment2.P2(videoInfo);
                mediaTypeFormatFragment = mediaTypeFormatFragment2;
            } else {
                if (a2 == ChooseFormatStyle.MULTISELECT) {
                    View view = getView();
                    if (view != null) {
                        cr3.e(view, "it");
                        T3(view, videoInfo);
                    }
                    multiContentUIFragment = new MultiContentUIFragment();
                } else if (a2 == ChooseFormatStyle.YOUTUBE) {
                    TextView textView = this.y;
                    if (textView != null) {
                        textView.setText(getString(R.string.download_as));
                    }
                    multiContentUIFragment = new YoutubeContentUIFragment();
                } else {
                    multiContentUIFragment = new SingleContentUIFragment();
                }
                z = true;
                mediaTypeFormatFragment = multiContentUIFragment;
            }
            Bundle arguments = getArguments();
            if (arguments != null) {
                cr3.e(arguments, "arguments");
                bundle = t3(arguments, SystemClock.elapsedRealtime() - this.E);
            } else {
                bundle = null;
            }
            mediaTypeFormatFragment.setArguments(bundle);
            dd8 dd8Var = dd8.a;
            beginTransaction2.add(R.id.main_content, mediaTypeFormatFragment, this.L);
            beginTransaction2.commit();
            DownloadButton downloadButton = this.v;
            if (downloadButton != null) {
                downloadButton.setEnabled(z);
            }
            DownloadButton downloadButton2 = this.v;
            if (downloadButton2 != null) {
                downloadButton2.setVisibility(0);
            }
        } catch (Throwable unused) {
        }
    }

    public final void a4(VideoInfo videoInfo) {
        TextView textView;
        if (C3() && videoInfo != null) {
            if (yn0.a.c(videoInfo)) {
                ImageView imageView = this.w;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                String b2 = h28.b(videoInfo);
                if (b2 != null && b2.length() != 0) {
                    ImageView imageView2 = this.w;
                    yd7.a aVar = yd7.a;
                    String str = this.D;
                    if (str == null) {
                        str = "";
                    }
                    kj3.k(imageView2, b2, xi6.C0(aVar.b(str)), yw1.j(), new g());
                }
            }
            String title = videoInfo.getTitle();
            if (title != null) {
                cr3.e(title, "title");
                if (title.length() != 0 && (textView = this.t) != null) {
                    textView.setText(q99.P(title));
                }
            }
        }
    }

    @Override // o.ef5
    public boolean onBackPressed() {
        return F2();
    }

    @Override // com.snaptube.plugin.extension.chooseformat.view.PopupFragment, com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        StartDownloadAdViewModel.z(getArguments(), "choose_format");
        cb2.a.e(true);
        H3();
        RxBus.d().g(1194, Boolean.FALSE);
    }

    @Override // com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        cb2.a.e(false);
        CommonPopupView H2 = H2();
        if (H2 != null) {
            H2.removeCallbacks(this.N);
        }
        super.onDestroy();
    }

    @Override // com.snaptube.plugin.extension.chooseformat.view.PopupFragment, com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        RxBus d2 = RxBus.d();
        Bundle bundle = new Bundle();
        bundle.putString("url", this.D);
        bundle.putBoolean("from_copy_link", A3().I());
        dd8 dd8Var = dd8.a;
        d2.g(1193, bundle);
        qr7 qr7Var = this.l;
        if (qr7Var != null) {
            um6.a(qr7Var);
        }
        cb2.a.f();
        id7.a.a();
        super.onDestroyView();
    }

    @Override // com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Q3();
    }

    @Override // com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        String str;
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        List o2 = cn0.o(getArguments());
        if (o2 != null) {
            str = (String) CollectionsKt___CollectionsKt.b0(o2, 0);
        } else {
            str = null;
        }
        this.D = str;
        L3(view);
        K3();
        Boolean b2 = cn0.b(getArguments());
        if (b2 != null) {
            N2(b2.booleanValue());
        }
        if (cr3.a("music_background_playlist", cn0.j(getArguments()))) {
            H2().setMaskBackground(new ColorDrawable(ContextCompat.getColor(view.getContext(), R.color.transparent)));
        }
    }

    public final boolean s3() {
        long currentTimeMillis = System.currentTimeMillis() - this.H;
        if (this.G && currentTimeMillis > 150) {
            return true;
        }
        return false;
    }

    public final Bundle t3(Bundle bundle, long j) {
        Bundle bundle2 = new Bundle(bundle);
        xh4.a(cn0.k(bundle2), IntentUtil.DURATION, Long.valueOf(j));
        return bundle2;
    }

    public final void u3() {
        String str;
        if (!FragmentKt.d(this)) {
            return;
        }
        ImageView imageView = this.w;
        if (imageView != null && imageView.getVisibility() == 0 && A3().I()) {
            Pair I = ViewAnimatorHelper.I(getActivity());
            VideoInfo videoInfo = (VideoInfo) A3().G().f();
            if (videoInfo != null) {
                str = h28.b(videoInfo);
            } else {
                str = null;
            }
            String str2 = str;
            Bitmap c2 = ev8.c(this.w);
            if (I.getSecond() != null && (c2 != null || (str2 != null && str2.length() != 0))) {
                ImageView imageView2 = this.w;
                cr3.c(imageView2);
                Object second = I.getSecond();
                cr3.c(second);
                ViewAnimatorHelper.v((Activity) I.getFirst(), imageView2, (View) second, str2, c2, new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatFragment$doDownloadAnimationIfCopyLink$1
                    /* renamed from: invoke  reason: collision with other method in class */
                    public final void m125invoke() {
                    }

                    @Override // o.tu2
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m125invoke();
                        return dd8.a;
                    }
                });
                M2();
                return;
            }
            A3().v();
            return;
        }
        A3().v();
    }

    public final void v3() {
        SiteLoginGuideView siteLoginGuideView;
        ViewStub viewStub;
        if (this.r == null) {
            View view = getView();
            if (view != null && (viewStub = (ViewStub) view.findViewById(R.id.vs_site_login_guide)) != null) {
                viewStub.inflate();
            }
            View view2 = getView();
            if (view2 != null) {
                siteLoginGuideView = (SiteLoginGuideView) view2.findViewById(R.id.site_login_guide_view);
            } else {
                siteLoginGuideView = null;
            }
            this.r = siteLoginGuideView;
            if (siteLoginGuideView != null) {
                siteLoginGuideView.setMinimumHeight(((int) (ib8.c(getContext()) * 0.85f)) + kb8.a(getContext(), 48));
            }
        }
    }

    public final void w3() {
        final boolean z;
        DownloadButton downloadButton = this.v;
        if (downloadButton != null) {
            z = downloadButton.isEnabled();
        } else {
            z = false;
        }
        DownloadButton downloadButton2 = this.v;
        if (downloadButton2 != null) {
            downloadButton2.setEnabled(false);
        }
        CommonPopupView H2 = H2();
        if (H2 != null) {
            H2.setSmoothScrollDuration(700);
        }
        View view = this.z;
        if (view != null) {
            view.setAlpha(0.0f);
        }
        ViewAnimator.i(this.z).d(getViewLifecycleOwner()).b(0.0f, 1.0f).f(500L).s(250L).m(new ij() { // from class: o.mn0
            @Override // o.ij
            public final void onStop() {
                ChooseFormatFragment.x3(ChooseFormatFragment.this, z);
            }
        }).r();
    }

    public final b y3() {
        return this.m;
    }

    public final long z3() {
        return ((Number) this.f400o.getValue()).longValue();
    }
}
