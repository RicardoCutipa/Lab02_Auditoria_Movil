package com.snaptube.premium.preview.video;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.n;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.exoplayer.impl.BasePlayerView;
import com.snaptube.exoplayer.impl.a;
import com.snaptube.ktx.FlowKt;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.mixed_list.widget.FixedAspectRatioFrameLayout;
import com.snaptube.player.speed.PlaySpeed;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.player_guide.c;
import com.snaptube.premium.R;
import com.snaptube.premium.helper.ForegroundTimeTrackHelper;
import com.snaptube.premium.localplay.guide.VideoAsAudioGuideFragment;
import com.snaptube.premium.localplay.guide.VideoPlayFullScreenGuideFragment;
import com.snaptube.premium.localplay.guide.VideoSpeedGuideFragment;
import com.snaptube.premium.log.model.DismissReason;
import com.snaptube.premium.preview.DependBottomSheetBehavior;
import com.snaptube.premium.preview.bar.MusicBarViewModel;
import com.snaptube.premium.preview.guide.LocalPlayGuideHelper;
import com.snaptube.premium.preview.guide.PlaylistGuideFragment;
import com.snaptube.premium.preview.log.PreviewTracker;
import com.snaptube.premium.preview.video.LocalPlaybackViewModel;
import com.snaptube.premium.preview.video.LocalVideoPlayFragment;
import com.snaptube.premium.views.CommonPopupView;
import com.snaptube.premium.views.NestedBottomSheetHost;
import com.snaptube.premium.views.PopupFragment;
import com.snaptube.premium.views.PopupNestedContentLayout;
import com.snaptube.ui.anim.ViewAnimator;
import com.snaptube.util.ProductionEnv;
import com.snaptube.videoPlayer.VideoControllerView;
import com.snaptube.videoPlayer.a;
import com.vungle.ads.internal.protos.Sdk;
import io.intercom.android.sdk.models.carousel.ActionType;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.az3;
import o.bo6;
import o.cb6;
import o.cr3;
import o.dd8;
import o.dr3;
import o.e08;
import o.eg3;
import o.g87;
import o.i14;
import o.ib8;
import o.io2;
import o.io7;
import o.io8;
import o.j24;
import o.jo2;
import o.jr2;
import o.ju2;
import o.kb8;
import o.ln;
import o.m03;
import o.mt8;
import o.mv2;
import o.nf1;
import o.p44;
import o.pn2;
import o.q48;
import o.qs8;
import o.rd5;
import o.tu2;
import o.uu0;
import o.uv2;
import o.ve6;
import o.vu2;
import o.x74;
import o.yb3;
import o.yl4;
import o.z5;
import o.zs0;
import o.zw1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0090\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 Ò\u00012\u00020\u00012\u00020\u0002:\u0004Ó\u0001Ô\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010\u0004J\u001d\u0010(\u001a\u00020\u0007*\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010-\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*H\u0002¢\u0006\u0004\b-\u0010.J\u0019\u0010/\u001a\u00020\u00072\b\u0010'\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b/\u0010\u0010J\u0019\u00100\u001a\u00020\u00072\b\u0010'\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b0\u0010\u0010J\u0017\u00102\u001a\u00020\u00072\u0006\u00101\u001a\u00020\"H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\u00072\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0007H\u0002¢\u0006\u0004\b8\u0010\u0004J\u000f\u00109\u001a\u00020\u0007H\u0002¢\u0006\u0004\b9\u0010\u0004J\u000f\u0010:\u001a\u00020\u0007H\u0002¢\u0006\u0004\b:\u0010\u0004J\u000f\u0010;\u001a\u00020\u0007H\u0002¢\u0006\u0004\b;\u0010\u0004J\u000f\u0010<\u001a\u00020\u0007H\u0002¢\u0006\u0004\b<\u0010\u0004J\u000f\u0010=\u001a\u00020\u0007H\u0002¢\u0006\u0004\b=\u0010\u0004J\u000f\u0010>\u001a\u00020\u0007H\u0002¢\u0006\u0004\b>\u0010\u0004J\u000f\u0010?\u001a\u00020\u0007H\u0002¢\u0006\u0004\b?\u0010\u0004J\u0013\u0010A\u001a\u00020\u0007*\u00020@H\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\"H\u0002¢\u0006\u0004\bC\u0010$J\u000f\u0010D\u001a\u00020\u0007H\u0002¢\u0006\u0004\bD\u0010\u0004J\u000f\u0010E\u001a\u00020\"H\u0002¢\u0006\u0004\bE\u0010$J\u000f\u0010F\u001a\u00020\u0007H\u0002¢\u0006\u0004\bF\u0010\u0004J\u000f\u0010G\u001a\u00020\u0007H\u0002¢\u0006\u0004\bG\u0010\u0004J#\u0010K\u001a\u00020\u00072\u0006\u0010I\u001a\u00020H2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010HH\u0002¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020HH\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010Q\u001a\u00020\u00072\u0006\u0010P\u001a\u00020OH\u0002¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\u0007H\u0002¢\u0006\u0004\bS\u0010\u0004J\u000f\u0010T\u001a\u00020\u0007H\u0002¢\u0006\u0004\bT\u0010\u0004J\u0017\u0010V\u001a\u00020\u00072\u0006\u0010U\u001a\u00020\"H\u0002¢\u0006\u0004\bV\u00103J\u000f\u0010W\u001a\u00020\u0007H\u0002¢\u0006\u0004\bW\u0010\u0004J\u000f\u0010X\u001a\u00020\u0007H\u0002¢\u0006\u0004\bX\u0010\u0004J\u000f\u0010Y\u001a\u00020\"H\u0002¢\u0006\u0004\bY\u0010$J\u0019\u0010Z\u001a\u00020\u00072\b\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\bZ\u00107J\u000f\u0010[\u001a\u00020\u0007H\u0002¢\u0006\u0004\b[\u0010\u0004J\u0017\u0010]\u001a\u00020\u00072\u0006\u0010\\\u001a\u00020\"H\u0002¢\u0006\u0004\b]\u00103J+\u0010a\u001a\u00020\u00072\u0006\u0010_\u001a\u00020^2\u0012\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00190`\"\u00020\u0019H\u0002¢\u0006\u0004\ba\u0010bJ\u000f\u0010c\u001a\u00020\u0007H\u0002¢\u0006\u0004\bc\u0010\u0004J\u000f\u0010d\u001a\u00020\"H\u0002¢\u0006\u0004\bd\u0010$J\u000f\u0010e\u001a\u00020\u0007H\u0002¢\u0006\u0004\be\u0010\u0004J\u0017\u0010f\u001a\u00020\u00072\u0006\u0010P\u001a\u00020OH\u0002¢\u0006\u0004\bf\u0010RJ\u0017\u0010g\u001a\u00020\u00072\u0006\u0010P\u001a\u00020OH\u0002¢\u0006\u0004\bg\u0010RJ\u000f\u0010h\u001a\u00020*H\u0002¢\u0006\u0004\bh\u0010iJ\u0017\u0010k\u001a\u00020\u00072\u0006\u0010j\u001a\u00020^H\u0002¢\u0006\u0004\bk\u0010lJ\u0017\u0010m\u001a\u00020\u00072\u0006\u0010J\u001a\u00020HH\u0002¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u00020\"H\u0002¢\u0006\u0004\bo\u0010$J\u000f\u0010p\u001a\u00020\"H\u0002¢\u0006\u0004\bp\u0010$J\u000f\u0010q\u001a\u00020\u0007H\u0002¢\u0006\u0004\bq\u0010\u0004R\u0016\u0010t\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010v\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010sR\u001b\u0010{\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010zR\u0018\u0010\u007f\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u001c\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0019\u0010\u0086\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0018\u0010\u0088\u0001\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010sR\u001b\u0010\u008b\u0001\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0018\u0010\u008f\u0001\u001a\u00030\u008c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001a\u0010\u0093\u0001\u001a\u00030\u0090\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0018\u0010\u0097\u0001\u001a\u00030\u0094\u00018\u0002X\u0082D¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R \u0010\u009c\u0001\u001a\u00030\u0098\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0099\u0001\u0010x\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001c\u0010 \u0001\u001a\u0005\u0018\u00010\u009d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0018\u0010U\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010\u0085\u0001R*\u0010§\u0001\u001a\r £\u0001*\u0005\u0018\u00010¢\u00010¢\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b¤\u0001\u0010x\u001a\u0006\b¥\u0001\u0010¦\u0001R\u0018\u0010©\u0001\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¨\u0001\u0010sR \u0010®\u0001\u001a\u00030ª\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b«\u0001\u0010x\u001a\u0006\b¬\u0001\u0010\u00ad\u0001R \u0010³\u0001\u001a\u00030¯\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b°\u0001\u0010x\u001a\u0006\b±\u0001\u0010²\u0001R\u001b\u0010¶\u0001\u001a\u0005\u0018\u00010´\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bs\u0010µ\u0001R\"\u0010¹\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0007\u0018\u00010·\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010¸\u0001R\u001c\u0010½\u0001\u001a\u0005\u0018\u00010º\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b»\u0001\u0010¼\u0001R\u0018\u0010Á\u0001\u001a\u00030¾\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R\u001c\u0010Å\u0001\u001a\u0005\u0018\u00010Â\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R\u001f\u0010É\u0001\u001a\u00020^8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bÆ\u0001\u0010x\u001a\u0006\bÇ\u0001\u0010È\u0001R\u001a\u0010Í\u0001\u001a\u00030Ê\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R\u0016\u0010Ï\u0001\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÎ\u0001\u0010$R\u0018\u0010Ñ\u0001\u001a\u0004\u0018\u00010H8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÐ\u0001\u0010N¨\u0006Õ\u0001"}, d2 = {"Lcom/snaptube/premium/preview/video/LocalVideoPlayFragment;", "Lcom/snaptube/premium/views/PopupFragment;", "Lo/eg3;", "<init>", "()V", "Landroid/content/Intent;", "intent", "Lo/dd8;", "onNewIntent", "(Landroid/content/Intent;)V", "Landroid/widget/FrameLayout$LayoutParams;", "P2", "()Landroid/widget/FrameLayout$LayoutParams;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Lcom/snaptube/premium/views/PopupNestedContentLayout;", "D4", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Lcom/snaptube/premium/views/PopupNestedContentLayout;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroy", "onResume", "onPause", "onStop", "onDestroyView", "", "M2", "()Z", ActionType.DISMISS, "Landroid/support/v4/media/session/MediaControllerCompat;", "reportParams", "K4", "(Landroid/support/v4/media/session/MediaControllerCompat;Landroid/os/Bundle;)V", "", "width", "height", "Q3", "(II)I", "U3", "V3", "isVisible", "W4", "(Z)V", "Landroid/support/v4/media/session/PlaybackStateCompat;", RemoteConfigConstants$ResponseFieldKey.STATE, "E4", "(Landroid/support/v4/media/session/PlaybackStateCompat;)V", "x4", "G4", "S3", "h4", "F4", "J4", "T3", "i4", "Lo/jr2;", "O3", "(Lo/jr2;)V", "H4", "y4", "r4", "B4", "z4", "", "action", "triggerTag", "U4", "(Ljava/lang/String;Ljava/lang/String;)V", "Z3", "()Ljava/lang/String;", "Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel$b;", "guideParams", "g4", "(Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel$b;)V", "C4", "A4", "isFullScreen", "T4", "w4", "a5", "s4", "Z4", "M4", "isPlaying", "Y4", "", "scale", "", "N4", "(F[Landroid/view/View;)V", "S4", "t4", "R3", "R4", "P4", "P3", "()I", "playbackSpeed", "X4", "(F)V", "L4", "(Ljava/lang/String;)V", "v4", "u4", "W3", "q", "I", "originVideoWidth", CampaignEx.JSON_KEY_AD_R, "originVideoHeight", "s", "Lo/i14;", "X3", "()Lo/jr2;", "binding", "Lcom/snaptube/premium/preview/video/VideoPlayListFragment;", "t", "Lcom/snaptube/premium/preview/video/VideoPlayListFragment;", "playListFragment", "Lcom/snaptube/premium/preview/guide/PlaylistGuideFragment;", "u", "Lcom/snaptube/premium/preview/guide/PlaylistGuideFragment;", "playlistGuideFragment", "v", "Z", "isPlayingBeforePause", "w", "lastState", SnapAdConstants.KEY_X, "Ljava/lang/String;", "lastPlayingMediaId", "Landroid/os/Handler;", SnapAdConstants.KEY_Y, "Landroid/os/Handler;", "handler", "Ljava/lang/Runnable;", "z", "Ljava/lang/Runnable;", "showLoadingRunnable", "", "A", "J", "SHOW_LOADING_INTERVAL", "Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel;", "B", "c4", "()Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel;", "playbackViewModel", "Lo/io8;", "C", "Lo/io8;", "videoMaskView", "D", "Lcom/snaptube/player_guide/IPlayerGuide;", "kotlin.jvm.PlatformType", "E", "d4", "()Lcom/snaptube/player_guide/IPlayerGuide;", "playerGuide", "F", "orientationBeforeFullScreen", "Lo/yb3;", "G", "b4", "()Lo/yb3;", "playController", "Lo/x74;", "H", "f4", "()Lo/x74;", "videoPreviewHelper", "Lcom/snaptube/premium/helper/ForegroundTimeTrackHelper;", "Lcom/snaptube/premium/helper/ForegroundTimeTrackHelper;", "timeTrackHelper", "Lkotlin/Function0;", "Lo/tu2;", "onDismissListener", "Landroid/graphics/Bitmap;", "K", "Landroid/graphics/Bitmap;", "playEndStaticFrame", "Lcom/snaptube/videoPlayer/a$a;", "L", "Lcom/snaptube/videoPlayer/a$a;", "callBack", "Lcom/snaptube/videoPlayer/a;", "M", "Lcom/snaptube/videoPlayer/a;", "playerServiceConn", "N", "a4", "()F", "minAspectRatio", "Lcom/snaptube/premium/preview/video/LocalVideoPlayFragment$b;", "O", "Lcom/snaptube/premium/preview/video/LocalVideoPlayFragment$b;", "videoSizeListener", "e4", "secretMedia", "Y3", "from", "P", "a", "b", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nLocalVideoPlayFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalVideoPlayFragment.kt\ncom/snaptube/premium/preview/video/LocalVideoPlayFragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n+ 6 PreviewTracker.kt\ncom/snaptube/premium/preview/log/PreviewTrackerKt\n+ 7 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 8 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 9 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,993:1\n613#1,10:1018\n613#1,10:1053\n613#1,10:1063\n24#2:994\n84#3,6:995\n262#4,2:1001\n262#4,2:1003\n262#4,2:1005\n260#4:1007\n262#4,2:1008\n262#4,2:1042\n262#4,2:1044\n283#4,2:1051\n262#4,2:1073\n51#5,8:1010\n110#6:1028\n99#6,13:1029\n20#7:1046\n22#7:1050\n50#8:1047\n55#8:1049\n106#9:1048\n*S KotlinDebug\n*F\n+ 1 LocalVideoPlayFragment.kt\ncom/snaptube/premium/preview/video/LocalVideoPlayFragment\n*L\n541#1:1018,10\n809#1:1053,10\n834#1:1063,10\n93#1:994\n109#1:995,6\n285#1:1001,2\n295#1:1003,2\n300#1:1005,2\n310#1:1007\n311#1:1008,2\n629#1:1042,2\n675#1:1044,2\n789#1:1051,2\n105#1:1073,2\n317#1:1010,8\n562#1:1028\n562#1:1029,13\n752#1:1046\n752#1:1050\n752#1:1047\n752#1:1049\n752#1:1048\n*E\n"})
/* loaded from: classes4.dex */
public final class LocalVideoPlayFragment extends PopupFragment implements eg3 {
    public static final a P = new a(null);
    public io8 C;
    public boolean D;
    public ForegroundTimeTrackHelper I;
    public tu2 J;
    public Bitmap K;
    public com.snaptube.videoPlayer.a M;
    public VideoPlayListFragment t;
    public PlaylistGuideFragment u;
    public boolean v;
    public String x;
    public int q = -1;
    public int r = -1;
    public final i14 s = kotlin.b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.preview.video.LocalVideoPlayFragment$special$$inlined$viewBinding$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final jr2 invoke() {
            Object invoke = jr2.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
            if (invoke != null) {
                return (jr2) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.snaptube.premium.databinding.FragmentLocalVideoPlayBinding");
        }
    });
    public int w = -1;
    public final Handler y = new Handler(Looper.getMainLooper());
    public Runnable z = new Runnable() { // from class: o.o74
        @Override // java.lang.Runnable
        public final void run() {
            LocalVideoPlayFragment.O4(LocalVideoPlayFragment.this);
        }
    };
    public final long A = 1500;
    public final i14 B = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(LocalPlaybackViewModel.class), new tu2() { // from class: com.snaptube.premium.preview.video.LocalVideoPlayFragment$special$$inlined$activityViewModels$default$1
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
    }, new tu2() { // from class: com.snaptube.premium.preview.video.LocalVideoPlayFragment$special$$inlined$activityViewModels$default$2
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
    public final i14 E = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.preview.video.LocalVideoPlayFragment$playerGuide$2
        @Override // o.tu2
        public final IPlayerGuide invoke() {
            return m03.b0();
        }
    });
    public int F = -1;
    public final i14 G = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.preview.video.LocalVideoPlayFragment$playController$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final yb3 invoke() {
            yb3 j0 = LocalVideoPlayFragment.this.c4().j0();
            cr3.c(j0);
            return j0;
        }
    });
    public final i14 H = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.preview.video.LocalVideoPlayFragment$videoPreviewHelper$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final x74 invoke() {
            return new x74(LocalVideoPlayFragment.this.b4(), LocalVideoPlayFragment.this.X3());
        }
    });
    public final a.InterfaceC0467a L = new c();
    public final i14 N = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.preview.video.LocalVideoPlayFragment$minAspectRatio$2
        @Override // o.tu2
        @NotNull
        public final Float invoke() {
            return Float.valueOf(0.85f);
        }
    });
    public b O = new b(this);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(FragmentManager fragmentManager, Bundle bundle, String str, tu2 tu2Var) {
            cr3.f(fragmentManager, "fm");
            LocalVideoPlayFragment localVideoPlayFragment = new LocalVideoPlayFragment();
            localVideoPlayFragment.setArguments(bundle);
            localVideoPlayFragment.J = tu2Var;
            localVideoPlayFragment.show(fragmentManager, str);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements a.c {
        public tu2 a;
        public WeakReference b;

        public b(LocalVideoPlayFragment localVideoPlayFragment) {
            cr3.f(localVideoPlayFragment, "fragment");
            this.b = new WeakReference(localVideoPlayFragment);
        }

        @Override // com.snaptube.exoplayer.impl.a.c
        public void a(int i, int i2) {
            ProductionEnv.d("LocalVideoPlayFragment", "video size change");
            LocalVideoPlayFragment localVideoPlayFragment = (LocalVideoPlayFragment) this.b.get();
            if (localVideoPlayFragment != null && FragmentKt.d(localVideoPlayFragment)) {
                if (localVideoPlayFragment.X3().e.c(i, localVideoPlayFragment.Q3(i, i2))) {
                    NestedBottomSheetHost nestedBottomSheetHost = localVideoPlayFragment.X3().u;
                    cr3.e(nestedBottomSheetHost, "it.binding.nbsHost");
                    DependBottomSheetBehavior a = qs8.a(nestedBottomSheetHost);
                    if (a != null) {
                        a.R0(this.a);
                    }
                } else {
                    tu2 tu2Var = this.a;
                    if (tu2Var != null) {
                        tu2Var.invoke();
                    }
                }
                this.a = null;
                FrameLayout frameLayout = localVideoPlayFragment.X3().g;
                cr3.e(frameLayout, "it.binding.flMask");
                ImageView imageView = localVideoPlayFragment.X3().q;
                cr3.e(imageView, "it.binding.ivMaskIcon");
                TextView textView = localVideoPlayFragment.X3().D;
                cr3.e(textView, "it.binding.tvMaskName");
                localVideoPlayFragment.C = new io8(frameLayout, imageView, textView);
                localVideoPlayFragment.X3().j.c(i, i2);
                localVideoPlayFragment.q = i;
                localVideoPlayFragment.r = i2;
            }
        }

        public final void b(tu2 tu2Var) {
            this.a = tu2Var;
        }
    }

    /* loaded from: classes4.dex */
    public static final class c implements a.InterfaceC0467a {
        public c() {
        }

        @Override // com.snaptube.videoPlayer.a.InterfaceC0467a
        public void a(MediaControllerCompat mediaControllerCompat) {
            String str;
            Bundle bundle;
            Bundle bundle2;
            com.snaptube.videoPlayer.a aVar;
            FragmentActivity activity = LocalVideoPlayFragment.this.getActivity();
            if (activity != null) {
                MediaControllerCompat.setMediaController(activity, mediaControllerCompat);
            }
            Bundle arguments = LocalVideoPlayFragment.this.getArguments();
            dd8 dd8Var = null;
            String str2 = null;
            if (arguments != null) {
                str = arguments.getString("phoenix.intent.extra.MEDIA_ID");
            } else {
                str = null;
            }
            Bundle arguments2 = LocalVideoPlayFragment.this.getArguments();
            if (arguments2 != null) {
                bundle = arguments2.getBundle("report_params");
            } else {
                bundle = null;
            }
            if (mediaControllerCompat != null) {
                LocalVideoPlayFragment localVideoPlayFragment = LocalVideoPlayFragment.this;
                if (str != null) {
                    if (cb6.e(mediaControllerCompat.getQueue(), str) < 0 && (aVar = localVideoPlayFragment.M) != null) {
                        aVar.a();
                    }
                    localVideoPlayFragment.b4().a(mediaControllerCompat);
                    LocalPlaybackViewModel c4 = localVideoPlayFragment.c4();
                    if (bundle == null) {
                        bundle2 = new Bundle();
                    } else {
                        bundle2 = bundle;
                    }
                    Bundle arguments3 = localVideoPlayFragment.getArguments();
                    boolean z = true;
                    if (arguments3 != null) {
                        z = arguments3.getBoolean("EXTRA_PLAY_WHEN_READY", true);
                    }
                    bundle2.putBoolean("EXTRA_PLAY_WHEN_READY", z);
                    Bundle arguments4 = localVideoPlayFragment.getArguments();
                    long j = 0;
                    if (arguments4 != null) {
                        j = arguments4.getLong("play_start_position", 0L);
                    }
                    bundle2.putLong("play_start_position", j);
                    Bundle arguments5 = localVideoPlayFragment.getArguments();
                    if (arguments5 != null) {
                        str2 = arguments5.getString("extra_trigger_tag");
                    }
                    bundle2.putString("from", str2);
                    dd8 dd8Var2 = dd8.a;
                    c4.G0(str, bundle2);
                    dd8Var = dd8.a;
                }
                if (dd8Var == null) {
                    localVideoPlayFragment.K4(mediaControllerCompat, bundle);
                }
            }
        }

        @Override // com.snaptube.videoPlayer.a.InterfaceC0467a
        public void h() {
            LocalVideoPlayFragment.this.L4("close_video_detail");
            LocalVideoPlayFragment.this.b4().h();
        }
    }

    /* loaded from: classes4.dex */
    public static final class d implements VideoControllerView.f {
        public d() {
        }

        @Override // com.snaptube.videoPlayer.VideoControllerView.f
        public void a() {
            LocalVideoPlayFragment.this.z4();
        }

        @Override // com.snaptube.videoPlayer.VideoControllerView.f
        public void b() {
            LocalVideoPlayFragment.this.C4();
        }

        @Override // com.snaptube.videoPlayer.VideoControllerView.f
        public void c() {
            LocalVideoPlayFragment.this.T4(false);
        }
    }

    /* loaded from: classes4.dex */
    public static final class e implements SeekBar.OnSeekBarChangeListener {
        public e() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            LocalVideoPlayFragment.this.X3().E.setText(e08.i(i * 1000));
            LocalVideoPlayFragment.this.f4().onProgressChanged(seekBar, i, z);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            LocalVideoPlayFragment.this.f4().onStartTrackingTouch(seekBar);
            PreviewTracker.b.a("click_video_drag_progress_bar").e(LocalVideoPlayFragment.this.c4().Z()).g("video_detail").j("drag").i();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            cr3.f(seekBar, "seekBar");
            LocalVideoPlayFragment.this.f4().onStopTrackingTouch(seekBar);
        }
    }

    /* loaded from: classes4.dex */
    public static final class f extends BottomSheetBehavior.g {
        public final /* synthetic */ jr2 a;
        public final /* synthetic */ LocalVideoPlayFragment b;

        public f(jr2 jr2Var, LocalVideoPlayFragment localVideoPlayFragment) {
            this.a = jr2Var;
            this.b = localVideoPlayFragment;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void a(View view, float f) {
            cr3.f(view, "bottomSheet");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void b(View view, int i) {
            boolean z;
            String str;
            cr3.f(view, "bottomSheet");
            SeekBar seekBar = this.a.y;
            if (i != 3) {
                z = true;
            } else {
                z = false;
            }
            seekBar.setEnabled(z);
            if (i != 3) {
                if (i != 4) {
                    str = null;
                } else {
                    str = "video_detail_playlist_fold";
                }
            } else {
                str = "video_detail_playlist_unfold";
            }
            if (str != null) {
                PreviewTracker.b.a(str).e(this.b.c4().Z()).i();
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class g implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public g(vu2 vu2Var) {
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

    public static final void I4(LocalVideoPlayFragment localVideoPlayFragment, MediaMetadataCompat mediaMetadataCompat) {
        String str;
        cr3.f(localVideoPlayFragment, "this$0");
        PreviewTracker previewTracker = new PreviewTracker();
        String Y3 = localVideoPlayFragment.Y3();
        if (Y3 == null) {
            Y3 = "backgroud";
        }
        PreviewTracker c2 = previewTracker.c(Y3);
        Bundle arguments = localVideoPlayFragment.getArguments();
        if (arguments != null) {
            str = arguments.getString("extra_trigger_tag");
        } else {
            str = null;
        }
        bo6.K().h("/video_detail", c2.j(str).e(mediaMetadataCompat).d());
    }

    private final void N4(float f2, View... viewArr) {
        j24 K2 = K2();
        if (K2 != null) {
            ViewAnimator.i((View[]) Arrays.copyOf(viewArr, viewArr.length)).o(f2).j(new AccelerateDecelerateInterpolator()).f(300L).d(K2).r();
        }
    }

    public static final void O4(LocalVideoPlayFragment localVideoPlayFragment) {
        cr3.f(localVideoPlayFragment, "this$0");
        ProgressBar progressBar = localVideoPlayFragment.X3().v;
        cr3.e(progressBar, "binding.pbLoading");
        progressBar.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int P3() {
        if (X3().e.getAspectRatioWidth() <= X3().e.getAspectRatioHeight()) {
            return pn2.a(472.0f);
        }
        int c2 = ib8.c(requireContext());
        int height = X3().b().getHeight();
        ProductionEnv.d("LocalVideoPlayFragment", "screenHeight " + c2 + ", rootHeight: " + height + ", anchorViewy: " + ((int) X3().b.getY()));
        return X3().b().getHeight() - ((int) X3().b.getY());
    }

    public static final void Q4(LocalVideoPlayFragment localVideoPlayFragment, DismissReason dismissReason) {
        cr3.f(localVideoPlayFragment, "this$0");
        FrameLayout frameLayout = localVideoPlayFragment.X3().i;
        cr3.e(frameLayout, "binding.flPlayerViewContainer");
        localVideoPlayFragment.N4(1.0f, frameLayout);
        localVideoPlayFragment.u = null;
    }

    public static /* synthetic */ void V4(LocalVideoPlayFragment localVideoPlayFragment, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        localVideoPlayFragment.U4(str, str2);
    }

    private final String Y3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString("from");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final yb3 b4() {
        return (yb3) this.G.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LocalPlaybackViewModel c4() {
        return (LocalPlaybackViewModel) this.B.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean e4() {
        MediaMetadataCompat mediaMetadataCompat = (MediaMetadataCompat) b4().getMetadata().f();
        if (mediaMetadataCompat != null) {
            return yl4.q(mediaMetadataCompat);
        }
        return false;
    }

    private final void i4() {
        M4();
        Q2().setNeedFirstAttachAnimation(false);
        Q2().setFullScreenEnable(true);
        Q2().k();
        Q2().setBackpressListener(new View.OnKeyListener() { // from class: o.p74
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                boolean q4;
                q4 = LocalVideoPlayFragment.q4(LocalVideoPlayFragment.this, view, i, keyEvent);
                return q4;
            }
        });
        jr2 X3 = X3();
        Toolbar toolbar = X3.B;
        cr3.e(toolbar, "toolbar");
        io7.f(toolbar, true, false, true, 2, null);
        X3.B.setNavigationOnClickListener(new View.OnClickListener() { // from class: o.q74
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LocalVideoPlayFragment.o4(LocalVideoPlayFragment.this, view);
            }
        });
        View containerView = X3.w.getContainerView();
        if (containerView != null) {
            containerView.setBackground(null);
        }
        X3.e.c(1920, 1080);
        BasePlayerView basePlayerView = X3.w;
        basePlayerView.getPlayerViewUIHelper().w(this.O);
        basePlayerView.setVideoFrameRadius(basePlayerView.getResources().getDimensionPixelSize(R.dimen.video_player_corner));
        X3.y.setOnSeekBarChangeListener(new e());
        O3(X3);
        X3.f.setOnClickListener(new View.OnClickListener() { // from class: o.r74
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LocalVideoPlayFragment.j4(LocalVideoPlayFragment.this, view);
            }
        });
        X3.f587o.setOnClickListener(new View.OnClickListener() { // from class: o.s74
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LocalVideoPlayFragment.k4(LocalVideoPlayFragment.this, view);
            }
        });
        X3.m.setOnClickListener(new View.OnClickListener() { // from class: o.t74
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LocalVideoPlayFragment.l4(LocalVideoPlayFragment.this, view);
            }
        });
        X3.p.setOnClickListener(new View.OnClickListener() { // from class: o.u74
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LocalVideoPlayFragment.m4(LocalVideoPlayFragment.this, view);
            }
        });
        X3.l.setOnClickListener(new View.OnClickListener() { // from class: o.v74
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LocalVideoPlayFragment.n4(LocalVideoPlayFragment.this, view);
            }
        });
        NestedBottomSheetHost nestedBottomSheetHost = X3().u;
        cr3.e(nestedBottomSheetHost, "binding.nbsHost");
        DependBottomSheetBehavior a2 = qs8.a(nestedBottomSheetHost);
        if (a2 != null) {
            a2.S(new f(X3, this));
        }
        X3.k.b().setCallback(new d());
        U2(new CommonPopupView.g() { // from class: o.w74
            @Override // com.snaptube.premium.views.CommonPopupView.g
            public final void H0(DismissReason dismissReason) {
                LocalVideoPlayFragment.p4(LocalVideoPlayFragment.this, dismissReason);
            }
        });
    }

    public static final void j4(LocalVideoPlayFragment localVideoPlayFragment, View view) {
        cr3.f(localVideoPlayFragment, "this$0");
        localVideoPlayFragment.A4();
    }

    public static final void k4(LocalVideoPlayFragment localVideoPlayFragment, View view) {
        cr3.f(localVideoPlayFragment, "this$0");
        localVideoPlayFragment.C4();
    }

    public static final void l4(LocalVideoPlayFragment localVideoPlayFragment, View view) {
        cr3.f(localVideoPlayFragment, "this$0");
        localVideoPlayFragment.z4();
    }

    public static final void m4(LocalVideoPlayFragment localVideoPlayFragment, View view) {
        cr3.f(localVideoPlayFragment, "this$0");
        localVideoPlayFragment.B4();
    }

    public static final void n4(LocalVideoPlayFragment localVideoPlayFragment, View view) {
        cr3.f(localVideoPlayFragment, "this$0");
        localVideoPlayFragment.y4();
    }

    public static final void o4(LocalVideoPlayFragment localVideoPlayFragment, View view) {
        cr3.f(localVideoPlayFragment, "this$0");
        localVideoPlayFragment.N2(DismissReason.CLOSE_BUTTON);
    }

    public static final void p4(LocalVideoPlayFragment localVideoPlayFragment, DismissReason dismissReason) {
        String str;
        cr3.f(localVideoPlayFragment, "this$0");
        tu2 tu2Var = localVideoPlayFragment.J;
        if (tu2Var != null) {
            tu2Var.invoke();
        }
        PreviewTracker e2 = PreviewTracker.b.a("close_video_detail").e((MediaMetadataCompat) localVideoPlayFragment.b4().getMetadata().f());
        Long l = null;
        if (dismissReason != null) {
            str = dismissReason.toTriggerTag();
        } else {
            str = null;
        }
        PreviewTracker j = e2.j(str);
        ForegroundTimeTrackHelper foregroundTimeTrackHelper = localVideoPlayFragment.I;
        if (foregroundTimeTrackHelper != null) {
            l = Long.valueOf(foregroundTimeTrackHelper.a());
        }
        j.h(IntentUtil.DURATION, l).i();
    }

    public static final boolean q4(LocalVideoPlayFragment localVideoPlayFragment, View view, int i, KeyEvent keyEvent) {
        cr3.f(localVideoPlayFragment, "this$0");
        return localVideoPlayFragment.H4();
    }

    private final boolean s4() {
        PlaybackStateCompat playbackStateCompat = (PlaybackStateCompat) b4().getPlaybackState().f();
        if (playbackStateCompat == null) {
            return false;
        }
        long position = playbackStateCompat.getPosition();
        MediaMetadataCompat mediaMetadataCompat = (MediaMetadataCompat) b4().getMetadata().f();
        if (mediaMetadataCompat == null || position < yl4.f(mediaMetadataCompat)) {
            return false;
        }
        return true;
    }

    public final void A4() {
        Integer num;
        PlaybackStateCompat playbackStateCompat = (PlaybackStateCompat) b4().getPlaybackState().f();
        Integer num2 = null;
        if (playbackStateCompat != null) {
            num = Integer.valueOf(playbackStateCompat.getState());
        } else {
            num = null;
        }
        if ((num != null && num.intValue() == 3) || (num != null && num.intValue() == 6)) {
            b4().pause();
            U4("click_pause", "manual");
        } else if ((num != null && num.intValue() == 2) || (num != null && num.intValue() == 1)) {
            b4().play();
            if (c4().A0()) {
                b4().seekTo(0L);
            }
            V4(this, "click_play", null, 2, null);
        } else {
            PlaybackStateCompat playbackStateCompat2 = (PlaybackStateCompat) b4().getPlaybackState().f();
            if (playbackStateCompat2 != null) {
                num2 = Integer.valueOf(playbackStateCompat2.getState());
            }
            ProductionEnv.d("LocalVideoPlayFragment", "onClick with state " + num2);
        }
    }

    public final void B4() {
        Long l;
        PlayerGuideAdPos playerGuideAdPos = PlayerGuideAdPos.AD_POS_VIDEO_PLAYBACK_SPEED;
        cr3.e(playerGuideAdPos, "AD_POS_VIDEO_PLAYBACK_SPEED");
        if (!r4()) {
            if (d4().b(playerGuideAdPos)) {
                IPlayerGuide d4 = d4();
                az3.a aVar = az3.a;
                String e0 = c4().e0();
                PlaybackStateCompat d0 = c4().d0();
                if (d0 != null) {
                    l = Long.valueOf(d0.getPosition());
                } else {
                    l = null;
                }
                d4.w(playerGuideAdPos, aVar.k(playerGuideAdPos, e0, l));
                return;
            }
            VideoSpeedGuideFragment.a aVar2 = VideoSpeedGuideFragment.v;
            FragmentManager childFragmentManager = getChildFragmentManager();
            cr3.e(childFragmentManager, "childFragmentManager");
            aVar2.c(childFragmentManager, P3());
        }
    }

    public final void C4() {
        c4().z0();
        LocalPlaybackViewModel.P0(c4(), "click_page_previous", null, 2, null);
        c4().E0(LocalPlaybackViewModel.From.VIDEO);
        V4(this, "click_previous", null, 2, null);
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: D4 */
    public PopupNestedContentLayout onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        PopupNestedContentLayout b2 = X3().b();
        cr3.e(b2, "binding.root");
        return b2;
    }

    public final void E4(PlaybackStateCompat playbackStateCompat) {
        S3();
        Y4(false);
        X3().A.n();
        CardView cardView = X3().d;
        cr3.e(cardView, "binding.cvErrorMaskView");
        cardView.setVisibility(0);
        if (playbackStateCompat.getErrorCode() == 0) {
            q48.e(requireContext(), R.string.the_video_resolution_is_not_supported_on_your_device);
        }
    }

    public final void F4() {
        boolean a2 = f4().a();
        ProductionEnv.d("LocalVideoPlayFragment", "onPauseState " + a2);
        S3();
        X3().A.n();
        if (!f4().a()) {
            Y4(false);
            X3().n.setActivated(false);
            if (c4().A0()) {
                if (this.u == null) {
                    b4().pause();
                    U4("click_pause", "play_end");
                }
                c4().O0("play_end", "play_end");
                P4(c4().g0());
            }
        }
    }

    public final void G4() {
        boolean a2 = f4().a();
        ProductionEnv.d("LocalVideoPlayFragment", "onPlayingState " + a2);
        S3();
        CardView cardView = X3().d;
        cr3.e(cardView, "binding.cvErrorMaskView");
        cardView.setVisibility(8);
        Y4(true);
        X3().A.q();
        if (!f4().a()) {
            X3().n.setActivated(true);
        }
    }

    public final boolean H4() {
        if (this.D) {
            T4(false);
            return true;
        }
        NestedBottomSheetHost nestedBottomSheetHost = X3().u;
        cr3.e(nestedBottomSheetHost, "binding.nbsHost");
        DependBottomSheetBehavior a2 = qs8.a(nestedBottomSheetHost);
        if (a2 == null || a2.g0() != 3 || a2.f0() >= X3().u.getHeight()) {
            return false;
        }
        a2.A0(4);
        return true;
    }

    public final void J4() {
        Y4(false);
        X3().A.n();
        if (!f4().a()) {
            X3().n.setActivated(false);
        }
    }

    public final void K4(MediaControllerCompat mediaControllerCompat, Bundle bundle) {
        String str;
        Uri uri;
        MediaControllerCompat.TransportControls transportControls;
        if (bundle != null) {
            str = bundle.getString("position_source");
        } else {
            str = null;
        }
        if (cr3.a("share_local_media", str) && (uri = (Uri) bundle.getParcelable("DATA_URI")) != null && (transportControls = mediaControllerCompat.getTransportControls()) != null) {
            transportControls.playFromUri(uri, bundle);
        }
    }

    public final void L4(String str) {
        boolean v4 = v4();
        this.v = v4;
        if (v4) {
            b4().pause();
            U4("click_pause", str);
        }
    }

    @Override // com.snaptube.premium.views.PopupFragment
    public boolean M2() {
        return false;
    }

    public final void M4() {
        this.y.removeCallbacks(this.z);
        this.y.postDelayed(this.z, this.A);
    }

    public final void O3(jr2 jr2Var) {
        ImageView imageView = jr2Var.m;
        cr3.e(imageView, "ivActionNext");
        zs0.c(imageView, 0.0f, 1, null);
        ImageView imageView2 = jr2Var.f587o;
        cr3.e(imageView2, "ivActionPreview");
        zs0.c(imageView2, 0.0f, 1, null);
        ImageView imageView3 = jr2Var.m;
        cr3.e(imageView3, "ivActionNext");
        zs0.c(imageView3, 0.0f, 1, null);
        ImageView imageView4 = jr2Var.p;
        cr3.e(imageView4, "ivActionSpeed");
        zs0.c(imageView4, 0.0f, 1, null);
        ImageView imageView5 = jr2Var.l;
        cr3.e(imageView5, "ivActionFull");
        zs0.c(imageView5, 0.0f, 1, null);
        FrameLayout frameLayout = jr2Var.f;
        cr3.e(frameLayout, "flActionPlay");
        zs0.c(frameLayout, 0.0f, 1, null);
    }

    @Override // com.snaptube.premium.views.PopupFragment
    public FrameLayout.LayoutParams P2() {
        return new FrameLayout.LayoutParams(-1, -1);
    }

    public final void P4(LocalPlaybackViewModel.b bVar) {
        if (!e4() && this.u == null) {
            R3();
            W3();
            PlaylistGuideFragment.a aVar = PlaylistGuideFragment.A;
            String b2 = bVar.b();
            int P3 = P3();
            Bundle bundle = new Bundle();
            bundle.putString("trigger_pos", bVar.a());
            dd8 dd8Var = dd8.a;
            PlaylistGuideFragment a2 = aVar.a(false, b2, P3, null, bundle);
            a2.U2(new CommonPopupView.g() { // from class: o.m74
                @Override // com.snaptube.premium.views.CommonPopupView.g
                public final void H0(DismissReason dismissReason) {
                    LocalVideoPlayFragment.Q4(LocalVideoPlayFragment.this, dismissReason);
                }
            });
            this.u = a2;
            a2.show(getChildFragmentManager(), "playlist_guide");
            FrameLayout frameLayout = X3().i;
            cr3.e(frameLayout, "binding.flPlayerViewContainer");
            N4(0.9f, frameLayout);
        }
    }

    public final int Q3(int i, int i2) {
        float f2 = i;
        if (f2 / i2 < a4()) {
            return (int) (f2 / a4());
        }
        return i2;
    }

    public final void R3() {
        b bVar = this.O;
        if (bVar != null) {
            bVar.b(null);
        }
        NestedBottomSheetHost nestedBottomSheetHost = X3().u;
        cr3.e(nestedBottomSheetHost, "binding.nbsHost");
        DependBottomSheetBehavior a2 = qs8.a(nestedBottomSheetHost);
        if (a2 != null) {
            a2.R0(null);
        }
    }

    public final void R4(LocalPlaybackViewModel.b bVar) {
        Long l;
        PlayerGuideAdPos playerGuideAdPos = PlayerGuideAdPos.AD_POS_VIDEO_DETAIL_CONTINUE_PLAY;
        cr3.e(playerGuideAdPos, "AD_POS_VIDEO_DETAIL_CONTINUE_PLAY");
        if (!r4()) {
            if (d4().b(playerGuideAdPos)) {
                IPlayerGuide d4 = d4();
                az3.a aVar = az3.a;
                String e0 = c4().e0();
                PlaybackStateCompat d0 = c4().d0();
                if (d0 != null) {
                    l = Long.valueOf(d0.getPosition());
                } else {
                    l = null;
                }
                d4.w(playerGuideAdPos, aVar.k(playerGuideAdPos, e0, l));
                return;
            }
            P4(bVar);
        }
    }

    public final void S3() {
        this.y.removeCallbacks(this.z);
        ProgressBar progressBar = X3().v;
        cr3.e(progressBar, "binding.pbLoading");
        if (progressBar.getVisibility() == 0) {
            ProgressBar progressBar2 = X3().v;
            cr3.e(progressBar2, "binding.pbLoading");
            progressBar2.setVisibility(8);
        }
    }

    public final void S4() {
        Long l;
        PlayerGuideAdPos playerGuideAdPos = PlayerGuideAdPos.AD_POS_VIDEO_FULL_SCREEN;
        cr3.e(playerGuideAdPos, "AD_POS_VIDEO_FULL_SCREEN");
        if (!r4()) {
            if (d4().b(playerGuideAdPos)) {
                IPlayerGuide d4 = d4();
                az3.a aVar = az3.a;
                String e0 = c4().e0();
                PlaybackStateCompat d0 = c4().d0();
                if (d0 != null) {
                    l = Long.valueOf(d0.getPosition());
                } else {
                    l = null;
                }
                d4.w(playerGuideAdPos, aVar.k(playerGuideAdPos, e0, l));
                return;
            }
            VideoPlayFullScreenGuideFragment.a aVar2 = VideoPlayFullScreenGuideFragment.u;
            FragmentManager childFragmentManager = getChildFragmentManager();
            cr3.e(childFragmentManager, "childFragmentManager");
            aVar2.c(childFragmentManager, t4());
        }
    }

    public final void T3() {
        com.snaptube.videoPlayer.a aVar = new com.snaptube.videoPlayer.a(getContext(), this.L);
        aVar.h(getContext());
        this.M = aVar;
    }

    public final void T4(boolean z) {
        int i;
        int i2;
        int dimensionPixelSize;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int dimensionPixelSize2;
        int i3;
        if (this.D == z) {
            return;
        }
        this.D = z;
        Toolbar toolbar = X3().B;
        cr3.e(toolbar, "binding.toolbar");
        int i4 = 8;
        if (!z) {
            i = 0;
        } else {
            i = 8;
        }
        toolbar.setVisibility(i);
        FrameLayout frameLayout = X3().i;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        int i5 = -2;
        if (z) {
            i2 = -1;
        } else {
            i2 = -2;
        }
        layoutParams.height = i2;
        if (z) {
            dimensionPixelSize = 0;
        } else {
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.local_video_player_view_margin_horizontal);
        }
        boolean z2 = layoutParams instanceof ViewGroup.MarginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
        if (z2) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginStart(dimensionPixelSize);
        }
        if (z2) {
            marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
        }
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.setMarginEnd(dimensionPixelSize);
        }
        frameLayout.setLayoutParams(layoutParams);
        FixedAspectRatioFrameLayout fixedAspectRatioFrameLayout = X3().e;
        ViewGroup.LayoutParams layoutParams2 = fixedAspectRatioFrameLayout.getLayoutParams();
        if (z) {
            i5 = -1;
        }
        layoutParams2.height = i5;
        fixedAspectRatioFrameLayout.setLayoutParams(layoutParams2);
        if (z) {
            X3().e.c(kb8.c(requireContext()), kb8.b(requireContext()));
        } else {
            FixedAspectRatioFrameLayout fixedAspectRatioFrameLayout2 = X3().e;
            int i6 = this.q;
            fixedAspectRatioFrameLayout2.c(i6, Q3(i6, this.r));
        }
        BasePlayerView basePlayerView = X3().w;
        if (z) {
            dimensionPixelSize2 = 0;
        } else {
            dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.video_player_corner);
        }
        basePlayerView.setVideoFrameRadius(dimensionPixelSize2);
        FragmentActivity requireActivity = requireActivity();
        if (z && this.q / this.r > 1.0f) {
            this.F = requireActivity.getRequestedOrientation();
            i3 = 11;
        } else {
            i3 = this.F;
        }
        requireActivity.setRequestedOrientation(i3);
        ju2.a aVar = ju2.a;
        FragmentActivity requireActivity2 = requireActivity();
        cr3.e(requireActivity2, "requireActivity()");
        aVar.a(requireActivity2, z);
        Q2().setDragEnable(!z);
        VideoControllerView b2 = X3().k.b();
        cr3.e(b2, "binding.includeControl.root");
        if (z) {
            i4 = 0;
        }
        b2.setVisibility(i4);
        Y4(X3().n.isActivated());
    }

    public final void U3(Bundle bundle) {
        com.snaptube.videoPlayer.a aVar = this.M;
        if (aVar != null) {
            aVar.a();
        }
        PlaylistGuideFragment playlistGuideFragment = this.u;
        if (playlistGuideFragment != null) {
            playlistGuideFragment.dismiss();
        }
        W3();
        MediaControllerCompat mediaController = b4().getMediaController();
        if (mediaController != null) {
            K4(mediaController, bundle);
        }
    }

    public final void U4(String str, String str2) {
        String str3;
        if (this.D) {
            str3 = "video_detail_full_screen";
        } else {
            str3 = "video_detail";
        }
        PreviewTracker previewTracker = new PreviewTracker();
        previewTracker.d().setEventName("Click");
        previewTracker.d().setAction(str);
        previewTracker.g(Z3());
        previewTracker.c(str3);
        previewTracker.e((MediaMetadataCompat) b4().getMetadata().f());
        previewTracker.h("trigger_tag", str2);
        previewTracker.i();
    }

    public final void V3(Bundle bundle) {
        String str;
        if (bundle != null) {
            str = bundle.getString("position_source");
        } else {
            str = null;
        }
        if (cr3.a("notification", str)) {
            W3();
        }
    }

    public final void W3() {
        FragmentManager fragmentManager;
        VideoSpeedGuideFragment.a aVar = VideoSpeedGuideFragment.v;
        FragmentManager childFragmentManager = getChildFragmentManager();
        cr3.e(childFragmentManager, "childFragmentManager");
        aVar.a(childFragmentManager);
        VideoPlayFullScreenGuideFragment.a aVar2 = VideoPlayFullScreenGuideFragment.u;
        FragmentManager childFragmentManager2 = getChildFragmentManager();
        cr3.e(childFragmentManager2, "childFragmentManager");
        aVar2.a(childFragmentManager2);
        VideoAsAudioGuideFragment.a aVar3 = VideoAsAudioGuideFragment.w;
        VideoPlayListFragment videoPlayListFragment = this.t;
        if (videoPlayListFragment != null) {
            fragmentManager = videoPlayListFragment.getChildFragmentManager();
        } else {
            fragmentManager = null;
        }
        aVar3.a(fragmentManager);
    }

    public final void W4(boolean z) {
        io8 io8Var;
        io8 io8Var2 = this.C;
        if (io8Var2 != null) {
            io8Var2.a(z);
        }
        if (z && (io8Var = this.C) != null) {
            io8Var.b(R.drawable.ic_youtube, R.string.player_video_popup_playasaudio_backbtn, null);
        }
    }

    public final jr2 X3() {
        return (jr2) this.s.getValue();
    }

    public final void X4(float f2) {
        PlaySpeed a2 = PlaySpeed.Companion.a(f2);
        if (e4()) {
            X3().p.setImageDrawable(zw1.a(requireContext(), ln.b(requireContext(), a2.getIcon()), R.color.content_weak));
        } else {
            X3().p.setImageResource(a2.getIcon());
        }
        X3().p.setEnabled(!e4());
    }

    public final void Y4(boolean z) {
        FrameLayout frameLayout = X3().i;
        cr3.e(frameLayout, "binding.flPlayerViewContainer");
        frameLayout.setVisibility(0);
        if (!this.D && !z) {
            FrameLayout frameLayout2 = X3().i;
            cr3.e(frameLayout2, "binding.flPlayerViewContainer");
            N4(0.9f, frameLayout2);
            return;
        }
        FrameLayout frameLayout3 = X3().i;
        cr3.e(frameLayout3, "binding.flPlayerViewContainer");
        N4(1.0f, frameLayout3);
    }

    public final String Z3() {
        if (e4()) {
            return "vault_video";
        }
        return "myfiles_download";
    }

    public final void Z4(PlaybackStateCompat playbackStateCompat) {
        if (playbackStateCompat != null && !f4().a()) {
            X3().y.setProgress((int) (playbackStateCompat.getPosition() / 1000));
        }
    }

    public final float a4() {
        return ((Number) this.N.getValue()).floatValue();
    }

    public final void a5() {
        if (s4()) {
            if (this.K == null) {
                this.K = X3().w.getStaticFrame();
            }
            c4().Q0(this.K);
            return;
        }
        c4().Q0(X3().w.getStaticFrame());
        this.K = null;
    }

    public final IPlayerGuide d4() {
        return (IPlayerGuide) this.E.getValue();
    }

    @Override // com.snaptube.premium.views.PopupFragment
    public void dismiss() {
        if (this.D) {
            T4(false);
        }
        W3();
        super.dismiss();
    }

    public final x74 f4() {
        return (x74) this.H.getValue();
    }

    public final void g4(LocalPlaybackViewModel.b bVar) {
        R4(bVar);
    }

    public final void h4() {
        if (this.t == null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            cr3.e(childFragmentManager, "childFragmentManager");
            FragmentTransaction beginTransaction = childFragmentManager.beginTransaction();
            cr3.e(beginTransaction, "beginTransaction()");
            int id = X3().h.getId();
            VideoPlayListFragment b2 = VideoPlayListFragment.q.b(e4());
            b2.g3(new tu2() { // from class: com.snaptube.premium.preview.video.LocalVideoPlayFragment$initPlayList$1$1$1
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m172invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m172invoke() {
                    LocalVideoPlayFragment localVideoPlayFragment = LocalVideoPlayFragment.this;
                    localVideoPlayFragment.g4(localVideoPlayFragment.c4().g0());
                }
            });
            b2.f3(new tu2() { // from class: com.snaptube.premium.preview.video.LocalVideoPlayFragment$initPlayList$1$1$2
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m173invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m173invoke() {
                    NestedBottomSheetHost nestedBottomSheetHost = LocalVideoPlayFragment.this.X3().u;
                    cr3.e(nestedBottomSheetHost, "binding.nbsHost");
                    DependBottomSheetBehavior a2 = qs8.a(nestedBottomSheetHost);
                    if (a2 == null) {
                        return;
                    }
                    a2.A0(4);
                }
            });
            b2.h3(new vu2() { // from class: com.snaptube.premium.preview.video.LocalVideoPlayFragment$initPlayList$1$1$3
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke(((Number) obj).intValue());
                    return dd8.a;
                }

                public final void invoke(int i) {
                    NestedBottomSheetHost nestedBottomSheetHost = LocalVideoPlayFragment.this.X3().u;
                    cr3.e(nestedBottomSheetHost, "binding.nbsHost");
                    DependBottomSheetBehavior a2 = qs8.a(nestedBottomSheetHost);
                    if (a2 == null) {
                        return;
                    }
                    a2.Q0(i);
                }
            });
            b2.e3(new tu2() { // from class: com.snaptube.premium.preview.video.LocalVideoPlayFragment$initPlayList$1$1$4
                {
                    super(0);
                }

                @Override // o.tu2
                @NotNull
                public final Integer invoke() {
                    int P3;
                    P3 = LocalVideoPlayFragment.this.P3();
                    return Integer.valueOf(P3);
                }
            });
            this.t = b2;
            dd8 dd8Var = dd8.a;
            beginTransaction.add(id, b2, "VideoPlayListFragment");
            beginTransaction.commitNowAllowingStateLoss();
        }
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        T3();
        c4().u0().i(this, new g(new vu2() { // from class: com.snaptube.premium.preview.video.LocalVideoPlayFragment$onCreate$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Bitmap) obj);
                return dd8.a;
            }

            public final void invoke(@Nullable Bitmap bitmap) {
                if (bitmap != null) {
                    LocalVideoPlayFragment.this.X3().r.setImageBitmap(bitmap);
                }
            }
        }));
        this.I = new ForegroundTimeTrackHelper(this);
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        com.snaptube.videoPlayer.a aVar;
        b4().e(PlaySpeed.NORMAL);
        Context context = getContext();
        if (context != null && (aVar = this.M) != null) {
            aVar.j(context);
        }
        super.onDestroy();
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        MediaControllerCompat.TransportControls transportControls;
        MusicBarViewModel.a aVar = MusicBarViewModel.f;
        aVar.d((MediaMetadataCompat) b4().getMetadata().f(), (PlaybackStateCompat) b4().getPlaybackState().f());
        MediaControllerCompat mediaController = b4().getMediaController();
        if (mediaController != null && (transportControls = mediaController.getTransportControls()) != null) {
            transportControls.stop();
        }
        this.K = null;
        if (c4().b0() != 7) {
            aVar.f();
        }
        super.onDestroyView();
    }

    @Override // o.eg3
    public void onNewIntent(Intent intent) {
        String str;
        Bundle bundle;
        MediaControllerCompat.TransportControls transportControls;
        cr3.f(intent, "intent");
        com.snaptube.videoPlayer.a aVar = this.M;
        if (aVar != null && aVar.m()) {
            Bundle arguments = getArguments();
            dd8 dd8Var = null;
            if (arguments != null) {
                str = arguments.getString("phoenix.intent.extra.MEDIA_ID");
            } else {
                str = null;
            }
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                bundle = arguments2.getBundle("report_params");
            } else {
                bundle = null;
            }
            if (str != null) {
                if (!cr3.a(this.x, str)) {
                    V3(bundle);
                }
                MediaControllerCompat mediaController = b4().getMediaController();
                if (mediaController != null && (transportControls = mediaController.getTransportControls()) != null) {
                    transportControls.playFromMediaId(str, bundle);
                    dd8Var = dd8.a;
                }
            }
            if (dd8Var == null) {
                U3(bundle);
            }
            c4().J0();
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        R3();
        if (!Q2().m()) {
            L4("background");
        }
        super.onPause();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.v) {
            b4().play();
        }
        ju2.a aVar = ju2.a;
        FragmentActivity requireActivity = requireActivity();
        cr3.e(requireActivity, "requireActivity()");
        aVar.a(requireActivity, this.D);
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        p44.c(b4().getMetadata(), this, new rd5() { // from class: o.n74
            @Override // o.rd5
            public final void onChanged(Object obj) {
                LocalVideoPlayFragment.I4(LocalVideoPlayFragment.this, (MediaMetadataCompat) obj);
            }
        });
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onStop() {
        this.y.removeCallbacks(this.z);
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.remove("from");
        }
        super.onStop();
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        PopupNestedContentLayout b2 = X3().b();
        cr3.e(b2, "binding.root");
        io7.f(b2, false, true, false, 5, null);
        i4();
        w4();
    }

    public final boolean r4() {
        if (e4() && Build.VERSION.SDK_INT != 26) {
            return true;
        }
        return false;
    }

    public final boolean t4() {
        int i = this.q;
        if (i == -1) {
            i = X3().e.getAspectRatioWidth();
        }
        int i2 = this.r;
        if (i2 == -1) {
            i2 = X3().e.getAspectRatioHeight();
        }
        if (i == 0 || i2 == 0 || i / i2 >= 1.0f) {
            return false;
        }
        return true;
    }

    public final boolean u4() {
        MediaControllerCompat a2;
        Bundle extras;
        FragmentActivity activity = getActivity();
        if (activity == null || (a2 = z5.a(activity)) == null || (extras = a2.getExtras()) == null || extras.getBoolean("IS_MUSIC_PLAYLIST", false)) {
            return false;
        }
        return true;
    }

    public final boolean v4() {
        MediaControllerCompat mediaController;
        Integer num;
        PlaybackStateCompat playbackState;
        Bundle extras;
        if (u4() && ((mediaController = b4().getMediaController()) == null || (extras = mediaController.getExtras()) == null || !extras.getBoolean("IS_PLAYBACK_COMPLETED"))) {
            List d2 = uu0.d(3);
            MediaControllerCompat mediaController2 = b4().getMediaController();
            if (mediaController2 != null && (playbackState = mediaController2.getPlaybackState()) != null) {
                num = Integer.valueOf(playbackState.getState());
            } else {
                num = null;
            }
            if (CollectionsKt___CollectionsKt.P(d2, num)) {
                return true;
            }
        }
        return false;
    }

    public final void w4() {
        c4().w0().i(getViewLifecycleOwner(), new g(new vu2() { // from class: com.snaptube.premium.preview.video.LocalVideoPlayFragment$observe$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((LocalPlaybackViewModel.VideoMode) obj);
                return dd8.a;
            }

            public final void invoke(LocalPlaybackViewModel.VideoMode videoMode) {
                if (videoMode == LocalPlaybackViewModel.VideoMode.AUDIO) {
                    LocalVideoPlayFragment.this.W4(true);
                } else {
                    LocalVideoPlayFragment.this.W4(false);
                }
                if (videoMode.getNeedConnectPlayer()) {
                    LocalVideoPlayFragment.this.X3().x.l();
                    return;
                }
                ImageView imageView = LocalVideoPlayFragment.this.X3().r;
                cr3.e(imageView, "binding.ivStaticFrame");
                imageView.setVisibility(0);
                LocalVideoPlayFragment.this.a5();
                LocalVideoPlayFragment.this.X3().x.j();
            }
        }));
        final yb3 b4 = b4();
        b4.getMetadata().i(getViewLifecycleOwner(), new g(new vu2() { // from class: com.snaptube.premium.preview.video.LocalVideoPlayFragment$observe$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((MediaMetadataCompat) obj);
                return dd8.a;
            }

            public final void invoke(@Nullable MediaMetadataCompat mediaMetadataCompat) {
                String str;
                CharSequence title;
                String d2 = mediaMetadataCompat != null ? yl4.d(mediaMetadataCompat) : null;
                ProductionEnv.d("LocalVideoPlayFragment", "meta change " + d2);
                if (mediaMetadataCompat == null) {
                    return;
                }
                String d3 = yl4.d(mediaMetadataCompat);
                MediaDescriptionCompat t = yl4.t(mediaMetadataCompat);
                if (t != null && (title = t.getTitle()) != null) {
                    LocalVideoPlayFragment localVideoPlayFragment = LocalVideoPlayFragment.this;
                    if (!cr3.a(localVideoPlayFragment.X3().A.getText(), title)) {
                        localVideoPlayFragment.X3().A.setText(title);
                    }
                }
                long f2 = yl4.f(mediaMetadataCompat);
                LocalVideoPlayFragment.this.X3().y.setMax((int) (f2 / 1000));
                LocalVideoPlayFragment.this.Z4((PlaybackStateCompat) b4.getPlaybackState().f());
                LocalVideoPlayFragment.this.X3().C.setText(e08.i(f2));
                if (d3 != null) {
                    str = LocalVideoPlayFragment.this.x;
                    if (!cr3.a(d3, str)) {
                        LocalPlayGuideHelper.h.x(LocalVideoPlayFragment.this.getActivity());
                    }
                }
                LocalVideoPlayFragment.this.x = d3;
                LocalVideoPlayFragment.this.h4();
            }
        }));
        g87 m0 = c4().m0();
        j24 viewLifecycleOwner = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
        FlowKt.c(m0, viewLifecycleOwner, null, new vu2() { // from class: com.snaptube.premium.preview.video.LocalVideoPlayFragment$observe$2$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((PlaybackStateCompat) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull PlaybackStateCompat playbackStateCompat) {
                boolean u4;
                int i;
                cr3.f(playbackStateCompat, RemoteConfigConstants$ResponseFieldKey.STATE);
                u4 = LocalVideoPlayFragment.this.u4();
                if (u4) {
                    i = LocalVideoPlayFragment.this.w;
                    if (i != playbackStateCompat.getState()) {
                        LocalVideoPlayFragment.this.w = playbackStateCompat.getState();
                        int state = playbackStateCompat.getState();
                        if (state == 0 || state == 1) {
                            LocalVideoPlayFragment.this.J4();
                        } else if (state == 2) {
                            LocalVideoPlayFragment.this.F4();
                        } else if (state == 3) {
                            LocalVideoPlayFragment.this.G4();
                        } else if (state == 6) {
                            LocalVideoPlayFragment.this.x4();
                        } else if (state == 7) {
                            LocalVideoPlayFragment.this.E4(playbackStateCompat);
                        }
                    }
                    LocalVideoPlayFragment.this.Z4(playbackStateCompat);
                    LocalVideoPlayFragment.this.X4(playbackStateCompat.getPlaybackSpeed());
                }
            }
        }, 2, null);
        b4().b().i(this, new g(new vu2() { // from class: com.snaptube.premium.preview.video.LocalVideoPlayFragment$observe$3
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Boolean) obj);
                return dd8.a;
            }

            public final void invoke(Boolean bool) {
                if (LocalVideoPlayFragment.this.c4().w0().f() == LocalPlaybackViewModel.VideoMode.NORMAL) {
                    ImageView imageView = LocalVideoPlayFragment.this.X3().r;
                    cr3.e(imageView, "binding.ivStaticFrame");
                    imageView.setVisibility(8);
                }
            }
        }));
        b4().i().i(this, new g(new vu2() { // from class: com.snaptube.premium.preview.video.LocalVideoPlayFragment$observe$4
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Boolean) obj);
                return dd8.a;
            }

            public final void invoke(Boolean bool) {
                LocalVideoPlayFragment.this.N2(DismissReason.NOT_PLAYABLE_FILE);
            }
        }));
        final g87 s0 = c4().s0();
        io2 io2Var = new io2() { // from class: com.snaptube.premium.preview.video.LocalVideoPlayFragment$observe$$inlined$filter$1

            /* renamed from: com.snaptube.premium.preview.video.LocalVideoPlayFragment$observe$$inlined$filter$1$2  reason: invalid class name */
            /* loaded from: classes4.dex */
            public static final class AnonymousClass2 implements jo2 {
                public final /* synthetic */ jo2 a;
                public final /* synthetic */ LocalVideoPlayFragment b;

                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @DebugMetadata(c = "com.snaptube.premium.preview.video.LocalVideoPlayFragment$observe$$inlined$filter$1$2", f = "LocalVideoPlayFragment.kt", i = {}, l = {Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "emit", n = {}, s = {})
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
                /* renamed from: com.snaptube.premium.preview.video.LocalVideoPlayFragment$observe$$inlined$filter$1$2$1  reason: invalid class name */
                /* loaded from: classes4.dex */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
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

                public AnonymousClass2(jo2 jo2Var, LocalVideoPlayFragment localVideoPlayFragment) {
                    this.a = jo2Var;
                    this.b = localVideoPlayFragment;
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
                @Override // o.jo2
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.snaptube.premium.preview.video.LocalVideoPlayFragment$observe$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.snaptube.premium.preview.video.LocalVideoPlayFragment$observe$$inlined$filter$1$2$1 r0 = (com.snaptube.premium.preview.video.LocalVideoPlayFragment$observe$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.snaptube.premium.preview.video.LocalVideoPlayFragment$observe$$inlined$filter$1$2$1 r0 = new com.snaptube.premium.preview.video.LocalVideoPlayFragment$observe$$inlined$filter$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = o.dr3.f()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.c.b(r6)
                        goto L4b
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.c.b(r6)
                        o.jo2 r6 = r4.a
                        r2 = r5
                        com.snaptube.premium.preview.video.LocalPlaybackViewModel$b r2 = (com.snaptube.premium.preview.video.LocalPlaybackViewModel.b) r2
                        com.snaptube.premium.preview.video.LocalVideoPlayFragment r2 = r4.b
                        boolean r2 = com.snaptube.premium.preview.video.LocalVideoPlayFragment.p3(r2)
                        r2 = r2 ^ r3
                        if (r2 == 0) goto L4b
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L4b
                        return r1
                    L4b:
                        o.dd8 r5 = o.dd8.a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.preview.video.LocalVideoPlayFragment$observe$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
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
        };
        j24 viewLifecycleOwner2 = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner2, "viewLifecycleOwner");
        FlowKt.c(io2Var, viewLifecycleOwner2, null, new vu2() { // from class: com.snaptube.premium.preview.video.LocalVideoPlayFragment$observe$6
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((LocalPlaybackViewModel.b) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull LocalPlaybackViewModel.b bVar) {
                cr3.f(bVar, "it");
                LocalVideoPlayFragment.this.g4(bVar);
            }
        }, 2, null);
    }

    public final void x4() {
        M4();
        CardView cardView = X3().d;
        cr3.e(cardView, "binding.cvErrorMaskView");
        cardView.setVisibility(8);
    }

    public final void y4() {
        if (r4()) {
            T4(!this.D);
        } else {
            S4();
        }
    }

    public final void z4() {
        c4().y0();
        LocalPlaybackViewModel.P0(c4(), "click_page_next", null, 2, null);
        c4().D0(LocalPlaybackViewModel.From.VIDEO);
        V4(this, "click_next", null, 2, null);
    }
}
