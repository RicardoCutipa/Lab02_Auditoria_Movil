package com.snaptube.premium.playback.feed;

import android.content.Intent;
import android.os.Parcelable;
import android.util.LruCache;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.g;
import androidx.lifecycle.n;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.mixed_list.player.StopMode;
import com.snaptube.player.log.PlayTrace;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.player_guide.f;
import com.snaptube.playerv2.OnlinePlayerProvider;
import com.snaptube.playerv2.manager.PlayerManagerImpl;
import com.snaptube.playerv2.player.IPlayer;
import com.snaptube.playerv2.views.PlaybackControlView;
import com.snaptube.playerv2.views.PlaybackView;
import com.snaptube.premium.R;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.playback.detail.DeviceOrientationHelper;
import com.snaptube.premium.playback.window.WindowPlaybackService;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.at5;
import o.bo6;
import o.ce3;
import o.cr3;
import o.dg3;
import o.e45;
import o.eb3;
import o.ha4;
import o.ht5;
import o.i14;
import o.ic3;
import o.ie3;
import o.j24;
import o.le3;
import o.lr5;
import o.m03;
import o.me3;
import o.nf1;
import o.nf3;
import o.ra3;
import o.rc3;
import o.sa3;
import o.st5;
import o.td3;
import o.tu2;
import o.ub0;
import o.ve2;
import o.we2;
import o.wu5;
import o.zt5;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0096\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\bõ\u0001ø\u0001ü\u0001\u0080\u0002\b\u0016\u0018\u0000 h2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002\u0087\u0001B\u0019\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001aH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\"\u0010!J)\u0010%\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010$\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b'\u0010(J!\u0010*\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020)2\b\b\u0002\u0010$\u001a\u00020\bH\u0002¢\u0006\u0004\b*\u0010+JA\u00101\u001a\u00020\u001a2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010,\u001a\u00020\b2\b\b\u0002\u0010-\u001a\u00020\b2\b\b\u0002\u0010/\u001a\u00020.2\b\b\u0002\u00100\u001a\u00020\bH\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u001aH\u0002¢\u0006\u0004\b3\u0010!J\u000f\u00104\u001a\u00020\u001aH\u0002¢\u0006\u0004\b4\u0010!J\u0017\u00106\u001a\u00020\u001a2\u0006\u00105\u001a\u00020\bH\u0002¢\u0006\u0004\b6\u0010\u001fJ\u000f\u00107\u001a\u00020\u001aH\u0002¢\u0006\u0004\b7\u0010!J!\u00109\u001a\u00020\b2\u0006\u00108\u001a\u00020\u000f2\b\b\u0002\u0010$\u001a\u00020\bH\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u001a2\u0006\u0010;\u001a\u00020\bH\u0002¢\u0006\u0004\b<\u0010\u001fJ\u000f\u0010=\u001a\u00020\u001aH\u0002¢\u0006\u0004\b=\u0010!J\u000f\u0010>\u001a\u00020\u001aH\u0002¢\u0006\u0004\b>\u0010!J\u001f\u0010A\u001a\u00020\u001a2\u0006\u0010?\u001a\u00020\b2\u0006\u0010@\u001a\u00020.H\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u00020\u001a2\u0006\u0010D\u001a\u00020CH\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010I\u001a\u00020\u001a2\u0006\u0010H\u001a\u00020GH\u0002¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\u001a2\u0006\u0010K\u001a\u00020\bH\u0002¢\u0006\u0004\bL\u0010\u001fJ\u000f\u0010M\u001a\u00020\bH\u0002¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u001aH\u0002¢\u0006\u0004\bO\u0010!J\u0017\u0010P\u001a\u00020\u001a2\u0006\u0010H\u001a\u00020\u0013H\u0002¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\u001aH\u0014¢\u0006\u0004\bR\u0010!J\u000f\u0010S\u001a\u00020\bH\u0014¢\u0006\u0004\bS\u0010NJ'\u0010T\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bT\u0010UJ'\u0010V\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bV\u0010UJ\u0017\u0010X\u001a\u00020\u001a2\u0006\u0010W\u001a\u00020\bH\u0016¢\u0006\u0004\bX\u0010\u001fJ\u000f\u0010Y\u001a\u00020\bH\u0016¢\u0006\u0004\bY\u0010NJ\u0017\u0010Z\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\bH\u0015¢\u0006\u0004\bZ\u0010[J\u001f\u0010]\u001a\u00020\\2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\bH\u0014¢\u0006\u0004\b]\u0010^J\u0019\u0010_\u001a\u00020\u001a2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\bH\u0014¢\u0006\u0004\ba\u0010NJ\u0017\u0010b\u001a\u00020\u001a2\u0006\u00108\u001a\u00020\u000fH\u0016¢\u0006\u0004\bb\u0010`J\u001f\u0010c\u001a\u00020\u001a2\u0006\u00108\u001a\u00020\u000f2\u0006\u00105\u001a\u00020\bH\u0016¢\u0006\u0004\bc\u0010dJ\u001f\u0010e\u001a\u00020\b2\u0006\u00108\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\be\u0010:J\u0015\u0010h\u001a\u00020\u001a2\u0006\u0010g\u001a\u00020f¢\u0006\u0004\bh\u0010iJ\u0017\u0010j\u001a\u00020\u001a2\u0006\u0010g\u001a\u00020fH\u0016¢\u0006\u0004\bj\u0010iJ\u000f\u0010k\u001a\u00020\u001aH\u0014¢\u0006\u0004\bk\u0010!J\u000f\u0010l\u001a\u00020\u001aH\u0014¢\u0006\u0004\bl\u0010!J\u000f\u0010m\u001a\u00020\u001aH\u0014¢\u0006\u0004\bm\u0010!J\u000f\u0010n\u001a\u00020\u001aH\u0014¢\u0006\u0004\bn\u0010!J\u000f\u0010o\u001a\u00020\u001aH\u0016¢\u0006\u0004\bo\u0010!J\u000f\u0010p\u001a\u00020\u001aH\u0016¢\u0006\u0004\bp\u0010!J\u000f\u0010q\u001a\u00020\u001aH\u0016¢\u0006\u0004\bq\u0010!J'\u0010u\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010s\u001a\u00020r2\u0006\u0010t\u001a\u00020\bH\u0016¢\u0006\u0004\bu\u0010vJ\u001f\u0010y\u001a\u00020\u001a2\u0006\u0010w\u001a\u00020\b2\u0006\u0010x\u001a\u00020\u0013H\u0016¢\u0006\u0004\by\u0010zJ!\u0010~\u001a\u00020\u001a2\b\u0010|\u001a\u0004\u0018\u00010{2\u0006\u0010}\u001a\u00020{H\u0016¢\u0006\u0004\b~\u0010\u007fJ\u0011\u0010\u0080\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b\u0080\u0001\u0010!J\u001e\u0010\u0083\u0001\u001a\u00020\u001a2\n\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0081\u0001H\u0016¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J$\u0010\u0087\u0001\u001a\u00020\u001a2\u0007\u0010\u0085\u0001\u001a\u00020\u00132\u0007\u0010\u0086\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u0011\u0010\u0089\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b\u0089\u0001\u0010!J!\u0010\u008d\u0001\u001a\u00020\u001a2\r\u0010\u008c\u0001\u001a\b0\u008a\u0001j\u0003`\u008b\u0001H\u0016¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J&\u0010\u0092\u0001\u001a\u00020\u001a2\b\u0010\u0090\u0001\u001a\u00030\u008f\u00012\b\u0010\u0091\u0001\u001a\u00030\u008f\u0001H\u0016¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0011\u0010\u0094\u0001\u001a\u00020\u001aH\u0014¢\u0006\u0005\b\u0094\u0001\u0010!J\u001a\u0010\u0096\u0001\u001a\u00020\u001a2\u0007\u0010\u0095\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0096\u0001\u0010\u001fJ\u0011\u0010\u0097\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0097\u0001\u0010NJ\u0011\u0010\u0098\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b\u0098\u0001\u0010!J\u001c\u0010\u0099\u0001\u001a\u00020\u001a2\b\u0010\u0090\u0001\u001a\u00030\u008f\u0001H\u0016¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u0011\u0010\u009b\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b\u009b\u0001\u0010NJ\u0014\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u0014\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u001a\u0010¡\u0001\u001a\u00020\u001a2\u0007\u0010 \u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b¡\u0001\u0010\u001fJ\u0019\u0010¢\u0001\u001a\u00020\u001a2\u0006\u0010H\u001a\u00020GH\u0016¢\u0006\u0005\b¢\u0001\u0010JJ\u0011\u0010£\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b£\u0001\u0010NJ\u0011\u0010¤\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b¤\u0001\u0010!J\u0011\u0010¥\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0005\b¥\u0001\u0010!J\u001a\u0010§\u0001\u001a\u00020\u001a2\u0007\u0010¦\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b§\u0001\u0010\u001fR\u001e\u0010\u0007\u001a\u00020\u00068\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b\u0087\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010«\u0001R\u0018\u0010®\u0001\u001a\u00030¬\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u00ad\u0001R'\u0010´\u0001\u001a\u00030¯\u00018\u0004X\u0084\u0004¢\u0006\u0017\n\u0006\b\u0083\u0001\u0010°\u0001\u0012\u0005\b³\u0001\u0010!\u001a\u0006\b±\u0001\u0010²\u0001R\u001b\u0010·\u0001\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R/\u0010½\u0001\u001a\u0005\u0018\u00010¸\u00012\n\u0010¹\u0001\u001a\u0005\u0018\u00010¸\u00018\u0004@BX\u0084\u000e¢\u0006\u000f\n\u0005\b~\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001R-\u0010À\u0001\u001a\u0004\u0018\u00010\u000f2\t\u0010¹\u0001\u001a\u0004\u0018\u00010\u000f8\u0004@BX\u0084\u000e¢\u0006\u000f\n\u0005\by\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010\u009d\u0001R.\u0010Ä\u0001\u001a\u0004\u0018\u00010\u00152\t\u0010¹\u0001\u001a\u0004\u0018\u00010\u00158\u0004@BX\u0084\u000e¢\u0006\u0010\n\u0006\b\u0092\u0001\u0010Á\u0001\u001a\u0006\bÂ\u0001\u0010Ã\u0001R(\u0010Æ\u0001\u001a\u00020\b2\u0007\u0010¹\u0001\u001a\u00020\b8\u0004@BX\u0084\u000e¢\u0006\u000e\n\u0005\bp\u0010«\u0001\u001a\u0005\bÅ\u0001\u0010NR)\u0010È\u0001\u001a\u00020\b2\u0007\u0010¹\u0001\u001a\u00020\b8\u0004@BX\u0084\u000e¢\u0006\u000f\n\u0006\b§\u0001\u0010«\u0001\u001a\u0005\bÇ\u0001\u0010NR(\u0010Ê\u0001\u001a\u00020\b2\u0007\u0010¹\u0001\u001a\u00020\b8\u0004@BX\u0084\u000e¢\u0006\u000e\n\u0005\bY\u0010«\u0001\u001a\u0005\bÉ\u0001\u0010NR)\u0010Ë\u0001\u001a\u00020\b2\u0007\u0010¹\u0001\u001a\u00020\b8\u0004@BX\u0084\u000e¢\u0006\u000f\n\u0006\b£\u0001\u0010«\u0001\u001a\u0005\bË\u0001\u0010NR\u001b\u0010Î\u0001\u001a\u0005\u0018\u00010Ì\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bX\u0010Í\u0001R\u001c\u0010Ò\u0001\u001a\u0005\u0018\u00010Ï\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R\"\u0010Õ\u0001\u001a\u000b\u0012\u0004\u0012\u00020f\u0018\u00010Ó\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010Ô\u0001R\u0019\u0010Ö\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010«\u0001R\u0019\u0010Ø\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b×\u0001\u0010«\u0001R\u0017\u0010W\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bo\u0010«\u0001R\u0019\u0010Ù\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010«\u0001R\u0019\u0010Û\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010«\u0001R\u001a\u0010ß\u0001\u001a\u00030Ü\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010Þ\u0001R\u0018\u0010à\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bT\u0010«\u0001R\u0018\u0010â\u0001\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bb\u0010á\u0001R\u0018\u0010ã\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\be\u0010«\u0001R\u001c\u0010ç\u0001\u001a\u0005\u0018\u00010ä\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0001\u0010æ\u0001R \u0010ì\u0001\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bè\u0001\u0010é\u0001\u001a\u0006\bê\u0001\u0010ë\u0001R \u0010ð\u0001\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bí\u0001\u0010é\u0001\u001a\u0006\bî\u0001\u0010ï\u0001R \u0010ô\u0001\u001a\u00030ñ\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b_\u0010é\u0001\u001a\u0006\bò\u0001\u0010ó\u0001R\u0018\u0010÷\u0001\u001a\u00030õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010ö\u0001R\u001f\u0010û\u0001\u001a\u00030ø\u00018\u0002X\u0082\u0004¢\u0006\u000f\n\u0006\b\u009c\u0001\u0010ù\u0001\u0012\u0005\bú\u0001\u0010!R\u0018\u0010ÿ\u0001\u001a\u00030ü\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bý\u0001\u0010þ\u0001R\u0018\u0010\u0082\u0002\u001a\u00030\u0080\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bá\u0001\u0010\u0081\u0002R\u001a\u0010\u0086\u0002\u001a\u0005\u0018\u00010\u0083\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0084\u0002\u0010\u0085\u0002¨\u0006\u0087\u0002"}, d2 = {"Lcom/snaptube/premium/playback/feed/FeedPlaybackControllerImpl;", "Lo/sa3;", "Lo/e45$b;", "Lo/lr5$d;", "Lo/me3;", "Lcom/snaptube/premium/playback/detail/DeviceOrientationHelper$a;", "Landroidx/fragment/app/FragmentActivity;", "mActivity", "", "multiPlayer", "<init>", "(Landroidx/fragment/app/FragmentActivity;Z)V", "Lo/eb3;", "l0", "()Lo/eb3;", "Lo/ic3;", "container", "Lcom/snaptube/exoplayer/impl/VideoDetailInfo;", "video", "", "playMode", "Lcom/snaptube/exoplayer/impl/VideoPlayInfo;", "i0", "(Lo/ic3;Lcom/snaptube/exoplayer/impl/VideoDetailInfo;I)Lcom/snaptube/exoplayer/impl/VideoPlayInfo;", "playInfo", "fromPrepare", "Lo/dd8;", "V0", "(Lo/ic3;Lcom/snaptube/exoplayer/impl/VideoPlayInfo;Z)V", "needFluencyMonitor", "W0", "(Z)V", "M0", "()V", "N0", "mediaContainer", "isFullscreen", "y0", "(Lo/ic3;Lcom/snaptube/exoplayer/impl/VideoDetailInfo;Z)V", "e1", "(Lcom/snaptube/exoplayer/impl/VideoDetailInfo;)V", "Landroid/view/ViewGroup;", "x0", "(Landroid/view/ViewGroup;Z)V", "shouldResetPlayer", "isReplaying", "", "triggerPos", "rememberPosition", "X0", "(Lo/ic3;ZZLjava/lang/String;Z)V", "J0", "S0", "isReverse", "Q0", "R0", "newMediaContainer", "j0", "(Lo/ic3;Z)Z", "fromPause", "Z0", "L0", "c1", "fromReplay", "triggerTag", "d1", "(ZLjava/lang/String;)V", "", "volume", "T0", "(F)V", "Lcom/snaptube/premium/playback/detail/DeviceOrientationHelper$DeviceOrientation;", "orientation", "v0", "(Lcom/snaptube/premium/playback/detail/DeviceOrientationHelper$DeviceOrientation;)V", SnapAdConstants.VALUE_ORI_PORTRAIT, "D0", "U0", "()Z", "w0", "K0", "(I)V", "G0", "B0", "v", "(Lo/ic3;Lcom/snaptube/exoplayer/impl/VideoDetailInfo;I)V", "P", "isLooping", "m", CampaignEx.JSON_KEY_AD_K, "m0", "(Z)I", "Lcom/snaptube/playerv2/views/PlaybackControlView$ComponentType;", "E0", "(Lo/ic3;Z)Lcom/snaptube/playerv2/views/PlaybackControlView$ComponentType;", "B", "(Lo/ic3;)V", "C0", "w", "P0", "(Lo/ic3;Z)V", SnapAdConstants.KEY_X, "Lo/ce3;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "G", "(Lo/ce3;)V", "L", "I0", "onPause", "onStop", "F0", CampaignEx.JSON_KEY_AD_R, "i", "onAdClose", "Landroid/content/Intent;", "intent", "resetPlayer", "c0", "(Lo/ic3;Landroid/content/Intent;Z)V", "playWhenReady", RemoteConfigConstants$ResponseFieldKey.STATE, "g", "(ZI)V", "Lo/ie3;", "oldQuality", "newQuality", f.c, "(Lo/ie3;Lo/ie3;)V", o.a, "Lcom/snaptube/extractor/pluginlib/models/VideoInfo;", "videoInfo", "d", "(Lcom/snaptube/extractor/pluginlib/models/VideoInfo;)V", "width", "height", "a", "(II)V", "C", "Ljava/lang/Exception;", "Lkotlin/Exception;", "error", com.snaptube.player_guide.c.a, "(Ljava/lang/Exception;)V", "", "position", IntentUtil.DURATION, h.a, "(JJ)V", "H0", "isUserAction", "Y", TtmlNode.TAG_P, CampaignEx.JSON_NATIVE_VIDEO_RESUME, "O0", "(J)V", "b", "D", "()Lo/ic3;", "H", "()Lcom/snaptube/exoplayer/impl/VideoDetailInfo;", "enable", "R", "s", "l", "a1", "J", "alwaysMute", "j", "Landroidx/fragment/app/FragmentActivity;", "o0", "()Landroidx/fragment/app/FragmentActivity;", "Z", "Lo/ve2;", "Lo/ve2;", "orientationHelper", "Lo/le3;", "Lo/le3;", "t0", "()Lo/le3;", "getMPlayerManager$annotations", "mPlayerManager", "e", "Landroid/view/ViewGroup;", "mPlaybackContainerView", "Lcom/snaptube/playerv2/views/PlaybackView;", "<set-?>", "Lcom/snaptube/playerv2/views/PlaybackView;", "r0", "()Lcom/snaptube/playerv2/views/PlaybackView;", "mPlaybackView", "Lo/ic3;", "p0", "mCurrentMediaContainer", "Lcom/snaptube/exoplayer/impl/VideoPlayInfo;", "u0", "()Lcom/snaptube/exoplayer/impl/VideoPlayInfo;", "mVideoPlayInfo", "n0", "hasVideoStarted", "z0", "isFullscreenMode", "A0", "isPortraitVideo", "isAutoAdaptOrientation", "Lo/e45;", "Lo/e45;", "mPlaybackNetworkWarningOverlay", "Lo/lr5;", "n", "Lo/lr5;", "mPlayEndAdOverlay", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Ljava/util/concurrent/CopyOnWriteArraySet;", "mPlaybackListeners", "isUserPauseAction", "q", "mKeepPlaybackViews", "mPlayWhenReady", "t", "isOrientationChangeEnable", "Lcom/snaptube/mixed_list/player/StopMode;", "u", "Lcom/snaptube/mixed_list/player/StopMode;", "mStopMode", "isKeepPlayOnPause", "F", "normalVolume", "hasLoggedPlayEvent", "Lo/ha4;", SnapAdConstants.KEY_Y, "Lo/ha4;", "logCallback", "z", "Lo/i14;", "getSDurationPercentForInsertRcmdVideo", "()F", "sDurationPercentForInsertRcmdVideo", "A", "getSPlaybackPositionForInsertRcmdVideo", "()I", "sPlaybackPositionForInsertRcmdVideo", "Lo/ht5;", "q0", "()Lo/ht5;", "mPlaybackOverlay", "com/snaptube/premium/playback/feed/FeedPlaybackControllerImpl$d", "Lcom/snaptube/premium/playback/feed/FeedPlaybackControllerImpl$d;", "mOnAttachStateChangeListener", "com/snaptube/premium/playback/feed/FeedPlaybackControllerImpl$mLifecycleObserver$1", "Lcom/snaptube/premium/playback/feed/FeedPlaybackControllerImpl$mLifecycleObserver$1;", "getMLifecycleObserver$annotations", "mLifecycleObserver", "com/snaptube/premium/playback/feed/FeedPlaybackControllerImpl$c", "E", "Lcom/snaptube/premium/playback/feed/FeedPlaybackControllerImpl$c;", "mIgnoreClickCallback", "com/snaptube/premium/playback/feed/FeedPlaybackControllerImpl$e", "Lcom/snaptube/premium/playback/feed/FeedPlaybackControllerImpl$e;", "mPlaybackViewCallback", "Lcom/snaptube/premium/playback/feed/FeedPlaybackViewModel;", "s0", "()Lcom/snaptube/premium/playback/feed/FeedPlaybackViewModel;", "mPlaybackViewModel", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nFeedPlaybackControllerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeedPlaybackControllerImpl.kt\ncom/snaptube/premium/playback/feed/FeedPlaybackControllerImpl\n+ 2 FragmentActivity.kt\ncom/snaptube/ktx/activity/FragmentActivityKt\n+ 3 Utils.kt\ncom/snaptube/ktx/UtilsKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 Any.kt\ncom/snaptube/ktx/AnyKt\n*L\n1#1,1231:1\n15#2:1232\n13#3,4:1233\n262#4,2:1237\n1855#5,2:1239\n1855#5,2:1241\n1855#5,2:1243\n1855#5,2:1245\n1855#5,2:1247\n1855#5,2:1249\n1855#5,2:1251\n1855#5,2:1253\n1855#5,2:1255\n1855#5,2:1257\n1855#5,2:1262\n8#6:1259\n8#6:1260\n8#6:1261\n*S KotlinDebug\n*F\n+ 1 FeedPlaybackControllerImpl.kt\ncom/snaptube/premium/playback/feed/FeedPlaybackControllerImpl\n*L\n288#1:1232\n350#1:1233,4\n610#1:1237,2\n794#1:1239,2\n806#1:1241,2\n811#1:1243,2\n817#1:1245,2\n825#1:1247,2\n831#1:1249,2\n838#1:1251,2\n864#1:1253,2\n874#1:1255,2\n884#1:1257,2\n1163#1:1262,2\n956#1:1259\n957#1:1260\n961#1:1261\n*E\n"})
/* loaded from: classes4.dex */
public class FeedPlaybackControllerImpl implements sa3, e45.b, lr5.d, me3, DeviceOrientationHelper.a {
    public static final a G = new a(null);
    public static final LruCache H = new LruCache(50);
    public final i14 A;
    public final i14 B;
    public final d C;
    public final FeedPlaybackControllerImpl$mLifecycleObserver$1 D;
    public final c E;
    public final e F;
    public final FragmentActivity a;
    public final boolean b;
    public final ve2 c;
    public final le3 d;
    public ViewGroup e;
    public PlaybackView f;
    public ic3 g;
    public VideoPlayInfo h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public e45 m;
    public lr5 n;

    /* renamed from: o  reason: collision with root package name */
    public CopyOnWriteArraySet f452o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public StopMode u;
    public boolean v;
    public float w;
    public boolean x;
    public ha4 y;
    public final i14 z;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[DeviceOrientationHelper.DeviceOrientation.values().length];
            try {
                iArr[DeviceOrientationHelper.DeviceOrientation.PORTRAIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeviceOrientationHelper.DeviceOrientation.REVERSE_PORTRAIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DeviceOrientationHelper.DeviceOrientation.LANDSCAPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DeviceOrientationHelper.DeviceOrientation.REVERSE_LANDSCAPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    /* loaded from: classes4.dex */
    public static final class c implements PlaybackView.a {
        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void a() {
            PlaybackView.a.C0387a.g(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public boolean b() {
            return true;
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public void c(int i) {
            PlaybackView.a.C0387a.c(this, i);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void d(long j) {
            PlaybackView.a.C0387a.q(this, j);
        }

        @Override // com.snaptube.playerv2.views.PlaybackErrorOverlayView.a
        public boolean e() {
            return PlaybackView.a.C0387a.a(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public void f(long j) {
            PlaybackView.a.C0387a.p(this, j);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void g() {
            PlaybackView.a.C0387a.l(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackErrorOverlayView.a
        public boolean h() {
            return PlaybackView.a.C0387a.b(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackTinyControlView.a
        public void i() {
            PlaybackView.a.C0387a.k(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void j() {
            PlaybackView.a.C0387a.h(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void k() {
            PlaybackView.a.C0387a.e(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void l(long j) {
            PlaybackView.a.C0387a.t(this, j);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void m(PlaybackControlView.ComponentType componentType) {
            PlaybackView.a.C0387a.m(this, componentType);
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public void n(long j) {
            PlaybackView.a.C0387a.s(this, j);
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public void o() {
            PlaybackView.a.C0387a.o(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void p() {
            PlaybackView.a.C0387a.j(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void q() {
            PlaybackView.a.C0387a.f(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void r() {
            PlaybackView.a.C0387a.r(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void s() {
            PlaybackView.a.C0387a.i(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void t(int i) {
            PlaybackView.a.C0387a.n(this, i);
        }
    }

    /* loaded from: classes4.dex */
    public static final class d implements View.OnAttachStateChangeListener {
        public d() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            cr3.f(view, "v");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            cr3.f(view, "v");
            FeedPlaybackControllerImpl.this.G0();
        }
    }

    /* loaded from: classes4.dex */
    public static final class e implements PlaybackView.a {
        public e() {
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void a() {
            FeedPlaybackControllerImpl.this.Y(true);
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public boolean b() {
            if (FeedPlaybackControllerImpl.this.t0().b()) {
                FeedPlaybackControllerImpl.this.Y(true);
            } else {
                FeedPlaybackControllerImpl.this.t0().play();
            }
            return PlaybackView.a.C0387a.d(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public void c(int i) {
            PlaybackView.a.C0387a.c(this, i);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void d(long j) {
            PlaybackView.a.C0387a.q(this, j);
        }

        @Override // com.snaptube.playerv2.views.PlaybackErrorOverlayView.a
        public boolean e() {
            FeedPlaybackControllerImpl.this.N0();
            return true;
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public void f(long j) {
            PlaybackView.a.C0387a.p(this, j);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void g() {
            if (FeedPlaybackControllerImpl.this.z0()) {
                FeedPlaybackControllerImpl.this.S0();
            } else if (FeedPlaybackControllerImpl.this.A0()) {
                FeedPlaybackControllerImpl.this.R0();
            } else {
                w();
                FeedPlaybackControllerImpl.this.Q0(false);
            }
        }

        @Override // com.snaptube.playerv2.views.PlaybackErrorOverlayView.a
        public boolean h() {
            VideoPlayInfo u0 = FeedPlaybackControllerImpl.this.u0();
            if (u0 == null) {
                return false;
            }
            OnlinePlayerProvider onlinePlayerProvider = OnlinePlayerProvider.a;
            if (onlinePlayerProvider.b() != null) {
                String str = u0.videoUrl;
                IPlayer b = onlinePlayerProvider.b();
                cr3.c(b);
                PlayTrace.reportPlayLog(str + b.getName());
            }
            u0.retryTime++;
            u0.position = u0.videoDetailInfo.M;
            u0.playWhenReady = true;
            FeedPlaybackControllerImpl.this.M0();
            return true;
        }

        @Override // com.snaptube.playerv2.views.PlaybackTinyControlView.a
        public void i() {
            FeedPlaybackControllerImpl.this.R0();
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void j() {
            FeedPlaybackControllerImpl.this.t0().play();
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void k() {
            if (FeedPlaybackControllerImpl.this.p0() instanceof eb3) {
                u();
                FeedPlaybackControllerImpl.this.S0();
            }
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void l(long j) {
            PlaybackView.a.C0387a.t(this, j);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void m(PlaybackControlView.ComponentType componentType) {
            PlaybackView.a.C0387a.m(this, componentType);
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public void n(long j) {
            PlaybackView.a.C0387a.s(this, j);
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public void o() {
            PlaybackView.a.C0387a.o(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void p() {
            PlaybackView.a.C0387a.j(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void q() {
            ic3 p0;
            VideoPlayInfo u0 = FeedPlaybackControllerImpl.this.u0();
            if (u0 == null || (p0 = FeedPlaybackControllerImpl.this.p0()) == null) {
                return;
            }
            com.snaptube.premium.playback.window.d.a.c(FeedPlaybackControllerImpl.this.o0(), u0, FeedPlaybackControllerImpl.this, p0);
            ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
            nf3 property = reportPropertyBuilder.setEventName("Click").setAction("minify_button").setProperty("event_url", u0.videoUrl);
            cr3.e(property, "builder.setEventName(EV_…EVENT_URL, info.videoUrl)");
            at5.c(at5.d(property, "position_source", u0.pos), u0.videoDetailInfo);
            bo6.K().g(reportPropertyBuilder);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void r() {
            PlaybackView.a.C0387a.r(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void s() {
            PlaybackView.a.C0387a.i(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void t(int i) {
            PlaybackView.a.C0387a.n(this, i);
        }

        public final void u() {
            v("exit_full_screen");
        }

        public final void v(String str) {
            Integer num;
            Integer num2;
            int i;
            VideoDetailInfo videoDetailInfo;
            VideoDetailInfo videoDetailInfo2;
            VideoPlayInfo u0 = FeedPlaybackControllerImpl.this.u0();
            VideoDetailInfo videoDetailInfo3 = null;
            if (u0 != null && (videoDetailInfo2 = u0.videoDetailInfo) != null) {
                num = Integer.valueOf(videoDetailInfo2.w);
            } else {
                num = null;
            }
            VideoPlayInfo u02 = FeedPlaybackControllerImpl.this.u0();
            if (u02 != null && (videoDetailInfo = u02.videoDetailInfo) != null) {
                num2 = Integer.valueOf(videoDetailInfo.x);
            } else {
                num2 = null;
            }
            nf3 property = new ReportPropertyBuilder().setEventName("Click").setAction(str).setProperty("width", num).setProperty("height", num2);
            int i2 = 0;
            if (num != null) {
                i = num.intValue();
            } else {
                i = 0;
            }
            if (num2 != null) {
                i2 = num2.intValue();
            }
            nf3 property2 = property.setProperty("video_standard", zt5.q(i, i2));
            cr3.e(property2, "ReportPropertyBuilder()\n…: 0\n          )\n        )");
            VideoPlayInfo u03 = FeedPlaybackControllerImpl.this.u0();
            if (u03 != null) {
                videoDetailInfo3 = u03.videoDetailInfo;
            }
            at5.c(property2, videoDetailInfo3).reportEvent();
        }

        public final void w() {
            v("click_full_screen");
        }
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [com.snaptube.premium.playback.feed.FeedPlaybackControllerImpl$mLifecycleObserver$1] */
    public FeedPlaybackControllerImpl(FragmentActivity fragmentActivity, boolean z) {
        cr3.f(fragmentActivity, "mActivity");
        this.a = fragmentActivity;
        this.b = z;
        ve2 ve2Var = new ve2(fragmentActivity, this);
        this.c = ve2Var;
        this.t = true;
        this.u = StopMode.ON_STOP;
        this.w = 1.0f;
        this.z = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.playback.feed.FeedPlaybackControllerImpl$sDurationPercentForInsertRcmdVideo$2
            @Override // o.tu2
            @NotNull
            public final Float invoke() {
                int i = 50;
                int i2 = GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getInt("key.duration_percent_for_insert_recommend_video", 50);
                if (i2 >= 0 && i2 <= 100) {
                    i = i2;
                }
                return Float.valueOf(i / 100.0f);
            }
        });
        this.A = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.playback.feed.FeedPlaybackControllerImpl$sPlaybackPositionForInsertRcmdVideo$2
            @Override // o.tu2
            @NotNull
            public final Integer invoke() {
                int i = GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getInt("key.playback_position_for_insert_recommend_video", 10);
                return Integer.valueOf((i >= 0 ? i : 10) * 1000);
            }
        });
        this.B = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.playback.feed.FeedPlaybackControllerImpl$mPlaybackOverlay$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final ht5 invoke() {
                return ht5.b.a(FeedPlaybackControllerImpl.this.o0());
            }
        });
        this.C = new d();
        this.D = new g() { // from class: com.snaptube.premium.playback.feed.FeedPlaybackControllerImpl$mLifecycleObserver$1

            /* loaded from: classes4.dex */
            public /* synthetic */ class a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[Lifecycle.Event.values().length];
                    try {
                        iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Lifecycle.Event.ON_STOP.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    a = iArr;
                }
            }

            @Override // androidx.lifecycle.g
            public void onStateChanged(j24 j24Var, Lifecycle.Event event) {
                cr3.f(j24Var, "source");
                cr3.f(event, NotificationCompat.CATEGORY_EVENT);
                int i = a.a[event.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                FeedPlaybackControllerImpl.this.F0();
                                j24Var.getLifecycle().d(this);
                                return;
                            }
                            return;
                        }
                        FeedPlaybackControllerImpl.this.I0();
                        return;
                    }
                    FeedPlaybackControllerImpl.this.onStop();
                    return;
                }
                FeedPlaybackControllerImpl.this.onPause();
            }
        };
        PlayerManagerImpl playerManagerImpl = new PlayerManagerImpl(z);
        this.d = playerManagerImpl;
        this.y = playerManagerImpl;
        if (B0() && !z) {
            G(ve2Var);
        }
        this.E = new c();
        this.F = new e();
    }

    private final void K0(int i) {
        if (this.a.getRequestedOrientation() == i) {
            return;
        }
        ProductionEnv.debugLog("orientation", "request orientation: " + i);
        this.a.setRequestedOrientation(i);
    }

    public static /* synthetic */ void Y0(FeedPlaybackControllerImpl feedPlaybackControllerImpl, ic3 ic3Var, boolean z, boolean z2, String str, boolean z3, int i, Object obj) {
        boolean z4;
        boolean z5;
        boolean z6;
        if (obj == null) {
            if ((i & 2) != 0) {
                z4 = false;
            } else {
                z4 = z;
            }
            if ((i & 4) != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            if ((i & 8) != 0) {
                str = "others";
            }
            String str2 = str;
            if ((i & 16) != 0) {
                z6 = false;
            } else {
                z6 = z3;
            }
            feedPlaybackControllerImpl.X0(ic3Var, z4, z5, str2, z6);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stopPlay");
    }

    public static final void b1(FeedPlaybackControllerImpl feedPlaybackControllerImpl) {
        feedPlaybackControllerImpl.resume();
        if (feedPlaybackControllerImpl.b && feedPlaybackControllerImpl.l()) {
            feedPlaybackControllerImpl.c1();
            Integer a2 = feedPlaybackControllerImpl.d.a();
            if (a2 != null && a2.intValue() == 1) {
                feedPlaybackControllerImpl.M0();
            }
        }
    }

    public static /* synthetic */ boolean k0(FeedPlaybackControllerImpl feedPlaybackControllerImpl, ic3 ic3Var, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            return feedPlaybackControllerImpl.j0(ic3Var, z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: changePlaybackMode");
    }

    private final FeedPlaybackViewModel s0() {
        Fragment U0;
        ra3 ra3Var;
        ic3 ic3Var = this.g;
        if (ic3Var == null) {
            return null;
        }
        if (ic3Var instanceof eb3) {
            ic3 i2 = ((eb3) ic3Var).i2();
            if (i2 instanceof ra3) {
                ra3Var = (ra3) i2;
            } else {
                ra3Var = null;
            }
            if (ra3Var != null) {
                U0 = ra3Var.U0();
            }
            U0 = null;
        } else {
            if (ic3Var instanceof ra3) {
                U0 = ((ra3) ic3Var).U0();
            }
            U0 = null;
        }
        if (U0 == null || !(U0 instanceof td3) || !((td3) U0).x1() || U0.getActivity() == null) {
            return null;
        }
        return (FeedPlaybackViewModel) new n(U0).a(FeedPlaybackViewModel.class);
    }

    public final boolean A0() {
        return this.k;
    }

    @Override // o.sa3
    public void B(ic3 ic3Var) {
        Y0(this, ic3Var, true, false, null, false, 28, null);
    }

    public boolean B0() {
        return false;
    }

    @Override // o.me3
    public void C() {
    }

    public boolean C0() {
        return false;
    }

    @Override // o.sa3
    public ic3 D() {
        return this.g;
    }

    public final void D0(boolean z) {
        String str;
        VideoDetailInfo videoDetailInfo;
        nf3 action = new ReportPropertyBuilder().setEventName("Click").setAction("full_screen_rotation");
        if (z) {
            str = "vertical";
        } else {
            str = "horizontal";
        }
        nf3 property = action.setProperty("action_status", str);
        cr3.e(property, "ReportPropertyBuilder()\n…tical\" else \"horizontal\")");
        VideoPlayInfo videoPlayInfo = this.h;
        if (videoPlayInfo != null) {
            videoDetailInfo = videoPlayInfo.videoDetailInfo;
        } else {
            videoDetailInfo = null;
        }
        at5.c(property, videoDetailInfo).reportEvent();
    }

    public PlaybackControlView.ComponentType E0(ic3 ic3Var, boolean z) {
        cr3.f(ic3Var, "mediaContainer");
        if (ic3Var instanceof dg3) {
            return PlaybackControlView.ComponentType.IMMERSE_FULLSCREEN;
        }
        if (z) {
            return PlaybackControlView.ComponentType.LANDSCAPE;
        }
        if (GlobalConfig.useVideoCardV2()) {
            return PlaybackControlView.ComponentType.FEED_V2;
        }
        return PlaybackControlView.ComponentType.FEED;
    }

    public void F0() {
        B(this.g);
    }

    @Override // o.sa3
    public final void G(ce3 ce3Var) {
        cr3.f(ce3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        CopyOnWriteArraySet copyOnWriteArraySet = this.f452o;
        if (copyOnWriteArraySet == null) {
            copyOnWriteArraySet = new CopyOnWriteArraySet();
        }
        this.f452o = copyOnWriteArraySet;
        copyOnWriteArraySet.add(ce3Var);
    }

    public void G0() {
        this.p = false;
        String b2 = wu5.a.b(this.g);
        if (!this.b) {
            Y0(this, this.g, true, false, b2, false, 16, null);
            return;
        }
        this.c.e();
        a1();
        Y(false);
        O0(0L);
        d1(false, b2);
    }

    @Override // o.sa3
    public VideoDetailInfo H() {
        VideoPlayInfo videoPlayInfo = this.h;
        if (videoPlayInfo != null) {
            return videoPlayInfo.videoDetailInfo;
        }
        return null;
    }

    public void H0() {
        FeedPlaybackViewModel s0 = s0();
        if (s0 != null) {
            s0.t();
        }
        if (U0()) {
            return;
        }
        w0();
    }

    public void I0() {
        this.l = !this.k;
        p();
    }

    @Override // o.sa3
    public void J() {
        O0(0L);
        if (this.b) {
            d1(true, "replay");
            c1();
        }
    }

    public final void J0() {
        int i;
        Lifecycle lifecycle;
        ic3 ic3Var = this.g;
        if (ic3Var != null && (lifecycle = ic3Var.getLifecycle()) != null) {
            lifecycle.d(this.D);
        }
        ic3 ic3Var2 = this.g;
        if (ic3Var2 != null) {
            ic3Var2.T();
        }
        this.g = null;
        PlaybackView playbackView = this.f;
        if (playbackView != null) {
            playbackView.removeOnAttachStateChangeListener(this.C);
        }
        ViewGroup viewGroup = this.e;
        if (viewGroup != null) {
            if (C0()) {
                i = 0;
            } else {
                i = 8;
            }
            viewGroup.setVisibility(i);
        }
        e45 e45Var = this.m;
        if (e45Var != null) {
            e45Var.g(null);
        }
        lr5 lr5Var = this.n;
        if (lr5Var != null) {
            lr5Var.d();
        }
        lr5 lr5Var2 = this.n;
        if (lr5Var2 != null) {
            lr5Var2.g(null);
        }
        this.f = null;
        this.e = null;
        this.m = null;
        this.n = null;
    }

    @Override // o.sa3
    public void L(ce3 ce3Var) {
        cr3.f(ce3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        CopyOnWriteArraySet copyOnWriteArraySet = this.f452o;
        if (copyOnWriteArraySet != null) {
            copyOnWriteArraySet.remove(ce3Var);
        }
    }

    public final void L0() {
        this.d.k(this);
        if (!this.q) {
            J0();
        }
        this.h = null;
        this.i = false;
        this.k = false;
        this.l = false;
    }

    public final void M0() {
        VideoPlayInfo videoPlayInfo;
        ic3 ic3Var = this.g;
        if (ic3Var == null || (videoPlayInfo = this.h) == null) {
            return;
        }
        V0(ic3Var, videoPlayInfo, false);
    }

    public final void N0() {
        VideoPlayInfo videoPlayInfo = this.h;
        if (videoPlayInfo != null) {
            videoPlayInfo.resetPlayer = true;
        }
        if (videoPlayInfo != null) {
            videoPlayInfo.playWhenReady = true;
        }
        M0();
    }

    public void O0(long j) {
        le3.a.a(this.d, j, false, 2, null);
    }

    @Override // o.sa3
    public void P(ic3 ic3Var, VideoDetailInfo videoDetailInfo, int i) {
        cr3.f(ic3Var, "container");
        cr3.f(videoDetailInfo, "video");
        VideoPlayInfo i0 = i0(ic3Var, videoDetailInfo, i);
        i0.playWhenReady = false;
        V0(ic3Var, i0, true);
    }

    public void P0(ic3 ic3Var, boolean z) {
        cr3.f(ic3Var, "newMediaContainer");
        if (!j0(ic3Var, true)) {
            return;
        }
        if (z) {
            K0(8);
        } else {
            K0(0);
        }
        D0(false);
    }

    public final void Q0(boolean z) {
        if (this.g instanceof eb3) {
            if (z) {
                K0(8);
                return;
            } else {
                K0(0);
                return;
            }
        }
        eb3 l0 = l0();
        if (l0 == null) {
            return;
        }
        P0(l0, z);
    }

    @Override // o.sa3
    public void R(boolean z) {
        this.t = z;
    }

    public final void R0() {
        eb3 l0 = l0();
        if (l0 == null || !j0(l0, true)) {
            return;
        }
        K0(1);
    }

    public final void S0() {
        eb3 eb3Var;
        ic3 ic3Var = this.g;
        if (ic3Var instanceof eb3) {
            eb3Var = (eb3) ic3Var;
        } else {
            eb3Var = null;
        }
        if (eb3Var == null) {
            return;
        }
        ic3 i2 = eb3Var.i2();
        if (i2 == null) {
            B(this.g);
            K0(1);
            return;
        }
        w(i2);
    }

    public final void T0(float f) {
        this.d.setVolume(f);
    }

    public final boolean U0() {
        lr5 lr5Var;
        PlayerGuideAdPos playerGuideAdPos;
        if (!this.s || (lr5Var = this.n) == null || !lr5Var.h()) {
            return false;
        }
        PlaybackView playbackView = this.f;
        if (playbackView != null) {
            playbackView.setClickable(false);
            playbackView.setCallback(this.E);
            playbackView.b();
        }
        ViewGroup viewGroup = this.e;
        if (viewGroup != null) {
            viewGroup.setClickable(false);
        }
        lr5 lr5Var2 = this.n;
        if (lr5Var2 != null) {
            lr5Var2.i();
        }
        IPlayerGuide b0 = m03.b0();
        lr5 lr5Var3 = this.n;
        if (lr5Var3 != null) {
            playerGuideAdPos = lr5Var3.c();
        } else {
            playerGuideAdPos = null;
        }
        b0.p(playerGuideAdPos, null);
        return true;
    }

    public final void V0(ic3 ic3Var, VideoPlayInfo videoPlayInfo, boolean z) {
        eb3 eb3Var;
        boolean z2;
        FeedPlaybackControllerImpl feedPlaybackControllerImpl;
        Fragment U0;
        VideoDetailInfo videoDetailInfo = videoPlayInfo.videoDetailInfo;
        if (videoDetailInfo == null) {
            return;
        }
        boolean z3 = this.j;
        String str = videoDetailInfo.l;
        int i = videoPlayInfo.playMode;
        ProductionEnv.debugLog("feedlist", "start play | container: " + ic3Var + ", isFullscreenMode: " + z3 + ", title: " + str + ", playMode: " + i);
        FeedPlaybackViewModel s0 = s0();
        if (s0 != null) {
            s0.t();
        }
        FragmentActivity fragmentActivity = this.a;
        if (!fragmentActivity.isFinishing() && fragmentActivity.getLifecycle().b() != Lifecycle.State.DESTROYED && (!(ic3Var instanceof ra3) || ((U0 = ((ra3) ic3Var).U0()) != null && U0.isAdded()))) {
            WindowPlaybackService.e.a(this.a);
            ic3 ic3Var2 = this.g;
            if (this.j) {
                eb3Var = l0();
            } else {
                eb3Var = ic3Var;
            }
            if (eb3Var == null) {
                B(ic3Var2);
                return;
            }
            boolean a2 = cr3.a(ic3Var2, eb3Var);
            this.q = a2;
            if (a2 && videoPlayInfo.playMode == 3) {
                z2 = true;
            } else {
                z2 = false;
            }
            Y0(this, ic3Var2, true, z2, wu5.a.a(eb3Var, ic3Var2), false, 16, null);
            if (!this.q) {
                y0(eb3Var, videoDetailInfo, this.j);
            }
            if ((eb3Var instanceof eb3) && !cr3.a(eb3Var, ic3Var)) {
                eb3 eb3Var2 = (eb3) eb3Var;
                if (this.b) {
                    feedPlaybackControllerImpl = this;
                } else {
                    feedPlaybackControllerImpl = null;
                }
                eb3Var2.k1(ic3Var, feedPlaybackControllerImpl);
            }
            this.g = eb3Var;
            this.q = false;
            this.h = videoPlayInfo;
            e1(videoDetailInfo);
            a(videoDetailInfo.w, videoDetailInfo.x);
            W0(!z);
            if (!z) {
                c1();
                return;
            }
            return;
        }
        B(this.g);
    }

    public final void W0(boolean z) {
        e45 e45Var = this.m;
        if (e45Var != null) {
            e45Var.d();
        }
        e45 e45Var2 = this.m;
        if (e45Var2 != null && e45Var2.i()) {
            e45 e45Var3 = this.m;
            if (e45Var3 != null) {
                e45Var3.j();
                return;
            }
            return;
        }
        this.d.k(this);
        T0(this.w);
        PlaybackView playbackView = this.f;
        VideoPlayInfo videoPlayInfo = this.h;
        le3 le3Var = this.d;
        if (playbackView != null && videoPlayInfo != null) {
            le3Var.d(playbackView, videoPlayInfo, this);
        }
        this.d.n(this.j);
    }

    public final void X0(ic3 ic3Var, boolean z, boolean z2, String str, boolean z3) {
        ic3 ic3Var2 = this.g;
        if (ic3Var2 == null || !cr3.a(ic3Var, ic3Var2)) {
            return;
        }
        this.d.g(z, z2, str, z3);
        d1(false, str);
        if (!this.q && (ic3Var instanceof eb3)) {
            this.j = false;
            K0(1);
        }
    }

    @Override // o.sa3
    public void Y(boolean z) {
        boolean z2;
        if (!this.p && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.p = z2;
        this.d.pause();
    }

    public final void Z0(boolean z) {
        ic3 ic3Var = this.g;
        String str = (String) ub0.a(this.a.isFinishing(), "back");
        if (str == null) {
            str = "others";
        }
        X0(ic3Var, true, false, str, z);
    }

    public void a(int i, int i2) {
        VideoDetailInfo videoDetailInfo;
        VideoPlayInfo videoPlayInfo = this.h;
        VideoDetailInfo videoDetailInfo2 = null;
        if (videoPlayInfo != null) {
            videoDetailInfo = videoPlayInfo.videoDetailInfo;
        } else {
            videoDetailInfo = null;
        }
        if (videoDetailInfo != null) {
            videoDetailInfo.w = i;
        }
        if (videoPlayInfo != null) {
            videoDetailInfo2 = videoPlayInfo.videoDetailInfo;
        }
        if (videoDetailInfo2 != null) {
            videoDetailInfo2.x = i2;
        }
        boolean a2 = st5.a.a(i, i2);
        this.k = !a2;
        this.l = a2;
        CopyOnWriteArraySet<ce3> copyOnWriteArraySet = this.f452o;
        if (copyOnWriteArraySet != null) {
            for (ce3 ce3Var : copyOnWriteArraySet) {
                ce3Var.a(i, i2);
            }
        }
    }

    public void a1() {
        this.d.f();
    }

    @Override // o.sa3
    public boolean b() {
        return this.d.b();
    }

    @Override // o.me3
    public void c(Exception exc) {
        cr3.f(exc, "error");
        CopyOnWriteArraySet<ce3> copyOnWriteArraySet = this.f452o;
        if (copyOnWriteArraySet != null) {
            for (ce3 ce3Var : copyOnWriteArraySet) {
                ce3Var.c(exc);
            }
        }
    }

    @Override // o.sa3
    public void c0(ic3 ic3Var, Intent intent, boolean z) {
        VideoPlayInfo videoPlayInfo;
        cr3.f(ic3Var, "container");
        cr3.f(intent, "intent");
        if (!this.i || this.h == null || !cr3.a(ic3Var, this.g) || (videoPlayInfo = this.h) == null) {
            return;
        }
        videoPlayInfo.resetPlayer = false;
        intent.putExtra("video_play_info", videoPlayInfo);
        Y0(this, ic3Var, z, false, null, false, 28, null);
    }

    public final void c1() {
        if (!this.b || this.x) {
            return;
        }
        this.x = true;
        ha4 ha4Var = this.y;
        if (ha4Var != null) {
            ha4Var.h();
        }
    }

    @Override // o.me3
    public void d(VideoInfo videoInfo) {
        CopyOnWriteArraySet<ce3> copyOnWriteArraySet = this.f452o;
        if (copyOnWriteArraySet != null) {
            for (ce3 ce3Var : copyOnWriteArraySet) {
                ce3Var.d(videoInfo);
            }
        }
    }

    public final void d1(boolean z, String str) {
        if (!this.b || !this.x) {
            return;
        }
        this.x = false;
        ha4 ha4Var = this.y;
        if (ha4Var != null) {
            ha4Var.e(z, str);
        }
    }

    public final void e1(VideoDetailInfo videoDetailInfo) {
        PlaybackView playbackView = this.f;
        if (playbackView != null) {
            playbackView.i(videoDetailInfo);
        }
    }

    @Override // o.me3
    public void f(ie3 ie3Var, ie3 ie3Var2) {
        cr3.f(ie3Var2, "newQuality");
        CopyOnWriteArraySet<ce3> copyOnWriteArraySet = this.f452o;
        if (copyOnWriteArraySet != null) {
            for (ce3 ce3Var : copyOnWriteArraySet) {
                ce3Var.f(ie3Var, ie3Var2);
            }
        }
    }

    @Override // o.me3
    public void g(boolean z, int i) {
        if (!this.i) {
            CopyOnWriteArraySet<ce3> copyOnWriteArraySet = this.f452o;
            if (copyOnWriteArraySet != null) {
                for (ce3 ce3Var : copyOnWriteArraySet) {
                    ce3Var.N0();
                }
            }
            this.i = true;
        }
        this.s = z;
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i == 4) {
                    H0();
                    return;
                }
                return;
            } else if (!z) {
                CopyOnWriteArraySet<ce3> copyOnWriteArraySet2 = this.f452o;
                if (copyOnWriteArraySet2 != null) {
                    for (ce3 ce3Var2 : copyOnWriteArraySet2) {
                        ce3Var2.c1();
                    }
                    return;
                }
                return;
            } else {
                this.p = false;
                CopyOnWriteArraySet<ce3> copyOnWriteArraySet3 = this.f452o;
                if (copyOnWriteArraySet3 != null) {
                    for (ce3 ce3Var3 : copyOnWriteArraySet3) {
                        ce3Var3.w1();
                    }
                    return;
                }
                return;
            }
        }
        CopyOnWriteArraySet<ce3> copyOnWriteArraySet4 = this.f452o;
        if (copyOnWriteArraySet4 != null) {
            for (ce3 ce3Var4 : copyOnWriteArraySet4) {
                ce3Var4.P0();
            }
        }
    }

    @Override // o.me3
    public void h(long j, long j2) {
        CopyOnWriteArraySet<ce3> copyOnWriteArraySet;
        if (j2 > 0 && j > 0 && (copyOnWriteArraySet = this.f452o) != null) {
            for (ce3 ce3Var : copyOnWriteArraySet) {
                ce3Var.h(j, j2);
            }
        }
    }

    @Override // o.lr5.d
    public void i() {
        PlayerGuideAdPos playerGuideAdPos;
        IPlayerGuide b0 = m03.b0();
        lr5 lr5Var = this.n;
        if (lr5Var != null) {
            playerGuideAdPos = lr5Var.c();
        } else {
            playerGuideAdPos = null;
        }
        b0.z(playerGuideAdPos);
        lr5 lr5Var2 = this.n;
        if (lr5Var2 != null) {
            lr5Var2.d();
        }
    }

    public final VideoPlayInfo i0(ic3 ic3Var, VideoDetailInfo videoDetailInfo, int i) {
        VideoPlayInfo videoPlayInfo;
        int b2;
        Parcelable parcelableExtra = this.a.getIntent().getParcelableExtra("video_play_info");
        if (parcelableExtra instanceof VideoPlayInfo) {
            videoPlayInfo = (VideoPlayInfo) parcelableExtra;
        } else {
            videoPlayInfo = null;
        }
        if (videoPlayInfo != null) {
            i = videoPlayInfo.playMode;
        }
        this.a.getIntent().removeExtra("video_play_info");
        if (videoPlayInfo == null) {
            videoPlayInfo = new VideoPlayInfo();
        }
        boolean z = this.j;
        b2 = we2.b(ic3Var);
        videoPlayInfo.setMode(z, b2);
        boolean z2 = false;
        videoPlayInfo.setPlayInWindow(false);
        videoPlayInfo.videoDetailInfo = videoDetailInfo;
        videoPlayInfo.pos = videoDetailInfo.g;
        videoPlayInfo.videoUrl = videoDetailInfo.n;
        videoPlayInfo.playMode = i;
        videoPlayInfo.playSessionId = hashCode();
        if (videoPlayInfo.playWhenReady && ic3Var.getLifecycle().b() == Lifecycle.State.RESUMED && !q0().s()) {
            z2 = true;
        }
        videoPlayInfo.playWhenReady = z2;
        return videoPlayInfo;
    }

    @Override // o.sa3
    public void j(boolean z) {
        this.d.j(z);
    }

    public final boolean j0(ic3 ic3Var, boolean z) {
        return x(ic3Var, z);
    }

    @Override // o.sa3
    public boolean k() {
        return this.r;
    }

    @Override // o.sa3
    public boolean l() {
        return this.d.l();
    }

    public final eb3 l0() {
        FragmentManager supportFragmentManager = this.a.getSupportFragmentManager();
        cr3.e(supportFragmentManager, "mActivity.supportFragmentManager");
        Fragment findFragmentByTag = supportFragmentManager.findFragmentByTag(this.a.getString(R.string.fragment_playback_holder));
        if (findFragmentByTag instanceof eb3) {
            return (eb3) findFragmentByTag;
        }
        return null;
    }

    @Override // o.sa3
    public void m(boolean z) {
        this.r = z;
    }

    public int m0(boolean z) {
        return z ? R.layout.component_immersive_landscape_player : R.layout.feed_player_component;
    }

    public final boolean n0() {
        return this.i;
    }

    public void o() {
        CopyOnWriteArraySet<ce3> copyOnWriteArraySet = this.f452o;
        if (copyOnWriteArraySet != null) {
            for (ce3 ce3Var : copyOnWriteArraySet) {
                ce3Var.b();
            }
        }
        L0();
    }

    public final FragmentActivity o0() {
        return this.a;
    }

    @Override // o.lr5.d
    public void onAdClose() {
        lr5 lr5Var = this.n;
        if (lr5Var != null) {
            lr5Var.d();
        }
        w0();
    }

    public void onPause() {
        this.l = false;
        if (!this.b && this.u != StopMode.ON_PAUSE) {
            if (!this.v) {
                Y(false);
                return;
            }
            return;
        }
        Z0(true);
    }

    public void onStop() {
        if (this.u == StopMode.ON_STOP) {
            Z0(false);
        }
    }

    @Override // o.sa3
    public boolean p() {
        Lifecycle.State state;
        Lifecycle lifecycle;
        ic3 ic3Var = this.g;
        if ((ic3Var != null && !ic3Var.v1()) || this.p || q0().s()) {
            return false;
        }
        ic3 ic3Var2 = this.g;
        if (ic3Var2 != null && (lifecycle = ic3Var2.getLifecycle()) != null) {
            state = lifecycle.b();
        } else {
            state = null;
        }
        if (state == Lifecycle.State.STARTED && this.v) {
            b1(this);
            return true;
        } else if (state != Lifecycle.State.RESUMED) {
            return false;
        } else {
            b1(this);
            return true;
        }
    }

    public final ic3 p0() {
        return this.g;
    }

    public final ht5 q0() {
        return (ht5) this.B.getValue();
    }

    @Override // o.e45.b
    public void r() {
        VideoPlayInfo videoPlayInfo = this.h;
        if (videoPlayInfo == null) {
            return;
        }
        videoPlayInfo.playWhenReady = true;
        videoPlayInfo.position = videoPlayInfo.videoDetailInfo.M;
        W0(true);
    }

    public final PlaybackView r0() {
        return this.f;
    }

    @Override // o.sa3
    public void resume() {
        T0(this.w);
        this.d.play();
    }

    public void s(DeviceOrientationHelper.DeviceOrientation deviceOrientation) {
        cr3.f(deviceOrientation, "orientation");
        if (this.t && this.i && DeviceOrientationHelper.i(this.a)) {
            if (this.g instanceof dg3) {
                v0(deviceOrientation);
                return;
            }
            int i = b.a[deviceOrientation.ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        Q0(true);
                    }
                } else {
                    Q0(false);
                }
            } else if (this.j && this.k) {
                K0(1);
            } else {
                S0();
            }
            ProductionEnv.debugLog("orientation", "onOrientationChanged: " + deviceOrientation);
        }
    }

    public final le3 t0() {
        return this.d;
    }

    public final VideoPlayInfo u0() {
        return this.h;
    }

    @Override // o.sa3
    public void v(ic3 ic3Var, VideoDetailInfo videoDetailInfo, int i) {
        cr3.f(ic3Var, "container");
        cr3.f(videoDetailInfo, "video");
        V0(ic3Var, i0(ic3Var, videoDetailInfo, i), false);
    }

    public final void v0(DeviceOrientationHelper.DeviceOrientation deviceOrientation) {
        if (!this.l) {
            return;
        }
        int i = b.a[deviceOrientation.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i == 4) {
                    Q0(true);
                    return;
                }
                return;
            }
            Q0(false);
            return;
        }
        S0();
    }

    @Override // o.sa3
    public void w(ic3 ic3Var) {
        cr3.f(ic3Var, "newMediaContainer");
        if (!k0(this, ic3Var, false, 2, null)) {
            B(this.g);
        }
        K0(1);
        D0(true);
    }

    public final void w0() {
        ic3 ic3Var;
        VideoDetailInfo videoDetailInfo;
        CopyOnWriteArraySet<ce3> copyOnWriteArraySet = this.f452o;
        if (copyOnWriteArraySet != null) {
            for (ce3 ce3Var : copyOnWriteArraySet) {
                ce3Var.j1();
            }
        }
        if (!this.r || (ic3Var = this.g) == null) {
            return;
        }
        VideoPlayInfo videoPlayInfo = this.h;
        if (videoPlayInfo != null) {
            videoDetailInfo = videoPlayInfo.videoDetailInfo;
        } else {
            videoDetailInfo = null;
        }
        if (videoDetailInfo == null) {
            return;
        }
        v(ic3Var, videoDetailInfo, 0);
    }

    @Override // o.sa3
    public boolean x(ic3 ic3Var, boolean z) {
        VideoDetailInfo videoDetailInfo;
        int b2;
        FeedPlaybackControllerImpl feedPlaybackControllerImpl;
        int b3;
        cr3.f(ic3Var, "newMediaContainer");
        if (cr3.a(ic3Var, this.g)) {
            return true;
        }
        VideoPlayInfo videoPlayInfo = this.h;
        if (videoPlayInfo == null || (videoDetailInfo = videoPlayInfo.videoDetailInfo) == null) {
            return false;
        }
        ic3 ic3Var2 = this.g;
        if (z) {
            b3 = we2.b(ic3Var2);
            videoPlayInfo.setMode(true, b3);
        } else {
            b2 = we2.b(ic3Var);
            videoPlayInfo.setMode(false, b2);
        }
        J0();
        y0(ic3Var, videoDetailInfo, z);
        if ((ic3Var instanceof eb3) && ic3Var2 != null) {
            eb3 eb3Var = (eb3) ic3Var;
            if (this.b) {
                feedPlaybackControllerImpl = this;
            } else {
                feedPlaybackControllerImpl = null;
            }
            eb3Var.k1(ic3Var2, feedPlaybackControllerImpl);
        }
        this.g = ic3Var;
        this.j = z;
        m(z);
        this.d.n(z);
        PlaybackView playbackView = this.f;
        if (playbackView == null) {
            return false;
        }
        this.d.m(playbackView);
        return true;
    }

    public final void x0(ViewGroup viewGroup, boolean z) {
        View findViewById;
        lr5 lr5Var;
        e45 e45Var;
        View findViewById2 = viewGroup.findViewById(R.id.layout_network_warning);
        if (findViewById2 != null) {
            if (findViewById2 instanceof ViewStub) {
                e45Var = new e45((ViewStub) findViewById2);
            } else {
                e45Var = new e45((ViewGroup) findViewById2);
            }
            this.m = e45Var;
            e45Var.g(this);
        }
        if (!z && (findViewById = viewGroup.findViewById(R.id.layout_play_ended)) != null) {
            if (findViewById instanceof ViewStub) {
                lr5Var = new lr5((ViewStub) findViewById);
            } else {
                lr5Var = new lr5((ViewGroup) findViewById);
            }
            this.n = lr5Var;
            lr5Var.g(this);
            lr5 lr5Var2 = this.n;
            if (lr5Var2 != null) {
                lr5Var2.d();
            }
        }
    }

    public final void y0(ic3 ic3Var, VideoDetailInfo videoDetailInfo, boolean z) {
        rc3 rc3Var;
        ViewGroup S0 = ic3Var.S0();
        ViewGroup viewGroup = (ViewGroup) S0.findViewById(R.id.playerContainer);
        if (viewGroup == null) {
            View inflate = LayoutInflater.from(S0.getContext()).inflate(m0(z), S0, false);
            cr3.d(inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) inflate;
        }
        if (viewGroup.getParent() == null) {
            S0.addView(viewGroup);
        }
        x0(viewGroup, z);
        View findViewById = viewGroup.findViewById(R.id.player_view);
        cr3.e(findViewById, "container.findViewById(R.id.player_view)");
        PlaybackView playbackView = (PlaybackView) findViewById;
        playbackView.addOnAttachStateChangeListener(this.C);
        playbackView.setClickable(true);
        playbackView.setVisibility(0);
        playbackView.setGestureDetectorEnabled(false, z);
        playbackView.setCallback(this.F);
        com.snaptube.playerv2.views.c controlView = playbackView.getControlView();
        if (controlView != null) {
            controlView.e(E0(ic3Var, z));
        }
        if (controlView != null) {
            if (ic3Var instanceof rc3) {
                rc3Var = (rc3) ic3Var;
            } else {
                rc3Var = null;
            }
            controlView.f(rc3Var);
        }
        viewGroup.setClickable(true);
        viewGroup.setVisibility(0);
        this.f = playbackView;
        this.e = viewGroup;
        e1(videoDetailInfo);
        ic3Var.w0();
        ic3Var.getLifecycle().a(this.D);
    }

    public final boolean z0() {
        return this.j;
    }

    public /* synthetic */ FeedPlaybackControllerImpl(FragmentActivity fragmentActivity, boolean z, int i, nf1 nf1Var) {
        this(fragmentActivity, (i & 2) != 0 ? false : z);
    }
}
