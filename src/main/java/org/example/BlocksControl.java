package org.example;

public class BlocksControl {

    public String[] blocks;

    public  BlocksControl(String[] _blocks) {
        this.blocks = _blocks;
    }

    public boolean canGetWordInBlock(String word) {
        String wordUpper = word.toUpperCase();
        return validateWordBlocks(wordUpper);
    }

    private boolean validateWordBlocks(String word) {
        boolean[] blocksUsed = new boolean[blocks.length];

        for(char letter : word.toCharArray()) {
            boolean found = false;

            for (int i = 0; i < blocks.length; i++) {
                if(!blocksUsed[i] && blocks[i].indexOf(letter) != -1) {
                    blocksUsed[i] = true;
                    found = true;
                    break;
                }
            }

            if(!found) return false;

        }

        return true;
    }

}
