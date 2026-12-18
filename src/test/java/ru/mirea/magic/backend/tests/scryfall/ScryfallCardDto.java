package ru.mirea.magic.backend.tests.scryfall;

import lombok.Data;

import java.util.List;

@Data
public class ScryfallCardDto {

    private String name;
    private String oracleText;
    private String typeLine;
    private Double cmc;
    private String manaCost;
    private List<String> colors;
    private List<String> colorIdentity;
    private String imageUrl;
    private String set;
    private String collectorNumber;
    private String rarity;

}
