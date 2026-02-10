package Databse.project.mysql;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "film")
@NoArgsConstructor
@Getter@Setter
public class Film {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)

    @Column(name = "Film_id")
    private int FilmId ;

    @Column(length = 128)
    public String title ;
    @Lob
    public String description ;

    @Column(name = "release_year")
    public int releaseYear;

    @Column(name = "language_id")
    public int languageId;

    @Column(name = "original_langauge_id")
    public int originalLanguageId;

    @Column(name = "rental_duration")
    private int retnalDuration;

    @Column(name = "rental_rate",precision = 4,scale=2,nullable = false)
    public BigDecimal rentlRate;

    public int length;
    @Column(name = "replacement_cost",precision = 4, scale=2,nullable = false)
    public BigDecimal replacementCost;

    @Enumerated(EnumType.STRING)
    public Rating rating;

    @Column(name = "special_features")
    @Enumerated(EnumType.STRING)
    public Special specialFeatures;
    @UpdateTimestamp
    @Column(name ="last_update")
    public Instant lastUpdate;


}
