/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import manthe.Class106;
import manthe.Class1208;
import manthe.Class133;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class169;

public class Class1481
extends Class1405 {
    private final Class137 field_0 = Class137.a((Object)this, "Delay", "#", "ms", 1.0, 100.0, 1000.0, 10.0);
    private final Class133 field_1 = Class133.a((Object)this, "Spoof Ping", false, "Makes it so only your ping is spoofed");
    private final Class133 field_2 = Class133.a((Object)this, "Advanced Spoof", false, "Delays extra packets used to calculate ping.\nSome servers may require this to Spoof ping.");
    private final List<Object> field_3 = new CopyOnWriteArrayList<Object>();
    private final Queue<Class1208> field_4 = new ConcurrentLinkedQueue<Class1208>();

    public Class1481() {
        super("BeanerNet", 8919359, Class106.field_4, "Delays packets sent, simulates lag and causes high ping");
        this.field_1.a(new Class169[]{this.field_2});
        this.a(this.field_0, this.field_1, this.field_2);
    }
}

