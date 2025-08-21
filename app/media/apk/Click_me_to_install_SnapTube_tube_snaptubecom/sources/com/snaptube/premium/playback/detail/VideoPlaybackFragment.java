package com.snaptube.premium.playback.detail;

import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.activity.result.ActivityResult;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.n;
import androidx.navigation.NavController;
import com.google.android.material.appbar.AppBarLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.base.BaseFragment;
import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.dataadapter.model.Button;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.exoplayer.impl.BasePlayerView;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.exoplayer.impl.a;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.mixed_list.fragment.MixedListFragment;
import com.snaptube.mixed_list.imageload.ImageLoaderWrapper;
import com.snaptube.mixed_list.view.FABBatchDownload;
import com.snaptube.permission.PermissionHelper;
import com.snaptube.permission.a;
import com.snaptube.player.OnlineMediaQueueManager;
import com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatFragment;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.StartDownloadAdViewModel;
import com.snaptube.plugin.extension.nonlifecycle.youtubemode.StartDownloadEvent;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.ExploreActivity;
import com.snaptube.premium.activity.VideoPlaybackActivity;
import com.snaptube.premium.activity.VideoPlaybackActivityTransTheme;
import com.snaptube.premium.activity.YtbPlaylistFragment;
import com.snaptube.premium.activity.YtbVideoDetailsFragment;
import com.snaptube.premium.ads.b;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.batch_download.BatchVideoSelectManager;
import com.snaptube.premium.batch_download.a;
import com.snaptube.premium.behavior.FloatingVideoBehavior;
import com.snaptube.premium.comment.fragment.InputReplyBottomFragment;
import com.snaptube.premium.comment.fragment.RepliesBottomFragment;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.controller.DialogHelper;
import com.snaptube.premium.fragment.youtube.popup.YtLoginPopFragment;
import com.snaptube.premium.log.video.VideoTracker;
import com.snaptube.premium.minibar.MiniBarReportUtilsKt;
import com.snaptube.premium.playback.OnlineVideoPlaybackHelper;
import com.snaptube.premium.playback.detail.VideoPlaybackController;
import com.snaptube.premium.playback.detail.VideoPlaybackFragment;
import com.snaptube.premium.playback.detail.VideoPlaybackFragment$fragmentLifecycleCallback$2;
import com.snaptube.premium.playback.history.VideoHistoryStackManager;
import com.snaptube.premium.service.PlayerService;
import com.snaptube.premium.service.playback.PlayerType;
import com.snaptube.premium.share.SharePopupFragment;
import com.snaptube.premium.user.viewmodel.YtbUserAccountViewModel;
import com.snaptube.premium.utils.RecommendVideoDistinctManager;
import com.snaptube.premium.utils.WindowPlayUtils;
import com.snaptube.premium.viewmodel.UiDarkConfig;
import com.snaptube.premium.views.CommonPopupView;
import com.snaptube.premium.views.playback.NestRecyclerViewFrameLayout;
import com.snaptube.premium.views.viewanimator.VideoFrameFlyInAnimator;
import com.snaptube.premium.youtube.YtbLoginStatusHelper;
import com.snaptube.premium.youtube.YtbVideoAboutFragment;
import com.snaptube.premium.youtube.b;
import com.snaptube.util.ProductionEnv;
import com.snaptube.util.ViewExtKt;
import com.trello.rxlifecycle.android.FragmentEvent;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import o.bt2;
import o.cr3;
import o.d28;
import o.dd8;
import o.dl1;
import o.dq3;
import o.e08;
import o.ef5;
import o.eg3;
import o.el1;
import o.f70;
import o.fb1;
import o.fr2;
import o.g6;
import o.gb9;
import o.gu4;
import o.he3;
import o.hl1;
import o.i14;
import o.ib7;
import o.ib8;
import o.ih3;
import o.io7;
import o.it3;
import o.iu2;
import o.j24;
import o.jw5;
import o.k24;
import o.k93;
import o.lh3;
import o.mt8;
import o.mv2;
import o.n6;
import o.n90;
import o.nf1;
import o.nt8;
import o.og8;
import o.pe3;
import o.pn0;
import o.q18;
import o.q48;
import o.qd;
import o.qf7;
import o.qr7;
import o.r6;
import o.rd5;
import o.ri0;
import o.s93;
import o.sh5;
import o.t6;
import o.tb;
import o.tm8;
import o.tu2;
import o.tv0;
import o.uc3;
import o.uu0;
import o.uv0;
import o.uv2;
import o.vb;
import o.vc3;
import o.ve6;
import o.vu2;
import o.vv7;
import o.w3;
import o.wc3;
import o.wd;
import o.wk5;
import o.y93;
import o.yv6;
import o.zd3;
import o.zn8;
import o.zr7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000Æ\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r*\u0004à\u0002ç\u0002\u0018\u0000 \u0098\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\r2\u00020\u000e:\u0006\u0092\u0001ü\u0002ý\u0002B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0010J\u000f\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0010J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001f\u0010\u0010J\u000f\u0010 \u001a\u00020\u0011H\u0002¢\u0006\u0004\b \u0010\u0010J\u000f\u0010!\u001a\u00020\u0011H\u0002¢\u0006\u0004\b!\u0010\u0010J\u000f\u0010\"\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\"\u0010\u0010J\u000f\u0010#\u001a\u00020\u0011H\u0002¢\u0006\u0004\b#\u0010\u0010J\u000f\u0010$\u001a\u00020\u0011H\u0002¢\u0006\u0004\b$\u0010\u0010J\u001f\u0010(\u001a\u00020\u00112\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020\u00112\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%H\u0002¢\u0006\u0004\b*\u0010)J\u000f\u0010+\u001a\u00020\u0011H\u0002¢\u0006\u0004\b+\u0010\u0010J\u0011\u0010,\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0011H\u0002¢\u0006\u0004\b.\u0010\u0010J\u0017\u0010/\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0011H\u0002¢\u0006\u0004\b1\u0010\u0010J\u000f\u00102\u001a\u00020\u0011H\u0002¢\u0006\u0004\b2\u0010\u0010J\u000f\u00103\u001a\u00020\u0011H\u0002¢\u0006\u0004\b3\u0010\u0010J\u000f\u00104\u001a\u00020\u0011H\u0002¢\u0006\u0004\b4\u0010\u0010J\u0017\u00105\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b5\u00100J\u0017\u00106\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b6\u00100J\u000f\u00107\u001a\u00020\u0011H\u0002¢\u0006\u0004\b7\u0010\u0010J\u000f\u00109\u001a\u000208H\u0002¢\u0006\u0004\b9\u0010:J\u001f\u0010;\u001a\u00020\u00112\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%H\u0002¢\u0006\u0004\b;\u0010)J\u0017\u0010<\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b<\u00100J\u000f\u0010=\u001a\u00020\u0011H\u0002¢\u0006\u0004\b=\u0010\u0010J\u0019\u0010?\u001a\u00020\u001a2\b\u0010>\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b?\u0010@J\u0019\u0010B\u001a\u0004\u0018\u00010A2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\bB\u0010CJ\u0019\u0010F\u001a\u00020\u00112\b\u0010E\u001a\u0004\u0018\u00010DH\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\u00112\u0006\u0010H\u001a\u000208H\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0011H\u0002¢\u0006\u0004\bK\u0010\u0010J\u0017\u0010M\u001a\u00020\u00112\u0006\u0010L\u001a\u000208H\u0002¢\u0006\u0004\bM\u0010JJ\u0017\u0010N\u001a\u00020\u00112\u0006\u0010L\u001a\u000208H\u0002¢\u0006\u0004\bN\u0010JJ\u000f\u0010O\u001a\u00020\u0011H\u0002¢\u0006\u0004\bO\u0010\u0010J\u000f\u0010P\u001a\u00020\u0011H\u0002¢\u0006\u0004\bP\u0010\u0010J\u000f\u0010Q\u001a\u00020\u0011H\u0002¢\u0006\u0004\bQ\u0010\u0010J\u000f\u0010R\u001a\u00020\u0011H\u0002¢\u0006\u0004\bR\u0010\u0010J\u000f\u0010S\u001a\u00020\u0011H\u0002¢\u0006\u0004\bS\u0010\u0010J\u000f\u0010T\u001a\u00020\u0011H\u0002¢\u0006\u0004\bT\u0010\u0010J\u000f\u0010U\u001a\u00020\u0011H\u0002¢\u0006\u0004\bU\u0010\u0010J\u000f\u0010V\u001a\u00020\u0011H\u0002¢\u0006\u0004\bV\u0010\u0010J\u0017\u0010X\u001a\u00020\u00112\u0006\u0010W\u001a\u000208H\u0002¢\u0006\u0004\bX\u0010JJc\u0010b\u001a\u00020\u00112\b\u0010Y\u001a\u0004\u0018\u00010\u001a2\b\u0010Z\u001a\u0004\u0018\u00010\u001a2\b\u0010[\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\\\u001a\u00020\u001a2\b\u0010]\u001a\u0004\u0018\u00010\u001a2\b\u0010^\u001a\u0004\u0018\u00010\u001a2\b\u0010_\u001a\u0004\u0018\u00010\u001a2\u0006\u0010`\u001a\u0002082\u0006\u0010a\u001a\u000208H\u0002¢\u0006\u0004\bb\u0010cJ\u000f\u0010d\u001a\u00020\u0011H\u0002¢\u0006\u0004\bd\u0010\u0010J\u000f\u0010e\u001a\u00020\u0011H\u0002¢\u0006\u0004\be\u0010\u0010J\u0017\u0010h\u001a\u00020\u00112\u0006\u0010g\u001a\u00020fH\u0002¢\u0006\u0004\bh\u0010iJ!\u0010m\u001a\u00020l2\b\u0010j\u001a\u0004\u0018\u00010D2\u0006\u0010k\u001a\u000208H\u0002¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u000208H\u0002¢\u0006\u0004\bo\u0010:J\u000f\u0010p\u001a\u00020\u0011H\u0002¢\u0006\u0004\bp\u0010\u0010J\u0011\u0010q\u001a\u0004\u0018\u00010AH\u0002¢\u0006\u0004\bq\u0010rJ\u0017\u0010t\u001a\u00020\u00112\u0006\u0010s\u001a\u000208H\u0002¢\u0006\u0004\bt\u0010JJ\u0019\u0010w\u001a\u00020\u00112\b\u0010v\u001a\u0004\u0018\u00010uH\u0016¢\u0006\u0004\bw\u0010xJ+\u0010~\u001a\u00020}2\u0006\u0010z\u001a\u00020y2\b\u0010|\u001a\u0004\u0018\u00010{2\b\u0010v\u001a\u0004\u0018\u00010uH\u0016¢\u0006\u0004\b~\u0010\u007fJ\u0015\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u0001H\u0016¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J%\u0010\u0084\u0001\u001a\u00020\u00112\u0007\u0010\u0083\u0001\u001a\u00020}2\b\u0010v\u001a\u0004\u0018\u00010uH\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001a\u0010\u0087\u0001\u001a\u00020\u00112\u0007\u0010\u0086\u0001\u001a\u000208H\u0016¢\u0006\u0005\b\u0087\u0001\u0010JJ\u0012\u0010\u0088\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u001c\u0010\u008c\u0001\u001a\u00020\u00112\b\u0010\u008b\u0001\u001a\u00030\u008a\u0001H\u0016¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0012\u0010\u008e\u0001\u001a\u00020%H\u0016¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u001b\u0010\u0090\u0001\u001a\u00020\u00112\u0007\u0010\u0083\u0001\u001a\u00020}H\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J!\u0010\u0092\u0001\u001a\u00020\u00112\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%H\u0016¢\u0006\u0005\b\u0092\u0001\u0010)J\u0011\u0010\u0093\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b\u0093\u0001\u0010\u0010J\u0019\u0010\u0094\u0001\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0005\b\u0094\u0001\u00100J!\u0010\u0095\u0001\u001a\u00020\u00112\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%H\u0016¢\u0006\u0005\b\u0095\u0001\u0010)J\u0019\u0010\u0096\u0001\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0005\b\u0096\u0001\u00100J\u001a\u0010\u0098\u0001\u001a\u00020\u00112\u0007\u0010\u0097\u0001\u001a\u000208H\u0016¢\u0006\u0005\b\u0098\u0001\u0010JJ\u0011\u0010\u0099\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b\u0099\u0001\u0010\u0010J\u001c\u0010\u009c\u0001\u001a\u0002082\b\u0010\u009b\u0001\u001a\u00030\u009a\u0001H\u0016¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u0011\u0010\u009e\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b\u009e\u0001\u0010\u0010J\u0011\u0010\u009f\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b\u009f\u0001\u0010\u0010J\u0011\u0010 \u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b \u0001\u0010\u0010J\u0011\u0010¡\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b¡\u0001\u0010\u0010J\u0011\u0010¢\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b¢\u0001\u0010\u0010J\u0011\u0010£\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b£\u0001\u0010\u0010J\u0011\u0010¤\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b¤\u0001\u0010\u0010J\u000f\u0010¥\u0001\u001a\u00020\u001a¢\u0006\u0005\b¥\u0001\u0010-J&\u0010¦\u0001\u001a\u00020\u00112\b\b\u0002\u0010`\u001a\u0002082\b\b\u0002\u0010a\u001a\u000208H\u0007¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u001c\u0010ª\u0001\u001a\u00020\u00112\b\u0010©\u0001\u001a\u00030¨\u0001H\u0016¢\u0006\u0006\bª\u0001\u0010«\u0001J&\u0010¬\u0001\u001a\u00020\u00112\u0006\u0010W\u001a\u0002082\n\u0010©\u0001\u001a\u0005\u0018\u00010¨\u0001H\u0007¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u0011\u0010®\u0001\u001a\u000208H\u0016¢\u0006\u0005\b®\u0001\u0010:J\u0014\u0010¯\u0001\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u0015\u0010²\u0001\u001a\u0005\u0018\u00010±\u0001H\u0016¢\u0006\u0006\b²\u0001\u0010³\u0001J.\u0010¶\u0001\u001a\u0002082\b\u0010µ\u0001\u001a\u00030´\u00012\b\u0010j\u001a\u0004\u0018\u00010D2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0006\b¶\u0001\u0010·\u0001J\u0015\u0010¹\u0001\u001a\u0005\u0018\u00010¸\u0001H\u0016¢\u0006\u0006\b¹\u0001\u0010º\u0001J\u0011\u0010»\u0001\u001a\u000208H\u0016¢\u0006\u0005\b»\u0001\u0010:J\u0011\u0010¼\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b¼\u0001\u0010\u0010J\u0011\u0010½\u0001\u001a\u000208H\u0016¢\u0006\u0005\b½\u0001\u0010:J\u0011\u0010¾\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b¾\u0001\u0010\u0010J\u0011\u0010¿\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b¿\u0001\u0010\u0010J\u0011\u0010À\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\bÀ\u0001\u0010\u0010J\u0011\u0010Á\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\bÁ\u0001\u0010\u0010J\u0011\u0010Â\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\bÂ\u0001\u0010\u0010J\u0012\u0010Ã\u0001\u001a\u00020%H\u0016¢\u0006\u0006\bÃ\u0001\u0010\u008f\u0001J\u0011\u0010Ä\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\bÄ\u0001\u0010\u0010J\u0013\u0010Æ\u0001\u001a\u00030Å\u0001H\u0016¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001R\u0019\u0010É\u0001\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010¾\u0001R\u0019\u0010Ë\u0001\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010¾\u0001R!\u0010Ñ\u0001\u001a\u00030Ì\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÍ\u0001\u0010Î\u0001\u001a\u0006\bÏ\u0001\u0010Ð\u0001R\u001c\u0010Õ\u0001\u001a\u0005\u0018\u00010Ò\u00018\u0006@\u0006X\u0087\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u001c\u0010Ù\u0001\u001a\u0005\u0018\u00010Ö\u00018\u0006@\u0006X\u0087\u000e¢\u0006\b\n\u0006\b×\u0001\u0010Ø\u0001R\u001c\u0010Û\u0001\u001a\u0005\u0018\u00010±\u00018\u0006@\u0006X\u0087\u000e¢\u0006\b\n\u0006\b¹\u0001\u0010Ú\u0001R\u001c\u0010ß\u0001\u001a\u0005\u0018\u00010Ü\u00018\u0006@\u0006X\u0087\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010Þ\u0001R\u001c\u0010ã\u0001\u001a\u0005\u0018\u00010à\u00018\u0006@\u0006X\u0087\u000e¢\u0006\b\n\u0006\bá\u0001\u0010â\u0001R\u001c\u0010ç\u0001\u001a\u0005\u0018\u00010ä\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0001\u0010æ\u0001R\u001b\u0010ê\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0001\u0010é\u0001R\u001a\u0010>\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0001\u0010é\u0001R\u0019\u0010î\u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0001\u0010í\u0001R\u001c\u0010ð\u0001\u001a\u0005\u0018\u00010\u008a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010ï\u0001R\u001b\u0010ò\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0001\u0010é\u0001R\u001a\u0010Y\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bó\u0001\u0010é\u0001R\u001b\u0010õ\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bô\u0001\u0010é\u0001R\u001a\u0010]\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bö\u0001\u0010é\u0001R\u001a\u0010^\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010é\u0001R\u001a\u0010_\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bø\u0001\u0010é\u0001R\u001b\u0010ú\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bù\u0001\u0010é\u0001R\u001b\u0010ü\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bû\u0001\u0010é\u0001R\u001b\u0010ý\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010é\u0001R\u001b\u0010ÿ\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bþ\u0001\u0010é\u0001R\u001b\u0010\u0081\u0002\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0002\u0010é\u0001R\u001c\u0010\u0083\u0002\u001a\u0005\u0018\u00010¸\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0082\u0002R\u0019\u0010\u0085\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0002\u0010í\u0001R\u001b\u0010\u0087\u0002\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0002\u0010é\u0001R\u001c\u0010\u008b\u0002\u001a\u0005\u0018\u00010\u0088\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0002\u0010\u008a\u0002R\u001c\u0010\u008f\u0002\u001a\u0005\u0018\u00010\u008c\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0002\u0010\u008e\u0002R\u0019\u0010\u0090\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010í\u0001R\u001c\u0010\u0093\u0002\u001a\u0005\u0018\u00010\u0091\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010\u0092\u0002R\u0019\u0010\u0095\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0002\u0010í\u0001R\u001c\u0010\u0099\u0002\u001a\u0005\u0018\u00010\u0096\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0002\u0010\u0098\u0002R\u0019\u0010\u009b\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0002\u0010í\u0001R\u001c\u0010\u009e\u0002\u001a\u0005\u0018\u00010\u009c\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u009d\u0002R\u001b\u0010¡\u0002\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0002\u0010 \u0002R\u001c\u0010¥\u0002\u001a\u0005\u0018\u00010¢\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0002\u0010¤\u0002R\u001c\u0010©\u0002\u001a\u0005\u0018\u00010¦\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0002\u0010¨\u0002R\u001c\u0010\u00ad\u0002\u001a\u0005\u0018\u00010ª\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0002\u0010¬\u0002R\u001a\u0010±\u0002\u001a\u00030®\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¯\u0002\u0010°\u0002R\"\u0010µ\u0002\u001a\u000b\u0012\u0004\u0012\u00020\u0016\u0018\u00010²\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0002\u0010´\u0002R\u001f\u0010º\u0002\u001a\n\u0012\u0005\u0012\u00030·\u00020¶\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0002\u0010¹\u0002R!\u0010¿\u0002\u001a\u00030»\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¼\u0002\u0010Î\u0001\u001a\u0006\b½\u0002\u0010¾\u0002R!\u0010Ä\u0002\u001a\u00030À\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÁ\u0002\u0010Î\u0001\u001a\u0006\bÂ\u0002\u0010Ã\u0002R!\u0010É\u0002\u001a\u00030Å\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÆ\u0002\u0010Î\u0001\u001a\u0006\bÇ\u0002\u0010È\u0002R\u0019\u0010Ë\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0002\u0010í\u0001R\u0019\u0010Ì\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bí\u0001\u0010í\u0001R\u0019\u0010Í\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0001\u0010í\u0001R!\u0010Ò\u0002\u001a\u00030Î\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÏ\u0002\u0010Î\u0001\u001a\u0006\bÐ\u0002\u0010Ñ\u0002R!\u0010×\u0002\u001a\u00030Ó\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÔ\u0002\u0010Î\u0001\u001a\u0006\bÕ\u0002\u0010Ö\u0002R\u001c\u0010Û\u0002\u001a\u0005\u0018\u00010Ø\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0002\u0010Ú\u0002R\u001c\u0010ß\u0002\u001a\u0005\u0018\u00010Ü\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0002\u0010Þ\u0002R\u0018\u0010ã\u0002\u001a\u00030à\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bá\u0002\u0010â\u0002R\u001c\u0010æ\u0002\u001a\u0005\u0018\u00010ä\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010å\u0002R!\u0010ë\u0002\u001a\u00030ç\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bè\u0002\u0010Î\u0001\u001a\u0006\bé\u0002\u0010ê\u0002R\u0018\u0010î\u0002\u001a\u00030ª\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\bì\u0002\u0010í\u0002R\u0016\u0010ð\u0002\u001a\u0002088BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bï\u0002\u0010:R\u001a\u0010ô\u0002\u001a\u0005\u0018\u00010ñ\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\bò\u0002\u0010ó\u0002R\u0018\u0010ö\u0002\u001a\u0004\u0018\u00010\u001a8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bõ\u0002\u0010-R\u0016\u0010ø\u0002\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b÷\u0002\u0010-R\u0016\u0010ú\u0002\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bù\u0002\u0010-R\u0016\u0010û\u0002\u001a\u0002088BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bû\u0002\u0010:¨\u0006þ\u0002"}, d2 = {"Lcom/snaptube/premium/playback/detail/VideoPlaybackFragment;", "Lcom/snaptube/base/BaseFragment;", "Lo/vc3;", "Lcom/snaptube/exoplayer/impl/a$c;", "Lo/y93;", "", "Lo/zd3;", "Lo/lh3;", "Lo/uc3;", "Lo/he3;", "Lo/s93;", "Lo/ef5;", "Lcom/snaptube/premium/batch_download/a$a;", "Lo/k93;", "Lo/eg3;", "<init>", "()V", "Lo/dd8;", "I4", "m4", "n3", "s4", "Landroid/content/Intent;", "intent", "v4", "(Landroid/content/Intent;)Lo/dd8;", "", "key", "value", "t4", "(Ljava/lang/String;Ljava/lang/Object;)V", "w4", "initViews", "y3", "x3", "w3", "A3", "", "width", "height", "B3", "(II)V", "o3", "a4", "P3", "()Ljava/lang/String;", "x4", "R3", "(Landroid/content/Intent;)V", "F4", "o4", "G4", "U3", "S3", "T3", "C4", "", "v3", "()Z", "M4", "V3", "r3", "listUrl", "K3", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/snaptube/premium/activity/YtbPlaylistFragment;", "W3", "(Landroid/content/Intent;)Lcom/snaptube/premium/activity/YtbPlaylistFragment;", "Lcom/wandoujia/em/common/protomodel/Card;", "videoCard", "l4", "(Lcom/wandoujia/em/common/protomodel/Card;)V", "visible", "P4", "(Z)V", "u4", "shouldChangeOrientation", "c4", "d4", "i4", "h4", "O4", "N4", "q4", "r4", "u3", "Q4", "isInPictureInPictureMode", "L4", "url", "title", "cover", IntentUtil.DURATION, IntentUtil.KEY_SNAPTUBE_VIDEO_ID, "feedSourceId", "specialId", "hideShareFile", "hideShareLink", "H4", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "Z3", "t3", "Lcom/snaptube/plugin/extension/nonlifecycle/youtubemode/StartDownloadEvent;", "downloadEvent", "s3", "(Lcom/snaptube/plugin/extension/nonlifecycle/youtubemode/StartDownloadEvent;)V", "card", "shouInput", "Lcom/snaptube/premium/comment/fragment/RepliesBottomFragment;", "q3", "(Lcom/wandoujia/em/common/protomodel/Card;Z)Lcom/snaptube/premium/comment/fragment/RepliesBottomFragment;", "K4", "J4", "z3", "()Lcom/snaptube/premium/activity/YtbPlaylistFragment;", "delayCheck", "p3", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/snaptube/mixed_list/view/FABBatchDownload;", "z1", "()Lcom/snaptube/mixed_list/view/FABBatchDownload;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", SnapAdConstants.VALUE_CONTAINER_STATUS_HIDDEN, "onHiddenChanged", "getIntent", "()Landroid/content/Intent;", "Lcom/snaptube/exoplayer/impl/VideoDetailInfo;", "detailInfo", "N", "(Lcom/snaptube/exoplayer/impl/VideoDetailInfo;)V", "l0", "()I", "b2", "(Landroid/view/View;)V", "a", "k2", "D", "z2", "onNewIntent", "setOrientation", "C0", "x2", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onDestroyView", "onDestroy", "onPause", "onStop", "onResume", "s1", "A0", "E3", "A4", "(ZZ)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "e4", "(ZLandroid/content/res/Configuration;)V", "getPlayWhenReady", CampaignEx.JSON_KEY_AD_R, "()Lcom/wandoujia/em/common/protomodel/Card;", "Lo/dl1;", "f0", "()Lo/dl1;", "Landroid/content/Context;", "context", "g0", "(Landroid/content/Context;Lcom/wandoujia/em/common/protomodel/Card;Landroid/content/Intent;)Z", "Lcom/snaptube/premium/playback/detail/VideoPlaybackController;", CampaignEx.JSON_KEY_AD_K, "()Lcom/snaptube/premium/playback/detail/VideoPlaybackController;", "onBackPressed", "p4", "g1", "I", "q0", "p2", "o0", "J", "J1", "A", "Lcom/snaptube/premium/viewmodel/UiDarkConfig;", "G2", "()Lcom/snaptube/premium/viewmodel/UiDarkConfig;", com.snaptube.player_guide.f.c, "videoAspectRatioHeight", "g", "videoAspectRatioWidth", "Lcom/snaptube/premium/user/viewmodel/YtbUserAccountViewModel;", com.mbridge.msdk.c.h.a, "Lo/i14;", "C3", "()Lcom/snaptube/premium/user/viewmodel/YtbUserAccountViewModel;", "accountViewModel", "Lo/tb;", "i", "Lo/tb;", "adRepositoryService", "Lo/wc3;", "j", "Lo/wc3;", "mixedListDelegate", "Lo/dl1;", "detailDataProvider", "Lo/ih3;", "l", "Lo/ih3;", "mUserManager", "Lcom/snaptube/dataadapter/IYouTubeDataAdapter;", "m", "Lcom/snaptube/dataadapter/IYouTubeDataAdapter;", "youTubeDataAdapter", "Landroidx/fragment/app/Fragment;", "n", "Landroidx/fragment/app/Fragment;", "videoDetailFragment", o.a, "Ljava/lang/String;", "videoUrl", TtmlNode.TAG_P, "q", "Z", "autoDownload", "Lcom/snaptube/exoplayer/impl/VideoDetailInfo;", "video", "s", "posOriginal", "t", "u", "videoTitle", "v", "w", SnapAdConstants.KEY_X, SnapAdConstants.KEY_Y, IntentUtil.SERVER_TAG, "z", "reportMeta", "coverUrl", "B", "shareChannel", "C", "viewCount", "Lcom/snaptube/premium/playback/detail/VideoPlaybackController;", "playbackControl", "E", "resetPlayer", "F", "creatorId", "Lo/hl1;", "G", "Lo/hl1;", "detailSectionController", "Lo/qr7;", "H", "Lo/qr7;", "mAddToWatchLaterSubscription", "isFinishing", "", "Ljava/lang/Float;", "currentBrightness", "K", "isManualRotation", "Lcom/snaptube/premium/views/viewanimator/VideoFrameFlyInAnimator;", "L", "Lcom/snaptube/premium/views/viewanimator/VideoFrameFlyInAnimator;", "videoFrameFlyInAnimator", "M", "waitingLayoutPortrait", "Lcom/snaptube/plugin/extension/nonlifecycle/root/ChooseFormatFragment;", "Lcom/snaptube/plugin/extension/nonlifecycle/root/ChooseFormatFragment;", "chooseFormatFragment", "O", "Lcom/snaptube/premium/comment/fragment/RepliesBottomFragment;", "repliesBottomFragment", "Lcom/snaptube/premium/comment/fragment/InputReplyBottomFragment;", "P", "Lcom/snaptube/premium/comment/fragment/InputReplyBottomFragment;", "inputReplyBottomFragment", "Lo/wk5;", "Q", "Lo/wk5;", "pipPlayHelper", "Lo/bt2;", "R", "Lo/bt2;", "_binding", "Lo/uv0;", "S", "Lo/uv0;", "commentEventViewModel", "Lo/t6;", "T", "Lo/t6;", "windowPermissionLauncher", "Lo/n6;", "Landroidx/activity/result/ActivityResult;", "U", "Lo/n6;", "activityResultCallback", "Lcom/snaptube/premium/views/viewanimator/VideoFrameFlyInAnimator$a;", "V", "G3", "()Lcom/snaptube/premium/views/viewanimator/VideoFrameFlyInAnimator$a;", "frameProvider", "Landroid/os/Handler;", "W", "O3", "()Landroid/os/Handler;", "uiHandler", "Ljava/lang/Runnable;", "X", "Q3", "()Ljava/lang/Runnable;", "windowPermissionCheckTask", "Y", "autoPlay", "hasSetAutoPlay", "isEnterPIPImmediately", "Lcom/snaptube/premium/playback/detail/VideoPlaybackFragment$c;", "v0", "J3", "()Lcom/snaptube/premium/playback/detail/VideoPlaybackFragment$c;", "onDismissListener", "Lo/iu2;", "w0", "H3", "()Lo/iu2;", "fullScreenManager", "Lo/it3;", "x0", "Lo/it3;", "resetOrientationJob", "Lcom/snaptube/premium/youtube/YtbVideoAboutFragment;", "y0", "Lcom/snaptube/premium/youtube/YtbVideoAboutFragment;", "aboutFragment", "com/snaptube/premium/playback/detail/VideoPlaybackFragment$e", "z0", "Lcom/snaptube/premium/playback/detail/VideoPlaybackFragment$e;", "handler", "Lcom/snaptube/premium/playback/detail/OrientationStateSaver;", "Lcom/snaptube/premium/playback/detail/OrientationStateSaver;", "orientationStateSaver", "com/snaptube/premium/playback/detail/VideoPlaybackFragment$fragmentLifecycleCallback$2$a", "B0", "F3", "()Lcom/snaptube/premium/playback/detail/VideoPlaybackFragment$fragmentLifecycleCallback$2$a;", "fragmentLifecycleCallback", "D3", "()Lo/bt2;", "binding", "Y3", "isPortrait", "Lo/sh5;", "I3", "()Lo/sh5;", "mediaInfo", "M3", "shareCoverUrl", "N3", "sharePosition", "L3", "playlistSharePosition", "isStarted", "b", com.snaptube.player_guide.c.a, "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nVideoPlaybackFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoPlaybackFragment.kt\ncom/snaptube/premium/playback/detail/VideoPlaybackFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Utils.kt\ncom/snaptube/ktx/UtilsKt\n+ 5 Any.kt\ncom/snaptube/ktx/AnyKt\n+ 6 Boolean.kt\ncom/snaptube/ktx/BooleanKt\n*L\n1#1,2132:1\n84#2,6:2133\n1#3:2139\n19#4,4:2140\n8#5:2144\n10#6,4:2145\n*S KotlinDebug\n*F\n+ 1 VideoPlaybackFragment.kt\ncom/snaptube/premium/playback/detail/VideoPlaybackFragment\n*L\n135#1:2133,6\n1155#1:2140,4\n1728#1:2144\n1459#1:2145,4\n*E\n"})
/* loaded from: classes4.dex */
public final class VideoPlaybackFragment extends BaseFragment implements vc3, a.c, y93, zd3, lh3, uc3, he3, s93, ef5, a.InterfaceC0403a, k93, eg3 {
    public static final a C0 = new a(null);
    public static final LinkedList D0 = new LinkedList();
    public String A;
    public OrientationStateSaver A0;
    public String B;
    public String C;
    public VideoPlaybackController D;
    public String F;
    public hl1 G;
    public qr7 H;
    public boolean I;
    public Float J;
    public boolean K;
    public VideoFrameFlyInAnimator L;
    public boolean M;
    public ChooseFormatFragment N;
    public RepliesBottomFragment O;
    public InputReplyBottomFragment P;
    public wk5 Q;
    public bt2 R;
    public uv0 S;
    public t6 T;
    public boolean Z;
    public boolean f0;
    @Inject
    @JvmField
    @Nullable
    public tb i;
    @Inject
    @JvmField
    @Nullable
    public wc3 j;
    @Inject
    @JvmField
    @Nullable
    public dl1 k;
    @Inject
    @JvmField
    @Nullable
    public ih3 l;
    @Inject
    @JvmField
    @Nullable
    public IYouTubeDataAdapter m;
    public Fragment n;

    /* renamed from: o  reason: collision with root package name */
    public String f451o;
    public String p;
    public boolean q;
    public VideoDetailInfo r;
    public String s;
    public String t;
    public String u;
    public String v;
    public String w;
    public String x;
    public it3 x0;
    public String y;
    public YtbVideoAboutFragment y0;
    public String z;
    public int f = 1080;
    public int g = 1920;
    public final i14 h = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(YtbUserAccountViewModel.class), new tu2() { // from class: com.snaptube.premium.playback.detail.VideoPlaybackFragment$special$$inlined$activityViewModels$default$1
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
    }, new tu2() { // from class: com.snaptube.premium.playback.detail.VideoPlaybackFragment$special$$inlined$activityViewModels$default$2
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
    public boolean E = true;
    public final n6 U = new n6() { // from class: o.qp8
        @Override // o.n6
        public final void onActivityResult(Object obj) {
            VideoPlaybackFragment.m3(VideoPlaybackFragment.this, (ActivityResult) obj);
        }
    };
    public final i14 V = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.playback.detail.VideoPlaybackFragment$frameProvider$2

        /* loaded from: classes4.dex */
        public static final class a implements VideoFrameFlyInAnimator.a {
            public final /* synthetic */ VideoPlaybackFragment a;

            public a(VideoPlaybackFragment videoPlaybackFragment) {
                this.a = videoPlaybackFragment;
            }

            @Override // com.snaptube.premium.views.viewanimator.VideoFrameFlyInAnimator.a
            public Bitmap get() {
                VideoPlaybackController videoPlaybackController = this.a.D;
                if (videoPlaybackController != null) {
                    return videoPlaybackController.F0();
                }
                return null;
            }
        }

        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final a invoke() {
            return new a(VideoPlaybackFragment.this);
        }
    });
    public final i14 W = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.playback.detail.VideoPlaybackFragment$uiHandler$2
        @Override // o.tu2
        @NotNull
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    });
    public final i14 X = kotlin.b.b(new VideoPlaybackFragment$windowPermissionCheckTask$2(this));
    public boolean Y = true;
    public final i14 v0 = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.playback.detail.VideoPlaybackFragment$onDismissListener$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final VideoPlaybackFragment.c invoke() {
            return new VideoPlaybackFragment.c(VideoPlaybackFragment.this);
        }
    });
    public final i14 w0 = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.playback.detail.VideoPlaybackFragment$fullScreenManager$2
        @Override // o.tu2
        @NotNull
        public final iu2 invoke() {
            return new iu2();
        }
    });
    public final e z0 = new e(Looper.getMainLooper());
    public final i14 B0 = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.playback.detail.VideoPlaybackFragment$fragmentLifecycleCallback$2

        /* loaded from: classes4.dex */
        public static final class a extends FragmentManager.FragmentLifecycleCallbacks {
            public final /* synthetic */ VideoPlaybackFragment a;

            public a(VideoPlaybackFragment videoPlaybackFragment) {
                this.a = videoPlaybackFragment;
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
                cr3.f(fragmentManager, "fm");
                cr3.f(fragment, com.snaptube.player_guide.f.c);
                if (fragment instanceof YtLoginPopFragment) {
                    this.a.h4();
                }
            }
        }

        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final a invoke() {
            return new a(VideoPlaybackFragment.this);
        }
    });

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final LinkedList a() {
            return VideoPlaybackFragment.D0;
        }

        public final VideoPlaybackFragment b(Intent intent, Bundle bundle) {
            cr3.f(intent, "intent");
            cr3.f(bundle, "extra");
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("intent", intent);
            bundle2.putAll(bundle);
            VideoPlaybackFragment videoPlaybackFragment = new VideoPlaybackFragment();
            videoPlaybackFragment.setArguments(bundle2);
            return videoPlaybackFragment;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public interface b {
        void z(VideoPlaybackFragment videoPlaybackFragment);
    }

    /* loaded from: classes4.dex */
    public static final class c implements CommonPopupView.f {
        public WeakReference a;

        public c(VideoPlaybackFragment videoPlaybackFragment) {
            cr3.f(videoPlaybackFragment, "videoPlaybackFragment");
            this.a = new WeakReference(videoPlaybackFragment);
        }

        @Override // com.snaptube.premium.views.CommonPopupView.f
        public void onDismiss() {
            VideoPlaybackController videoPlaybackController;
            VideoPlaybackFragment videoPlaybackFragment = (VideoPlaybackFragment) this.a.get();
            if (videoPlaybackFragment != null && videoPlaybackFragment.isResumed() && (videoPlaybackController = videoPlaybackFragment.D) != null) {
                videoPlaybackController.z2();
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class d implements YtbPlaylistFragment.d {
        public final /* synthetic */ YtbPlaylistFragment b;

        public d(YtbPlaylistFragment ytbPlaylistFragment) {
            this.b = ytbPlaylistFragment;
        }

        @Override // com.snaptube.premium.activity.YtbPlaylistFragment.d
        public void a() {
            VideoPlaybackFragment.this.P4(this.b.isVisible());
        }

        @Override // com.snaptube.premium.activity.YtbPlaylistFragment.d
        public void b() {
            VideoPlaybackFragment.this.U3();
            VideoPlaybackFragment.this.l4(this.b.M5());
            VideoPlaybackFragment.this.P4(this.b.isVisible());
        }
    }

    /* loaded from: classes4.dex */
    public static final class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            cr3.f(message, "msg");
            super.handleMessage(message);
            if (message.what == 1000) {
                VideoPlaybackFragment.this.G4();
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class f implements YtbPlaylistFragment.d {
        public final /* synthetic */ YtbPlaylistFragment b;

        public f(YtbPlaylistFragment ytbPlaylistFragment) {
            this.b = ytbPlaylistFragment;
        }

        @Override // com.snaptube.premium.activity.YtbPlaylistFragment.d
        public void a() {
            VideoPlaybackFragment.this.P4(this.b.isVisible());
        }

        @Override // com.snaptube.premium.activity.YtbPlaylistFragment.d
        public void b() {
            VideoPlaybackFragment.this.U3();
            VideoPlaybackFragment.this.l4(this.b.M5());
            VideoPlaybackFragment.this.P4(this.b.isVisible());
        }
    }

    /* loaded from: classes4.dex */
    public static final class g implements d28.b {
        public final /* synthetic */ Ref$ObjectRef a;
        public final /* synthetic */ Card b;
        public final /* synthetic */ VideoPlaybackFragment c;

        public g(Ref$ObjectRef ref$ObjectRef, Card card, VideoPlaybackFragment videoPlaybackFragment) {
            this.a = ref$ObjectRef;
            this.b = card;
            this.c = videoPlaybackFragment;
        }

        @Override // o.d28.b
        public void a(Card card) {
            cr3.f(card, "card");
            gu4 gu4Var = (gu4) this.a.element;
            if (gu4Var != null) {
                gu4Var.M(this.b, card);
            }
            YtbVideoAboutFragment ytbVideoAboutFragment = this.c.y0;
            if (ytbVideoAboutFragment != null) {
                ytbVideoAboutFragment.p3(card);
            }
        }

        @Override // o.d28.b
        public void b(Card card) {
            cr3.f(card, "card");
        }

        @Override // o.d28.b
        public void c(Card card, boolean z, Button button, Button button2) {
            cr3.f(card, "card");
            cr3.f(button, "curButton");
            cr3.f(button2, "otherButton");
        }
    }

    /* loaded from: classes4.dex */
    public static final class h implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public h(vu2 vu2Var) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void A3() {
        NavController a2;
        this.I = true;
        Fragment primaryNavigationFragment = getParentFragmentManager().getPrimaryNavigationFragment();
        if (primaryNavigationFragment != null && (a2 = fr2.a(primaryNavigationFragment)) != null) {
            a2.O();
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static /* synthetic */ void B4(VideoPlaybackFragment videoPlaybackFragment, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        videoPlaybackFragment.A4(z, z2);
    }

    private final YtbUserAccountViewModel C3() {
        return (YtbUserAccountViewModel) this.h.getValue();
    }

    public static final void D4(VideoPlaybackFragment videoPlaybackFragment) {
        Resources resources;
        Configuration configuration;
        cr3.f(videoPlaybackFragment, "this$0");
        if (!vv7.U(videoPlaybackFragment.getActivity())) {
            return;
        }
        FragmentActivity activity = videoPlaybackFragment.getActivity();
        boolean z = false;
        if (activity != null && (resources = activity.getResources()) != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 1) {
            z = true;
        }
        boolean z2 = !z;
        videoPlaybackFragment.M = z2;
        if (z2) {
            FragmentActivity activity2 = videoPlaybackFragment.getActivity();
            if (activity2 != null) {
                activity2.setRequestedOrientation(1);
            }
        } else if (!videoPlaybackFragment.v3()) {
        } else {
            pn0.a a2 = new pn0.a().c(new pn0.c().m(videoPlaybackFragment.N3()).u(videoPlaybackFragment.v).b(videoPlaybackFragment.F).r(videoPlaybackFragment.y)).d(videoPlaybackFragment.z).a(videoPlaybackFragment.J3());
            String str = videoPlaybackFragment.f451o;
            cr3.c(str);
            videoPlaybackFragment.N = a2.f(uu0.d(str), true, videoPlaybackFragment.getContext());
        }
    }

    public static final void E4(VideoPlaybackFragment videoPlaybackFragment, DialogInterface dialogInterface) {
        cr3.f(videoPlaybackFragment, "this$0");
        videoPlaybackFragment.y0 = null;
    }

    private final String N3() {
        String path;
        if (TextUtils.isEmpty(this.t)) {
            path = "invalid-url";
        } else {
            path = Uri.parse(this.t).getPath();
        }
        String m = com.snaptube.premium.share.c.m(com.snaptube.premium.share.c.f(this.s, path));
        cr3.e(m, "trimPath(ShareLogger.joinPath(posOriginal, path))");
        return m;
    }

    private final String P3() {
        if (TextUtils.isEmpty(this.v)) {
            return gb9.f(this.f451o);
        }
        return this.v;
    }

    public static final void X3(VideoPlaybackFragment videoPlaybackFragment, View view, int i, int i2, int[] iArr, int i3) {
        cr3.f(videoPlaybackFragment, "this$0");
        videoPlaybackFragment.M4(videoPlaybackFragment.D3().d.getWidth(), videoPlaybackFragment.D3().d.getHeight() - i2);
    }

    public static final VideoPlaybackFragment b4(Intent intent, Bundle bundle) {
        return C0.b(intent, bundle);
    }

    public static final void f4(VideoPlaybackFragment videoPlaybackFragment) {
        boolean isInPictureInPictureMode;
        cr3.f(videoPlaybackFragment, "this$0");
        if (!videoPlaybackFragment.f0) {
            if (WindowPlayUtils.h()) {
                FragmentActivity activity = videoPlaybackFragment.getActivity();
                if (activity != null) {
                    isInPictureInPictureMode = activity.isInPictureInPictureMode();
                    if (isInPictureInPictureMode) {
                        return;
                    }
                } else {
                    return;
                }
            }
            VideoPlaybackController videoPlaybackController = videoPlaybackFragment.D;
            if (videoPlaybackController != null && videoPlaybackController.b1()) {
                return;
            }
            com.snaptube.premium.minibar.c.d(com.snaptube.premium.minibar.c.a, videoPlaybackFragment.getActivity(), 0.0f, 2, null);
        }
    }

    public static final void g4(VideoPlaybackFragment videoPlaybackFragment) {
        cr3.f(videoPlaybackFragment, "this$0");
        YtbVideoAboutFragment ytbVideoAboutFragment = videoPlaybackFragment.y0;
        if (ytbVideoAboutFragment != null) {
            ytbVideoAboutFragment.o3(true);
        }
    }

    private final void initViews() {
        D3().b.setNestedScrollCallback(new NestRecyclerViewFrameLayout.b() { // from class: o.lp8
            @Override // com.snaptube.premium.views.playback.NestRecyclerViewFrameLayout.b
            public final void c(View view, int i, int i2, int[] iArr, int i3) {
                VideoPlaybackFragment.X3(VideoPlaybackFragment.this, view, i, i2, iArr, i3);
            }
        });
    }

    private final boolean isStarted() {
        return getLifecycle().b().isAtLeast(Lifecycle.State.STARTED);
    }

    public static final void j4(VideoPlaybackFragment videoPlaybackFragment) {
        cr3.f(videoPlaybackFragment, "this$0");
        if (!(g6.d() instanceof VideoPlaybackActivity)) {
            k4(videoPlaybackFragment);
        }
    }

    public static final void k4(VideoPlaybackFragment videoPlaybackFragment) {
        Activity d2;
        if (FragmentKt.d(videoPlaybackFragment) && (d2 = g6.d()) != null && (!cr3.a(d2, videoPlaybackFragment.getActivity()))) {
            videoPlaybackFragment.h4();
        }
    }

    public static final void m3(VideoPlaybackFragment videoPlaybackFragment, ActivityResult activityResult) {
        cr3.f(videoPlaybackFragment, "this$0");
        cr3.f(activityResult, "it");
        videoPlaybackFragment.p3(true);
    }

    public static final void n4(VideoPlaybackFragment videoPlaybackFragment) {
        boolean z;
        Boolean bool;
        qf7 K0;
        qf7 K02;
        pe3 q;
        cr3.f(videoPlaybackFragment, "this$0");
        Bundle arguments = videoPlaybackFragment.getArguments();
        if (arguments != null) {
            z = arguments.getBoolean("is_caption_on");
        } else {
            z = false;
        }
        VideoPlaybackController videoPlaybackController = videoPlaybackFragment.D;
        pe3 pe3Var = null;
        if (videoPlaybackController != null && (K02 = videoPlaybackController.K0()) != null && (q = K02.q()) != null) {
            bool = Boolean.valueOf(q.T());
        } else {
            bool = null;
        }
        if (!cr3.a(Boolean.valueOf(z), bool)) {
            VideoPlaybackController videoPlaybackController2 = videoPlaybackFragment.D;
            if (videoPlaybackController2 != null && (K0 = videoPlaybackController2.K0()) != null) {
                pe3Var = K0.q();
            }
            if (pe3Var != null) {
                pe3Var.P(z);
            }
        }
    }

    private final void q4() {
        long j;
        sh5 I3 = I3();
        if (I3 == null) {
            VideoPlaybackController videoPlaybackController = this.D;
            if (videoPlaybackController != null && videoPlaybackController.H0() == 0) {
                q48.l(getContext(), R.string.play_live_video_toast);
                return;
            }
            return;
        }
        VideoPlaybackController videoPlaybackController2 = this.D;
        if (videoPlaybackController2 != null) {
            j = videoPlaybackController2.D0();
        } else {
            j = 0;
        }
        OnlineMediaQueueManager.n(OnlineMediaQueueManager.a, I3, false, true, null, j, null, 32, null);
    }

    private final void r4() {
        float f2;
        String str;
        VideoPlaybackController k = k();
        if (k != null) {
            f2 = k.I0();
        } else {
            f2 = 0.0f;
        }
        sh5 I3 = I3();
        if (I3 == null) {
            return;
        }
        String a2 = I3.a();
        String b2 = I3.b();
        VideoDetailInfo videoDetailInfo = this.r;
        if (videoDetailInfo != null) {
            str = videoDetailInfo.b;
        } else {
            str = null;
        }
        MiniBarReportUtilsKt.r(b2, str, N3(), a2, f2);
    }

    private final void t3() {
        VideoFrameFlyInAnimator videoFrameFlyInAnimator;
        BasePlayerView basePlayerView;
        VideoPlaybackController videoPlaybackController = this.D;
        if (videoPlaybackController != null && (videoFrameFlyInAnimator = this.L) != null) {
            String str = null;
            if (videoPlaybackController != null) {
                basePlayerView = videoPlaybackController.J0();
            } else {
                basePlayerView = null;
            }
            VideoPlaybackController videoPlaybackController2 = this.D;
            if (videoPlaybackController2 != null) {
                str = videoPlaybackController2.E0();
            }
            videoFrameFlyInAnimator.n(basePlayerView, str, G3());
        }
    }

    private final void x4() {
        f70.i.a(E3());
        rx.c g2 = RxBus.d().c(1022, 1024, 1023, 1134, 1254).g(RxBus.f).g(B2(FragmentEvent.DESTROY_VIEW));
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.playback.detail.VideoPlaybackFragment$setupSubscription$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull RxBus.d dVar) {
                VideoPlaybackController videoPlaybackController;
                cr3.f(dVar, NotificationCompat.CATEGORY_EVENT);
                int i = dVar.a;
                if (i == 1023) {
                    VideoPlaybackFragment.B4(VideoPlaybackFragment.this, false, false, 3, null);
                } else if (i == 1024) {
                    VideoPlaybackFragment.this.s1();
                } else if (i != 1134) {
                    if (i == 1254 && (videoPlaybackController = VideoPlaybackFragment.this.D) != null && videoPlaybackController.b1()) {
                        VideoPlaybackFragment.this.d4(true);
                    }
                } else {
                    final Object obj = dVar.d;
                    if (obj != null) {
                        final VideoPlaybackFragment videoPlaybackFragment = VideoPlaybackFragment.this;
                        if ((obj instanceof StartDownloadEvent) && cr3.a(((StartDownloadEvent) obj).e(), videoPlaybackFragment.E3())) {
                            FragmentKt.a(videoPlaybackFragment, new tu2() { // from class: com.snaptube.premium.playback.detail.VideoPlaybackFragment$setupSubscription$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // o.tu2
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m164invoke();
                                    return dd8.a;
                                }

                                /* renamed from: invoke  reason: collision with other method in class */
                                public final void m164invoke() {
                                    VideoPlaybackFragment.this.s3((StartDownloadEvent) obj);
                                }
                            });
                        }
                    }
                }
            }
        };
        g2.s0(new w3() { // from class: o.op8
            @Override // o.w3
            public final void call(Object obj) {
                VideoPlaybackFragment.y4(vu2.this, obj);
            }
        }, new w3() { // from class: o.pp8
            @Override // o.w3
            public final void call(Object obj) {
                VideoPlaybackFragment.z4((Throwable) obj);
            }
        });
    }

    public static final void y4(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void z4(Throwable th) {
        ProductionEnv.throwExceptForDebugging(th);
    }

    @Override // o.he3
    public void A() {
        D(getIntent());
    }

    @Override // o.he3
    public void A0() {
        VideoTracker.o("click_youtube_video_info_unfold");
        N4();
        D3().b.j();
        YtbVideoAboutFragment a2 = YtbVideoAboutFragment.q.a(P3(), (D3().b.getBottom() - D3().b.getMinTop()) + requireContext().getResources().getDimensionPixelSize(R.dimen.navigation_bar_height), l0());
        a2.f3(this);
        a2.g3(this);
        Dialog dialog = a2.getDialog();
        if (dialog != null) {
            dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o.rp8
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    VideoPlaybackFragment.E4(VideoPlaybackFragment.this, dialogInterface);
                }
            });
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        cr3.e(childFragmentManager, "this@VideoPlaybackFragment.childFragmentManager");
        a2.G2(childFragmentManager);
        this.y0 = a2;
    }

    public final void A4(boolean z, boolean z2) {
        String str;
        VideoPlaybackController videoPlaybackController = this.D;
        if (videoPlaybackController != null) {
            videoPlaybackController.A1();
        }
        VideoPlaybackController videoPlaybackController2 = this.D;
        if (videoPlaybackController2 != null) {
            str = videoPlaybackController2.G0();
        } else {
            str = null;
        }
        if (str == null) {
            str = MBridgeConstans.ENDCARD_URL_TYPE_PL;
        }
        H4(this.f451o, this.u, M3(), str, this.v, this.w, this.x, z, z2);
    }

    public final void B3(int i, int i2) {
        VideoPlaybackController videoPlaybackController;
        VideoPlaybackController videoPlaybackController2 = this.D;
        if (videoPlaybackController2 != null) {
            videoPlaybackController2.h2(i, i2);
        }
        int c2 = ib8.c(getContext());
        int d2 = ib8.d(getContext());
        float f2 = i / i2;
        if (f2 <= 0.75f) {
            i2 = Math.min((int) (d2 / 0.75f), (int) (c2 * 0.8f));
        } else {
            if (f2 > 1.7777778f) {
                i2 = Math.min((int) (d2 / 1.7777778f), (int) (c2 * 0.8f));
            }
            D3().b.setMaxTop(Math.min(c2, (d2 * i2) / i));
            videoPlaybackController = this.D;
            if (videoPlaybackController != null && !videoPlaybackController.b1()) {
                D3().j.getLayoutParams().height = -2;
                D3().j.requestLayout();
            }
            M4(i, i2);
        }
        i = d2;
        D3().b.setMaxTop(Math.min(c2, (d2 * i2) / i));
        videoPlaybackController = this.D;
        if (videoPlaybackController != null) {
            D3().j.getLayoutParams().height = -2;
            D3().j.requestLayout();
        }
        M4(i, i2);
    }

    @Override // o.he3
    public void C0(boolean z) {
        VideoPlaybackController videoPlaybackController;
        if (z && (videoPlaybackController = this.D) != null) {
            videoPlaybackController.p1();
        }
        VideoPlaybackController videoPlaybackController2 = this.D;
        if (videoPlaybackController2 != null && videoPlaybackController2.b1()) {
            c4(z);
            com.snaptube.premium.minibar.c.a.j(getActivity());
        } else {
            s4();
            d4(z);
            B3(this.g, this.f);
            if (!isStarted()) {
                com.snaptube.premium.minibar.c.a.w(getActivity());
            }
        }
        VideoPlaybackController videoPlaybackController3 = this.D;
        if (videoPlaybackController3 != null) {
            videoPlaybackController3.D2();
        }
        O4();
    }

    public final void C4() {
        q18.a.post(new Runnable() { // from class: o.mp8
            @Override // java.lang.Runnable
            public final void run() {
                VideoPlaybackFragment.D4(VideoPlaybackFragment.this);
            }
        });
    }

    @Override // o.he3
    public void D(Intent intent) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        cr3.f(intent, "intent");
        if (cr3.a("phoenix.intent.action.CLEAR_TOP", intent.getAction())) {
            return;
        }
        v4(intent);
        if (intent.getData() == null) {
            ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("intent is invalid. intent: " + dq3.a(intent)));
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.onBackPressed();
                return;
            }
            return;
        }
        this.p = intent.getStringExtra("playlistUrl");
        Uri data = intent.getData();
        String str9 = null;
        if (data != null) {
            str = data.getQueryParameter("url");
        } else {
            str = null;
        }
        this.f451o = str;
        if (TextUtils.isEmpty(str) && !TextUtils.isEmpty(this.p)) {
            if (W3(intent) == null) {
                ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("playlist url is invalid. intent: " + dq3.a(intent)));
                FragmentActivity activity2 = getActivity();
                if (activity2 != null) {
                    activity2.onBackPressed();
                }
            }
            B3(1920, 1080);
        } else if (TextUtils.isEmpty(this.f451o)) {
            ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("videoUrl is invalid. intent: " + dq3.a(intent)));
            FragmentActivity activity3 = getActivity();
            if (activity3 != null) {
                activity3.onBackPressed();
            }
        } else if (this.D == null) {
            ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("playbackControl == null "));
            FragmentActivity activity4 = getActivity();
            if (activity4 != null) {
                activity4.onBackPressed();
            }
        } else {
            Uri data2 = intent.getData();
            if (data2 != null) {
                str2 = data2.getQueryParameter("feedSourceId");
            } else {
                str2 = null;
            }
            this.w = str2;
            if (data2 != null) {
                str3 = data2.getQueryParameter("specialId");
            } else {
                str3 = null;
            }
            this.x = str3;
            VideoDetailInfo videoDetailInfo = new VideoDetailInfo();
            videoDetailInfo.n = this.f451o;
            if (data2 != null) {
                str4 = data2.getQueryParameter(IntentUtil.KEY_SNAPTUBE_VIDEO_ID);
            } else {
                str4 = null;
            }
            this.v = str4;
            videoDetailInfo.b = str4;
            if (data2 != null) {
                str5 = data2.getQueryParameter(IntentUtil.SERVER_TAG);
            } else {
                str5 = null;
            }
            this.y = str5;
            videoDetailInfo.h = str5;
            videoDetailInfo.c = this.p;
            if (data2 != null) {
                str6 = data2.getQueryParameter("refer_url");
            } else {
                str6 = null;
            }
            videoDetailInfo.O = str6;
            if (data2 != null) {
                str7 = data2.getQueryParameter("card_pos");
            } else {
                str7 = null;
            }
            videoDetailInfo.T = str7;
            String stringExtra = intent.getStringExtra(IntentUtil.POS);
            videoDetailInfo.g = stringExtra;
            videoDetailInfo.P = intent.getStringExtra("query");
            videoDetailInfo.Q = intent.getStringExtra("query_from");
            videoDetailInfo.S = intent.getStringExtra("title");
            videoDetailInfo.R = this.p;
            videoDetailInfo.E0 = intent.getStringExtra("music_video_type");
            if (TextUtils.isEmpty(videoDetailInfo.g)) {
                if (data2 != null) {
                    stringExtra = data2.getQueryParameter(IntentUtil.POS);
                } else {
                    stringExtra = null;
                }
                videoDetailInfo.g = stringExtra;
                hl1 hl1Var = this.G;
                if (hl1Var != null) {
                    hl1Var.d(!TextUtils.isEmpty(stringExtra));
                }
            }
            if (TextUtils.isEmpty(this.s)) {
                this.s = stringExtra;
            }
            String stringExtra2 = intent.getStringExtra(IntentUtil.COVER_URL);
            this.A = stringExtra2;
            videoDetailInfo.q = stringExtra2;
            String stringExtra3 = intent.getStringExtra(IntentUtil.VIDEO_TITLE);
            this.u = stringExtra3;
            videoDetailInfo.l = stringExtra3;
            String stringExtra4 = intent.getStringExtra(IntentUtil.DURATION);
            if (stringExtra4 == null) {
                str8 = MBridgeConstans.ENDCARD_URL_TYPE_PL;
            } else {
                str8 = stringExtra4;
            }
            videoDetailInfo.p = str8;
            String stringExtra5 = intent.getStringExtra("creatorId");
            this.F = stringExtra5;
            videoDetailInfo.f = stringExtra5;
            String stringExtra6 = intent.getStringExtra("report_meta");
            this.z = stringExtra6;
            videoDetailInfo.r = stringExtra6;
            if (intent.hasExtra("subtitle")) {
                videoDetailInfo.c("subtitle", intent.getStringExtra("subtitle"));
            }
            boolean z = false;
            if (intent.hasExtra("push_title")) {
                videoDetailInfo.c("push_title", intent.getStringExtra("push_title"));
                videoDetailInfo.c("push_campaign_id", intent.getStringExtra("push_campaign_id"));
                videoDetailInfo.c("platform", intent.getStringExtra("platform"));
                videoDetailInfo.c("push_crowd_type", intent.getStringExtra("push_crowd_type"));
                if (intent.hasExtra("is_preload")) {
                    videoDetailInfo.c("is_preload", Boolean.valueOf(intent.getBooleanExtra("is_preload", false)));
                }
                if (intent.hasExtra("push_click_time")) {
                    videoDetailInfo.B0 = intent.getLongExtra("push_click_time", 0L);
                }
                if (intent.hasExtra("push_subtype")) {
                    videoDetailInfo.c("push_subtype", intent.getStringExtra("push_subtype"));
                }
            }
            long longExtra = intent.getLongExtra("start_position", 0L);
            long longExtra2 = intent.getLongExtra("end_position", 0L);
            if (longExtra2 == 0) {
                longExtra2 = e08.z(stringExtra4);
            }
            videoDetailInfo.M = longExtra;
            videoDetailInfo.N = longExtra2;
            this.B = intent.getStringExtra("share_channel");
            this.C = intent.getStringExtra("playlist_video_count");
            String stringExtra7 = intent.getStringExtra("author");
            if (stringExtra7 == null) {
                stringExtra7 = this.B;
            }
            videoDetailInfo.k = stringExtra7;
            boolean booleanExtra = intent.getBooleanExtra("windowPlayable", true);
            FloatingVideoBehavior floatingVideoBehavior = (FloatingVideoBehavior) n90.a(D3().h.b());
            if (floatingVideoBehavior != null) {
                floatingVideoBehavior.t0(booleanExtra);
            }
            if (TextUtils.isEmpty(videoDetailInfo.q)) {
                ProductionEnv.w("VideoPlaybackFragment", "video cover not found. intent: " + dq3.a(intent));
            }
            if (TextUtils.isEmpty(videoDetailInfo.l)) {
                ProductionEnv.w("VideoPlaybackFragment", "video title not found. intent: " + dq3.a(intent));
            }
            if (TextUtils.isEmpty(videoDetailInfo.g)) {
                ProductionEnv.w("VideoPlaybackFragment", "video position_source not found. intent: " + dq3.a(intent));
            }
            int intExtra = intent.getIntExtra("width", 1920);
            this.g = intExtra;
            videoDetailInfo.w = intExtra;
            int intExtra2 = intent.getIntExtra("height", 1080);
            this.f = intExtra2;
            videoDetailInfo.x = intExtra2;
            this.r = videoDetailInfo;
            VideoPlaybackController videoPlaybackController = this.D;
            if (videoPlaybackController != null) {
                videoPlaybackController.F2(videoDetailInfo, this.w);
            }
            boolean booleanExtra2 = intent.getBooleanExtra("auto_download", false);
            this.q = booleanExtra2;
            if (booleanExtra2) {
                C4();
            }
            Q4();
            VideoPlaybackController videoPlaybackController2 = this.D;
            if (videoPlaybackController2 != null) {
                videoPlaybackController2.X0();
            }
            V3(intent);
            FragmentActivity activity5 = getActivity();
            if (activity5 != null) {
                z = WindowPlayUtils.f(activity5);
            }
            VideoPlaybackController videoPlaybackController3 = this.D;
            if ((videoPlaybackController3 == null || !videoPlaybackController3.q1()) && !z) {
                B3(this.g, this.f);
            }
            VideoHistoryStackManager videoHistoryStackManager = VideoHistoryStackManager.a;
            VideoPlaybackController videoPlaybackController4 = this.D;
            if (videoPlaybackController4 != null) {
                str9 = videoPlaybackController4.U0();
            }
            videoHistoryStackManager.g(str9, intent);
        }
    }

    public final bt2 D3() {
        bt2 bt2Var = this.R;
        cr3.c(bt2Var);
        return bt2Var;
    }

    public final String E3() {
        int hashCode = hashCode();
        return "VideoPlaybackFragment#" + hashCode;
    }

    public final VideoPlaybackFragment$fragmentLifecycleCallback$2.a F3() {
        return (VideoPlaybackFragment$fragmentLifecycleCallback$2.a) this.B0.getValue();
    }

    public final void F4() {
        try {
            o4();
            if (this.A != null) {
                ImageLoaderWrapper.c().b(getContext()).o(this.A).g(D3().h.c);
            }
        } catch (Exception e2) {
            ProductionEnv.errorLog("VideoPlaybackFragment", e2);
        }
    }

    @Override // com.snaptube.base.BaseFragment
    public UiDarkConfig G2() {
        return new UiDarkConfig(new tu2() { // from class: com.snaptube.premium.playback.detail.VideoPlaybackFragment$getUiDarkConfig$1
            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                return Boolean.TRUE;
            }
        }, null, null, null, 14, null);
    }

    public final VideoFrameFlyInAnimator.a G3() {
        return (VideoFrameFlyInAnimator.a) this.V.getValue();
    }

    public final void G4() {
        try {
            ProgressBar progressBar = D3().h.n;
            cr3.e(progressBar, "binding.playerContainer.youtubeLoadingProgressBar");
            ViewExtKt.g(progressBar, true);
        } catch (Exception e2) {
            ProductionEnv.errorLog("VideoPlaybackFragment", e2);
        }
    }

    public final iu2 H3() {
        return (iu2) this.w0.getValue();
    }

    public final void H4(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, boolean z2) {
        String str8;
        FragmentActivity activity = getActivity();
        if ((activity != null && activity.isFinishing()) || TextUtils.isEmpty(str)) {
            return;
        }
        String N3 = N3();
        VideoPlaybackController videoPlaybackController = this.D;
        if (videoPlaybackController != null && videoPlaybackController.b1()) {
            str8 = "full_screen_playbacK";
        } else {
            str8 = "expo";
        }
        String str9 = str8;
        if (TextUtils.isEmpty(this.C)) {
            Fragment fragment = this.n;
            if (fragment instanceof YtbVideoDetailsFragment) {
                cr3.d(fragment, "null cannot be cast to non-null type com.snaptube.premium.activity.YtbVideoDetailsFragment");
                if (((YtbVideoDetailsFragment) fragment).C5() != null) {
                    Fragment fragment2 = this.n;
                    cr3.d(fragment2, "null cannot be cast to non-null type com.snaptube.premium.activity.YtbVideoDetailsFragment");
                    this.C = ((YtbVideoDetailsFragment) fragment2).C5().n0();
                }
            }
        }
        if (TextUtils.isEmpty(this.B)) {
            Fragment fragment3 = this.n;
            if (fragment3 instanceof YtbVideoDetailsFragment) {
                cr3.d(fragment3, "null cannot be cast to non-null type com.snaptube.premium.activity.YtbVideoDetailsFragment");
                if (((YtbVideoDetailsFragment) fragment3).C5() != null) {
                    Fragment fragment4 = this.n;
                    cr3.d(fragment4, "null cannot be cast to non-null type com.snaptube.premium.activity.YtbVideoDetailsFragment");
                    this.B = ((YtbVideoDetailsFragment) fragment4).C5().m0();
                }
            }
        }
        SharePopupFragment.r3(getContext(), N3, str, str2, str3, str4, str5, str6, str7, this.F, null, this.z, str9, "", false, null, -1, this.C, this.B, J3(), z, z2);
    }

    @Override // o.fe3
    public void I() {
        B4(this, false, false, 3, null);
    }

    public final sh5 I3() {
        String str;
        if (k() == null || this.r == null) {
            return null;
        }
        VideoPlaybackController k = k();
        cr3.c(k);
        String L0 = k.L0();
        VideoPlaybackController k2 = k();
        cr3.c(k2);
        String E0 = k2.E0();
        VideoDetailInfo videoDetailInfo = this.r;
        cr3.c(videoDetailInfo);
        if (videoDetailInfo.H != null) {
            VideoDetailInfo videoDetailInfo2 = this.r;
            cr3.c(videoDetailInfo2);
            if (videoDetailInfo2.H.c() != null) {
                VideoDetailInfo videoDetailInfo3 = this.r;
                cr3.c(videoDetailInfo3);
                str = videoDetailInfo3.H.c();
                String str2 = str;
                if (L0 == null && E0 != null) {
                    VideoDetailInfo videoDetailInfo4 = this.r;
                    cr3.c(videoDetailInfo4);
                    if (videoDetailInfo4.n == null) {
                        return null;
                    }
                    VideoDetailInfo videoDetailInfo5 = this.r;
                    cr3.c(videoDetailInfo5);
                    String str3 = videoDetailInfo5.n;
                    cr3.e(str3, "video!!.videoUrl");
                    return new sh5(str3, L0, E0, str2, 0L, null, 0L, 0L, null, null, 0L, false, 4080, null);
                }
            }
        }
        str = this.B;
        String str22 = str;
        return L0 == null ? null : null;
    }

    public final void I4() {
        String str;
        Bundle arguments = getArguments();
        VideoPlayInfo videoPlayInfo = null;
        if (arguments != null) {
            str = arguments.getString("key_history_id");
        } else {
            str = null;
        }
        zn8.a aVar = zn8.a;
        VideoPlaybackController videoPlaybackController = this.D;
        if (videoPlaybackController != null) {
            videoPlayInfo = videoPlaybackController.M0();
        }
        aVar.b(str, videoPlayInfo);
    }

    @Override // o.he3
    public void J() {
        jw5.a(N3());
    }

    @Override // o.s93
    public int J1() {
        return R.id.layout;
    }

    public final c J3() {
        return (c) this.v0.getValue();
    }

    public final void J4() {
        VideoPlaybackController.BackPlayMode backPlayMode;
        if (!com.snaptube.premium.minibar.c.a.m()) {
            return;
        }
        VideoPlaybackController videoPlaybackController = this.D;
        if ((videoPlaybackController == null || videoPlaybackController.h1()) && !TextUtils.isEmpty(Config.E0()) && I3() != null) {
            VideoPlaybackController videoPlaybackController2 = this.D;
            String str = null;
            if (videoPlaybackController2 != null) {
                backPlayMode = videoPlaybackController2.C0();
            } else {
                backPlayMode = null;
            }
            if (backPlayMode == VideoPlaybackController.BackPlayMode.IN_WINDOW) {
                return;
            }
            String E0 = Config.E0();
            sh5 I3 = I3();
            if (I3 != null) {
                str = I3.j();
            }
            if (!cr3.a(E0, str)) {
                return;
            }
            q4();
        }
    }

    public final String K3(String str) {
        if (str == null) {
            return "";
        }
        String i = og8.i(str, "url");
        cr3.e(i, "getQueryParameter(\n     …ntent.Extra.KEY_URL\n    )");
        return i;
    }

    public final boolean K4() {
        ih3 ih3Var = this.l;
        if (ih3Var != null && ih3Var.d()) {
            if (YtbLoginStatusHelper.l() && FragmentKt.d(this)) {
                DialogHelper.Companion companion = DialogHelper.a;
                Context requireContext = requireContext();
                cr3.e(requireContext, "requireContext()");
                companion.r(requireContext, null, R.string.not_now, true, null, null, true, "youtube_other");
            }
            return false;
        }
        NavigationManager.h1(getContext(), "from_comment");
        return true;
    }

    public final String L3() {
        String m = com.snaptube.premium.share.c.m(com.snaptube.premium.share.c.f(this.s, "playlist_detail"));
        cr3.e(m, "trimPath(ShareLogger.joi…, C.POS_LAY_LIST_DETAIL))");
        return m;
    }

    public final void L4(boolean z) {
        if (z) {
            D3().k.setVisibility(8);
            D3().b.setVisibility(8);
            z2(this.g, this.f);
        } else {
            D3().k.setVisibility(0);
            D3().b.setVisibility(0);
            B3(this.g, this.f);
        }
        VideoPlaybackController videoPlaybackController = this.D;
        if (videoPlaybackController != null) {
            videoPlaybackController.v1(z);
        }
        O4();
    }

    public final String M3() {
        String str = this.A;
        if (str == null) {
            VideoDetailInfo videoDetailInfo = this.r;
            if (videoDetailInfo != null) {
                return videoDetailInfo.q;
            }
            return null;
        }
        return str;
    }

    public final void M4(int i, int i2) {
        z2(i, i2);
        hl1 hl1Var = this.G;
        if (hl1Var != null) {
            hl1Var.g(this.f451o);
        }
    }

    @Override // o.lh3
    public void N(VideoDetailInfo videoDetailInfo) {
        String str;
        cr3.f(videoDetailInfo, "detailInfo");
        if (!TextUtils.isEmpty(videoDetailInfo.l)) {
            t4(IntentUtil.VIDEO_TITLE, videoDetailInfo.l);
            if (TextUtils.isEmpty(this.u)) {
                str = videoDetailInfo.l;
            } else {
                str = this.u;
            }
            this.u = str;
            VideoPlaybackController videoPlaybackController = this.D;
            if (videoPlaybackController != null) {
                videoPlaybackController.G2(videoDetailInfo.l);
            }
        }
    }

    public final void N4() {
        Dialog dialog;
        YtbVideoAboutFragment ytbVideoAboutFragment;
        YtbVideoAboutFragment ytbVideoAboutFragment2 = this.y0;
        if (ytbVideoAboutFragment2 != null && (dialog = ytbVideoAboutFragment2.getDialog()) != null && dialog.isShowing() && (ytbVideoAboutFragment = this.y0) != null) {
            ytbVideoAboutFragment.dismiss();
        }
    }

    public final Handler O3() {
        return (Handler) this.W.getValue();
    }

    public final void O4() {
        boolean z;
        Fragment fragment;
        com.snaptube.premium.batch_download.a aVar;
        BatchVideoSelectManager V1;
        FragmentActivity activity;
        boolean z2 = false;
        if (WindowPlayUtils.h() && (activity = getActivity()) != null) {
            z = activity.isInPictureInPictureMode();
        } else {
            z = false;
        }
        if (!z) {
            VideoPlaybackController videoPlaybackController = this.D;
            if (videoPlaybackController != null && videoPlaybackController.c1()) {
                z2 = true;
            }
            if (!z2) {
                Fragment fragment2 = this.n;
                if (fragment2 instanceof YtbVideoDetailsFragment) {
                    cr3.d(fragment2, "null cannot be cast to non-null type com.snaptube.premium.activity.YtbVideoDetailsFragment");
                    fragment = ((YtbVideoDetailsFragment) fragment2).A5();
                } else {
                    fragment = null;
                }
                if ((fragment instanceof com.snaptube.premium.batch_download.a) && (V1 = (aVar = (com.snaptube.premium.batch_download.a) fragment).V1()) != null) {
                    V1.E0(getActivity(), aVar);
                    return;
                }
                return;
            }
        }
        D3().c.setVisibility(8);
    }

    public final void P4(boolean z) {
        int i;
        FrameLayout frameLayout = D3().f;
        if (z && !TextUtils.isEmpty(this.p)) {
            i = getResources().getDimensionPixelSize(R.dimen.playlist_head_panel_height);
        } else {
            i = 0;
        }
        frameLayout.setPadding(0, i, 0, 0);
    }

    public final Runnable Q3() {
        return (Runnable) this.X.getValue();
    }

    public final void Q4() {
        BasePlayerView J0;
        VideoPlaybackController k;
        if (TextUtils.isEmpty(this.A)) {
            return;
        }
        if (!getIntent().getBooleanExtra("key_from_pip", false) && (k = k()) != null && k.h1()) {
            return;
        }
        VideoPlaybackController k2 = k();
        if (k2 != null && (J0 = k2.J0()) != null) {
            J0.E(true);
        }
        VideoPlaybackController k3 = k();
        if (k3 != null) {
            k3.f2(this.A);
        }
    }

    public final void R3(Intent intent) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        if (cr3.a("phoenix.intent.action.CLEAR_TOP", intent.getAction())) {
            return;
        }
        if (intent.getData() == null) {
            ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("intent is invalid. intent: " + dq3.a(intent)));
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.onBackPressed();
                return;
            }
            return;
        }
        this.p = intent.getStringExtra("playlistUrl");
        Uri data = intent.getData();
        String str15 = null;
        if (data != null) {
            str = data.getQueryParameter("url");
        } else {
            str = null;
        }
        this.f451o = str;
        this.A = intent.getStringExtra(IntentUtil.COVER_URL);
        String stringExtra = intent.getStringExtra("query");
        String stringExtra2 = intent.getStringExtra("query_from");
        String str16 = "";
        if (TextUtils.isEmpty(this.f451o) && !TextUtils.isEmpty(this.p)) {
            String i = el1.i(this.p);
            if (i != null && i.length() != 0) {
                String stringExtra3 = intent.getStringExtra(IntentUtil.POS);
                if (!TextUtils.isEmpty(stringExtra3)) {
                    i = og8.a(i, IntentUtil.POS, stringExtra3);
                }
                YtbPlaylistFragment ytbPlaylistFragment = new YtbPlaylistFragment();
                ytbPlaylistFragment.j5(i).f5(false);
                VideoDetailInfo videoDetailInfo = this.r;
                if (videoDetailInfo == null) {
                    videoDetailInfo = com.snaptube.premium.playback.detail.b.a.a(intent);
                }
                String str17 = this.t;
                String str18 = this.f451o;
                if (videoDetailInfo != null) {
                    str10 = videoDetailInfo.l;
                } else {
                    str10 = null;
                }
                if (str10 == null) {
                    str11 = "";
                } else {
                    str11 = str10;
                }
                if (videoDetailInfo != null) {
                    str15 = videoDetailInfo.g;
                }
                if (str15 == null) {
                    str12 = "";
                } else {
                    str12 = str15;
                }
                if (videoDetailInfo == null || (str14 = videoDetailInfo.S) == null) {
                    str13 = "";
                } else {
                    str13 = str14;
                }
                ytbPlaylistFragment.f6(str17, str18, stringExtra, stringExtra2, str11, str12, str13);
                if (TextUtils.isEmpty(this.f451o) && !TextUtils.isEmpty(this.p)) {
                    ytbPlaylistFragment.g6(new d(ytbPlaylistFragment));
                }
                getChildFragmentManager().beginTransaction().replace(R.id.playlist, ytbPlaylistFragment, "playlist").commitAllowingStateLoss();
                return;
            }
            ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("playlist url is invalid. intent: " + dq3.a(intent)));
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.onBackPressed();
            }
        } else if (TextUtils.isEmpty(this.f451o)) {
            ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("videoUrl is invalid. intent: " + dq3.a(intent)));
            FragmentActivity activity3 = getActivity();
            if (activity3 != null) {
                activity3.onBackPressed();
            }
        } else {
            Uri data2 = intent.getData();
            if (data2 != null) {
                str2 = data2.getQueryParameter("feedSourceId");
            } else {
                str2 = null;
            }
            this.w = str2;
            if (data2 != null) {
                str3 = data2.getQueryParameter("specialId");
            } else {
                str3 = null;
            }
            this.x = str3;
            VideoDetailInfo videoDetailInfo2 = new VideoDetailInfo();
            videoDetailInfo2.n = this.f451o;
            if (data2 != null) {
                str4 = data2.getQueryParameter(IntentUtil.KEY_SNAPTUBE_VIDEO_ID);
            } else {
                str4 = null;
            }
            this.v = str4;
            videoDetailInfo2.b = str4;
            if (data2 != null) {
                str5 = data2.getQueryParameter(IntentUtil.SERVER_TAG);
            } else {
                str5 = null;
            }
            this.y = str5;
            videoDetailInfo2.h = str5;
            videoDetailInfo2.c = this.p;
            if (data2 != null) {
                str6 = data2.getQueryParameter("refer_url");
            } else {
                str6 = null;
            }
            videoDetailInfo2.O = str6;
            if (data2 != null) {
                str7 = data2.getQueryParameter("card_pos");
            } else {
                str7 = null;
            }
            videoDetailInfo2.T = str7;
            String stringExtra4 = intent.getStringExtra(IntentUtil.POS);
            videoDetailInfo2.g = stringExtra4;
            videoDetailInfo2.P = stringExtra;
            videoDetailInfo2.Q = stringExtra2;
            videoDetailInfo2.S = intent.getStringExtra("title");
            videoDetailInfo2.R = this.p;
            videoDetailInfo2.E0 = intent.getStringExtra("music_video_type");
            if (TextUtils.isEmpty(videoDetailInfo2.g)) {
                if (data2 != null) {
                    stringExtra4 = data2.getQueryParameter(IntentUtil.POS);
                } else {
                    stringExtra4 = null;
                }
                videoDetailInfo2.g = stringExtra4;
                hl1 hl1Var = this.G;
                if (hl1Var != null) {
                    hl1Var.d(!TextUtils.isEmpty(stringExtra4));
                }
            }
            if (TextUtils.isEmpty(this.s)) {
                this.s = stringExtra4;
            }
            videoDetailInfo2.q = this.A;
            String stringExtra5 = intent.getStringExtra(IntentUtil.VIDEO_TITLE);
            this.u = stringExtra5;
            videoDetailInfo2.l = stringExtra5;
            String stringExtra6 = intent.getStringExtra(IntentUtil.DURATION);
            if (stringExtra6 == null) {
                str8 = MBridgeConstans.ENDCARD_URL_TYPE_PL;
            } else {
                str8 = stringExtra6;
            }
            videoDetailInfo2.p = str8;
            String stringExtra7 = intent.getStringExtra("creatorId");
            this.F = stringExtra7;
            videoDetailInfo2.f = stringExtra7;
            String stringExtra8 = intent.getStringExtra("report_meta");
            this.z = stringExtra8;
            videoDetailInfo2.r = stringExtra8;
            if (intent.hasExtra("subtitle")) {
                videoDetailInfo2.c("subtitle", intent.getStringExtra("subtitle"));
            }
            if (intent.hasExtra("push_title")) {
                videoDetailInfo2.c("push_title", intent.getStringExtra("push_title"));
                videoDetailInfo2.c("push_campaign_id", intent.getStringExtra("push_campaign_id"));
                videoDetailInfo2.c("platform", intent.getStringExtra("platform"));
                videoDetailInfo2.c("push_crowd_type", intent.getStringExtra("push_crowd_type"));
                if (intent.hasExtra("is_preload")) {
                    videoDetailInfo2.c("is_preload", Boolean.valueOf(intent.getBooleanExtra("is_preload", false)));
                }
                if (intent.hasExtra("push_click_time")) {
                    videoDetailInfo2.B0 = intent.getLongExtra("push_click_time", 0L);
                }
                if (intent.hasExtra("push_subtype")) {
                    videoDetailInfo2.c("push_subtype", intent.getStringExtra("push_subtype"));
                }
            }
            long longExtra = intent.getLongExtra("start_position", 0L);
            long longExtra2 = intent.getLongExtra("end_position", 0L);
            if (longExtra2 == 0) {
                longExtra2 = e08.z(stringExtra6);
            }
            videoDetailInfo2.M = longExtra;
            videoDetailInfo2.N = longExtra2;
            this.B = intent.getStringExtra("share_channel");
            this.C = intent.getStringExtra("playlist_video_count");
            String stringExtra9 = intent.getStringExtra("author");
            if (stringExtra9 == null) {
                stringExtra9 = this.B;
            }
            videoDetailInfo2.k = stringExtra9;
            if (TextUtils.isEmpty(videoDetailInfo2.q)) {
                ProductionEnv.w("VideoPlaybackFragment", "video cover not found. intent: " + dq3.a(intent));
            }
            if (TextUtils.isEmpty(videoDetailInfo2.l)) {
                ProductionEnv.w("VideoPlaybackFragment", "video title not found. intent: " + dq3.a(intent));
            }
            if (TextUtils.isEmpty(videoDetailInfo2.g)) {
                ProductionEnv.w("VideoPlaybackFragment", "video position_source not found. intent: " + dq3.a(intent));
            }
            int intExtra = intent.getIntExtra("width", 1920);
            this.g = intExtra;
            videoDetailInfo2.w = intExtra;
            int intExtra2 = intent.getIntExtra("height", 1080);
            this.f = intExtra2;
            videoDetailInfo2.x = intExtra2;
            this.r = videoDetailInfo2;
            VideoPlaybackController videoPlaybackController = this.D;
            if (videoPlaybackController != null) {
                videoPlaybackController.F2(videoDetailInfo2, null);
            }
            this.t = el1.d(intent);
            if (el1.i(this.p) == null) {
                tm8.a aVar = tm8.a;
                String str19 = this.t;
                cr3.c(str19);
                String str20 = this.f451o;
                cr3.c(str20);
                VideoDetailInfo videoDetailInfo3 = this.r;
                if (videoDetailInfo3 != null) {
                    str9 = videoDetailInfo3.l;
                } else {
                    str9 = null;
                }
                if (str9 == null) {
                    str9 = "";
                }
                if (videoDetailInfo3 != null) {
                    str15 = videoDetailInfo3.g;
                }
                if (str15 != null) {
                    str16 = str15;
                }
                this.n = aVar.a(str19, str20, str9, str16);
                FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
                Fragment fragment = this.n;
                cr3.c(fragment);
                beginTransaction.replace(R.id.listView, fragment).commitAllowingStateLoss();
            }
        }
    }

    public final void S3(Intent intent) {
        String str;
        ActionBar actionBar;
        if (this.D == null) {
            ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("playbackControl == null "));
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.onBackPressed();
                return;
            }
            return;
        }
        boolean booleanExtra = intent.getBooleanExtra("windowPlayable", true);
        FloatingVideoBehavior floatingVideoBehavior = (FloatingVideoBehavior) n90.a(D3().h.b());
        if (floatingVideoBehavior != null) {
            floatingVideoBehavior.t0(booleanExtra);
        }
        VideoPlaybackController videoPlaybackController = this.D;
        if (videoPlaybackController != null) {
            videoPlaybackController.F2(this.r, this.w);
        }
        VideoPlaybackController videoPlaybackController2 = this.D;
        if (videoPlaybackController2 != null) {
            videoPlaybackController2.X0();
        }
        u4();
        YtbPlaylistFragment ytbPlaylistFragment = (YtbPlaylistFragment) getChildFragmentManager().findFragmentByTag("playlist");
        if (ytbPlaylistFragment != null && el1.g(this.p, K3(ytbPlaylistFragment.m()))) {
            getChildFragmentManager().executePendingTransactions();
            ytbPlaylistFragment.p6(this.t, this.f451o, this.r);
        } else {
            W3(intent);
        }
        getChildFragmentManager().executePendingTransactions();
        B3(this.g, this.f);
        VideoHistoryStackManager videoHistoryStackManager = VideoHistoryStackManager.a;
        VideoPlaybackController videoPlaybackController3 = this.D;
        if (videoPlaybackController3 != null) {
            str = videoPlaybackController3.U0();
        } else {
            str = null;
        }
        videoHistoryStackManager.g(str, intent);
        boolean booleanExtra2 = intent.getBooleanExtra("auto_download", false);
        this.q = booleanExtra2;
        if (booleanExtra2) {
            C4();
        }
        Q4();
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (actionBar = activity2.getActionBar()) != null) {
            actionBar.hide();
        }
    }

    public final void T3(Intent intent) {
        requireView().findViewById(R.id.playlist).setVisibility(0);
        P4(true);
        B3(this.g, this.f);
        F4();
    }

    public final void U3() {
        try {
            this.z0.removeMessages(1000);
            ProgressBar progressBar = D3().h.n;
            cr3.e(progressBar, "binding.playerContainer.youtubeLoadingProgressBar");
            ViewExtKt.g(progressBar, false);
            ImageView imageView = D3().h.c;
            cr3.e(imageView, "binding.playerContainer.cover");
            ViewExtKt.g(imageView, false);
        } catch (Exception e2) {
            ProductionEnv.errorLog("VideoPlaybackFragment", e2);
        }
    }

    public final void V3(Intent intent) {
        String str;
        ActionBar actionBar;
        u4();
        FragmentActivity activity = getActivity();
        if (activity != null && (actionBar = activity.getActionBar()) != null) {
            actionBar.hide();
        }
        this.t = el1.d(intent);
        if (el1.i(this.p) == null) {
            tm8.a aVar = tm8.a;
            String str2 = this.t;
            cr3.c(str2);
            String str3 = this.f451o;
            cr3.c(str3);
            VideoDetailInfo videoDetailInfo = this.r;
            String str4 = null;
            if (videoDetailInfo != null) {
                str = videoDetailInfo.l;
            } else {
                str = null;
            }
            String str5 = "";
            if (str == null) {
                str = "";
            }
            if (videoDetailInfo != null) {
                str4 = videoDetailInfo.g;
            }
            if (str4 != null) {
                str5 = str4;
            }
            this.n = aVar.a(str2, str3, str, str5);
            FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
            Fragment fragment = this.n;
            cr3.c(fragment);
            beginTransaction.replace(R.id.listView, fragment).commitAllowingStateLoss();
        }
        YtbPlaylistFragment ytbPlaylistFragment = (YtbPlaylistFragment) getChildFragmentManager().findFragmentByTag("playlist");
        if (ytbPlaylistFragment != null && el1.g(this.p, K3(ytbPlaylistFragment.m()))) {
            getChildFragmentManager().executePendingTransactions();
            ytbPlaylistFragment.p6(this.t, this.f451o, this.r);
        } else {
            W3(intent);
        }
        getChildFragmentManager().executePendingTransactions();
        r3();
    }

    public final YtbPlaylistFragment W3(Intent intent) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String i = el1.i(this.p);
        String str6 = null;
        if (i != null) {
            String stringExtra = intent.getStringExtra(IntentUtil.POS);
            if (!TextUtils.isEmpty(stringExtra)) {
                i = og8.a(i, IntentUtil.POS, stringExtra);
            }
            requireView().findViewById(R.id.playlist).setVisibility(0);
            P4(true);
            YtbPlaylistFragment ytbPlaylistFragment = new YtbPlaylistFragment();
            ytbPlaylistFragment.j5(i).f5(false);
            String stringExtra2 = intent.getStringExtra("query");
            String stringExtra3 = intent.getStringExtra("query_from");
            VideoDetailInfo videoDetailInfo = this.r;
            if (videoDetailInfo == null) {
                videoDetailInfo = com.snaptube.premium.playback.detail.b.a.a(intent);
            }
            String str7 = this.t;
            String str8 = this.f451o;
            if (videoDetailInfo != null) {
                str = videoDetailInfo.l;
            } else {
                str = null;
            }
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            if (videoDetailInfo != null) {
                str6 = videoDetailInfo.g;
            }
            if (str6 == null) {
                str3 = "";
            } else {
                str3 = str6;
            }
            if (videoDetailInfo == null || (str5 = videoDetailInfo.S) == null) {
                str4 = "";
            } else {
                str4 = str5;
            }
            ytbPlaylistFragment.f6(str7, str8, stringExtra2, stringExtra3, str2, str3, str4);
            if (TextUtils.isEmpty(this.f451o) && !TextUtils.isEmpty(this.p)) {
                ytbPlaylistFragment.g6(new f(ytbPlaylistFragment));
            }
            getChildFragmentManager().beginTransaction().replace(R.id.playlist, ytbPlaylistFragment, "playlist").commitAllowingStateLoss();
            return ytbPlaylistFragment;
        }
        requireView().findViewById(R.id.playlist).setVisibility(8);
        P4(false);
        return null;
    }

    public final boolean Y3() {
        if (getResources().getConfiguration().orientation == 1) {
            return true;
        }
        return false;
    }

    public final void Z3() {
        yv6 yv6Var;
        nt8 nt8Var = this.n;
        if (nt8Var == null) {
            nt8Var = z3();
        }
        if (nt8Var instanceof yv6) {
            yv6Var = (yv6) nt8Var;
        } else {
            yv6Var = null;
        }
        if (yv6Var != null) {
            yv6Var.T0();
        }
    }

    @Override // com.snaptube.exoplayer.impl.a.c
    public void a(int i, int i2) {
        VideoPlaybackController videoPlaybackController;
        if (i != 0 && i2 != 0) {
            if (this.g * i2 != this.f * i && ((videoPlaybackController = this.D) == null || !videoPlaybackController.q1())) {
                B3(i, i2);
            }
            this.g = i;
            this.f = i2;
            o3(i, i2);
            VideoPlaybackController videoPlaybackController2 = this.D;
            if (videoPlaybackController2 != null) {
                videoPlaybackController2.e2(this.g, this.f);
            }
            t4("width", Integer.valueOf(this.g));
            t4("height", Integer.valueOf(this.f));
        }
    }

    public final void a4() {
        boolean z;
        String str;
        VideoPlayInfo M0;
        qf7 K0;
        pe3 q;
        d4(true);
        Context context = getContext();
        String str2 = this.f451o;
        VideoPlaybackController videoPlaybackController = this.D;
        if (videoPlaybackController != null && (K0 = videoPlaybackController.K0()) != null && (q = K0.q()) != null) {
            z = q.T();
        } else {
            z = false;
        }
        VideoPlaybackController videoPlaybackController2 = this.D;
        if (videoPlaybackController2 != null && (M0 = videoPlaybackController2.M0()) != null) {
            str = M0.getHistoryId();
        } else {
            str = null;
        }
        NavigationManager.R0(context, str2, z, str, this.f, this.g, this.A);
    }

    @Override // o.y93
    public void b2(View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        hl1 hl1Var = this.G;
        if (hl1Var != null) {
            hl1Var.b(view);
        }
        hl1 hl1Var2 = this.G;
        if (hl1Var2 != null) {
            hl1Var2.a(this.f451o);
        }
    }

    public final void c4(boolean z) {
        VideoPlaybackController videoPlaybackController;
        BasePlayerView J0;
        VideoPlaybackController videoPlaybackController2 = this.D;
        if (videoPlaybackController2 != null && (J0 = videoPlaybackController2.J0()) != null) {
            J0.setGestureControlMode(BasePlayerView.GestureControlMode.ENABLE);
        }
        if (z) {
            VideoPlaybackController videoPlaybackController3 = this.D;
            if (videoPlaybackController3 != null && videoPlaybackController3.a1()) {
                if (!Y3()) {
                    this.K = true;
                }
            } else if (Y3()) {
                this.K = true;
            }
        }
        D3().j.getLayoutParams().height = D3().d.getHeight();
        D3().j.requestLayout();
        VideoPlaybackController videoPlaybackController4 = this.D;
        BasePlayerView basePlayerView = null;
        if (videoPlaybackController4 != null && videoPlaybackController4.a1() && (videoPlaybackController = this.D) != null && videoPlaybackController.i1()) {
            iu2 H3 = H3();
            VideoPlaybackController videoPlaybackController5 = this.D;
            if (videoPlaybackController5 != null) {
                basePlayerView = videoPlaybackController5.J0();
            }
            H3.c(basePlayerView, z);
            return;
        }
        iu2 H32 = H3();
        VideoPlaybackController videoPlaybackController6 = this.D;
        if (videoPlaybackController6 != null) {
            basePlayerView = videoPlaybackController6.J0();
        }
        H32.b(basePlayerView, z);
    }

    public final void d4(boolean z) {
        BasePlayerView J0;
        VideoPlaybackController videoPlaybackController = this.D;
        if (videoPlaybackController != null && (J0 = videoPlaybackController.J0()) != null) {
            J0.setGestureControlMode(BasePlayerView.GestureControlMode.ONLY_ENABLE_PROGRESS);
        }
        VideoPlaybackController videoPlaybackController2 = this.D;
        if (videoPlaybackController2 != null) {
            videoPlaybackController2.g2(false);
        }
        VideoPlaybackController videoPlaybackController3 = this.D;
        if (videoPlaybackController3 != null) {
            videoPlaybackController3.a2(false);
        }
        VideoPlaybackController videoPlaybackController4 = this.D;
        if (videoPlaybackController4 != null) {
            videoPlaybackController4.D2();
        }
        if (z && !Y3()) {
            this.K = true;
        }
        H3().d(z);
    }

    public final void e4(boolean z, Configuration configuration) {
        boolean z2;
        FragmentActivity activity;
        FragmentActivity activity2;
        if (this.Q != null) {
            FragmentActivity activity3 = getActivity();
            if (activity3 != null) {
                z2 = activity3.isInPictureInPictureMode();
            } else {
                z2 = false;
            }
            wk5 wk5Var = this.Q;
            if (wk5Var != null) {
                wk5Var.m(z2, configuration);
            }
            L4(z2);
            if (!z2 && !isStarted() && (activity = getActivity()) != null && !activity.isFinishing() && (activity2 = getActivity()) != null) {
                activity2.finish();
            }
        }
    }

    @Override // o.he3
    public dl1 f0() {
        return this.k;
    }

    @Override // o.vc3
    public boolean g0(Context context, Card card, Intent intent) {
        String N3;
        String str;
        Uri data;
        cr3.f(context, "context");
        cr3.f(intent, "intent");
        String action = intent.getAction();
        if (cr3.a("phoenix.intent.action.comment.reply_replies", action)) {
            if (K4()) {
                return false;
            }
            InputReplyBottomFragment inputReplyBottomFragment = new InputReplyBottomFragment();
            inputReplyBottomFragment.b3(R.id.animate_wrapper, getChildFragmentManager(), InputReplyBottomFragment.class.getSimpleName(), card, 2, intent.getBooleanExtra("intent_show_name", false));
            this.P = inputReplyBottomFragment;
            return true;
        } else if (cr3.a("phoenix.intent.action.comment.show_input", action)) {
            if (K4()) {
                return false;
            }
            int intExtra = intent.getIntExtra("intent_type", 0);
            InputReplyBottomFragment inputReplyBottomFragment2 = new InputReplyBottomFragment();
            inputReplyBottomFragment2.b3(R.id.animate_wrapper, getChildFragmentManager(), InputReplyBottomFragment.class.getSimpleName(), card, intExtra, intent.getBooleanExtra("intent_show_name", false));
            this.P = inputReplyBottomFragment2;
            return true;
        } else if (cr3.a("phoenix.intent.action.comment.reply", action)) {
            if (K4()) {
                return false;
            }
            RepliesBottomFragment repliesBottomFragment = this.O;
            if (repliesBottomFragment != null && repliesBottomFragment.isAdded()) {
                return true;
            }
            RepliesBottomFragment q3 = q3(card, true);
            q3.E5(R.id.animate_wrapper, getChildFragmentManager(), RepliesBottomFragment.class.getSimpleName());
            this.O = q3;
            return true;
        } else if (cr3.a("phoenix.intent.action.comment.view_replies", action)) {
            RepliesBottomFragment repliesBottomFragment2 = this.O;
            if (repliesBottomFragment2 != null && repliesBottomFragment2.isAdded()) {
                return true;
            }
            RepliesBottomFragment q32 = q3(card, false);
            q32.E5(R.id.animate_wrapper, getChildFragmentManager(), RepliesBottomFragment.class.getSimpleName());
            this.O = q32;
            return true;
        } else {
            boolean booleanExtra = intent.getBooleanExtra("from_playlist", false);
            if (cr3.a("snaptube.intent.action.SHARE", action) || cr3.a("snaptube.intent.action.GET_SHARE_POS", action) || cr3.a("android.intent.action.VIEW", action)) {
                if (booleanExtra) {
                    N3 = L3();
                } else {
                    N3 = N3();
                }
                intent.putExtra(IntentUtil.POS, N3);
            }
            if (booleanExtra) {
                String stringExtra = getIntent().getStringExtra("query");
                String stringExtra2 = getIntent().getStringExtra("query_from");
                if (!TextUtils.isEmpty(stringExtra) && (data = intent.getData()) != null && (cr3.a("snaptube.intent.action.DOWNLOAD", action) || cr3.a("snaptube.intent.action.DOWNLOAD_ALL", action))) {
                    intent.setData(data.buildUpon().appendQueryParameter("query", stringExtra).appendQueryParameter("query_from", stringExtra2).build());
                }
                intent.putExtra("query", stringExtra);
                intent.putExtra("query_from", stringExtra2);
                intent.putExtra("playlistUrl", getIntent().getStringExtra("playlistUrl"));
                intent.putExtra("title", getIntent().getStringExtra("title"));
            }
            VideoHistoryStackManager videoHistoryStackManager = VideoHistoryStackManager.a;
            VideoPlaybackController videoPlaybackController = this.D;
            if (videoPlaybackController != null) {
                str = videoPlaybackController.U0();
            } else {
                str = null;
            }
            videoHistoryStackManager.f(str);
            wc3 wc3Var = this.j;
            if (wc3Var == null) {
                return false;
            }
            return wc3Var.g0(context, card, intent);
        }
    }

    @Override // o.he3
    public boolean g1() {
        FragmentActivity activity;
        FragmentActivity activity2;
        if (!isResumed() && FragmentKt.d(this) && (activity = getActivity()) != null && !activity.isFinishing() && (activity2 = getActivity()) != null && !activity2.isDestroyed()) {
            return true;
        }
        return false;
    }

    @Override // o.he3
    public Intent getIntent() {
        Intent intent;
        Bundle arguments = getArguments();
        if (arguments != null && (intent = (Intent) arguments.getParcelable("intent")) != null) {
            intent.setExtrasClassLoader(PhoenixApplication.class.getClassLoader());
            return intent;
        }
        throw new IllegalArgumentException("intent should not be null");
    }

    @Override // o.he3
    public boolean getPlayWhenReady() {
        boolean z = this.Y;
        if (this.Z) {
            this.Y = true;
        }
        if (!this.q && z) {
            return true;
        }
        return false;
    }

    public final void h4() {
        FragmentActivity activity;
        VideoPlaybackController videoPlaybackController;
        if (this.E && (activity = getActivity()) != null && !activity.isFinishing() && !Config.j() && (videoPlaybackController = this.D) != null) {
            videoPlaybackController.A1();
        }
        wk5 wk5Var = this.Q;
        if (wk5Var != null) {
            wk5Var.o();
        }
    }

    public final void i4() {
        if (g6.d() == null) {
            q18.a.postDelayed(new Runnable() { // from class: o.np8
                @Override // java.lang.Runnable
                public final void run() {
                    VideoPlaybackFragment.j4(VideoPlaybackFragment.this);
                }
            }, 300L);
        } else {
            k4(this);
        }
    }

    @Override // o.he3
    public void k2() {
        final boolean z;
        if (WindowPlayUtils.e()) {
            y3();
        } else if (WindowPlayUtils.h() && WindowPlayUtils.d()) {
            a4();
            A3();
        } else {
            VideoPlaybackController videoPlaybackController = this.D;
            if (videoPlaybackController != null) {
                z = videoPlaybackController.h1();
            } else {
                z = false;
            }
            VideoPlaybackController videoPlaybackController2 = this.D;
            if (videoPlaybackController2 != null) {
                videoPlaybackController2.A1();
            }
            PermissionHelper.a.i(getActivity(), new a.C0382a().g(WindowPlayUtils.c()).d(1).i("online_play").h(new ib7() { // from class: com.snaptube.premium.playback.detail.VideoPlaybackFragment$minifyPlayer$request$1
                @Override // o.ib7
                public void d() {
                    if (FragmentKt.d(VideoPlaybackFragment.this) && WindowPlayUtils.hasWindowPlayPermission()) {
                        VideoPlaybackFragment videoPlaybackFragment = VideoPlaybackFragment.this;
                        FragmentKt.a(videoPlaybackFragment, new VideoPlaybackFragment$minifyPlayer$request$1$onPermissionRequestFinished$1(videoPlaybackFragment, z));
                    }
                }
            }).a(), null);
            Config.j6(0);
        }
    }

    @Override // o.lh3
    public int l0() {
        return hashCode();
    }

    public final void l4(Card card) {
        String str;
        if (card == null) {
            return;
        }
        try {
            Intent K = ri0.K(card);
            Intent intent = getIntent();
            intent.setData(K.getData());
            Bundle extras = K.getExtras();
            if (extras != null) {
                intent.putExtras(extras);
            }
            Uri data = intent.getData();
            if (data != null) {
                str = data.getQueryParameter("url");
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            D(intent);
            RecommendVideoDistinctManager recommendVideoDistinctManager = RecommendVideoDistinctManager.INSTANCE;
            cr3.c(str);
            recommendVideoDistinctManager.put(str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void m4() {
        O3().postDelayed(new Runnable() { // from class: o.tp8
            @Override // java.lang.Runnable
            public final void run() {
                VideoPlaybackFragment.n4(VideoPlaybackFragment.this);
            }
        }, 500L);
    }

    public final void n3() {
        Float f2;
        Window window;
        WindowManager.LayoutParams attributes;
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            f2 = Float.valueOf(attributes.screenBrightness);
        } else {
            f2 = null;
        }
        this.J = f2;
    }

    @Override // o.he3
    public void o0() {
        if (I3() != null) {
            com.snaptube.premium.minibar.c.A(com.snaptube.premium.minibar.c.a, getActivity(), 0.0f, false, 6, null);
            t3();
            q4();
            r4();
        }
    }

    public final void o3(int i, int i2) {
        boolean z;
        float f2 = i / i2;
        NestRecyclerViewFrameLayout nestRecyclerViewFrameLayout = D3().b;
        if (f2 < 1.7777778f) {
            z = true;
        } else {
            z = false;
        }
        nestRecyclerViewFrameLayout.setEnableScroll(z);
    }

    public final void o4() {
        this.z0.removeMessages(1000);
        this.z0.sendEmptyMessageDelayed(1000, AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
    }

    @Override // o.ef5
    public boolean onBackPressed() {
        InputReplyBottomFragment inputReplyBottomFragment = this.P;
        if (inputReplyBottomFragment != null && inputReplyBottomFragment.isAdded()) {
            InputReplyBottomFragment inputReplyBottomFragment2 = this.P;
            if (inputReplyBottomFragment2 != null) {
                inputReplyBottomFragment2.dismiss();
            }
            return true;
        }
        RepliesBottomFragment repliesBottomFragment = this.O;
        if (repliesBottomFragment != null && repliesBottomFragment.isAdded()) {
            RepliesBottomFragment repliesBottomFragment2 = this.O;
            if (repliesBottomFragment2 != null) {
                repliesBottomFragment2.dismiss();
            }
            return true;
        }
        VideoPlaybackController videoPlaybackController = this.D;
        if (videoPlaybackController == null || !videoPlaybackController.b1()) {
            return false;
        }
        videoPlaybackController.Q1("exit_full_screen", null);
        videoPlaybackController.g2(false);
        videoPlaybackController.a2(false);
        C0(true);
        return true;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        boolean z;
        VideoPlaybackController videoPlaybackController;
        VideoPlaybackController videoPlaybackController2;
        FragmentActivity activity;
        boolean isInPictureInPictureMode;
        cr3.f(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        if (!this.I && isVisible()) {
            if (WindowPlayUtils.h() && (activity = getActivity()) != null) {
                isInPictureInPictureMode = activity.isInPictureInPictureMode();
                if (isInPictureInPictureMode) {
                    return;
                }
            }
            VideoPlaybackController videoPlaybackController3 = this.D;
            if (videoPlaybackController3 != null) {
                z = videoPlaybackController3.e1(configuration.orientation);
            } else {
                z = false;
            }
            if (this.K) {
                this.K = false;
            } else if (z && (videoPlaybackController = this.D) != null) {
                videoPlaybackController.u1(configuration);
            }
            C0(false);
            if (this.M && configuration.orientation == 1) {
                C4();
            }
            if (configuration.orientation == 1 && isStarted() && (videoPlaybackController2 = this.D) != null && !videoPlaybackController2.b1()) {
                com.snaptube.premium.minibar.c.a.w(getActivity());
            } else {
                com.snaptube.premium.minibar.c.a.j(getActivity());
            }
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        uv0 uv0Var = null;
        StartDownloadAdViewModel.B(null, "playback", 1, null);
        ((b) fb1.a(getContext())).z(this);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.L = new VideoFrameFlyInAnimator(activity, this);
        }
        this.A0 = OrientationStateSaver.d.a(this, -1);
        R3(getIntent());
        uv0 a2 = uv0.c.a(this);
        this.S = a2;
        if (a2 == null) {
            cr3.w("commentEventViewModel");
        } else {
            uv0Var = a2;
        }
        uv0Var.t().i(this, new h(new vu2() { // from class: com.snaptube.premium.playback.detail.VideoPlaybackFragment$onCreate$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((tv0) obj);
                return dd8.a;
            }

            public final void invoke(tv0 tv0Var) {
                VideoPlaybackFragment videoPlaybackFragment = VideoPlaybackFragment.this;
                Context requireContext = videoPlaybackFragment.requireContext();
                cr3.e(requireContext, "requireContext()");
                videoPlaybackFragment.g0(requireContext, tv0Var.a(), tv0Var.b());
            }
        }));
        C3().S().i(this, new h(new vu2() { // from class: com.snaptube.premium.playback.detail.VideoPlaybackFragment$onCreate$3
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Integer) obj);
                return dd8.a;
            }

            public final void invoke(Integer num) {
                if (num != null) {
                    VideoPlaybackFragment videoPlaybackFragment = VideoPlaybackFragment.this;
                    videoPlaybackFragment.onNewIntent(videoPlaybackFragment.getIntent());
                }
            }
        }));
        this.T = registerForActivityResult(new r6(), this.U);
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        this.R = bt2.c(layoutInflater, viewGroup, false);
        D0.addLast(Integer.valueOf(hashCode()));
        LinearLayout b2 = D3().b();
        cr3.e(b2, "binding.root");
        return b2;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        t6 t6Var = this.T;
        if (t6Var != null) {
            t6Var.unregister();
        }
        this.T = null;
        super.onDestroy();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        VideoPlaybackController.BackPlayMode backPlayMode;
        boolean z;
        FragmentManager supportFragmentManager;
        BasePlayerView J0;
        J4();
        wk5 wk5Var = this.Q;
        if (wk5Var != null) {
            wk5Var.k();
        }
        zr7.a(this.H);
        VideoPlaybackController videoPlaybackController = this.D;
        if (videoPlaybackController != null) {
            backPlayMode = videoPlaybackController.C0();
        } else {
            backPlayMode = null;
        }
        boolean z2 = false;
        if (backPlayMode == VideoPlaybackController.BackPlayMode.AUDIO_PLAY) {
            this.E = false;
        }
        VideoPlaybackController videoPlaybackController2 = this.D;
        if (videoPlaybackController2 != null) {
            videoPlaybackController2.N1();
        }
        VideoPlaybackController videoPlaybackController3 = this.D;
        if (videoPlaybackController3 != null && (J0 = videoPlaybackController3.J0()) != null) {
            J0.H();
        }
        wk5 wk5Var2 = this.Q;
        if (wk5Var2 != null) {
            z = wk5Var2.j();
        } else {
            z = false;
        }
        VideoPlaybackController videoPlaybackController4 = this.D;
        if (videoPlaybackController4 != null) {
            boolean z3 = this.E;
            if (z3 && !z) {
                z2 = true;
            }
            videoPlaybackController4.u2(z3, z2);
        }
        VideoPlaybackController videoPlaybackController5 = this.D;
        if (videoPlaybackController5 != null) {
            videoPlaybackController5.s1(this.E);
        }
        this.D = null;
        RecommendVideoDistinctManager.INSTANCE.clear();
        VideoFrameFlyInAnimator videoFrameFlyInAnimator = this.L;
        if (videoFrameFlyInAnimator != null) {
            videoFrameFlyInAnimator.e();
        }
        O3().removeCallbacksAndMessages(null);
        f70.i.b(E3());
        this.z0.removeCallbacksAndMessages(null);
        FragmentActivity activity = getActivity();
        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
            supportFragmentManager.unregisterFragmentLifecycleCallbacks(F3());
        }
        s4();
        LinkedList linkedList = D0;
        Integer num = (Integer) CollectionsKt___CollectionsKt.l0(linkedList);
        int hashCode = hashCode();
        if (num != null && num.intValue() == hashCode) {
            linkedList.removeLast();
            if (getActivity() instanceof VideoPlaybackActivityTransTheme) {
                if (linkedList.isEmpty()) {
                    ProductionEnv.d("ONLINE_VIDEO", "onDestroyView: stop");
                    PlayerService.a aVar = PlayerService.j;
                    Context requireContext = requireContext();
                    cr3.e(requireContext, "requireContext()");
                    aVar.m(requireContext, PlayerType.ONLINE_VIDEO);
                }
            } else {
                ProductionEnv.d("ONLINE_VIDEO", "onDestroyView: stop");
                PlayerService.a aVar2 = PlayerService.j;
                Context requireContext2 = requireContext();
                cr3.e(requireContext2, "requireContext()");
                aVar2.m(requireContext2, PlayerType.ONLINE_VIDEO);
            }
        } else {
            linkedList.remove(Integer.valueOf(hashCode()));
        }
        this.R = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            h4();
            s4();
        }
        VideoPlaybackController videoPlaybackController = this.D;
        if (videoPlaybackController != null) {
            videoPlaybackController.t1(z);
        }
        OrientationStateSaver orientationStateSaver = this.A0;
        if (orientationStateSaver != null) {
            orientationStateSaver.a(z);
        }
    }

    @Override // o.eg3
    public void onNewIntent(Intent intent) {
        String str;
        cr3.f(intent, "intent");
        v4(intent);
        boolean booleanExtra = intent.getBooleanExtra("restart_video_play", false);
        FragmentActivity activity = getActivity();
        if ((activity != null && activity.isFinishing()) || booleanExtra) {
            return;
        }
        VideoPlaybackController videoPlaybackController = this.D;
        j24 viewLifecycleOwner = getViewLifecycleOwner();
        if (videoPlaybackController != null && viewLifecycleOwner != null) {
            OnlineVideoPlaybackHelper.a.d(viewLifecycleOwner, videoPlaybackController);
        }
        VideoHistoryStackManager videoHistoryStackManager = VideoHistoryStackManager.a;
        VideoPlaybackController videoPlaybackController2 = this.D;
        if (videoPlaybackController2 != null) {
            str = videoPlaybackController2.U0();
        } else {
            str = null;
        }
        videoHistoryStackManager.f(str);
        p4();
        D(intent);
        Z3();
        RxBus.d().f(1041);
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        cr3.f(menuItem, "item");
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0014, code lost:
        if (r0 == false) goto L8;
     */
    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onPause() {
        /*
            r2 = this;
            boolean r0 = com.snaptube.premium.utils.WindowPlayUtils.h()
            boolean r1 = r2.f0
            if (r1 != 0) goto L20
            if (r0 == 0) goto L16
            androidx.fragment.app.FragmentActivity r0 = r2.getActivity()
            if (r0 == 0) goto L20
            boolean r0 = o.ep8.a(r0)
            if (r0 != 0) goto L20
        L16:
            o.wk5 r0 = r2.Q
            if (r0 == 0) goto L1d
            r0.l()
        L1d:
            r2.i4()
        L20:
            super.onPause()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.playback.detail.VideoPlaybackFragment.onPause():void");
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        VideoPlaybackController videoPlaybackController;
        VideoPlaybackController videoPlaybackController2;
        super.onResume();
        wk5 wk5Var = this.Q;
        if (wk5Var != null) {
            wk5Var.n();
        }
        Z3();
        O4();
        D3().b.postDelayed(new Runnable() { // from class: o.sp8
            @Override // java.lang.Runnable
            public final void run() {
                VideoPlaybackFragment.f4(VideoPlaybackFragment.this);
            }
        }, 200L);
        boolean z = false;
        if (isVisible() && (videoPlaybackController2 = this.D) != null) {
            videoPlaybackController2.t1(false);
        }
        if (this.f0 && !WindowPlayUtils.f(getActivity())) {
            VideoPlaybackController videoPlaybackController3 = this.D;
            if (videoPlaybackController3 != null) {
                z = videoPlaybackController3.h1();
            }
            if (!z && (videoPlaybackController = this.D) != null) {
                videoPlaybackController.i2(true);
            }
            y3();
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onStop() {
        boolean z;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            z = WindowPlayUtils.f(activity);
        } else {
            z = false;
        }
        if (z) {
            wk5 wk5Var = this.Q;
            if (wk5Var != null) {
                wk5Var.l();
            }
            i4();
        }
        super.onStop();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        FragmentManager supportFragmentManager;
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        PlayerService.a aVar = PlayerService.j;
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        aVar.m(requireContext, PlayerType.ONLINE_WINDOW);
        boolean z = false;
        if (bundle != null && !this.Z) {
            this.Y = false;
            this.Z = true;
        }
        hl1 hl1Var = new hl1(this);
        hl1Var.e(N3());
        hl1Var.f(this.f451o);
        this.G = hl1Var;
        initViews();
        if (WindowPlayUtils.h()) {
            this.Q = new wk5(this);
        }
        VideoPlaybackController videoPlaybackController = new VideoPlaybackController(this, view, this.Q, this);
        videoPlaybackController.J0().getPlayerViewUIHelper().w(this);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            videoPlaybackController.J0().setWindow(activity.getWindow());
        }
        videoPlaybackController.J0().setGestureControlMode(BasePlayerView.GestureControlMode.ONLY_ENABLE_PROGRESS);
        OnlineVideoPlaybackHelper onlineVideoPlaybackHelper = OnlineVideoPlaybackHelper.a;
        j24 viewLifecycleOwner = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
        onlineVideoPlaybackHelper.d(viewLifecycleOwner, videoPlaybackController);
        this.D = videoPlaybackController;
        String str = this.f451o;
        if (str != null && str.length() != 0) {
            S3(getIntent());
        } else {
            T3(getIntent());
        }
        String str2 = this.f451o;
        if (str2 != null) {
            RecommendVideoDistinctManager.INSTANCE.put(str2);
        }
        p4();
        x4();
        w4();
        View view2 = D3().k;
        cr3.e(view2, "binding.viewFakeStatusBar");
        io7.m(view2, 0, 1, null);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (supportFragmentManager = activity2.getSupportFragmentManager()) != null) {
            supportFragmentManager.registerFragmentLifecycleCallbacks(F3(), false);
        }
        n3();
        Bundle arguments = getArguments();
        if (arguments != null) {
            z = arguments.getBoolean("is_enter_pip_immediately");
        }
        this.f0 = z;
        m4();
        I4();
    }

    @Override // o.fe3
    public void p2() {
        zr7.a(this.H);
        this.H = qd.d(getContext(), this.l, this.m, this.u, P3(), new Runnable() { // from class: o.up8
            @Override // java.lang.Runnable
            public final void run() {
                VideoPlaybackFragment.g4(VideoPlaybackFragment.this);
            }
        });
    }

    public final void p3(boolean z) {
        O3().removeCallbacks(Q3());
    }

    public void p4() {
        AdsPos adsPos = AdsPos.NATIVE_YOUTUBE_DETAILS_BANNER;
        if (wd.c(adsPos.pos())) {
            b.d Z = PhoenixApplication.B().x().Z(adsPos.pos());
            cr3.e(Z, "getInstance()\n        .a…UBE_DETAILS_BANNER.pos())");
            Integer valueOf = Integer.valueOf(Z.e);
            if (valueOf.intValue() <= 0) {
                valueOf = null;
            }
            if (valueOf != null) {
                int intValue = valueOf.intValue();
                for (int i = 0; i < intValue; i++) {
                    tb tbVar = this.i;
                    if (tbVar != null) {
                        vb.a aVar = vb.e;
                        String subPos = AdsPos.NATIVE_YOUTUBE_DETAILS_BANNER.subPos(String.valueOf(i));
                        cr3.e(subPos, "NATIVE_YOUTUBE_DETAILS_BANNER.subPos(\"$i\")");
                        tbVar.c(aVar.a(subPos).a("ad_request_scene", "playback"));
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [T, o.gu4] */
    @Override // o.fe3
    public void q0() {
        MixedListFragment z3;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Fragment fragment = this.n;
        if (fragment != null) {
            if (fragment instanceof MixedListFragment) {
                z3 = (MixedListFragment) fragment;
            } else {
                z3 = null;
            }
            if (z3 == null) {
                return;
            }
            ref$ObjectRef.element = z3.o3();
        } else {
            z3 = z3();
        }
        if (z3 == null || getActivity() == null) {
            return;
        }
        b.a aVar = com.snaptube.premium.youtube.b.a;
        FragmentActivity requireActivity = requireActivity();
        cr3.e(requireActivity, "requireActivity()");
        Card b2 = aVar.b(requireActivity, l0());
        if (b2 == null) {
            return;
        }
        new d28(z3, new g(ref$ObjectRef, b2, this), "from_watch_detail").e(b2, true, z3.getView());
    }

    public final RepliesBottomFragment q3(Card card, boolean z) {
        RepliesBottomFragment A5 = RepliesBottomFragment.A5(D3().b.getHeight(), card, z);
        cr3.e(A5, "newInstance(height, card, shouInput)");
        return A5;
    }

    @Override // o.he3
    public Card r() {
        dl1 f0;
        Card r;
        Fragment fragment = this.n;
        if (fragment != null) {
            if (!(fragment instanceof YtbVideoDetailsFragment)) {
                fragment = null;
            }
            YtbVideoDetailsFragment ytbVideoDetailsFragment = (YtbVideoDetailsFragment) fragment;
            if (ytbVideoDetailsFragment != null && (f0 = ytbVideoDetailsFragment.f0()) != null && (r = f0.r()) != null) {
                return r;
            }
        }
        dl1 dl1Var = this.k;
        if (dl1Var == null) {
            return null;
        }
        return dl1Var.r();
    }

    public final void r3() {
        String str;
        YtbVideoAboutFragment ytbVideoAboutFragment;
        YtbVideoAboutFragment ytbVideoAboutFragment2;
        Dialog dialog;
        YtbVideoAboutFragment ytbVideoAboutFragment3;
        YtbVideoAboutFragment ytbVideoAboutFragment4 = this.y0;
        if (ytbVideoAboutFragment4 != null) {
            str = ytbVideoAboutFragment4.Y2();
        } else {
            str = null;
        }
        if (!cr3.a(str, P3()) && FragmentKt.d(this) && (ytbVideoAboutFragment = this.y0) != null && FragmentKt.d(ytbVideoAboutFragment) && (ytbVideoAboutFragment2 = this.y0) != null && (dialog = ytbVideoAboutFragment2.getDialog()) != null && dialog.isShowing() && (ytbVideoAboutFragment3 = this.y0) != null) {
            ytbVideoAboutFragment3.dismiss();
        }
    }

    @Override // o.he3
    public void s1() {
        u3();
    }

    public final void s3(StartDownloadEvent startDownloadEvent) {
        BasePlayerView basePlayerView;
        VideoFrameFlyInAnimator videoFrameFlyInAnimator = this.L;
        if (videoFrameFlyInAnimator != null) {
            VideoPlaybackController videoPlaybackController = this.D;
            String str = null;
            if (videoPlaybackController != null) {
                basePlayerView = videoPlaybackController.J0();
            } else {
                basePlayerView = null;
            }
            VideoPlaybackController videoPlaybackController2 = this.D;
            if (videoPlaybackController2 != null) {
                str = videoPlaybackController2.E0();
            }
            videoFrameFlyInAnimator.m(basePlayerView, str, G3(), startDownloadEvent);
        }
    }

    public final void s4() {
        Window window;
        Float f2 = this.J;
        if (f2 != null) {
            float floatValue = f2.floatValue();
            FragmentActivity activity = getActivity();
            if (activity != null && (window = activity.getWindow()) != null) {
                cr3.e(window, "window");
                WindowManager.LayoutParams attributes = window.getAttributes();
                cr3.e(attributes, "this.attributes");
                attributes.screenBrightness = floatValue;
                window.setAttributes(attributes);
            }
        }
    }

    public final void t4(String str, Object obj) {
        Intent intent = getIntent();
        if (obj instanceof String) {
            intent.putExtra(str, (String) obj);
        } else if (obj instanceof Integer) {
            intent.putExtra(str, ((Number) obj).intValue());
        } else {
            throw new IllegalArgumentException("Value type not supported! Please add else branch first!");
        }
        v4(intent);
    }

    public final void u3() {
        long j;
        try {
            if (this.f451o == null) {
                q48.i(getContext(), "videoUrl empty");
                return;
            }
            pn0.a c2 = new pn0.a().c(new pn0.c().m(N3()).n(getIntent().getStringExtra("query")).o(getIntent().getStringExtra("query_from")));
            pn0.b e2 = new pn0.b().e(E3());
            VideoDetailInfo videoDetailInfo = this.r;
            if (videoDetailInfo != null) {
                j = videoDetailInfo.y;
            } else {
                j = -1;
            }
            pn0.a b2 = c2.b(e2.f(j).a());
            String str = this.f451o;
            cr3.c(str);
            b2.f(uu0.d(str), true, getContext());
            VideoPlaybackController videoPlaybackController = this.D;
            if (videoPlaybackController != null) {
                videoPlaybackController.A1();
            }
        } catch (Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
        }
    }

    public final void u4() {
        ViewGroup.LayoutParams layoutParams = D3().j.getLayoutParams();
        cr3.d(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        AppBarLayout.Behavior behavior = (AppBarLayout.Behavior) ((CoordinatorLayout.e) layoutParams).f();
        if (behavior != null && behavior.E() != 0) {
            behavior.G(0);
        }
    }

    public final boolean v3() {
        if (!this.M && (this.N == null || !pn0.d(getChildFragmentManager()))) {
            return true;
        }
        return false;
    }

    public final dd8 v4(Intent intent) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putParcelable("intent", intent);
            return dd8.a;
        }
        return null;
    }

    public final void w3() {
        com.snaptube.premium.minibar.c.a.i(getActivity());
        FragmentActivity activity = getActivity();
        if (activity != null && activity.isTaskRoot()) {
            NavigationManager.i(getContext());
        }
        wk5 wk5Var = this.Q;
        if ((wk5Var == null || !wk5Var.f(this.g, this.f)) && !(getActivity() instanceof ExploreActivity)) {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.finish();
                return;
            }
            return;
        }
        VideoPlaybackController videoPlaybackController = this.D;
        if (videoPlaybackController != null) {
            videoPlaybackController.Z1(VideoPlaybackController.BackPlayMode.IN_WINDOW);
        }
        VideoPlaybackController videoPlaybackController2 = this.D;
        if (videoPlaybackController2 != null) {
            videoPlaybackController2.c2(true);
        }
    }

    public final void w4() {
        if (getResources().getConfiguration().orientation == 2) {
            VideoPlaybackController videoPlaybackController = this.D;
            if (videoPlaybackController != null) {
                videoPlaybackController.a2(true);
            }
            C0(false);
        }
    }

    @Override // o.he3
    public void x2() {
        it3 it3Var;
        if (!DeviceOrientationHelper.i(getContext())) {
            return;
        }
        it3 it3Var2 = this.x0;
        if (it3Var2 != null && it3Var2.isActive() && (it3Var = this.x0) != null) {
            it3.a.a(it3Var, null, 1, null);
        }
        j24 viewLifecycleOwner = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
        this.x0 = k24.a(viewLifecycleOwner).e(new VideoPlaybackFragment$resetOrientation$1(this, null));
    }

    public final void x3() {
        this.E = false;
        VideoPlaybackController videoPlaybackController = this.D;
        if (videoPlaybackController != null) {
            videoPlaybackController.Z1(VideoPlaybackController.BackPlayMode.IN_WINDOW);
        }
        VideoPlaybackController videoPlaybackController2 = this.D;
        if (videoPlaybackController2 != null) {
            videoPlaybackController2.a2(false);
        }
        VideoPlaybackController videoPlaybackController3 = this.D;
        if (videoPlaybackController3 != null) {
            videoPlaybackController3.g2(false);
        }
        d4(true);
        VideoPlaybackController videoPlaybackController4 = this.D;
        if (videoPlaybackController4 != null) {
            videoPlaybackController4.C1();
        }
        A3();
    }

    public final void y3() {
        VideoTracker.i();
        if (WindowPlayUtils.e()) {
            x3();
        } else if (WindowPlayUtils.h() && WindowPlayUtils.d()) {
            w3();
        }
    }

    @Override // com.snaptube.premium.batch_download.a.InterfaceC0403a
    public FABBatchDownload z1() {
        try {
            return D3().c;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // o.he3
    public void z2(int i, int i2) {
        if (this.D == null) {
            return;
        }
        D3().d.c(i, i2);
    }

    public final YtbPlaylistFragment z3() {
        return (YtbPlaylistFragment) getChildFragmentManager().findFragmentByTag("playlist");
    }

    @Override // o.zd3, o.he3
    public VideoPlaybackController k() {
        return this.D;
    }
}
