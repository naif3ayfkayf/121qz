/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import manthe.CQ;
import manthe.DB;
import manthe.DF;
import manthe.ds_0;
import manthe.uI;
import manthe.y5;

public class zM
extends y5 {
    private final DF v = DF.a((Object)this, "Delay", "#", "ms", 1.0, 100.0, 1000.0, 10.0);
    private final DB x = DB.a((Object)this, "Spoof Ping", false, "Makes it so only your ping is spoofed");
    private final DB w = DB.a((Object)this, "Advanced Spoof", false, "Delays extra packets used to calculate ping.\nSome servers may require this to Spoof ping.");
    private final List<Object> u = new CopyOnWriteArrayList<Object>();
    private final Queue<uI> y = new ConcurrentLinkedQueue<uI>();

    public zM() {
        super("BeanerNet", 8919359, CQ.f, "Delays packets sent, simulates lag and causes high ping");
        this.x.a(new ds_0[]{this.w});
        this.a(this.v, this.x, this.w);
    }
}

