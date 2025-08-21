package AI.Character.Creator.AICharacter.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;
@Data
@Entity
public class Character {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "{character.name.notblank}")
    @Size(min = 3, max = 40, message = "{character.name.size}")
    private String name;

    @NotNull(message = "{character.species.notnull}")
    @Enumerated(EnumType.STRING)
    private Species species;

    @Min(1)
    @Max(100)
    @NotNull(message = "{character.level.notnull}")
    private Integer startingLevel;

    @NotBlank(message = "{character.ability.notblank}")
    @Size(max = 60, message = "{character.ability.size}")
    private String specialAbility;

    @Size(max = 280, message = "{character.bio.size}")
    private String bio;

    @PastOrPresent(message = "{character.creationDate.pastOrPresent}")
    private LocalDate creationDate;

    public enum Species {
        HUMAN, CYBORG, ALIEN, ANDROID
    }

    // Getters e Setters
}
