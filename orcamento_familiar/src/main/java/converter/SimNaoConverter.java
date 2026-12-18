package converter;

import javax.persistence.AttributeConverter;
import javax.persistence.Converter;

@Converter(autoApply = true)
public class SimNaoConverter implements AttributeConverter<Boolean, String> {
	 @Override
	    public String convertToDatabaseColumn(Boolean value) {
	        return (value != null && value) ? "S" : "N";
	    }

	    @Override
	    public Boolean convertToEntityAttribute(String dbData) {
	        return "S".equalsIgnoreCase(dbData);
	    }
}
