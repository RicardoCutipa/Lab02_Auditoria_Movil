package com.snaptube.ads.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mopub.mraid.PlacementType;
import com.snaptube.ads.R$drawable;
import com.snaptube.ads.R$layout;
import com.snaptube.ads.SplashScreenWrapper;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads.feedback.callback.FeedbackLayoutDecorator;
import com.snaptube.ads.mraid.PlayableAdView;
import com.snaptube.ads.mraid.utils.CmnUtils;
import com.snaptube.ads.nativead.AdProgressRoundTextView;
import com.snaptube.ads.nativead.ClickReportHelper;
import com.snaptube.ads.view.AdPlayerContainer;
import com.snaptube.ads.view.AdPlayerView;
import com.snaptube.ads.view.SplashAdView;
import com.snaptube.base.ktx.AdFrequencyControlService;
import com.snaptube.base.view.AdxBannerContainer;
import com.snaptube.player_guide.strategy.model.AppRes;
import com.snaptube.premium.base.ui.R$color;
import com.snaptube.premium.base.ui.R$id;
import com.snaptube.premium.views.viewanimator.DestinationType;
import com.snaptube.ui.anim.DownloadFlyAnimation;
import com.snaptube.ui.anim.ViewAnimator;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel;
import net.pubnative.mediation.broadcast.MediationEventBus;
import net.pubnative.mediation.exception.AdPosRequestException;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.aa;
import o.ae;
import o.al3;
import o.ar3;
import o.bd3;
import o.bl5;
import o.bt0;
import o.cb;
import o.cr3;
import o.dc3;
import o.dd8;
import o.dl3;
import o.ev8;
import o.fb1;
import o.g6;
import o.gl3;
import o.hi6;
import o.i14;
import o.ig1;
import o.ir;
import o.j24;
import o.jg1;
import o.jk1;
import o.kb0;
import o.m32;
import o.m83;
import o.mv2;
import o.nf1;
import o.o1;
import o.o7;
import o.ob;
import o.oc;
import o.oh4;
import o.qb;
import o.qr7;
import o.rd5;
import o.tb;
import o.tc;
import o.ti6;
import o.tu2;
import o.u9;
import o.uo2;
import o.uv2;
import o.vb;
import o.vu0;
import o.vu2;
import o.vv7;
import o.w3;
import o.w52;
import o.ya3;
import o.z9;
import o.zc3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000Ô\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010%\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u0000 Â\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\nÃ\u0002Ä\u0002Å\u0002Æ\u0002Ç\u0002B\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fB\u001b\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000b\u0010\u000fB#\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u000b\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u000f\u0010\u0015\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u0016J\u000f\u0010\u001a\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u0016J\u0017\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001f\u0010\u0016J\u000f\u0010 \u001a\u00020\u0013H\u0002¢\u0006\u0004\b \u0010\u0016J\u000f\u0010!\u001a\u00020\u0013H\u0002¢\u0006\u0004\b!\u0010\u0016J\u0017\u0010#\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u001bH\u0002¢\u0006\u0004\b#\u0010\u001eJ\u000f\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0013H\u0002¢\u0006\u0004\b-\u0010\u0016J\u000f\u0010.\u001a\u00020\u0013H\u0002¢\u0006\u0004\b.\u0010\u0016J\u0017\u00100\u001a\u00020\u00132\u0006\u0010/\u001a\u00020$H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u00132\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0013H\u0002¢\u0006\u0004\b6\u0010\u0016J\u0017\u00109\u001a\u00020\u00132\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0013H\u0002¢\u0006\u0004\b;\u0010\u0016J\u000f\u0010<\u001a\u00020\u0013H\u0002¢\u0006\u0004\b<\u0010\u0016J\u0017\u0010?\u001a\u00020>2\u0006\u0010=\u001a\u000207H\u0002¢\u0006\u0004\b?\u0010@J'\u0010D\u001a\u00020\u00132\n\b\u0002\u0010A\u001a\u0004\u0018\u0001072\n\b\u0002\u0010C\u001a\u0004\u0018\u00010BH\u0002¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020>H\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0013H\u0002¢\u0006\u0004\bH\u0010\u0016J\u000f\u0010I\u001a\u00020\u0013H\u0002¢\u0006\u0004\bI\u0010\u0016J\u000f\u0010J\u001a\u00020\u0013H\u0002¢\u0006\u0004\bJ\u0010\u0016J\u000f\u0010K\u001a\u00020\u0013H\u0002¢\u0006\u0004\bK\u0010\u0016J\u0017\u0010N\u001a\u00020\u00132\u0006\u0010M\u001a\u00020LH\u0002¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0013H\u0002¢\u0006\u0004\bP\u0010\u0016J\u000f\u0010Q\u001a\u00020\u0013H\u0002¢\u0006\u0004\bQ\u0010\u0016J\u000f\u0010R\u001a\u00020\u0013H\u0002¢\u0006\u0004\bR\u0010\u0016J\u0017\u0010T\u001a\u00020\u00132\u0006\u0010S\u001a\u000207H\u0002¢\u0006\u0004\bT\u0010:J\u0017\u0010W\u001a\u00020\u00132\b\u0010V\u001a\u0004\u0018\u00010U¢\u0006\u0004\bW\u0010XJ\u0017\u0010[\u001a\u00020\u00132\u0006\u0010Z\u001a\u00020YH\u0016¢\u0006\u0004\b[\u0010\\J\u0017\u0010]\u001a\u00020\u00132\u0006\u0010Z\u001a\u00020YH\u0016¢\u0006\u0004\b]\u0010\\J\u000f\u0010^\u001a\u00020\u0013H\u0014¢\u0006\u0004\b^\u0010\u0016J\u000f\u0010_\u001a\u00020\u0013H\u0014¢\u0006\u0004\b_\u0010\u0016J!\u0010b\u001a\u00020\u00132\b\u0010=\u001a\u0004\u0018\u0001072\b\u0010a\u001a\u0004\u0018\u00010`¢\u0006\u0004\bb\u0010cJ\u0017\u0010e\u001a\u00020\u00132\b\u0010d\u001a\u0004\u0018\u00010$¢\u0006\u0004\be\u00101J\u0019\u0010h\u001a\u00020\u00132\b\u0010g\u001a\u0004\u0018\u00010fH\u0016¢\u0006\u0004\bh\u0010iJ\u0019\u0010l\u001a\u00020>2\b\u0010k\u001a\u0004\u0018\u00010jH\u0016¢\u0006\u0004\bl\u0010mJ\u0019\u0010o\u001a\u00020\u00132\b\u0010n\u001a\u0004\u0018\u00010fH\u0016¢\u0006\u0004\bo\u0010iJ\u001d\u0010r\u001a\u00020\u00132\u0006\u0010p\u001a\u0002072\u0006\u0010q\u001a\u00020>¢\u0006\u0004\br\u0010sJ\u0017\u0010t\u001a\u00020\u00132\u0006\u0010=\u001a\u000207H\u0016¢\u0006\u0004\bt\u0010:J'\u0010w\u001a\u00020\u00132\u0006\u0010=\u001a\u0002072\u0006\u0010u\u001a\u0002072\u0006\u0010v\u001a\u000207H\u0016¢\u0006\u0004\bw\u0010xJ'\u0010y\u001a\u00020\u00132\u0006\u0010=\u001a\u0002072\u0006\u0010u\u001a\u0002072\u0006\u0010v\u001a\u000207H\u0016¢\u0006\u0004\by\u0010xJ\u000f\u0010z\u001a\u00020>H\u0016¢\u0006\u0004\bz\u0010GJ'\u0010{\u001a\u00020\u00132\u0006\u0010=\u001a\u0002072\u0006\u0010u\u001a\u0002072\u0006\u0010v\u001a\u000207H\u0016¢\u0006\u0004\b{\u0010xJ'\u0010|\u001a\u00020\u00132\u0006\u0010=\u001a\u0002072\u0006\u0010u\u001a\u0002072\u0006\u0010v\u001a\u000207H\u0016¢\u0006\u0004\b|\u0010xJ\u000f\u0010}\u001a\u00020>H\u0016¢\u0006\u0004\b}\u0010GJ\u0017\u0010~\u001a\u00020\u00132\u0006\u0010=\u001a\u000207H\u0016¢\u0006\u0004\b~\u0010:J\u001a\u0010\u0080\u0001\u001a\u00020\u00132\u0006\u0010\u007f\u001a\u00020\u0010H\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0019\u0010\u0082\u0001\u001a\u00020\u00132\u0006\u0010=\u001a\u000207H\u0016¢\u0006\u0005\b\u0082\u0001\u0010:J\u0019\u0010\u0083\u0001\u001a\u00020\u00132\u0006\u0010=\u001a\u000207H\u0016¢\u0006\u0005\b\u0083\u0001\u0010:J%\u0010\u0085\u0001\u001a\u00020\u00132\u0006\u0010=\u001a\u0002072\t\u0010z\u001a\u0005\u0018\u00010\u0084\u0001H\u0016¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001c\u0010\u0089\u0001\u001a\u00020>2\b\u0010\u0088\u0001\u001a\u00030\u0087\u0001H\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0018\u0010\u008c\u0001\u001a\u00020\u00132\u0007\u0010\u008b\u0001\u001a\u00020\u001b¢\u0006\u0005\b\u008c\u0001\u0010\u001eJ\u0018\u0010\u008e\u0001\u001a\u00020\u00132\u0007\u0010\u008d\u0001\u001a\u00020\u001b¢\u0006\u0005\b\u008e\u0001\u0010\u001eJ\u0018\u0010\u0090\u0001\u001a\u00020\u00132\u0007\u0010\u008f\u0001\u001a\u00020\u001b¢\u0006\u0005\b\u0090\u0001\u0010\u001eJ\u0019\u0010\u0092\u0001\u001a\u00020\u00132\u0007\u0010\u0091\u0001\u001a\u00020>¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0019\u0010\u0095\u0001\u001a\u00020\u00132\u0007\u0010\u0094\u0001\u001a\u00020>¢\u0006\u0006\b\u0095\u0001\u0010\u0093\u0001J\u0019\u0010\u0097\u0001\u001a\u00020\u00132\u0007\u0010\u0096\u0001\u001a\u00020>¢\u0006\u0006\b\u0097\u0001\u0010\u0093\u0001J\u0018\u0010\u0099\u0001\u001a\u00020\u00132\u0007\u0010\u0098\u0001\u001a\u00020\u001b¢\u0006\u0005\b\u0099\u0001\u0010\u001eJ\u0018\u0010\u009b\u0001\u001a\u00020\u00132\u0007\u0010\u009a\u0001\u001a\u00020\u001b¢\u0006\u0005\b\u009b\u0001\u0010\u001eJ\u0018\u0010\u009d\u0001\u001a\u00020\u00132\u0007\u0010\u009c\u0001\u001a\u00020\u001b¢\u0006\u0005\b\u009d\u0001\u0010\u001eJ\u0019\u0010\u009f\u0001\u001a\u00020\u00132\u0007\u0010\u009e\u0001\u001a\u00020\u0010¢\u0006\u0006\b\u009f\u0001\u0010\u0081\u0001J\u0019\u0010¡\u0001\u001a\u00020\u00132\u0007\u0010 \u0001\u001a\u00020>¢\u0006\u0006\b¡\u0001\u0010\u0093\u0001J\u0019\u0010£\u0001\u001a\u00020\u00132\u0007\u0010¢\u0001\u001a\u00020>¢\u0006\u0006\b£\u0001\u0010\u0093\u0001J\u001c\u0010¦\u0001\u001a\u00020\u00132\b\u0010¥\u0001\u001a\u00030¤\u0001H\u0016¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u0018\u0010©\u0001\u001a\u00020\u00132\u0007\u0010¨\u0001\u001a\u00020\u001b¢\u0006\u0005\b©\u0001\u0010\u001eJ\u001a\u0010¬\u0001\u001a\u00020\u00132\b\u0010«\u0001\u001a\u00030ª\u0001¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u0015\u0010®\u0001\u001a\u0005\u0018\u00010¤\u0001H\u0016¢\u0006\u0006\b®\u0001\u0010¯\u0001J\u0011\u0010°\u0001\u001a\u00020>H\u0016¢\u0006\u0005\b°\u0001\u0010GJ\u0012\u0010±\u0001\u001a\u000207H\u0016¢\u0006\u0006\b±\u0001\u0010²\u0001J\u0011\u0010³\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0005\b³\u0001\u0010\u0016J\u0011\u0010´\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0005\b´\u0001\u0010\u0016J\u0019\u0010¶\u0001\u001a\u00020\u00132\u0007\u0010µ\u0001\u001a\u00020\u0010¢\u0006\u0006\b¶\u0001\u0010\u0081\u0001J\u000f\u0010·\u0001\u001a\u00020\u0013¢\u0006\u0005\b·\u0001\u0010\u0016J\u000f\u0010¸\u0001\u001a\u00020\u0013¢\u0006\u0005\b¸\u0001\u0010\u0016J&\u0010»\u0001\u001a\u00020\u00132\u0014\u0010º\u0001\u001a\u000f\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u00040¹\u0001¢\u0006\u0006\b»\u0001\u0010¼\u0001J&\u0010½\u0001\u001a\u00020\u00132\u0014\u0010º\u0001\u001a\u000f\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u00040¹\u0001¢\u0006\u0006\b½\u0001\u0010¼\u0001R\u0019\u0010À\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u0019\u0010Ã\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R\u0019\u0010\u008d\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010Â\u0001R\u0019\u0010\u008f\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Â\u0001R\u0019\u0010Ç\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Â\u0001R\u0019\u0010Ê\u0001\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R\u0019\u0010\u0098\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010Â\u0001R\u0019\u0010\u009a\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010Â\u0001R\u0019\u0010\u008b\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010Â\u0001R\u0019\u0010\u009c\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010Â\u0001R\u0019\u0010¨\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010Â\u0001R\u0019\u0010\u009e\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010Â\u0001R\u0019\u0010 \u0001\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010É\u0001R\u0019\u0010\u0096\u0001\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010É\u0001R\u0019\u0010¢\u0001\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010É\u0001R\u0019\u0010\u0091\u0001\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÔ\u0001\u0010É\u0001R\u0019\u0010×\u0001\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R\u001b\u0010Ú\u0001\u001a\u0005\u0018\u00010Ø\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001f\u0010Ù\u0001R\u0018\u0010Û\u0001\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0015\u0010É\u0001R\u0019\u0010V\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bJ\u0010Ü\u0001R\u001b\u0010¥\u0001\u001a\u0005\u0018\u00010¤\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b.\u0010Ý\u0001R-\u0010â\u0001\u001a\u0004\u0018\u00010`2\t\u0010Þ\u0001\u001a\u0004\u0018\u00010`8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\b-\u0010ß\u0001\u001a\u0006\bà\u0001\u0010á\u0001R\u0018\u0010ã\u0001\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b0\u0010É\u0001R\u001b\u0010æ\u0001\u001a\u0005\u0018\u00010ä\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\br\u0010å\u0001R\u001b\u0010é\u0001\u001a\u0005\u0018\u00010ç\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b<\u0010è\u0001R\u001a\u0010ë\u0001\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0019\u0010ê\u0001R\u001a\u0010ì\u0001\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0014\u0010ê\u0001R\u0017\u0010ï\u0001\u001a\u00030í\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bh\u0010î\u0001R\u001c\u0010ó\u0001\u001a\u0005\u0018\u00010ð\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0001\u0010ò\u0001R!\u0010ù\u0001\u001a\u00030ô\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bõ\u0001\u0010ö\u0001\u001a\u0006\b÷\u0001\u0010ø\u0001R \u0010ý\u0001\u001a\u00030ú\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bF\u0010ö\u0001\u001a\u0006\bû\u0001\u0010ü\u0001R\u0017\u0010\u0080\u0002\u001a\u00030þ\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b?\u0010ÿ\u0001R*\u0010\u0088\u0002\u001a\u00030\u0081\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0082\u0002\u0010\u0083\u0002\u001a\u0006\b\u0084\u0002\u0010\u0085\u0002\"\u0006\b\u0086\u0002\u0010\u0087\u0002R*\u0010\u0090\u0002\u001a\u00030\u0089\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008a\u0002\u0010\u008b\u0002\u001a\u0006\b\u008c\u0002\u0010\u008d\u0002\"\u0006\b\u008e\u0002\u0010\u008f\u0002R)\u0010\u0097\u0002\u001a\u00030\u0091\u00028\u0006@\u0006X\u0087.¢\u0006\u0017\n\u0005\b\u001a\u0010\u0092\u0002\u001a\u0006\b\u0093\u0002\u0010\u0094\u0002\"\u0006\b\u0095\u0002\u0010\u0096\u0002R)\u0010\u009e\u0002\u001a\u00030\u0098\u00028\u0006@\u0006X\u0087.¢\u0006\u0017\n\u0005\b\u001d\u0010\u0099\u0002\u001a\u0006\b\u009a\u0002\u0010\u009b\u0002\"\u0006\b\u009c\u0002\u0010\u009d\u0002R\u001b\u0010¡\u0002\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0002\u0010 \u0002R\u0019\u0010£\u0002\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0002\u0010Â\u0001R\u001b\u0010¦\u0002\u001a\u0005\u0018\u00010¤\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b9\u0010¥\u0002R!\u0010«\u0002\u001a\u00030§\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¨\u0002\u0010ö\u0001\u001a\u0006\b©\u0002\u0010ª\u0002R\u0018\u0010«\u0001\u001a\u00030¬\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0002\u0010®\u0002R\u0019\u0010±\u0002\u001a\u00020L8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0002\u0010°\u0002R \u0010³\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u000f\n\u0006\b½\u0001\u0010¿\u0001\u0012\u0005\b²\u0002\u0010\u0016R\u001b\u0010´\u0002\u001a\u00020>8\u0006¢\u0006\u000f\n\u0006\b¸\u0001\u0010É\u0001\u001a\u0005\b\u0082\u0002\u0010GR\u0017\u0010µ\u0002\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b»\u0001\u0010É\u0001R\u0016\u0010¶\u0002\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bK\u0010É\u0001R\u0016\u0010·\u0002\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b6\u0010É\u0001R\u0016\u0010¸\u0002\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b \u0010É\u0001R\u001b\u0010º\u0002\u001a\u00020>8\u0006¢\u0006\u000f\n\u0006\b¹\u0002\u0010É\u0001\u001a\u0005\bñ\u0001\u0010GR\u0017\u0010½\u0002\u001a\u00020\u00108BX\u0082\u0004¢\u0006\b\u001a\u0006\b»\u0002\u0010¼\u0002R\u0018\u0010¿\u0002\u001a\u0004\u0018\u00010$8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¾\u0002\u0010&R\u0016\u0010À\u0002\u001a\u00020>8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u008a\u0002\u0010GR\u0016\u0010Á\u0002\u001a\u00020>8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bõ\u0001\u0010G¨\u0006È\u0002"}, d2 = {"Lcom/snaptube/ads/view/SplashAdView;", "Landroidx/constraintlayout/motion/widget/MotionLayout;", "Landroid/os/Handler$Callback;", "Lo/aa;", "", "Lo/bd3;", "Lo/gl3$f;", "Lo/jg1;", "Lo/bt0;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lo/dd8;", "Y1", "Q1", "()V", "G2", "D2", "X1", "g2", "", PubnativeInsightCrashModel.ERROR_TIMEOUT, "h2", "(J)V", "P1", "t2", "M2", "countDownMillis", "N2", "Landroid/view/View;", "getCloseLayout", "()Landroid/view/View;", "Landroid/widget/ImageView;", "getCloseImageView", "()Landroid/widget/ImageView;", "Landroid/widget/TextView;", "getCountDownTextView", "()Landroid/widget/TextView;", "T1", "S1", "closeButton", "U1", "(Landroid/view/View;)V", "Landroid/view/ViewGroup;", "container", "P2", "(Landroid/view/ViewGroup;)V", "s2", "", "from", "k2", "(Ljava/lang/String;)V", "A2", "W1", "placementId", "", "d2", "(Ljava/lang/String;)Z", "url", "Landroid/graphics/Bitmap;", "bitmap", "y2", "(Ljava/lang/String;Landroid/graphics/Bitmap;)V", "c2", "()Z", "x2", "C2", "R1", "r2", "Lcom/snaptube/ads/view/SplashAdView$State;", "newState", "J2", "(Lcom/snaptube/ads/view/SplashAdView$State;)V", "K2", "H2", "I2", "nodeName", "F2", "Lo/o1$b;", "callback", "setCallback", "(Lo/o1$b;)V", "Lo/j24;", "owner", "F", "(Lo/j24;)V", "M", "onAttachedToWindow", "onDetachedFromWindow", "Lnet/pubnative/mediation/request/model/PubnativeAdModel;", "adModel", "E2", "(Ljava/lang/String;Lnet/pubnative/mediation/request/model/PubnativeAdModel;)V", "v", "L2", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Z1", "(Landroid/view/View$OnClickListener;)V", "Landroid/view/MotionEvent;", "ev", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "l", "setOnClickListener", "message", "loadError", "V1", "(Ljava/lang/String;Z)V", "onAdRequest", "realPlacementId", MediationEventBus.PARAM_PROVIDER, "onAdNetworkRequest", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "onAdFill", "e", "onAdImpression", "onAdClick", "s", "onAdClose", "contentOrientation", "onAdResourceReady", "(I)V", "onAdSkip", "onAdRewarded", "", "onAdError", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "Landroid/os/Message;", "msg", "handleMessage", "(Landroid/os/Message;)Z", "splashMaxLoadTime", "setSplashMaxLoadTime", "showAdTimeout", "setShowAdTimeout", "pictureCountDown", "setPictureCountDown", "videoDurationShow", "setVideoDurationShow", "(Z)V", "ignore", "setShouldIgnoreShowAdTimeout", "autoCloseSplash", "setAutoCloseSplash", "minSplashDuration", "setMinSplashDuration", "minImpressionSecondsForReward", "setMinImpressionSecondsForReward", "loadTimeout", "setLoadTimeout", "renderTimeout", "setRenderTimeoutDuration", "enableRenderProgressView", "setEnableRenderProgressView", "ctaVisible", "setCtaVisible", "", "ctaViewIds", "setCtaViewIds", "([I)V", "waterFallLoadTimeout", "setWaterFallLoadTimeout", "Lo/al3;", "impressionSceneTracker", "setImpressionSceneTracker", "(Lo/al3;)V", "getCtaIds", "()[I", "t", "getPlacementAlias", "()Ljava/lang/String;", "onValidImpression", "onImpressionTimeout", "countDown", "setVideoCountDown", "B2", "p2", "", "extras", "q2", "(Ljava/util/Map;)V", "o2", "y1", "I", "coverRadius", "z1", "J", "countDownInMillis", "A1", "B1", "C1", "videoCountDown", "D1", "Z", "shouldIgnoreShowAdTimeout", "E1", "F1", "G1", "H1", "I1", "J1", "K1", "L1", "M1", "N1", "O1", "Ljava/lang/String;", "placementAlias", "Landroid/os/Handler;", "Landroid/os/Handler;", "handler", "didImpression", "Lo/o1$b;", "[I", "<set-?>", "Lnet/pubnative/mediation/request/model/PubnativeAdModel;", "getAdData", "()Lnet/pubnative/mediation/request/model/PubnativeAdModel;", "adData", "isDismiss", "Lo/ob;", "Lo/ob;", "mAdOnClickDelegate", "Lo/gl3;", "Lo/gl3;", "mImpressionTracker", "Ljava/lang/Long;", "impressionTime", "clickTime", "Lcom/snaptube/ui/anim/DownloadFlyAnimation;", "Lcom/snaptube/ui/anim/DownloadFlyAnimation;", "downloadFlyAnimation", "Lo/qr7;", "a2", "Lo/qr7;", "adCardRemoveSubscriber", "Lcom/snaptube/ads/feedback/callback/FeedbackLayoutDecorator;", "b2", "Lo/i14;", "getFeedbackLayoutDecorator", "()Lcom/snaptube/ads/feedback/callback/FeedbackLayoutDecorator;", "feedbackLayoutDecorator", "Lo/oc;", "getBinding", "()Lo/oc;", "binding", "Lcom/snaptube/ads/view/AdPlayerContainer$g;", "Lcom/snaptube/ads/view/AdPlayerContainer$g;", "mAdPlayerListener", "Lo/zc3;", "e2", "Lo/zc3;", "getNativeAdManager", "()Lo/zc3;", "setNativeAdManager", "(Lo/zc3;)V", "nativeAdManager", "Lo/o7;", "f2", "Lo/o7;", "getAdCache", "()Lo/o7;", "setAdCache", "(Lo/o7;)V", "adCache", "Lo/tb;", "Lo/tb;", "getAdRepositoryService", "()Lo/tb;", "setAdRepositoryService", "(Lo/tb;)V", "adRepositoryService", "Lo/ae;", "Lo/ae;", "getAdsDelegate", "()Lo/ae;", "setAdsDelegate", "(Lo/ae;)V", "adsDelegate", "i2", "Landroid/view/View;", "adActionLoadingLayout", "j2", "mVideoDuration", "Lcom/snaptube/ads/mraid/PlayableAdView;", "Lcom/snaptube/ads/mraid/PlayableAdView;", "mPlayableAdView", "Lcom/snaptube/ads/view/SplashRewardManager;", "l2", "getSplashRewardManager", "()Lcom/snaptube/ads/view/SplashRewardManager;", "splashRewardManager", "Lo/dl3;", "m2", "Lo/dl3;", "n2", "Lcom/snaptube/ads/view/SplashAdView$State;", RemoteConfigConstants$ResponseFieldKey.STATE, "getMSplashAdConfigType$annotations", "mSplashAdConfigType", "isShowActionLoadingView", "isRewardAdForm", "isInterstitialAdForm", "isShowVideoDuration", "isColdLaunchAd", "u2", "isAppOpenAdForm", "getSplashAdConfigType", "()I", "splashAdConfigType", "getCoverView", "coverView", "isVideoAd", "isCountDownFinish", "v2", "a", "b", com.snaptube.player_guide.c.a, "SplashAdConfigType", "State", "ads_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSplashAdView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SplashAdView.kt\ncom/snaptube/ads/view/SplashAdView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1477:1\n1#2:1478\n*E\n"})
/* loaded from: classes3.dex */
public final class SplashAdView extends MotionLayout implements Handler.Callback, aa, bd3, gl3.f, jg1, bt0 {
    public static final a v2 = new a(null);
    public static final int[] w2 = {R$drawable.bg_ad_splash_orange, R$drawable.bg_ad_splash_red, R$drawable.bg_ad_splash_blue, R$drawable.bg_ad_splash_green};
    public static final String x2 = w52.a("FBSplashAdView");
    public long A1;
    public long B1;
    public long C1;
    public boolean D1;
    public long E1;
    public long F1;
    public long G1;
    public long H1;
    public long I1;
    public long J1;
    public boolean K1;
    public boolean L1;
    public boolean M1;
    public boolean N1;
    public String O1;
    public Handler P1;
    public boolean Q1;
    public o1.b R1;
    public int[] S1;
    public PubnativeAdModel T1;
    public boolean U1;
    public ob V1;
    public gl3 W1;
    public Long X1;
    public Long Y1;
    public final DownloadFlyAnimation Z1;
    public qr7 a2;
    public final i14 b2;
    public final i14 c2;
    public final AdPlayerContainer.g d2;
    @Inject
    public zc3 e2;
    @Inject
    public o7 f2;
    @Inject
    public tb g2;
    @Inject
    public ae h2;
    public View i2;
    public long j2;
    public PlayableAdView k2;
    public final i14 l2;
    public final dl3 m2;
    public State n2;
    public int o2;
    public final boolean p2;
    public final boolean q2;
    public final boolean r2;
    public final boolean s2;
    public final boolean t2;
    public final boolean u2;
    public int y1;
    public long z1;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0005\b\u0087\u0002\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/snaptube/ads/view/SplashAdView$SplashAdConfigType;", "", "<init>", "()V", "Companion", "a", "ads_release"}, k = 1, mv = {1, 8, 0})
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    /* loaded from: classes3.dex */
    public @interface SplashAdConfigType {
        @NotNull
        public static final a Companion = a.a;
        public static final int HIDE_TIMER = 1;
        public static final int HIDE_TIMER_AND_DELAY_SHOW_SKIP = 3;
        public static final int SHOW_TIMER = 0;
        public static final int SHOW_TIMER_AND_DELAY_SHOW_SKIP = 2;

        /* loaded from: classes3.dex */
        public static final class a {
            public static final /* synthetic */ a a = new a();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/snaptube/ads/view/SplashAdView$State;", "", "(Ljava/lang/String;I)V", "SHOW_SPLASH", "WAIT_AD", "SHOW_AD", "SHOW_END_CARD", "ads_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public enum State {
        SHOW_SPLASH,
        WAIT_AD,
        SHOW_AD,
        SHOW_END_CARD
    }

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final void a(View view, List list) {
            if (!(view instanceof ViewGroup)) {
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() == 0) {
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                cr3.e(childAt, "child");
                list.add(childAt);
                a(childAt, list);
            }
        }

        public final void b(View view) {
            if (view == null) {
                return;
            }
            ArrayList<View> arrayList = new ArrayList();
            a(view, arrayList);
            for (View view2 : arrayList) {
                view2.setOnClickListener(null);
                view2.setClickable(false);
            }
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        void v0(SplashAdView splashAdView);
    }

    /* loaded from: classes3.dex */
    public final class c implements aa {
        public aa a;
        public final /* synthetic */ SplashAdView b;

        public c(SplashAdView splashAdView, aa aaVar) {
            cr3.f(aaVar, "adListener");
            this.b = splashAdView;
            this.a = aaVar;
        }

        @Override // o.aa
        public void onAdClick(String str, String str2, String str3) {
            cr3.f(str, "placementId");
            cr3.f(str2, "realPlacementId");
            cr3.f(str3, MediationEventBus.PARAM_PROVIDER);
            this.a.onAdClick(str, str2, str3);
        }

        @Override // o.aa
        public void onAdClose(String str) {
            cr3.f(str, "placementId");
            this.a.onAdClose(str);
        }

        @Override // o.aa
        public void onAdError(String str, Throwable th) {
            cr3.f(str, "placementId");
            cr3.f(th, "e");
            this.a.onAdError(str, th);
        }

        @Override // o.aa
        public void onAdFill(String str, String str2, String str3) {
            cr3.f(str, "placementId");
            cr3.f(str2, "realPlacementId");
            cr3.f(str3, MediationEventBus.PARAM_PROVIDER);
            this.b.k2("Playable onAdFill");
        }

        @Override // o.aa
        public /* synthetic */ void onAdImpression(String str, String str2, String str3, PubnativeAdModel pubnativeAdModel) {
            z9.a(this, str, str2, str3, pubnativeAdModel);
        }

        @Override // o.aa
        public void onAdNetworkRequest(String str, String str2, String str3) {
            cr3.f(str, "placementId");
            cr3.f(str2, "realPlacementId");
            cr3.f(str3, MediationEventBus.PARAM_PROVIDER);
            this.a.onAdNetworkRequest(str, str2, str3);
        }

        @Override // o.aa
        public void onAdRequest(String str) {
            cr3.f(str, "placementId");
            this.a.onAdRequest(str);
        }

        @Override // o.aa
        public /* synthetic */ void onAdResourceReady(int i) {
            z9.b(this, i);
        }

        @Override // o.aa
        public void onAdRewarded(String str) {
            cr3.f(str, "placementId");
            this.a.onAdRewarded(str);
        }

        @Override // o.aa
        public void onAdSkip(String str) {
            cr3.f(str, "placementId");
            this.a.onAdSkip(str);
        }

        @Override // o.aa
        public void onAdImpression(String str, String str2, String str3) {
            cr3.f(str, "placementId");
            cr3.f(str2, "realPlacementId");
            cr3.f(str3, MediationEventBus.PARAM_PROVIDER);
            ProductionEnv.debugLog(SplashAdView.x2, "onAdImpression showCloseLayout...");
            this.a.onAdImpression(str, str2, str3);
        }
    }

    /* loaded from: classes3.dex */
    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.SHOW_SPLASH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.WAIT_AD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State.SHOW_AD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[State.SHOW_END_CARD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    /* loaded from: classes3.dex */
    public static final class e implements AdPlayerContainer.g {
        public e() {
        }

        @Override // com.snaptube.ads.view.AdPlayerContainer.g
        public /* synthetic */ void a() {
            cb.c(this);
        }

        @Override // com.snaptube.ads.view.AdPlayerContainer.g
        public /* synthetic */ void b() {
            cb.f(this);
        }

        @Override // com.snaptube.ads.view.AdPlayerContainer.g
        public void c() {
            if (SplashAdView.this.U1) {
                SplashAdView.this.V1("onAdPlayerFinish", false);
            }
        }

        @Override // com.snaptube.ads.view.AdPlayerContainer.g
        public /* synthetic */ void d(float f) {
            cb.e(this, f);
        }

        @Override // com.snaptube.ads.view.AdPlayerContainer.g
        public /* synthetic */ void e(ExoPlaybackException exoPlaybackException) {
            cb.d(this, exoPlaybackException);
        }

        @Override // com.snaptube.ads.view.AdPlayerContainer.g
        public /* synthetic */ void f() {
            cb.a(this);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c7, code lost:
        if ((r1 != null ? r1.getAdForm() : null) == com.snaptube.ads_log_v2.AdForm.SPLASH) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SplashAdView(@org.jetbrains.annotations.NotNull android.content.Context r6) {
        /*
            Method dump skipped, instructions count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.ads.view.SplashAdView.<init>(android.content.Context):void");
    }

    public static final void O2(SplashAdView splashAdView, View view) {
        cr3.f(splashAdView, "this$0");
        ProductionEnv.d(x2, "closeButton. onClick...");
        splashAdView.L2(view);
    }

    private final void W1() {
        PubnativeAdModel pubnativeAdModel;
        String bannerUrl;
        View coverView;
        String str;
        List b2 = g6.b();
        if (b2.size() > 1 && (b2.get(b2.size() - 2) instanceof uo2)) {
            Activity activity = (Activity) b2.get(b2.size() - 2);
            cr3.d(activity, "null cannot be cast to non-null type com.snaptube.premium.views.viewanimator.FlyAnimViewProvider");
            View e1 = ((uo2) activity).e1(DestinationType.DOWNLOAD);
            if (e1 != null && (pubnativeAdModel = this.T1) != null && (bannerUrl = pubnativeAdModel.getBannerUrl()) != null && bannerUrl.length() > 0 && (coverView = getCoverView()) != null) {
                DownloadFlyAnimation downloadFlyAnimation = this.Z1;
                PubnativeAdModel pubnativeAdModel2 = this.T1;
                if (pubnativeAdModel2 != null) {
                    str = pubnativeAdModel2.getBannerUrl();
                } else {
                    str = null;
                }
                if (str == null) {
                    str = "";
                } else {
                    cr3.e(str, "adData?.bannerUrl ?: \"\"");
                }
                downloadFlyAnimation.n(activity, coverView, e1, str, null, 0.2f, null);
            }
        }
    }

    private final oc getBinding() {
        return (oc) this.c2.getValue();
    }

    private final ImageView getCloseImageView() {
        if (this.n2 == State.SHOW_END_CARD) {
            AppCompatImageView appCompatImageView = getBinding().m;
            cr3.e(appCompatImageView, "{\n    binding.endCardCloseIcon\n  }");
            return appCompatImageView;
        }
        AppCompatImageView appCompatImageView2 = getBinding().f;
        cr3.e(appCompatImageView2, "{\n    binding.closeIcon\n  }");
        return appCompatImageView2;
    }

    private final View getCloseLayout() {
        if (this.n2 == State.SHOW_END_CARD) {
            CloseReportLayout closeReportLayout = getBinding().n;
            cr3.e(closeReportLayout, "{\n    binding.endCardCloseLayout\n  }");
            return closeReportLayout;
        }
        CloseReportLayout closeReportLayout2 = getBinding().g;
        cr3.e(closeReportLayout2, "{\n    binding.closeLayout\n  }");
        return closeReportLayout2;
    }

    private final TextView getCountDownTextView() {
        if (this.n2 == State.SHOW_END_CARD) {
            TextView textView = getBinding().j;
            cr3.e(textView, "{\n    binding.endCardAutoCloseTimer\n  }");
            return textView;
        }
        TextView textView2 = getBinding().c;
        cr3.e(textView2, "{\n    binding.autoCloseTimer\n  }");
        return textView2;
    }

    private final View getCoverView() {
        if (f2()) {
            return findViewById(R$id.nativeAdPlayerContainer);
        }
        return getBinding().x;
    }

    private final FeedbackLayoutDecorator getFeedbackLayoutDecorator() {
        return (FeedbackLayoutDecorator) this.b2.getValue();
    }

    private static /* synthetic */ void getMSplashAdConfigType$annotations() {
    }

    private final int getSplashAdConfigType() {
        int splashAdConfig = GlobalConfig.getSplashAdConfig();
        if (splashAdConfig < 0 || splashAdConfig > 3) {
            return 0;
        }
        return splashAdConfig;
    }

    private final SplashRewardManager getSplashRewardManager() {
        return (SplashRewardManager) this.l2.getValue();
    }

    public static final void i2(SplashAdView splashAdView, Throwable th) {
        String str;
        cr3.f(splashAdView, "this$0");
        if (th != null) {
            str = th.getMessage();
        } else {
            str = null;
        }
        splashAdView.V1("onAdError=" + str, true);
    }

    public static final void j2(SplashAdView splashAdView) {
        cr3.f(splashAdView, "this$0");
        splashAdView.V1("onAdImpression", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k2(String str) {
        String str2 = x2;
        ProductionEnv.d(str2, "onAdLoaded...start to show ad");
        this.m2.b(this.T1);
        dl3 dl3Var = this.m2;
        dl3Var.f("onAdLoaded=" + str);
        F2("ad_splash_ad_load_success");
        Handler handler = this.P1;
        if (handler != null) {
            ProductionEnv.d(str2, "onAdLoaded: send ad loaded msg");
            handler.sendEmptyMessage(2);
        }
        X1();
        ev8.b(this);
    }

    public static final void l2(SplashAdView splashAdView, String str) {
        cr3.f(splashAdView, "this$0");
        PubnativeAdModel pubnativeAdModel = splashAdView.T1;
        if (pubnativeAdModel != null) {
            pubnativeAdModel.putExtras("cover_render_state", str);
        }
    }

    public static final void m2(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void n2(SplashAdView splashAdView) {
        cr3.f(splashAdView, "this$0");
        splashAdView.getNativeAdManager().d(splashAdView);
    }

    public static final void u2(View view) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
        if (r0.hasEndCard() == true) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void v2(com.snaptube.ads.view.SplashAdView r4, android.graphics.Bitmap r5) {
        /*
            java.lang.String r0 = "this$0"
            o.cr3.f(r4, r0)
            boolean r0 = r4.c2()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L20
            net.pubnative.mediation.request.model.PubnativeAdModel r0 = r4.T1
            boolean r3 = r0 instanceof o.m32
            if (r3 == 0) goto L16
            o.m32 r0 = (o.m32) r0
            goto L17
        L16:
            r0 = r2
        L17:
            if (r0 == 0) goto L20
            boolean r0 = r0.hasEndCard()
            if (r0 != r1) goto L20
            goto L21
        L20:
            r5 = r2
        L21:
            z2(r4, r2, r5, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.ads.view.SplashAdView.v2(com.snaptube.ads.view.SplashAdView, android.graphics.Bitmap):void");
    }

    public static final void w2(SplashAdView splashAdView) {
        cr3.f(splashAdView, "this$0");
        CloseReportLayout closeReportLayout = splashAdView.getBinding().g;
        cr3.e(closeReportLayout, "binding.closeLayout");
        splashAdView.U1(closeReportLayout);
    }

    public static /* synthetic */ void z2(SplashAdView splashAdView, String str, Bitmap bitmap, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            bitmap = null;
        }
        splashAdView.y2(str, bitmap);
    }

    public final void A2() {
        this.m2.c();
        this.m2.b(this.T1);
        this.m2.f("onAdImpression");
        this.m2.a();
    }

    public final void B2() {
        X1();
        getBinding().w.setClickable(true);
    }

    public final void C2() {
        Random random = new Random(System.currentTimeMillis());
        AppCompatImageView appCompatImageView = getBinding().B;
        int[] iArr = w2;
        appCompatImageView.setImageResource(iArr[random.nextInt(iArr.length)]);
    }

    public final void D2() {
        View view = this.i2;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public final void E2(String str, PubnativeAdModel pubnativeAdModel) {
        if (str == null) {
            str = "";
        }
        this.O1 = str;
        this.m2.f("showAd");
        Looper myLooper = Looper.myLooper();
        if (myLooper == null) {
            myLooper = Looper.getMainLooper();
        }
        this.P1 = new Handler(myLooper, this);
        G2();
        J2(State.SHOW_SPLASH);
        getNativeAdManager().i(this);
        if (pubnativeAdModel == null) {
            g2();
            return;
        }
        this.T1 = pubnativeAdModel;
        k2("showAd");
    }

    @Override // o.jg1
    public void F(j24 j24Var) {
        cr3.f(j24Var, "owner");
        ig1.c(this, j24Var);
        Handler handler = this.P1;
        if (handler != null) {
            handler.removeMessages(1);
        }
    }

    public final void F2(String str) {
        if (!this.t2) {
            return;
        }
        ((dc3) oh4.b("ILoggerManager")).i(str);
    }

    public final void G2() {
        String str = x2;
        long j = this.G1;
        ProductionEnv.d(str, "startSplashMax " + j);
        if (this.G1 > 0) {
            Handler handler = this.P1;
            if (handler != null) {
                handler.removeMessages(3);
            }
            Handler handler2 = this.P1;
            if (handler2 != null) {
                handler2.sendEmptyMessageDelayed(3, this.G1);
            }
        }
    }

    public final void H2() {
        gl3 gl3Var = this.W1;
        if (gl3Var != null) {
            gl3Var.D();
        }
        PubnativeAdModel pubnativeAdModel = this.T1;
        if (pubnativeAdModel != null && !pubnativeAdModel.isThirdPartyAdModel()) {
            gl3 gl3Var2 = new gl3(this, this);
            this.W1 = gl3Var2;
            gl3Var2.C();
        }
    }

    public final void I2() {
        gl3 gl3Var = this.W1;
        if (gl3Var != null) {
            gl3Var.D();
        }
    }

    public final void J2(State state) {
        long j;
        m32 m32Var;
        long j2;
        String str = x2;
        State state2 = this.n2;
        long j3 = this.A1;
        long j4 = this.E1;
        ProductionEnv.d(str, "transState state = " + state2 + "showAdTimeout = " + j3 + " newState=" + state + ", minSplashDuration=" + j4);
        this.n2 = state;
        int i = d.a[state.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        PubnativeAdModel pubnativeAdModel = this.T1;
                        if (pubnativeAdModel instanceof m32) {
                            m32Var = (m32) pubnativeAdModel;
                        } else {
                            m32Var = null;
                        }
                        if (m32Var != null) {
                            j2 = m32Var.getCountDownMillis();
                        } else {
                            j2 = 0;
                        }
                        this.z1 = j2;
                        x2();
                        p1(com.snaptube.ads.R$id.end);
                    }
                } else {
                    o1.b bVar = this.R1;
                    if (bVar != null) {
                        bVar.j();
                    }
                    if (f2()) {
                        j = this.C1;
                    } else {
                        j = this.B1;
                    }
                    this.z1 = j;
                    t2();
                }
            } else {
                long j5 = this.H1 - this.E1;
                this.z1 = j5;
                h2(j5);
            }
        } else {
            this.z1 = this.E1;
        }
        K2();
    }

    public final void K2() {
        Handler handler = this.P1;
        if (handler != null) {
            handler.removeMessages(1);
        }
        Handler handler2 = this.P1;
        if (handler2 != null) {
            handler2.sendEmptyMessageDelayed(1, 100L);
        }
    }

    public final void L2(View view) {
        m32 m32Var;
        if (c2() && this.n2 == State.SHOW_AD) {
            PubnativeAdModel pubnativeAdModel = this.T1;
            if (pubnativeAdModel instanceof m32) {
                m32Var = (m32) pubnativeAdModel;
            } else {
                m32Var = null;
            }
            if (m32Var != null && m32Var.hasEndCard()) {
                J2(State.SHOW_END_CARD);
                return;
            }
        }
        PubnativeAdModel pubnativeAdModel2 = this.T1;
        if (pubnativeAdModel2 != null) {
            if (view instanceof CloseReportLayout) {
                pubnativeAdModel2.putExtras("is_trigger_expand_pos", Boolean.valueOf(true ^ ((CloseReportLayout) view).n0()));
            }
            pubnativeAdModel2.putExtras("is_load_more", Boolean.valueOf(this.p2));
            pubnativeAdModel2.putExtras("client_impression_time", this.X1);
            pubnativeAdModel2.putExtras("client_click_time", this.Y1);
            pubnativeAdModel2.invokeOnAdClose();
        }
        if (view == null) {
            V1("adClose", false);
        }
    }

    @Override // o.jg1
    public void M(j24 j24Var) {
        cr3.f(j24Var, "owner");
        ig1.d(this, j24Var);
        if (!b2()) {
            K2();
        }
        ev8.b(this);
    }

    public final void M2() {
        View findViewById = findViewById(R$id.nativeAdPlayerContainer);
        if (findViewById instanceof AdPlayerContainer) {
            ((AdPlayerContainer) findViewById).H0(false);
        }
    }

    public final void N2(long j) {
        View.OnClickListener onClickListener;
        int i;
        View closeLayout = getCloseLayout();
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i2 <= 0) {
            onClickListener = new View.OnClickListener() { // from class: o.hk7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SplashAdView.O2(SplashAdView.this, view);
                }
            };
        } else {
            onClickListener = null;
        }
        closeLayout.setOnClickListener(onClickListener);
        ImageView closeImageView = getCloseImageView();
        int i3 = 8;
        if (i2 <= 0) {
            i = 0;
        } else {
            i = 8;
        }
        closeImageView.setVisibility(i);
        TextView countDownTextView = getCountDownTextView();
        countDownTextView.setText(String.valueOf((int) Math.ceil(j / TimeUnit.SECONDS.toMillis(1L))));
        if (i2 > 0) {
            i3 = 0;
        }
        countDownTextView.setVisibility(i3);
    }

    public final void P1() {
        this.m2.f("addPlayableAdView");
        if (this.k2 == null) {
            View findViewById = findViewById(com.snaptube.ads.R$id.ad_splash_cover);
            getBinding().y.setVisibility(8);
            if (findViewById != null) {
                findViewById.setVisibility(8);
            }
            Context context = getContext();
            cr3.e(context, "context");
            PlayableAdView playableAdView = new PlayableAdView(context, this.O1, PlacementType.INTERSTITIAL);
            this.k2 = playableAdView;
            addView(playableAdView, 0, new ViewGroup.LayoutParams(-1, -1));
            PlayableAdView playableAdView2 = this.k2;
            if (playableAdView2 != null) {
                playableAdView2.setAdListener(new c(this, this));
            }
            getBinding().g.setVisibility(8);
        }
    }

    public final void P2(ViewGroup viewGroup) {
        AdxBannerContainer findAdxBanner = PubnativeAdModel.findAdxBanner(viewGroup);
        if (findAdxBanner != null) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (childAt != findAdxBanner) {
                    childAt.setVisibility(8);
                }
            }
            viewGroup.removeView(findAdxBanner);
            ConstraintLayout.b bVar = new ConstraintLayout.b(-1, -1);
            bVar.d = 0;
            bVar.g = 0;
            bVar.h = 0;
            bVar.k = 0;
            if (findAdxBanner.getId() == -1) {
                findAdxBanner.setId(com.snaptube.ads.R$id.adx_banner_container);
            }
            addView(findAdxBanner, bVar);
            findAdxBanner.asInterstitial();
            setBackgroundColor(ContextCompat.getColor(getContext(), R$color.transparent_black_40_percent));
            setOnClickListener(null);
        }
    }

    public final void Q1() {
        View coverView = getCoverView();
        if (coverView == null) {
            return;
        }
        this.i2 = LayoutInflater.from(getContext()).inflate(R$layout.ad_action_loading_layout, (ViewGroup) getBinding().y, false);
        getBinding().y.addView(this.i2, coverView.getLayoutParams());
        X1();
    }

    public final void R1() {
        getBinding().g.setBackgroundResource(R$drawable.bg_close_btn_white);
    }

    public final void S1() {
        ClickReportHelper clickReportHelper = ClickReportHelper.a;
        ClickReportHelper.a f2 = clickReportHelper.f();
        if (f2 != null && f2.a() == 0 && f2.b() == 0 && !f2.e() && !this.M1) {
            clickReportHelper.l(f2.h().i(100).i(100).m(true).a());
        }
    }

    public final void T1() {
        int i;
        PubnativeAdModel pubnativeAdModel = this.T1;
        if (pubnativeAdModel == null) {
            return;
        }
        AdProgressRoundTextView adProgressRoundTextView = getBinding().w;
        if (TextUtils.isEmpty(pubnativeAdModel.getCallToAction())) {
            i = 8;
        } else {
            i = 0;
        }
        adProgressRoundTextView.setVisibility(i);
    }

    public final void U1(View view) {
        view.setAlpha(0.0f);
        view.setVisibility(0);
        ViewAnimator.i(view).b(1.0f).f(200L).r();
    }

    public final void V1(String str, boolean z) {
        cr3.f(str, "message");
        String str2 = x2;
        ProductionEnv.d(str2, "dismiss() called with: " + z);
        SplashScreenWrapper splashScreenWrapper = SplashScreenWrapper.a;
        splashScreenWrapper.i(false, "SplashAdView dismiss " + str);
        Handler handler = this.P1;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.m2.e();
        this.m2.b(this.T1);
        this.m2.f(str);
        X1();
        PlayableAdView playableAdView = this.k2;
        if (playableAdView != null) {
            playableAdView.destroyAdView();
        }
        ev8.i(this);
        s2();
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this);
        }
        o1.b bVar = this.R1;
        if (bVar != null) {
            if (z) {
                bVar.a();
            } else {
                bVar.b(this.Q1);
            }
        }
    }

    public final void X1() {
        View view = this.i2;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final void Y1(Context context) {
        ((b) fb1.a(context.getApplicationContext())).v0(this);
        this.o2 = getSplashAdConfigType();
        Context context2 = getContext();
        cr3.e(context2, "getContext()");
        ob obVar = new ob(context2);
        this.V1 = obVar;
        obVar.g(true);
    }

    public void Z1(View.OnClickListener onClickListener) {
        if (onClickListener == null) {
            super.setOnClickListener(null);
        } else {
            super.setOnClickListener(this.V1);
        }
        ob obVar = this.V1;
        if (obVar != null) {
            obVar.f(onClickListener);
        }
    }

    public final boolean a2() {
        return this.u2;
    }

    public final boolean b2() {
        if (this.z1 <= 0) {
            return true;
        }
        return false;
    }

    public final boolean c2() {
        String iconUrl;
        String title;
        String description;
        PubnativeAdModel pubnativeAdModel = this.T1;
        if (pubnativeAdModel == null || (iconUrl = pubnativeAdModel.getIconUrl()) == null || iconUrl.length() == 0 || (title = pubnativeAdModel.getTitle()) == null || title.length() == 0 || (description = pubnativeAdModel.getDescription()) == null || description.length() == 0) {
            pubnativeAdModel = null;
        }
        if (pubnativeAdModel != null) {
            return true;
        }
        return false;
    }

    public final boolean d2(String str) {
        return tc.e(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null) {
            ClickReportHelper.a.k(motionEvent.getRawX(), motionEvent.getRawY());
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // o.bd3
    public boolean e() {
        return true;
    }

    public final boolean e2() {
        return this.p2;
    }

    public final boolean f2() {
        if (findViewById(R$id.nativeAdPlayerContainer) != null) {
            return true;
        }
        return false;
    }

    public final void g2() {
        this.m2.f("loadAd");
        F2("ad_splash_ad_load_start");
        if (getNativeAdManager().a(this.O1) && !cr3.a(AdsPos.INTERSTITIAL_LAUNCH.pos(), this.O1)) {
            ProductionEnv.d(x2, "new.loadAd() reuse");
            u9 a2 = getAdCache().a(this.O1);
            if (a2 != null && CmnUtils.INSTANCE.isPlayableAdModelValid(a2.c)) {
                P1();
                return;
            } else {
                h2(0L);
                return;
            }
        }
        ProductionEnv.d(x2, "new.loadAd() load ad");
        HashMap hashMap = new HashMap();
        hashMap.put("ad_load_timeout_millis", String.valueOf(this.H1));
        if (cr3.a(AdsPos.INTERSTITIAL_LAUNCH.pos(), this.O1)) {
            getAdRepositoryService().c(vb.e.a(this.O1).a("ad_request_scene", "splash"));
            getAdRepositoryService().a(this.O1, new tu2() { // from class: com.snaptube.ads.view.SplashAdView$loadAd$1
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m55invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m55invoke() {
                    String str;
                    SplashAdView splashAdView = SplashAdView.this;
                    str = splashAdView.O1;
                    splashAdView.onAdError(str, new AdPosRequestException("no_fill", 6));
                }
            });
            return;
        }
        getNativeAdManager().g(this.O1, hashMap, null, true);
    }

    @NotNull
    public final o7 getAdCache() {
        o7 o7Var = this.f2;
        if (o7Var != null) {
            return o7Var;
        }
        cr3.w("adCache");
        return null;
    }

    @Nullable
    public final PubnativeAdModel getAdData() {
        return this.T1;
    }

    @NotNull
    public final tb getAdRepositoryService() {
        tb tbVar = this.g2;
        if (tbVar != null) {
            return tbVar;
        }
        cr3.w("adRepositoryService");
        return null;
    }

    @NotNull
    public final ae getAdsDelegate() {
        ae aeVar = this.h2;
        if (aeVar != null) {
            return aeVar;
        }
        cr3.w("adsDelegate");
        return null;
    }

    @Override // o.bd3
    @Nullable
    public int[] getCtaIds() {
        return this.S1;
    }

    @NotNull
    public final zc3 getNativeAdManager() {
        zc3 zc3Var = this.e2;
        if (zc3Var != null) {
            return zc3Var;
        }
        cr3.w("nativeAdManager");
        return null;
    }

    @Override // o.bd3
    @NotNull
    public String getPlacementAlias() {
        return this.O1;
    }

    public final void h2(final long j) {
        dl3 dl3Var = this.m2;
        dl3Var.f("observeAd timeout=" + j);
        if ((getContext() instanceof j24) && !TextUtils.isEmpty(this.O1)) {
            Context context = getContext();
            cr3.d(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            j24 j24Var = (j24) context;
            long j2 = this.I1;
            if (j2 != -1) {
                j = j2;
            }
            getAdRepositoryService().b(vb.e.a(this.O1), j).i(j24Var, new f(new vu2() { // from class: com.snaptube.ads.view.SplashAdView$observeAd$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((PubnativeAdModel) obj);
                    return dd8.a;
                }

                public final void invoke(@Nullable PubnativeAdModel pubnativeAdModel) {
                    dl3 dl3Var2;
                    String str;
                    String str2;
                    dl3Var2 = SplashAdView.this.m2;
                    long j3 = j;
                    dl3Var2.f("observeAd null timeout=" + j3);
                    String str3 = SplashAdView.x2;
                    ProductionEnv.d(str3, "on adRepository call back " + pubnativeAdModel);
                    if (pubnativeAdModel != null) {
                        SplashAdView.this.T1 = pubnativeAdModel;
                        o7 adCache = SplashAdView.this.getAdCache();
                        str = SplashAdView.this.O1;
                        adCache.b(str, pubnativeAdModel);
                        SplashAdView.this.k2("observeAd");
                        return;
                    }
                    SplashAdView splashAdView = SplashAdView.this;
                    str2 = splashAdView.O1;
                    splashAdView.onAdError(str2, null);
                }
            }));
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        cr3.f(message, "msg");
        String str = x2;
        ProductionEnv.d(str, "handleMessage msg=" + message.what + ", state=" + this.n2);
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                V1("adMaxLoaded", false);
                return true;
            }
            ProductionEnv.d(str, "handleMessage: MSG_AD_LOADED");
            State state = this.n2;
            if (state == State.WAIT_AD || state == State.SHOW_SPLASH) {
                J2(State.SHOW_AD);
            }
            return true;
        }
        this.z1 -= 100;
        r2();
        return true;
    }

    public final void o2(Map map) {
        SnaptubeNativeAdModel snaptubeNativeAdModel;
        cr3.f(map, "extras");
        PubnativeAdModel pubnativeAdModel = this.T1;
        if (pubnativeAdModel instanceof SnaptubeNativeAdModel) {
            snaptubeNativeAdModel = (SnaptubeNativeAdModel) pubnativeAdModel;
        } else {
            snaptubeNativeAdModel = null;
        }
        if (snaptubeNativeAdModel != null) {
            snaptubeNativeAdModel.onLifecycleLeave(map);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b8, code lost:
        if (o.cr3.a("inside", r8.getGuideTask().h) != false) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c9  */
    @Override // o.aa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onAdClick(java.lang.String r6, java.lang.String r7, java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.ads.view.SplashAdView.onAdClick(java.lang.String, java.lang.String, java.lang.String):void");
    }

    @Override // o.aa
    public void onAdClose(String str) {
        cr3.f(str, "placementId");
        String str2 = x2;
        ProductionEnv.d(str2, "onAdClose..." + str);
        if (!TextUtils.equals(this.O1, str)) {
            return;
        }
        this.m2.c();
        V1("onAdClose", false);
    }

    @Override // o.aa
    public void onAdError(String str, final Throwable th) {
        cr3.f(str, "placementId");
        if (!TextUtils.equals(this.O1, str)) {
            return;
        }
        if (this.n2 == State.SHOW_AD && (th instanceof AdPosRequestException)) {
            AdPosRequestException adPosRequestException = (AdPosRequestException) th;
            if (TextUtils.equals(adPosRequestException.getMessage(), "no_fill") && adPosRequestException.getCode() == 6) {
                return;
            }
        }
        F2("ad_splash_ad_load_error");
        String str2 = x2;
        ProductionEnv.d(str2, "onAdError() called with: placementAlias = [" + str + "], e = [" + th + "]");
        post(new Runnable() { // from class: o.fk7
            @Override // java.lang.Runnable
            public final void run() {
                SplashAdView.i2(SplashAdView.this, th);
            }
        });
    }

    @Override // o.aa
    public void onAdFill(String str, String str2, String str3) {
        cr3.f(str, "placementId");
        cr3.f(str2, "realPlacementId");
        cr3.f(str3, MediationEventBus.PARAM_PROVIDER);
        if (!TextUtils.equals(this.O1, str)) {
            return;
        }
        String str4 = x2;
        String str5 = this.O1;
        ProductionEnv.d(str4, "placementId = " + str5);
        ProductionEnv.d(str4, "onAdFill() called with: placementAlias = [" + str + "]");
        u9 a2 = getAdCache().a(this.O1);
        if (a2 != null && CmnUtils.INSTANCE.isPlayableAdModelValid(a2.c)) {
            ProductionEnv.d(str4, "addView mPlayableAdView to splash ");
            P1();
            return;
        }
        k2("onAdFill");
    }

    @Override // o.aa
    public /* synthetic */ void onAdImpression(String str, String str2, String str3, PubnativeAdModel pubnativeAdModel) {
        z9.a(this, str, str2, str3, pubnativeAdModel);
    }

    @Override // o.aa
    public void onAdNetworkRequest(String str, String str2, String str3) {
        cr3.f(str, "placementId");
        cr3.f(str2, "realPlacementId");
        cr3.f(str3, MediationEventBus.PARAM_PROVIDER);
    }

    @Override // o.aa
    public void onAdRequest(String str) {
        cr3.f(str, "placementId");
        String str2 = x2;
        ProductionEnv.d(str2, "onAdRequest " + str);
    }

    @Override // o.aa
    public void onAdResourceReady(int i) {
        int i2;
        m32 m32Var;
        String str;
        AdPlayerContainer adPlayerContainer;
        ProductionEnv.d(x2, "onAdResourceReady = " + i);
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    i2 = -1;
                } else {
                    i2 = R$layout.ad_splash_horizontal_adx_video;
                    C2();
                    R1();
                    this.y1 = 8;
                    getBinding().z.setImageResource(com.snaptube.ui.library.R$drawable.snaptube_logo);
                }
            } else {
                i2 = R$layout.ad_splash_vertical_adx_video;
            }
        } else {
            i2 = R$layout.ad_splash_horizontal_content;
            C2();
            R1();
            this.y1 = 8;
        }
        if (i2 != -1) {
            View inflate = LayoutInflater.from(getContext()).inflate(i2, (ViewGroup) null);
            cr3.d(inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            androidx.constraintlayout.widget.a aVar = new androidx.constraintlayout.widget.a();
            aVar.p((ConstraintLayout) inflate);
            aVar.i(getBinding().u);
        }
        PubnativeAdModel pubnativeAdModel = this.T1;
        if (pubnativeAdModel != null && (!TextUtils.isEmpty(pubnativeAdModel.getAdVastUrl()) || !TextUtils.isEmpty(pubnativeAdModel.getVideoUrl()))) {
            this.z1 = this.C1;
            r2();
        }
        getBinding().y.setRadius(jk1.b(getContext(), this.y1));
        Q1();
        if (this.T1 != null) {
            setVisibility(0);
        }
        o1.b bVar = this.R1;
        if (bVar != null) {
            bVar.k();
        }
        if (f2()) {
            View findViewById = findViewById(R$id.nativeAdPlayerContainer);
            if (findViewById instanceof AdPlayerContainer) {
                adPlayerContainer = (AdPlayerContainer) findViewById;
            } else {
                adPlayerContainer = null;
            }
            if (adPlayerContainer != null) {
                adPlayerContainer.o0(new AdPlayerContainer.h() { // from class: o.ik7
                    @Override // com.snaptube.ads.view.AdPlayerContainer.h
                    public final void onStateChange(String str2) {
                        SplashAdView.l2(SplashAdView.this, str2);
                    }
                });
            }
        }
        if (c2()) {
            PubnativeAdModel pubnativeAdModel2 = this.T1;
            if (pubnativeAdModel2 instanceof m32) {
                m32Var = (m32) pubnativeAdModel2;
            } else {
                m32Var = null;
            }
            if (m32Var != null && m32Var.hasEndCard()) {
                PubnativeAdModel pubnativeAdModel3 = this.T1;
                if (pubnativeAdModel3 != null) {
                    str = pubnativeAdModel3.getBannerUrl();
                } else {
                    str = null;
                }
                z2(this, str, null, 2, null);
            }
        }
    }

    @Override // o.aa
    public void onAdRewarded(String str) {
        cr3.f(str, "placementId");
        String str2 = x2;
        ProductionEnv.d(str2, "onAdRewarded..." + str);
        o1.b bVar = this.R1;
        if (bVar != null) {
            bVar.c();
        }
    }

    @Override // o.aa
    public void onAdSkip(String str) {
        cr3.f(str, "placementId");
        String str2 = x2;
        ProductionEnv.d(str2, "onAdSkip..." + str);
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        j24 j24Var;
        Lifecycle lifecycle;
        super.onAttachedToWindow();
        SplashScreenWrapper.a.i(false, "SplashAdView:onAttachedToWindow");
        ProductionEnv.debugLog(x2, "onAttachedToWindow...");
        ((dc3) oh4.b("ILoggerManager")).a();
        rx.c c2 = RxBus.d().c(1052);
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.ads.view.SplashAdView$onAttachedToWindow$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull RxBus.d dVar) {
                boolean z;
                boolean z2;
                cr3.f(dVar, NotificationCompat.CATEGORY_EVENT);
                z = SplashAdView.this.q2;
                if (z) {
                    return;
                }
                z2 = SplashAdView.this.r2;
                if (z2 || dVar.a != 1052) {
                    return;
                }
                SplashAdView.this.V1("onAttachedToWindow", false);
            }
        };
        this.a2 = c2.r0(new w3() { // from class: o.ek7
            @Override // o.w3
            public final void call(Object obj) {
                SplashAdView.m2(vu2.this, obj);
            }
        });
        Context context = getContext();
        if (context instanceof j24) {
            j24Var = (j24) context;
        } else {
            j24Var = null;
        }
        if (j24Var != null && (lifecycle = j24Var.getLifecycle()) != null) {
            lifecycle.a(this);
        }
    }

    @Override // o.jg1
    public /* synthetic */ void onDestroy(j24 j24Var) {
        ig1.b(this, j24Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ProductionEnv.debugLog(x2, "onDetachedFromWindow...");
        Handler handler = this.P1;
        qr7 qr7Var = null;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.P1 = null;
        I2();
        View findViewById = findViewById(R$id.nativeAdPlayerContainer);
        if (findViewById instanceof AdPlayerContainer) {
            ((AdPlayerContainer) findViewById).w0(this.d2);
        }
        post(new Runnable() { // from class: o.ak7
            @Override // java.lang.Runnable
            public final void run() {
                SplashAdView.n2(SplashAdView.this);
            }
        });
        if (this.T1 != null && this.Q1) {
            getNativeAdManager().e(this.O1, this.T1);
        }
        qr7 qr7Var2 = this.a2;
        if (qr7Var2 != null) {
            if (!qr7Var2.isUnsubscribed()) {
                qr7Var = qr7Var2;
            }
            if (qr7Var != null) {
                qr7Var.unsubscribe();
            }
        }
        if (getContext() instanceof j24) {
            Context context = getContext();
            cr3.d(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            ((j24) context).getLifecycle().d(this);
        }
    }

    @Override // o.gl3.f
    public void onImpressionTimeout() {
        u9 a2 = getAdCache().a(this.O1);
        if (a2 != null) {
            a2.b();
        }
    }

    @Override // o.jg1
    public /* synthetic */ void onStart(j24 j24Var) {
        ig1.e(this, j24Var);
    }

    @Override // o.jg1
    public /* synthetic */ void onStop(j24 j24Var) {
        ig1.f(this, j24Var);
    }

    @Override // o.gl3.f
    public void onValidImpression() {
        ProductionEnv.debugLog(x2, "onValidImpression...");
        PubnativeAdModel pubnativeAdModel = this.T1;
        if (pubnativeAdModel != null) {
            pubnativeAdModel.invokeOnAdImpressionConfirmed();
        }
        u9 a2 = getAdCache().a(this.O1);
        if (a2 != null) {
            a2.a();
        }
    }

    public final void p2() {
        SnaptubeNativeAdModel snaptubeNativeAdModel;
        PubnativeAdModel pubnativeAdModel = this.T1;
        if (pubnativeAdModel instanceof SnaptubeNativeAdModel) {
            snaptubeNativeAdModel = (SnaptubeNativeAdModel) pubnativeAdModel;
        } else {
            snaptubeNativeAdModel = null;
        }
        if (snaptubeNativeAdModel != null) {
            snaptubeNativeAdModel.onLifecycleStart();
        }
    }

    public final void q2(Map map) {
        SnaptubeNativeAdModel snaptubeNativeAdModel;
        cr3.f(map, "extras");
        PubnativeAdModel pubnativeAdModel = this.T1;
        if (pubnativeAdModel instanceof SnaptubeNativeAdModel) {
            snaptubeNativeAdModel = (SnaptubeNativeAdModel) pubnativeAdModel;
        } else {
            snaptubeNativeAdModel = null;
        }
        if (snaptubeNativeAdModel != null) {
            snaptubeNativeAdModel.onLifecycleTrack(map);
        }
    }

    public final void r2() {
        String str = x2;
        State state = this.n2;
        long j = this.z1;
        ProductionEnv.d(str, "processTimer state=" + state + ", counter=" + j);
        int i = d.a[this.n2.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        M2();
                        N2(this.z1);
                    }
                } else {
                    boolean z = this.D1;
                    long j2 = this.z1;
                    boolean z2 = this.L1;
                    long j3 = this.A1;
                    long j4 = this.j2;
                    ProductionEnv.d(str, "shouldIgnoreShowAdTimeout=" + z + ",counter=" + j2 + ",autoCloseSplash=" + z2 + ",showAdTimeout=" + j3 + ",mVideoDuration=" + j4);
                    if (b2() && this.L1 && (this.A1 > 0 || this.j2 > 0)) {
                        this.U1 = true;
                    }
                    if (!f2() && this.B1 <= 0) {
                        if (this.U1) {
                            V1("processTimerShowAd", false);
                            return;
                        }
                        return;
                    }
                    N2(this.z1);
                }
            } else if (b2()) {
                V1("processTimerWaitAd", false);
                return;
            }
        } else if (b2()) {
            boolean a2 = getNativeAdManager().a(this.O1);
            ProductionEnv.d(str, "processTimer SHOW_SPLASH 2 SHOW_AD : " + a2);
            if (!getNativeAdManager().a(this.O1) && this.T1 == null) {
                J2(State.WAIT_AD);
                return;
            }
            PlayableAdView playableAdView = this.k2;
            if (playableAdView != null) {
                if (playableAdView != null && playableAdView.isSourceReady()) {
                    J2(State.SHOW_AD);
                    return;
                } else {
                    J2(State.WAIT_AD);
                    return;
                }
            }
            J2(State.SHOW_AD);
            return;
        }
        State state2 = this.n2;
        if (((state2 != State.SHOW_AD && state2 != State.SHOW_END_CARD) || !b2()) && !b2()) {
            K2();
        }
    }

    @Override // o.bt0
    public boolean s() {
        String str;
        String str2;
        PubnativeAdModel pubnativeAdModel = this.T1;
        if (!(pubnativeAdModel instanceof ir)) {
            return false;
        }
        cr3.d(pubnativeAdModel, "null cannot be cast to non-null type com.snaptube.ads.AppResourceAccessible");
        AppRes appRes = ((ir) pubnativeAdModel).getAppRes();
        if (appRes == null || appRes.getGuideTask() == null) {
            return false;
        }
        if (appRes.getBaseInfo() != null) {
            str = appRes.getBaseInfo().a;
        } else {
            str = "";
        }
        if (!cr3.a("apk", appRes.getGuideTask().a) || bl5.e(getContext(), str)) {
            return false;
        }
        List b2 = g6.b();
        if (b2.size() <= 1 || !(b2.get(b2.size() - 2) instanceof uo2)) {
            return false;
        }
        Activity activity = (Activity) b2.get(b2.size() - 2);
        cr3.d(activity, "null cannot be cast to non-null type com.snaptube.premium.views.viewanimator.FlyAnimViewProvider");
        if (((uo2) activity).e1(DestinationType.DOWNLOAD) == null) {
            return false;
        }
        PubnativeAdModel pubnativeAdModel2 = this.T1;
        if (pubnativeAdModel2 != null) {
            str2 = pubnativeAdModel2.getBannerUrl();
        } else {
            str2 = null;
        }
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        return true;
    }

    public final void s2() {
        AdxBannerContainer findAdxBanner = PubnativeAdModel.findAdxBanner(this);
        if (findAdxBanner != null) {
            findAdxBanner.destroy();
        }
    }

    public final void setAdCache(@NotNull o7 o7Var) {
        cr3.f(o7Var, "<set-?>");
        this.f2 = o7Var;
    }

    public final void setAdRepositoryService(@NotNull tb tbVar) {
        cr3.f(tbVar, "<set-?>");
        this.g2 = tbVar;
    }

    public final void setAdsDelegate(@NotNull ae aeVar) {
        cr3.f(aeVar, "<set-?>");
        this.h2 = aeVar;
    }

    public final void setAutoCloseSplash(boolean z) {
        this.L1 = z;
    }

    public final void setCallback(@Nullable o1.b bVar) {
        this.R1 = bVar;
    }

    public void setCtaViewIds(@NotNull int[] iArr) {
        cr3.f(iArr, "ctaViewIds");
        this.S1 = iArr;
    }

    public final void setCtaVisible(boolean z) {
        this.M1 = z;
    }

    public final void setEnableRenderProgressView(boolean z) {
        this.K1 = z;
    }

    public final void setImpressionSceneTracker(@NotNull al3 al3Var) {
        cr3.f(al3Var, "impressionSceneTracker");
        this.m2.g(al3Var);
    }

    public final void setLoadTimeout(long j) {
        this.H1 = j;
    }

    public final void setMinImpressionSecondsForReward(long j) {
        this.F1 = j;
    }

    public final void setMinSplashDuration(long j) {
        this.E1 = j;
    }

    public final void setNativeAdManager(@NotNull zc3 zc3Var) {
        cr3.f(zc3Var, "<set-?>");
        this.e2 = zc3Var;
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        Z1(onClickListener);
    }

    public final void setPictureCountDown(long j) {
        this.B1 = j;
    }

    public final void setRenderTimeoutDuration(int i) {
        if (i > 0) {
            this.J1 = i;
        }
    }

    public final void setShouldIgnoreShowAdTimeout(boolean z) {
        this.D1 = z;
    }

    public final void setShowAdTimeout(long j) {
        this.A1 = j;
    }

    public final void setSplashMaxLoadTime(long j) {
        this.G1 = j;
    }

    public final void setVideoCountDown(int i) {
        this.C1 = i;
    }

    public final void setVideoDurationShow(boolean z) {
        this.N1 = z;
    }

    public final void setWaterFallLoadTimeout(long j) {
        this.I1 = j;
    }

    @Override // o.bd3
    public boolean t() {
        return true;
    }

    public final void t2() {
        PubnativeAdModel pubnativeAdModel;
        PubnativeAdModel pubnativeAdModel2;
        String str;
        final SplashAdView splashAdView;
        int i;
        Intent intent;
        PubnativeAdModel pubnativeAdModel3;
        PlayableAdView playableAdView;
        String str2 = x2;
        ProductionEnv.d(str2, "renderAndGetAd() called with: ");
        Handler handler = this.P1;
        if (handler != null) {
            handler.removeMessages(3);
        }
        this.m2.f("renderAd");
        PubnativeAdModel pubnativeAdModel4 = this.T1;
        if (pubnativeAdModel4 == null) {
            ProductionEnv.d(str2, "renderAd without ad data in new waterfall, observe timeout = " + (this.H1 - this.E1));
            if (!TextUtils.isEmpty(this.O1) && (getContext() instanceof j24)) {
                Context context = getContext();
                cr3.d(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                j24 j24Var = (j24) context;
                long j = this.I1;
                if (j == -1) {
                    j = this.H1 - this.E1;
                }
                getAdRepositoryService().b(vb.e.a(this.O1), j).i(j24Var, new f(new vu2() { // from class: com.snaptube.ads.view.SplashAdView$renderAd$1
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((PubnativeAdModel) obj);
                        return dd8.a;
                    }

                    public final void invoke(@Nullable PubnativeAdModel pubnativeAdModel5) {
                        String str3;
                        if (pubnativeAdModel5 != null) {
                            SplashAdView.this.T1 = pubnativeAdModel5;
                            o7 adCache = SplashAdView.this.getAdCache();
                            str3 = SplashAdView.this.O1;
                            adCache.b(str3, pubnativeAdModel5);
                            SplashAdView.this.t2();
                            return;
                        }
                        SplashAdView.this.V1("renderAd loadNull", false);
                    }
                }));
                return;
            }
            V1("renderAd placementAliasNull", false);
        } else if (pubnativeAdModel4 == null) {
        } else {
            if (pubnativeAdModel4.ifSkipRenderAndPerformClick(this)) {
                this.Q1 = true;
                V1("renderAd skipRender", false);
            } else if (!((m83) oh4.b("IAdsManager")).g()) {
                V1("renderAd disable", false);
            } else {
                this.Q1 = true;
                this.m2.f("renderAd didImpression");
                this.m2.d();
                if (this.S1 != null) {
                    setOnClickListener(new View.OnClickListener() { // from class: o.bk7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            SplashAdView.u2(view);
                        }
                    });
                }
                u9 a2 = getAdCache().a(this.O1);
                HashMap hashMap = null;
                if (a2 != null) {
                    pubnativeAdModel = a2.c;
                } else {
                    pubnativeAdModel = null;
                }
                if (pubnativeAdModel != null && CmnUtils.INSTANCE.isPlayableAdModelValid(a2.c) && (playableAdView = this.k2) != null && playableAdView != null && playableAdView.isSourceReady()) {
                    this.T1 = a2.c;
                    ProductionEnv.d(str2, "show mPlayableAdView getAdForm" + pubnativeAdModel4.getAdForm());
                    PlayableAdView playableAdView2 = this.k2;
                    if (playableAdView2 != null) {
                        playableAdView2.showAd();
                    }
                    str = "null cannot be cast to non-null type android.view.ViewGroup";
                    pubnativeAdModel2 = pubnativeAdModel4;
                    splashAdView = this;
                } else {
                    if (this.T1 != null) {
                        zc3 nativeAdManager = getNativeAdManager();
                        cr3.d(this, "null cannot be cast to non-null type android.view.ViewGroup");
                        pubnativeAdModel2 = pubnativeAdModel4;
                        nativeAdManager.f(new qb(this, this.O1, this.T1, this.J1, true, this.K1, 0, 0, 0, 0, 0, 0, 4032, null));
                        splashAdView = this;
                        str = "null cannot be cast to non-null type android.view.ViewGroup";
                    } else {
                        pubnativeAdModel2 = pubnativeAdModel4;
                        zc3 nativeAdManager2 = getNativeAdManager();
                        cr3.d(this, "null cannot be cast to non-null type android.view.ViewGroup");
                        str = "null cannot be cast to non-null type android.view.ViewGroup";
                        splashAdView = this;
                        splashAdView.T1 = nativeAdManager2.h(new qb(this, this.O1, null, this.J1, true, this.K1, 0, 0, 0, 0, 0, 0, 4032, null));
                    }
                    S1();
                    T1();
                }
                splashAdView.m2.b(splashAdView.T1);
                H2();
                PubnativeAdModel pubnativeAdModel5 = splashAdView.T1;
                if (pubnativeAdModel5 != null) {
                    if (pubnativeAdModel5 instanceof ya3) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    splashAdView.setVisibility(i);
                    splashAdView.j2 = pubnativeAdModel2.getVideoDuration() * TimeUnit.SECONDS.toMillis(1L);
                    if (splashAdView.s2) {
                        splashAdView.z1 = splashAdView.C1;
                    }
                    Context context2 = getContext();
                    if ((context2 instanceof Activity) && (intent = ((Activity) context2).getIntent()) != null) {
                        String stringExtra = intent.getStringExtra("entrance");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            pubnativeAdModel3 = pubnativeAdModel2;
                            pubnativeAdModel3.putExtras("trigger_tag", stringExtra);
                        } else {
                            pubnativeAdModel3 = pubnativeAdModel2;
                        }
                        try {
                            Serializable serializableExtra = intent.getSerializableExtra("extras");
                            if (serializableExtra instanceof HashMap) {
                                hashMap = (HashMap) serializableExtra;
                            }
                            HashMap hashMap2 = hashMap;
                            if (hashMap2 != null) {
                                pubnativeAdModel3.putExtras(hashMap2);
                            }
                        } catch (Exception e2) {
                            ProductionEnv.throwExceptForDebugging("IllegalParamsException", e2);
                        }
                    }
                }
                View findViewById = splashAdView.findViewById(R$id.nativeAdPlayerContainer);
                if (findViewById instanceof AdPlayerContainer) {
                    AdPlayerContainer adPlayerContainer = (AdPlayerContainer) findViewById;
                    adPlayerContainer.b0(splashAdView.d2);
                    adPlayerContainer.setAdPlayerViewListener(new AdPlayerView.b() { // from class: o.ck7
                        @Override // com.snaptube.ads.view.AdPlayerView.b
                        public final void a(Bitmap bitmap) {
                            SplashAdView.v2(SplashAdView.this, bitmap);
                        }
                    });
                }
                cr3.d(splashAdView, str);
                splashAdView.P2(splashAdView);
                v2.b(getBinding().g);
                ProductionEnv.d(x2, "closeButton.setOnClickListener..." + splashAdView.o2);
                splashAdView.N2(-1L);
                int i2 = splashAdView.o2;
                if (i2 != 0 && i2 != 1) {
                    getBinding().g.postDelayed(new Runnable() { // from class: o.dk7
                        @Override // java.lang.Runnable
                        public final void run() {
                            SplashAdView.w2(SplashAdView.this);
                        }
                    }, 1000L);
                }
            }
        }
    }

    @Override // o.jg1
    public /* synthetic */ void u(j24 j24Var) {
        ig1.a(this, j24Var);
    }

    public final void x2() {
        String str;
        PubnativeAdModel withTitle;
        PubnativeAdModel withIcon;
        PubnativeAdModel withDescription;
        PubnativeAdModel withCallToAction;
        PubnativeAdModel pubnativeAdModel = this.T1;
        if (pubnativeAdModel != null && (withTitle = pubnativeAdModel.withTitle(getBinding().s)) != null && (withIcon = withTitle.withIcon(getBinding().q)) != null && (withDescription = withIcon.withDescription(getBinding().p)) != null && (withCallToAction = withDescription.withCallToAction(getBinding().r)) != null) {
            CardView cardView = getBinding().f617o;
            cr3.e(cardView, "binding.endCardContainer");
            AdProgressRoundTextView adProgressRoundTextView = getBinding().r;
            cr3.e(adProgressRoundTextView, "binding.endCardNativeAdCallToAction");
            ImageFilterView imageFilterView = getBinding().q;
            cr3.e(imageFilterView, "binding.endCardIcon");
            TextView textView = getBinding().s;
            cr3.e(textView, "binding.endCardTitle");
            TextView textView2 = getBinding().p;
            cr3.e(textView2, "binding.endCardDescription");
            withCallToAction.withCallToActions(vu0.m(cardView, adProgressRoundTextView, imageFilterView, textView, textView2));
        }
        ae adsDelegate = getAdsDelegate();
        PubnativeAdModel pubnativeAdModel2 = this.T1;
        if (pubnativeAdModel2 != null) {
            str = pubnativeAdModel2.getPackageName();
        } else {
            str = null;
        }
        adsDelegate.c(str, getBinding().r);
        ConstraintLayout constraintLayout = getBinding().l;
        FeedbackLayoutDecorator feedbackLayoutDecorator = getFeedbackLayoutDecorator();
        cr3.e(constraintLayout, "it");
        feedbackLayoutDecorator.c(constraintLayout, this.O1, this.T1);
        PubnativeAdModel pubnativeAdModel3 = this.T1;
        if (pubnativeAdModel3 != null) {
            pubnativeAdModel3.startTracking(getContext(), this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y2(String str, Bitmap bitmap) {
        if (getBinding().k.getDrawable() == null && vv7.U(getBinding().k.getContext())) {
            ti6 w = com.bumptech.glide.a.w(getBinding().k);
            if (f2()) {
                str = bitmap;
            }
            ((hi6) ((hi6) ((hi6) w.x(str).j()).o0(true)).r0(new kb0(25, 40))).H0(getBinding().k);
        }
    }

    @Override // o.aa
    public void onAdImpression(String str, String str2, String str3) {
        cr3.f(str, "placementId");
        cr3.f(str2, "realPlacementId");
        cr3.f(str3, MediationEventBus.PARAM_PROVIDER);
        String str4 = x2;
        ProductionEnv.d(str4, "onAdImpression placement = " + str + ", provider = " + str3);
        if (TextUtils.equals(this.O1, str)) {
            PubnativeAdModel pubnativeAdModel = this.T1;
            A2();
            getSplashRewardManager().e(this.O1, this.T1);
            if (pubnativeAdModel != null) {
                AdFrequencyControlService a2 = AdFrequencyControlService.f.a();
                String realAdPos = pubnativeAdModel.getRealAdPos();
                cr3.e(realAdPos, "adModel.realAdPos");
                String networkCode = pubnativeAdModel.getNetworkCode();
                cr3.e(networkCode, "adModel.networkCode");
                a2.o(realAdPos, networkCode);
                ClickReportHelper.a.b(pubnativeAdModel, this);
                this.X1 = Long.valueOf(System.currentTimeMillis());
            }
            if (!(pubnativeAdModel instanceof ya3) && !this.q2 && !(pubnativeAdModel instanceof ar3) && !d2(str)) {
                post(new Runnable() { // from class: o.gk7
                    @Override // java.lang.Runnable
                    public final void run() {
                        SplashAdView.j2(SplashAdView.this);
                    }
                });
            }
            if (this.t2) {
                RxBus.d().f(1258);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c7, code lost:
        if ((r0 != null ? r0.getAdForm() : null) == com.snaptube.ads_log_v2.AdForm.SPLASH) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SplashAdView(@org.jetbrains.annotations.NotNull android.content.Context r5, @org.jetbrains.annotations.Nullable android.util.AttributeSet r6) {
        /*
            Method dump skipped, instructions count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.ads.view.SplashAdView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c7, code lost:
        if ((r6 != null ? r6.getAdForm() : null) == com.snaptube.ads_log_v2.AdForm.SPLASH) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SplashAdView(@org.jetbrains.annotations.NotNull android.content.Context r4, @org.jetbrains.annotations.Nullable android.util.AttributeSet r5, int r6) {
        /*
            Method dump skipped, instructions count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.ads.view.SplashAdView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
