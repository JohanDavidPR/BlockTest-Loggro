package org.example;

public class Main {


    public static void main(String[] args) {

        System.out.println("Hello and welcome!");

        String[] blocks = {
                "BO","XK","DQ","CP","NA","GT","RE","TG","QD","FS",
                "JW","HU","VI","AN","OB","ER","FS","LY","PC","ZM"
        };

        String[] casesWords = {
                "A", "LIBRO", "BOZO", "TRAJE", "COMUN", "CAMPANA", "DORITO", "ARLEQUIN"
        };

        BlocksControl blocksControl = new BlocksControl(blocks);

        for (String caseWord : casesWords) System.out.println(String.format("Case %s Result: %s", caseWord, blocksControl.canGetWordInBlock(caseWord)));

    }
}