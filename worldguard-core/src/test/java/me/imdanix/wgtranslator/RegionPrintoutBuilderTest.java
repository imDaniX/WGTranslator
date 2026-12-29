package me.imdanix.wgtranslator;

import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.util.formatting.component.TextComponentProducer;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.serializer.plain.PlainComponentSerializer;
import com.sk89q.worldguard.commands.region.RegionPrintoutBuilder;
import com.sk89q.worldguard.protection.regions.ProtectedCuboidRegion;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SuppressWarnings("deprecation")
public class RegionPrintoutBuilderTest {
    @Test
    public void legacyProducerWritesThroughTest() {
        RegionPrintoutBuilder builder = new RegionPrintoutBuilder("world", new ProtectedCuboidRegion("r", BlockVector3.ZERO, BlockVector3.ONE), null, null);
        TextComponentProducer producer = builder.append("a");
        producer.append(TextComponent.of("b")).newline().append("c");
        producer.getBuilder().append(TextComponent.of("d"));
        assertEquals("ab\ncd", PlainComponentSerializer.INSTANCE.serialize(builder.toComponent()));
        assertEquals("ab\ncd", builder.toString());
    }
}
