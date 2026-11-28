/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import manthe.Class106;
import manthe.Class1199;
import manthe.Class1233;
import manthe.Class133;
import manthe.Class135;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class175;
import manthe.Class192;
import manthe.Class212;
import manthe.Class255;
import manthe.Class296;
import manthe.Class315;
import manthe.Class336;
import manthe.Class389;
import manthe.Class424;
import manthe.Class434;
import manthe.Class476;
import manthe.Class507;
import manthe.Class755;
import manthe.Class769;
import manthe.Class842;
import manthe.Class885;
import manthe.Class921;
import org.lwjgl.input.Mouse;

public class Class1460
extends Class1405 {
    private final Class175 field_0 = Class175.a(this, "LeftClicker CPS", "#.#", "", 10.0, 14.0, 17.0, 20.0);
    private final Class133 field_1 = Class133.a((Object)this, "Hitselect", false, "upper hand in fights");
    private final Class133 field_2 = Class133.a((Object)this, "Combo Mode", false, "best with the wtap");
    private final Class175 field_3 = Class175.a((Object)this, "delay (Ms)", "#.#", "", 0.0, 1.0, 3.5, 6.0, 0.1, "Combo will function only if targets distance is between these values");
    private final Class133 field_4 = Class133.a((Object)this, "Disable click delay", true, "Disables Minecraft's delay between attacks upon missing hits");
    private final Class133 field_5 = Class133.a((Object)this, "Limit to items", false, "AutoClicker functions only while holding selected items");
    private final Class133 field_6 = Class133.a((Object)this, "Limit to items", false, "AutoClicker functions only while holding selected items");
    private final Class135 field_7 = Class135.a((Object)this, "autoclicker-alloweditems", "Allowed Items", Class135.field_0, new Class842("swords"));
    private final Class135 field_8 = Class135.a((Object)this, "autoclicker-alloweditems-right", "Allowed Items", Class135.field_0, new Class842("blocks"));
    private final Class175 field_9 = Class175.a((Object)this, "Active distance", "#.#", "", 0.0, 1.0, 3.5, 6.0, 0.1, "Combo will work only if targets distance is between these values");
    private final Class133 field_10 = Class133.a((Object)this, "Inventory Fill", false, "AutoClicker functions while in inventory for refilling items");
    private final Class1233 field_11 = new Class1233(this, 0, true, true);
    private final Class1233 field_12 = new Class1233(this, 1, false, false);
    private final Queue<Class885> field_13 = new ConcurrentLinkedQueue<Class885>();
    boolean field_14 = false;
    boolean field_15 = false;
    int field_16;
    private int field_17;
    private boolean field_18;
    private boolean field_19 = false;

    public Class1460() {
        super("AutoClicker", -62703, Class106.field_1, "Hold attack button to automatically click \n the AC is whiteListed");
        this.field_2.a(this.field_9, this.field_3);
        this.a(this.field_2, this.field_9, this.field_3, this.field_1, this.field_0);
        if (Class192.c() >= 15) {
            this.a(this.field_4);
        }
    }

    private List<Integer> method_0() {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        Object[] objectArray = Class336.k().aU().h();
        int i = 0;
        while (i < 9) {
            Class424 fG2 = new Class424(objectArray[i]);
            if (fG2.e()) {
                arrayList.add(i);
            }
            ++i;
        }
        return arrayList;
    }

    @Override
    public void a(Class755 kf2) {
        if (Class192.c() >= 15 && this.field_4.u().booleanValue() && Class255.f() && Class336.x().e()) {
            Class336.b(0);
        }
        if (this.field_1.u().booleanValue() && Class336.x().e() && Class336.k().a8().m()) {
            Class507 gb2 = Class336.I();
            if (gb2.d() && gb2.g().equals(Class476.f())) {
                if (Class255.f()) {
                    Class389 ei2 = Class336.s().m();
                    if (!ei2.h()) {
                        Class1233.method_7(this.field_11);
                    }
                    if (this.field_15) {
                        Class1233.method_8(this.field_11);
                        this.field_15 = false;
                    }
                }
                if (!this.field_10.u().booleanValue() || !Class336.x().a(Class15.field_29)) {
                    this.field_14 = true;
                    return;
                }
            } else if (Class255.f()) {
                Class389 ei3 = Class336.s().m();
                this.field_15 = ei3.h();
            }
        }
        this.field_14 = false;
    }

    private boolean method_1() {
        return this.field_14;
    }

    @Override
    public void J() {
        Class389 ei2 = Class336.s().m();
        Class389 ei3 = Class336.s().s();
        Class389.a(ei2.i(), Class255.f());
        if (Class255.d()) {
            Class1233.method_7(this.field_12);
        }
    }

    @Override
    public void s() {
        if (!this.field_18) {
            this.field_18 = true;
            new Class921(this).start();
            new Class212(this).start();
        }
    }

    private boolean method_2() {
        if (Class336.x().d()) {
            return true;
        }
        if (!this.method_3()) {
            return true;
        }
        Class424 fG2 = Class336.k().a_();
        return this.field_7.a(fG2, true);
    }

    private boolean method_3() {
        return this.field_6.u();
    }

    public boolean T() {
        if (Class336.k().e()) {
            return false;
        }
        return this.method_2();
    }

    private boolean method_4() {
        if (Class336.k().e()) {
            return false;
        }
        if (!this.field_5.u().booleanValue()) {
            return true;
        }
        Class424 fG2 = Class336.k().a_();
        return this.field_8.a(fG2, true);
    }

    private void method_5(Class296 dE2) {
        int n = Mouse.getEventX() * dE2.h() / Class336.F();
        int n22 = dE2.f() - Mouse.getEventY() * dE2.f() / Class336.H() - 1;
        this.field_13.add(new Class885(n, n22, null));
    }

    @Override
    public void b(Class769 kt2) {
        try {
            Class315 dX2 = Class336.x();
            if (!dX2.a(Class15.field_29)) {
                return;
            }
            if (!this.field_13.isEmpty()) {
                Class885 nQ2 = this.field_13.poll();
                Class296 dE2 = new Class296(dX2);
                this.method_6(dE2);
                this.field_13.clear();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private void method_6(Class296 dE2) {
        boolean bl;
        int n = -1;
        int n22 = Mouse.getEventX() * dE2.h() / Class336.F();
        int n32 = dE2.f() - Mouse.getEventY() * dE2.f() / Class336.H() - 1;
        Class434 fQ2 = dE2.a(n22, n32);
        int n42 = dE2.m();
        int n52 = dE2.p();
        boolean bl2 = bl = n22 < n42 || n32 < n52 || n22 >= n42 + dE2.n() || n32 >= n52 + dE2.j();
        if (fQ2.d()) {
            n = fQ2.g();
        }
        if (bl) {
            n = -1;
        }
        if (n >= 0) {
            boolean bl3 = false;
            Class424 fG2 = Class336.k().aU().f();
            if (fG2.e()) {
                bl3 = true;
            }
            if (bl3) {
                int n6 = this.method_0().size();
                if (this.field_16 != n && (n6 > 0 || n >= 36)) {
                    Class1199.a();
                    Class1199.d();
                    this.field_16 = n;
                }
            }
        }
    }

    static boolean method_7(Class1460 z12) {
        return z12.method_1();
    }

    static boolean method_8(Class1460 z12) {
        return z12.method_3();
    }

    static boolean method_9(Class1460 z12) {
        return z12.method_2();
    }

    static boolean method_10(Class1460 z12) {
        return z12.field_19;
    }

    static boolean method_11(Class1460 z12, boolean bl) {
        z12.field_19 = bl;
        return z12.field_19;
    }

    static Class133 method_12(Class1460 z12) {
        return z12.field_10;
    }

    static Class1233 method_13(Class1460 z12) {
        return z12.field_11;
    }

    static Class133 method_14(Class1460 z12) {
        return z12.field_2;
    }

    static Class1233 method_15(Class1460 z12) {
        return z12.field_12;
    }

    static boolean method_16(Class1460 z12) {
        return z12.method_4();
    }

    static List method_17(Class1460 z12) {
        return z12.method_0();
    }

    static void method_18(Class1460 z12, Class296 dE2) {
        z12.method_5(dE2);
    }

    static Class133 method_19(Class1460 z12) {
        return z12.field_2;
    }

    static Class175 method_20(Class1460 z12) {
        return z12.field_0;
    }

    static Class175 method_21(Class1460 z12) {
        return z12.field_3;
    }
}

