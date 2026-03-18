import org.example.BlocksControl;
import org.junit.jupiter.api.Assertions;

import org.junit.jupiter.api.Test;

public class BlockControlTest {

    private String[] blocks = {
            "BO","XK","DQ","CP","NA","GT","RE","TG","QD","FS",
            "JW","HU","VI","AT","OB","ER","FS","LY","PC","ZM"
    };

    @Test
    public void TestWord() {
        BlocksControl blocksControl = new BlocksControl(blocks);
        Assertions.assertTrue(blocksControl.canGetWordInBlock("A"));
        Assertions.assertFalse(blocksControl.canGetWordInBlock("BOZO"));
        Assertions.assertTrue(blocksControl.canGetWordInBlock(""));
        Assertions.assertFalse(blocksControl.canGetWordInBlock("JW"));
        Assertions.assertTrue(blocksControl.canGetWordInBlock("XYZ"));
        Assertions.assertTrue(blocksControl.canGetWordInBlock("LIBRO"));
        Assertions.assertTrue(blocksControl.canGetWordInBlock(("ARLEQUIN")));
    }
}
