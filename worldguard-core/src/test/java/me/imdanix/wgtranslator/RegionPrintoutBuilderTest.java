package me.imdanix.wgtranslator;

import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.util.formatting.component.TextComponentProducer;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.serializer.plain.PlainComponentSerializer;
import com.sk89q.worldguard.commands.region.RegionPrintoutBuilder;
import com.sk89q.worldguard.protection.regions.ProtectedCuboidRegion;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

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

    @ParameterizedTest
    @CsvSource(textBlock = """
        MINIMESSAGE, '<blue>Reg: <yellow>{id}<gray> [{type}/{priority}]'
        LEGACY_AMPERSAND, '&9Reg: &e{id}&7 [{type}/{priority}]'
        """)
    public void appendUsesLayoutTest(Message.Serializer serializer, String basicsLine) {
        String layout = """
                {header}
                %s
                Vol: {volume}
                F: {flags}{parents}
                O: {owners}
                M: {members}
                B: {bounds}{last-seen}""".formatted(basicsLine);
        try {
            Msg.REGION__INFO__LAYOUT.setMessage(Message.of(layout, serializer));
            RegionPrintoutBuilder builder = new RegionPrintoutBuilder("world", new ProtectedCuboidRegion("r", BlockVector3.ZERO, BlockVector3.ONE), null, null);
            builder.appendBasics();
            builder.appendVolume();
            builder.appendFlags();
            builder.appendDomain();
            builder.appendBounds();
            assertEquals("""
                    Reg: r [cuboid/0]
                    Vol: 8
                    F: (none)
                    O: (none)
                    M: (none)
                    B: (0, 0, 0) -> (1, 1, 1)""", builder.toString());
        } finally {
            Msg.REGION__INFO__LAYOUT.setMessage(null);
        }
    }
}
