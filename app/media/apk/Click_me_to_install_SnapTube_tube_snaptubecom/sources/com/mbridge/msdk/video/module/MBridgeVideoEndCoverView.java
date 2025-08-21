package com.mbridge.msdk.video.module;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.a;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.video.module.a.a.j;
import com.mbridge.msdk.video.signal.factory.b;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class MBridgeVideoEndCoverView extends MBridgeBaseView {
    private final String n;

    /* renamed from: o  reason: collision with root package name */
    private View f334o;
    private ImageView p;
    private ImageView q;
    private TextView r;
    private TextView s;
    private TextView t;
    private b u;

    public MBridgeVideoEndCoverView(Context context) {
        super(context);
        this.n = "MBridgeVideoEndCoverView";
    }

    private boolean a(View view) {
        if (view != null) {
            try {
                this.p = (ImageView) view.findViewById(findID("mbridge_vec_iv_icon"));
                this.q = (ImageView) view.findViewById(findID("mbridge_vec_iv_close"));
                this.r = (TextView) view.findViewById(findID("mbridge_vec_tv_title"));
                this.s = (TextView) view.findViewById(findID("mbridge_vec_tv_desc"));
                this.t = (TextView) view.findViewById(findID("mbridge_vec_btn"));
                return true;
            } catch (Throwable th) {
                ad.b("MBridgeVideoEndCoverView", th.getMessage());
                return false;
            }
        }
        return true;
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public final void c() {
        super.c();
        this.q.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoEndCoverView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MBridgeVideoEndCoverView.this.e.a(104, "");
            }
        });
        this.p.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoEndCoverView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MBridgeVideoEndCoverView.this.a();
            }
        });
        this.t.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoEndCoverView.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MBridgeVideoEndCoverView.this.a();
            }
        });
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void init(Context context) {
        int findLayout = findLayout("mbridge_reward_videoend_cover");
        if (findLayout >= 0) {
            View inflate = this.c.inflate(findLayout, (ViewGroup) null);
            this.f334o = inflate;
            if (inflate != null) {
                this.f = a(inflate);
                addView(this.f334o, -1, -1);
                c();
            }
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.g = motionEvent.getRawX();
        this.h = motionEvent.getRawY();
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void onSelfConfigurationChanged(Configuration configuration) {
        super.onSelfConfigurationChanged(configuration);
        this.d = configuration.orientation;
        removeView(this.f334o);
        View view = this.f334o;
        if (view == null) {
            init(this.a);
            preLoadData(this.u);
            return;
        }
        if (view.getParent() != null) {
            ((ViewGroup) this.f334o.getParent()).removeView(this.f334o);
        }
        addView(this.f334o);
        a(this.f334o);
        c();
    }

    public void preLoadData(b bVar) {
        ImageView imageView;
        this.u = bVar;
        try {
            CampaignEx campaignEx = this.b;
            if (campaignEx != null && this.f && campaignEx != null) {
                if (!TextUtils.isEmpty(campaignEx.getIconUrl()) && (imageView = this.p) != null) {
                    com.mbridge.msdk.foundation.same.c.b.a(this.a.getApplicationContext()).a(this.b.getIconUrl(), new j(imageView, ai.a(c.m().c(), 8.0f)));
                }
                TextView textView = this.r;
                if (textView != null) {
                    textView.setText(this.b.getAppName());
                }
                TextView textView2 = this.t;
                if (textView2 != null) {
                    textView2.setText(this.b.getAdCall());
                }
                TextView textView3 = this.s;
                if (textView3 != null) {
                    textView3.setText(this.b.getAppDesc());
                }
            }
        } catch (Throwable th) {
            ad.a("MBridgeVideoEndCoverView", th.getMessage());
        }
    }

    public MBridgeVideoEndCoverView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.n = "MBridgeVideoEndCoverView";
    }

    public final void a() {
        JSONObject jSONObject;
        JSONException e;
        JSONObject jSONObject2;
        JSONException e2;
        try {
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put(a.h, ai.b(c.m().c(), this.g));
                    jSONObject2.put(a.i, ai.b(c.m().c(), this.h));
                    jSONObject2.put(a.m, 0);
                    try {
                        this.d = getContext().getResources().getConfiguration().orientation;
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    jSONObject2.put(a.k, this.d);
                    jSONObject2.put(a.l, ai.d(getContext()));
                } catch (JSONException e4) {
                    e2 = e4;
                    ad.b("MBridgeVideoEndCoverView", e2.getMessage());
                    jSONObject = new JSONObject();
                    jSONObject.put(a.j, jSONObject2);
                    this.e.a(105, jSONObject);
                }
            } catch (JSONException e5) {
                jSONObject2 = jSONObject3;
                e2 = e5;
            }
            jSONObject = new JSONObject();
            try {
                jSONObject.put(a.j, jSONObject2);
            } catch (JSONException e6) {
                e = e6;
                e.printStackTrace();
                this.e.a(105, jSONObject);
            }
        } catch (JSONException e7) {
            jSONObject = null;
            e = e7;
        }
        this.e.a(105, jSONObject);
    }
}
