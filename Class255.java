/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class1067;
import manthe.Class1199;
import manthe.Class1236;
import manthe.Class133;
import manthe.Class136;
import manthe.Class1389;
import manthe.Class1401;
import manthe.Class1405;
import manthe.Class1475;
import manthe.Class1481;
import manthe.Class1485;
import manthe.Class15;
import manthe.Class150;
import manthe.Class1521;
import manthe.Class169;
import manthe.Class184;
import manthe.Class192;
import manthe.Class287;
import manthe.Class336;
import manthe.Class346;
import manthe.Class349;
import manthe.Class350;
import manthe.Class356;
import manthe.Class363;
import manthe.Class389;
import manthe.Class390;
import manthe.Class397;
import manthe.Class404;
import manthe.Class405;
import manthe.Class424;
import manthe.Class56;
import manthe.Class57;
import manthe.Class935;
import manthe.Class938;
import manthe.Class945;
import manthe.Class967;
import manthe.Class971;
import manthe.Class991;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class Class255 {
    private final static HashMap<Character, Color> field_0 = new HashMap();
    public static boolean field_1;
    public static boolean field_2;
    public static String field_3;
    public final Class1067 field_4 = new Class1067("Sync Settings", false);
    public final Class133 field_5 = Class133.a((Object)this, "Teams by server", false, "Ignore players on your team designated by the server\n\u00a7cThis is not guaranteed to be accurate, as server teams are assigned by the server");
    public final Class133 field_6 = Class133.a((Object)this, "Teams by color", false, "Ignore players with the selected name color");
    public final Class133 field_7 = Class133.a((Object)this, "Recolor visuals", false, "Changes colors of visuals(Tracers, ESP) to their according team color");
    private final HashMap<Class967, Character> field_8 = new HashMap();
    private final Class967 field_9;
    private final Class967 field_10;
    private final Class967 field_11;
    private final Class967 field_12;
    private final Class967 field_13;
    private final Class967 field_14;
    private final Class967 field_15;
    private final Class967 field_16;
    private final Class967 field_17;
    private final Class967 field_18;
    private final Class967 field_19;
    private final Class967 field_20;
    private final Class967 field_21;
    private final Class967 field_22;
    private final Class967 field_23;
    private final Class967 field_24;
    public final Class133 field_25 = Class133.a((Object)this, "Auto-Detect color", true, "Automatically detects your team color\n\u00a7cThis is not guaranteed to be accurate, this relies on the server giving you the same name color as your teammates");
    private final List<Class169> field_26;
    public Class136 field_27 = Class136.a((Object)this, "Gui Color", new Color(5, 134, 105));
    public Class133 field_28 = Class133.a((Object)this, "MiddleClick friends", true, "Click middle mouse button to add the player you are hovering over as a friend");
    public Class133 field_29 = Class133.a((Object)this, "Mode Destruction", false, "Required for certain features.\nThis will make your game crash so you can escape staff or (screen Share).\nThis cannot be disabled once enabled.");
    public Class1401 field_30;
    public Class133 field_31 = Class133.a((Object)this, "Show NBT Tags", false, "Shows NBT tags set by the server.\nUseful for servers with custom items.");
    public Class133 field_32 = Class133.a((Object)this, "Enable on load", false, "Enable blatant mode upon injecting vape");
    public Class133 field_33 = Class133.a((Object)this, "Speed Check", false, "Disables any active movement modules\nwhen enabling another.");
    public Class133 field_34 = Class133.a((Object)this, "Lobby Check", false, "Temporarily disables certain features in server lobbies.");
    public Class133 field_35 = Class133.a((Object)this, "Sanity Check", false, "Disables all modules when you connect/disconnect from a server.");
    public Class133 field_36 = Class133.a((Object)this, "Health prediction", false, "Estimates player health on pvp servers\nBy default attacks and health pots will be estimated\nNOTE: This feature may not always be accurate!");
    public Class133 field_37 = Class133.a((Object)this, "Estimate Food", true, "Automatically estimates food + healing from food.");
    public Class133 field_38 = Class133.a((Object)this, "Estimate Fall", true, "Automatically estimates damage from falling.");
    public Class150 field_39;
    private static int field_40;

    public Class255() {
        this.field_9 = new Class967("\u00a7aGreen", 0.8);
        this.field_8.put(this.field_9, Character.valueOf('a'));
        this.field_10 = new Class967("\u00a72Dark Green", 0.8);
        this.field_8.put(this.field_10, Character.valueOf('2'));
        this.field_11 = new Class967("\u00a7cRed", 0.8);
        this.field_8.put(this.field_11, Character.valueOf('c'));
        this.field_12 = new Class967("\u00a74Dark Red", 0.8);
        this.field_8.put(this.field_12, Character.valueOf('4'));
        this.field_13 = new Class967("\u00a7eYellow", 0.8);
        this.field_8.put(this.field_13, Character.valueOf('e'));
        this.field_14 = new Class967("\u00a76Gold", 0.8);
        this.field_8.put(this.field_14, Character.valueOf('6'));
        this.field_15 = new Class967("\u00a79Blue", 0.8);
        this.field_8.put(this.field_15, Character.valueOf('9'));
        this.field_16 = new Class967("\u00a71Dark Blue", 0.8);
        this.field_8.put(this.field_16, Character.valueOf('1'));
        this.field_17 = new Class967("\u00a7bAqua", 0.8);
        this.field_8.put(this.field_17, Character.valueOf('b'));
        this.field_18 = new Class967("\u00a73Dark Aqua", 0.8);
        this.field_8.put(this.field_18, Character.valueOf('3'));
        this.field_19 = new Class967("\u00a7dPurple", 0.8);
        this.field_8.put(this.field_19, Character.valueOf('d'));
        this.field_20 = new Class967("\u00a75Dark Purple", 0.8);
        this.field_8.put(this.field_20, Character.valueOf('5'));
        this.field_21 = new Class967("\u00a77Gray", 0.8);
        this.field_8.put(this.field_21, Character.valueOf('7'));
        this.field_22 = new Class967("\u00a78Dark Gray", 0.8);
        this.field_8.put(this.field_22, Character.valueOf('8'));
        this.field_23 = new Class967("\u00a7fWhite", 0.8);
        this.field_8.put(this.field_23, Character.valueOf('f'));
        this.field_24 = new Class967("\u00a70Black", 0.8);
        this.field_8.put(this.field_24, Character.valueOf('0'));
        this.field_39 = Class150.a((Object)this, "Your team color", "Uses this color to determine your team", this.field_9, 2, this.field_12, this.field_11, this.field_14, this.field_13, this.field_10, this.field_9, this.field_17, this.field_18, this.field_16, this.field_15, this.field_19, this.field_20, this.field_23, this.field_21, this.field_22, this.field_24);
        this.field_6.a(this.field_7, this.field_25, this.field_39);
        this.field_27.e(true);
        this.field_26 = new ArrayList<Class169>(Arrays.asList(this.field_27, this.field_5, this.field_6, this.field_7, this.field_25, this.field_39, this.field_28, this.field_34, this.field_35, this.field_31, this.field_29, this.field_32, this.field_33, this.field_36, this.field_37, this.field_38));
        this.field_36.a(this.field_37, this.field_38);
        if (Class938.C()) {
            ((Class991)this.field_29.c()).a().a(new Class935(this));
            ((Class991)this.field_29.c()).a().a(new Class1236(this));
        } else {
            ((Class991)this.field_29.c()).a().b(true);
            ((Class991)this.field_29.c()).b(true);
            ((Class991)this.field_29.c()).b("Blatant mode not yet available for this Minecraft version");
        }
        ((Class991)this.field_32.c()).a().a(new Class56(this));
        ((Class991)this.field_33.c()).a().a(new Class57(this));
        this.field_29.a(false);
        this.field_29.a(new Class169[]{this.field_32});
        this.field_29.a(new Class169[]{this.field_33});
    }

    public static boolean f() {
        int n = Class336.s().m().i();
        int n6 = 100 + n;
        if (n6 == 0) {
            return Class1199.e();
        }
        return Class1199.f();
    }

    public static boolean d() {
        int n = Class336.s().s().i();
        int n6 = 100 + n;
        if (n6 == 1) {
            return Class1199.f();
        }
        return Class1199.e();
    }

    public static boolean a(Class389 class389) {
        int n = class389.i();
        return n > 0 ? Keyboard.isKeyDown((int)n) : Mouse.isButtonDown((int)(100 + n));
    }

    public static double c(Class424 class424) {
        double d3 = 0.0;
        Class287 class287 = class424.f();
        if (class287.f() > 0) {
            Class350 class350 = new Class350(class287.g().toArray()[0]);
            d3 = class350.g();
        }
        d3 += (double)Class397.a(class424, Class405.f());
        return d3 += (double)((float)Class397.a(Class349.g().l(), class424) * 0.01f);
    }

    public static double a(Class424 class424) {
        double d3 = 0.0;
        Class287 class287 = class424.f();
        if (class287.f() > 0) {
            Class350 class350 = new Class350(class287.g().toArray()[0]);
            d3 = class350.g();
        }
        return d3 += (double)Class397.a(class424, Class405.f());
    }

    public static double b(Class424 class424) {
        double d3 = 0.0;
        Class287 class287 = class424.f();
        if (class287.f() > 0) {
            Class350 class350 = new Class350(class287.g().toArray()[0]);
            d3 = class350.g();
        }
        return d3 += (double)Class397.a(class424, Class405.f());
    }

    public static boolean a(int n) {
        if (n < 0) {
            return Mouse.isButtonDown((int)(100 + n));
        }
        return Keyboard.isKeyDown((int)n);
    }

    private static Color method_0(char c2) {
        if (field_0.containsKey(Character.valueOf(c2))) {
            return field_0.get(Character.valueOf(c2));
        }
        double[] dArray = new double[4];
        if (c2 == '4') {
            dArray[0] = 1.0;
            dArray[1] = 0.0;
            dArray[2] = 0.0;
        }
        if (c2 == 'c') {
            dArray[0] = 1.0;
            dArray[1] = 0.33;
            dArray[2] = 0.33;
        }
        if (c2 == '6') {
            dArray[0] = 1.0;
            dArray[1] = 0.66;
            dArray[2] = 0.0;
        }
        if (c2 == 'e') {
            dArray[0] = 1.0;
            dArray[1] = 1.0;
            dArray[2] = 0.33;
        }
        if (c2 == '2') {
            dArray[0] = 0.0;
            dArray[1] = 0.66;
            dArray[2] = 0.0;
        }
        if (c2 == 'a') {
            dArray[0] = 0.33;
            dArray[1] = 1.0;
            dArray[2] = 0.33;
        }
        if (c2 == 'b') {
            dArray[0] = 0.33;
            dArray[1] = 1.0;
            dArray[2] = 1.0;
        }
        if (c2 == '3') {
            dArray[0] = 0.0;
            dArray[1] = 0.66;
            dArray[2] = 0.66;
        }
        if (c2 == '1') {
            dArray[0] = 0.0;
            dArray[1] = 0.0;
            dArray[2] = 0.66;
        }
        if (c2 == '9') {
            dArray[0] = 0.33;
            dArray[1] = 0.33;
            dArray[2] = 1.0;
        }
        if (c2 == 'd') {
            dArray[0] = 1.0;
            dArray[1] = 0.33;
            dArray[2] = 1.0;
        }
        if (c2 == '5') {
            dArray[0] = 0.66;
            dArray[1] = 0.0;
            dArray[2] = 0.66;
        }
        if (c2 == 'f') {
            dArray[0] = 1.0;
            dArray[1] = 1.0;
            dArray[2] = 1.0;
        }
        if (c2 == '7') {
            dArray[0] = 0.66;
            dArray[1] = 0.66;
            dArray[2] = 0.66;
        }
        if (c2 == '8') {
            dArray[0] = 0.33;
            dArray[1] = 0.33;
            dArray[2] = 0.33;
        }
        if (c2 == '0') {
            dArray[0] = 0.0;
            dArray[1] = 0.0;
            dArray[2] = 0.0;
        }
        Color color = new Color((int)(dArray[0] * 255.0), (int)(dArray[1] * 255.0), (int)(dArray[2] * 255.0));
        field_0.put(Character.valueOf(c2), color);
        return color;
    }

    public Class945[] e() {
        Class945[] class945Array = new Class945[this.field_26.size()];
        int n = 0;
        while (n < class945Array.length) {
            class945Array[n] = this.field_26.get(n).c();
            ++n;
        }
        return class945Array;
    }

    public void g() {
        if (this.field_6.u().booleanValue() && this.field_25.u().booleanValue()) {
            Class363 class363 = Class336.k();
            if (class363.e()) {
                return;
            }
            String string = Class1389.a(class363);
            if (string.startsWith(field_3) && string.length() > 3) {
                int n = string.charAt(1) == 'r' ? 3 : 1;
                char c2 = string.charAt(n);
                for (Class967 class967 : this.field_8.keySet()) {
                    char c3 = this.field_8.get(class967).charValue();
                    if (c2 != c3) continue;
                    this.field_39.b(true);
                    this.field_39.a(class967);
                    this.field_39.b(false);
                }
            }
        }
    }

    public boolean a(Class404 class404) {
        if (!class404.a(Class15.field_32)) {
            return false;
        }
        Class346 class346 = new Class346(class404);
        if (this.field_6.u().booleanValue()) {
            String string = Class1389.a(class346);
            char c2 = this.field_8.get(this.field_39.v()).charValue();
            if (string.startsWith(field_3) && string.length() > 3) {
                int n;
                int n6 = n = string.charAt(1) == 'r' ? 3 : 1;
                if (c2 == string.charAt(n)) {
                    return true;
                }
            }
        }
        if (!this.field_5.u().booleanValue()) {
            return false;
        }
        if (!class346.a9().e() && !Class336.k().a9().e()) {
            return Class336.k().a9().a(class346.a9());
        }
        return false;
    }

    public boolean b(Class404 class404) {
        if (Class192.c() == 13) {
            return false;
        }
        if (!this.field_30.N()) {
            return false;
        }
        if (Class336.k().e()) {
            return false;
        }
        return this.field_30.a(class404);
    }

    public boolean a(Class404 class404, boolean bl) {
        Class363 class363 = Class336.k();
        if (class404.e()) {
            return false;
        }
        if (class404.a(Class15.field_67)) {
            return false;
        }
        if (class404.equals(class363)) {
            return false;
        }
        if (!class404.a(Class15.field_15)) {
            return false;
        }
        if (Class192.c() > 13 && class404.a(Class15.field_176)) {
            return false;
        }
        Class390 class390 = new Class390(class404.a());
        if (class390.aD() <= 0.0f) {
            return false;
        }
        if (bl && Class971.b(class390)) {
            return false;
        }
        if (Class938.field_6.N().a(class390)) {
            return false;
        }
        if (this.a(class390)) {
            return false;
        }
        return !this.b(class390);
    }

    public boolean c() {
        return this.field_34.u() != false && !Class336.k().a8().m();
    }

    public void a(Class1405 class1405) {
        if (this.field_33.u().booleanValue()) {
            Class1475 class1475 = Class938.field_6.H().b(Class1475.class);
            Class1481 class1481 = Class938.field_6.H().b(Class1481.class);
            Class1521 class1521 = Class938.field_6.H().b(Class1521.class);
            Class1485 class1485 = Class938.field_6.H().b(Class1485.class);
            List<Class1405> list = Arrays.asList(class1475, class1481, class1521, class1485);
            for (Class1405 class14052 : list) {
                if (class14052 == null || class14052.equals(class1405) || !class14052.N()) continue;
                class14052.z();
            }
        }
    }

    public Class184 a(Class356 class356, boolean bl) {
        if (!(bl || this.field_6.u().booleanValue() && this.field_7.u().booleanValue())) {
            return null;
        }
        String string = Class1389.a(class356);
        if (string.startsWith(field_3) && string.length() > 3) {
            int n = string.charAt(1) == 'r' ? 3 : 1;
            char c2 = string.charAt(n);
            return new Class184(Class255.method_0(c2));
        }
        return null;
    }

    public Class184 b(Class356 class356) {
        return this.a(class356, false);
    }

    public Class184 a(Class356 class356) {
        if (Class938.field_6.N().c(class356.S()) && Class938.field_6.N().field_4.u().booleanValue()) {
            return Class938.field_6.N().field_5.K();
        }
        if (Class938.field_6.b().a(class356.S()) && Class938.field_6.b().field_4.u().booleanValue()) {
            return Class938.field_6.b().field_5.K();
        }
        return this.b(class356);
    }

    static {
        Class255.b(0);
        field_1 = Class192.c() > 13;
        field_2 = false;
        field_3 = new String(new char[]{'\u00a7'});
    }

    public static void b(int n) {
        field_40 = n;
    }

    public static int b() {
        return field_40;
    }

    public static int a() {
        int n = Class255.b();
        if (n == 0) {
            return 29;
        }
        return 0;
    }

    private static CodeAttribute$RuntimeCopyException method_1(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }
}

