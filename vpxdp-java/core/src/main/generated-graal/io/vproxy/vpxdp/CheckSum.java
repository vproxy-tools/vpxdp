package io.vproxy.vpxdp;

import io.vproxy.pni.*;
import io.vproxy.pni.hack.*;
import io.vproxy.pni.array.*;
import java.lang.foreign.*;
import java.lang.invoke.*;
import java.nio.ByteBuffer;
import io.vproxy.pni.graal.*;
import org.graalvm.nativeimage.*;
import org.graalvm.nativeimage.c.function.*;
import org.graalvm.nativeimage.c.type.VoidPointer;
import org.graalvm.word.WordFactory;

public class CheckSum {
    private CheckSum() {
    }

    private static final CheckSum INSTANCE = new CheckSum();

    public static CheckSum get() {
        return INSTANCE;
    }

    private static final MethodHandle etherMH = PanamaUtils.lookupPNICriticalFunction(new PNILinkOptions().setCritical(true), int.class, "vp_pkt_ether_csum", MemorySegment.class /* raw */, int.class /* len */, int.class /* flags */);

    public int ether(MemorySegment raw, int len, int flags) {
        int RESULT;
        try {
            RESULT = (int) etherMH.invokeExact((MemorySegment) (raw == null ? MemorySegment.NULL : raw), len, flags);
        } catch (Throwable THROWABLE) {
            throw PanamaUtils.convertInvokeExactException(THROWABLE);
        }
        return RESULT;
    }

    private static final MethodHandle etherExMH = PanamaUtils.lookupPNICriticalFunction(new PNILinkOptions().setCritical(true), int.class, "vp_pkt_ether_csum_ex", MemorySegment.class /* raw */, int.class /* len */, int.class /* flags */, io.vproxy.vpxdp.ChecksumOut.LAYOUT.getClass() /* out */);

    public int etherEx(MemorySegment raw, int len, int flags, io.vproxy.vpxdp.ChecksumOut out) {
        int RESULT;
        try {
            RESULT = (int) etherExMH.invokeExact((MemorySegment) (raw == null ? MemorySegment.NULL : raw), len, flags, (MemorySegment) (out == null ? MemorySegment.NULL : out.MEMORY));
        } catch (Throwable THROWABLE) {
            throw PanamaUtils.convertInvokeExactException(THROWABLE);
        }
        return RESULT;
    }
}
// metadata.generator-version: pni 0.0.20
// sha256:d504c992f954ac713be6c77a0e33603ef1188fd6fc9e8813b7d9d7f854facadc
