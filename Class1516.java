/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import a.Class4;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import manthe.Class1025;
import manthe.Class1026;
import manthe.Class1038;
import manthe.Class106;
import manthe.Class1063;
import manthe.Class1067;
import manthe.Class1072;
import manthe.Class1085;
import manthe.Class1086;
import manthe.Class1122;
import manthe.Class118;
import manthe.Class1217;
import manthe.Class1275;
import manthe.Class1277;
import manthe.Class1281;
import manthe.Class1287;
import manthe.Class1289;
import manthe.Class1290;
import manthe.Class1294;
import manthe.Class1296;
import manthe.Class1297;
import manthe.Class1300;
import manthe.Class1304;
import manthe.Class1308;
import manthe.Class1309;
import manthe.Class1316;
import manthe.Class1324;
import manthe.Class1327;
import manthe.Class1329;
import manthe.Class133;
import manthe.Class1333;
import manthe.Class1336;
import manthe.Class1342;
import manthe.Class136;
import manthe.Class1369;
import manthe.Class137;
import manthe.Class1387;
import manthe.Class1405;
import manthe.Class148;
import manthe.Class15;
import manthe.Class150;
import manthe.Class154;
import manthe.Class164;
import manthe.Class169;
import manthe.Class211;
import manthe.Class250;
import manthe.Class282;
import manthe.Class309;
import manthe.Class315;
import manthe.Class336;
import manthe.Class390;
import manthe.Class40;
import manthe.Class754;
import manthe.Class755;
import manthe.Class86;
import manthe.Class895;
import manthe.Class910;
import manthe.Class917;
import manthe.Class92;
import manthe.Class938;
import manthe.Class967;
import manthe.Class991;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class Class1516
extends Class1405 {
    private final static int field_0 = 2;
    private final static List<Class118> field_1 = new ArrayList<Class118>();
    public static Class1516 field_2;
    public static Color field_3;
    private static boolean field_4;
    private static Class1072 field_5;
    private final boolean field_6 = false;
    public int field_7 = 0;
    public Class133 field_8 = Class133.a((Object)this, "Blur Background", true, "Blur the background of the GUI");
    public Class133 field_9 = Class133.a((Object)this, "Rescale", true, "Rescales the GUI");
    public Class133 field_10 = Class133.a((Object)this, "Enable Multi-Keybinding", false, "Allows you to set multiple keys to be held together\nto toggle modules");
    public Class133 field_11 = Class133.a((Object)this, "GUI bind indicator", true, "Displays a message indicating your GUI keybind upon injecting.\nI.E. \"Press RSHIFT to open GUI\"");
    public Class133 field_12 = new Class164(this, this, "Smooth Font", true);
    public Class133 field_13 = Class133.a((Object)this, "Show Tooltips", true, "Toggles visibility of these");
    public Class137 field_14 = Class137.a(this, "Rainbow speed", "#.#", "", 0.1, 1.0, 10.0, 0.1, "Adjusts the speed of rainbow values");
    public Class133 field_15 = Class133.a(this, "Discord integration", false);
    public Class133 field_16 = Class133.a((Object)this, "Notifications", true, "Shows notifications");
    public Class133 field_17 = Class133.a((Object)this, "Toggle Alert", false, "Notifies you if a module is enabled/disabled.");
    public final Class967 field_18;
    public final Class967 field_19;
    public Class150 field_20;
    public final Class967 field_21;
    public final Class967 field_22;
    public final Class967 field_23;
    public Class150 field_24;
    public boolean field_25 = true;
    private boolean field_26;
    private int field_27 = -1;
    private boolean field_28;
    private Class92 field_29;
    private Class92 field_30;
    public Class92 field_31;
    public Class92 field_32;
    private Class92 field_33;
    private Class92 field_34;
    private Class1025 field_35;
    private Class1025 field_36;
    private Class1122 field_37;
    public static Class1297 field_38;
    public static Class1387 field_39;
    public static boolean field_40;
    private static List<Class1316> field_41;
    private static Class1316 field_42;
    private static Class148 field_43;
    private boolean field_44 = false;
    private static ImmutableList<Class1316> field_45;
    private static String field_46;

    public static void V() {
        field_41.clear();
        field_41.add(new Class1281());
        field_41.add(new Class1304());
        field_41.add(new Class1327());
        field_41.add(new Class1336(Class106.field_1));
        field_41.add(new Class1336(Class106.field_4));
        field_41.add(new Class1336(Class106.field_3));
        field_41.add(new Class1336(Class106.field_2));
        field_41.add(new Class1336(Class106.field_5));
        field_41.add(new Class1336(Class106.field_6));
        field_41.add(new Class1275());
        field_41.add(new Class1333());
        field_41.add(new Class1290());
        field_41.add(new Class1308());
        field_41.add(new Class1309());
        field_41.add(new Class1294());
        field_41.add(new Class1296());
        field_41.add(new Class1287());
        field_41.add(new Class1277());
        field_41.add(new Class1329());
        field_41.add(new Class1324());
        field_41.add(new Class1289());
        field_41.add(new Class1300());
        field_45 = ImmutableList.copyOf(field_41);
    }

    public Class1516() {
        super("GUI", 54, 0, Class106.field_0, "Shift click any module button to bind it to a key.\n(You can shift click this to bind the GUI)\nHold TAB to view modules binds.");
        field_2 = this;
        this.field_27 = Class336.s().x();
        ((Class991)this.field_12.c()).a(new Class211(this));
        this.field_21 = new Class967("Floating", 0.8);
        this.field_22 = new Class967("Integrated", 0.8);
        this.field_23 = new Class967("None", 0.8);
        this.field_24 = Class150.a((Object)this, "Search bar style", "Switch between search bar styles", this.field_21, this.field_22, this.field_23, this.field_21);
        this.field_18 = new Class967("Old theme", 0.8);
        this.field_19 = new Class967("New theme", 0.8);
        this.field_20 = Class150.a((Object)this, "GUI Theme", "Switch between the old and new gui themes", this.field_19, this.field_19, this.field_18);
        ((Class1086)this.field_20.c()).a(new Class40(this));
        this.field_16.a(new Class169[]{this.field_17});
        this.a(this.field_20, this.field_8, this.field_9, this.field_10, this.field_11, this.field_12, this.field_13, this.field_15, this.field_16, this.field_17, this.field_14, this.field_24);
    }

    public static void a(Class1072 class1072) {
        field_5 = class1072;
    }

    public static void b(Class1072 class1072) {
        if (field_5 != null && field_5.equals(class1072)) {
            field_5.a(false);
            field_5 = null;
        }
    }

    public static void X() {
        if (field_5 != null && Class1516.field_2.field_13.u().booleanValue() && field_5.e()) {
            GL11.glPushMatrix();
            GL11.glTranslated(0.0, 0.0, 300.0);
            Class917.b(field_5.t() - 1.0, field_5.k() - 2.0, field_5.t() + field_5.q() + 4.0, field_5.k() + field_5.b() + 2.0, 0.0, 0.0, 0.0, 0.8);
            field_5.c(true);
            GL11.glPopMatrix();
        }
    }

    public static void a(Class118 class118) {
        field_1.add(class118);
    }

    public void ae() {
        this.a(this.field_29);
    }

    public void aj() {
        Class895.field_6.an();
        this.a(this.field_30);
    }

    public void a(Class1085 class1085) {
        this.a(this.field_33);
        Class895.field_9.a(class1085);
    }

    @Override
    public void z() {
        super.z();
        if (this.N()) {
            if (this.field_9.u().booleanValue() && this.field_25) {
                this.field_27 = Class336.s().x();
                Class336.s().c(2);
            }
            Class336.a(new Class315(Class4.getGuiObject()));
            this.field_25 = false;
        } else {
            this.field_25 = true;
            this.g(false);
        }
    }

    public void c(Class754 class754) {
        Class938.field_6.t().field_27.L();
    }

    public void b(Class755 class755) {
        if (Class336.x().d() && Class336.x().a(Class15.field_261) && this.d()) {
            this.a(this.field_32);
            this.z();
        }
        Class938.field_6.I().a(this.field_15.u());
        Class938.field_6.t().g();
        if (field_38 != null && !field_38.b()) {
            field_38 = null;
        }
        for (Class1316 object : field_41) {
            object.z();
        }
        if (this.field_9.u().booleanValue()) {
            if (this.field_27 == -1) {
                this.field_27 = Class336.s().x();
                Class336.s().c(2);
            }
        } else if (this.field_27 != -1) {
            Class336.s().c(this.field_27);
            this.field_27 = -1;
        }
        if (this.field_7++ > 20) {
            this.field_7 = 0;
        }
        if (class755.a() == Class154.field_0) {
            for (Class169 class169 : Class938.field_6.o().a()) {
                Object object;
                if (!(class169 instanceof Class136) || !((Class136)(object = (Class136)class169)).J()) continue;
                ((Class136)object).y();
            }
            for (Class1405 class1405 : Class938.field_6.H().e()) {
                for (Class169 class169 : class1405.r()) {
                    Class136 class136;
                    if (!(class169 instanceof Class136) || !(class136 = (Class136)class169).J()) continue;
                    class136.y();
                }
            }
        }
    }

    public void W() {
        int n = GL11.glGetInteger(3009);
        float f10 = GL11.glGetFloat(3010);
        GL11.glAlphaFunc(516, 0.0f);
        if (Class336.x().e() || !Class336.x().a().getClass().isInstance(Class4.getGuiObject())) {
            boolean bl = this.field_9.u() != false && Class895.field_12.field_9.u() != false;
            float f11 = 0.0f;
            if (bl) {
                float f12 = Class1516.ac();
                f11 = 1.0f / f12;
                GL11.glScalef((float)f12, (float)f12, (float)f12);
            }
            this.method_0();
            if (bl) {
                GL11.glScalef((float)f11, (float)f11, (float)f11);
            }
        }
        GL11.glAlphaFunc((int)n, (float)f10);
    }

    public static float ac() {
        Class282 class282 = Class282.a(new Class336(), Class336.F(), Class336.H());
        int n = class282.f();
        return (float)(n == 5 ? 0.4 : (n == 4 ? 0.5 : (n == 3 ? 0.66666 : (n == 2 ? 1.0 : (n == 1 ? 2.0 : (n == 0 ? 0.5 : 1.0))))));
    }

    public Color a(Object object) {
        if (!Class15.field_15.isInstance(object)) {
            return null;
        }
        if (object.equals(Class336.k())) {
            return null;
        }
        Class390 class390 = new Class390(object);
        float f10 = class390.a(Class336.k());
        if (!Class15.field_32.isInstance(object)) {
            return null;
        }
        if (Class938.field_6.N().c(class390.S()) && Class938.field_6.N().field_4.u().booleanValue()) {
            return Class938.field_6.N().field_5.K();
        }
        if (Class938.field_6.b().a(class390.S()) && Class938.field_6.b().field_4.u().booleanValue()) {
            return Class938.field_6.b().field_5.K();
        }
        return Color.WHITE;
    }

    private void method_0() {
        Class910.c().d();
        if (this.ab()) {
            for (Class1316 class1316 : field_41) {
                if (!class1316.b() || !class1316.ai()) continue;
                class1316.B();
            }
        } else {
            for (Class1025 class1025 : Class938.field_6.F().d()) {
                if (class1025.ai()) {
                    class1025.c(true);
                    continue;
                }
                if (!(class1025 instanceof Class1026)) continue;
                ((Class1026)class1025).p(true);
            }
        }
    }

    public List<Class1025> Y() {
        CopyOnWriteArrayList<Class1025> copyOnWriteArrayList = new CopyOnWriteArrayList<Class1025>();
        copyOnWriteArrayList.addAll(this.field_34.a());
        return copyOnWriteArrayList;
    }

    public void a(Class282 class282) {
        if (this.ab()) {
            this.method_1(class282);
        } else {
            this.method_2(class282);
        }
    }

    public void U() {
        double d3 = 32.0;
        double d4 = 32.0;
        double d5 = 0.0;
        UnmodifiableIterator unmodifiableIterator = field_45.iterator();
        while (unmodifiableIterator.hasNext()) {
            Class1316 class1316 = (Class1316)unmodifiableIterator.next();
            if (!class1316.ab() || !class1316.ag()) continue;
            if (d3 + class1316.e() > (double)Class336.p().g()) {
                d3 = 24.0;
                d4 += d5 + 8.0;
                d5 = 0.0;
            }
            if (class1316.f() > d5) {
                d5 = class1316.f();
            }
            class1316.c(d3);
            class1316.a(d4);
            class1316.M();
            d3 += class1316.e() + 2.0;
        }
        return;
    }

    private void method_1(Class282 class282) {
        Class1316 class1316;
        this.field_12.a((Boolean)true);
        CopyOnWriteArrayList<Class1316> copyOnWriteArrayList = new CopyOnWriteArrayList<Class1316>();
        copyOnWriteArrayList.addAll(field_41);
        CopyOnWriteArrayList<Class1316> copyOnWriteArrayList2 = new CopyOnWriteArrayList<Class1316>();
        copyOnWriteArrayList2.addAll(copyOnWriteArrayList);
        Collections.reverse(copyOnWriteArrayList);
        Iterator iterator = copyOnWriteArrayList2.iterator();
        while (true) {
            block10: {
                Class1316 class13162;
                Iterator iterator2;
                boolean bl;
                block11: {
                    block9: {
                        if (!iterator.hasNext()) break block9;
                        class1316 = (Class1316)iterator.next();
                        if (!class1316.b()) continue;
                        if (!class1316.x()) break block10;
                        bl = true;
                        iterator2 = copyOnWriteArrayList.iterator();
                        break block11;
                    }
                    if (field_39 != null) {
                        field_39.C();
                    }
                    if (field_38 != null) {
                        boolean bl2 = field_38.y();
                        field_38.e(false);
                        field_38.C();
                        field_38.e(bl2);
                        if (field_38.F() != null && field_38.F().U()) {
                            field_38.F().Z();
                        }
                    }
                    break;
                }
                while (iterator2.hasNext() && !(class13162 = (Class1316)iterator2.next()).equals(class1316)) {
                    if (!class13162.b() || !class13162.x()) continue;
                    bl = false;
                }
                if (bl) {
                    class1316.E();
                }
            }
            class1316.C();
        }
        iterator = copyOnWriteArrayList2.iterator();
        while (iterator.hasNext()) {
            class1316 = (Class1316)iterator.next();
            if (class1316.b() && class1316.j(class282)) {
                class1316.aj().a(true);
                class1316.aj().C();
                continue;
            }
            class1316.aj().a(false);
        }
        return;
    }

    private void method_2(Class282 class282) {
        List<Class1025> list = this.Y();
        ArrayList<Class1067> arrayList = new ArrayList<Class1067>();
        for (Class1025 class1014 : list) {
            if (!class1014.e()) {
                if (!class1014.ae()) continue;
                class1014.c();
                continue;
            }
            class1014.c();
            class1014.c(false);
            boolean bl = class1014.a(class282);
            if (bl && Keyboard.isKeyDown(62)) {
                class1014.i(class282);
                class1014.k(class282);
            }
            if (!bl) continue;
            boolean bl2 = class1014.h(class282);
            boolean bl3 = class1014.d(class282);
            String string = class1014.H();
            double d3 = Class336.m().c(string);
            double d4 = Class336.m().b(string);
            double d5 = bl2 ? (double)class282.g() - d3 : class1014.t();
            double d6 = bl3 ? (double)class282.h() - d4 : class1014.k();
            Class1067 class1067 = class1014.ab();
            class1067.a(d5 - 4.0);
            class1067.d(d6);
            class1067.c(class1067.z().H() + 4.0);
            class1067.b(10.0);
            class1067.a(true);
            arrayList.add(class1067);
        }
        Iterator<Class1025> iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            Class1067 class1067 = (Class1067)((Object)iterator.next());
            class1067.c();
            class1067.c(true);
        }
        return;
    }

    public void af() {
        Iterator<Class1316> iterator = field_41.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                Class1516.b(Class1281.class).aq();
                return;
            }
            Class1316 class1316 = iterator.next();
            if (!class1316.af() || !class1316.b()) continue;
            Class282 class282 = Class336.p();
            class1316.a((double)class282.g() / 2.0 - class1316.e() / 2.0, (double)class282.h() / 2.0 - class1316.f() / 2.0);
        }
    }

    public void b(Object object) {
        Class938.field_6.M().field_2.a(object);
        Class895.field_13.al();
        Class1516.b(field_5);
        if (this.field_34.equals(this.field_32) || this.field_34.equals(this.field_31)) {
            this.ae();
        } else if (!this.field_34.equals(this.field_29)) {
            this.ae();
            Class938.field_6.c(true);
            return;
        }
        if (this.field_9.u().booleanValue() && this.field_27 != -1) {
            Class336.s().c(this.field_27);
        }
        if (Class938.field_6.H().b(Class1516.class).field_8.u().booleanValue()) {
            Class910.c().b();
        }
        if (!Class938.field_6.field_15) {
            this.z();
        }
    }

    public boolean ad() {
        return this.field_25;
    }

    public boolean Z() {
        return this.field_28;
    }

    public void g(boolean bl) {
        this.field_28 = bl;
    }

    @Override
    public void k() {
        field_4 = this.field_12.u();
        this.field_34 = this.field_29 = new Class92(Class938.field_6.F().d());
        this.field_30 = new Class92(Class895.field_6, Class895.field_7, Class895.field_8);
        this.field_31 = new Class92(Class895.field_15);
        this.field_32 = new Class92(Class895.field_14);
        this.field_33 = new Class92(Class895.field_9);
        this.field_29.a().addAll(Class895.field_10.am());
    }

    public void am() {
        int n = GL11.glGetInteger(3009);
        float f10 = GL11.glGetFloat(3010);
        GL11.glAlphaFunc(516, 0.0f);
        if (this.field_8.u().booleanValue()) {
            Class910.c().f();
        } else {
            Class910.c().b();
        }
        Class910.c().d();
        Class282 class282 = Class282.a(new Class336(), Class336.F(), Class336.H());
        Class309 class309 = Class336.m();
        String string = "v4 Ghost Edition";
        class309.d(string, (double)(class282.g() - class309.c(string) - 10), (double)(class282.h() - 10), -1);
        Class148 class148 = new Class148(0.0, 0.0, class282.g(), class282.h());
        if (field_43 != null && (class148.d() != field_43.d() || class148.c() != field_43.c())) {
            this.af();
        }
        field_43 = class148;
        this.a(class282);
        Class895.field_13.p(false);
        if (!this.ab()) {
            Class1516.X();
        }
        GL11.glAlphaFunc((int)n, (float)f10);
    }

    public void f(boolean bl) {
        this.field_26 = bl;
    }

    public boolean ah() {
        return this.field_26;
    }

    public Class92 ak() {
        return this.field_34;
    }

    public void a(Class92 class92) {
        if (this.field_34 != class92) {
            Class1516.b(field_5);
        }
        this.field_34.a(null);
        this.field_34 = class92;
    }

    public void a(Class1025 class1025) {
        if (class1025 instanceof Class1038 || this.field_34 == null || this.field_34.a() == null) {
            return;
        }
        List<Class1025> list = this.field_34.a();
        if (!list.contains(class1025)) {
            return;
        }
        list.remove(class1025);
        list.add(class1025);
    }

    public void b(Class1025 class1025) {
        this.field_36 = class1025;
    }

    public void a(int n, int n6, int n10) {
        block10: {
            Iterator iterator;
            Class1217 class1217;
            block9: {
                block8: {
                    if (!this.ab()) break block8;
                    Class86 class86 = Class917.b();
                    class1217 = new Class1217(class86.field_0, class86.field_1, Class250.a(n10));
                    if (field_38 != null) {
                        boolean bl = !(field_38 instanceof Class1342);
                        field_38.b(class1217);
                        if (bl) {
                            return;
                        }
                    }
                    CopyOnWriteArrayList<Class1316> copyOnWriteArrayList = new CopyOnWriteArrayList<Class1316>(field_41);
                    Collections.reverse(copyOnWriteArrayList);
                    for (Class1316 class1316 : copyOnWriteArrayList) {
                        if (!class1316.b() || !class1316.aj().b() || !class1316.aj().x()) continue;
                        class1316.aj().J();
                        return;
                    }
                    iterator = copyOnWriteArrayList.iterator();
                    break block9;
                }
                Class1025 class1025 = null;
                List<Class1025> list = this.Y();
                Collections.reverse(list);
                for (Class1025 class10252 : list) {
                    class10252.b(n, n6, n10);
                }
                for (Class1025 class10252 : list) {
                    if (!class10252.a(n, n6, n10)) continue;
                    class1025 = class10252;
                    break;
                }
                if (class1025 == null) break block10;
                if (class1025 instanceof Class1063 && this.field_36 != null) {
                    this.a(this.field_36);
                    this.field_36 = null;
                } else {
                    this.a(class1025);
                }
                break block10;
            }
            while (iterator.hasNext()) {
                Class1316 class1316;
                class1316 = (Class1316)iterator.next();
                if (!class1316.b() || !class1316.q().b(class1217.a(), class1217.b())) continue;
                class1316.ac();
                class1316.b(class1217);
                break;
            }
        }
    }

    public static void a(Class1316 class1316) {
        field_41.remove(class1316);
        field_41.add(class1316);
        field_42 = class1316;
    }

    public void aa() {
        List<Class1025> list = this.Y();
        Collections.reverse(list);
        for (Class1025 class1025 : list) {
            if (!class1025.e() || !class1025.g()) continue;
            this.field_35 = class1025;
            break;
        }
    }

    public static List<Class1316> T() {
        return field_41;
    }

    public Class1025 ao() {
        return this.field_35;
    }

    public Class1122 S() {
        return this.field_37;
    }

    public void a(Class1122 class1122) {
        this.field_37 = class1122;
    }

    public void a(Class1122 class1122, boolean bl) {
        if (bl && this.field_37 != null && !this.field_37.equals(class1122)) {
            this.field_37.e(false);
        }
        if (bl) {
            // empty if block
        }
    }

    public static Class1316 ap() {
        return field_42;
    }

    public static void e(String string) {
        Class1316 class1316 = null;
        for (Class1316 class13162 : field_41) {
            if (!(class13162 instanceof Class1336) || !((Class1336)class13162).al().equalsIgnoreCase(string)) continue;
            class13162.a(!class13162.b());
            class1316 = class13162;
        }
        if (class1316 != null) {
            class1316.ac();
        }
    }

    public static void a(Class clazz) {
        Object t = Class1516.b(clazz);
        if (t != null) {
            ((Class1316)t).a(!((Class1297)t).b());
            ((Class1316)t).ac();
        }
    }

    public static <T extends Class1316> T b(Class<T> clazz) {
        Class1316 class1316;
        Iterator<Class1316> iterator = field_41.iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!(class1316 = iterator.next()).getClass().getCanonicalName().equals(clazz.getCanonicalName()));
        return (T)class1316;
    }

    public static Class1316 f(String string) {
        Class1316 class1316;
        Iterator<Class1316> iterator = field_41.iterator();
        do {
            if (iterator.hasNext()) continue;
            return null;
        } while (!((class1316 = iterator.next()) instanceof Class1336) || !((Class1336)class1316).al().equalsIgnoreCase(string));
        return class1316;
    }

    public static void an() {
        Iterator<Class1316> iterator = field_41.iterator();
        while (iterator.hasNext()) {
            Class1316 class1316 = iterator.next();
            if (!(class1316 instanceof Class1336) || class1316 instanceof Class1304) continue;
            int n = ((Class1336)class1316).ao();
            if (!(class1316.Y() instanceof Class1369)) continue;
            ((Class1369)class1316.Y()).a(n);
        }
        return;
    }

    public static void a(Class106 class106) {
        Iterator<Class1316> iterator = field_41.iterator();
        while (iterator.hasNext()) {
            Class1316 class1316 = iterator.next();
            if (!Class1516.field_2.field_24.v().equals(Class1516.field_2.field_22) && class1316 instanceof Class1304 || !(class1316 instanceof Class1336) || !((Class1336)class1316).an().equals(class106)) continue;
            int n = ((Class1336)class1316).ao();
            if (!(class1316.Y() instanceof Class1369)) continue;
            ((Class1369)class1316.Y()).a(n);
        }
        return;
    }

    public static boolean aq() {
        Class1316 class1316;
        Iterator<Class1316> iterator = field_41.iterator();
        do {
            if (iterator.hasNext()) continue;
            return false;
        } while (!(class1316 = iterator.next()).af() || !class1316.b());
        return true;
    }

    public boolean ab() {
        if (this.ak() != null && (this.ak().equals(this.field_32) || this.ak().equals(this.field_31))) {
            return false;
        }
        return this.field_20 == null || this.field_20.v().equals(this.field_19);
    }

    public static boolean ag() {
        return field_4;
    }

    static boolean method_3(boolean bl) {
        field_4 = bl;
        return field_4;
    }

    static boolean method_4(Class1516 class1516) {
        return class1516.field_44;
    }

    static boolean method_5(Class1516 class1516, boolean bl) {
        class1516.field_44 = bl;
        return class1516.field_44;
    }

    static {
        field_3 = Color.WHITE;
        Class1516.g(null);
        field_41 = new CopyOnWriteArrayList<Class1316>();
    }

    public static void g(String string) {
        field_46 = string;
    }

    public static String ai() {
        return field_46;
    }
}

