package com.phoenix.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.phoenix.view.button.StatefulButton;
import com.phoenix.view.button.SubActionButton;
import com.snaptube.premium.R;
import com.wandoujia.mvc.BaseView;
import o.x10;
/* loaded from: classes3.dex */
public class CardHeaderView extends LinearLayout implements BaseView {
    public a a;

    /* loaded from: classes3.dex */
    public static class a {
        public final ImageView a;
        public final TextView b;
        public final ImageView c;
        public final PairTextContainer d;
        public final x10 e;
        public final x10 f;
        public final x10 g;
        public final SubActionButton h;

        /* renamed from: com.phoenix.view.CardHeaderView$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public class C0348a implements x10 {
            public final /* synthetic */ StatefulButton a;

            public C0348a(StatefulButton statefulButton) {
                this.a = statefulButton;
            }

            @Override // com.wandoujia.mvc.BaseView
            public View getView() {
                return this.a;
            }

            @Override // o.x10
            public StatefulButton s() {
                return this.a;
            }
        }

        /* loaded from: classes3.dex */
        public class b implements x10 {
            public final /* synthetic */ StatefulButton a;

            public b(StatefulButton statefulButton) {
                this.a = statefulButton;
            }

            @Override // com.wandoujia.mvc.BaseView
            public View getView() {
                return this.a;
            }

            @Override // o.x10
            public StatefulButton s() {
                return this.a;
            }
        }

        /* loaded from: classes3.dex */
        public class c implements x10 {
            public final /* synthetic */ StatefulButton a;

            public c(StatefulButton statefulButton) {
                this.a = statefulButton;
            }

            @Override // com.wandoujia.mvc.BaseView
            public View getView() {
                return this.a;
            }

            @Override // o.x10
            public StatefulButton s() {
                return this.a;
            }
        }

        public a(ImageView imageView, TextView textView, ImageView imageView2, PairTextContainer pairTextContainer, StatefulButton statefulButton, StatefulButton statefulButton2, StatefulButton statefulButton3, SubActionButton subActionButton) {
            this.a = imageView;
            this.b = textView;
            this.c = imageView2;
            this.d = pairTextContainer;
            this.h = subActionButton;
            this.e = new C0348a(statefulButton);
            this.f = new b(statefulButton2);
            this.g = new c(statefulButton3);
        }
    }

    public CardHeaderView(Context context) {
        super(context);
    }

    public a getHolder() {
        return this.a;
    }

    @Override // com.wandoujia.mvc.BaseView
    public View getView() {
        return this;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        this.a = new a((ImageView) findViewById(R.id.cover_image), (TextView) findViewById(R.id.title_text), (ImageView) findViewById(R.id.title_arrow), (PairTextContainer) findViewById(R.id.details_container), (StatefulButton) findViewById(R.id.positive_button), (StatefulButton) findViewById(R.id.negative_button), (StatefulButton) findViewById(R.id.neutral_button), (SubActionButton) findViewById(R.id.more_action_button));
    }

    public CardHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
