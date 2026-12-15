package edu.sandiego.comp305;

public enum Setting {
    RIVENDELL("Rivendell", 0),
    THE_OLD_FOREST("The Old Forest", 1),
    THE_MINES_OF_MORIA("The Mines Of Moria", 2),
    THE_PLANES_OF_ROHAN("The Planes Of Rohan", 3),
    THE_BLACK_GATE("The Black Gate", 4);


    private final String name;
    private final int chapter;

    Setting(String name,  int chapter) {
        this.name = name;
        this.chapter = chapter;
    }

    public String getName() {
        return name;
    }

    public int getChapter() {
        return chapter;
    }

}
