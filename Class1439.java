/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.List;
import manthe.Class1405;
import manthe.Class1438;
import manthe.Class1521;
import manthe.Class192;
import manthe.Class193;
import manthe.Class336;
import manthe.Class363;
import manthe.Class433;
import manthe.Class441;
import manthe.Class762;
import manthe.Class768;

public class Class1439
extends Class1438 {
    private final Class1521 field_0 = (Class1521)this.S();
    private float field_1;
    private int field_2 = 0;

    public Class1439(Class1405 class1405, String string) {
        super(class1405, string);
    }

    @Override
    public void s() {
        Class363 class363 = Class336.k();
        if (class363.d()) {
            this.field_1 = class363.U();
            this.field_0.field_7 = 1;
        }
        this.field_2 = 0;
    }

    @Override
    public void a(Class768 class768) {
        float f10;
        double d3;
        if (!class768.c()) {
            return;
        }
        Class363 class363 = Class336.k();
        if (class363.H()) {
            return;
        }
        if (this.field_0.field_7 < 0) {
            ++this.field_0.field_7;
            this.field_0.field_6 = 0.0;
            return;
        }
        if (class363.aF() == 0.0f && class363.ay() == 0.0f) {
            this.field_0.field_5 = this.field_0.S();
        }
        boolean bl = class363.aF() != 0.0f || class363.ay() != 0.0f;
        double d4 = this.field_0.field_5 = this.field_0.S() * (class363.af() ? 0.8 : (class363.H() ? 0.6 : (class363.i().a(class363.z(), class363.l() - 0.1, class363.g()).f() == 0.98f ? 2.4 : 1.0)));
        if (this.field_0.field_7 == 1 && bl && class363.J()) {
            this.field_0.field_5 = this.field_0.S();
            this.field_2 = 0;
        } else if (this.field_0.field_7 == 2 && bl && class363.J() && class363.v()) {
            double d5;
            double d6 = d5 = this.field_2 > 0 ? (double)0.424f + (double)1.0E-4f * Math.random() : (double)0.42f;
            if (class363.a(Class441.k())) {
                d5 += (double)((float)(class363.b(Class441.k()).h() + 1) * 0.1f);
            }
            class768.setY(d5);
            class363.l(d5);
            this.field_0.field_5 = d4 * 2.1475;
            d3 = class363.bg().j();
            double d7 = class363.bg().h();
            f10 = class363.U();
            if (d3 == 0.0 && d7 == 0.0) {
                class363.c(class363.z() + 1.0, class363.l(), class363.g() + 1.0);
                class363.c(class363.aq(), class363.an(), class363.ap());
                class768.setX(0.0);
                class768.setZ(0.0);
                if (class363.v()) {
                    this.field_1 = f10;
                }
            } else if (d3 != 0.0) {
                if (d3 < 0.0) {
                    f10 -= 180.0f;
                }
                if (d7 > 0.0) {
                    f10 += d3 > 0.0 ? -43.51f : 43.51f;
                } else if (d7 < 0.0) {
                    f10 += d3 > 0.0 ? 43.51f : -43.51f;
                }
            } else if (d7 > 0.0) {
                f10 += -88.58f;
            } else if (d7 < 0.0) {
                f10 += 88.58f;
            }
            float f11 = Class193.a(-(this.field_1 - f10));
            float f12 = 180.0f;
            if (Math.abs(f11) >= f12) {
                f11 = Class193.a(f11, -f12, f12);
            }
            this.field_1 += f11;
        } else if (this.field_0.field_7 == 3) {
            double d8 = 0.825;
            if (class363.a(Class441.q())) {
                d8 = class363.b(Class441.q()).h() == 0 ? 0.8 : 0.75;
            }
            d3 = d8 * (this.field_0.field_6 - d4);
            this.field_0.field_5 = this.field_0.field_6 - d3;
        } else {
            Class433 class433 = Class192.c() == 13 ? class363.s().k().b(0.0, class363.D(), 0.0) : class363.s().b(0.0, class363.D(), 0.0);
            List list = Class336.t().b(class363, class433);
            if ((list.size() > 0 || class363.J()) && this.field_0.field_7 > 0) {
                this.field_0.field_7 = class363.aF() != 0.0f || class363.ay() != 0.0f ? 1 : 0;
            }
            this.field_0.field_5 = this.field_0.field_6 - this.field_0.field_6 / 159.0;
        }
        this.field_0.field_5 = Math.max(this.field_0.field_5, d4);
        if (this.field_0.field_7 > 0) {
            double d10 = class363.bg().j();
            d3 = class363.bg().h();
            float f13 = class363.U();
            if (d10 == 0.0 && d3 == 0.0) {
                class768.setX(0.0);
                class768.setZ(0.0);
            } else if (d10 != 0.0) {
                if (d3 > 0.0) {
                    f13 += (float)(d10 > 0.0 ? -45 : 45);
                } else if (d3 < 0.0) {
                    f13 += (float)(d10 > 0.0 ? 45 : -45);
                }
                if (d10 > 0.0) {
                    d10 = 1.0;
                } else if (d10 < 0.0) {
                    d10 = 1.0;
                    f13 -= 180.0f;
                }
            } else {
                if (d3 > 0.0) {
                    f13 += -90.0f;
                } else if (d3 < 0.0) {
                    f13 += 90.0f;
                }
                d10 = 1.0;
            }
            float f14 = Class193.a(-(this.field_1 - f13));
            f10 = this.field_0.field_8.a().floatValue();
            if (Math.abs(f14) >= f10) {
                f14 = Class193.a(f14, -f10, f10);
            }
            this.field_1 += f14;
            double d11 = Math.cos(Math.toRadians(this.field_1 + 90.0f));
            double d12 = Math.sin(Math.toRadians(this.field_1 + 90.0f));
            class768.setX(d10 * this.field_0.field_5 * d11);
            class768.setZ(d10 * this.field_0.field_5 * d12);
        }
        if (class363.aF() != 0.0f || class363.ay() != 0.0f) {
            ++this.field_0.field_7;
        }
    }

    @Override
    public void a(Class762 class762) {
        Class363 class363;
        if (class762.c() && ((class363 = Class336.k()).bg().j() != 0.0f || class363.bg().h() != 0.0f) && this.field_0.field_6 > 0.0 && this.field_0.field_7 > 0) {
            if (class762.isOnGround()) {
                if (this.field_2 > 0) {
                    Class762.setY(class762.getY() + (double)0.005f + (double)1.0E-4f * Math.random());
                }
                ++this.field_2;
            }
        }
    }
}

