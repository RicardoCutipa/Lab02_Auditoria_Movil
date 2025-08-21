package o;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.mixed_list.R$drawable;
import com.snaptube.mixed_list.R$id;
import com.snaptube.mixed_list.R$layout;
import com.snaptube.mixed_list.api.AnnotationEntry;
import com.snaptube.mixed_list.view.list.FlowLayout;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
/* loaded from: classes3.dex */
public class y53 extends wu4 {
    public Card m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public final Map f684o;
    public boolean p;
    public FlowLayout q;
    public List r;

    /* loaded from: classes3.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (y53.this.m != null && y53.this.m.action != null) {
                y53 y53Var = y53.this;
                Context context = view.getContext();
                y53 y53Var2 = y53.this;
                y53Var.S(context, y53Var2, y53Var2.m, y53.this.m.action);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements View.OnClickListener {
        public final /* synthetic */ View a;
        public final /* synthetic */ RotateAnimation b;

        public b(View view, RotateAnimation rotateAnimation) {
            this.a = view;
            this.b = rotateAnimation;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (y53.this.m != null) {
                y53.this.r0();
                if (this.a.getAnimation() == null) {
                    this.a.startAnimation(this.b);
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public class c implements View.OnClickListener {
        public final /* synthetic */ Card a;
        public final /* synthetic */ CardAnnotation b;

        public c(Card card, CardAnnotation cardAnnotation) {
            this.a = card;
            this.b = cardAnnotation;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String str = this.a.action;
            if (str != null) {
                try {
                    Intent parseUri = Intent.parseUri(str, 1);
                    parseUri.putExtra("key_select_movie_tab", y53.this.p);
                    if (((RxFragment) y53.this.d.get()).getArguments() != null) {
                        parseUri.putExtra("phoenix.intent.extra.SEARCH_TYPE", ((RxFragment) y53.this.d.get()).getArguments().getString("phoenix.intent.extra.SEARCH_TYPE"));
                        parseUri.putExtra("phoenix.intent.extra.EXTRA_SELECT_DEFAULT_TAB", ((RxFragment) y53.this.d.get()).getArguments().getString("phoenix.intent.extra.EXTRA_SELECT_DEFAULT_TAB"));
                        String string = ((RxFragment) y53.this.d.get()).getArguments().getString("phoenix.intent.extra.SEARCH_FROM");
                        if (!TextUtils.isEmpty(string)) {
                            parseUri.putExtra(IntentUtil.POS, string);
                        }
                        if (str.startsWith("intent:") && !y53.this.o0(str, this.b.stringValue)) {
                            parseUri.putExtra("phoenix.intent.extra.JUMP_TYPE", "intent_url");
                            parseUri.putExtra("phoenix.intent.extra.CONTENT_URL", str);
                        } else {
                            parseUri.putExtra("phoenix.intent.extra.JUMP_TYPE", "query_search");
                        }
                    }
                    str = parseUri.toUri(1);
                } catch (URISyntaxException e) {
                    e.printStackTrace();
                }
                y53.this.S(view.getContext(), y53.this, this.a, str);
            }
        }
    }

    public y53(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        this.f684o = new HashMap();
        this.r = new ArrayList();
        if (rxFragment.getArguments() != null) {
            this.p = rxFragment.getArguments().getBoolean("key_select_movie_tab");
        }
    }

    public static List q0(List list) {
        LinkedList linkedList = new LinkedList(list);
        TreeMap treeMap = new TreeMap();
        int size = linkedList.size();
        Iterator it2 = linkedList.iterator();
        while (it2.hasNext()) {
            Card card = (Card) it2.next();
            int f = ri0.f(card, 20101);
            if (f != -1) {
                it2.remove();
                treeMap.put(Integer.valueOf(f), card);
            }
        }
        Collections.shuffle(linkedList);
        for (int i = 0; i < size && !linkedList.isEmpty(); i++) {
            if (!treeMap.containsKey(Integer.valueOf(i))) {
                treeMap.put(Integer.valueOf(i), (Card) linkedList.removeFirst());
            }
        }
        return new LinkedList(treeMap.values());
    }

    @Override // o.wu4
    public boolean R(Context context, wu4 wu4Var, Card card, Intent intent) {
        return wu4Var.U().g0(context, card, intent);
    }

    @Override // o.wu4
    public boolean S(Context context, wu4 wu4Var, Card card, String str) {
        return R(context, wu4Var, card, dq3.b(str));
    }

    @Override // o.wu4, o.xc3
    public void m(Card card) {
        if (this.n && card != null) {
            this.m = card;
            r0();
            this.n = false;
            d0(card, this.f684o);
            p0();
        }
    }

    public final void n0(Card card) {
        View inflate = LayoutInflater.from(this.q.getContext()).inflate(R$layout.hot_query_flow_item, (ViewGroup) this.q, false);
        TextView textView = (TextView) inflate.findViewById(R$id.tv_hot_query);
        ImageView imageView = (ImageView) inflate.findViewById(R$id.iv_hot_query);
        CardAnnotation c2 = ri0.c(card, 20016);
        if (c2 == null) {
            return;
        }
        textView.setText(c2.stringValue);
        CardAnnotation c3 = ri0.c(card, 20104);
        if (c3 != null && GlobalConfig.isHotSearchIconEnable()) {
            String str = c3.stringValue;
            str.hashCode();
            if (!str.equals("hot")) {
                if (!str.equals("new")) {
                    CardAnnotation c4 = ri0.c(card, 20006);
                    if (c4 != null && c4.stringValue != null) {
                        imageView.setVisibility(0);
                        lj3.b(imageView).u(c4.stringValue).q(imageView);
                    }
                } else {
                    imageView.setVisibility(0);
                    imageView.setImageResource(R$drawable.ic_tag_new);
                }
            } else {
                imageView.setVisibility(0);
                imageView.setImageResource(R$drawable.ic_tag_hot);
            }
        }
        int i = com.snaptube.ui.library.R$drawable.shape_corner_12dp_gray_weak;
        if (ri0.I(card)) {
            i = com.snaptube.premium.base.ui.R$drawable.bg_flow_item_hightlight;
        }
        inflate.setBackgroundResource(i);
        textView.setTypeface(textView.getTypeface(), ri0.A(card));
        inflate.setOnClickListener(new c(card, c2));
        this.q.addView(inflate);
        List list = this.r;
        list.add("<" + c2.stringValue + ">");
    }

    public final boolean o0(String str, String str2) {
        Intent b2 = dq3.b(str);
        if (b2 == null || b2.getData() == null) {
            return false;
        }
        String path = b2.getData().getPath();
        String queryParameter = b2.getData().getQueryParameter("q");
        if (!"/tab/search".equals(path) || !str2.equals(queryParameter)) {
            return false;
        }
        return true;
    }

    public final void p0() {
        if (this.r.isEmpty()) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : this.r) {
            sb.append(str);
        }
        new ReportPropertyBuilder().setEventName("Search").setAction("searches_exposure").setProperty("query", sb).setProperty("from", "youtube_search_hot").reportEvent();
    }

    public final void r0() {
        List<Card> list = this.m.subcard;
        if (list != null && list.size() > 0) {
            this.q.removeAllViews();
            for (Card card : q0(new ArrayList(this.m.subcard))) {
                n0(card);
            }
        }
    }

    @Override // o.xc3
    public void s(int i, View view) {
        LinkedList<AnnotationEntry> linkedList = new LinkedList();
        linkedList.add(new AnnotationEntry(R$id.name, 20005, AnnotationEntry.AnnotationValueType.STRING));
        for (AnnotationEntry annotationEntry : linkedList) {
            View findViewById = view.findViewById(annotationEntry.b);
            if (findViewById != null) {
                this.f684o.put(findViewById, annotationEntry);
            }
        }
        view.setOnClickListener(new a());
        View findViewById2 = view.findViewById(R$id.lucky_shot_loading);
        if (findViewById2 != null) {
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 359.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
            rotateAnimation.setRepeatCount(1);
            rotateAnimation.setDuration(500L);
            findViewById2.setOnClickListener(new b(findViewById2, rotateAnimation));
        }
        this.n = true;
        FlowLayout flowLayout = (FlowLayout) view.findViewById(R$id.hot_queries_flow_layout);
        this.q = flowLayout;
        flowLayout.setMaxLines(1);
        this.q.setLayoutDirection(ib8.h(view) ? 1 : 0);
    }
}
