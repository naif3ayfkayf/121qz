/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import manthe.Class1009;
import manthe.Class106;
import manthe.Class1197;
import manthe.Class133;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class1465;
import manthe.Class1484;
import manthe.Class15;
import manthe.Class150;
import manthe.Class169;
import manthe.Class172;
import manthe.Class191;
import manthe.Class258;
import manthe.Class28;
import manthe.Class296;
import manthe.Class315;
import manthe.Class336;
import manthe.Class37;
import manthe.Class389;
import manthe.Class41;
import manthe.Class424;
import manthe.Class426;
import manthe.Class434;
import manthe.Class455;
import manthe.Class60;
import manthe.Class769;
import manthe.Class870;
import manthe.Class909;
import manthe.Class938;
import manthe.Class967;
import manthe.Class980;

public class Class1493
extends Class1405 {
    private final Class172 field_0;
    private final Class137 field_1 = Class137.a(this, "Delay", "#", "", 0.0, 110.0, 300.0);
    private final Queue<Class870> field_2 = new ConcurrentLinkedQueue<Class870>();
    private final Class28 field_3 = new Class28();
    private final HashMap<Class, Comparator> field_4 = new HashMap();
    private final List<Integer> field_5 = new ArrayList<Integer>();
    private final Class967 field_6 = new Class967("On Key");
    private final Class967 field_7 = new Class967("Toggle");
    private final Class150 field_8 = Class150.a((Object)this, "Activation", this.field_6, this.field_6, this.field_7);
    private final Class133 field_9 = Class133.a(this, "Open Inventory", true);
    private boolean field_10 = true;
    private boolean field_11;
    private boolean field_12 = false;

    public Class1493() {
        super("AutoHotbar", -6656, Class106.field_2, "Automatically arranges hotbar to your liking.\nDoes not work in creative.");
        this.field_0 = Class172.a(this, "hotbar");
        this.field_8.a((Class169)this.field_9, this.field_7);
        this.a(this.field_8, this.field_9, this.field_1, this.field_0);
        this.method_0();
    }

    @Override
    public boolean p() {
        return this.field_8.v() == this.field_6;
    }

    public boolean V() {
        return this.N() && this.field_2.size() > 0 && (this.field_9.u() != false || Class336.x().e());
    }

    private void method_0() {
        Class37 class37 = new Class37(this);
        Class909 class909 = new Class909(this);
        Class60 class60 = new Class60(this);
        Class258 class258 = new Class258(this);
        Class1009 class1009 = new Class1009(this);
        this.field_4.put(Class15.field_43, class37);
        this.field_4.put(Class15.field_81, class37);
        this.field_4.put(Class15.field_121, class909);
        this.field_4.put(Class15.field_122, class909);
        this.field_4.put(Class15.field_115, class60);
        this.field_4.put(Class15.field_28, class258);
        this.field_4.put(Class15.field_42, class1009);
    }

    @Override
    public void s() {
        if (this.field_8.v() == this.field_6) {
            this.field_10 = true;
            this.field_11 = false;
        } else {
            this.field_10 = false;
            this.field_11 = false;
        }
        this.field_2.clear();
        this.field_3.d();
        this.field_5.clear();
    }

    @Override
    public void J() {
        super.J();
        this.field_10 = false;
        this.field_11 = false;
        this.field_2.clear();
        this.field_3.d();
        this.field_5.clear();
    }

    private Class434 method_1(Class434 class434, Class191 class191) {
        Class426 class426;
        Object object;
        if (Class336.x().a(Class15.field_29)) {
            object = new Class296(Class336.x());
            class426 = ((Class296)object).l();
        } else {
            class426 = Class336.k().aY();
        }
        object = new ArrayList();
        if (class191.b(class434.f())) {
            object.add(class434);
        }
        for (Class434 clazz2 : class426.f()) {
            if (!class191.b(clazz2.f()) || this.field_5.contains(clazz2.g()) || object.contains(clazz2)) continue;
            object.add(clazz2);
        }
        if (object.isEmpty()) {
            return null;
        }
        if (!class191.e()) {
            return (Class434)object.get(0);
        }
        Class455 class455 = class191.g();
        Class<?> clazz = class455.a().getClass();
        if (this.field_4.containsKey(clazz)) {
            Comparator comparator = this.field_4.get(clazz);
            object.sort(comparator);
            Collections.reverse(object);
            if (class191.b(class434.f()) && comparator.compare(object.get(0), class434) == 0) {
                return null;
            }
        }
        return (Class434)object.get(0);
    }

    private boolean method_2(int n) {
        Class426 class426;
        if (Class336.x().a(Class15.field_29)) {
            Class296 class296 = new Class296(Class336.x());
            class426 = class296.l();
        } else {
            class426 = Class336.k().aY();
        }
        int n6 = 0;
        while (n6 < 9) {
            Class434 class434 = class426.a(36 + n6);
            if (class434.f().e()) {
                return n6 == n;
            }
            ++n6;
        }
        return false;
    }

    private boolean method_3(Class434 class434) {
        Class424 class424 = class434.f();
        if (class424.d()) {
            Class455 class455 = class424.k();
            return class455.d();
        }
        return false;
    }

    private List<Class434> method_4(Class426 class426, Class434 class434, Class191 class191) {
        List<Class434> list = class426.f();
        ArrayList<Class434> arrayList = new ArrayList<Class434>();
        Class424 class424 = class434.f();
        if (class424.d()) {
            for (int i = 9; i < list.size(); ++i) {
                Class434 class4342 = class426.a(i);
                Class424 class4242 = class4342.f();
                if (!class4242.d() || !class191.b(class4242) || this.field_5.contains(i)) continue;
                arrayList.add(class4342);
            }
        }
        return arrayList;
    }

    private boolean method_5() {
        Class315 class315 = Class336.x();
        if (!class315.a(Class15.field_131)) {
            return false;
        }
        Class296 class296 = new Class296(class315);
        Class426 class426 = class296.l();
        int n = 9;
        while (n < 36) {
            Class434 class434 = class426.a(n);
            Class424 class424 = class434.f();
            if (class424.e()) {
                new Class980(Class1197.CLICK, n, 0, null).a(class426.g(), this.field_2);
                return true;
            }
            ++n;
        }
        return false;
    }

    private void method_6() {
        Class424 class424 = Class336.k().aU().f();
        if (class424.d() && this.method_5()) {
            this.field_11 = false;
            return;
        }
        if (this.field_8.v() == this.field_6) {
            this.d(false);
        }
        if (!Class336.x().e()) {
            Class336.k().aX();
            this.field_11 = false;
        }
        this.field_2.clear();
        this.field_3.d();
        this.field_5.clear();
        this.field_11 = false;
        this.field_12 = false;
    }

    @Override
    public void b(Class769 class769) {
        Class426 class426;
        Object object;
        if (Class938.field_6.H().b(Class41.class).U() || Class938.field_6.H().b(Class1465.class).S() || Class938.field_6.H().b(Class1484.class).S() || Class938.field_6.t().c()) {
            this.field_2.clear();
            this.field_3.d();
            this.field_5.clear();
            return;
        }
        if (Class336.k().a8().g()) {
            return;
        }
        if (this.field_11) {
            this.method_6();
            return;
        }
        if (Class336.x().a(Class15.field_29) && this.field_8.v() == this.field_7 && !this.field_9.u().booleanValue()) {
            return;
        }
        if (!Class336.x().a(Class15.field_131) && (this.field_8.v() == this.field_6 || this.field_9.u().booleanValue() && this.field_10)) {
            if (this.field_10) {
                int n = Class336.s().t().i();
                Class389.a(n, true);
                Class389.a(n);
                Class389.a(n, false);
            } else if (this.field_8.v() == this.field_6) {
                this.d(false);
            }
            return;
        }
        this.field_10 = false;
        this.field_11 = false;
        if (this.field_2.size() > 0) {
            if (this.field_3.a(this.field_1.a().intValue())) {
                this.field_2.poll().a();
                this.field_3.d();
                this.field_12 = true;
            }
            return;
        }
        if (Class336.x().a(Class15.field_131)) {
            object = new Class296(Class336.x());
            class426 = ((Class296)object).l();
        } else {
            class426 = Class336.k().aY();
        }
        object = this.field_0.r();
        boolean bl = false;
        if (object.size() == 9) {
            for (int i = 0; i < 9; ++i) {
                boolean bl2;
                Class191 class191 = (Class191)object.get(i);
                int n = 36 + i;
                Class434 class434 = class426.a(n);
                Class434 class4342 = this.method_1(class434, class191);
                if (class4342 == null) continue;
                Class424 class424 = class434.f();
                Class424 class4242 = class4342.f();
                if (class4342.equals(class434)) {
                    List<Class434> list;
                    this.field_5.add(n);
                    if (class424.d() && class424.n() < class424.h() && !(list = this.method_4(class426, class434, class191)).isEmpty()) {
                        class4342 = list.get(0);
                    }
                }
                if (class4342.equals(class434)) continue;
                if (this.field_9.u().booleanValue() && !Class336.x().a(Class15.field_131)) {
                    this.field_10 = true;
                    this.field_11 = false;
                    return;
                }
                this.field_5.add(n);
                this.field_5.add(class4342.g());
                int n6 = 0;
                if (class424.d()) {
                    n6 += class424.h();
                }
                boolean bl3 = !this.method_3(class434);
                boolean bl4 = bl2 = this.method_2(i) && class4342.g() < 36;
                new Class980(bl2 ? Class1197.SHIFTCLICK : (bl3 ? Class1197.SWAP : Class1197.MOVE), class4342.g(), n, null).a(class426.g(), this.field_2);
                if ((n6 += class4242.n()) > class4242.h()) {
                    new Class980(Class1197.CLICK, class4342.g(), n, null).a(class426.g(), this.field_2);
                }
                bl = true;
                break;
            }
        }
        if (!bl && this.field_8.v() == this.field_6) {
            this.field_11 = true;
            this.field_3.d();
        }
        if (this.field_12 && this.field_8.v() == this.field_7 && this.field_9.u().booleanValue() && this.field_2.isEmpty()) {
            this.field_11 = true;
        }
    }
}

