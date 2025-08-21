package com.snaptube.premium.sites;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.snaptube.premium.R;
import com.wandoujia.mvc.BaseView;
import o.bv8;
/* loaded from: classes4.dex */
public class BookmarkView extends RelativeLayout implements BaseView {
    public ImageView a;
    public TextView b;
    public TextView c;
    public ImageView d;
    public View e;

    public BookmarkView(Context context) {
        super(context);
    }

    public static BookmarkView b(ViewGroup viewGroup) {
        return (BookmarkView) bv8.c(viewGroup, R.layout.bookmark_item);
    }

    public ImageView getAddView() {
        return this.d;
    }

    public ImageView getIconView() {
        return this.a;
    }

    public View getInfoView() {
        return this.e;
    }

    public TextView getSubTitleView() {
        return this.c;
    }

    public TextView getTitleView() {
        return this.b;
    }

    @Override // com.wandoujia.mvc.BaseView
    public View getView() {
        return this;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.a = (ImageView) findViewById(R.id.bookmark_icon);
        this.b = (TextView) findViewById(R.id.bookmark_title);
        this.c = (TextView) findViewById(R.id.tv_sub_title);
        this.d = (ImageView) findViewById(R.id.action_add_to_homepage);
        this.e = findViewById(R.id.ll_info);
    }

    public BookmarkView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BookmarkView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
