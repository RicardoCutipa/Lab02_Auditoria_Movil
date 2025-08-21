package com.snaptube.premium.preview.audio;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.d;
import androidx.lifecycle.n;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.ktx.FlowKt;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.ktx.view.ViewKt;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.player_guide.c;
import com.snaptube.premium.R;
import com.snaptube.premium.base.ui.SquareCardView;
import com.snaptube.premium.helper.ForegroundTimeTrackHelper;
import com.snaptube.premium.localplay.DynamicLyricFragment;
import com.snaptube.premium.log.model.DismissReason;
import com.snaptube.premium.preview.DependBottomSheetBehavior;
import com.snaptube.premium.preview.audio.AudioPreviewFragment;
import com.snaptube.premium.preview.audio.viewmodel.AudioPreviewViewModel;
import com.snaptube.premium.preview.bar.MusicBarViewModel;
import com.snaptube.premium.preview.guide.LocalPlayGuideHelper;
import com.snaptube.premium.preview.guide.PlaylistGuideFragment;
import com.snaptube.premium.preview.log.PreviewTracker;
import com.snaptube.premium.preview.video.LocalPlaybackViewModel;
import com.snaptube.premium.service.PlayerService;
import com.snaptube.premium.views.CommonPopupView;
import com.snaptube.premium.views.NestedBottomSheetHost;
import com.snaptube.premium.views.PopupFragment;
import com.snaptube.premium.views.PopupNestedContentLayout;
import com.snaptube.premium.views.ScrollStateFrameLayout;
import com.snaptube.ui.anim.ViewAnimator;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.protos.Sdk;
import io.intercom.android.sdk.models.carousel.ActionType;
import java.util.Arrays;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.bo6;
import o.cr3;
import o.d88;
import o.dd8;
import o.dr3;
import o.e08;
import o.eg3;
import o.g87;
import o.hi6;
import o.i14;
import o.ib8;
import o.ij;
import o.io2;
import o.io7;
import o.it3;
import o.j24;
import o.jo2;
import o.k24;
import o.kb0;
import o.mo2;
import o.mt8;
import o.mv2;
import o.nf1;
import o.nt8;
import o.p44;
import o.pn2;
import o.rd5;
import o.rj0;
import o.rq2;
import o.sl4;
import o.ti6;
import o.tu2;
import o.uv2;
import o.ve6;
import o.vu2;
import o.y91;
import o.yb3;
import o.yl4;
import o.zd0;
import o.zs0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.ES6Iterator;
@Metadata(d1 = {"\u0000\u0096\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 Ú\u00012\u00020\u00012\u00020\u0002:\u0002Û\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u0019\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0010J\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010\u0004J\u0017\u0010!\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b!\u0010\u001cJ\u000f\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\"\u0010\u0004J\u0017\u0010%\u001a\u00020\u00052\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\r2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00052\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b*\u0010&J\u0017\u0010-\u001a\u00020\u00052\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u00052\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00052\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b3\u0010&J\u0017\u00105\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0011H\u0002¢\u0006\u0004\b5\u0010\u0018J\u001b\u00108\u001a\u00020\u00052\u0006\u00107\u001a\u000206H\u0082@ø\u0001\u0000¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\rH\u0002¢\u0006\u0004\b;\u0010\u0010J)\u0010?\u001a\u00020\u00052\u0006\u0010$\u001a\u00020#2\u0006\u0010=\u001a\u00020<2\b\b\u0002\u0010>\u001a\u00020\rH\u0002¢\u0006\u0004\b?\u0010@J?\u0010D\u001a\u00020\u00052\b\u0010A\u001a\u0004\u0018\u00010\u00112\b\u0010B\u001a\u0004\u0018\u00010\u00112\u0006\u0010=\u001a\u00020<2\b\b\u0002\u0010>\u001a\u00020\r2\b\b\u0002\u0010C\u001a\u00020\u001dH\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\u00052\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\bF\u0010&J5\u0010I\u001a\u00020\u00052\b\u0010A\u001a\u0004\u0018\u00010\u00112\b\u0010B\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010H\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010GH\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0005H\u0002¢\u0006\u0004\bK\u0010\u0004J\u0017\u0010N\u001a\u00020\u00052\u0006\u0010M\u001a\u00020LH\u0002¢\u0006\u0004\bN\u0010OJ+\u0010S\u001a\u00020\u00052\u0006\u0010M\u001a\u00020L2\u0012\u0010R\u001a\n\u0012\u0006\b\u0001\u0012\u00020Q0P\"\u00020QH\u0002¢\u0006\u0004\bS\u0010TJ\u000f\u0010V\u001a\u00020UH\u0002¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020\u0005H\u0002¢\u0006\u0004\bX\u0010\u0004J\u000f\u0010Y\u001a\u00020\u0005H\u0016¢\u0006\u0004\bY\u0010\u0004J\u000f\u0010Z\u001a\u00020\u0005H\u0016¢\u0006\u0004\bZ\u0010\u0004J\u000f\u0010[\u001a\u00020\u0005H\u0016¢\u0006\u0004\b[\u0010\u0004J\u000f\u0010\\\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\\\u0010\u0004J\u000f\u0010]\u001a\u00020\u0005H\u0016¢\u0006\u0004\b]\u0010\u0004J\u0019\u0010`\u001a\u00020\u00052\b\u0010_\u001a\u0004\u0018\u00010^H\u0016¢\u0006\u0004\b`\u0010aJ+\u0010f\u001a\u00020Q2\u0006\u0010c\u001a\u00020b2\b\u0010e\u001a\u0004\u0018\u00010d2\b\u0010_\u001a\u0004\u0018\u00010^H\u0016¢\u0006\u0004\bf\u0010gJ!\u0010h\u001a\u00020\u00052\u0006\u0010R\u001a\u00020Q2\b\u0010_\u001a\u0004\u0018\u00010^H\u0016¢\u0006\u0004\bh\u0010iJ\u0017\u0010l\u001a\u00020\u00052\u0006\u0010k\u001a\u00020jH\u0016¢\u0006\u0004\bl\u0010mJ\u000f\u0010o\u001a\u00020nH\u0014¢\u0006\u0004\bo\u0010pJ\u000f\u0010q\u001a\u00020\u0005H\u0016¢\u0006\u0004\bq\u0010\u0004J\u000f\u0010r\u001a\u00020\rH\u0016¢\u0006\u0004\br\u0010sR\u001b\u0010w\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010\nR\u001b\u0010|\u001a\u00020x8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\by\u0010u\u001a\u0004\bz\u0010{R\u001d\u0010\u0081\u0001\u001a\u00020}8BX\u0082\u0084\u0002¢\u0006\r\n\u0004\b~\u0010u\u001a\u0005\b\u007f\u0010\u0080\u0001R \u0010\u0086\u0001\u001a\u00030\u0082\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0083\u0001\u0010u\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001a\u0010\u008a\u0001\u001a\u00030\u0087\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001c\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001c\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u008d\u0001R\u001c\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u008d\u0001R\u0019\u0010\u0095\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0019\u0010\u0098\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001e\u0010\u009b\u0001\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0099\u0001\u0010u\u001a\u0005\b\u009a\u0001\u0010\u001fR\u001b\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001b\u0010¡\u0001\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u001c\u0010¥\u0001\u001a\u0005\u0018\u00010¢\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u001c\u0010©\u0001\u001a\u0005\u0018\u00010¦\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R1\u0010°\u0001\u001a\u0014\u0012\u000f\u0012\r ¬\u0001*\u0005\u0018\u00010«\u00010«\u00010ª\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u00ad\u0001\u0010u\u001a\u0006\b®\u0001\u0010¯\u0001R\u001c\u0010´\u0001\u001a\u0005\u0018\u00010±\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u001c\u0010¶\u0001\u001a\u0005\u0018\u00010±\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010³\u0001R\u0019\u0010¸\u0001\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010·\u0001R\u0019\u0010¹\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010\u0094\u0001R\u001e\u0010¼\u0001\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\bº\u0001\u0010u\u001a\u0005\b»\u0001\u0010sR\u0019\u0010¾\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010\u0094\u0001R\u0019\u0010À\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010\u0094\u0001R\u001c\u0010Ä\u0001\u001a\u0005\u0018\u00010Á\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R!\u0010Ç\u0001\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u0019\u0010É\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010\u0094\u0001R\u001b\u0010Ì\u0001\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R\u0018\u0010Ð\u0001\u001a\u00030Í\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÎ\u0001\u0010Ï\u0001R\u0018\u0010Ô\u0001\u001a\u00030Ñ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R\u0019\u0010×\u0001\u001a\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\b\u001a\u0006\bÕ\u0001\u0010Ö\u0001R\u0019\u0010Ù\u0001\u001a\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\b\u001a\u0006\bØ\u0001\u0010Ö\u0001\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006Ü\u0001"}, d2 = {"Lcom/snaptube/premium/preview/audio/AudioPreviewFragment;", "Lcom/snaptube/premium/views/PopupFragment;", "Lo/eg3;", "<init>", "()V", "Lo/dd8;", "L4", "f4", "Lo/rq2;", "u4", "()Lo/rq2;", "v4", "G4", "", "fromIntent", "E4", "(Z)V", "", "action", "triggerTag", "g4", "(Ljava/lang/String;Ljava/lang/String;Z)V", "H4", "D4", "(Ljava/lang/String;)V", "Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel$b;", "guideParams", "P4", "(Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel$b;)V", "", "d4", "()I", "C4", "W3", "s4", "Landroid/support/v4/media/MediaMetadataCompat;", TtmlNode.TAG_METADATA, "a4", "(Landroid/support/v4/media/MediaMetadataCompat;)V", ES6Iterator.NEXT_METHOD, "Q4", "(ZLandroid/support/v4/media/MediaMetadataCompat;)V", "X3", "Landroid/support/v4/media/session/PlaybackStateCompat;", RemoteConfigConstants$ResponseFieldKey.STATE, "b5", "(Landroid/support/v4/media/session/PlaybackStateCompat;)V", "", NotificationCompat.CATEGORY_PROGRESS, "c5", "(J)V", "W4", "fileName", "i4", "Lcom/snaptube/premium/lyric/model/LyricsInfo;", "lyricsInfo", "a5", "(Lcom/snaptube/premium/lyric/model/LyricsInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "visible", "t4", "Landroid/widget/ImageView;", "cover", "switchBg", "S4", "(Landroid/support/v4/media/MediaMetadataCompat;Landroid/widget/ImageView;Z)V", "filePath", "thumbnailUrl", "coverSize", "T4", "(Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;ZI)V", "X4", "Lkotlin/Function0;", "success", "Y4", "(Ljava/lang/String;Ljava/lang/String;Lo/tu2;)V", "Z3", "", "scale", "O4", "(F)V", "", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "N4", "(F[Landroid/view/View;)V", "Lo/it3;", "R4", "()Lo/it3;", "e4", "onStart", "onResume", "onPause", "onStop", "onDestroyView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "Landroid/widget/FrameLayout$LayoutParams;", "P2", "()Landroid/widget/FrameLayout$LayoutParams;", ActionType.DISMISS, "M2", "()Z", "q", "Lo/i14;", "n4", "binding", "Lcom/snaptube/premium/preview/audio/AudioPreviewAdController;", CampaignEx.JSON_KEY_AD_R, "l4", "()Lcom/snaptube/premium/preview/audio/AudioPreviewAdController;", "audioPreviewAdController", "Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel;", "s", "o4", "()Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel;", "playbackViewModel", "Lcom/snaptube/premium/preview/audio/viewmodel/AudioPreviewViewModel;", "t", "r4", "()Lcom/snaptube/premium/preview/audio/viewmodel/AudioPreviewViewModel;", "viewModel", "Lo/yb3;", "u", "Lo/yb3;", "playController", "Landroid/graphics/drawable/Drawable;", "v", "Landroid/graphics/drawable/Drawable;", "pauseDrawable", "w", "playDrawable", SnapAdConstants.KEY_X, "defaultBgBlur", SnapAdConstants.KEY_Y, "Z", "dragging", "z", "I", "opAction", "A", "p4", "screenWidth", "B", "Ljava/lang/String;", "lastMediaId", "C", "Landroid/view/View;", "showingCover", "Lcom/snaptube/premium/preview/audio/AudioPlayListFragment;", "D", "Lcom/snaptube/premium/preview/audio/AudioPlayListFragment;", "audioListFragment", "Lcom/snaptube/premium/preview/guide/PlaylistGuideFragment;", "E", "Lcom/snaptube/premium/preview/guide/PlaylistGuideFragment;", "guideFragment", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Lcom/snaptube/premium/views/NestedBottomSheetHost;", "kotlin.jvm.PlatformType", "F", "m4", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "behavior", "Lcom/snaptube/ui/anim/ViewAnimator;", "G", "Lcom/snaptube/ui/anim/ViewAnimator;", "nextAnimator", "H", "prevAnimator", "J", "totalDuration", "boundMusicService", "K", "q4", "shortScreen", "L", "secretMedia", "M", "playCompleted", "Lcom/snaptube/premium/helper/ForegroundTimeTrackHelper;", "N", "Lcom/snaptube/premium/helper/ForegroundTimeTrackHelper;", "timeTrackHelper", "O", "Lo/tu2;", "onDismissListener", "P", "triggerFromIntent", "Q", "Lo/it3;", "firstCoverLoadJob", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "R", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "seekBarChangeListener", "Landroid/content/ServiceConnection;", "S", "Landroid/content/ServiceConnection;", "musicServiceConn", "j4", "()Ljava/lang/String;", "argFrom", "k4", "argTriggerTag", "T", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nAudioPreviewFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudioPreviewFragment.kt\ncom/snaptube/premium/preview/audio/AudioPreviewFragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 PreviewTracker.kt\ncom/snaptube/premium/preview/log/PreviewTrackerKt\n+ 6 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 7 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 8 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,927:1\n24#2:928\n84#3,6:929\n56#3,10:935\n329#4,4:945\n329#4,4:949\n262#4,2:972\n262#4,2:976\n262#4,2:986\n110#5:953\n99#5,13:954\n20#6:967\n22#6:971\n50#7:968\n55#7:970\n106#8:969\n1855#9,2:974\n30#10,8:978\n*S KotlinDebug\n*F\n+ 1 AudioPreviewFragment.kt\ncom/snaptube/premium/preview/audio/AudioPreviewFragment\n*L\n104#1:928\n108#1:929,6\n109#1:935,10\n338#1:945,4\n348#1:949,4\n699#1:972,2\n744#1:976,2\n763#1:986,2\n399#1:953\n399#1:954,13\n545#1:967\n545#1:971\n545#1:968\n545#1:970\n545#1:969\n722#1:974,2\n757#1:978,8\n*E\n"})
/* loaded from: classes4.dex */
public final class AudioPreviewFragment extends PopupFragment implements eg3 {
    public static final a T = new a(null);
    public final i14 A;
    public String B;
    public View C;
    public AudioPlayListFragment D;
    public PlaylistGuideFragment E;
    public final i14 F;
    public ViewAnimator G;
    public ViewAnimator H;
    public long I;
    public boolean J;
    public final i14 K;
    public boolean L;
    public boolean M;
    public ForegroundTimeTrackHelper N;
    public tu2 O;
    public boolean P;
    public it3 Q;
    public final SeekBar.OnSeekBarChangeListener R;
    public final ServiceConnection S;
    public final i14 q = kotlin.b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.preview.audio.AudioPreviewFragment$special$$inlined$viewBinding$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final rq2 invoke() {
            Object invoke = rq2.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
            if (invoke != null) {
                return (rq2) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.snaptube.premium.databinding.FragmentAudioPreviewBinding");
        }
    });
    public final i14 r = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.preview.audio.AudioPreviewFragment$audioPreviewAdController$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final AudioPreviewAdController invoke() {
            return new AudioPreviewAdController(AudioPreviewFragment.this.getArguments());
        }
    });
    public final i14 s = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(LocalPlaybackViewModel.class), new tu2() { // from class: com.snaptube.premium.preview.audio.AudioPreviewFragment$special$$inlined$activityViewModels$default$1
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
    }, new tu2() { // from class: com.snaptube.premium.preview.audio.AudioPreviewFragment$special$$inlined$activityViewModels$default$2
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
    public final i14 t;
    public yb3 u;
    public Drawable v;
    public Drawable w;
    public Drawable x;
    public boolean y;
    public int z;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(FragmentManager fragmentManager, Bundle bundle, String str, tu2 tu2Var) {
            cr3.f(fragmentManager, "fm");
            AudioPreviewFragment audioPreviewFragment = new AudioPreviewFragment();
            if (bundle != null) {
                audioPreviewFragment.setArguments(bundle);
            }
            audioPreviewFragment.O = tu2Var;
            audioPreviewFragment.show(fragmentManager, str);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends y91 {
        public b() {
        }

        @Override // o.ax7
        /* renamed from: a */
        public void i(Drawable drawable, d88 d88Var) {
            cr3.f(drawable, "resource");
            AudioPreviewFragment.this.n4().g.setBackground(drawable);
            AudioPreviewFragment.this.x = drawable;
        }

        @Override // o.ax7
        public void p(Drawable drawable) {
            AudioPreviewFragment.this.x = null;
        }

        @Override // o.y91, o.ax7
        public void s(Drawable drawable) {
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends BottomSheetBehavior.g {
        public final /* synthetic */ rq2 a;
        public final /* synthetic */ AudioPreviewFragment b;

        public c(rq2 rq2Var, AudioPreviewFragment audioPreviewFragment) {
            this.a = rq2Var;
            this.b = audioPreviewFragment;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void a(View view, float f) {
            cr3.f(view, "bottomSheet");
            float f2 = 1 - (f * 0.1f);
            this.b.n4().m.setScaleX(f2);
            this.b.n4().m.setScaleY(f2);
            this.b.n4().l.setScaleX(f2);
            this.b.n4().l.setScaleY(f2);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void b(View view, int i) {
            boolean z;
            String str;
            cr3.f(view, "bottomSheet");
            SeekBar seekBar = this.a.z;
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
                    str = "music_detail_playlist_fold";
                }
            } else {
                str = "music_detail_playlist_unfold";
            }
            if (str != null) {
                PreviewTracker.b.a(str).e(this.b.o4().Z()).i();
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class d implements ScrollStateFrameLayout.a {
        public d() {
        }

        @Override // com.snaptube.premium.views.ScrollStateFrameLayout.a
        public void a() {
            AudioPreviewFragment.this.D4("slide_up");
        }
    }

    /* loaded from: classes4.dex */
    public static final class e implements ServiceConnection {
        public e() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder instanceof PlayerService.b) {
                AudioPreviewFragment.this.J = true;
                yb3 yb3Var = AudioPreviewFragment.this.u;
                if (yb3Var == null) {
                    cr3.w("playController");
                    yb3Var = null;
                }
                yb3Var.onServiceConnected(componentName, iBinder);
                return;
            }
            ProductionEnv.errorLog("LocalMediaPreviewActivity", "service is not instanceof PlayerService.LocalBinder!");
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            yb3 yb3Var = AudioPreviewFragment.this.u;
            if (yb3Var == null) {
                cr3.w("playController");
                yb3Var = null;
            }
            yb3Var.onServiceDisconnected(componentName);
            AudioPreviewFragment.this.J = false;
        }
    }

    /* loaded from: classes4.dex */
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

    /* loaded from: classes4.dex */
    public static final class g implements SeekBar.OnSeekBarChangeListener {
        public g() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            cr3.f(seekBar, "seekBar");
            AudioPreviewFragment.this.n4().F.setText(e08.i(i));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            cr3.f(seekBar, "seekBar");
            AudioPreviewFragment.this.y = true;
            PreviewTracker.b.a("click_audio_drag_progress_bar").e(AudioPreviewFragment.this.o4().Z()).g("music_detail").j("drag").i();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            cr3.f(seekBar, "seekBar");
            AudioPreviewFragment.this.y = false;
            if (!AudioPreviewFragment.this.M) {
                yb3 yb3Var = AudioPreviewFragment.this.u;
                if (yb3Var == null) {
                    cr3.w("playController");
                    yb3Var = null;
                }
                yb3Var.seekTo(seekBar.getProgress());
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class h extends y91 {
        public final /* synthetic */ ImageView d;
        public final /* synthetic */ AudioPreviewFragment e;
        public final /* synthetic */ String f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i, ImageView imageView, AudioPreviewFragment audioPreviewFragment, String str) {
            super(i, i);
            this.d = imageView;
            this.e = audioPreviewFragment;
            this.f = str;
        }

        @Override // o.ax7
        /* renamed from: a */
        public void i(Drawable drawable, d88 d88Var) {
            cr3.f(drawable, "resource");
            this.d.setImageDrawable(drawable);
        }

        @Override // o.ax7
        public void p(Drawable drawable) {
        }

        @Override // o.y91, o.ax7
        public void s(Drawable drawable) {
            if (!FragmentKt.d(this.e)) {
                return;
            }
            ti6 x = com.bumptech.glide.a.x(this.e);
            cr3.e(x, "with(this@AudioPreviewFragment)");
            Context requireContext = this.e.requireContext();
            cr3.e(requireContext, "requireContext()");
            ((hi6) sl4.l(x, requireContext, this.f, false).r0(new rj0())).H0(this.d);
        }
    }

    /* loaded from: classes4.dex */
    public static final class i extends y91 {
        public final /* synthetic */ tu2 e;

        public i(tu2 tu2Var) {
            this.e = tu2Var;
        }

        @Override // o.ax7
        /* renamed from: a */
        public void i(Drawable drawable, d88 d88Var) {
            cr3.f(drawable, "resource");
            AudioPreviewFragment.this.n4().g.setBackground(drawable);
            tu2 tu2Var = this.e;
            if (tu2Var != null) {
                tu2Var.invoke();
            }
        }

        @Override // o.ax7
        public void p(Drawable drawable) {
        }

        @Override // o.y91, o.ax7
        public void s(Drawable drawable) {
            AudioPreviewFragment.this.Z3();
        }
    }

    public AudioPreviewFragment() {
        final tu2 tu2Var = new tu2() { // from class: com.snaptube.premium.preview.audio.AudioPreviewFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.t = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(AudioPreviewViewModel.class), new tu2() { // from class: com.snaptube.premium.preview.audio.AudioPreviewFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final mt8 invoke() {
                mt8 viewModelStore = ((nt8) tu2.this.invoke()).getViewModelStore();
                cr3.e(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, new tu2() { // from class: com.snaptube.premium.preview.audio.AudioPreviewFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final n.b invoke() {
                Object invoke = tu2.this.invoke();
                d dVar = invoke instanceof d ? (d) invoke : null;
                n.b defaultViewModelProviderFactory = dVar != null ? dVar.getDefaultViewModelProviderFactory() : null;
                if (defaultViewModelProviderFactory == null) {
                    defaultViewModelProviderFactory = this.getDefaultViewModelProviderFactory();
                }
                cr3.e(defaultViewModelProviderFactory, "(ownerProducer() as? Has…tViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
        this.A = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.preview.audio.AudioPreviewFragment$screenWidth$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf(ib8.d(AudioPreviewFragment.this.requireContext()));
            }
        });
        this.F = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.preview.audio.AudioPreviewFragment$behavior$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final BottomSheetBehavior<NestedBottomSheetHost> invoke() {
                return BottomSheetBehavior.c0(AudioPreviewFragment.this.n4().w);
            }
        });
        this.K = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.preview.audio.AudioPreviewFragment$shortScreen$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(ib8.c(AudioPreviewFragment.this.requireContext()) <= pn2.a(750.0f));
            }
        });
        this.R = new g();
        this.S = new e();
    }

    public static final void A4(AudioPreviewFragment audioPreviewFragment, View view) {
        cr3.f(audioPreviewFragment, "this$0");
        audioPreviewFragment.D4("full_lyrics");
    }

    public static final void B4(AudioPreviewFragment audioPreviewFragment, View view) {
        cr3.f(audioPreviewFragment, "this$0");
        audioPreviewFragment.D4("slide_up");
    }

    public static /* synthetic */ void F4(AudioPreviewFragment audioPreviewFragment, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        audioPreviewFragment.E4(z);
    }

    public static /* synthetic */ void I4(AudioPreviewFragment audioPreviewFragment, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        audioPreviewFragment.H4(z);
    }

    public static final boolean J4(AudioPreviewFragment audioPreviewFragment, View view, int i2, KeyEvent keyEvent) {
        cr3.f(audioPreviewFragment, "this$0");
        BottomSheetBehavior m4 = audioPreviewFragment.m4();
        if (m4.g0() == 3 && m4.f0() < audioPreviewFragment.n4().w.getHeight()) {
            m4.A0(4);
            return true;
        }
        return false;
    }

    public static final void K4(AudioPreviewFragment audioPreviewFragment, DismissReason dismissReason) {
        String str;
        cr3.f(audioPreviewFragment, "this$0");
        tu2 tu2Var = audioPreviewFragment.O;
        if (tu2Var != null) {
            tu2Var.invoke();
        }
        PreviewTracker a2 = PreviewTracker.b.a("close_music_detail");
        yb3 yb3Var = audioPreviewFragment.u;
        Long l = null;
        if (yb3Var == null) {
            cr3.w("playController");
            yb3Var = null;
        }
        PreviewTracker e2 = a2.e((MediaMetadataCompat) yb3Var.getMetadata().f());
        if (dismissReason != null) {
            str = dismissReason.toTriggerTag();
        } else {
            str = null;
        }
        PreviewTracker j = e2.j(str);
        ForegroundTimeTrackHelper foregroundTimeTrackHelper = audioPreviewFragment.N;
        if (foregroundTimeTrackHelper != null) {
            l = Long.valueOf(foregroundTimeTrackHelper.a());
        }
        j.h(IntentUtil.DURATION, l).i();
    }

    public static final void M4(AudioPreviewFragment audioPreviewFragment, MediaMetadataCompat mediaMetadataCompat) {
        cr3.f(audioPreviewFragment, "this$0");
        PreviewTracker previewTracker = new PreviewTracker();
        String j4 = audioPreviewFragment.j4();
        if (j4 == null) {
            j4 = "backgroud";
        }
        bo6.K().h("/music_detail", previewTracker.c(j4).j(audioPreviewFragment.k4()).e(mediaMetadataCompat).d());
    }

    public static /* synthetic */ void U4(AudioPreviewFragment audioPreviewFragment, MediaMetadataCompat mediaMetadataCompat, ImageView imageView, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        audioPreviewFragment.S4(mediaMetadataCompat, imageView, z);
    }

    public static /* synthetic */ void V4(AudioPreviewFragment audioPreviewFragment, String str, String str2, ImageView imageView, boolean z, int i2, int i3, Object obj) {
        boolean z2;
        if ((i3 & 8) != 0) {
            z2 = false;
        } else {
            z2 = z;
        }
        if ((i3 & 16) != 0) {
            i2 = sl4.e();
        }
        audioPreviewFragment.T4(str, str2, imageView, z2, i2);
    }

    public static final void Y3(AudioPreviewFragment audioPreviewFragment, MediaMetadataCompat mediaMetadataCompat) {
        cr3.f(audioPreviewFragment, "this$0");
        cr3.f(mediaMetadataCompat, "$metadata");
        audioPreviewFragment.X4(mediaMetadataCompat);
    }

    public static /* synthetic */ void Z4(AudioPreviewFragment audioPreviewFragment, String str, String str2, tu2 tu2Var, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            tu2Var = null;
        }
        audioPreviewFragment.Y4(str, str2, tu2Var);
    }

    public static final void b4(AudioPreviewFragment audioPreviewFragment) {
        cr3.f(audioPreviewFragment, "this$0");
        audioPreviewFragment.C = audioPreviewFragment.n4().f;
    }

    public static final void c4(AudioPreviewFragment audioPreviewFragment) {
        cr3.f(audioPreviewFragment, "this$0");
        audioPreviewFragment.C = audioPreviewFragment.n4().n;
    }

    public static /* synthetic */ void h4(AudioPreviewFragment audioPreviewFragment, String str, String str2, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        audioPreviewFragment.g4(str, str2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BottomSheetBehavior m4() {
        return (BottomSheetBehavior) this.F.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LocalPlaybackViewModel o4() {
        return (LocalPlaybackViewModel) this.s.getValue();
    }

    public static final void w4(AudioPreviewFragment audioPreviewFragment, View view) {
        cr3.f(audioPreviewFragment, "this$0");
        audioPreviewFragment.D4("lyrics_title");
    }

    public static final void x4(AudioPreviewFragment audioPreviewFragment, View view) {
        cr3.f(audioPreviewFragment, "this$0");
        if (!audioPreviewFragment.l4().i()) {
            audioPreviewFragment.N2(DismissReason.CLOSE_BUTTON);
        }
    }

    public static final void y4(AudioPreviewFragment audioPreviewFragment, View view) {
        cr3.f(audioPreviewFragment, "this$0");
        audioPreviewFragment.G4();
    }

    public static final void z4(AudioPreviewFragment audioPreviewFragment, View view) {
        cr3.f(audioPreviewFragment, "this$0");
        audioPreviewFragment.G4();
    }

    public final void C4() {
        yb3 yb3Var = this.u;
        yb3 yb3Var2 = null;
        if (yb3Var == null) {
            cr3.w("playController");
            yb3Var = null;
        }
        yb3Var.getMetadata().i(getViewLifecycleOwner(), new f(new vu2() { // from class: com.snaptube.premium.preview.audio.AudioPreviewFragment$observePlayEvent$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((MediaMetadataCompat) obj);
                return dd8.a;
            }

            public final void invoke(@Nullable MediaMetadataCompat mediaMetadataCompat) {
                MediaDescriptionCompat t;
                String str;
                if (mediaMetadataCompat == null || (t = yl4.t(mediaMetadataCompat)) == null) {
                    return;
                }
                AudioPreviewFragment audioPreviewFragment = AudioPreviewFragment.this;
                audioPreviewFragment.L = yl4.q(mediaMetadataCompat);
                audioPreviewFragment.W4(mediaMetadataCompat);
                String d2 = yl4.d(mediaMetadataCompat);
                if (d2 != null) {
                    str = audioPreviewFragment.B;
                    if (cr3.a(d2, str)) {
                        return;
                    }
                }
                audioPreviewFragment.n4().G.setText(t.getTitle());
                audioPreviewFragment.e4();
                audioPreviewFragment.a4(mediaMetadataCompat);
                audioPreviewFragment.B = d2;
                LocalPlayGuideHelper.h.x(audioPreviewFragment.getActivity());
            }
        }));
        yb3 yb3Var3 = this.u;
        if (yb3Var3 == null) {
            cr3.w("playController");
        } else {
            yb3Var2 = yb3Var3;
        }
        yb3Var2.getPlaybackState().i(getViewLifecycleOwner(), new f(new vu2() { // from class: com.snaptube.premium.preview.audio.AudioPreviewFragment$observePlayEvent$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((PlaybackStateCompat) obj);
                return dd8.a;
            }

            public final void invoke(@Nullable PlaybackStateCompat playbackStateCompat) {
                if (playbackStateCompat != null) {
                    AudioPreviewFragment.this.b5(playbackStateCompat);
                }
            }
        }));
        g87 m0 = o4().m0();
        j24 viewLifecycleOwner = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
        FlowKt.c(m0, viewLifecycleOwner, null, new vu2() { // from class: com.snaptube.premium.preview.audio.AudioPreviewFragment$observePlayEvent$3
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((PlaybackStateCompat) obj);
                return dd8.a;
            }

            /* JADX WARN: Code restructure failed: missing block: B:25:0x00a2, code lost:
                r0 = r7.this$0.H;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void invoke(@org.jetbrains.annotations.NotNull android.support.v4.media.session.PlaybackStateCompat r8) {
                /*
                    Method dump skipped, instructions count: 326
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.preview.audio.AudioPreviewFragment$observePlayEvent$3.invoke(android.support.v4.media.session.PlaybackStateCompat):void");
            }
        }, 2, null);
        g87 f0 = o4().f0();
        j24 viewLifecycleOwner2 = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner2, "viewLifecycleOwner");
        FlowKt.c(f0, viewLifecycleOwner2, null, new vu2() { // from class: com.snaptube.premium.preview.audio.AudioPreviewFragment$observePlayEvent$4
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return dd8.a;
            }

            public final void invoke(boolean z) {
                int i2;
                int i3;
                i2 = AudioPreviewFragment.this.z;
                if (i2 == 2) {
                    AudioPreviewFragment.this.o4().E0(LocalPlaybackViewModel.From.AUDIO);
                    return;
                }
                i3 = AudioPreviewFragment.this.z;
                if (i3 == 1) {
                    AudioPreviewFragment.this.o4().D0(LocalPlaybackViewModel.From.AUDIO);
                }
            }
        }, 2, null);
        final g87 s0 = o4().s0();
        io2 io2Var = new io2() { // from class: com.snaptube.premium.preview.audio.AudioPreviewFragment$observePlayEvent$$inlined$filter$1

            /* renamed from: com.snaptube.premium.preview.audio.AudioPreviewFragment$observePlayEvent$$inlined$filter$1$2  reason: invalid class name */
            /* loaded from: classes4.dex */
            public static final class AnonymousClass2 implements jo2 {
                public final /* synthetic */ jo2 a;
                public final /* synthetic */ AudioPreviewFragment b;

                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @DebugMetadata(c = "com.snaptube.premium.preview.audio.AudioPreviewFragment$observePlayEvent$$inlined$filter$1$2", f = "AudioPreviewFragment.kt", i = {}, l = {Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "emit", n = {}, s = {})
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
                /* renamed from: com.snaptube.premium.preview.audio.AudioPreviewFragment$observePlayEvent$$inlined$filter$1$2$1  reason: invalid class name */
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

                public AnonymousClass2(jo2 jo2Var, AudioPreviewFragment audioPreviewFragment) {
                    this.a = jo2Var;
                    this.b = audioPreviewFragment;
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
                        boolean r0 = r6 instanceof com.snaptube.premium.preview.audio.AudioPreviewFragment$observePlayEvent$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.snaptube.premium.preview.audio.AudioPreviewFragment$observePlayEvent$$inlined$filter$1$2$1 r0 = (com.snaptube.premium.preview.audio.AudioPreviewFragment$observePlayEvent$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.snaptube.premium.preview.audio.AudioPreviewFragment$observePlayEvent$$inlined$filter$1$2$1 r0 = new com.snaptube.premium.preview.audio.AudioPreviewFragment$observePlayEvent$$inlined$filter$1$2$1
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
                        com.snaptube.premium.preview.audio.AudioPreviewFragment r2 = r4.b
                        boolean r2 = com.snaptube.premium.preview.audio.AudioPreviewFragment.A3(r2)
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
                    throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.preview.audio.AudioPreviewFragment$observePlayEvent$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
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
        j24 viewLifecycleOwner3 = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner3, "viewLifecycleOwner");
        FlowKt.c(io2Var, viewLifecycleOwner3, null, new vu2() { // from class: com.snaptube.premium.preview.audio.AudioPreviewFragment$observePlayEvent$6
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
                AudioPreviewFragment.this.W3(bVar);
            }
        }, 2, null);
    }

    public final void D4(String str) {
        Long l;
        PlayerGuideAdPos playerGuideAdPos = PlayerGuideAdPos.AD_POS_AUDIO_FULL_SCREEN_LYRIC;
        AudioPreviewViewModel r4 = r4();
        cr3.e(playerGuideAdPos, AdFbPostKey.AD_POS);
        String e0 = o4().e0();
        PlaybackStateCompat d0 = o4().d0();
        if (d0 != null) {
            l = Long.valueOf(d0.getPosition());
        } else {
            l = null;
        }
        if (!r4.C(playerGuideAdPos, e0, l)) {
            DynamicLyricFragment.a aVar = DynamicLyricFragment.y;
            FragmentManager childFragmentManager = getChildFragmentManager();
            cr3.e(childFragmentManager, "childFragmentManager");
            aVar.c(childFragmentManager, str);
        }
    }

    public final void E4(boolean z) {
        String str;
        this.P = z;
        this.z = 1;
        LocalPlaybackViewModel o4 = o4();
        if (z) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                str = arguments.getString("trigger_pos");
            } else {
                str = null;
            }
        } else {
            str = "click_page_next";
        }
        LocalPlaybackViewModel.P0(o4, str, null, 2, null);
        o4().D0(LocalPlaybackViewModel.From.AUDIO);
        DynamicLyricFragment.a aVar = DynamicLyricFragment.y;
        FragmentManager childFragmentManager = getChildFragmentManager();
        cr3.e(childFragmentManager, "childFragmentManager");
        aVar.a(childFragmentManager);
        h4(this, "click_next", null, z, 2, null);
    }

    public final void G4() {
        boolean z = this.M;
        yb3 yb3Var = this.u;
        yb3 yb3Var2 = null;
        if (yb3Var == null) {
            cr3.w("playController");
            yb3Var = null;
        }
        yb3Var.g();
        if (z && Math.abs(this.I - n4().z.getProgress()) / 1000 > 3) {
            yb3 yb3Var3 = this.u;
            if (yb3Var3 == null) {
                cr3.w("playController");
            } else {
                yb3Var2 = yb3Var3;
            }
            yb3Var2.seekTo(n4().z.getProgress());
        }
        if (o4().b0() == 3) {
            h4(this, "click_pause", "manual", false, 4, null);
        } else {
            h4(this, "click_play", null, false, 6, null);
        }
    }

    public final void H4(boolean z) {
        String str;
        this.P = z;
        this.z = 2;
        LocalPlaybackViewModel o4 = o4();
        if (z) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                str = arguments.getString("trigger_pos");
            } else {
                str = null;
            }
        } else {
            str = "click_page_previous";
        }
        LocalPlaybackViewModel.P0(o4, str, null, 2, null);
        o4().E0(LocalPlaybackViewModel.From.AUDIO);
        DynamicLyricFragment.a aVar = DynamicLyricFragment.y;
        FragmentManager childFragmentManager = getChildFragmentManager();
        cr3.e(childFragmentManager, "childFragmentManager");
        aVar.a(childFragmentManager);
        h4(this, "click_previous", null, z, 2, null);
    }

    public final void L4() {
        yb3 yb3Var = this.u;
        if (yb3Var == null) {
            cr3.w("playController");
            yb3Var = null;
        }
        p44.c(yb3Var.getMetadata(), this, new rd5() { // from class: o.mw
            @Override // o.rd5
            public final void onChanged(Object obj) {
                AudioPreviewFragment.M4(AudioPreviewFragment.this, (MediaMetadataCompat) obj);
            }
        });
    }

    @Override // com.snaptube.premium.views.PopupFragment
    public boolean M2() {
        return false;
    }

    public final void N4(float f2, View... viewArr) {
        j24 K2 = K2();
        if (K2 != null) {
            ViewAnimator.i((View[]) Arrays.copyOf(viewArr, viewArr.length)).o(f2).j(new AccelerateDecelerateInterpolator()).f(300L).d(K2).r();
        }
    }

    public final void O4(float f2) {
        SquareCardView squareCardView = n4().l;
        cr3.e(squareCardView, "binding.cvCoverBack");
        SquareCardView squareCardView2 = n4().m;
        cr3.e(squareCardView2, "binding.cvCoverFront");
        N4(f2, squareCardView, squareCardView2);
    }

    @Override // com.snaptube.premium.views.PopupFragment
    public FrameLayout.LayoutParams P2() {
        return new FrameLayout.LayoutParams(-1, -1);
    }

    public final void P4(LocalPlaybackViewModel.b bVar) {
        if (this.L) {
            return;
        }
        k24.a(this).f(new AudioPreviewFragment$showPlaylistGuide$1(this, bVar, null));
    }

    public final void Q4(boolean z, MediaMetadataCompat mediaMetadataCompat) {
        if (z) {
            if (!cr3.a(this.C, n4().n)) {
                n4().n.setImageDrawable(n4().f.getDrawable());
            }
            ImageView imageView = n4().f;
            cr3.e(imageView, "binding.backCover");
            U4(this, mediaMetadataCompat, imageView, false, 4, null);
            return;
        }
        if (!cr3.a(this.C, n4().f)) {
            n4().f.setImageDrawable(n4().n.getDrawable());
        }
        ImageView imageView2 = n4().n;
        cr3.e(imageView2, "binding.frontCover");
        U4(this, mediaMetadataCompat, imageView2, false, 4, null);
    }

    public final it3 R4() {
        it3 d2;
        j24 viewLifecycleOwner = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
        d2 = zd0.d(k24.a(viewLifecycleOwner), null, null, new AudioPreviewFragment$tryLoadFirstCover$1(this, null), 3, null);
        return d2;
    }

    public final void S4(MediaMetadataCompat mediaMetadataCompat, ImageView imageView, boolean z) {
        V4(this, yl4.h(mediaMetadataCompat), yl4.j(mediaMetadataCompat), imageView, z, 0, 16, null);
    }

    public final void T4(String str, String str2, ImageView imageView, boolean z, int i2) {
        if (!FragmentKt.d(this)) {
            return;
        }
        ti6 x = com.bumptech.glide.a.x(this);
        cr3.e(x, "with(this)");
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        ((hi6) sl4.j(x, requireContext, str, str2, false).r0(new rj0())).E0(new h(i2, imageView, this, str2));
        if (z) {
            Z4(this, str, str2, null, 4, null);
        }
    }

    public final void W3(LocalPlaybackViewModel.b bVar) {
        Long l;
        AudioPreviewViewModel r4 = r4();
        PlayerGuideAdPos playerGuideAdPos = PlayerGuideAdPos.AD_POS_MUSIC_DETAIL_CONTINUE_PLAY;
        cr3.e(playerGuideAdPos, "AD_POS_MUSIC_DETAIL_CONTINUE_PLAY");
        String e0 = o4().e0();
        PlaybackStateCompat d0 = o4().d0();
        if (d0 != null) {
            l = Long.valueOf(d0.getPosition());
        } else {
            l = null;
        }
        if (!r4.C(playerGuideAdPos, e0, l)) {
            P4(bVar);
        }
    }

    public final void W4(MediaMetadataCompat mediaMetadataCompat) {
        long j = mediaMetadataCompat.getLong(MediaMetadataCompat.METADATA_KEY_DURATION);
        n4().z.setMax((int) j);
        n4().C.setText(e08.i(j));
        this.I = j;
        String h2 = yl4.h(mediaMetadataCompat);
        if (h2 != null) {
            i4(h2);
        }
        yb3 yb3Var = this.u;
        if (yb3Var == null) {
            cr3.w("playController");
            yb3Var = null;
        }
        PlaybackStateCompat playbackStateCompat = (PlaybackStateCompat) yb3Var.getPlaybackState().f();
        if (playbackStateCompat != null) {
            b5(playbackStateCompat);
        }
    }

    public final void X3(final MediaMetadataCompat mediaMetadataCompat) {
        j24 K2 = K2();
        if (K2 != null) {
            ViewAnimator.i(n4().g).b(1.0f, 0.2f).f(150L).m(new ij() { // from class: o.kw
                @Override // o.ij
                public final void onStop() {
                    AudioPreviewFragment.Y3(AudioPreviewFragment.this, mediaMetadataCompat);
                }
            }).t(n4().g).b(0.2f, 1.0f).f(150L).d(K2).r();
        }
    }

    public final void X4(MediaMetadataCompat mediaMetadataCompat) {
        Z4(this, yl4.h(mediaMetadataCompat), yl4.j(mediaMetadataCompat), null, 4, null);
    }

    public final void Y4(String str, String str2, tu2 tu2Var) {
        if (!FragmentKt.d(this)) {
            return;
        }
        ti6 x = com.bumptech.glide.a.x(this);
        cr3.e(x, "with(this)");
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        ((hi6) sl4.k(x, requireContext, str, str2, false, 8, null).r0(new kb0(25, 10))).E0(new i(tu2Var));
    }

    public final void Z3() {
        if (this.x != null) {
            n4().g.setBackground(this.x);
        } else if (!FragmentKt.d(this)) {
        } else {
            ti6 x = com.bumptech.glide.a.x(this);
            Context requireContext = requireContext();
            cr3.e(requireContext, "requireContext()");
            ((hi6) x.t(sl4.b(requireContext)).r0(new kb0(25, 10))).E0(new b());
        }
    }

    public final void a4(MediaMetadataCompat mediaMetadataCompat) {
        int i2 = this.z;
        if (i2 != 0) {
            ViewAnimator viewAnimator = null;
            if (i2 != 1) {
                if (i2 == 2) {
                    Q4(false, mediaMetadataCompat);
                    j24 K2 = K2();
                    if (K2 != null) {
                        viewAnimator = ViewAnimator.i(n4().m).v(-p4(), 0.0f).c(n4().l).o(1.0f, 0.9f).f(300L).m(new ij() { // from class: o.ow
                            @Override // o.ij
                            public final void onStop() {
                                AudioPreviewFragment.c4(AudioPreviewFragment.this);
                            }
                        }).j(new AccelerateDecelerateInterpolator()).d(K2).r();
                    }
                    this.H = viewAnimator;
                    X3(mediaMetadataCompat);
                    return;
                }
                return;
            }
            Q4(true, mediaMetadataCompat);
            j24 K22 = K2();
            if (K22 != null) {
                viewAnimator = ViewAnimator.i(n4().m).v(0.0f, -p4()).c(n4().l).o(0.9f, 1.0f).f(300L).m(new ij() { // from class: o.nw
                    @Override // o.ij
                    public final void onStop() {
                        AudioPreviewFragment.b4(AudioPreviewFragment.this);
                    }
                }).j(new AccelerateDecelerateInterpolator()).d(K22).r();
            }
            this.G = viewAnimator;
            X3(mediaMetadataCompat);
            return;
        }
        ImageView imageView = n4().n;
        cr3.e(imageView, "binding.frontCover");
        S4(mediaMetadataCompat, imageView, true);
        this.C = n4().n;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a5(com.snaptube.premium.lyric.model.LyricsInfo r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.preview.audio.AudioPreviewFragment.a5(com.snaptube.premium.lyric.model.LyricsInfo, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void b5(PlaybackStateCompat playbackStateCompat) {
        int state = playbackStateCompat.getState();
        long position = playbackStateCompat.getPosition();
        ProductionEnv.d("AudioPreviewFragment", "updatePlaybackState: " + state + ", pos: " + position);
        int state2 = playbackStateCompat.getState();
        if (state2 == 2 || state2 == 3) {
            c5(playbackStateCompat.getPosition());
        }
    }

    public final void c5(long j) {
        if (!this.y) {
            n4().z.setProgress((int) j);
        }
    }

    public final int d4() {
        return requireView().getHeight() - ((int) n4().e.getY());
    }

    @Override // com.snaptube.premium.views.PopupFragment
    public void dismiss() {
        DynamicLyricFragment.a aVar = DynamicLyricFragment.y;
        FragmentManager childFragmentManager = getChildFragmentManager();
        cr3.e(childFragmentManager, "childFragmentManager");
        aVar.a(childFragmentManager);
        super.dismiss();
    }

    public final void e4() {
        it3 it3Var;
        it3 it3Var2 = this.Q;
        if (it3Var2 != null && it3Var2.isActive() && (it3Var = this.Q) != null) {
            it3.a.a(it3Var, null, 1, null);
        }
    }

    public final void f4() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.remove("from");
        }
    }

    public final void g4(String str, String str2, boolean z) {
        String str3;
        String str4;
        if (z) {
            str3 = j4();
        } else {
            str3 = "music_detail";
        }
        PreviewTracker previewTracker = new PreviewTracker();
        previewTracker.d().setEventName("Click");
        previewTracker.d().setAction(str);
        if (this.L) {
            str4 = "vault_music";
        } else {
            str4 = "myfiles_download";
        }
        previewTracker.g(str4);
        previewTracker.c(str3);
        yb3 yb3Var = this.u;
        if (yb3Var == null) {
            cr3.w("playController");
            yb3Var = null;
        }
        previewTracker.e((MediaMetadataCompat) yb3Var.getMetadata().f());
        previewTracker.h("trigger_tag", str2);
        previewTracker.i();
    }

    public final void i4(String str) {
        if (this.L) {
            t4(true);
            ConstraintLayout constraintLayout = n4().u;
            cr3.e(constraintLayout, "binding.lyricBox");
            constraintLayout.setVisibility(8);
            return;
        }
        mo2.J(mo2.M(mo2.u(mo2.M(r4().y(str), new AudioPreviewFragment$displayLyricsOrPlaylist$1(this, null))), new AudioPreviewFragment$displayLyricsOrPlaylist$2(this, null)), k24.a(this));
    }

    public final String j4() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString("from");
        }
        return null;
    }

    public final String k4() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString("extra_trigger_tag");
        }
        return null;
    }

    public final AudioPreviewAdController l4() {
        return (AudioPreviewAdController) this.r.getValue();
    }

    public final rq2 n4() {
        return (rq2) this.q.getValue();
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        PopupNestedContentLayout b2 = n4().b();
        cr3.e(b2, "binding.root");
        io7.f(b2, false, true, false, 5, null);
        getLifecycle().a(l4());
        yb3 j0 = o4().j0();
        if (j0 == null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        this.u = j0;
        this.v = androidx.core.content.res.a.f(getResources(), R.drawable.ic_pause_filled, null);
        this.w = androidx.core.content.res.a.f(getResources(), R.drawable.ic_play_filled, null);
        this.N = new ForegroundTimeTrackHelper(this);
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        PopupNestedContentLayout b2 = n4().b();
        cr3.e(b2, "binding.root");
        return b2;
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        MusicBarViewModel.a aVar = MusicBarViewModel.f;
        yb3 yb3Var = this.u;
        yb3 yb3Var2 = null;
        if (yb3Var == null) {
            cr3.w("playController");
            yb3Var = null;
        }
        MediaMetadataCompat mediaMetadataCompat = (MediaMetadataCompat) yb3Var.getMetadata().f();
        yb3 yb3Var3 = this.u;
        if (yb3Var3 == null) {
            cr3.w("playController");
        } else {
            yb3Var2 = yb3Var3;
        }
        aVar.d(mediaMetadataCompat, (PlaybackStateCompat) yb3Var2.getPlaybackState().f());
        aVar.f();
        super.onDestroyView();
    }

    @Override // o.eg3
    public void onNewIntent(Intent intent) {
        cr3.f(intent, "intent");
        o4().J0();
        s4();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        f4();
        super.onPause();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        L4();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        requireActivity().bindService(new Intent(requireActivity(), PlayerService.class), this.S, 1);
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onStop() {
        if (this.J) {
            requireActivity().unbindService(this.S);
            this.J = false;
        }
        super.onStop();
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Q2().setNeedFirstAttachAnimation(false);
        Q2().setFullScreenEnable(true);
        Q2().k();
        Q2().setBackpressListener(new View.OnKeyListener() { // from class: o.iw
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i2, KeyEvent keyEvent) {
                boolean J4;
                J4 = AudioPreviewFragment.J4(AudioPreviewFragment.this, view2, i2, keyEvent);
                return J4;
            }
        });
        C4();
        v4();
        u4();
        s4();
        l4().C(n4());
        n4().d.setRxFragment(this);
        U2(new CommonPopupView.g() { // from class: o.lw
            @Override // com.snaptube.premium.views.CommonPopupView.g
            public final void H0(DismissReason dismissReason) {
                AudioPreviewFragment.K4(AudioPreviewFragment.this, dismissReason);
            }
        });
        this.Q = R4();
    }

    public final int p4() {
        return ((Number) this.A.getValue()).intValue();
    }

    public final boolean q4() {
        return ((Boolean) this.K.getValue()).booleanValue();
    }

    public final AudioPreviewViewModel r4() {
        return (AudioPreviewViewModel) this.t.getValue();
    }

    public final void s4() {
        k24.a(this).f(new AudioPreviewFragment$handleArgs$1(this, null));
    }

    public final void t4(boolean z) {
        if (z) {
            NestedBottomSheetHost nestedBottomSheetHost = n4().w;
            cr3.e(nestedBottomSheetHost, "binding.nbsHost");
            nestedBottomSheetHost.setVisibility(0);
            if (this.D == null) {
                AudioPlayListFragment a2 = AudioPlayListFragment.f455o.a(this.L);
                a2.f3(new tu2() { // from class: com.snaptube.premium.preview.audio.AudioPreviewFragment$handlePlaylistVisible$fragment$1$1
                    {
                        super(0);
                    }

                    @Override // o.tu2
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m167invoke();
                        return dd8.a;
                    }

                    /* renamed from: invoke  reason: collision with other method in class */
                    public final void m167invoke() {
                        AudioPreviewFragment audioPreviewFragment = AudioPreviewFragment.this;
                        audioPreviewFragment.W3(audioPreviewFragment.o4().g0());
                    }
                });
                a2.d3(new tu2() { // from class: com.snaptube.premium.preview.audio.AudioPreviewFragment$handlePlaylistVisible$fragment$1$2
                    {
                        super(0);
                    }

                    @Override // o.tu2
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168invoke();
                        return dd8.a;
                    }

                    /* renamed from: invoke  reason: collision with other method in class */
                    public final void m168invoke() {
                        BottomSheetBehavior m4;
                        m4 = AudioPreviewFragment.this.m4();
                        m4.A0(4);
                    }
                });
                a2.e3(new vu2() { // from class: com.snaptube.premium.preview.audio.AudioPreviewFragment$handlePlaylistVisible$fragment$1$3
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke(((Number) obj).intValue());
                        return dd8.a;
                    }

                    public final void invoke(int i2) {
                        BottomSheetBehavior m4;
                        m4 = AudioPreviewFragment.this.m4();
                        DependBottomSheetBehavior dependBottomSheetBehavior = m4 instanceof DependBottomSheetBehavior ? (DependBottomSheetBehavior) m4 : null;
                        if (dependBottomSheetBehavior == null) {
                            return;
                        }
                        dependBottomSheetBehavior.Q0(i2);
                    }
                });
                FragmentManager childFragmentManager = getChildFragmentManager();
                cr3.e(childFragmentManager, "childFragmentManager");
                FragmentTransaction beginTransaction = childFragmentManager.beginTransaction();
                cr3.e(beginTransaction, "beginTransaction()");
                beginTransaction.add(n4().y.getId(), a2);
                beginTransaction.commitAllowingStateLoss();
                this.D = a2;
                return;
            }
            return;
        }
        NestedBottomSheetHost nestedBottomSheetHost2 = n4().w;
        cr3.e(nestedBottomSheetHost2, "binding.nbsHost");
        nestedBottomSheetHost2.setVisibility(8);
    }

    public final rq2 u4() {
        rq2 n4 = n4();
        ImageView imageView = n4.p;
        cr3.e(imageView, "ivNext");
        zs0.c(imageView, 0.0f, 1, null);
        ImageView imageView2 = n4.r;
        cr3.e(imageView2, "ivPrevious");
        zs0.c(imageView2, 0.0f, 1, null);
        FrameLayout frameLayout = n4.x;
        cr3.e(frameLayout, "playPauseBox");
        zs0.c(frameLayout, 0.0f, 1, null);
        ImageView imageView3 = n4.q;
        cr3.e(imageView3, "ivPlayPause");
        zs0.a(imageView3, 0.0f);
        m4().S(new c(n4, this));
        return n4;
    }

    public final rq2 v4() {
        rq2 n4 = n4();
        n4.z.setOnSeekBarChangeListener(this.R);
        FrameLayout frameLayout = n4.B;
        cr3.e(frameLayout, "toolbar");
        io7.f(frameLayout, true, false, true, 2, null);
        ImageView imageView = n4.p;
        cr3.e(imageView, "ivNext");
        ViewKt.n(imageView, new vu2() { // from class: com.snaptube.premium.preview.audio.AudioPreviewFragment$initView$1$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((View) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull View view) {
                cr3.f(view, "it");
                AudioPreviewFragment.F4(AudioPreviewFragment.this, false, 1, null);
            }
        });
        ImageView imageView2 = n4.r;
        cr3.e(imageView2, "ivPrevious");
        ViewKt.n(imageView2, new vu2() { // from class: com.snaptube.premium.preview.audio.AudioPreviewFragment$initView$1$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((View) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull View view) {
                cr3.f(view, "it");
                AudioPreviewFragment.I4(AudioPreviewFragment.this, false, 1, null);
            }
        });
        n4.x.setOnClickListener(new View.OnClickListener() { // from class: o.pw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AudioPreviewFragment.y4(AudioPreviewFragment.this, view);
            }
        });
        n4.q.setOnClickListener(new View.OnClickListener() { // from class: o.qw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AudioPreviewFragment.z4(AudioPreviewFragment.this, view);
            }
        });
        n4.t.setOnClickListener(new View.OnClickListener() { // from class: o.rw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AudioPreviewFragment.A4(AudioPreviewFragment.this, view);
            }
        });
        n4.D.setOnClickListener(new View.OnClickListener() { // from class: o.sw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AudioPreviewFragment.B4(AudioPreviewFragment.this, view);
            }
        });
        n4.E.setOnClickListener(new View.OnClickListener() { // from class: o.tw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AudioPreviewFragment.w4(AudioPreviewFragment.this, view);
            }
        });
        n4.B.setOnClickListener(new View.OnClickListener() { // from class: o.jw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AudioPreviewFragment.x4(AudioPreviewFragment.this, view);
            }
        });
        n4.A.setScrollListener(new d());
        ConstraintLayout constraintLayout = n4.u;
        cr3.e(constraintLayout, "lyricBox");
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (q4()) {
                marginLayoutParams.topMargin = pn2.a(16.0f);
                marginLayoutParams.bottomMargin = pn2.a(16.0f);
            } else {
                marginLayoutParams.topMargin = pn2.a(40.0f);
                marginLayoutParams.bottomMargin = pn2.a(24.0f);
            }
            constraintLayout.setLayoutParams(marginLayoutParams);
            SquareCardView squareCardView = n4.l;
            cr3.e(squareCardView, "cvCoverBack");
            ViewGroup.LayoutParams layoutParams2 = squareCardView.getLayoutParams();
            if (layoutParams2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.topMargin = ((p4() - marginLayoutParams2.width) / 2) + 48;
                squareCardView.setLayoutParams(marginLayoutParams2);
                return n4;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }
}
