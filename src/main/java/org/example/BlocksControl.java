package org.example;

public class BlocksControl {

    public String[] blocks;

    public  BlocksControl(String[] _blocks) {
        this.blocks = _blocks;
    }

    public boolean canGetWordInBlock(String word) {
        String wordUpper = word.toUpperCase();
        boolean[] blocksUsed = new boolean[blocks.length];
        return validateWordBlocks(wordUpper, 0, blocksUsed);
    }

    private boolean validateWordBlocks(String word, int index, boolean[] blocksUsed) {

        if (index == word.length()) {
            return true;
        }

        char letter = word.charAt(index);

        for (int i = 0; i < blocks.length; i++) {
            if (!blocksUsed[i] && blocks[i].indexOf(letter) != -1) {
                blocksUsed[i] = true;

                if (validateWordBlocks(word, index + 1, blocksUsed)) {
                    return true;
                }

                blocksUsed[i] = false;
            }
        }

        return false;
    }

}
