package com.snaptube.premium.search.local;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.g;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.phoenix.card.models.CardViewModel;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.manager.SearchHistoryManager;
import com.snaptube.premium.search.SearchConst$SearchFrom;
import com.snaptube.premium.search.SearchConst$SearchType;
import com.snaptube.premium.search.local.LocalSearchAdapter;
import com.snaptube.taskManager.datasets.TaskInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.di2;
import o.e08;
import o.fz8;
import o.mx7;
import o.q48;
import o.ry6;
import o.ts7;
import o.tt1;
import o.vu0;
import o.vu2;
import o.z35;
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00018B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0010\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u00020\n2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\r¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\"\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\t\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\t\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010#J\u001f\u0010%\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\t\u001a\u00020!H\u0002¢\u0006\u0004\b%\u0010#J\u0019\u0010&\u001a\u0004\u0018\u00010\u00122\u0006\u0010\t\u001a\u00020!H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\t\u001a\u00020!H\u0002¢\u0006\u0004\b(\u0010#J\u001f\u0010*\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020)H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020,H\u0002¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020/H\u0002¢\u0006\u0004\b0\u00101J'\u00104\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00032\u0006\u00102\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u0018H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\n2\u0006\u00106\u001a\u00020\u0012H\u0002¢\u0006\u0004\b7\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R0\u0010A\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\n\u0018\u00010:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@¨\u0006B"}, d2 = {"Lcom/snaptube/premium/search/local/LocalSearchAdapter;", "Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter;", "Lo/ry6;", "Lcom/snaptube/premium/search/local/LocalSearchViewHolder;", "Lcom/snaptube/premium/search/local/LocalSearchFragment;", "fragment", "<init>", "(Lcom/snaptube/premium/search/local/LocalSearchFragment;)V", "holder", "item", "Lo/dd8;", "w", "(Lcom/snaptube/premium/search/local/LocalSearchViewHolder;Lo/ry6;)V", "", "", "payloads", SnapAdConstants.KEY_X, "(Lcom/snaptube/premium/search/local/LocalSearchViewHolder;Lo/ry6;Ljava/util/List;)V", "", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "C", "(Ljava/lang/String;)V", "v", "()V", "", RemoteConfigConstants$ResponseFieldKey.STATE, "B", "(Ljava/lang/String;I)V", "newData", "z", "(Ljava/util/List;)V", "Lo/tt1;", "bindHelper", "Lo/ry6$d;", o.a, "(Lo/tt1;Lo/ry6$d;)V", "t", "u", "A", "(Lo/ry6$d;)Ljava/lang/String;", TtmlNode.TAG_P, "Lo/ry6$e;", "s", "(Lcom/snaptube/premium/search/local/LocalSearchViewHolder;Lo/ry6$e;)V", "Lo/ry6$b;", "q", "(Lcom/snaptube/premium/search/local/LocalSearchViewHolder;Lo/ry6$b;)V", "Lo/ry6$c;", CampaignEx.JSON_KEY_AD_R, "(Lcom/snaptube/premium/search/local/LocalSearchViewHolder;Lo/ry6$c;)V", "queryString", "resId", "F", "(Lcom/snaptube/premium/search/local/LocalSearchViewHolder;Ljava/lang/String;I)V", "query", "D", "a", "Lcom/snaptube/premium/search/local/LocalSearchFragment;", "Lkotlin/Function1;", "b", "Lo/vu2;", "getSubActionClickListener", "()Lo/vu2;", "E", "(Lo/vu2;)V", "subActionClickListener", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nLocalSearchAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalSearchAdapter.kt\ncom/snaptube/premium/search/local/LocalSearchAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Any.kt\ncom/snaptube/ktx/AnyKt\n*L\n1#1,334:1\n1855#2:335\n1856#2:337\n1864#2,3:338\n1864#2,3:341\n1864#2,2:344\n1866#2:347\n8#3:336\n8#3:346\n*S KotlinDebug\n*F\n+ 1 LocalSearchAdapter.kt\ncom/snaptube/premium/search/local/LocalSearchAdapter\n*L\n96#1:335\n96#1:337\n265#1:338,3\n281#1:341,3\n288#1:344,2\n288#1:347\n102#1:336\n289#1:346\n*E\n"})
/* loaded from: classes4.dex */
public final class LocalSearchAdapter extends BaseMultiItemQuickAdapter<ry6, LocalSearchViewHolder> {
    public final LocalSearchFragment a;
    public vu2 b;

    /* loaded from: classes4.dex */
    public static final class a extends g.b {
        public final List a;
        public final List b;

        public a(List list, List list2) {
            cr3.f(list, "oldDataList");
            cr3.f(list2, "newDataList");
            this.a = list;
            this.b = list2;
        }

        @Override // androidx.recyclerview.widget.g.b
        public boolean areContentsTheSame(int i, int i2) {
            ry6 ry6Var = (ry6) this.a.get(i);
            ry6 ry6Var2 = (ry6) this.b.get(i2);
            if ((ry6Var instanceof ry6.e) && (ry6Var2 instanceof ry6.e)) {
                if (((ry6.e) ry6Var).c() == ((ry6.e) ry6Var2).c()) {
                    return true;
                }
                return false;
            } else if ((ry6Var instanceof ry6.b) && (ry6Var2 instanceof ry6.b)) {
                return cr3.a(((ry6.b) ry6Var).c(), ((ry6.b) ry6Var2).c());
            } else {
                if (!(ry6Var instanceof ry6.c) || !(ry6Var2 instanceof ry6.c)) {
                    return true;
                }
                return cr3.a(((ry6.c) ry6Var).c(), ((ry6.c) ry6Var2).c());
            }
        }

        @Override // androidx.recyclerview.widget.g.b
        public boolean areItemsTheSame(int i, int i2) {
            ry6 ry6Var = (ry6) this.a.get(i);
            ry6 ry6Var2 = (ry6) this.b.get(i2);
            if ((ry6Var instanceof ry6.d) && (ry6Var2 instanceof ry6.d)) {
                if (ry6Var.getItemType() != ry6Var2.getItemType() || !cr3.a(((ry6.d) ry6Var).f(), ((ry6.d) ry6Var2).f())) {
                    return false;
                }
                return true;
            } else if (ry6Var.getItemType() != ry6Var2.getItemType()) {
                return false;
            } else {
                return true;
            }
        }

        @Override // androidx.recyclerview.widget.g.b
        public int getNewListSize() {
            return this.b.size();
        }

        @Override // androidx.recyclerview.widget.g.b
        public int getOldListSize() {
            return this.a.size();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends ClickableSpan {
        public final /* synthetic */ String b;

        public b(String str) {
            this.b = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            cr3.f(view, "widget");
            LocalSearchAdapter.this.D(this.b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalSearchAdapter(LocalSearchFragment localSearchFragment) {
        super(null, 1, null);
        cr3.f(localSearchFragment, "fragment");
        this.a = localSearchFragment;
        addItemType(1, R.layout.item_search_header);
        addItemType(2, R.layout.item_downloaded_file);
        addItemType(3, R.layout.item_downloaded_file);
        addItemType(4, R.layout.item_downloaded_file);
        addItemType(5, R.layout.item_downloaded_file);
        addItemType(6, R.layout.item_search_empty);
        addItemType(7, R.layout.item_search_footer);
    }

    public static final void y(LocalSearchAdapter localSearchAdapter, ry6 ry6Var, View view) {
        cr3.f(localSearchAdapter, "this$0");
        cr3.f(ry6Var, "$item");
        vu2 vu2Var = localSearchAdapter.b;
        if (vu2Var != null) {
            vu2Var.invoke((ry6.d) ry6Var);
        }
    }

    public final String A(ry6.d dVar) {
        boolean z;
        String h = dVar.h();
        String c = dVar.c();
        TaskInfo i = dVar.i();
        if (i != null) {
            z = i.z;
        } else {
            z = false;
        }
        return com.snaptube.premium.model.a.f(h, c, z);
    }

    public final void B(String str, int i) {
        ry6.d dVar;
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        int i2 = 0;
        for (Object obj : getData()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                vu0.s();
            }
            ry6 ry6Var = (ry6) obj;
            String str2 = null;
            if (ry6Var instanceof ry6.d) {
                dVar = ry6Var;
            } else {
                dVar = null;
            }
            ry6.d dVar2 = dVar;
            if (dVar2 != null) {
                str2 = dVar2.h();
            }
            if (cr3.a(str2, str)) {
                ry6Var.b(i);
                notifyItemChanged(i2 + getHeaderLayoutCount(), Integer.valueOf(i));
            }
            i2 = i3;
        }
    }

    public final void C(String str) {
        String str2;
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        int i = -1;
        int i2 = 0;
        for (Object obj : new ArrayList(getData())) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                vu0.s();
            }
            ry6 ry6Var = (ry6) obj;
            if (ry6Var instanceof ry6.d) {
                ry6.d dVar = (ry6.d) ry6Var;
                IMediaFile g = dVar.g();
                String str3 = null;
                if (g != null) {
                    str2 = g.z();
                } else {
                    str2 = null;
                }
                if (!TextUtils.equals(str2, str)) {
                    TaskInfo i4 = dVar.i();
                    if (i4 != null) {
                        str3 = i4.i();
                    }
                    if (!TextUtils.equals(str3, str)) {
                    }
                }
                i = i2;
            }
            i2 = i3;
        }
        if (i >= 0) {
            remove(i);
        }
    }

    public final void D(String str) {
        if (!z35.B(getContext())) {
            q48.l(getContext(), R.string.no_network_tips2);
        } else if (!TextUtils.isEmpty(StringsKt__StringsKt.a1(str).toString())) {
            String e = ts7.a.e(str);
            SearchConst$SearchFrom searchConst$SearchFrom = SearchConst$SearchFrom.MY_FILES;
            if (!TextUtils.isEmpty(e)) {
                SearchHistoryManager.d().a(e);
                if (!fz8.a.b(getContext(), e, searchConst$SearchFrom.getFromKey())) {
                    NavigationManager.X0(getContext(), e, str, false, searchConst$SearchFrom.getFromKey(), null, true);
                    return;
                }
                return;
            }
            NavigationManager.G0(getContext(), str, SearchConst$SearchType.VIDEO.getTypeKey(), searchConst$SearchFrom.getFromKey());
            if (FragmentKt.d(this.a)) {
                this.a.onBackPressed();
            }
        }
    }

    public final void E(vu2 vu2Var) {
        this.b = vu2Var;
    }

    public final void F(LocalSearchViewHolder localSearchViewHolder, String str, int i) {
        String string = getContext().getString(i);
        cr3.e(string, "context.getString(resId)");
        int c0 = StringsKt__StringsKt.c0(string, "%s", 0, false, 6, null);
        int length = str.length();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) getContext().getString(i, str));
        int i2 = length + c0;
        spannableStringBuilder.setSpan(new b(str), c0, i2, 33);
        final int color = ContextCompat.getColor(getContext(), R.color.v5_accent_tertiary_color);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(color) { // from class: com.snaptube.premium.search.local.LocalSearchAdapter$setupOnlineText$foregroundColorSpan$1
            @Override // android.text.style.ForegroundColorSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                cr3.f(textPaint, "textPaint");
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
            }
        }, c0, i2, 33);
        spannableStringBuilder.setSpan(new StyleSpan(1), c0, i2, 33);
        TextView textView = (TextView) localSearchViewHolder.getView(R.id.tv_search_online);
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public final void o(tt1 tt1Var, ry6.d dVar) {
        if (dVar.i() == null) {
            return;
        }
        TaskInfo i = dVar.i();
        tt1Var.f(i.k);
        CardViewModel.MediaType mediaType = CardViewModel.MediaType.APK;
        tt1Var.g(mediaType);
        tt1Var.d(mediaType.toString());
        tt1Var.c(e08.m(i.d));
        tt1.b(tt1Var, mediaType, mx7.a(i).e().getIcon(), null, 4, null);
    }

    public final void p(tt1 tt1Var, ry6.d dVar) {
        if (dVar.g() == null && dVar.i() == null) {
            return;
        }
        tt1Var.f(dVar.j());
        CardViewModel.MediaType mediaType = CardViewModel.MediaType.AUDIO;
        tt1Var.g(mediaType);
        tt1Var.d(e08.q(dVar.d() * 1000));
        tt1Var.a(mediaType, A(dVar), dVar.h());
        tt1Var.c(e08.m(dVar.e()));
    }

    public final void q(LocalSearchViewHolder localSearchViewHolder, ry6.b bVar) {
        F(localSearchViewHolder, bVar.c(), R.string.myfiles_search_no_result);
    }

    public final void r(LocalSearchViewHolder localSearchViewHolder, ry6.c cVar) {
        F(localSearchViewHolder, cVar.c(), R.string.myfiles_search_no_found);
    }

    public final void s(LocalSearchViewHolder localSearchViewHolder, ry6.e eVar) {
        localSearchViewHolder.setText(R.id.tv_title, eVar.c());
    }

    public final void t(tt1 tt1Var, ry6.d dVar) {
        if (dVar.i() == null) {
            return;
        }
        TaskInfo i = dVar.i();
        tt1Var.f(i.k);
        CardViewModel.MediaType mediaType = CardViewModel.MediaType.IMAGE;
        tt1Var.g(mediaType);
        String C = di2.C(i.i());
        cr3.e(C, "getFileExtension(filePath)");
        String upperCase = C.toUpperCase(Locale.ROOT);
        cr3.e(upperCase, "toUpperCase(...)");
        tt1Var.d(upperCase);
        tt1Var.c(e08.m(i.d));
        tt1.b(tt1Var, mediaType, i.i(), null, 4, null);
    }

    public final void u(tt1 tt1Var, ry6.d dVar) {
        if (dVar.g() == null && dVar.i() == null) {
            return;
        }
        tt1Var.f(dVar.j());
        CardViewModel.MediaType mediaType = CardViewModel.MediaType.VIDEO;
        tt1Var.g(mediaType);
        tt1Var.a(mediaType, A(dVar), dVar.h());
        tt1Var.d(e08.q(dVar.d() * 1000));
        tt1Var.c(e08.m(dVar.e()));
    }

    public final void v() {
        int i = 0;
        for (Object obj : getData()) {
            int i2 = i + 1;
            if (i < 0) {
                vu0.s();
            }
            ((ry6) obj).b(0);
            notifyItemChanged(i + getHeaderLayoutCount(), 0);
            i = i2;
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: w */
    public void convert(LocalSearchViewHolder localSearchViewHolder, final ry6 ry6Var) {
        ry6.d dVar;
        ry6.e eVar;
        ry6.b bVar;
        cr3.f(localSearchViewHolder, "holder");
        cr3.f(ry6Var, "item");
        ry6.c cVar = null;
        if (ry6Var instanceof ry6.d) {
            dVar = (ry6.d) ry6Var;
        } else {
            dVar = null;
        }
        if (dVar != null) {
            tt1 tt1Var = new tt1(localSearchViewHolder);
            int itemType = dVar.getItemType();
            if (itemType != 2) {
                if (itemType != 3) {
                    if (itemType != 4) {
                        if (itemType == 5) {
                            o(tt1Var, dVar);
                        }
                    } else {
                        t(tt1Var, dVar);
                    }
                } else {
                    u(tt1Var, dVar);
                }
            } else {
                p(tt1Var, dVar);
            }
            localSearchViewHolder.updatePlayingState((ry6.d) ry6Var);
        }
        if (ry6Var instanceof ry6.e) {
            eVar = (ry6.e) ry6Var;
        } else {
            eVar = null;
        }
        if (eVar != null) {
            s(localSearchViewHolder, eVar);
        }
        if (ry6Var instanceof ry6.b) {
            bVar = (ry6.b) ry6Var;
        } else {
            bVar = null;
        }
        if (bVar != null) {
            q(localSearchViewHolder, bVar);
        }
        if (ry6Var instanceof ry6.c) {
            cVar = (ry6.c) ry6Var;
        }
        if (cVar != null) {
            r(localSearchViewHolder, cVar);
        }
        View viewOrNull = localSearchViewHolder.getViewOrNull(R.id.sub_action_button);
        if (viewOrNull != null) {
            viewOrNull.setOnClickListener(new View.OnClickListener() { // from class: o.n64
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LocalSearchAdapter.y(LocalSearchAdapter.this, ry6Var, view);
                }
            });
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: x */
    public void convert(LocalSearchViewHolder localSearchViewHolder, ry6 ry6Var, List list) {
        boolean a2;
        boolean a3;
        cr3.f(localSearchViewHolder, "holder");
        cr3.f(ry6Var, "item");
        cr3.f(list, "payloads");
        if (!(ry6Var instanceof ry6.d)) {
            return;
        }
        for (Object obj : list) {
            boolean z = true;
            if (cr3.a(obj, 3)) {
                a2 = true;
            } else {
                a2 = cr3.a(obj, 1);
            }
            if (a2) {
                a3 = true;
            } else {
                a3 = cr3.a(obj, 2);
            }
            if (!a3) {
                z = cr3.a(obj, 0);
            }
            if (z && localSearchViewHolder != null) {
                localSearchViewHolder.updatePlayingState((ry6.d) ry6Var);
            }
        }
    }

    public final void z(List list) {
        cr3.f(list, "newData");
        g.e b2 = g.b(new a(getData(), list));
        cr3.e(b2, "this");
        setDiffNewData(b2, CollectionsKt___CollectionsKt.M0(list));
    }
}
