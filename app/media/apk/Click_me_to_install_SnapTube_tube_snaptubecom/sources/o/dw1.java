package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.appcompat.widget.SwitchCompat;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class dw1 implements es8 {
    public final SwitchCompat A;
    public final ToggleButton B;
    public final ToggleButton C;
    public final ToggleButton D;
    public final ToggleButton E;
    public final ToggleButton F;
    public final ToggleButton G;
    public final ToggleButton H;
    public final ToggleButton I;
    public final Button J;
    public final ToggleButton K;
    public final ToggleButton L;
    public final ToggleButton M;
    public final ToggleButton N;
    public final ToggleButton O;
    public final Button P;
    public final EditText Q;
    public final TextView R;
    public final TextView S;
    public final ScrollView a;
    public final Button b;
    public final Button c;
    public final Button d;
    public final Button e;
    public final Button f;
    public final Button g;
    public final Button h;
    public final Button i;
    public final EditText j;
    public final Button k;
    public final EditText l;
    public final Button m;
    public final EditText n;

    /* renamed from: o  reason: collision with root package name */
    public final EditText f548o;
    public final LinearLayout p;
    public final LinearLayout q;
    public final EditText r;
    public final EditText s;
    public final EditText t;
    public final Button u;
    public final Button v;
    public final Button w;
    public final SwitchCompat x;
    public final SwitchCompat y;
    public final SwitchCompat z;

    public dw1(ScrollView scrollView, Button button, Button button2, Button button3, Button button4, Button button5, Button button6, Button button7, Button button8, EditText editText, Button button9, EditText editText2, Button button10, EditText editText3, EditText editText4, LinearLayout linearLayout, LinearLayout linearLayout2, EditText editText5, EditText editText6, EditText editText7, Button button11, Button button12, Button button13, SwitchCompat switchCompat, SwitchCompat switchCompat2, SwitchCompat switchCompat3, SwitchCompat switchCompat4, ToggleButton toggleButton, ToggleButton toggleButton2, ToggleButton toggleButton3, ToggleButton toggleButton4, ToggleButton toggleButton5, ToggleButton toggleButton6, ToggleButton toggleButton7, ToggleButton toggleButton8, Button button14, ToggleButton toggleButton9, ToggleButton toggleButton10, ToggleButton toggleButton11, ToggleButton toggleButton12, ToggleButton toggleButton13, Button button15, EditText editText8, TextView textView, TextView textView2) {
        this.a = scrollView;
        this.b = button;
        this.c = button2;
        this.d = button3;
        this.e = button4;
        this.f = button5;
        this.g = button6;
        this.h = button7;
        this.i = button8;
        this.j = editText;
        this.k = button9;
        this.l = editText2;
        this.m = button10;
        this.n = editText3;
        this.f548o = editText4;
        this.p = linearLayout;
        this.q = linearLayout2;
        this.r = editText5;
        this.s = editText6;
        this.t = editText7;
        this.u = button11;
        this.v = button12;
        this.w = button13;
        this.x = switchCompat;
        this.y = switchCompat2;
        this.z = switchCompat3;
        this.A = switchCompat4;
        this.B = toggleButton;
        this.C = toggleButton2;
        this.D = toggleButton3;
        this.E = toggleButton4;
        this.F = toggleButton5;
        this.G = toggleButton6;
        this.H = toggleButton7;
        this.I = toggleButton8;
        this.J = button14;
        this.K = toggleButton9;
        this.L = toggleButton10;
        this.M = toggleButton11;
        this.N = toggleButton12;
        this.O = toggleButton13;
        this.P = button15;
        this.Q = editText8;
        this.R = textView;
        this.S = textView2;
    }

    public static dw1 a(View view) {
        int i = R.id.btn_ad_debug;
        Button button = (Button) fs8.a(view, R.id.btn_ad_debug);
        if (button != null) {
            i = R.id.btn_ad_toast_debug;
            Button button2 = (Button) fs8.a(view, R.id.btn_ad_toast_debug);
            if (button2 != null) {
                i = R.id.btn_change_api_version;
                Button button3 = (Button) fs8.a(view, R.id.btn_change_api_version);
                if (button3 != null) {
                    i = R.id.btn_dragon_fcm;
                    Button button4 = (Button) fs8.a(view, R.id.btn_dragon_fcm);
                    if (button4 != null) {
                        i = R.id.btn_dragon_fcm_check;
                        Button button5 = (Button) fs8.a(view, R.id.btn_dragon_fcm_check);
                        if (button5 != null) {
                            i = R.id.btn_load_ytb_cookie;
                            Button button6 = (Button) fs8.a(view, R.id.btn_load_ytb_cookie);
                            if (button6 != null) {
                                i = R.id.btn_test_crash_report;
                                Button button7 = (Button) fs8.a(view, R.id.btn_test_crash_report);
                                if (button7 != null) {
                                    i = R.id.btn_webview_crash;
                                    Button button8 = (Button) fs8.a(view, R.id.btn_webview_crash);
                                    if (button8 != null) {
                                        i = R.id.config_debug_server_edit;
                                        EditText editText = (EditText) fs8.a(view, R.id.config_debug_server_edit);
                                        if (editText != null) {
                                            i = R.id.delete_ffmpeg_plugin_settings;
                                            Button button9 = (Button) fs8.a(view, R.id.delete_ffmpeg_plugin_settings);
                                            if (button9 != null) {
                                                i = R.id.dragon_region;
                                                EditText editText2 = (EditText) fs8.a(view, R.id.dragon_region);
                                                if (editText2 != null) {
                                                    i = R.id.dragon_sure;
                                                    Button button10 = (Button) fs8.a(view, R.id.dragon_sure);
                                                    if (button10 != null) {
                                                        i = R.id.et_api_version;
                                                        EditText editText3 = (EditText) fs8.a(view, R.id.et_api_version);
                                                        if (editText3 != null) {
                                                            i = R.id.js_bridge_debug_server_edit;
                                                            EditText editText4 = (EditText) fs8.a(view, R.id.js_bridge_debug_server_edit);
                                                            if (editText4 != null) {
                                                                i = R.id.ll_debug;
                                                                LinearLayout linearLayout = (LinearLayout) fs8.a(view, R.id.ll_debug);
                                                                if (linearLayout != null) {
                                                                    i = R.id.ll_root;
                                                                    LinearLayout linearLayout2 = (LinearLayout) fs8.a(view, R.id.ll_root);
                                                                    if (linearLayout2 != null) {
                                                                        i = R.id.notification_edit;
                                                                        EditText editText5 = (EditText) fs8.a(view, R.id.notification_edit);
                                                                        if (editText5 != null) {
                                                                            i = R.id.notification_intent_edit;
                                                                            EditText editText6 = (EditText) fs8.a(view, R.id.notification_intent_edit);
                                                                            if (editText6 != null) {
                                                                                i = R.id.random_id_edit;
                                                                                EditText editText7 = (EditText) fs8.a(view, R.id.random_id_edit);
                                                                                if (editText7 != null) {
                                                                                    i = R.id.random_id_ok;
                                                                                    Button button11 = (Button) fs8.a(view, R.id.random_id_ok);
                                                                                    if (button11 != null) {
                                                                                        i = R.id.send_notification;
                                                                                        Button button12 = (Button) fs8.a(view, R.id.send_notification);
                                                                                        if (button12 != null) {
                                                                                            i = R.id.send_notification_intent;
                                                                                            Button button13 = (Button) fs8.a(view, R.id.send_notification_intent);
                                                                                            if (button13 != null) {
                                                                                                i = R.id.switch_content_compat_test;
                                                                                                SwitchCompat switchCompat = (SwitchCompat) fs8.a(view, R.id.switch_content_compat_test);
                                                                                                if (switchCompat != null) {
                                                                                                    i = R.id.switch_local_play_guide_test;
                                                                                                    SwitchCompat switchCompat2 = (SwitchCompat) fs8.a(view, R.id.switch_local_play_guide_test);
                                                                                                    if (switchCompat2 != null) {
                                                                                                        i = R.id.switch_search_google_tab_test;
                                                                                                        SwitchCompat switchCompat3 = (SwitchCompat) fs8.a(view, R.id.switch_search_google_tab_test);
                                                                                                        if (switchCompat3 != null) {
                                                                                                            i = R.id.switch_show_layout_name;
                                                                                                            SwitchCompat switchCompat4 = (SwitchCompat) fs8.a(view, R.id.switch_show_layout_name);
                                                                                                            if (switchCompat4 != null) {
                                                                                                                i = R.id.toggle_debug_logger;
                                                                                                                ToggleButton toggleButton = (ToggleButton) fs8.a(view, R.id.toggle_debug_logger);
                                                                                                                if (toggleButton != null) {
                                                                                                                    i = R.id.toggle_demo_ad;
                                                                                                                    ToggleButton toggleButton2 = (ToggleButton) fs8.a(view, R.id.toggle_demo_ad);
                                                                                                                    if (toggleButton2 != null) {
                                                                                                                        i = R.id.toggle_force_use_exoplayer;
                                                                                                                        ToggleButton toggleButton3 = (ToggleButton) fs8.a(view, R.id.toggle_force_use_exoplayer);
                                                                                                                        if (toggleButton3 != null) {
                                                                                                                            i = R.id.toggle_force_use_webview_player;
                                                                                                                            ToggleButton toggleButton4 = (ToggleButton) fs8.a(view, R.id.toggle_force_use_webview_player);
                                                                                                                            if (toggleButton4 != null) {
                                                                                                                                i = R.id.toggle_gandalf_tracker_debug;
                                                                                                                                ToggleButton toggleButton5 = (ToggleButton) fs8.a(view, R.id.toggle_gandalf_tracker_debug);
                                                                                                                                if (toggleButton5 != null) {
                                                                                                                                    i = R.id.toggle_js_bridge_debug;
                                                                                                                                    ToggleButton toggleButton6 = (ToggleButton) fs8.a(view, R.id.toggle_js_bridge_debug);
                                                                                                                                    if (toggleButton6 != null) {
                                                                                                                                        i = R.id.toggle_leakcanary;
                                                                                                                                        ToggleButton toggleButton7 = (ToggleButton) fs8.a(view, R.id.toggle_leakcanary);
                                                                                                                                        if (toggleButton7 != null) {
                                                                                                                                            i = R.id.toggle_new_user;
                                                                                                                                            ToggleButton toggleButton8 = (ToggleButton) fs8.a(view, R.id.toggle_new_user);
                                                                                                                                            if (toggleButton8 != null) {
                                                                                                                                                i = R.id.toggle_online_staging_api;
                                                                                                                                                Button button14 = (Button) fs8.a(view, R.id.toggle_online_staging_api);
                                                                                                                                                if (button14 != null) {
                                                                                                                                                    i = R.id.toggle_preview_ad;
                                                                                                                                                    ToggleButton toggleButton9 = (ToggleButton) fs8.a(view, R.id.toggle_preview_ad);
                                                                                                                                                    if (toggleButton9 != null) {
                                                                                                                                                        i = R.id.toggle_search_plugin_debug;
                                                                                                                                                        ToggleButton toggleButton10 = (ToggleButton) fs8.a(view, R.id.toggle_search_plugin_debug);
                                                                                                                                                        if (toggleButton10 != null) {
                                                                                                                                                            i = R.id.toggle_ue_debug;
                                                                                                                                                            ToggleButton toggleButton11 = (ToggleButton) fs8.a(view, R.id.toggle_ue_debug);
                                                                                                                                                            if (toggleButton11 != null) {
                                                                                                                                                                i = R.id.toggle_use_local_webview;
                                                                                                                                                                ToggleButton toggleButton12 = (ToggleButton) fs8.a(view, R.id.toggle_use_local_webview);
                                                                                                                                                                if (toggleButton12 != null) {
                                                                                                                                                                    i = R.id.toggle_youtube_api;
                                                                                                                                                                    ToggleButton toggleButton13 = (ToggleButton) fs8.a(view, R.id.toggle_youtube_api);
                                                                                                                                                                    if (toggleButton13 != null) {
                                                                                                                                                                        i = R.id.udid_btn;
                                                                                                                                                                        Button button15 = (Button) fs8.a(view, R.id.udid_btn);
                                                                                                                                                                        if (button15 != null) {
                                                                                                                                                                            i = R.id.udid_edit;
                                                                                                                                                                            EditText editText8 = (EditText) fs8.a(view, R.id.udid_edit);
                                                                                                                                                                            if (editText8 != null) {
                                                                                                                                                                                i = R.id.udid_tv;
                                                                                                                                                                                TextView textView = (TextView) fs8.a(view, R.id.udid_tv);
                                                                                                                                                                                if (textView != null) {
                                                                                                                                                                                    i = R.id.utm_campaign;
                                                                                                                                                                                    TextView textView2 = (TextView) fs8.a(view, R.id.utm_campaign);
                                                                                                                                                                                    if (textView2 != null) {
                                                                                                                                                                                        return new dw1((ScrollView) view, button, button2, button3, button4, button5, button6, button7, button8, editText, button9, editText2, button10, editText3, editText4, linearLayout, linearLayout2, editText5, editText6, editText7, button11, button12, button13, switchCompat, switchCompat2, switchCompat3, switchCompat4, toggleButton, toggleButton2, toggleButton3, toggleButton4, toggleButton5, toggleButton6, toggleButton7, toggleButton8, button14, toggleButton9, toggleButton10, toggleButton11, toggleButton12, toggleButton13, button15, editText8, textView, textView2);
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static dw1 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static dw1 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.dragon_activity_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    public ScrollView b() {
        return this.a;
    }
}
