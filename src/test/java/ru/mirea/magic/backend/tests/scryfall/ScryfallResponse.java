package ru.mirea.magic.backend.tests.scryfall;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class ScryfallResponse {

    private String name;
    private String oracleText;
    @JsonProperty("type_line")
    private String typeLine;
    private Double cmc;
    private List<String> colors;
    @JsonProperty("color_identity")
    private List<String> colorIdentity;
    private String set;
    private String collectorNumber;
    private String rarity;

    @JsonProperty("image_uris")
    private Map<String, Object> imageUris;

    @JsonProperty("mana_cost")
    private String manaCost;
    private List<String> types;
    private List<String> subtypes;
    private String layout;
    private Boolean foil;
    private Boolean nonfoil;
    private String artist;
    private String flavorText;
    private String power;
    private String toughness;

}
