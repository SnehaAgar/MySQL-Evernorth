package Databse.project.mysql.converter;



import Databse.project.mysql.Rating;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import static Databse.project.mysql.Rating.NC_17;

@Converter
public class RatingConvertor implements AttributeConverter<Rating,String> {

    @Override
    public String convertToDatabaseColumn(Rating rating) {
        if(rating ==null) return null;
        return switch (rating) {
            case NC_17 -> "NC-17";
            case PG_13 -> "PG-13";
            default -> rating.name();
        };
    }

    @Override
    public Rating convertToEntityAttribute(String s) {
        if(s ==null) return null;
        return switch(s){
            case "NC-17" -> Rating.NC_17;
            case "PG-13" -> Rating.PG_13;
            default -> Rating.valueOf(s);
        };
    }
}
