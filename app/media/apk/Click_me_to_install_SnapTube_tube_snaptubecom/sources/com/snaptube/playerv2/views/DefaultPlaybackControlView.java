package com.snaptube.playerv2.views;

import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ListPopupWindow;
import android.widget.PopupMenu;
import android.widget.SeekBar;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.mixed_list.util.VideoSource;
import com.snaptube.player_guide.f;
import com.snaptube.playerv2.views.DefaultPlaybackControlView;
import com.snaptube.playerv2.views.PlaybackControlView;
import com.snaptube.premium.R;
import com.snaptube.premium.utils.ImmersiveUtils;
import com.snaptube.util.ViewExtKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.e08;
import o.ib8;
import o.ie3;
import o.jk1;
import o.qh3;
import o.rc3;
import o.v56;
import o.vu0;
import o.zu0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0002\u009f\u0001\b\u0016\u0018\u00002\u00020\u0001:\u0002')B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0014\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0015\u0010\u0010J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0016\u0010\u0010J\u000f\u0010\u0017\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0019\u0010\u0018J\u0019\u0010\u001c\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\tH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000eH\u0016¢\u0006\u0004\b&\u0010\u0018J\u000f\u0010'\u001a\u00020\u000eH\u0016¢\u0006\u0004\b'\u0010\u0018J\u000f\u0010(\u001a\u00020\u000eH\u0016¢\u0006\u0004\b(\u0010\u0018J\u000f\u0010)\u001a\u00020\u000eH\u0016¢\u0006\u0004\b)\u0010\u0018J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u000eH\u0014¢\u0006\u0004\b-\u0010\u0018J\u001f\u00101\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020.H\u0016¢\u0006\u0004\b1\u00102J\u001f\u00105\u001a\u00020\u000e2\u0006\u00103\u001a\u00020*2\u0006\u00104\u001a\u00020\tH\u0016¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u00020\u000e2\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020.H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u00020\u000e2\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010F\u001a\u00020*2\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\bH\u0010\u0010J!\u0010I\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\bI\u0010\bJ\u000f\u0010J\u001a\u00020\u000eH\u0002¢\u0006\u0004\bJ\u0010\u0018J\u0017\u0010K\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\bK\u0010\u0010J3\u0010O\u001a\u00020\u000e2\n\u0010M\u001a\u0006\u0012\u0002\b\u00030L2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010/\u001a\u00020\t2\u0006\u0010N\u001a\u00020.H\u0002¢\u0006\u0004\bO\u0010PJ\u0019\u0010Q\u001a\u00020\u000e2\b\u00108\u001a\u0004\u0018\u000107H\u0002¢\u0006\u0004\bQ\u0010:J\u0019\u0010S\u001a\u00020\u000e2\b\b\u0002\u0010R\u001a\u00020*H\u0002¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u000eH\u0002¢\u0006\u0004\bU\u0010\u0018J\u000f\u0010V\u001a\u00020\u000eH\u0002¢\u0006\u0004\bV\u0010\u0018R\u0014\u0010W\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0014R\u0018\u0010Z\u001a\u0004\u0018\u00010X8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b+\u0010YR\u0018\u0010[\u001a\u0004\u0018\u00010X8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b1\u0010YR\u0018\u0010^\u001a\u0004\u0018\u00010\\8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b9\u0010]R\u0018\u0010a\u001a\u0004\u0018\u00010_8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b5\u0010`R\u0018\u0010b\u001a\u0004\u0018\u00010_8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b$\u0010`R\u0018\u0010c\u001a\u0004\u0018\u00010_8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b&\u0010`R\u0018\u0010f\u001a\u0004\u0018\u00010d8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b(\u0010eR\u0018\u0010g\u001a\u0004\u0018\u00010_8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b \u0010`R\u0018\u0010i\u001a\u0004\u0018\u00010X8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\bh\u0010YR\u0018\u0010k\u001a\u0004\u0018\u00010d8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\bj\u0010eR\u0018\u0010m\u001a\u0004\u0018\u00010X8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\bl\u0010YR\u0018\u0010o\u001a\u0004\u0018\u00010_8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\bn\u0010`R\u0018\u0010q\u001a\u0004\u0018\u00010_8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\bp\u0010`R\u0018\u0010u\u001a\u0004\u0018\u00010r8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\bs\u0010tR$\u0010{\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010\u0010R\u001a\u0010\u007f\u001a\u00060|R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R*\u0010\u0085\u0001\u001a\u0004\u0018\u00010@8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0005\b\u0084\u0001\u0010CR\u001b\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0019\u0010\u008b\u0001\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0018\u0010\u008d\u0001\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010\u0011R\u0018\u0010\u008f\u0001\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010\u0011R\u001b\u0010\u0092\u0001\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R \u0010\u0096\u0001\u001a\t\u0012\u0004\u0012\u0002070\u0093\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001c\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0097\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0018\u0010\u009e\u0001\u001a\u00030\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0017\u0010¡\u0001\u001a\u00030\u009f\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bV\u0010 \u0001R\u001b\u0010¤\u0001\u001a\u0005\u0018\u00010¢\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bU\u0010£\u0001R\u0018\u0010¦\u0001\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¥\u0001\u0010\u0011R\u0017\u0010§\u0001\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010\u0011¨\u0006¨\u0001"}, d2 = {"Lcom/snaptube/playerv2/views/DefaultPlaybackControlView;", "Lcom/snaptube/playerv2/views/PlaybackControlView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "set", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lo/dd8;", "K", "(Landroid/view/View;)V", "J", "N", "G", "I", "H", "Q", "L", "()V", "M", "Lo/qh3;", "presenter", "setVideoPresenter", "(Lo/qh3;)V", "Lcom/snaptube/exoplayer/impl/VideoDetailInfo;", "video", "j", "(Lcom/snaptube/exoplayer/impl/VideoDetailInfo;)V", "width", "height", "g", "(II)V", h.a, "a", "i", "b", "", com.snaptube.player_guide.c.a, "()Z", "onDetachedFromWindow", "", "position", IntentUtil.DURATION, "d", "(JJ)V", "playWhenReady", RemoteConfigConstants$ResponseFieldKey.STATE, f.c, "(ZI)V", "Lo/ie3;", Format.Fields.QUALITY, "e", "(Lo/ie3;)V", "getTimeoutMills", "()J", "Lcom/snaptube/playerv2/views/a;", "getSettings", "()Lcom/snaptube/playerv2/views/a;", "Lcom/snaptube/playerv2/views/PlaybackControlView$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setControlViewListener", "(Lcom/snaptube/playerv2/views/PlaybackControlView$b;)V", "Landroid/view/MotionEvent;", "ev", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "E", "F", "O", "setOnClickForView", "Landroid/widget/AdapterView;", "parent", "id", "P", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "setPlaybackQuality", "autoHide", "a0", "(Z)V", "C", "B", "screenWidth", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "viewTotalTime", "viewCurrentTime", "Landroid/widget/SeekBar;", "Landroid/widget/SeekBar;", "seekBar", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "iconVideoSource", "btnPlay", "btnPause", "Landroid/view/ViewGroup;", "Landroid/view/ViewGroup;", "playbackBtnsContainer", "btnZoom", CampaignEx.JSON_KEY_AD_K, "viewTitle", "l", "viewQualityWrapper", "m", "viewQuality", "n", "btnPlayNext", o.a, "btnPlayPrevious", "Landroid/widget/ImageButton;", TtmlNode.TAG_P, "Landroid/widget/ImageButton;", "minifyButton", "q", "Landroid/view/View;", "getViewMask$snaptube_classicNormalRelease", "()Landroid/view/View;", "setViewMask$snaptube_classicNormalRelease", "viewMask", "Lcom/snaptube/playerv2/views/DefaultPlaybackControlView$b;", CampaignEx.JSON_KEY_AD_R, "Lcom/snaptube/playerv2/views/DefaultPlaybackControlView$b;", "settings", "s", "Lcom/snaptube/playerv2/views/PlaybackControlView$b;", "getControlListener", "()Lcom/snaptube/playerv2/views/PlaybackControlView$b;", "setControlListener", "controlListener", "t", "Lo/qh3;", "videoPresenter", "u", "Z", "isDragging", "v", "showTimeoutMills", "w", "hideAtMillis", SnapAdConstants.KEY_X, "Lo/ie3;", "currentQuality", "", SnapAdConstants.KEY_Y, "Ljava/util/List;", "availableQualities1", "Landroid/widget/ListPopupWindow;", "z", "Landroid/widget/ListPopupWindow;", "qualityPopupWindow", "Ljava/lang/Runnable;", "A", "Ljava/lang/Runnable;", "hideRunnable", "com/snaptube/playerv2/views/DefaultPlaybackControlView$d", "Lcom/snaptube/playerv2/views/DefaultPlaybackControlView$d;", "onSeekBarChangedListener", "Landroid/widget/PopupMenu;", "Landroid/widget/PopupMenu;", "mMenuPopupMenu", "D", "mDuration", "mCurrentPosition", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nDefaultPlaybackControlView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultPlaybackControlView.kt\ncom/snaptube/playerv2/views/DefaultPlaybackControlView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,550:1\n262#2,2:551\n262#2,2:553\n262#2,2:555\n262#2,2:557\n262#2,2:559\n262#2,2:561\n*S KotlinDebug\n*F\n+ 1 DefaultPlaybackControlView.kt\ncom/snaptube/playerv2/views/DefaultPlaybackControlView\n*L\n154#1:551,2\n275#1:553,2\n331#1:555,2\n389#1:557,2\n390#1:559,2\n391#1:561,2\n*E\n"})
/* loaded from: classes3.dex */
public class DefaultPlaybackControlView extends PlaybackControlView {
    public final Runnable A;
    public final d B;
    public PopupMenu C;
    public long D;
    public long E;
    public final int b;
    public TextView c;
    public TextView d;
    public SeekBar e;
    public ImageView f;
    public ImageView g;
    public ImageView h;
    public ViewGroup i;
    public ImageView j;
    public TextView k;
    public ViewGroup l;
    public TextView m;
    public ImageView n;

    /* renamed from: o  reason: collision with root package name */
    public ImageView f392o;
    public ImageButton p;
    public View q;
    public b r;
    public PlaybackControlView.b s;
    public qh3 t;
    public boolean u;
    public long v;
    public long w;
    public ie3 x;
    public List y;
    public ListPopupWindow z;

    /* loaded from: classes3.dex */
    public static final class a extends BaseAdapter {
        public final ie3 a;
        public final List b;

        public a(ie3 ie3Var, List list) {
            cr3.f(ie3Var, "mCurrentQuality");
            cr3.f(list, "mQualities");
            this.a = ie3Var;
            this.b = list;
        }

        public final String a(ie3 ie3Var, ie3 ie3Var2) {
            if (ie3Var.z() && ie3Var.e(ie3Var2)) {
                String alias = ie3Var.getAlias();
                cr3.e(alias, Format.Fields.ALIAS);
                if (StringsKt__StringsKt.R(alias, " ", false, 2, null)) {
                    cr3.e(alias, Format.Fields.ALIAS);
                    alias = (String) StringsKt__StringsKt.C0(alias, new String[]{" "}, false, 0, 6, null).get(0);
                }
                return "Auto(" + alias + ")";
            } else if (ie3Var.z()) {
                return "Auto";
            } else {
                String alias2 = ie3Var.getAlias();
                cr3.e(alias2, "quality.alias");
                return alias2;
            }
        }

        @Override // android.widget.Adapter
        /* renamed from: d */
        public ie3 getItem(int i) {
            return (ie3) this.b.get(i);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.b.size();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            cr3.f(viewGroup, "parent");
            ie3 ie3Var = (ie3) this.b.get(i);
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.menu_item_quality, viewGroup, false);
            ((TextView) inflate.findViewById(R.id.text)).setText(a(ie3Var, this.a));
            ImageView imageView = (ImageView) inflate.findViewById(R.id.icon);
            if (this.a.e(ie3Var)) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
            if (i != 0 && ((ie3) this.b.get(0)).z() && ((ie3) this.b.get(0)).e(this.a) && ((ie3) this.b.get(0)).e(ie3Var)) {
                imageView.setVisibility(8);
            }
            cr3.e(inflate, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            return inflate;
        }
    }

    /* loaded from: classes3.dex */
    public final class b implements com.snaptube.playerv2.views.c {
        public Integer a;
        public PlaybackControlView.ComponentType b = PlaybackControlView.ComponentType.FEED;
        public PopupMenu.OnMenuItemClickListener c;
        public rc3 d;

        public b() {
        }

        @Override // com.snaptube.playerv2.views.a
        public PlaybackControlView.ComponentType a() {
            return this.b;
        }

        @Override // com.snaptube.playerv2.views.a
        public void b(boolean z) {
            int i;
            ImageView imageView = DefaultPlaybackControlView.this.n;
            if (imageView != null) {
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                imageView.setVisibility(i);
            }
        }

        @Override // com.snaptube.playerv2.views.a
        public void c(long j) {
            DefaultPlaybackControlView.this.v = j;
        }

        @Override // com.snaptube.playerv2.views.a
        public void d(boolean z) {
            int i;
            ImageView imageView = DefaultPlaybackControlView.this.f392o;
            if (imageView != null) {
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                imageView.setVisibility(i);
            }
        }

        @Override // com.snaptube.playerv2.views.a
        public void e(PlaybackControlView.ComponentType componentType) {
            cr3.f(componentType, "type");
            if (this.b == componentType) {
                return;
            }
            this.b = componentType;
            DefaultPlaybackControlView.this.O();
        }

        @Override // com.snaptube.playerv2.views.c
        public void f(rc3 rc3Var) {
            this.d = rc3Var;
        }

        public final PlaybackControlView.ComponentType g() {
            return this.b;
        }

        public final rc3 h() {
            return this.d;
        }

        public final Integer i() {
            return this.a;
        }

        public final PopupMenu.OnMenuItemClickListener j() {
            return this.c;
        }
    }

    /* loaded from: classes3.dex */
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PlaybackControlView.ComponentType.values().length];
            try {
                iArr[PlaybackControlView.ComponentType.LANDSCAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlaybackControlView.ComponentType.IMMERSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlaybackControlView.ComponentType.DETAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PlaybackControlView.ComponentType.FEED_V2.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PlaybackControlView.ComponentType.FEED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    /* loaded from: classes3.dex */
    public static final class d implements SeekBar.OnSeekBarChangeListener {
        public d() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                DefaultPlaybackControlView defaultPlaybackControlView = DefaultPlaybackControlView.this;
                TextView textView = defaultPlaybackControlView.d;
                if (textView != null) {
                    textView.setText(e08.q(v56.b(v56.a, defaultPlaybackControlView.D, i, 0, 4, null)));
                }
                PlaybackControlView.b controlListener = DefaultPlaybackControlView.this.getControlListener();
                if (controlListener != null) {
                    controlListener.d(v56.b(v56.a, DefaultPlaybackControlView.this.D, i, 0, 4, null));
                }
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            cr3.f(seekBar, "seekBar");
            DefaultPlaybackControlView defaultPlaybackControlView = DefaultPlaybackControlView.this;
            defaultPlaybackControlView.removeCallbacks(defaultPlaybackControlView.A);
            PlaybackControlView.b controlListener = DefaultPlaybackControlView.this.getControlListener();
            if (controlListener != null) {
                controlListener.r();
            }
            DefaultPlaybackControlView.this.u = true;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            cr3.f(seekBar, "seekBar");
            DefaultPlaybackControlView.this.u = false;
            PlaybackControlView.b controlListener = DefaultPlaybackControlView.this.getControlListener();
            if (controlListener != null) {
                controlListener.l(v56.b(v56.a, DefaultPlaybackControlView.this.D, seekBar.getProgress(), 0, 4, null));
            }
            DefaultPlaybackControlView.this.C();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DefaultPlaybackControlView(@NotNull Context context) {
        this(context, null);
        cr3.f(context, "context");
    }

    private final void B() {
        ListPopupWindow listPopupWindow = this.z;
        if (listPopupWindow != null) {
            listPopupWindow.dismiss();
        }
        this.z = null;
        PopupMenu popupMenu = this.C;
        if (popupMenu != null) {
            popupMenu.dismiss();
        }
        this.C = null;
        rc3 h = this.r.h();
        if (h != null) {
            h.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C() {
        removeCallbacks(this.A);
        if (this.v > 0) {
            long uptimeMillis = SystemClock.uptimeMillis();
            long j = this.v;
            this.w = uptimeMillis + j;
            postDelayed(this.A, j);
            return;
        }
        this.w = C.TIME_UNSET;
    }

    public static final void D(DefaultPlaybackControlView defaultPlaybackControlView) {
        cr3.f(defaultPlaybackControlView, "this$0");
        defaultPlaybackControlView.a();
    }

    private final void E(View view) {
        this.c = (TextView) view.findViewById(R.id.totalTime);
        this.d = (TextView) view.findViewById(R.id.curTime);
        this.e = (SeekBar) view.findViewById(R.id.bar_play_process);
        this.f = (ImageView) view.findViewById(R.id.video_source);
        this.g = (ImageView) view.findViewById(R.id.iv_play);
        this.h = (ImageView) view.findViewById(R.id.iv_pause);
        this.i = (ViewGroup) view.findViewById(R.id.playback_buttons_container);
        this.j = (ImageView) view.findViewById(R.id.iv_zoom);
        this.k = (TextView) view.findViewById(R.id.video_title);
        this.l = (ViewGroup) view.findViewById(R.id.wrapper_quality);
        this.m = (TextView) view.findViewById(R.id.tv_quality);
        this.n = (ImageView) view.findViewById(R.id.iv_play_next);
        this.f392o = (ImageView) view.findViewById(R.id.iv_play_previous);
        this.p = (ImageButton) view.findViewById(R.id.minify_button);
        this.q = view.findViewById(R.id.iv_mask);
    }

    private final void F(Context context, AttributeSet attributeSet) {
        O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O() {
        TextView textView;
        int i;
        removeAllViews();
        LayoutInflater.from(getContext()).inflate(this.r.g().getLayoutRes(), this);
        E(this);
        setOnClickForView(this);
        ImageButton imageButton = this.p;
        if (imageButton != null) {
            if (com.snaptube.premium.playback.window.d.a.a()) {
                i = 0;
            } else {
                i = 8;
            }
            imageButton.setVisibility(i);
        }
        SeekBar seekBar = this.e;
        if (seekBar != null) {
            seekBar.setOnSeekBarChangeListener(this.B);
        }
        SeekBar seekBar2 = this.e;
        if (seekBar2 != null) {
            seekBar2.setMax(1000);
        }
        if (c.a[this.r.g().ordinal()] == 1 && (textView = this.k) != null) {
            textView.setSelected(true);
        }
        PlaybackControlView.b bVar = this.s;
        if (bVar != null) {
            bVar.m(this.r.g());
        }
    }

    public static final void R(DefaultPlaybackControlView defaultPlaybackControlView, View view) {
        cr3.f(defaultPlaybackControlView, "this$0");
        cr3.e(view, "v");
        defaultPlaybackControlView.K(view);
    }

    public static final void S(DefaultPlaybackControlView defaultPlaybackControlView, View view) {
        cr3.f(defaultPlaybackControlView, "this$0");
        cr3.e(view, "v");
        defaultPlaybackControlView.J(view);
    }

    public static final void T(DefaultPlaybackControlView defaultPlaybackControlView, View view) {
        cr3.f(defaultPlaybackControlView, "this$0");
        cr3.e(view, "v");
        defaultPlaybackControlView.N(view);
    }

    public static final void U(DefaultPlaybackControlView defaultPlaybackControlView, View view) {
        cr3.f(defaultPlaybackControlView, "this$0");
        cr3.e(view, "v");
        defaultPlaybackControlView.I(view);
    }

    public static final void V(DefaultPlaybackControlView defaultPlaybackControlView, View view) {
        cr3.f(defaultPlaybackControlView, "this$0");
        cr3.e(view, "v");
        defaultPlaybackControlView.Q(view);
    }

    public static final void W(DefaultPlaybackControlView defaultPlaybackControlView, View view) {
        cr3.f(defaultPlaybackControlView, "this$0");
        defaultPlaybackControlView.L();
    }

    public static final void X(DefaultPlaybackControlView defaultPlaybackControlView, View view) {
        cr3.f(defaultPlaybackControlView, "this$0");
        defaultPlaybackControlView.M();
    }

    public static final void Y(DefaultPlaybackControlView defaultPlaybackControlView, View view) {
        cr3.f(defaultPlaybackControlView, "this$0");
        cr3.e(view, "v");
        defaultPlaybackControlView.G(view);
    }

    public static final void Z(DefaultPlaybackControlView defaultPlaybackControlView, View view) {
        cr3.f(defaultPlaybackControlView, "this$0");
        cr3.e(view, "v");
        defaultPlaybackControlView.H(view);
    }

    public static /* synthetic */ void b0(DefaultPlaybackControlView defaultPlaybackControlView, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = true;
            }
            defaultPlaybackControlView.a0(z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showInternal");
    }

    private final void setOnClickForView(View view) {
        ImageView imageView = this.g;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: o.eh1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DefaultPlaybackControlView.R(DefaultPlaybackControlView.this, view2);
                }
            });
        }
        ImageView imageView2 = this.h;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: o.fh1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DefaultPlaybackControlView.S(DefaultPlaybackControlView.this, view2);
                }
            });
        }
        ImageView imageView3 = this.j;
        if (imageView3 != null) {
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: o.gh1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DefaultPlaybackControlView.T(DefaultPlaybackControlView.this, view2);
                }
            });
        }
        ImageButton imageButton = this.p;
        if (imageButton != null) {
            imageButton.setOnClickListener(new View.OnClickListener() { // from class: o.hh1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DefaultPlaybackControlView.U(DefaultPlaybackControlView.this, view2);
                }
            });
        }
        ViewGroup viewGroup = this.l;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new View.OnClickListener() { // from class: o.ih1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DefaultPlaybackControlView.V(DefaultPlaybackControlView.this, view2);
                }
            });
        }
        ImageView imageView4 = this.n;
        if (imageView4 != null) {
            imageView4.setOnClickListener(new View.OnClickListener() { // from class: o.jh1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DefaultPlaybackControlView.W(DefaultPlaybackControlView.this, view2);
                }
            });
        }
        ImageView imageView5 = this.f392o;
        if (imageView5 != null) {
            imageView5.setOnClickListener(new View.OnClickListener() { // from class: o.kh1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DefaultPlaybackControlView.X(DefaultPlaybackControlView.this, view2);
                }
            });
        }
        View findViewById = view.findViewById(R.id.back_btn);
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: o.lh1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DefaultPlaybackControlView.Y(DefaultPlaybackControlView.this, view2);
                }
            });
        }
        View findViewById2 = view.findViewById(R.id.iv_more);
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(new View.OnClickListener() { // from class: o.mh1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DefaultPlaybackControlView.Z(DefaultPlaybackControlView.this, view2);
                }
            });
        }
    }

    private final void setPlaybackQuality(ie3 ie3Var) {
        ViewGroup viewGroup;
        qh3 qh3Var = this.t;
        if (qh3Var == null) {
            return;
        }
        this.x = ie3Var;
        if (ie3Var == null) {
            ViewGroup viewGroup2 = this.l;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
                return;
            }
            return;
        }
        ViewGroup viewGroup3 = this.l;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(0);
        }
        TextView textView = this.m;
        if (textView != null) {
            textView.setText(ie3Var.getAlias());
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(qh3Var.i());
        ie3 w = qh3Var.w();
        if (w != null) {
            arrayList.add(0, w);
            if (arrayList.size() == 2 && ((ie3) arrayList.get(0)).e((ie3) arrayList.get(1))) {
                arrayList.remove(1);
            }
        }
        zu0.v(arrayList);
        this.y = arrayList;
        if (arrayList.isEmpty() && (viewGroup = this.l) != null) {
            viewGroup.setVisibility(8);
        }
    }

    public final void G(View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        PlaybackControlView.b bVar = this.s;
        if (bVar != null) {
            bVar.k();
        }
    }

    public final void H(View view) {
        Menu menu;
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        rc3 h = this.r.h();
        if (h != null) {
            h.M(view);
            return;
        }
        Integer i = this.r.i();
        if (i != null) {
            int intValue = i.intValue();
            PopupMenu popupMenu = this.C;
            if (popupMenu != null) {
                popupMenu.dismiss();
            }
            PopupMenu popupMenu2 = new PopupMenu(getContext(), view);
            this.C = popupMenu2;
            MenuInflater menuInflater = popupMenu2.getMenuInflater();
            if (menuInflater != null) {
                PopupMenu popupMenu3 = this.C;
                if (popupMenu3 != null) {
                    menu = popupMenu3.getMenu();
                } else {
                    menu = null;
                }
                menuInflater.inflate(intValue, menu);
            }
            PopupMenu popupMenu4 = this.C;
            if (popupMenu4 != null) {
                popupMenu4.setOnMenuItemClickListener(this.r.j());
            }
            PopupMenu popupMenu5 = this.C;
            if (popupMenu5 != null) {
                popupMenu5.show();
            }
        }
    }

    public final void I(View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        PlaybackControlView.b bVar = this.s;
        if (bVar != null) {
            bVar.q();
        }
    }

    public final void J(View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        PlaybackControlView.b bVar = this.s;
        if (bVar != null) {
            bVar.a();
        }
    }

    public void K(View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        PlaybackControlView.b bVar = this.s;
        if (bVar != null) {
            bVar.j();
        }
        C();
    }

    public final void L() {
        PlaybackControlView.b bVar = this.s;
        if (bVar != null) {
            bVar.s();
        }
    }

    public final void M() {
        PlaybackControlView.b bVar = this.s;
        if (bVar != null) {
            bVar.p();
        }
    }

    public final void N(View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        PlaybackControlView.b bVar = this.s;
        if (bVar != null) {
            bVar.g();
        }
    }

    public final void P(AdapterView adapterView, View view, int i, long j) {
        B();
        ie3 ie3Var = (ie3) CollectionsKt___CollectionsKt.b0(this.y, i);
        if (ie3Var == null) {
            return;
        }
        ie3 ie3Var2 = this.x;
        if (ie3Var2 != null && ie3Var2.e(ie3Var)) {
            return;
        }
        qh3 qh3Var = this.t;
        if (qh3Var != null) {
            qh3Var.h(ie3Var);
        }
        setPlaybackQuality(ie3Var);
    }

    public final void Q(View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        ListPopupWindow listPopupWindow = this.z;
        if (listPopupWindow != null && listPopupWindow.isShowing()) {
            ListPopupWindow listPopupWindow2 = this.z;
            if (listPopupWindow2 != null) {
                listPopupWindow2.dismiss();
            }
            this.z = null;
            return;
        }
        ie3 ie3Var = this.x;
        if (ie3Var == null) {
            return;
        }
        List list = this.y;
        ListPopupWindow listPopupWindow3 = new ListPopupWindow(getContext());
        this.z = listPopupWindow3;
        listPopupWindow3.setAdapter(new a(ie3Var, list));
        ListPopupWindow listPopupWindow4 = this.z;
        if (listPopupWindow4 != null) {
            listPopupWindow4.setAnchorView(view);
        }
        ListPopupWindow listPopupWindow5 = this.z;
        if (listPopupWindow5 != null) {
            listPopupWindow5.setWidth(jk1.a(getContext(), 180.0f));
        }
        ListPopupWindow listPopupWindow6 = this.z;
        if (listPopupWindow6 != null) {
            listPopupWindow6.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: o.dh1
                @Override // android.widget.AdapterView.OnItemClickListener
                public final void onItemClick(AdapterView adapterView, View view2, int i, long j) {
                    DefaultPlaybackControlView.this.P(adapterView, view2, i, j);
                }
            });
        }
        ListPopupWindow listPopupWindow7 = this.z;
        if (listPopupWindow7 != null) {
            listPopupWindow7.show();
        }
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView
    public void a() {
        setVisibility(8);
        PlaybackControlView.b bVar = this.s;
        if (bVar != null) {
            bVar.t(8);
        }
        B();
        removeCallbacks(this.A);
        this.w = C.TIME_UNSET;
    }

    public final void a0(boolean z) {
        int i = 0;
        setVisibility(0);
        PlaybackControlView.b bVar = this.s;
        if (bVar != null) {
            bVar.t(0);
        }
        if (z) {
            C();
        } else {
            removeCallbacks(this.A);
        }
        ImageButton imageButton = this.p;
        if (imageButton != null) {
            if (!com.snaptube.premium.playback.window.d.a.a()) {
                i = 8;
            }
            imageButton.setVisibility(i);
        }
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView
    public void b() {
        ViewGroup viewGroup = this.i;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView
    public boolean c() {
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView
    public void d(long j, long j2) {
        boolean z;
        long j3;
        int i;
        int i2;
        this.D = j2;
        this.E = j;
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(e08.q(j2));
        }
        int i3 = 0;
        if (j2 > ImmersiveUtils.a.c()) {
            z = true;
        } else {
            z = false;
        }
        TextView textView2 = this.d;
        if (textView2 != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView2.setVisibility(i2);
        }
        TextView textView3 = this.c;
        if (textView3 != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            textView3.setVisibility(i);
        }
        SeekBar seekBar = this.e;
        if (seekBar != null) {
            if (!z) {
                i3 = 8;
            }
            seekBar.setVisibility(i3);
        }
        if (!this.u) {
            TextView textView4 = this.d;
            if (textView4 != null) {
                textView4.setText(e08.q(j));
            }
            SeekBar seekBar2 = this.e;
            if (seekBar2 != null) {
                seekBar2.setProgress(v56.d(v56.a, j2, j, 0, 4, null));
            }
        }
        SeekBar seekBar3 = this.e;
        if (seekBar3 != null) {
            v56 v56Var = v56.a;
            qh3 qh3Var = this.t;
            if (qh3Var != null) {
                j3 = qh3Var.getBufferedPosition();
            } else {
                j3 = 0;
            }
            seekBar3.setSecondaryProgress(v56.d(v56Var, j2, j3, 0, 4, null));
        }
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView
    public void e(ie3 ie3Var) {
        cr3.f(ie3Var, Format.Fields.QUALITY);
        B();
        ie3 ie3Var2 = this.x;
        if (ie3Var2 != null && ie3Var2.e(ie3Var)) {
            return;
        }
        setPlaybackQuality(ie3Var);
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView
    public void f(boolean z, int i) {
        if (i == 3) {
            if (z) {
                ImageView imageView = this.g;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                ImageView imageView2 = this.h;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
                View view = this.q;
                if (view != null) {
                    ViewExtKt.g(view, false);
                    return;
                }
                return;
            }
            ImageView imageView3 = this.g;
            if (imageView3 != null) {
                imageView3.setVisibility(0);
            }
            ImageView imageView4 = this.h;
            if (imageView4 != null) {
                imageView4.setVisibility(8);
            }
            View view2 = this.q;
            if (view2 != null) {
                ViewExtKt.g(view2, true);
            }
            a0(false);
        }
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView
    public void g(int i, int i2) {
        boolean z;
        ImageView imageView;
        ImageView imageView2 = this.j;
        float f = 0.0f;
        if (imageView2 != null) {
            imageView2.setRotation(0.0f);
        }
        int i3 = c.a[this.r.g().ordinal()];
        if (i3 != 2 && i3 != 3) {
            if ((i3 == 4 || i3 == 5) && (imageView = this.j) != null) {
                if (i <= i2) {
                    f = 90.0f;
                }
                imageView.setRotation(f);
                return;
            }
            return;
        }
        ImageView imageView3 = this.j;
        if (imageView3 != null) {
            int i4 = 0;
            if (i > i2) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                i4 = 8;
            }
            imageView3.setVisibility(i4);
        }
    }

    @Nullable
    public final PlaybackControlView.b getControlListener() {
        return this.s;
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView
    @NotNull
    public com.snaptube.playerv2.views.a getSettings() {
        return this.r;
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView
    public long getTimeoutMills() {
        return this.v;
    }

    @Nullable
    public final View getViewMask$snaptube_classicNormalRelease() {
        return this.q;
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView
    public void h() {
        b0(this, false, 1, null);
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView
    public void i() {
        ViewGroup viewGroup = this.i;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView
    public void j(VideoDetailInfo videoDetailInfo) {
        cr3.f(videoDetailInfo, "video");
        TextView textView = this.k;
        if (textView != null) {
            textView.setText(videoDetailInfo.l);
        }
        VideoSource parseSource = VideoSource.parseSource(videoDetailInfo.n);
        if (parseSource == VideoSource.UNKNOWN) {
            ImageView imageView = this.f;
            if (imageView != null) {
                imageView.setVisibility(8);
                return;
            }
            return;
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        ImageView imageView3 = this.f;
        if (imageView3 != null) {
            imageView3.setImageResource(parseSource.getWhiteIcon());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        B();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        cr3.f(motionEvent, "ev");
        if (getParent() != null && motionEvent.getAction() == 2) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return false;
    }

    public final void setControlListener(@Nullable PlaybackControlView.b bVar) {
        this.s = bVar;
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView
    public void setControlViewListener(@NotNull PlaybackControlView.b bVar) {
        cr3.f(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.s = bVar;
    }

    @Override // com.snaptube.playerv2.views.PlaybackControlView
    public void setVideoPresenter(@Nullable qh3 qh3Var) {
        this.t = qh3Var;
    }

    public final void setViewMask$snaptube_classicNormalRelease(@Nullable View view) {
        this.q = view;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DefaultPlaybackControlView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        cr3.f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultPlaybackControlView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
        this.b = ib8.d(getContext());
        this.r = new b();
        this.v = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        this.y = vu0.j();
        this.A = new Runnable() { // from class: o.ch1
            @Override // java.lang.Runnable
            public final void run() {
                DefaultPlaybackControlView.D(DefaultPlaybackControlView.this);
            }
        };
        this.B = new d();
        F(context, attributeSet);
    }
}
