package ru.vsh.fisher_travel_trophies.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;
import ru.vsh.fisher_travel_trophies.model.enums.CloudCover;
import ru.vsh.fisher_travel_trophies.model.enums.Precipitation;

@Embeddable
@Getter
@Setter
public class Conditions {
    //Температура: воздуха и воды
    @Column(name = "air_temp_c")
    private Double airTemp;
    @Column(name = "water_temp_c")
    private Double waterTemp;

    //Ветер: сила и направление в градусах
    @Column(name = "wind_speed_ms")
    private Double windSpeed;
    @Column(name = "wind_direction_deg")
    private Double windDirection;

    //Облачность
    @Enumerated(EnumType.STRING)
    @Column(name = "cloud_cover")
    private CloudCover cloudCover;

    //Осадки
    @Enumerated(EnumType.STRING)
    private Precipitation precipitation;

    //Атмосферное давление
    @Column(name = "pressure_hpa")
    private Long pressureHpa;
    //Влажность
    @Column(name = "humidity_percent")
    private Long humidityPercent;

    //Прозрачность воды в сантиметрах
    @Column(name = "water_clarity")
    private Long waterClarity;
    //Уровень воды (высота)
    @Column(name = "water_level")
    private Long waterLevel;

    //Прочее, текстом
    @Column(name = "conditions_notes")
    private String conditionsNotes;
}
