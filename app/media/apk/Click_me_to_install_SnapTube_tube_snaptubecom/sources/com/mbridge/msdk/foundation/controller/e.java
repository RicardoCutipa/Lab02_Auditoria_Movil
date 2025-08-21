package com.mbridge.msdk.foundation.controller;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.ad;
import com.vungle.ads.internal.model.Cookie;
/* loaded from: classes3.dex */
public final class e implements SharedPreferences.OnSharedPreferenceChangeListener {
    private String a;
    private int e;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private a l;
    private final SharedPreferences m;
    private String b = "";
    private String c = "";
    private String d = "";
    private boolean f = false;

    /* loaded from: classes3.dex */
    public interface a {
        void a();
    }

    public e(Context context) {
        this.a = "";
        this.e = 0;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context.getApplicationContext());
        this.m = defaultSharedPreferences;
        if (defaultSharedPreferences != null) {
            defaultSharedPreferences.registerOnSharedPreferenceChangeListener(this);
        }
        if (defaultSharedPreferences != null) {
            this.a = defaultSharedPreferences.getString(Cookie.IABTCF_TC_STRING, "");
            this.e = defaultSharedPreferences.getInt(Cookie.IABTCF_GDPR_APPLIES, 0);
            a(defaultSharedPreferences.getString("IABTCF_PurposeConsents", ""));
            b(defaultSharedPreferences.getString("IABTCF_VendorConsents", ""));
            c(defaultSharedPreferences.getString("IABTCF_AddtlConsent", ""));
        }
    }

    private void b(String str) {
        this.i = a(str, 867);
        this.c = str;
    }

    private void c(String str) {
        this.d = str;
        if (TextUtils.isEmpty(str)) {
            this.j = true;
        } else if (MBridgeConstans.GOOGLE_ATP_ID == -1) {
            this.k = false;
        } else {
            this.k = true;
            try {
                String[] split = str.split("~");
                if (split.length > 1) {
                    if (TextUtils.isEmpty(split[1])) {
                        this.j = false;
                    } else {
                        this.j = str.contains(String.valueOf(MBridgeConstans.GOOGLE_ATP_ID));
                    }
                }
            } catch (Throwable th) {
                ad.b("TCStringManager", th.getMessage());
            }
        }
    }

    private boolean d(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.matches("[01]+");
        }
        return false;
    }

    public final void a(a aVar) {
        if (aVar != null) {
            this.l = aVar;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        char c;
        try {
            if (!TextUtils.isEmpty(str)) {
                switch (str.hashCode()) {
                    case -2004976699:
                        if (str.equals("IABTCF_PurposeConsents")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case 83641339:
                        if (str.equals(Cookie.IABTCF_GDPR_APPLIES)) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1218895378:
                        if (str.equals(Cookie.IABTCF_TC_STRING)) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1342914771:
                        if (str.equals("IABTCF_AddtlConsent")) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1450203731:
                        if (str.equals("IABTCF_VendorConsents")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                if (c != 0) {
                    if (c != 1) {
                        if (c != 2) {
                            if (c != 3) {
                                if (c == 4) {
                                    c(sharedPreferences.getString("IABTCF_AddtlConsent", ""));
                                }
                            } else {
                                b(sharedPreferences.getString("IABTCF_VendorConsents", ""));
                            }
                        } else {
                            a(sharedPreferences.getString("IABTCF_PurposeConsents", ""));
                        }
                    } else {
                        this.e = sharedPreferences.getInt(Cookie.IABTCF_GDPR_APPLIES, 0);
                    }
                } else {
                    this.a = sharedPreferences.getString(Cookie.IABTCF_TC_STRING, "");
                }
                a aVar = this.l;
                if (aVar != null) {
                    aVar.a();
                }
            }
        } catch (Throwable th) {
            ad.b("TCStringManager", th.getMessage());
        }
    }

    public final String a() {
        return this.a;
    }

    private void a(String str) {
        this.g = a(str, 1);
        this.h = a(str, 2);
        this.b = str;
    }

    public final boolean b() {
        if (this.e == 0) {
            this.f = true;
            return true;
        }
        if (d(this.b) && d(this.c)) {
            if (MBridgeConstans.VERIFY_ATP_CONSENT) {
                this.f = (this.i || (this.k && this.j)) && this.g && this.h;
                return this.f;
            } else if (!this.i || !this.g || !this.h) {
                r1 = false;
            }
        }
        this.f = r1;
        return this.f;
    }

    private boolean a(String str, int i) {
        return d(str) && i <= str.length() && i >= 1 && '1' == str.charAt(i - 1);
    }
}
