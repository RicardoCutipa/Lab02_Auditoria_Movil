package com.snaptube.premium.localplay;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.phoenix.card.models.CardViewModel;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.base.ktx.ObservableKt;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.media.MusicArtwork;
import com.snaptube.media.model.DefaultPlaylist;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.media.model.IPlaylist;
import com.snaptube.musicPlayer.MediaNotificationManager;
import com.snaptube.musicPlayer.PlayFrom;
import com.snaptube.musicPlayer.PlayMode;
import com.snaptube.player_guide.f;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.files.DownloadTaskRepository;
import com.snaptube.premium.files.downloaded.DownloadedTaskViewModel;
import com.snaptube.premium.files.pojo.DownloadData;
import com.snaptube.premium.localplay.LocalPlayerController;
import com.snaptube.premium.locker.LockerManager;
import com.snaptube.premium.model.VideoMyThingsCardModel;
import com.snaptube.premium.preview.audio.LocalMediaPreviewActivity;
import com.snaptube.premium.receiver.MusicIntentReceiver;
import com.snaptube.premium.service.PlayerService;
import com.snaptube.premium.service.playback.PlayerType;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import o.ai;
import o.ap7;
import o.cb6;
import o.cr3;
import o.dd8;
import o.di2;
import o.fx0;
import o.gn6;
import o.i14;
import o.jv2;
import o.k24;
import o.k65;
import o.lc3;
import o.lp2;
import o.lw5;
import o.m84;
import o.nf1;
import o.nn1;
import o.os5;
import o.pc3;
import o.pm4;
import o.ps5;
import o.pu2;
import o.pu6;
import o.q18;
import o.q48;
import o.qe3;
import o.qr7;
import o.qu2;
import o.rb7;
import o.rc7;
import o.sn4;
import o.tm6;
import o.tu2;
import o.vu0;
import o.vu2;
import o.w3;
import o.ws4;
import o.xu5;
import o.yh;
import o.yl4;
import o.yn5;
import o.z41;
import o.z54;
import o.zd0;
import o.zr7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rx.e;
@Metadata(d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 ÷\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001?B\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0014\u0010\u0013J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0013J\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u0013J\u0017\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001f\u0010\u001cJ!\u0010$\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J!\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020&2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u000fH\u0016¢\u0006\u0004\b.\u0010\u0013J\u000f\u0010/\u001a\u00020\u000fH\u0016¢\u0006\u0004\b/\u0010\u0013J\u000f\u00100\u001a\u00020\u000fH\u0016¢\u0006\u0004\b0\u0010\u0013J\u000f\u00101\u001a\u00020\u000fH\u0016¢\u0006\u0004\b1\u0010\u0013J!\u00103\u001a\u00020\u000f2\u0006\u00102\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b3\u0010%J\u000f\u00104\u001a\u00020\u000fH\u0016¢\u0006\u0004\b4\u0010\u0013J\r\u00105\u001a\u00020\u000f¢\u0006\u0004\b5\u0010\u0013J\r\u00106\u001a\u00020\u000f¢\u0006\u0004\b6\u0010\u0013J\u000f\u00107\u001a\u00020\u000fH\u0016¢\u0006\u0004\b7\u0010\u0013J\u0017\u0010:\u001a\u00020\u000f2\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u000fH\u0016¢\u0006\u0004\b<\u0010\u0013J\u0017\u0010?\u001a\u00020\u000f2\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b?\u0010@J\u0011\u0010B\u001a\u0004\u0018\u00010AH\u0016¢\u0006\u0004\bB\u0010CJ#\u0010E\u001a\u00020\u000f2\b\u0010D\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\bE\u0010%J\u000f\u0010F\u001a\u00020\u000fH\u0002¢\u0006\u0004\bF\u0010\u0013J\u000f\u0010G\u001a\u00020\"H\u0002¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020\u000f2\u0006\u0010J\u001a\u00020IH\u0002¢\u0006\u0004\bK\u0010LJ\u001f\u0010P\u001a\u00020\u000f2\u000e\u0010O\u001a\n\u0012\u0004\u0012\u00020N\u0018\u00010MH\u0002¢\u0006\u0004\bP\u0010QJ\u001f\u0010R\u001a\u00020\u000f2\u000e\u0010O\u001a\n\u0012\u0004\u0012\u00020N\u0018\u00010MH\u0002¢\u0006\u0004\bR\u0010QJ\u001f\u0010T\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020&2\u0006\u0010S\u001a\u000208H\u0002¢\u0006\u0004\bT\u0010UJ\u0017\u0010W\u001a\u00020\u000f2\u0006\u0010V\u001a\u00020\u0019H\u0002¢\u0006\u0004\bW\u0010\u001cJ+\u0010[\u001a\u00020I2\u0006\u0010J\u001a\u00020I2\u0012\u0010Z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020Y0X0MH\u0002¢\u0006\u0004\b[\u0010\\J\u001d\u0010^\u001a\b\u0012\u0004\u0012\u00020I0]2\u0006\u0010V\u001a\u00020\u0019H\u0002¢\u0006\u0004\b^\u0010_J;\u0010b\u001a&\u0012\f\u0012\n a*\u0004\u0018\u00010I0I a*\u0012\u0012\f\u0012\n a*\u0004\u0018\u00010I0I\u0018\u00010]0]2\u0006\u0010`\u001a\u00020\u0019H\u0002¢\u0006\u0004\bb\u0010_J\u0017\u0010e\u001a\u00020\u000f2\u0006\u0010d\u001a\u00020cH\u0002¢\u0006\u0004\be\u0010fJ\u001d\u0010h\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010I\u0012\u0004\u0012\u00020I0gH\u0002¢\u0006\u0004\bh\u0010iJ\u001d\u0010j\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010I\u0012\u0004\u0012\u00020I0gH\u0002¢\u0006\u0004\bj\u0010iJ\u000f\u0010k\u001a\u00020\u000fH\u0002¢\u0006\u0004\bk\u0010\u0013J\u001d\u0010l\u001a\b\u0012\u0004\u0012\u00020I0]2\u0006\u0010V\u001a\u00020\u0019H\u0002¢\u0006\u0004\bl\u0010_J;\u0010m\u001a&\u0012\f\u0012\n a*\u0004\u0018\u00010I0I a*\u0012\u0012\f\u0012\n a*\u0004\u0018\u00010I0I\u0018\u00010]0]2\u0006\u0010V\u001a\u00020\u0019H\u0002¢\u0006\u0004\bm\u0010_J\u0017\u0010n\u001a\u00020c2\u0006\u0010V\u001a\u00020\u0019H\u0002¢\u0006\u0004\bn\u0010oJ\u000f\u0010p\u001a\u00020cH\u0002¢\u0006\u0004\bp\u0010qJ\u0019\u0010t\u001a\u00020\u000f2\b\b\u0002\u0010s\u001a\u00020rH\u0002¢\u0006\u0004\bt\u0010uJ\u000f\u0010v\u001a\u00020\u000fH\u0002¢\u0006\u0004\bv\u0010\u0013J3\u0010z\u001a\u00020\u000f2\u0006\u0010w\u001a\u00020c2\u0006\u0010s\u001a\u00020r2\b\b\u0002\u0010x\u001a\u00020c2\b\b\u0002\u0010y\u001a\u00020\u0019H\u0002¢\u0006\u0004\bz\u0010{J9\u0010}\u001a\u00020\u000f2\u0006\u0010w\u001a\u00020c2\u0006\u0010s\u001a\u00020r2\u0006\u0010|\u001a\u00020c2\b\b\u0002\u0010x\u001a\u00020c2\u0006\u0010y\u001a\u00020\u0019H\u0002¢\u0006\u0004\b}\u0010~J7\u0010\u007f\u001a\u00020\u000f2\u0006\u0010w\u001a\u00020c2\u0006\u0010s\u001a\u00020r2\u0006\u0010|\u001a\u00020c2\u0006\u0010x\u001a\u00020c2\u0006\u0010y\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u007f\u0010~J\"\u0010\u0082\u0001\u001a\u00020\u000f*\u00020\"2\n\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u0001H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0011\u0010\u0084\u0001\u001a\u00020\u000fH\u0002¢\u0006\u0005\b\u0084\u0001\u0010\u0013J\u0011\u0010\u0085\u0001\u001a\u00020\u000fH\u0002¢\u0006\u0005\b\u0085\u0001\u0010\u0013J\u001d\u0010\u0087\u0001\u001a\u00020\u000f2\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u0011\u0010\u0089\u0001\u001a\u00020\u000fH\u0002¢\u0006\u0005\b\u0089\u0001\u0010\u0013J\u0011\u0010\u008a\u0001\u001a\u00020\u000fH\u0002¢\u0006\u0005\b\u008a\u0001\u0010\u0013J\u0011\u0010\u008b\u0001\u001a\u00020\u000fH\u0002¢\u0006\u0005\b\u008b\u0001\u0010\u0013J(\u0010\u008e\u0001\u001a\u00020\u000f2\b\u0010\u008c\u0001\u001a\u00030\u0080\u00012\n\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u0080\u0001H\u0002¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u001c\u0010\u0090\u0001\u001a\u00020\u000f2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0006\b\u0090\u0001\u0010\u0088\u0001J&\u0010\u0093\u0001\u001a\u00020\u000f2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u0092\u0001\u001a\u00030\u0091\u0001H\u0002¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J(\u0010\u0097\u0001\u001a\u00020\u000f2\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010 2\t\b\u0002\u0010\u0096\u0001\u001a\u00020cH\u0002¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u001a\u0010\u009a\u0001\u001a\u00020\u000f2\u0007\u0010\u0099\u0001\u001a\u00020\u0019H\u0002¢\u0006\u0005\b\u009a\u0001\u0010\u001cJ\u0012\u0010\u009b\u0001\u001a\u00020\u0019H\u0002¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u0014\u0010\u009d\u0001\u001a\u0004\u0018\u00010NH\u0002¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u0014\u0010\u009f\u0001\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u0014\u0010¡\u0001\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u001f\u0010¤\u0001\u001a\u0005\u0018\u00010£\u00012\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\u0014\u0010¦\u0001\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0006\b¦\u0001\u0010 \u0001J)\u0010¨\u0001\u001a\u0005\u0018\u00010§\u00012\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010J\u001a\u0004\u0018\u00010IH\u0002¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0019\u0010ª\u0001\u001a\u00020\u000f2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0005\bª\u0001\u0010;J\u001d\u0010¬\u0001\u001a\u00020 2\t\b\u0001\u0010«\u0001\u001a\u000208H\u0002¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u0012\u0010®\u0001\u001a\u000208H\u0002¢\u0006\u0006\b®\u0001\u0010¯\u0001J\u0011\u0010°\u0001\u001a\u00020\u000fH\u0002¢\u0006\u0005\b°\u0001\u0010\u0013J\u0011\u0010±\u0001\u001a\u00020\u000fH\u0002¢\u0006\u0005\b±\u0001\u0010\u0013J\u001d\u0010³\u0001\u001a\u00020\u000f2\t\u0010²\u0001\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0006\b³\u0001\u0010\u0088\u0001R\u0015\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b?\u0010´\u0001R\u0016\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u0015\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b:\u0010·\u0001R\u001a\u0010»\u0001\u001a\u00030¸\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R!\u0010¾\u0001\u001a\n\u0012\u0004\u0012\u00020N\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u0019\u0010Á\u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R\u001b\u0010Ä\u0001\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R\u001b\u0010Ç\u0001\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u001b\u0010Ê\u0001\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R\u001b\u0010Ì\u0001\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010É\u0001R\u0019\u0010Ï\u0001\u001a\u00020c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R\u0019\u0010Ñ\u0001\u001a\u00020c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010Î\u0001R\u0019\u0010Ô\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R\u001c\u0010Ø\u0001\u001a\u0005\u0018\u00010Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u001c\u0010Ú\u0001\u001a\u0005\u0018\u00010Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010×\u0001R\u001b\u0010Ü\u0001\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010Æ\u0001R\u0019\u0010Þ\u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010À\u0001R\u0019\u0010á\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0001\u0010à\u0001R\u001b\u0010ã\u0001\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bâ\u0001\u0010Æ\u0001R\u001b\u0010å\u0001\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0001\u0010Æ\u0001R\u001b\u0010ç\u0001\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bæ\u0001\u0010Æ\u0001R\u001b\u0010ê\u0001\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0001\u0010é\u0001R\u001c\u0010ì\u0001\u001a\u0005\u0018\u00010Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0001\u0010×\u0001R!\u0010ò\u0001\u001a\u00030í\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bî\u0001\u0010ï\u0001\u001a\u0006\bð\u0001\u0010ñ\u0001R\u001c\u0010ô\u0001\u001a\u0005\u0018\u00010Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bó\u0001\u0010×\u0001R\u001c\u0010ö\u0001\u001a\u0005\u0018\u00010Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bõ\u0001\u0010×\u0001¨\u0006ø\u0001"}, d2 = {"Lcom/snaptube/premium/localplay/LocalPlayerController;", "Lo/ps5$a;", "Lo/pc3;", "Landroid/support/v4/media/session/MediaSessionCompat$Callback;", "", "Lcom/snaptube/premium/service/PlayerService;", NotificationCompat.CATEGORY_SERVICE, "Lo/lc3;", "mediaDB", "Lo/k65;", "bitmapCache", "<init>", "(Lcom/snaptube/premium/service/PlayerService;Lo/lc3;Lo/k65;)V", "Landroid/content/Intent;", "intent", "Lo/dd8;", "K", "(Landroid/content/Intent;)V", "onServiceCreated", "()V", "onDestroy", "Lo/ps5;", "I0", "()Lo/ps5;", "onPlay", "", "queueId", "onSkipToQueueItem", "(J)V", "O", "position", "onSeekTo", "", "mediaId", "Landroid/os/Bundle;", "extras", "onPlayFromMediaId", "(Ljava/lang/String;Landroid/os/Bundle;)V", "Landroid/net/Uri;", "uri", "onPlayFromUri", "(Landroid/net/Uri;Landroid/os/Bundle;)V", "", "speed", "onSetPlaybackSpeed", "(F)V", "onPause", "onStop", "onSkipToNext", "onSkipToPrevious", "query", "onPlayFromSearch", "U", "o0", "p0", "onCompletion", "", RemoteConfigConstants$ResponseFieldKey.STATE, com.snaptube.player_guide.c.a, "(I)V", "onRenderedFirstFrame", "Lcom/google/android/exoplayer2/ExoPlaybackException;", NotificationCompat.CATEGORY_ERROR, "a", "(Lcom/google/android/exoplayer2/ExoPlaybackException;)V", "Landroid/support/v4/media/session/MediaSessionCompat$Token;", "M0", "()Landroid/support/v4/media/session/MediaSessionCompat$Token;", "action", "onCustomAction", "V0", "n0", "()Landroid/os/Bundle;", "Lcom/snaptube/media/model/IPlaylist;", "playlist", "q1", "(Lcom/snaptube/media/model/IPlaylist;)V", "", "Landroid/support/v4/media/session/MediaSessionCompat$QueueItem;", "queue", "s1", "(Ljava/util/List;)V", "u1", "mediaType", "y1", "(Landroid/net/Uri;I)V", "playlistId", "J0", "Lcom/snaptube/premium/files/pojo/DownloadData;", "Lcom/snaptube/premium/model/VideoMyThingsCardModel;", "tasks", "q0", "(Lcom/snaptube/media/model/IPlaylist;Ljava/util/List;)Lcom/snaptube/media/model/IPlaylist;", "Lrx/c;", "Y0", "(J)Lrx/c;", "playlistItemId", "kotlin.jvm.PlatformType", "K0", "", "skipToPrevious", "i1", "(Z)V", "Lo/pu2;", "u0", "()Lo/pu2;", "w0", "k1", "a1", "D0", "W0", "(J)Z", "X0", "()Z", "Lcom/snaptube/musicPlayer/PlayFrom;", "from", "e1", "(Lcom/snaptube/musicPlayer/PlayFrom;)V", "m0", "replayWhenMediaNotChanged", "playWhenReady", "seekToPosWhenPrepared", "P0", "(ZLcom/snaptube/musicPlayer/PlayFrom;ZJ)V", "forcePlay", "Q0", "(ZLcom/snaptube/musicPlayer/PlayFrom;ZZJ)V", "T0", "Landroid/support/v4/media/MediaMetadataCompat;", "mediaMetadataCompat", "l0", "(Landroid/os/Bundle;Landroid/support/v4/media/MediaMetadataCompat;)V", "h1", "O0", "withError", "U0", "(Ljava/lang/String;)V", "m1", "o1", "p1", "meta", "currentSessionMeta", "z1", "(Landroid/support/v4/media/MediaMetadataCompat;Landroid/support/v4/media/MediaMetadataCompat;)V", "s0", "Lcom/snaptube/media/MusicArtwork;", "musicArtwork", "b1", "(Ljava/lang/String;Lcom/snaptube/media/MusicArtwork;)V", "error", "deleteCurrent", "v1", "(Ljava/lang/String;Z)V", IntentUtil.DURATION, "n1", "y0", "()J", "z0", "()Landroid/support/v4/media/session/MediaSessionCompat$QueueItem;", "A0", "()Ljava/lang/String;", "B0", "()Landroid/net/Uri;", "Lcom/snaptube/media/model/IMediaFile;", "G0", "(Ljava/lang/String;)Lcom/snaptube/media/model/IMediaFile;", "C0", "Lo/qe3;", "L0", "(Ljava/lang/String;Lcom/snaptube/media/model/IPlaylist;)Lo/qe3;", "f1", "resId", "N0", "(I)Ljava/lang/String;", "H0", "()I", "g1", "j1", "playingMediaId", "x1", "Lcom/snaptube/premium/service/PlayerService;", "b", "Lo/lc3;", "Lo/k65;", "Landroid/support/v4/media/session/MediaSessionCompat;", "d", "Landroid/support/v4/media/session/MediaSessionCompat;", "mSession", "e", "Ljava/util/List;", "mPlayingQueue", f.c, "I", "mCurrentIndexOnQueue", "g", "Lcom/snaptube/media/model/IPlaylist;", "mPlaylist", h.a, "Ljava/lang/String;", "mMediaIdWaitToPlay", "i", "Landroid/os/Bundle;", "lastMediaIdExtras", "j", "lastMediaUriExtras", CampaignEx.JSON_KEY_AD_K, "Z", "mIsMusicPlaylist", "l", "mServiceStarted", "m", "Lo/ps5;", "mPlayback", "Lo/qr7;", "n", "Lo/qr7;", "mSubscriptionLoadArtwork", o.a, "playlistSubscription", TtmlNode.TAG_P, "mMediaIdLoadingArtwork", "q", "mLastState", CampaignEx.JSON_KEY_AD_R, "J", "mLastPosition", "s", "mLastPlayingMediaId", "t", "mLastPlayingMusicId", "u", "mPlayingMediaId", "v", "Landroid/net/Uri;", "mMediaUriWaitToPlay", "w", "progressUpdateSubscription", "Lcom/snaptube/musicPlayer/MediaNotificationManager;", SnapAdConstants.KEY_X, "Lo/i14;", "F0", "()Lcom/snaptube/musicPlayer/MediaNotificationManager;", "mMediaNotificationManager", SnapAdConstants.KEY_Y, "getPlaylistSubscription", "z", "getPlaylistItemSubscription", "A", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nLocalPlayerController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalPlayerController.kt\ncom/snaptube/premium/localplay/LocalPlayerController\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,1390:1\n1864#2,3:1391\n766#2:1394\n857#2,2:1395\n2634#2:1397\n766#2:1402\n857#2,2:1403\n1#3:1398\n1#3:1401\n215#4,2:1399\n*S KotlinDebug\n*F\n+ 1 LocalPlayerController.kt\ncom/snaptube/premium/localplay/LocalPlayerController\n*L\n432#1:1391,3\n441#1:1394\n441#1:1395,2\n445#1:1397\n616#1:1402\n616#1:1403,2\n445#1:1398\n833#1:1399,2\n*E\n"})
/* loaded from: classes4.dex */
public final class LocalPlayerController extends MediaSessionCompat.Callback implements ps5.a, pc3 {
    public static final a A = new a(null);
    public final PlayerService a;
    public final lc3 b;
    public final k65 c;
    public MediaSessionCompat d;
    public List e;
    public int f;
    public IPlaylist g;
    public String h;
    public Bundle i;
    public Bundle j;
    public boolean k;
    public boolean l;
    public ps5 m;
    public qr7 n;

    /* renamed from: o  reason: collision with root package name */
    public qr7 f444o;
    public String p;
    public int q;
    public long r;
    public String s;
    public String t;
    public String u;
    public Uri v;
    public qr7 w;
    public final i14 x;
    public qr7 y;
    public qr7 z;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends rb7 {
        public final /* synthetic */ String b;

        public b(String str) {
            this.b = str;
        }

        @Override // o.rb7
        /* renamed from: d */
        public void c(MusicArtwork musicArtwork) {
            cr3.f(musicArtwork, "musicArtwork");
            LocalPlayerController.this.b1(this.b, musicArtwork);
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends rb7 {
        public c() {
        }

        @Override // o.rb7
        /* renamed from: d */
        public void c(IPlaylist iPlaylist) {
            if (iPlaylist != null) {
                LocalPlayerController.this.q1(iPlaylist);
                LocalPlayerController.this.k1();
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class d extends rb7 {
        public final /* synthetic */ String a;
        public final /* synthetic */ LocalPlayerController b;

        public d(String str, LocalPlayerController localPlayerController) {
            this.a = str;
            this.b = localPlayerController;
        }

        @Override // o.rb7
        /* renamed from: d */
        public void c(IPlaylist iPlaylist) {
            if (iPlaylist != null) {
                this.b.U0(null);
                this.b.h = this.a;
                this.b.q1(iPlaylist);
                this.b.J0(iPlaylist.getId());
                return;
            }
            String str = this.a;
            ProductionEnv.errorLog("LocalPlayerController", "onPlayFromMediaId playlist not found. playlistItemId=" + str);
            this.b.h1();
            this.b.v1("mediaId not find", false);
        }
    }

    /* loaded from: classes4.dex */
    public static final class e extends rb7 {
        public e() {
        }

        @Override // o.rb7
        /* renamed from: d */
        public void c(Long l) {
            try {
                LocalPlayerController.w1(LocalPlayerController.this, null, false, 2, null);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public LocalPlayerController(PlayerService playerService, lc3 lc3Var, k65 k65Var) {
        cr3.f(playerService, NotificationCompat.CATEGORY_SERVICE);
        cr3.f(lc3Var, "mediaDB");
        cr3.f(k65Var, "bitmapCache");
        this.a = playerService;
        this.b = lc3Var;
        this.c = k65Var;
        this.e = new ArrayList();
        this.x = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.localplay.LocalPlayerController$mMediaNotificationManager$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final MediaNotificationManager invoke() {
                PlayerService playerService2;
                k65 k65Var2;
                playerService2 = LocalPlayerController.this.a;
                PlayerType playerType = PlayerType.LOCAL;
                k65Var2 = LocalPlayerController.this.c;
                return new MediaNotificationManager(playerService2, playerType, k65Var2);
            }
        });
        V0();
        playerService.getLifecycle().a(this);
        this.t = Config.F0();
        z54 z54Var = new z54(playerService);
        this.m = z54Var;
        z54Var.h(0);
        this.m.k(this);
    }

    public static final IPlaylist E0(jv2 jv2Var, Object obj, Object obj2) {
        cr3.f(jv2Var, "$tmp0");
        return (IPlaylist) jv2Var.invoke(obj, obj2);
    }

    private final String N0(int i) {
        String string = this.a.getString(i);
        cr3.e(string, "service.getString(resId)");
        return string;
    }

    public static /* synthetic */ void R0(LocalPlayerController localPlayerController, boolean z, PlayFrom playFrom, boolean z2, long j, int i, Object obj) {
        boolean z3;
        if ((i & 4) != 0) {
            z3 = true;
        } else {
            z3 = z2;
        }
        if ((i & 8) != 0) {
            j = 0;
        }
        localPlayerController.P0(z, playFrom, z3, j);
    }

    public static final void S0(LocalPlayerController localPlayerController, boolean z, PlayFrom playFrom, boolean z2, boolean z3, long j) {
        cr3.f(localPlayerController, "this$0");
        cr3.f(playFrom, "$from");
        localPlayerController.T0(z, playFrom, z2, z3, j);
    }

    private final void V0() {
        ProductionEnv.d("LocalPlayerController", "initMediaSession: ");
        MediaSessionCompat mediaSessionCompat = null;
        MediaSessionCompat mediaSessionCompat2 = new MediaSessionCompat(this.a, "LocalPlayer", new ComponentName(this.a, MusicIntentReceiver.class), null);
        this.d = mediaSessionCompat2;
        mediaSessionCompat2.setCallback(this);
        MediaSessionCompat mediaSessionCompat3 = this.d;
        if (mediaSessionCompat3 == null) {
            cr3.w("mSession");
            mediaSessionCompat3 = null;
        }
        mediaSessionCompat3.setFlags(3);
        Intent intent = new Intent(this.a, LocalMediaPreviewActivity.class);
        intent.putExtra("EXTRA_MEDIA_TYPE", "TYPE_AUDIO");
        PendingIntent d2 = yn5.d(this.a, 99, intent, 134217728);
        MediaSessionCompat mediaSessionCompat4 = this.d;
        if (mediaSessionCompat4 == null) {
            cr3.w("mSession");
            mediaSessionCompat4 = null;
        }
        mediaSessionCompat4.setSessionActivity(d2);
        MediaSessionCompat mediaSessionCompat5 = this.d;
        if (mediaSessionCompat5 == null) {
            cr3.w("mSession");
        } else {
            mediaSessionCompat = mediaSessionCompat5;
        }
        mediaSessionCompat.setExtras(new Bundle());
    }

    public static final IPlaylist Z0(jv2 jv2Var, Object obj, Object obj2) {
        cr3.f(jv2Var, "$tmp0");
        return (IPlaylist) jv2Var.invoke(obj, obj2);
    }

    public static final Boolean c1(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (Boolean) vu2Var.invoke(obj);
    }

    public static final lw5 d1(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (lw5) vu2Var.invoke(obj);
    }

    public static final rx.c l1(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (rx.c) vu2Var.invoke(obj);
    }

    public static final int r0(jv2 jv2Var, Object obj, Object obj2) {
        cr3.f(jv2Var, "$tmp0");
        return ((Number) jv2Var.invoke(obj, obj2)).intValue();
    }

    public static final void r1(LocalPlayerController localPlayerController, List list) {
        cr3.f(localPlayerController, "this$0");
        localPlayerController.s1(list);
    }

    public static final void t0(long j, rc7 rc7Var) {
        gn6.g("playService");
        try {
            rc7Var.c(MusicArtwork.e(j, 400, 400));
        } catch (Throwable th) {
            rc7Var.b(th);
        }
    }

    public static final void t1(LocalPlayerController localPlayerController, List list) {
        MediaSessionCompat.QueueItem queueItem;
        cr3.f(localPlayerController, "this$0");
        String A0 = localPlayerController.A0();
        if (!TextUtils.isEmpty(A0)) {
            int i = localPlayerController.f;
            int e2 = cb6.e(list, A0);
            localPlayerController.f = e2;
            ProductionEnv.d("LocalPlayerController", "current playing item's index in new queue  " + e2);
            if (localPlayerController.f == -1) {
                ProductionEnv.d("LocalPlayerController", "current playing item is deleted, stop player");
                localPlayerController.f = i;
                localPlayerController.U0(null);
            }
        }
        localPlayerController.u1(list);
        int i2 = localPlayerController.f;
        if (i2 != -1) {
            if (localPlayerController.k && list != null && (queueItem = (MediaSessionCompat.QueueItem) CollectionsKt___CollectionsKt.b0(list, i2)) != null) {
                Config.U5(queueItem.getDescription().getMediaId());
            }
            localPlayerController.m1();
            w1(localPlayerController, null, false, 2, null);
        }
    }

    public static final IPlaylist v0(IPlaylist iPlaylist) {
        if (iPlaylist != null) {
            TextUtils.equals(iPlaylist.getName(), DefaultPlaylist.ALL_AUDIOS.getName());
        }
        return iPlaylist;
    }

    public static /* synthetic */ void w1(LocalPlayerController localPlayerController, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        localPlayerController.v1(str, z);
    }

    public static final IPlaylist x0(IPlaylist iPlaylist) {
        ArrayList arrayList = null;
        if (iPlaylist == null) {
            return null;
        }
        List f = iPlaylist.f();
        if (f != null) {
            cr3.e(f, "playlistItems");
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : f) {
                IMediaFile f2 = ((qe3) obj).f();
                if (f2 != null) {
                    String z = f2.z();
                    cr3.e(z, "mediaFile.path");
                    if (!StringsKt__StringsKt.R(z, "SnapTube Audio", false, 2, null)) {
                        String z2 = f2.z();
                        cr3.e(z2, "mediaFile.path");
                        if (StringsKt__StringsKt.R(z2, "SnapTube Video", false, 2, null)) {
                        }
                    }
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
        }
        iPlaylist.c(arrayList);
        return iPlaylist;
    }

    public final String A0() {
        MediaSessionCompat.QueueItem z0 = z0();
        if (z0 != null) {
            String mediaId = z0.getDescription().getMediaId();
            ProductionEnv.d("LocalPlayerController", "getCurrentPlayingItemMediaId for musicId=" + mediaId);
            return mediaId;
        }
        return null;
    }

    public final Uri B0() {
        MediaSessionCompat.QueueItem z0 = z0();
        if (z0 != null) {
            Uri mediaUri = z0.getDescription().getMediaUri();
            ProductionEnv.d("LocalPlayerController", "getCurrentPlayingItemMediaUri for mediaUri=" + mediaUri);
            return mediaUri;
        }
        return null;
    }

    public final String C0() {
        Bundle extras;
        MediaSessionCompat.QueueItem z0 = z0();
        if (z0 == null || (extras = z0.getDescription().getExtras()) == null) {
            return null;
        }
        return extras.getString(MediaMetadataCompat.METADATA_KEY_COMPILATION);
    }

    public final rx.c D0(long j) {
        rx.c K0 = K0(j);
        rx.c q = new DownloadTaskRepository().q();
        final jv2 jv2Var = new jv2() { // from class: com.snaptube.premium.localplay.LocalPlayerController$getFilesPlaylist$1
            {
                super(2);
            }

            @Override // o.jv2
            public final IPlaylist invoke(IPlaylist iPlaylist, List<DownloadData> list) {
                IPlaylist q0;
                ProductionEnv.d("LocalPlayerController", "combine playlist and taskinfo");
                LocalPlayerController localPlayerController = LocalPlayerController.this;
                cr3.e(iPlaylist, "t1");
                cr3.e(list, "t2");
                q0 = localPlayerController.q0(iPlaylist, list);
                return q0;
            }
        };
        return rx.c.S0(K0, q, new qu2() { // from class: o.g64
            @Override // o.qu2
            public final Object a(Object obj, Object obj2) {
                IPlaylist E0;
                E0 = LocalPlayerController.E0(jv2.this, obj, obj2);
                return E0;
            }
        }).x0(q18.b);
    }

    public final MediaNotificationManager F0() {
        return (MediaNotificationManager) this.x.getValue();
    }

    public final IMediaFile G0(String str) {
        IPlaylist iPlaylist;
        if (!TextUtils.isEmpty(str) && (iPlaylist = this.g) != null) {
            cr3.c(iPlaylist);
            if (iPlaylist.f() != null) {
                IPlaylist iPlaylist2 = this.g;
                cr3.c(iPlaylist2);
                for (qe3 qe3Var : iPlaylist2.f()) {
                    if (TextUtils.equals(qe3Var.getId(), str)) {
                        return qe3Var.f();
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final int H0() {
        List list = this.e;
        if (list != null) {
            cr3.c(list);
            if (!list.isEmpty()) {
                Random random = new Random();
                List list2 = this.e;
                cr3.c(list2);
                int nextInt = random.nextInt(list2.size());
                if (nextInt == this.f) {
                    List list3 = this.e;
                    cr3.c(list3);
                    return (nextInt + 1) % list3.size();
                }
                return nextInt;
            }
            return -1;
        }
        return -1;
    }

    public final ps5 I0() {
        return this.m;
    }

    public final void J0(long j) {
        qr7 qr7Var = this.y;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
        this.y = a1(j).x0(q18.b).W(yh.c()).v0(new c());
    }

    @Override // o.pc3
    public void K(Intent intent) {
        cr3.f(intent, "intent");
        if (intent.getExtras() == null) {
            return;
        }
        this.k = true;
        Bundle extras = intent.getExtras();
        cr3.c(extras);
        String string = extras.getString("EXTRA_PLAYLIST_ITEM_ID");
        Bundle extras2 = intent.getExtras();
        cr3.c(extras2);
        String string2 = extras2.getString("EXTRA_AUDIO_FILE_URI");
        if (!TextUtils.isEmpty(string)) {
            Bundle extras3 = intent.getExtras();
            cr3.c(extras3);
            Bundle bundle = extras3.getBundle("report_params");
            cr3.c(string);
            onPlayFromMediaId(string, bundle);
        } else if (!TextUtils.isEmpty(string2)) {
            Uri parse = Uri.parse(string2);
            cr3.e(parse, "parse(uri)");
            Bundle extras4 = intent.getExtras();
            cr3.c(extras4);
            Bundle bundle2 = extras4.getBundle("report_params");
            cr3.c(bundle2);
            onPlayFromUri(parse, bundle2);
        }
    }

    public final rx.c K0(long j) {
        return this.b.Q(j).S(u0()).S(w0()).x0(q18.b);
    }

    public final qe3 L0(String str, IPlaylist iPlaylist) {
        if (!TextUtils.isEmpty(str) && iPlaylist != null && iPlaylist.f() != null) {
            for (qe3 qe3Var : iPlaylist.f()) {
                if (TextUtils.equals(str, qe3Var.getId())) {
                    return qe3Var;
                }
            }
        }
        return null;
    }

    public MediaSessionCompat.Token M0() {
        MediaSessionCompat mediaSessionCompat = this.d;
        if (mediaSessionCompat == null) {
            cr3.w("mSession");
            mediaSessionCompat = null;
        }
        return mediaSessionCompat.getSessionToken();
    }

    @Override // o.pc3
    public void O() {
        F0().K();
    }

    public final void O0() {
        int state = this.m.getState();
        ProductionEnv.d("LocalPlayerController", "handlePauseRequest: mState=" + state);
        this.m.pause();
    }

    public final void P0(boolean z, PlayFrom playFrom, boolean z2, long j) {
        Q0(z, playFrom, false, z2, j);
    }

    public final void Q0(final boolean z, final PlayFrom playFrom, final boolean z2, final boolean z3, final long j) {
        q18.c(new Runnable() { // from class: o.a64
            @Override // java.lang.Runnable
            public final void run() {
                LocalPlayerController.S0(LocalPlayerController.this, z, playFrom, z2, z3, j);
            }
        });
    }

    public final synchronized void T0(boolean z, PlayFrom playFrom, boolean z2, boolean z3, long j) {
        Bundle bundle;
        try {
            ProductionEnv.d("LocalPlayerController", "handlePlayRequest: mState=" + this.m.getState());
            MediaSessionCompat mediaSessionCompat = null;
            if (playFrom != PlayFrom.ON_PLAY_FROM_MEDIA_ID) {
                this.i = null;
            }
            if (playFrom != PlayFrom.ON_PLAY_FROM_URI) {
                this.j = null;
            }
            if (!this.l) {
                ProductionEnv.v("LocalPlayerController", "Starting service");
                z41.a(this.a, new Intent(PhoenixApplication.y(), PlayerService.class));
                this.l = true;
            }
            MediaSessionCompat mediaSessionCompat2 = this.d;
            if (mediaSessionCompat2 == null) {
                cr3.w("mSession");
                mediaSessionCompat2 = null;
            }
            if (!mediaSessionCompat2.isActive()) {
                MediaSessionCompat mediaSessionCompat3 = this.d;
                if (mediaSessionCompat3 == null) {
                    cr3.w("mSession");
                    mediaSessionCompat3 = null;
                }
                mediaSessionCompat3.setActive(true);
            }
            if (B0() == null) {
                String C0 = C0();
                if (!di2.v(C0)) {
                    ProductionEnv.d("LocalPlayerController", "file not exist");
                    if (!ap7.n().r(C0)) {
                        if (playFrom != PlayFrom.AUTO_NEXT_BY_LOCK_FILE) {
                            h1();
                        }
                        zd0.d(k24.a(this.a), nn1.c(), null, new LocalPlayerController$handlePlayRequestInner$1(this, C0, null), 2, null);
                    }
                    return;
                }
            }
            if (cb6.j(this.f, this.e)) {
                m1();
                List list = this.e;
                cr3.c(list);
                MediaSessionCompat.QueueItem queueItem = (MediaSessionCompat.QueueItem) list.get(this.f);
                if (B0() != null) {
                    this.i = null;
                    bundle = this.j;
                } else {
                    this.j = null;
                    bundle = this.i;
                }
                if (bundle == null) {
                    bundle = new Bundle();
                }
                Bundle bundle2 = bundle;
                MediaSessionCompat mediaSessionCompat4 = this.d;
                if (mediaSessionCompat4 == null) {
                    cr3.w("mSession");
                } else {
                    mediaSessionCompat = mediaSessionCompat4;
                }
                l0(bundle2, mediaSessionCompat.getController().getMetadata());
                this.m.g(queueItem, z, j, bundle2, z2, this.k, z3);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // o.pc3
    public void U() {
        if (this.m.getState() == 2) {
            onPlay();
        } else {
            onPause();
        }
    }

    public final void U0(String str) {
        int state = this.m.getState();
        ProductionEnv.d("LocalPlayerController", "handleStopRequest: mState=" + state + " error=" + str);
        this.m.stop(true);
        w1(this, str, false, 2, null);
        this.l = false;
        O();
    }

    public final boolean W0(long j) {
        if (j != DefaultPlaylist.ALL_VAULT_VIDEOS.getId() && j != DefaultPlaylist.ALL_VAULT_AUDIOS.getId()) {
            return false;
        }
        return true;
    }

    public final boolean X0() {
        String C0 = C0();
        if (TextUtils.isEmpty(C0)) {
            return false;
        }
        try {
            return !di2.v(C0);
        } catch (Throwable unused) {
            return false;
        }
    }

    public final rx.c Y0(long j) {
        final int i;
        if (j == DefaultPlaylist.ALL_VAULT_AUDIOS.getId()) {
            i = 2;
        } else {
            i = 1;
        }
        rx.c Q = this.b.Q(j);
        rx.d dVar = q18.b;
        rx.c x0 = Q.x0(dVar);
        rx.c g = tm6.g(null, new tu2() { // from class: com.snaptube.premium.localplay.LocalPlayerController$loadLockPlaylist$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @Nullable
            public final List<m84> invoke() {
                return LockerManager.a.e(i);
            }
        }, 1, null);
        final LocalPlayerController$loadLockPlaylist$2 localPlayerController$loadLockPlaylist$2 = new jv2() { // from class: com.snaptube.premium.localplay.LocalPlayerController$loadLockPlaylist$2

            /* loaded from: classes4.dex */
            public static final class a implements Comparator {
                public final /* synthetic */ Map a;

                public a(Map map) {
                    this.a = map;
                }

                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    String str;
                    Map map = this.a;
                    IMediaFile f = ((qe3) obj).f();
                    String str2 = null;
                    if (f != null) {
                        str = f.z();
                    } else {
                        str = null;
                    }
                    Integer num = (Integer) map.get(str);
                    Map map2 = this.a;
                    IMediaFile f2 = ((qe3) obj2).f();
                    if (f2 != null) {
                        str2 = f2.z();
                    }
                    return fx0.a(num, (Integer) map2.get(str2));
                }
            }

            @Override // o.jv2
            public final IPlaylist invoke(IPlaylist iPlaylist, @Nullable List<m84> list) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (list != null) {
                    int i2 = 0;
                    for (Object obj : list) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            vu0.s();
                        }
                        linkedHashMap.put(((m84) obj).b(), Integer.valueOf(i2));
                        i2 = i3;
                    }
                }
                List f = iPlaylist.f();
                cr3.e(f, "playlist.playlistItems");
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : f) {
                    qe3 qe3Var = (qe3) obj2;
                    IMediaFile f2 = qe3Var.f();
                    if (di2.v(f2 != null ? f2.z() : null)) {
                        IMediaFile f3 = qe3Var.f();
                        if (linkedHashMap.containsKey(f3 != null ? f3.z() : null)) {
                            arrayList.add(obj2);
                        }
                    }
                }
                iPlaylist.c(CollectionsKt___CollectionsKt.z0(arrayList, new a(linkedHashMap)));
                return iPlaylist;
            }
        };
        rx.c x02 = rx.c.S0(x0, g, new qu2() { // from class: o.i64
            @Override // o.qu2
            public final Object a(Object obj, Object obj2) {
                IPlaylist Z0;
                Z0 = LocalPlayerController.Z0(jv2.this, obj, obj2);
                return Z0;
            }
        }).x0(dVar);
        cr3.e(x02, "mediaType = if (playlist…beOn(Threads.dbScheduler)");
        return x02;
    }

    @Override // o.ps5.a
    public void a(ExoPlaybackException exoPlaybackException) {
        cr3.f(exoPlaybackException, NotificationCompat.CATEGORY_ERROR);
        int i = exoPlaybackException.type;
        String str = null;
        w1(this, "MediaPlayer error " + i, false, 2, null);
        if (exoPlaybackException.type == 0) {
            str = N0(R.string.error_msg_format_not_supported);
        } else if (!di2.v(C0())) {
            str = N0(R.string.error_msg_file_not_exists);
        }
        if (str != null) {
            q48.h(this.a, str);
        }
    }

    public final rx.c a1(long j) {
        if (W0(j)) {
            return Y0(j);
        }
        rx.c D0 = D0(j);
        cr3.e(D0, "{\n      getFilesPlaylist(playlistId)\n    }");
        return D0;
    }

    public final void b1(String str, MusicArtwork musicArtwork) {
        qe3 L0;
        MediaMetadataCompat.Builder f;
        String str2;
        MediaSessionCompat.QueueItem z0 = z0();
        if (z0 == null || !TextUtils.equals(String.valueOf(z0.getDescription().getMediaId()), str) || (L0 = L0(str, this.g)) == null || (f = cb6.f(L0)) == null) {
            return;
        }
        Bitmap b2 = musicArtwork.b();
        MediaSessionCompat mediaSessionCompat = null;
        if (b2 != null) {
            f.putBitmap("snaptube_custom_original_icon_bitmap", b2);
            k65 k65Var = this.c;
            IMediaFile f2 = L0.f();
            if (f2 != null) {
                str2 = f2.z();
            } else {
                str2 = null;
            }
            k65Var.a(str2, b2);
        }
        MediaSessionCompat mediaSessionCompat2 = this.d;
        if (mediaSessionCompat2 == null) {
            cr3.w("mSession");
            mediaSessionCompat2 = null;
        }
        if (mediaSessionCompat2.getController().getMetadata() != null) {
            MediaSessionCompat mediaSessionCompat3 = this.d;
            if (mediaSessionCompat3 == null) {
                cr3.w("mSession");
                mediaSessionCompat3 = null;
            }
            MediaMetadataCompat metadata = mediaSessionCompat3.getController().getMetadata();
            cr3.e(metadata, "mSession.controller.metadata");
            int f3 = (int) yl4.f(metadata);
            if (f3 > 0) {
                f.putLong(MediaMetadataCompat.METADATA_KEY_DURATION, f3);
            }
        }
        MediaMetadataCompat build = f.build();
        cr3.e(build, "meta");
        ProductionEnv.d("LocalPlayerController", "[onFetchMusicArtworkComplete] Updating metadata for mediaId= " + str + ", duration = " + yl4.f(build));
        MediaSessionCompat mediaSessionCompat4 = this.d;
        if (mediaSessionCompat4 == null) {
            cr3.w("mSession");
        } else {
            mediaSessionCompat = mediaSessionCompat4;
        }
        mediaSessionCompat.setMetadata(build);
    }

    @Override // o.ps5.a
    public void c(int i) {
        String str;
        ProductionEnv.d("LocalPlayerController", "onPlaybackStatusChanged: " + i);
        this.q = i;
        if (i != 3 && i != 6) {
            str = null;
        } else {
            String A0 = A0();
            this.s = A0;
            if (this.k) {
                this.t = A0;
                if (!TextUtils.isEmpty(A0)) {
                    Config.U5(this.t);
                }
            }
            str = this.s;
        }
        x1(str);
        w1(this, null, false, 2, null);
        if (i != 0 && i != 1 && i != 2) {
            if (i == 3 || i == 6 || i == 8) {
                com.snaptube.premium.action.e.a = true;
                return;
            }
            return;
        }
        com.snaptube.premium.action.e.a = false;
        f1(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e1(com.snaptube.musicPlayer.PlayFrom r10) {
        /*
            r9 = this;
            r0 = 0
            r9.h = r0
            r9.v = r0
            java.util.List r1 = r9.e
            if (r1 == 0) goto L28
            o.cr3.c(r1)
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L13
            goto L28
        L13:
            int r1 = r9.f
            java.util.List r2 = r9.e
            o.cr3.c(r2)
            int r2 = r2.size()
            if (r1 >= r2) goto L24
            int r1 = r9.f
            if (r1 >= 0) goto L2b
        L24:
            r1 = 0
            r9.f = r1
            goto L2b
        L28:
            r1 = -1
            r9.f = r1
        L2b:
            int r1 = r9.f
            java.util.List r2 = r9.e
            boolean r1 = o.cb6.j(r1, r2)
            if (r1 == 0) goto L4d
            o.ps5 r0 = r9.m
            boolean r0 = r0.b()
            if (r0 == 0) goto L50
            r9.m0()
            r7 = 8
            r8 = 0
            r2 = 1
            r4 = 1
            r5 = 0
            r1 = r9
            r3 = r10
            R0(r1, r2, r3, r4, r5, r7, r8)
            goto L50
        L4d:
            r9.U0(r0)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.localplay.LocalPlayerController.e1(com.snaptube.musicPlayer.PlayFrom):void");
    }

    public final void f1(int i) {
        if (i == 2) {
            ps5 ps5Var = this.m;
            ps5Var.i(ps5Var.getCurrentPosition());
        }
    }

    public final void g1() {
        qr7 qr7Var = this.w;
        if (qr7Var != null) {
            cr3.c(qr7Var);
            if (!qr7Var.isUnsubscribed()) {
                return;
            }
        }
        this.w = sn4.a.a().v0(new e());
    }

    public final void h1() {
        q48.e(this.a, R.string.error_msg_file_not_exists);
    }

    public final void i1(boolean z) {
        int i;
        PlayFrom playFrom;
        this.h = null;
        this.v = null;
        if (z) {
            i = -1;
        } else {
            i = 1;
        }
        if (this.k && Config.S0() == PlayMode.RANDOM) {
            this.f = H0();
        } else {
            this.f += i;
        }
        List list = this.e;
        if (list != null && !list.isEmpty()) {
            int i2 = this.f;
            List list2 = this.e;
            cr3.c(list2);
            if (i2 >= list2.size()) {
                this.f = 0;
            } else if (this.f < 0) {
                List list3 = this.e;
                cr3.c(list3);
                this.f = list3.size() - 1;
            }
        } else {
            this.f = -1;
        }
        if (cb6.j(this.f, this.e)) {
            if (z) {
                playFrom = PlayFrom.ON_SKIP_TO_PREVIOUS;
            } else {
                playFrom = PlayFrom.ON_SKIP_TO_NEXT;
            }
            R0(this, true, playFrom, false, 0L, 12, null);
            return;
        }
        U0(null);
    }

    public final void j1() {
        zr7.a(this.w);
    }

    public final void k1() {
        qr7 qr7Var = this.f444o;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
        rx.c b0 = RxBus.d().c(9).b0();
        final LocalPlayerController$subscribePlaylist$1 localPlayerController$subscribePlaylist$1 = new LocalPlayerController$subscribePlaylist$1(this);
        rx.c W = b0.F(new pu2() { // from class: o.l64
            @Override // o.pu2
            public final Object call(Object obj) {
                rx.c l1;
                l1 = LocalPlayerController.l1(vu2.this, obj);
                return l1;
            }
        }).W(yh.c());
        cr3.e(W, "private fun subscribePla…WN)\n        }\n      }\n  }");
        this.f444o = ObservableKt.i(W, new vu2() { // from class: com.snaptube.premium.localplay.LocalPlayerController$subscribePlaylist$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Pair) obj);
                return dd8.a;
            }

            /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
                if (r5 == null) goto L19;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void invoke(kotlin.Pair<? extends com.snaptube.media.model.IPlaylist, ? extends com.wandoujia.base.utils.RxBus.d> r5) {
                /*
                    r4 = this;
                    java.lang.Object r0 = r5.getFirst()
                    com.snaptube.media.model.IPlaylist r0 = (com.snaptube.media.model.IPlaylist) r0
                    java.lang.Object r5 = r5.getSecond()
                    com.wandoujia.base.utils.RxBus$d r5 = (com.wandoujia.base.utils.RxBus.d) r5
                    com.snaptube.premium.localplay.LocalPlayerController r1 = com.snaptube.premium.localplay.LocalPlayerController.this
                    boolean r1 = com.snaptube.premium.localplay.LocalPlayerController.b0(r1)
                    java.lang.StringBuilder r2 = new java.lang.StringBuilder
                    r2.<init>()
                    java.lang.String r3 = "isPlayingBroken :"
                    r2.append(r3)
                    r2.append(r1)
                    java.lang.String r2 = r2.toString()
                    java.lang.String r3 = "LocalPlayerController"
                    com.snaptube.util.ProductionEnv.d(r3, r2)
                    if (r0 == 0) goto L2f
                    com.snaptube.premium.localplay.LocalPlayerController r2 = com.snaptube.premium.localplay.LocalPlayerController.this
                    com.snaptube.premium.localplay.LocalPlayerController.j0(r2, r0)
                L2f:
                    com.snaptube.premium.localplay.LocalPlayerController r0 = com.snaptube.premium.localplay.LocalPlayerController.this
                    boolean r0 = com.snaptube.premium.localplay.LocalPlayerController.S(r0)
                    if (r0 == 0) goto L50
                    if (r1 == 0) goto L50
                    com.snaptube.premium.localplay.LocalPlayerController r0 = com.snaptube.premium.localplay.LocalPlayerController.this
                    if (r5 == 0) goto L4b
                    java.lang.Object r5 = r5.e
                    if (r5 == 0) goto L4b
                    boolean r1 = r5 instanceof com.snaptube.musicPlayer.PlayFrom
                    if (r1 == 0) goto L46
                    goto L47
                L46:
                    r5 = 0
                L47:
                    com.snaptube.musicPlayer.PlayFrom r5 = (com.snaptube.musicPlayer.PlayFrom) r5
                    if (r5 != 0) goto L4d
                L4b:
                    com.snaptube.musicPlayer.PlayFrom r5 = com.snaptube.musicPlayer.PlayFrom.UNKNOWN
                L4d:
                    com.snaptube.premium.localplay.LocalPlayerController.f0(r0, r5)
                L50:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.localplay.LocalPlayerController$subscribePlaylist$2.invoke(kotlin.Pair):void");
            }
        });
    }

    public final void l0(Bundle bundle, MediaMetadataCompat mediaMetadataCompat) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        com.snaptube.premium.preview.log.b.a.a(linkedHashMap, mediaMetadataCompat);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof Integer) {
                bundle.putInt((String) entry.getKey(), ((Number) value).intValue());
            } else if (value instanceof String) {
                bundle.putString((String) entry.getKey(), (String) value);
            } else if (value instanceof Boolean) {
                bundle.putBoolean((String) entry.getKey(), ((Boolean) value).booleanValue());
            } else if (value instanceof Long) {
                bundle.putLong((String) entry.getKey(), ((Number) value).longValue());
            }
        }
    }

    public final void m0() {
        MediaSessionCompat.QueueItem queueItem;
        MediaDescriptionCompat description;
        Bundle extras;
        if (cb6.j(this.f, this.e)) {
            List list = this.e;
            if (list != null) {
                queueItem = (MediaSessionCompat.QueueItem) list.get(this.f);
            } else {
                queueItem = null;
            }
            if (queueItem != null && (description = queueItem.getDescription()) != null && (extras = description.getExtras()) != null) {
                extras.putLong("MEDIA_EXTRA_LAST_PLAYING_POS", this.r);
            }
        }
    }

    public final void m1() {
        if (!cb6.j(this.f, this.e)) {
            ProductionEnv.errorLog("LocalPlayerController", "Can't retrieve current metadata.");
            o0();
            return;
        }
        MediaSessionCompat.QueueItem z0 = z0();
        if (z0 == null) {
            return;
        }
        String mediaId = z0.getDescription().getMediaId();
        Uri mediaUri = z0.getDescription().getMediaUri();
        if (mediaId != null) {
            o1();
        } else if (mediaUri != null) {
            p1();
        }
    }

    public final Bundle n0() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("IS_MUSIC_PLAYLIST", this.k);
        bundle.putBoolean("IS_PLAYBACK_COMPLETED", this.m.a());
        return bundle;
    }

    public final void n1(long j) {
        MediaSessionCompat mediaSessionCompat = this.d;
        MediaSessionCompat mediaSessionCompat2 = null;
        if (mediaSessionCompat == null) {
            cr3.w("mSession");
            mediaSessionCompat = null;
        }
        MediaMetadataCompat metadata = mediaSessionCompat.getController().getMetadata();
        if (metadata != null && j != yl4.f(metadata)) {
            MediaMetadataCompat build = new MediaMetadataCompat.Builder(metadata).putLong(MediaMetadataCompat.METADATA_KEY_DURATION, j).build();
            ProductionEnv.d("LocalPlayerController", "[onFetchMusicArtworkComplete] Updating metadata duration = " + j);
            MediaSessionCompat mediaSessionCompat3 = this.d;
            if (mediaSessionCompat3 == null) {
                cr3.w("mSession");
            } else {
                mediaSessionCompat2 = mediaSessionCompat3;
            }
            mediaSessionCompat2.setMetadata(build);
        }
    }

    public final void o0() {
        ProductionEnv.d("LocalPlayerController", "clearMeta and currentIndex");
        MediaSessionCompat mediaSessionCompat = this.d;
        if (mediaSessionCompat == null) {
            cr3.w("mSession");
            mediaSessionCompat = null;
        }
        mediaSessionCompat.setMetadata(null);
        this.f = -1;
    }

    public final void o1() {
        String mediaId;
        qe3 L0;
        MediaMetadataCompat.Builder f;
        if (!cb6.j(this.f, this.e)) {
            ProductionEnv.errorLog("LocalPlayerController", "Can't retrieve current metadata.");
            return;
        }
        MediaSessionCompat.QueueItem z0 = z0();
        if (z0 == null || (L0 = L0((mediaId = z0.getDescription().getMediaId()), this.g)) == null || (f = cb6.f(L0)) == null) {
            return;
        }
        MediaMetadataCompat build = f.build();
        MediaSessionCompat mediaSessionCompat = this.d;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (mediaSessionCompat == null) {
            cr3.w("mSession");
            mediaSessionCompat = null;
        }
        MediaMetadataCompat metadata = mediaSessionCompat.getController().getMetadata();
        if (metadata == null || TextUtils.equals(mediaId, yl4.k(metadata))) {
            mediaMetadataCompat = metadata;
        }
        ProductionEnv.d("LocalPlayerController", "[updateMetadata] Updating metadata for mediaId = " + mediaId);
        cr3.e(build, "meta");
        z1(build, mediaMetadataCompat);
        if (this.k) {
            s0(mediaId);
        }
    }

    @Override // o.ps5.a
    public void onCompletion() {
        String str = this.s;
        if (str != null) {
            pm4.h(str, 0L);
        }
        if (this.k) {
            U0(null);
        } else {
            w1(this, null, false, 2, null);
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onCustomAction(String str, Bundle bundle) {
        if (cr3.a(str, "play_next")) {
            i1(false);
        } else if (cr3.a(str, "play_previous")) {
            i1(true);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        ProductionEnv.d("LocalPlayerController", "onDestroy");
        j1();
        MediaSessionCompat mediaSessionCompat = null;
        x1(null);
        U0(null);
        F0().K();
        zr7.a(this.f444o);
        zr7.a(this.n);
        MediaSessionCompat mediaSessionCompat2 = this.d;
        if (mediaSessionCompat2 == null) {
            cr3.w("mSession");
            mediaSessionCompat2 = null;
        }
        mediaSessionCompat2.setActive(false);
        MediaSessionCompat mediaSessionCompat3 = this.d;
        if (mediaSessionCompat3 == null) {
            cr3.w("mSession");
        } else {
            mediaSessionCompat = mediaSessionCompat3;
        }
        mediaSessionCompat.release();
        this.m.onDestroy();
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback, o.pc3
    public void onPause() {
        int state = this.m.getState();
        ProductionEnv.d("LocalPlayerController", "pause. current state=" + state);
        this.h = null;
        this.v = null;
        O0();
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback, o.pc3
    public void onPlay() {
        ProductionEnv.d("LocalPlayerController", "play");
        this.h = null;
        this.v = null;
        List list = this.e;
        if (list != null && (!list.isEmpty())) {
            R0(this, this.m.a(), PlayFrom.ON_PLAY, false, 0L, 12, null);
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onPlayFromMediaId(String str, Bundle bundle) {
        boolean z;
        boolean z2;
        cr3.f(str, "mediaId");
        if (bundle != null) {
            z = bundle.getBoolean("EXTRA_PLAY_WHEN_READY", true);
        } else {
            z = true;
        }
        long j = 0;
        if (bundle != null) {
            j = bundle.getLong("play_start_position", 0L);
        }
        long j2 = j;
        ProductionEnv.d("LocalPlayerController", "playFromMediaId mediaId:" + str + "  extras=" + bundle + ", playWhenReady: " + z);
        this.h = null;
        this.i = bundle;
        int e2 = cb6.e(this.e, str);
        if (e2 >= 0) {
            if (this.f != e2) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.f = e2;
            P0(z2, PlayFrom.ON_PLAY_FROM_MEDIA_ID, z, j2);
            return;
        }
        try {
            long parseLong = Long.parseLong(str);
            U0(null);
            o0();
            p0();
            qr7 qr7Var = this.z;
            if (qr7Var != null) {
                qr7Var.unsubscribe();
            }
            rx.c w = this.b.w(parseLong);
            final LocalPlayerController$onPlayFromMediaId$1 localPlayerController$onPlayFromMediaId$1 = new vu2() { // from class: com.snaptube.premium.localplay.LocalPlayerController$onPlayFromMediaId$1
                @Override // o.vu2
                public final Boolean invoke(qe3 qe3Var) {
                    boolean z3;
                    if (qe3Var != null) {
                        IMediaFile f = qe3Var.f();
                        if (di2.v(f != null ? f.z() : null)) {
                            z3 = true;
                            return Boolean.valueOf(z3);
                        }
                    }
                    z3 = false;
                    return Boolean.valueOf(z3);
                }
            };
            rx.c C = w.C(new pu2() { // from class: o.e64
                @Override // o.pu2
                public final Object call(Object obj) {
                    Boolean c1;
                    c1 = LocalPlayerController.c1(vu2.this, obj);
                    return c1;
                }
            });
            final LocalPlayerController$onPlayFromMediaId$2 localPlayerController$onPlayFromMediaId$2 = new vu2() { // from class: com.snaptube.premium.localplay.LocalPlayerController$onPlayFromMediaId$2
                @Override // o.vu2
                public final lw5 invoke(qe3 qe3Var) {
                    lw5 lw5Var = new lw5();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(qe3Var);
                    lw5Var.c(arrayList);
                    lw5Var.B(qe3Var.A());
                    lw5Var.C(qe3Var.getPlaylistId());
                    IMediaFile f = qe3Var.f();
                    lw5Var.e(f != null ? f.getMediaType() : 0);
                    return lw5Var;
                }
            };
            this.z = C.S(new pu2() { // from class: o.f64
                @Override // o.pu2
                public final Object call(Object obj) {
                    lw5 d1;
                    d1 = LocalPlayerController.d1(vu2.this, obj);
                    return d1;
                }
            }).x0(q18.b).W(yh.c()).v0(new d(str, this));
        } catch (NumberFormatException unused) {
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onPlayFromSearch(String str, Bundle bundle) {
        cr3.f(str, "query");
        ProductionEnv.d("LocalPlayerController", "playFromSearch  query=" + str + " extras=" + bundle);
        this.h = null;
        this.v = null;
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onPlayFromUri(Uri uri, Bundle bundle) {
        String str;
        int i;
        cr3.f(uri, "uri");
        ProductionEnv.d("LocalPlayerController", "onPlayFromUri uri:" + uri + "  extras=" + bundle);
        try {
            str = this.a.getContentResolver().getType(uri);
        } catch (Exception unused) {
            str = null;
        }
        if (ws4.i(str)) {
            i = 3;
        } else if (ws4.e(str)) {
            i = 2;
        } else {
            return;
        }
        this.v = null;
        this.j = bundle;
        int d2 = cb6.d(this.e, uri);
        if (d2 >= 0) {
            this.f = d2;
            R0(this, false, PlayFrom.ON_PLAY_FROM_URI, false, 0L, 12, null);
            return;
        }
        U0(null);
        this.v = uri;
        y1(uri, i);
    }

    @Override // o.ps5.a
    public void onRenderedFirstFrame() {
        os5.a(this);
        MediaSessionCompat mediaSessionCompat = this.d;
        if (mediaSessionCompat == null) {
            cr3.w("mSession");
            mediaSessionCompat = null;
        }
        mediaSessionCompat.sendSessionEvent("first_frame_rendered", null);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onSeekTo(long j) {
        ProductionEnv.d("LocalPlayerController", "onSeekTo:" + j);
        this.h = null;
        this.v = null;
        this.m.j((int) j);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onServiceCreated() {
        w1(this, null, false, 2, null);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onSetPlaybackSpeed(float f) {
        this.m.l(f);
        w1(this, null, false, 2, null);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback, o.pc3
    public void onSkipToNext() {
        ProductionEnv.d("LocalPlayerController", "skipToNext");
        if (ai.e()) {
            lp2.a aVar = lp2.f;
            Context y = PhoenixApplication.y();
            cr3.e(y, "getAppContext()");
            if (aVar.a(y).e()) {
                i1(false);
                return;
            }
        }
        NavigationManager.Q(PhoenixApplication.y(), 1);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback, o.pc3
    public void onSkipToPrevious() {
        ProductionEnv.d("LocalPlayerController", "skipToPrevious");
        if (ai.e()) {
            lp2.a aVar = lp2.f;
            Context y = PhoenixApplication.y();
            cr3.e(y, "getAppContext()");
            if (aVar.a(y).e()) {
                i1(true);
                return;
            }
        }
        NavigationManager.Q(PhoenixApplication.y(), 2);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onSkipToQueueItem(long j) {
        ProductionEnv.d("LocalPlayerController", "OnSkipToQueueItem:" + j);
        this.h = null;
        this.v = null;
        List list = this.e;
        if (list != null && (!list.isEmpty())) {
            this.f = cb6.c(this.e, j);
            R0(this, true, PlayFrom.ON_SKIP_TO_QUEUE_ITEM, false, 0L, 12, null);
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback, o.pc3
    public void onStop() {
        int state = this.m.getState();
        ProductionEnv.d("LocalPlayerController", "stop. current state=" + state);
        this.h = null;
        this.v = null;
        U0(null);
    }

    public final void p0() {
        ProductionEnv.d("LocalPlayerController", "clearQueue");
        MediaSessionCompat mediaSessionCompat = this.d;
        MediaSessionCompat mediaSessionCompat2 = null;
        if (mediaSessionCompat == null) {
            cr3.w("mSession");
            mediaSessionCompat = null;
        }
        mediaSessionCompat.setQueue(vu0.j());
        this.e = vu0.j();
        this.k = false;
        MediaSessionCompat mediaSessionCompat3 = this.d;
        if (mediaSessionCompat3 == null) {
            cr3.w("mSession");
        } else {
            mediaSessionCompat2 = mediaSessionCompat3;
        }
        mediaSessionCompat2.setExtras(n0());
    }

    public final void p1() {
        Uri mediaUri;
        MediaMetadataCompat.Builder g;
        if (!cb6.j(this.f, this.e)) {
            ProductionEnv.errorLog("LocalPlayerController", "Can't retrieve current metadata.");
            return;
        }
        MediaSessionCompat.QueueItem z0 = z0();
        if (z0 == null || (mediaUri = z0.getDescription().getMediaUri()) == null || (g = cb6.g(mediaUri)) == null) {
            return;
        }
        MediaMetadataCompat build = g.build();
        MediaSessionCompat mediaSessionCompat = this.d;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (mediaSessionCompat == null) {
            cr3.w("mSession");
            mediaSessionCompat = null;
        }
        MediaMetadataCompat metadata = mediaSessionCompat.getController().getMetadata();
        if (metadata == null || cr3.a(mediaUri.toString(), yl4.n(metadata))) {
            mediaMetadataCompat = metadata;
        }
        ProductionEnv.d("LocalPlayerController", "[updateMetadata] Updating metadata for uri = " + mediaUri);
        cr3.e(build, "meta");
        z1(build, mediaMetadataCompat);
    }

    public final IPlaylist q0(IPlaylist iPlaylist, List list) {
        String str;
        CardViewModel.MediaType mediaType;
        CharSequence a2;
        String obj;
        Collections.sort(list, DownloadedTaskViewModel.j.a());
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int i = 0;
        for (Object obj2 : list) {
            int i2 = i + 1;
            if (i < 0) {
                vu0.s();
            }
            DownloadData downloadData = (DownloadData) obj2;
            String filePath = ((VideoMyThingsCardModel) downloadData.d()).q().n().getFilePath();
            Integer valueOf = Integer.valueOf(i);
            cr3.e(filePath, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
            linkedHashMap.put(filePath, valueOf);
            linkedHashMap2.put(filePath, downloadData.d());
            i = i2;
        }
        List f = iPlaylist.f();
        cr3.e(f, "playlist.playlistItems");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = f.iterator();
        while (true) {
            String str2 = null;
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            IMediaFile f2 = ((qe3) next).f();
            if (f2 != null) {
                str2 = f2.z();
            }
            if (linkedHashMap.containsKey(str2)) {
                arrayList.add(next);
            }
        }
        final jv2 jv2Var = new jv2() { // from class: com.snaptube.premium.localplay.LocalPlayerController$combinePlaylistFromTask$1$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // o.jv2
            @NotNull
            public final Integer invoke(qe3 qe3Var, qe3 qe3Var2) {
                int i3;
                Map<String, Integer> map = linkedHashMap;
                IMediaFile f3 = qe3Var2.f();
                Integer num = map.get(f3 != null ? f3.z() : null);
                if (num != null) {
                    Map<String, Integer> map2 = linkedHashMap;
                    int intValue = num.intValue();
                    IMediaFile f4 = qe3Var.f();
                    Integer num2 = map2.get(f4 != null ? f4.z() : null);
                    Integer valueOf2 = num2 != null ? Integer.valueOf(num2.intValue() - intValue) : null;
                    if (valueOf2 != null) {
                        i3 = valueOf2.intValue();
                        return Integer.valueOf(i3);
                    }
                }
                i3 = 0;
                return Integer.valueOf(i3);
            }
        };
        List<qe3> z0 = CollectionsKt___CollectionsKt.z0(arrayList, new Comparator() { // from class: o.d64
            @Override // java.util.Comparator
            public final int compare(Object obj3, Object obj4) {
                int r0;
                r0 = LocalPlayerController.r0(jv2.this, obj3, obj4);
                return r0;
            }
        });
        for (qe3 qe3Var : z0) {
            IMediaFile f3 = qe3Var.f();
            if (f3 != null) {
                str = f3.z();
            } else {
                str = null;
            }
            if (str != null) {
                cr3.e(str, "it.mediaFile?.path ?: return@onEach");
                VideoMyThingsCardModel videoMyThingsCardModel = (VideoMyThingsCardModel) linkedHashMap2.get(str);
                if (videoMyThingsCardModel != null) {
                    CardViewModel B = videoMyThingsCardModel.B();
                    if (B != null && (a2 = B.a(null)) != null && (obj = a2.toString()) != null && obj.length() > 0) {
                        IMediaFile f4 = qe3Var.f();
                        cr3.c(f4);
                        f4.d0(obj);
                    }
                    CardViewModel B2 = videoMyThingsCardModel.B();
                    if (B2 != null) {
                        mediaType = B2.getMediaType();
                    } else {
                        mediaType = null;
                    }
                    if (mediaType == null) {
                        mediaType = CardViewModel.MediaType.UNKNOWN;
                    } else {
                        cr3.e(mediaType, "model.cardViewModel?.med…ewModel.MediaType.UNKNOWN");
                    }
                    String d2 = com.snaptube.premium.model.a.d(mediaType, videoMyThingsCardModel.q().n());
                    if (d2 != null && d2.length() > 0) {
                        IMediaFile f5 = qe3Var.f();
                        cr3.c(f5);
                        f5.N(d2);
                    }
                }
            }
        }
        iPlaylist.c(z0);
        return iPlaylist;
    }

    public final void q1(IPlaylist iPlaylist) {
        this.g = iPlaylist;
        cr3.c(iPlaylist);
        long id = iPlaylist.getId();
        ProductionEnv.d("LocalPlayerController", "updatePlayList playlistId = " + id);
        cb6.a(this.g, new w3() { // from class: o.h64
            @Override // o.w3
            public final void call(Object obj) {
                LocalPlayerController.r1(LocalPlayerController.this, (List) obj);
            }
        });
    }

    public final void s0(String str) {
        String z;
        qr7 qr7Var;
        qe3 L0 = L0(str, this.g);
        if (L0 == null) {
            return;
        }
        if (TextUtils.equals(this.p, str) && (qr7Var = this.n) != null) {
            cr3.c(qr7Var);
            if (!qr7Var.isUnsubscribed()) {
                return;
            }
        }
        qr7 qr7Var2 = this.n;
        if (qr7Var2 != null) {
            cr3.c(qr7Var2);
            qr7Var2.unsubscribe();
        }
        this.p = null;
        IMediaFile f = L0.f();
        if (f == null || (z = f.z()) == null || this.c.b(z) != null) {
            return;
        }
        final long id = f.getId();
        this.p = str;
        this.n = rx.e.a(new e.c() { // from class: o.c64
            @Override // o.w3
            public final void call(Object obj) {
                LocalPlayerController.t0(id, (rc7) obj);
            }
        }).g(pu6.d()).c(yh.c()).f(new b(str));
    }

    public final synchronized void s1(final List list) {
        int size;
        int i;
        boolean z;
        try {
            List list2 = this.e;
            if (list2 == null) {
                size = 0;
            } else {
                cr3.c(list2);
                size = list2.size();
            }
            ProductionEnv.d("LocalPlayerController", "current queue size = " + size);
            if (list != null) {
                i = list.size();
            } else {
                i = 0;
            }
            ProductionEnv.d("LocalPlayerController", "new queue size = " + i);
            IPlaylist iPlaylist = this.g;
            cr3.c(iPlaylist);
            boolean z2 = true;
            if (iPlaylist.getType() == 2) {
                z = true;
            } else {
                z = false;
            }
            this.k = z;
            if (!TextUtils.isEmpty(this.h)) {
                int e2 = cb6.e(list, this.h);
                this.f = e2;
                ProductionEnv.d("LocalPlayerController", "waited item's index in new queue = " + e2);
                Bundle bundle = this.i;
                if (bundle != null) {
                    z2 = bundle.getBoolean("EXTRA_PLAY_WHEN_READY", true);
                }
                Bundle bundle2 = this.i;
                long j = 0;
                if (bundle2 != null) {
                    j = bundle2.getLong("play_start_position", 0L);
                }
                MediaSessionCompat mediaSessionCompat = null;
                this.h = null;
                this.v = null;
                u1(list);
                MediaSessionCompat mediaSessionCompat2 = this.d;
                if (mediaSessionCompat2 == null) {
                    cr3.w("mSession");
                } else {
                    mediaSessionCompat = mediaSessionCompat2;
                }
                mediaSessionCompat.setExtras(n0());
                if (this.f == -1) {
                    ProductionEnv.d("LocalPlayerController", "waited item is deleted");
                    v1("mediaId not find", false);
                } else {
                    P0(true, PlayFrom.ON_PLAY_FROM_MEDIA_ID, z2, j);
                }
            } else {
                q18.c(new Runnable() { // from class: o.j64
                    @Override // java.lang.Runnable
                    public final void run() {
                        LocalPlayerController.t1(LocalPlayerController.this, list);
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final pu2 u0() {
        return new pu2() { // from class: o.b64
            @Override // o.pu2
            public final Object call(Object obj) {
                IPlaylist v0;
                v0 = LocalPlayerController.v0((IPlaylist) obj);
                return v0;
            }
        };
    }

    public final void u1(List list) {
        this.e = list;
        MediaSessionCompat mediaSessionCompat = this.d;
        MediaSessionCompat mediaSessionCompat2 = null;
        if (mediaSessionCompat == null) {
            cr3.w("mSession");
            mediaSessionCompat = null;
        }
        mediaSessionCompat.setQueue(this.e);
        MediaSessionCompat mediaSessionCompat3 = this.d;
        if (mediaSessionCompat3 == null) {
            cr3.w("mSession");
        } else {
            mediaSessionCompat2 = mediaSessionCompat3;
        }
        mediaSessionCompat2.sendSessionEvent("update_playlist_queue", new Bundle());
    }

    public final void v1(String str, boolean z) {
        long j;
        ProductionEnv.v("LocalPlayerController", "updatePlaybackState, playback state=" + this.m.getState());
        if (!TextUtils.isEmpty(str) && z) {
            String C0 = C0();
            IMediaFile G0 = G0(A0());
            if (G0 != null) {
                xu5.d(this.k, C0, G0, str);
                if (this.k) {
                    pm4.g(A0());
                }
            }
        }
        if (this.m.isConnected()) {
            j = this.m.getCurrentPosition();
            this.r = j;
        } else {
            j = -1;
        }
        long j2 = j;
        PlaybackStateCompat.Builder actions = new PlaybackStateCompat.Builder().setActions(y0());
        int state = this.m.getState();
        MediaSessionCompat mediaSessionCompat = null;
        if (str != null) {
            actions.setErrorMessage(str);
            x1(null);
            state = 7;
        }
        actions.setState(state, j2, this.m.e(), SystemClock.elapsedRealtime());
        if (cb6.j(this.f, this.e)) {
            List list = this.e;
            cr3.c(list);
            actions.setActiveQueueItemId(((MediaSessionCompat.QueueItem) list.get(this.f)).getQueueId());
        }
        MediaSessionCompat mediaSessionCompat2 = this.d;
        if (mediaSessionCompat2 == null) {
            cr3.w("mSession");
            mediaSessionCompat2 = null;
        }
        mediaSessionCompat2.setPlaybackState(actions.build());
        MediaSessionCompat mediaSessionCompat3 = this.d;
        if (mediaSessionCompat3 == null) {
            cr3.w("mSession");
        } else {
            mediaSessionCompat = mediaSessionCompat3;
        }
        mediaSessionCompat.setExtras(n0());
        if (state != 3 && state != 2) {
            if (!this.k && state == 1) {
                o0();
            }
        } else {
            n1(this.m.getDuration());
        }
        if (this.k) {
            if (state == 2 || state == 3) {
                F0().G();
            }
        } else {
            F0().K();
        }
        if (state == 3 && !this.m.a()) {
            g1();
        } else {
            j1();
        }
    }

    public final pu2 w0() {
        return new pu2() { // from class: o.k64
            @Override // o.pu2
            public final Object call(Object obj) {
                IPlaylist x0;
                x0 = LocalPlayerController.x0((IPlaylist) obj);
                return x0;
            }
        };
    }

    public final void x1(String str) {
        if (!TextUtils.equals(str, this.u)) {
            this.u = str;
            PhoenixApplication.B().G().onNext(this.u);
        }
    }

    public final long y0() {
        List list = this.e;
        long j = 3076;
        if (list == null) {
            return 3076L;
        }
        cr3.c(list);
        if (list.isEmpty()) {
            return 3076L;
        }
        if (this.m.b()) {
            j = 3078;
        }
        List list2 = this.e;
        cr3.c(list2);
        if (!list2.isEmpty()) {
            j |= 48;
        }
        if (this.m.isCurrentWindowSeekable()) {
            return j | 256;
        }
        return j;
    }

    public final void y1(Uri uri, int i) {
        int size;
        boolean z;
        ProductionEnv.d("LocalPlayerController", "updateSession: uri: " + uri);
        List h = cb6.h(uri);
        cr3.e(h, "getPlayingQueue(uri)");
        List list = this.e;
        if (list == null) {
            size = 0;
        } else {
            cr3.c(list);
            size = list.size();
        }
        ProductionEnv.d("LocalPlayerController", "current queue size = " + size);
        int size2 = h.size();
        ProductionEnv.d("LocalPlayerController", "new queue size = " + size2);
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.k = z;
        Uri uri2 = this.v;
        MediaSessionCompat mediaSessionCompat = null;
        if (uri2 != null) {
            int d2 = cb6.d(h, uri2);
            this.f = d2;
            ProductionEnv.d("LocalPlayerController", "waited item's index in new queue = " + d2);
            this.v = null;
            u1(h);
            MediaSessionCompat mediaSessionCompat2 = this.d;
            if (mediaSessionCompat2 == null) {
                cr3.w("mSession");
            } else {
                mediaSessionCompat = mediaSessionCompat2;
            }
            mediaSessionCompat.setExtras(n0());
            if (this.f == -1) {
                ProductionEnv.d("LocalPlayerController", "waited item is deleted");
                return;
            } else {
                R0(this, true, PlayFrom.ON_PLAY_FROM_URI, false, 0L, 12, null);
                return;
            }
        }
        Uri B0 = B0();
        if (B0 != null) {
            int i2 = this.f;
            int d3 = cb6.d(h, B0);
            this.f = d3;
            ProductionEnv.d("LocalPlayerController", "current playing item's index in new queue = " + d3);
            if (this.f == -1) {
                ProductionEnv.d("LocalPlayerController", "current playing item is deleted, stop player");
                this.f = i2;
                onSkipToNext();
                U0(null);
            }
        }
        u1(h);
        if (this.f != -1) {
            m1();
            w1(this, null, false, 2, null);
        }
    }

    public final MediaSessionCompat.QueueItem z0() {
        if (cb6.j(this.f, this.e)) {
            List list = this.e;
            cr3.c(list);
            return (MediaSessionCompat.QueueItem) list.get(this.f);
        }
        return null;
    }

    public final void z1(MediaMetadataCompat mediaMetadataCompat, MediaMetadataCompat mediaMetadataCompat2) {
        long j;
        MediaMetadataCompat.Builder builder = new MediaMetadataCompat.Builder(mediaMetadataCompat);
        if (this.k && mediaMetadataCompat2 != null) {
            Bitmap e2 = yl4.e(mediaMetadataCompat2);
            if (e2 == null || e2.isRecycled()) {
                e2 = yl4.e(mediaMetadataCompat);
            }
            builder.putBitmap(MediaMetadataCompat.METADATA_KEY_DISPLAY_ICON, e2);
        }
        if (this.m.getState() == 3) {
            j = this.m.getDuration();
        } else {
            j = -1;
        }
        if (j <= 0 && mediaMetadataCompat2 != null) {
            j = yl4.f(mediaMetadataCompat2);
        }
        if (j > 0 && j != yl4.f(mediaMetadataCompat)) {
            builder.putLong(MediaMetadataCompat.METADATA_KEY_DURATION, j);
        }
        ProductionEnv.d("LocalPlayerController", "[updateSessionMetadata] duration = " + j);
        MediaSessionCompat mediaSessionCompat = this.d;
        if (mediaSessionCompat == null) {
            cr3.w("mSession");
            mediaSessionCompat = null;
        }
        mediaSessionCompat.setMetadata(builder.build());
    }
}
