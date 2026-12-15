package edu.sandiego.comp305;

public enum Setting {
    RIVENDELL("Rivendell"),
    THE_OLD_FOREST("The Old Forest"),
    THE_MINES_OF_MORIA("The Mines Of Moria"),
    THE_PLANES_OF_ROHAN("The Planes Of Rohan"),
    THE_BLACK_GATE("The Black Gate");


    private final String name;

    Setting(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
