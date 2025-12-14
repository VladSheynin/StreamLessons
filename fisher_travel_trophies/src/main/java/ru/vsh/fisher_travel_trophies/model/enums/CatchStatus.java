package ru.vsh.fisher_travel_trophies.model.enums;

public enum CatchStatus {
    RELEASED("Отпущена"),
    KEPT("Забрана"),
    LOST("Сход"),
    BEST_TROPHY("Личный трофей"),
    TROPHY("Трофей");
    CatchStatus(String description){}
}
