package com.bytedance.sdk.openadsdk.core.Wd.NP;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.du;
import com.bytedance.sdk.component.utils.rkJ;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.widget.UtC;
import com.bytedance.sdk.openadsdk.utils.dZO;
import com.bytedance.sdk.openadsdk.utils.dms;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import o.d02;
import o.ui9;
/* loaded from: classes.dex */
public class Zd extends oA {
    private int AVU;
    private final Rect Do;
    private final int Dz;
    private ImageView FEW;
    private float Fs;
    private int Gx;
    private final rkJ Jd;
    private int OfG;
    private float Prr;
    private int QK;
    private ImageView Uo;
    private float VS;
    private View XDO;
    private ColorStateList XN;
    private float XS;
    private float Xlf;
    private ColorStateList YG;
    private ImageView Yx;
    private TextView Zw;
    private final Rect aKF;
    private final int chG;
    private final View.OnTouchListener ds;
    private int eUA;
    private TextView eZ;
    private ColorStateList fYV;
    private final Rect gJT;
    private TextView jio;
    private TextView kso;
    private View ktR;
    private boolean ltG;
    private final UtC oKG;
    private TextView oKp;
    private boolean ob;
    private ImageView pi;
    private TextView qcH;
    private final Rect sZ;
    private int sq;
    private TextView uZU;
    private View vWG;
    private SeekBar vx;
    private final Rect yh;

    public Zd(Context context, ViewGroup viewGroup, boolean z, int i, com.bytedance.sdk.openadsdk.core.model.UtC utC, ui9 ui9Var, boolean z2) {
        super(context, viewGroup, z, i, utC, ui9Var, z2);
        this.Jd = new rkJ(this);
        this.ltG = false;
        this.ob = false;
        this.eUA = 0;
        this.OfG = 0;
        this.AVU = 0;
        this.sq = 0;
        this.QK = 0;
        this.gJT = new Rect();
        this.yh = new Rect();
        this.Gx = 0;
        this.ds = new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.Zd.7
            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 2) {
                    if (actionMasked == 3) {
                        view.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                } else {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                }
                return false;
            }
        };
        this.sZ = new Rect();
        this.Do = new Rect();
        this.aKF = new Rect();
        this.XiW = PS.EW().getApplicationContext();
        Zd(z2);
        this.lc = viewGroup;
        this.phC = z;
        UtC utC2 = new UtC(this);
        this.oKG = utC2;
        utC2.EW(this.phC);
        DisplayMetrics displayMetrics = this.XiW.getResources().getDisplayMetrics();
        this.chG = displayMetrics.widthPixels;
        this.Dz = displayMetrics.heightPixels;
        this.fH = i;
        this.DF = ui9Var;
        this.rkJ = utC;
        Zd(8);
        EW(context, this.lc);
        Zd();
        ypP();
    }

    private void XiW() {
        TextView textView = this.eZ;
        if (textView != null) {
            textView.setTextSize(0, this.Fs);
            ColorStateList colorStateList = this.fYV;
            if (colorStateList != null) {
                this.eZ.setTextColor(colorStateList);
            }
            this.eZ.setAlpha(this.Prr);
            this.eZ.setShadowLayer(jio.lc(this.XiW, 1.0f), 0.0f, 0.0f, du.oIF(this.XiW, "tt_72000000"));
            TextView textView2 = this.eZ;
            Rect rect = this.sZ;
            jio.EW(textView2, rect.left, rect.top, rect.right, rect.bottom);
        }
        TextView textView3 = this.Zw;
        if (textView3 != null) {
            textView3.setTextSize(0, this.VS);
            ColorStateList colorStateList2 = this.YG;
            if (colorStateList2 != null) {
                this.Zw.setTextColor(colorStateList2);
            }
            this.Zw.setAlpha(this.Xlf);
            this.Zw.setShadowLayer(jio.lc(this.XiW, 1.0f), 0.0f, 0.0f, du.oIF(this.XiW, "tt_72000000"));
            TextView textView4 = this.Zw;
            Rect rect2 = this.Do;
            jio.EW(textView4, rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        ImageView imageView = this.FEW;
        if (imageView != null) {
            Rect rect3 = this.aKF;
            jio.EW(imageView, rect3.left, rect3.top, rect3.right, rect3.bottom);
        }
        ImageView imageView2 = this.FEW;
        if (imageView2 != null) {
            imageView2.setImageDrawable(du.lc(this.XiW, "tt_enlarge_video"));
        }
        TextView textView5 = this.qcH;
        if (textView5 != null) {
            ColorStateList colorStateList3 = this.XN;
            if (colorStateList3 != null) {
                textView5.setTextColor(colorStateList3);
            }
            this.qcH.setAlpha(this.XS);
            TextView textView6 = this.qcH;
            Rect rect4 = this.Do;
            jio.EW(textView6, rect4.left, rect4.top, rect4.right, rect4.bottom);
        }
        View view = this.vWG;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = this.Gx;
            this.vWG.setLayoutParams(layoutParams);
            this.vWG.setBackground(dZO.EW(this.XiW, "tt_video_black_desc_gradient"));
        }
        NP(false, true);
    }

    private void rkJ() {
        DisplayMetrics displayMetrics = this.XiW.getResources().getDisplayMetrics();
        TextView textView = this.eZ;
        if (textView != null) {
            this.Fs = textView.getTextSize();
            this.eZ.setTextSize(2, 14.0f);
            ColorStateList textColors = this.eZ.getTextColors();
            this.fYV = textColors;
            if (textColors != null) {
                this.eZ.setTextColor(-1);
            }
            this.Prr = this.eZ.getAlpha();
            this.eZ.setAlpha(0.85f);
            this.eZ.setShadowLayer(0.0f, jio.lc(this.XiW, 0.5f), jio.lc(this.XiW, 0.5f), du.oIF(this.XiW, "tt_b2000000"));
            ViewGroup.LayoutParams layoutParams = this.eZ.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                this.sZ.set(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                jio.EW(this.eZ, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.sZ.top, (int) TypedValue.applyDimension(1, 14.0f, displayMetrics), this.sZ.bottom);
            }
        }
        TextView textView2 = this.Zw;
        if (textView2 != null) {
            this.VS = textView2.getTextSize();
            this.Zw.setTextSize(2, 14.0f);
            ColorStateList textColors2 = this.Zw.getTextColors();
            this.YG = textColors2;
            if (textColors2 != null) {
                this.Zw.setTextColor(-1);
            }
            this.Xlf = this.Zw.getAlpha();
            this.Zw.setAlpha(0.85f);
            this.Zw.setShadowLayer(0.0f, jio.lc(this.XiW, 0.5f), jio.lc(this.XiW, 0.5f), du.oIF(this.XiW, "tt_b2000000"));
            ViewGroup.LayoutParams layoutParams2 = this.Zw.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                this.Do.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                Rect rect = this.Do;
                jio.EW(this.Zw, (int) TypedValue.applyDimension(1, 14.0f, displayMetrics), rect.top, rect.right, rect.bottom);
            }
        }
        ImageView imageView = this.FEW;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                this.aKF.set(marginLayoutParams3.leftMargin, marginLayoutParams3.topMargin, marginLayoutParams3.rightMargin, marginLayoutParams3.bottomMargin);
                ImageView imageView2 = this.FEW;
                Rect rect2 = this.aKF;
                jio.EW(imageView2, rect2.left, rect2.top, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.aKF.bottom);
            }
        }
        ImageView imageView3 = this.FEW;
        if (imageView3 != null) {
            imageView3.setImageDrawable(du.lc(this.XiW, "tt_shrink_fullscreen"));
        }
        TextView textView3 = this.qcH;
        if (textView3 != null) {
            ColorStateList textColors3 = textView3.getTextColors();
            this.XN = textColors3;
            if (textColors3 != null) {
                this.qcH.setTextColor(-1);
            }
            this.XS = this.qcH.getAlpha();
            this.qcH.setAlpha(0.85f);
            ViewGroup.LayoutParams layoutParams4 = this.qcH.getLayoutParams();
            if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                this.yh.set(marginLayoutParams4.leftMargin, marginLayoutParams4.topMargin, marginLayoutParams4.rightMargin, marginLayoutParams4.bottomMargin);
                Rect rect3 = this.Do;
                jio.EW(this.qcH, (int) TypedValue.applyDimension(1, 1.0f, displayMetrics), rect3.top, rect3.right, rect3.bottom);
            }
        }
        View view = this.vWG;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
            this.Gx = layoutParams5.height;
            layoutParams5.height = (int) TypedValue.applyDimension(1, 49.0f, displayMetrics);
            this.vWG.setLayoutParams(layoutParams5);
            this.vWG.setBackgroundResource(du.Zd(this.XiW, "tt_shadow_fullscreen_top"));
        }
        NP(false, true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.oA, com.bytedance.sdk.openadsdk.core.widget.du.NP
    public boolean AJB() {
        return this.ltG;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.oA, o.d05
    @SuppressLint({"ClickableViewAccessibility"})
    public /* bridge */ /* synthetic */ void EW(Object obj, WeakReference weakReference, boolean z) {
        EW((com.bytedance.sdk.openadsdk.core.model.UtC) obj, (WeakReference<Context>) weakReference, z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.oA
    public void NP(boolean z) {
        int i = AJB() ? this.Dz : this.PS;
        int i2 = AJB() ? this.chG : this.UtC;
        if (this.fg <= 0 || this.du <= 0 || i <= 0) {
            return;
        }
        if (!phC() && !AJB() && (this.fH & 8) != 8) {
            i2 = jio.lc(this.XiW, 228.0f);
        }
        int i3 = this.du;
        int i4 = this.fg;
        int i5 = (int) (i4 * ((i * 1.0f) / i3));
        if (i5 > i2) {
            i = (int) (i3 * ((i2 * 1.0f) / i4));
        } else {
            i2 = i5;
        }
        if (!z && !AJB()) {
            i = this.PS;
            i2 = this.UtC;
        }
        this.Zd.EW(i, i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.oA, com.bytedance.sdk.openadsdk.core.widget.du.NP
    public void YB() {
        EW(true, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.oA
    @SuppressLint({"ClickableViewAccessibility"})
    public void Zd() {
        int i;
        super.Zd();
        this.oKG.EW(this.lc);
        ImageView imageView = this.Uo;
        int i2 = 8;
        if (!this.phC && (this.fH & 1) != 1) {
            i = 0;
        } else {
            i = 8;
        }
        jio.EW((View) imageView, i);
        this.Uo.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.Zd.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (Zd.this.Mw()) {
                    Zd zd = Zd.this;
                    zd.MsH.lc(zd, view);
                }
            }
        });
        jio.EW((View) this.jio, (!this.phC || (this.fH & 2) == 2) ? 0 : 0);
        this.jio.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.Zd.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (Zd.this.Mw()) {
                    Zd zd = Zd.this;
                    zd.MsH.Zd(zd, view);
                }
            }
        });
        this.pi.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.Zd.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (Zd.this.Mw()) {
                    Zd zd = Zd.this;
                    zd.MsH.oA(zd, view);
                }
            }
        });
        this.Yx.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.Zd.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Zd.this.NP(false, true);
                Zd.this.dZO();
                Zd.this.oIF();
                Zd.this.Mw();
            }
        });
        this.FEW.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.Zd.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (Zd.this.Mw()) {
                    Zd zd = Zd.this;
                    zd.MsH.NP(zd, view);
                }
            }
        });
        this.vx.setThumbOffset(0);
        this.vx.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.Zd.6
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i3, boolean z) {
                if (Zd.this.Mw()) {
                    Zd zd = Zd.this;
                    zd.MsH.EW(zd, i3, z);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                if (!Zd.this.ltG && Zd.this.XiW != null) {
                    seekBar.setThumb(dZO.EW(PS.EW(), "tt_seek_thumb_press"));
                }
                if (Zd.this.Mw()) {
                    seekBar.setThumbOffset(0);
                    Zd zd = Zd.this;
                    zd.MsH.NP(zd, seekBar.getProgress());
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                if (!Zd.this.ltG && Zd.this.XiW != null) {
                    seekBar.setThumb(dZO.EW(PS.EW(), "tt_seek_thumb_normal"));
                }
                if (Zd.this.Mw()) {
                    seekBar.setThumbOffset(0);
                    Zd zd = Zd.this;
                    zd.MsH.EW(zd, seekBar.getProgress());
                }
            }
        });
        this.vx.setOnTouchListener(this.ds);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.oA
    public void bTk() {
        this.Jd.removeMessages(1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.oA
    public void dZO() {
        jio.oA(this.bTk);
        jio.oA(this.ktR);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.oA
    public void lc(boolean z) {
        int i;
        TextView textView = this.uZU;
        if (textView != null) {
            if (!this.phC && z) {
                i = 0;
            } else {
                i = 8;
            }
            jio.EW((View) textView, i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.oA
    public void oA() {
        this.Jd.removeMessages(1);
        this.Jd.sendMessageDelayed(this.Jd.obtainMessage(1), AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.oA
    public void oIF() {
        com.bytedance.sdk.openadsdk.core.model.UtC utC;
        jio.bTk(this.bTk);
        jio.bTk(this.oIF);
        jio.oA(this.ktR);
        if (this.dZO != null && (utC = this.rkJ) != null && utC.kso() != null && this.rkJ.kso().a() != null) {
            jio.bTk(this.dZO);
            com.bytedance.sdk.openadsdk.PS.lc.EW().EW(this.rkJ.kso().a(), this.rkJ.kso().C(), this.rkJ.kso().j(), this.dZO, this.rkJ);
        }
        if (this.oA.getVisibility() == 0) {
            jio.EW((View) this.oA, 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.oA
    public void seu() {
        this.vx.setProgress(0);
        this.vx.setSecondaryProgress(0);
        this.Zw.setText(du.EW(this.XiW, "tt_00_00"));
        this.eZ.setText(du.EW(this.XiW, "tt_00_00"));
        Zd(8);
        if (fH()) {
            this.Zd.setVisibility(8);
        }
        ImageView imageView = this.dZO;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        Zd(8);
        jio.EW(this.XDO, 8);
        jio.EW(this.AJB, 8);
        jio.EW((View) this.YB, 8);
        jio.EW(this.ypP, 8);
        jio.EW((View) this.dms, 8);
        jio.EW((View) this.Wd, 8);
        jio.EW((View) this.Jjt, 8);
        com.bytedance.sdk.openadsdk.core.widget.du duVar = this.PVN;
        if (duVar != null) {
            duVar.EW(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.oA
    public void EW(Context context, View view) {
        super.EW(context, view);
        this.jio = (TextView) view.findViewById(dms.uF);
        this.Uo = (ImageView) view.findViewById(dms.eg);
        this.vWG = view.findViewById(dms.nv);
        this.pi = (ImageView) view.findViewById(dms.bfb);
        this.uZU = (TextView) view.findViewById(dms.QXx);
        this.qcH = (TextView) view.findViewById(dms.ly);
        this.kso = (TextView) view.findViewById(dms.Bp);
        this.ktR = view.findViewById(dms.xQO);
        this.Yx = (ImageView) view.findViewById(dms.xS);
        TextView textView = (TextView) view.findViewById(dms.yf);
        this.oKp = textView;
        textView.setText(du.EW(context, "tt_video_retry_des_txt"));
        this.vx = (SeekBar) view.findViewById(dms.Jr);
        this.Zw = (TextView) view.findViewById(dms.zLM);
        this.eZ = (TextView) view.findViewById(dms.Kps);
        this.XDO = view.findViewById(dms.BNu);
        this.FEW = (ImageView) view.findViewById(dms.oO);
        this.seu = view.findViewById(dms.Me);
    }

    private void oA(boolean z) {
        if (z) {
            rkJ();
        } else {
            XiW();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.oA
    public void NP(@Nullable ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        ypP.EW("FullScreen", "Detail exitFullScreen.....");
        if (viewGroup == null || (viewGroup2 = this.lc) == null || !(viewGroup2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        this.ltG = false;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.lc.getLayoutParams();
        marginLayoutParams.width = this.AVU;
        marginLayoutParams.height = this.sq;
        marginLayoutParams.leftMargin = this.OfG;
        marginLayoutParams.topMargin = this.eUA;
        this.lc.setLayoutParams(marginLayoutParams);
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.addRule(3, this.QK);
            viewGroup.setLayoutParams(layoutParams2);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            Rect rect = this.gJT;
            jio.EW(viewGroup, rect.left, rect.top, rect.right, rect.bottom);
        }
        NP(true);
        this.FEW.setImageDrawable(du.lc(this.XiW, "tt_enlarge_video"));
        this.vx.setThumb(dZO.EW(this.XiW, "tt_seek_thumb_normal"));
        this.vx.setThumbOffset(0);
        d02.c(this.lc, true);
        oA(this.ltG);
        jio.EW(this.vWG, 8);
        if ((this.fH & 2) == 2) {
            jio.EW((View) this.jio, 0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.oA
    public void EW(String str) {
        TextView textView = this.uZU;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.qcH;
        if (textView2 != null) {
            textView2.setText(str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.oA
    public void EW(int i) {
        View view = this.XDO;
        if (view == null || view.getVisibility() != 0) {
            this.vx.setProgress(i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.oA
    public void EW(long j, long j2) {
        this.Zw.setText(d02.b(j2));
        this.eZ.setText(d02.b(j));
        this.vx.setProgress(d02.a(j, j2));
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.oA, o.d05
    public void EW() {
        EW(false, this.phC);
        du();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.oA
    public void EW(long j) {
        this.eZ.setText(d02.b(j));
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.oA
    @SuppressLint({"ClickableViewAccessibility"})
    public void EW(com.bytedance.sdk.openadsdk.core.model.UtC utC, WeakReference<Context> weakReference, boolean z) {
        String str;
        String EW;
        com.bytedance.sdk.openadsdk.core.model.UtC utC2;
        if (utC == null) {
            return;
        }
        EW(this.lc, PS.EW());
        EW(false, this.phC);
        jio.EW(this.AJB, 0);
        jio.EW((View) this.YB, 0);
        jio.EW(this.ypP, 0);
        if (this.YB != null && (utC2 = this.rkJ) != null && utC2.kso() != null && this.rkJ.kso().a() != null) {
            com.bytedance.sdk.openadsdk.PS.lc.EW().EW(this.rkJ.kso().a(), this.rkJ.kso().C(), this.rkJ.kso().j(), this.YB, this.rkJ);
        }
        if (!TextUtils.isEmpty(utC.pi())) {
            str = utC.pi();
        } else if (!TextUtils.isEmpty(utC.OfG())) {
            str = utC.OfG();
        } else if (!TextUtils.isEmpty(utC.AVU())) {
            str = utC.AVU();
        } else {
            str = "";
        }
        com.bytedance.sdk.openadsdk.core.model.UtC utC3 = this.rkJ;
        if (utC3 != null && utC3.vx() != null && this.rkJ.vx().EW() != null) {
            jio.EW((View) this.dms, 0);
            jio.EW((View) this.Wd, 4);
            if (this.dms != null) {
                com.bytedance.sdk.openadsdk.PS.lc.EW().EW(this.rkJ.vx(), this.dms, utC);
                this.dms.setOnClickListener(this.MP);
                this.dms.setOnTouchListener(this.MP);
            }
        } else if (!TextUtils.isEmpty(str)) {
            jio.EW((View) this.dms, 4);
            jio.EW((View) this.Wd, 0);
            TextView textView = this.Wd;
            if (textView != null) {
                textView.setText(str.substring(0, 1));
                this.Wd.setOnClickListener(this.MP);
                this.Wd.setOnTouchListener(this.MP);
            }
        }
        if (this.Jjt != null && !TextUtils.isEmpty(str)) {
            this.Jjt.setText(str);
        }
        jio.EW((View) this.Jjt, 0);
        jio.EW((View) this.Mw, 0);
        int ktR = utC.ktR();
        if (ktR == 4) {
            EW = du.EW(this.XiW, "tt_video_download_apk");
        } else if (ktR != 5) {
            EW = du.EW(this.XiW, "tt_video_mobile_go_detail");
        } else {
            EW = du.EW(this.XiW, "tt_video_dial_phone");
        }
        TextView textView2 = this.Mw;
        if (textView2 != null) {
            textView2.setText(EW);
            this.Mw.setOnClickListener(this.MP);
            this.Mw.setOnTouchListener(this.MP);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.oA
    public boolean NP(int i) {
        SeekBar seekBar = this.vx;
        return seekBar != null && i > seekBar.getSecondaryProgress();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.oA
    public void EW(@Nullable ViewGroup viewGroup) {
        if (viewGroup != null && (this.lc.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            this.ltG = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.lc.getLayoutParams();
            this.OfG = marginLayoutParams.leftMargin;
            this.eUA = marginLayoutParams.topMargin;
            this.AVU = marginLayoutParams.width;
            this.sq = marginLayoutParams.height;
            marginLayoutParams.width = -1;
            marginLayoutParams.height = -1;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.leftMargin = 0;
            this.lc.setLayoutParams(marginLayoutParams);
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                int[] rules = layoutParams2.getRules();
                this.QK = rules.length > 0 ? rules[3] : 0;
                layoutParams2.addRule(3, 0);
                viewGroup.setLayoutParams(layoutParams2);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                this.gJT.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                jio.EW(viewGroup, 0, 0, 0, 0);
            }
            NP(true);
            this.FEW.setImageDrawable(du.lc(this.XiW, "tt_shrink_video"));
            this.vx.setThumb(dZO.EW(this.XiW, "tt_seek_thumb_fullscreen_selector"));
            this.vx.setThumbOffset(0);
            d02.c(this.lc, false);
            oA(this.ltG);
            jio.EW(this.vWG, 8);
            if (!this.phC) {
                jio.EW((View) this.Uo, 8);
                jio.EW((View) this.jio, 8);
            } else if ((this.fH & 1) == 1) {
                jio.EW((View) this.Uo, 8);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.oA, com.bytedance.sdk.component.utils.rkJ.EW
    public void EW(Message message) {
        if (message.what != 1) {
            return;
        }
        YB();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.oA
    public void EW(boolean z, boolean z2, boolean z3) {
        jio.EW(this.XDO, 0);
        if (this.ltG) {
            jio.EW(this.vWG, 0);
            jio.EW((View) this.qcH, 0);
        } else if (z3) {
            jio.EW(this.vWG, 8);
        }
        jio.EW((View) this.oA, (!z || this.bTk.getVisibility() == 0) ? 8 : 0);
        if (!this.phC && !this.ltG) {
            if ((this.fH & 1) != 1 && !z3) {
                jio.EW((View) this.Uo, 0);
            }
            jio.EW((View) this.jio, z3 ? 8 : 0);
        }
        jio.EW((View) this.Zw, 0);
        jio.EW((View) this.eZ, 0);
        jio.EW((View) this.vx, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.oA
    public void EW(boolean z, boolean z2) {
        jio.EW(this.XDO, 8);
        jio.EW(this.vWG, 8);
        jio.EW((View) this.oA, 8);
        if (!this.phC && !this.ltG) {
            jio.EW((View) this.Uo, 8);
            if ((this.fH & 2) != 2) {
                jio.EW((View) this.jio, 8);
            }
        } else if ((this.fH & 1) == 1) {
            jio.EW((View) this.Uo, 8);
        }
        if (z2) {
            jio.EW((View) this.Uo, 8);
            jio.EW((View) this.jio, 8);
        }
        lc(false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.oA, com.bytedance.sdk.openadsdk.core.widget.UtC.EW
    public void EW(View view, boolean z) {
        if (AJB()) {
            String format = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
            com.bytedance.sdk.openadsdk.core.model.UtC utC = this.rkJ;
            if (utC != null && !TextUtils.isEmpty(utC.OfG())) {
                EW(this.rkJ.OfG());
            }
            this.kso.setText(format);
        } else {
            EW("");
            this.kso.setText("");
        }
        if (this.KW) {
            return;
        }
        lc(this.phC && !this.ltG);
        if (Mw()) {
            this.MsH.EW(this, view, true, this.bTk.getVisibility() != 0);
        }
    }
}
