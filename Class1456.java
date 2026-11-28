/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import manthe.Class1405;
import manthe.Class1424;
import manthe.Class1425;
import manthe.Class1438;
import manthe.Class1449;
import manthe.Class1462;
import manthe.Class1475;
import manthe.Class1481;
import manthe.Class1485;
import manthe.Class15;
import manthe.Class1521;
import manthe.Class154;
import manthe.Class192;
import manthe.Class193;
import manthe.Class255;
import manthe.Class277;
import manthe.Class301;
import manthe.Class303;
import manthe.Class336;
import manthe.Class341;
import manthe.Class363;
import manthe.Class390;
import manthe.Class394;
import manthe.Class464;
import manthe.Class473;
import manthe.Class740;
import manthe.Class762;
import manthe.Class774;
import manthe.Class920;
import manthe.Class938;

public class Class1456
extends Class1438 {
    private Class1462 field_0 = (Class1462)this.S();
    private int field_1;
    private float field_2;
    private float field_3;
    private double field_4;
    private boolean field_5;
    private boolean field_6;
    private boolean field_7;
    private Map<Integer, Integer> field_8 = new HashMap<Integer, Integer>();
    private static String[] field_9;

    public Class1456(Class1405 class1405, String string) {
        super(class1405, string);
        this.field_4 = this.method_0(5.0E-7, -5.0E-7);
    }

    @Override
    public void s() {
        this.field_7 = false;
        this.field_6 = false;
        this.field_1 = 0;
        Class363 class363 = Class336.k();
        if (class363.d()) {
            this.field_2 = class363.U();
            this.field_3 = class363.K();
        }
        this.field_8.clear();
    }

    @Override
    public void J() {
        this.field_7 = false;
        this.field_6 = false;
        this.field_1 = 0;
        this.field_8.clear();
    }

    @Override
    public void a(Class740 class740) {
        try {
            if (Class15.field_259.isAssignableFrom(class740.getGuiScreenObject().getClass())) {
                this.field_8.clear();
            }
        }
        catch (Exception exception) {
            this.field_8.clear();
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void a(Class762 class762) {
        Class363 class363;
        boolean bl;
        block60: {
            block61: {
                Class390 class390;
                boolean bl2;
                Class1425 class1425;
                block62: {
                    boolean bl3;
                    boolean bl4;
                    Class1475 class1475;
                    Class277 class277 = Class938.field_6.H();
                    if (class762.c()) {
                        this.method_2();
                    }
                    if ((class1475 = class277.b(Class1475.class)).N() && !class1475.U()) {
                        return;
                    }
                    if (this.field_0.field_4.u().booleanValue() && !Class255.f()) {
                        return;
                    }
                    if (this.field_0.field_9.u().booleanValue() && Class336.x().d()) {
                        return;
                    }
                    bl = Class192.c() < 23;
                    class1425 = Class938.field_6.H().b(Class1425.class);
                    bl2 = class1425.S() && !class277.a(Class1521.class) && !class277.a(Class1481.class) && !class277.a(Class1485.class);
                    class363 = Class336.k();
                    boolean bl5 = this.field_0.field_8.u() == false && !class363.aT() && !bl2;
                    boolean bl6 = bl4 = this.field_0.field_3.a().intValue() <= 50;
                    if (class762.a() == Class154.field_0) {
                        int n;
                        Class390 class3902;
                        if (this.field_0.field_36.a(this.field_0.field_3.a().intValue()) || bl4) {
                            this.field_0.T();
                        }
                        if (this.field_0.field_39 >= this.field_0.field_38.size()) {
                            this.field_0.field_39 = 0;
                        }
                        if (this.field_0.field_38.size() <= 0) {
                            this.field_1 = 0;
                            this.field_2 = class363.U();
                            return;
                        }
                        if (this.field_0.field_36.a(this.field_0.field_3.a().intValue()) || bl4) {
                            this.method_1();
                            this.field_0.field_36.d();
                        }
                        if ((class3902 = this.field_0.S()) == null) return;
                        if (!this.field_0.a(class3902)) {
                            this.field_0.T();
                            this.method_1();
                            return;
                        }
                        double d3 = class363.a(class3902);
                        if (!(d3 <= this.field_0.field_1.a())) return;
                        float[] fArray = this.field_0.c(class3902);
                        float f10 = Class193.a(this.field_0.a(class3902.z(), class3902.g(), this.field_2) + this.method_0(-3.0, 3.0), -180.0f, 180.0f);
                        if (f10 > 70.0f) {
                            f10 = 70;
                        } else if (f10 < -70.0f) {
                            f10 = -70;
                        }
                        float f11 = this.field_2;
                        float f12 = this.field_3;
                        if (!Class1449.field_0.V()) {
                            if (this.field_0.field_35.v() != this.field_0.field_34) {
                                if (this.field_0.field_35.v() == this.field_0.field_32) {
                                    float f13 = Class336.s().r();
                                    float f14 = f13 * 0.6f + 0.2f;
                                    float f15 = f14 * f14 * f14 * 8.0f;
                                    int n6 = Math.round(f10 / f15);
                                    int n10 = Math.round((fArray[1] - class762.getRotationPitch()) / f15);
                                    float f16 = (float)n6 * f15;
                                    float f17 = (float)n10 * f15;
                                    Class762.setRotationYaw(this.field_2 += f16);
                                    this.field_3 = class762.getRotationPitch() + f17;
                                    Class762.setRotationPitch(this.field_3);
                                } else {
                                    Class762.setRotationYaw(this.field_2 += f10 / 1.1f);
                                    this.field_3 = fArray[1] / 1.1f;
                                    Class762.setRotationPitch(this.field_3);
                                }
                                if (this.field_0.field_35.v() == this.field_0.field_31) {
                                    this.field_2 = class762.getRotationYaw();
                                    class363.i(this.field_2);
                                    this.field_3 = class762.getRotationPitch();
                                    class363.d(this.field_3);
                                }
                            } else {
                                this.field_2 = class363.U();
                                this.field_3 = class363.K();
                            }
                        }
                        if (class1425.N()) {
                            if (class3902.F() <= 15 && bl2 && !class363.aQ()) {
                                if (class1425.field_4.v() == class1425.field_2) {
                                    if (this.field_1 == 2) {
                                        this.field_1 = 0;
                                    }
                                    if (this.field_1 == 0) {
                                        if (class363.J()) {
                                            this.field_5 = true;
                                            class363.e(2);
                                            Class762.setY(class762.getY() + 0.0672268904 + this.field_4);
                                            Class762.setOnGround(false);
                                            Class762.setShouldAlwaysSend(true);
                                        }
                                    } else if (this.field_1 == 1) {
                                        if (class762.getY() == class363.l()) {
                                            if (class762.isOnGround()) {
                                                Class762.setOnGround(false);
                                                Class762.setShouldAlwaysSend(true);
                                            }
                                        }
                                    }
                                } else if (class1425.field_4.v() == class1425.field_3) {
                                    boolean bl7 = this.field_0.field_12.u().booleanValue() ? class363.s(0.5f) == 1.0f : this.field_0.field_37.a(this.field_0.U());
                                    boolean bl8 = (double)class363.a(class3902) <= (class363.c(class3902) ? this.field_0.field_2.a() : 3.25) && bl7;
                                    int n11 = this.field_8.getOrDefault(class3902.q(), 0);
                                    if ((class3902.aN() <= 0 && n11 >= 6 || n11 <= 0 && bl8 && this.T()) && class363.v() && class363.J()) {
                                        class363.e(2);
                                        Class762.setY(class762.getY() + 0.125 - this.field_4);
                                        Class762.setOnGround(false);
                                        this.field_5 = true;
                                        this.field_1 = 1;
                                    }
                                }
                            }
                        } else if (bl5) {
                            if (this.field_0.field_38.size() <= 0) return;
                            if (this.field_0.S() == null) return;
                            boolean bl9 = this.field_0.field_12.u().booleanValue() ? class363.s(0.5f) == 1.0f : this.field_0.field_37.a(this.field_0.U());
                            if (!bl9) return;
                            if (bl2 && class363.v() && (this.field_1 != 1 || !this.field_5)) {
                                if (class3902.F() <= 15) return;
                            }
                            Class920 class920 = this.a(f11, f12);
                            double d4 = Class1424.a(new Class920(class363.z(), class363.l(), class363.g()), class363.am(), class920, class3902.z(), class3902.l() + (double)class3902.n() / 2.0, class3902.g(), class3902.A(), class3902.n(), 0.85);
                            if (this.field_0.field_35.v() != this.field_0.field_34) {
                                if (!(d4 <= 0.1)) return;
                            }
                            if (d3 <= this.field_0.field_1.a()) {
                                if (bl) {
                                    class363.aO();
                                }
                                if (d3 <= this.field_0.field_2.a()) {
                                    this.field_8.put(class3902.q(), 0);
                                    Class336.K().a(class363, class3902);
                                    if (!bl) {
                                        class363.aO();
                                        class363.a4();
                                    }
                                } else if (!bl) {
                                    class363.aO();
                                    class363.a4();
                                }
                            }
                            this.field_0.field_37.d();
                            return;
                        }
                        if (this.field_0.field_8.x() == false) return;
                        if (!bl) return;
                        if (!class363.a_().d()) return;
                        if (!class363.a_().k().d()) return;
                        if (!class363.a_().k().a(Class15.field_43)) return;
                        class363.a(class363.a_(), 99999);
                        this.field_7 = false;
                        return;
                    }
                    if (class762.a() != Class154.field_1) return;
                    if (bl5) {
                        return;
                    }
                    if (this.field_0.field_38.size() <= 0 || this.field_0.S() == null) break block60;
                    class390 = this.field_0.S();
                    boolean bl10 = this.field_0.field_12.u().booleanValue() ? class363.s(0.5f) == 1.0f : (bl3 = this.field_0.field_37.a(this.field_0.U()));
                    if (!bl3) break block61;
                    if (!bl2 || !class363.v() || this.field_1 == 1 && this.field_5) break block62;
                    if (class390.F() <= 15) break block61;
                }
                Class920 class920 = this.a(class762.getRotationYaw(), class762.getRotationPitch());
                double d5 = 0.0;
                Class1424.a(new Class920(class363.z(), class363.l(), class363.g()), class363.am(), class920, class390.z(), class390.l() + (double)class390.n() / 2.0, class390.g(), class390.A(), class390.n(), 0.85);
                if (this.field_0.field_35.v() == this.field_0.field_34 || d5 <= 0.1) {
                    double d6 = class363.a(class390);
                    if (class1425.field_4.v() == class1425.field_3) {
                        boolean bl11;
                        int n = this.field_8.getOrDefault(class390.q(), 0);
                        boolean bl12 = bl11 = class390.aN() <= 0 && n >= 6 || n <= 0;
                        if (bl2 && class363.v() && class363.J() && bl11 && this.field_5) {
                            if (Class192.c() > 13) {
                                double d7 = -0.0784000015258789;
                                class363.bp().a(Class464.a(class363.z(), class762.getY() + d7, class363.g(), false));
                            } else {
                                double d8 = 0.04659999847412109;
                                class363.bp().a(Class464.a(class363.z(), class363.s().l() + d8, class363.l() + d8, class363.g(), false));
                            }
                        }
                    }
                    if (this.field_6 && Class336.k().aT() && bl) {
                        this.field_7 = true;
                        this.field_6 = false;
                        Class336.K().a(class363);
                        this.field_7 = false;
                        class363.a(class363.a_(), 99999);
                    }
                    if (d6 <= this.field_0.field_1.a()) {
                        if (bl) {
                            class363.aO();
                        }
                        if (d6 <= this.field_0.field_2.a()) {
                            this.field_8.put(class390.q(), 0);
                            Class336.K().a(class363, class390);
                            if (!bl) {
                                class363.aO();
                                class363.a4();
                            }
                            if (!this.field_6 && class363.aT() && bl) {
                                try {
                                    Class336.K().a(class363, class363.i(), class363.a_());
                                }
                                catch (Exception exception) {
                                    // empty catch block
                                }
                                this.field_6 = true;
                            }
                        } else if (!bl) {
                            class363.aO();
                            class363.a4();
                        }
                    }
                    this.field_0.field_37.d();
                    this.field_5 = false;
                }
            }
            ++this.field_1;
            if (this.field_1 <= 2) return;
            this.field_1 = 0;
            return;
        }
        if (!this.field_6) return;
        if (!this.field_0.field_37.a(200L)) return;
        if (!bl) return;
        if (this.field_0.field_8.u() == false) return;
        this.field_7 = true;
        Class336.K().a(class363);
        this.field_7 = false;
        this.field_6 = false;
    }

    @Override
    public void a(Class774 class774) {
        if (class774.getPacket().a(Class15.field_192) && this.field_0.field_8.x().booleanValue() && Class192.c() < 23 && !this.field_7 && this.field_0.field_38.size() > 0 && this.field_0.S() != null) {
            class774.a(true);
            return;
        }
        if (class774.getPacket().a(Class15.field_187) && this.field_0.field_11.u().booleanValue()) {
            class774.a(true);
        }
    }

    public Class920 a(float f10, float f11) {
        double d3 = -Math.sin(Math.toRadians(f11));
        double d4 = Math.cos(Math.toRadians(f11));
        double d5 = -d4 * Math.sin(Math.toRadians(f10));
        double d6 = d4 * Math.cos(Math.toRadians(f10));
        return new Class920(d5, d3, d6);
    }

    private float method_0(double d3, double d4) {
        return (float)(Math.random() * (d3 - d4) + d4);
    }

    private void method_1() {
        ++this.field_0.field_39;
        if (this.field_0.field_39 >= this.field_0.field_38.size()) {
            this.field_0.field_39 = 0;
        }
    }

    private void method_2() {
        Iterator iterator = Class336.t().k().iterator();
        while (iterator.hasNext()) {
            Object e10 = iterator.next();
            if (!Class15.field_15.isAssignableFrom(e10.getClass())) continue;
            Class390 class390 = new Class390(e10);
            this.field_8.put(class390.q(), this.field_8.getOrDefault(class390.q(), 0) - 1);
        }
        return;
    }

    public boolean a(double d3, double d4, double d5) {
        boolean bl = Class193.a(d4 - (double)((int)d4), 1) == 0.5;
        Class303 class303 = Class336.t().a(Class473.a(d3, d4 - (bl ? 0.0 : 0.1), d5));
        Class341 class341 = class303.f();
        boolean bl2 = bl ? class341.h() == Class301.i() : !class341.a(class303) || class341.h() == Class301.i();
        return !bl2;
    }

    public boolean T() {
        double[][] dArrayArray;
        boolean bl = false;
        Class363 class363 = Class336.k();
        double d3 = class363.z() - class363.T();
        double d4 = class363.g() - class363.X();
        for (double[] dArray : dArrayArray = new double[][]{{-0.35, -0.35}, {-0.35, 0.35}, {0.35, 0.35}, {0.35, -0.35}}) {
            double d5;
            double d6;
            double d7 = dArray[0];
            double d8 = dArray[1];
            double d10 = d7 + class363.z() + d3;
            if (!this.a(d10, d6 = -0.5 + class363.l(), d5 = d8 + class363.g() + d4)) continue;
            bl = true;
            break;
        }
        return !this.method_3(class363) || bl;
    }

    private boolean method_3(Class363 class363) {
        Class394 class394 = Class336.s();
        return class394.j().h() || class394.A().h() || class394.g().h() || class394.n().h() || class363.bg().j() != 0.0f || class363.bg().h() != 0.0f;
    }

    public static void b(String[] stringArray) {
        field_9 = stringArray;
    }

    public static String[] W() {
        return field_9;
    }

    static {
        if (Class1456.W() == null) {
            Class1456.b(new String[3]);
        }
    }
}

