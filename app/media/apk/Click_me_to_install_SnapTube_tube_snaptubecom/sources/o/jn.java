package o;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$color;
import androidx.appcompat.R$dimen;
import androidx.appcompat.R$drawable;
import o.wj6;
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public final class jn {
    private static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    private static jn c;
    private wj6 a;

    /* loaded from: classes.dex */
    public class a implements wj6.f {
        private final int[] a = {R$drawable.abc_textfield_search_default_mtrl_alpha, R$drawable.abc_textfield_default_mtrl_alpha, R$drawable.abc_ab_share_pack_mtrl_alpha};
        private final int[] b = {R$drawable.abc_ic_commit_search_api_mtrl_alpha, R$drawable.abc_seekbar_tick_mark_material, R$drawable.abc_ic_menu_share_mtrl_alpha, R$drawable.abc_ic_menu_copy_mtrl_am_alpha, R$drawable.abc_ic_menu_cut_mtrl_alpha, R$drawable.abc_ic_menu_selectall_mtrl_alpha, R$drawable.abc_ic_menu_paste_mtrl_am_alpha};
        private final int[] c = {R$drawable.abc_textfield_activated_mtrl_alpha, R$drawable.abc_textfield_search_activated_mtrl_alpha, R$drawable.abc_cab_background_top_mtrl_alpha, R$drawable.abc_text_cursor_material, R$drawable.abc_text_select_handle_left_mtrl, R$drawable.abc_text_select_handle_middle_mtrl, R$drawable.abc_text_select_handle_right_mtrl};
        private final int[] d = {R$drawable.abc_popup_background_mtrl_mult, R$drawable.abc_cab_background_internal_bg, R$drawable.abc_menu_hardkey_panel_mtrl_mult};
        private final int[] e = {R$drawable.abc_tab_indicator_material, R$drawable.abc_textfield_search_material};
        private final int[] f = {R$drawable.abc_btn_check_material, R$drawable.abc_btn_radio_material, R$drawable.abc_btn_check_material_anim, R$drawable.abc_btn_radio_material_anim};

        private boolean f(int[] iArr, int i) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList g(@NonNull Context context) {
            return h(context, 0);
        }

        private ColorStateList h(@NonNull Context context, @ColorInt int i) {
            int c = u08.c(context, R$attr.colorControlHighlight);
            return new ColorStateList(new int[][]{u08.b, u08.e, u08.c, u08.i}, new int[]{u08.b(context, R$attr.colorButtonNormal), iv0.k(c, i), iv0.k(c, i), i});
        }

        private ColorStateList i(@NonNull Context context) {
            return h(context, u08.c(context, R$attr.colorAccent));
        }

        private ColorStateList j(@NonNull Context context) {
            return h(context, u08.c(context, R$attr.colorButtonNormal));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3];
            int[] iArr2 = new int[3];
            int i = R$attr.colorSwitchThumbNormal;
            ColorStateList e = u08.e(context, i);
            if (e != null && e.isStateful()) {
                int[] iArr3 = u08.b;
                iArr[0] = iArr3;
                iArr2[0] = e.getColorForState(iArr3, 0);
                iArr[1] = u08.f;
                iArr2[1] = u08.c(context, R$attr.colorControlActivated);
                iArr[2] = u08.i;
                iArr2[2] = e.getDefaultColor();
            } else {
                iArr[0] = u08.b;
                iArr2[0] = u08.b(context, i);
                iArr[1] = u08.f;
                iArr2[1] = u08.c(context, R$attr.colorControlActivated);
                iArr[2] = u08.i;
                iArr2[2] = u08.c(context, i);
            }
            return new ColorStateList(iArr, iArr2);
        }

        private LayerDrawable l(@NonNull wj6 wj6Var, @NonNull Context context, @DimenRes int i) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
            Drawable j = wj6Var.j(context, R$drawable.abc_star_black_48dp);
            Drawable j2 = wj6Var.j(context, R$drawable.abc_star_half_black_48dp);
            if ((j instanceof BitmapDrawable) && j.getIntrinsicWidth() == dimensionPixelSize && j.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) j;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                j.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                j.draw(canvas);
                bitmapDrawable = new BitmapDrawable(createBitmap);
                bitmapDrawable2 = new BitmapDrawable(createBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((j2 instanceof BitmapDrawable) && j2.getIntrinsicWidth() == dimensionPixelSize && j2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) j2;
            } else {
                Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(createBitmap2);
                j2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                j2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(createBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, 16908288);
            layerDrawable.setId(1, 16908303);
            layerDrawable.setId(2, 16908301);
            return layerDrawable;
        }

        private void m(Drawable drawable, int i, PorterDuff.Mode mode) {
            if (fx1.a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = jn.b;
            }
            drawable.setColorFilter(jn.e(i, mode));
        }

        @Override // o.wj6.f
        public Drawable a(@NonNull wj6 wj6Var, @NonNull Context context, int i) {
            if (i == R$drawable.abc_cab_background_top_material) {
                return new LayerDrawable(new Drawable[]{wj6Var.j(context, R$drawable.abc_cab_background_internal_bg), wj6Var.j(context, R$drawable.abc_cab_background_top_mtrl_alpha)});
            }
            if (i == R$drawable.abc_ratingbar_material) {
                return l(wj6Var, context, R$dimen.abc_star_big);
            }
            if (i == R$drawable.abc_ratingbar_indicator_material) {
                return l(wj6Var, context, R$dimen.abc_star_medium);
            }
            if (i == R$drawable.abc_ratingbar_small_material) {
                return l(wj6Var, context, R$dimen.abc_star_small);
            }
            return null;
        }

        @Override // o.wj6.f
        public ColorStateList b(@NonNull Context context, int i) {
            if (i == R$drawable.abc_edit_text_material) {
                return ln.a(context, R$color.abc_tint_edittext);
            }
            if (i == R$drawable.abc_switch_track_mtrl_alpha) {
                return ln.a(context, R$color.abc_tint_switch_track);
            }
            if (i == R$drawable.abc_switch_thumb_material) {
                return k(context);
            }
            if (i == R$drawable.abc_btn_default_mtrl_shape) {
                return j(context);
            }
            if (i == R$drawable.abc_btn_borderless_material) {
                return g(context);
            }
            if (i == R$drawable.abc_btn_colored_material) {
                return i(context);
            }
            if (i != R$drawable.abc_spinner_mtrl_am_alpha && i != R$drawable.abc_spinner_textfield_background_material) {
                if (f(this.b, i)) {
                    return u08.e(context, R$attr.colorControlNormal);
                }
                if (f(this.e, i)) {
                    return ln.a(context, R$color.abc_tint_default);
                }
                if (f(this.f, i)) {
                    return ln.a(context, R$color.abc_tint_btn_checkable);
                }
                if (i == R$drawable.abc_seekbar_thumb_material) {
                    return ln.a(context, R$color.abc_tint_seek_thumb);
                }
                return null;
            }
            return ln.a(context, R$color.abc_tint_spinner);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x006d A[RETURN] */
        @Override // o.wj6.f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean c(@androidx.annotation.NonNull android.content.Context r7, int r8, @androidx.annotation.NonNull android.graphics.drawable.Drawable r9) {
            /*
                r6 = this;
                android.graphics.PorterDuff$Mode r0 = o.jn.a()
                int[] r1 = r6.a
                boolean r1 = r6.f(r1, r8)
                r2 = 1
                r3 = 0
                r4 = -1
                if (r1 == 0) goto L15
                int r8 = androidx.appcompat.R$attr.colorControlNormal
            L11:
                r1 = r0
            L12:
                r0 = -1
                r5 = 1
                goto L50
            L15:
                int[] r1 = r6.c
                boolean r1 = r6.f(r1, r8)
                if (r1 == 0) goto L20
                int r8 = androidx.appcompat.R$attr.colorControlActivated
                goto L11
            L20:
                int[] r1 = r6.d
                boolean r1 = r6.f(r1, r8)
                r5 = 16842801(0x1010031, float:2.3693695E-38)
                if (r1 == 0) goto L32
                android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
            L2d:
                r1 = r0
                r8 = 16842801(0x1010031, float:2.3693695E-38)
                goto L12
            L32:
                int r1 = androidx.appcompat.R$drawable.abc_list_divider_mtrl_alpha
                if (r8 != r1) goto L47
                r8 = 1109603123(0x42233333, float:40.8)
                int r8 = java.lang.Math.round(r8)
                r1 = 16842800(0x1010030, float:2.3693693E-38)
                r1 = r0
                r5 = 1
                r0 = r8
                r8 = 16842800(0x1010030, float:2.3693693E-38)
                goto L50
            L47:
                int r1 = androidx.appcompat.R$drawable.abc_dialog_material_background
                if (r8 != r1) goto L4c
                goto L2d
            L4c:
                r1 = r0
                r8 = 0
                r0 = -1
                r5 = 0
            L50:
                if (r5 == 0) goto L6d
                boolean r3 = o.fx1.a(r9)
                if (r3 == 0) goto L5c
                android.graphics.drawable.Drawable r9 = r9.mutate()
            L5c:
                int r7 = o.u08.c(r7, r8)
                android.graphics.PorterDuffColorFilter r7 = o.jn.e(r7, r1)
                r9.setColorFilter(r7)
                if (r0 == r4) goto L6c
                r9.setAlpha(r0)
            L6c:
                return r2
            L6d:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: o.jn.a.c(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
        }

        @Override // o.wj6.f
        public PorterDuff.Mode d(int i) {
            if (i == R$drawable.abc_switch_thumb_material) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // o.wj6.f
        public boolean e(@NonNull Context context, int i, @NonNull Drawable drawable) {
            if (i == R$drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId = layerDrawable.findDrawableByLayerId(16908288);
                int i2 = R$attr.colorControlNormal;
                m(findDrawableByLayerId, u08.c(context, i2), jn.b);
                m(layerDrawable.findDrawableByLayerId(16908303), u08.c(context, i2), jn.b);
                m(layerDrawable.findDrawableByLayerId(16908301), u08.c(context, R$attr.colorControlActivated), jn.b);
                return true;
            } else if (i != R$drawable.abc_ratingbar_material && i != R$drawable.abc_ratingbar_indicator_material && i != R$drawable.abc_ratingbar_small_material) {
                return false;
            } else {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                m(layerDrawable2.findDrawableByLayerId(16908288), u08.b(context, R$attr.colorControlNormal), jn.b);
                Drawable findDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(16908303);
                int i3 = R$attr.colorControlActivated;
                m(findDrawableByLayerId2, u08.c(context, i3), jn.b);
                m(layerDrawable2.findDrawableByLayerId(16908301), u08.c(context, i3), jn.b);
                return true;
            }
        }
    }

    public static synchronized jn b() {
        jn jnVar;
        synchronized (jn.class) {
            try {
                if (c == null) {
                    h();
                }
                jnVar = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jnVar;
    }

    public static synchronized PorterDuffColorFilter e(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter l;
        synchronized (jn.class) {
            l = wj6.l(i, mode);
        }
        return l;
    }

    public static synchronized void h() {
        synchronized (jn.class) {
            if (c == null) {
                jn jnVar = new jn();
                c = jnVar;
                jnVar.a = wj6.h();
                c.a.u(new a());
            }
        }
    }

    public static void i(Drawable drawable, v38 v38Var, int[] iArr) {
        wj6.w(drawable, v38Var, iArr);
    }

    public synchronized Drawable c(@NonNull Context context, @DrawableRes int i) {
        return this.a.j(context, i);
    }

    public synchronized Drawable d(@NonNull Context context, @DrawableRes int i, boolean z) {
        return this.a.k(context, i, z);
    }

    public synchronized ColorStateList f(@NonNull Context context, @DrawableRes int i) {
        return this.a.m(context, i);
    }

    public synchronized void g(@NonNull Context context) {
        this.a.s(context);
    }
}
